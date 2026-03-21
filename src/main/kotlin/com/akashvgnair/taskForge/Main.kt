package com.akashvgnair.taskForge

import com.akashvgnair.taskForge.application.services.TaskResult
import com.akashvgnair.taskForge.application.services.TaskService
import com.akashvgnair.taskForge.domain.model.Task
import com.akashvgnair.taskForge.domain.valueObjects.task.TaskPriority
import com.akashvgnair.taskForge.domain.valueObjects.task.TaskStatus
import com.akashvgnair.taskForge.infrastructure.persistence.InMemoryTaskRepository
import com.akashvgnair.taskForge.presentation.TaskFormatter
import java.util.UUID

fun main() {
    val taskRepository = InMemoryTaskRepository
    val taskService = TaskService(taskRepository)
    val taskFormatter = TaskFormatter

    println("========================")
    
    when (val taskResult = taskService.createTask("My task 1", "Task 1 with all the complexities")) {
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
            val task = tasksResult.result.first()
            taskService.assignTask(task.id, UUID.randomUUID().toString())
            taskService.changePriority(task.id, TaskPriority.HIGH)
            taskService.changeTitle(task.id, "Task title edited")
            taskService.changeDescription(task.id, "Task description updated")

            println("========================")

            when (val modifiedTaskResult = taskService.changeStatus(task.id, TaskStatus.IN_PROGRESS)) {
                is TaskResult.Failure<*> -> {
                    println(taskFormatter.toShortErrorsString(modifiedTaskResult.errors))
                }

                is TaskResult.Success<Task> -> {
                    println(TaskFormatter.toDetailedString(modifiedTaskResult.result))
                }
            }

            println("========================")

            when (val taskWithError = taskService.changeStatus(task.id, TaskStatus.TODO)) {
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