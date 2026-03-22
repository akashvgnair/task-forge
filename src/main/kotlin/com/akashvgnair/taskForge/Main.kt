package com.akashvgnair.taskForge

import com.akashvgnair.taskForge.application.services.TaskQueryEngine
import com.akashvgnair.taskForge.application.services.TaskResult
import com.akashvgnair.taskForge.application.services.TaskService
import com.akashvgnair.taskForge.domain.filters.AssigneeFilter
import com.akashvgnair.taskForge.domain.filters.CompositeFilter
import com.akashvgnair.taskForge.domain.filters.OverdueFilter
import com.akashvgnair.taskForge.domain.filters.PriorityFilter
import com.akashvgnair.taskForge.domain.filters.TitleContainsFilter
import com.akashvgnair.taskForge.domain.model.Assignable
import com.akashvgnair.taskForge.domain.model.Bug
import com.akashvgnair.taskForge.domain.model.Epic
import com.akashvgnair.taskForge.domain.model.Task
import com.akashvgnair.taskForge.domain.model.totalEfforts
import com.akashvgnair.taskForge.domain.sort.SortByPriority
import com.akashvgnair.taskForge.domain.sort.SortByTitle
import com.akashvgnair.taskForge.domain.sort.SortOrder
import com.akashvgnair.taskForge.domain.valueObjects.Severity
import com.akashvgnair.taskForge.domain.valueObjects.task.TaskPriority
import com.akashvgnair.taskForge.domain.valueObjects.task.TaskStatus
import com.akashvgnair.taskForge.infrastructure.persistence.InMemoryTaskRepository
import com.akashvgnair.taskForge.presentation.TaskFormatter
import java.time.Instant
import java.time.LocalDate
import java.util.UUID

fun main() {
    val taskRepository = InMemoryTaskRepository
    val taskService = TaskService(taskRepository)
    val taskFormatter = TaskFormatter

    println("========================")
    val taskResult = taskService.createTask("My task 1", "Task 1 with all the complexities")
    taskService.createTask("My task 2", "Task 2 with all the complexities")
    taskService.createTask("My task 3", "Task 3 with all the complexities")
    taskService.createTask("My task 4", "Task 4 with all the complexities")
    taskService.createTask("My task 5", "Task 5 with all the complexities")


    when (taskResult) {
        is TaskResult.Failure<Task> -> {
            println(taskFormatter.toShortErrorsString(taskResult.errors))
        }

        is TaskResult.Success<Task> -> {
            println(taskFormatter.toDetailedString(taskResult.result))
        }
    }

    when (val tasksResult = taskService.getAllTasks()) {
        is TaskResult.Failure<*> -> {
            println(taskFormatter.toShortErrorsString(tasksResult.errors))
        }

        is TaskResult.Success<List<Task>> -> {
            val user1 = UUID.randomUUID().toString()
            val tasks = tasksResult.result
            val task1 = tasks[0]
            val task2 = tasks[1]
            val task3 = tasks[2]
            val task5 = tasks[3]
            val task4 = tasks[4]

            taskService.assignTask(task1.id, user1)
            taskService.changePriority(task1.id, TaskPriority.HIGH)
            taskService.changeTitle(task1.id, "Task title edited")
            taskService.changeDescription(task1.id, "Task description updated")
            taskService.changeDueDate(task1.id, LocalDate.of(2026, 2, 12))
            taskService.changeStatus(task1.id, TaskStatus.IN_PROGRESS)

            taskService.changePriority(task3.id, TaskPriority.HIGH)
            taskService.assignTask(task3.id, user1)
            taskService.changeDueDate(task3.id, LocalDate.of(2026, 1, 23))


            val priorityFilter = PriorityFilter(TaskPriority.HIGH)
            val assigneeFilter = AssigneeFilter(user1)
            val overdueFilter = OverdueFilter()

            val compositeFilter = CompositeFilter(listOf(priorityFilter, assigneeFilter, overdueFilter))
            val sortedTasksByPriority = SortByPriority().sort(tasks)
            val sortByTitle = SortByTitle(SortOrder.ASC)

            val filteredTasks = TaskQueryEngine.query(tasks, compositeFilter, sortByTitle)


            val bug1 = Bug(
                id = UUID.randomUUID().toString(),
                title = "Bug 1",
                createdAt = Instant.now(),
                initialSeverity = Severity.MEDIUM
            )

            val bug2 = Bug(
                id = UUID.randomUUID().toString(),
                title = "Bug 2",
                createdAt = Instant.now(),
                initialSeverity = Severity.HIGH
            )


            val epic1 = Epic("epic-1", "Bug and task Epic", Instant.now(), listOf(task3, bug1))
            val projectItems = listOf(task1, task2, task4, task5, bug2, epic1)

            val cost = projectItems.totalEfforts()
            println("Total Cost of project: $cost")

            val assignableItems = listOf<Assignable>(task1, task2, task3, task4, task5, bug1, bug2)
            assignableItems.forEach { it.assign(user1) }

            println("======== FILTERED TASKS =========")
            filteredTasks.forEach {
                println(TaskFormatter.toDetailedString(it))
            }

            println("======== SORTED TASKS =========")
            sortedTasksByPriority.forEach {
                println(TaskFormatter.toDetailedString(it))
            }

            val titleContainsFilter = TitleContainsFilter("My ")

            val titleFilteredTasks = TaskQueryEngine.query(tasks, titleContainsFilter, sortByTitle)

            println("======== TITLE FILTERED TASKS =========")
            titleFilteredTasks.forEach {
                println(TaskFormatter.toDetailedString(it))
            }


            println("======== TASK QUERY ENGINE FILTERED TASKS =========")
            val advancedFilteredTasks = TaskQueryEngine.query(tasks, compositeFilter, sortByTitle)

            advancedFilteredTasks.forEach {
                println(TaskFormatter.toDetailedString(it))
            }

            println("xxxxxxxxxxxxxxxxxxxx")

            when (val modifiedTaskResult = taskService.changeStatus(task1.id, TaskStatus.IN_PROGRESS)) {
                is TaskResult.Failure<*> -> {
                    println(taskFormatter.toShortErrorsString(modifiedTaskResult.errors))
                }

                is TaskResult.Success<Task> -> {
                    println(TaskFormatter.toDetailedString(modifiedTaskResult.result))
                }
            }

            println("========================")

            when (val taskWithError = taskService.changeStatus(task1.id, TaskStatus.TODO)) {
                is TaskResult.Failure<*> -> {
                    println(taskFormatter.toShortErrorsString(taskWithError.errors))
                }

                is TaskResult.Success<Task> -> {
                    println(TaskFormatter.toDetailedString(taskWithError.result))

                }
            }
        }
    }
}