package com.akashvgnair.taskForge

import com.akashvgnair.taskForge.application.services.ProjectCoordinator
import com.akashvgnair.taskForge.application.services.SprintService
import com.akashvgnair.taskForge.domain.valueObjects.task.TaskResult
import com.akashvgnair.taskForge.application.services.TaskService
import com.akashvgnair.taskForge.domain.model.Task
import com.akashvgnair.taskForge.domain.valueObjects.SprintResult
import com.akashvgnair.taskForge.infrastructure.notifications.ConsoleNotificationService
import com.akashvgnair.taskForge.infrastructure.notifications.LoggingNotificationService
import com.akashvgnair.taskForge.infrastructure.persistence.InMemorySprintRepository
import com.akashvgnair.taskForge.infrastructure.persistence.InMemoryTaskRepository
import com.akashvgnair.taskForge.infrastructure.stubs.StubNotificationService
import com.akashvgnair.taskForge.infrastructure.stubs.StubTaskOperation
import com.akashvgnair.taskForge.presentation.TaskFormatter
import java.time.LocalDate
import java.util.UUID

fun main() {
    val taskRepository = InMemoryTaskRepository
    val sprintRepository = InMemorySprintRepository
    val taskService = TaskService(taskRepository)
    val taskFormatter = TaskFormatter
    val sprintService = SprintService(sprintRepository, taskService)
    val consoleNotification = ConsoleNotificationService
    val user1 = UUID.randomUUID().toString()
    val stubTaskOperation = StubTaskOperation()
    val stubNotificationService = StubNotificationService()

    val loggingNotificationService = LoggingNotificationService
    val projectCoordinator1 = ProjectCoordinator(taskService, sprintService, consoleNotification)
    val projectCoordinator2 = ProjectCoordinator(taskService, sprintService, loggingNotificationService)
    val projectCoordinator3 = ProjectCoordinator(
        stubTaskOperation,
        sprintOperations = sprintService,
        notificationService = stubNotificationService
    )


    println("========================")
    projectCoordinator1.createAndAssignTask("My task 1", "Task 1 with all the complexities", user1)
    projectCoordinator1.createAndAssignTask("My task 2", "Task 2 with all the complexities", user1)
    projectCoordinator1.createAndAssignTask("My task 3", "Task 3 with all the complexities", user1)
    projectCoordinator2.createAndAssignTask("My task 4", "Task 4 with all the complexities", user1)
    projectCoordinator2.createAndAssignTask("My task 5", "Task 5 with all the complexities", user1)
    projectCoordinator3.createAndAssignTask("My Stub task", "Task Stub with all the complexities", user1)


    val sprint1Result = projectCoordinator1.createSprint(
        "Sprint 1",
        "My sprint",
        LocalDate.of(2026, 1, 1),
        LocalDate.of(2026, 1, 14)
    )


    val sprint2Result = projectCoordinator2.createSprint(
        "Sprint 2",
        "My sprint 2",
        LocalDate.of(2026, 1, 1),
        LocalDate.of(2026, 1, 14)
    )

    val stubSprintResult = projectCoordinator3.createSprint(
        "Sprint Stub",
        "My sprint Stub",
        LocalDate.of(2026, 1, 1),
        LocalDate.of(2026, 1, 14)
    )

    when (val tasksResult = taskService.getAllTasks()) {
        is TaskResult.Failure<*> -> {
            println(taskFormatter.toShortErrorsString(tasksResult.errors))
        }

        is TaskResult.Success<List<Task>> -> {
            val tasks = tasksResult.result

            if (sprint1Result is SprintResult.Success) {
                val taskIds = tasks.map { it.id }
                taskIds.forEach {
                    projectCoordinator1.addTaskToSprint(it, sprint1Result.result.id)
                }
            }

            if (sprint2Result is SprintResult.Success) {
                val taskIds = tasks.map { it.id }
                taskIds.forEach {
                    projectCoordinator1.addTaskToSprint(it, sprint2Result.result.id)
                }
            }

            if (stubSprintResult is SprintResult.Success) {
                val taskIds = tasks.map { it.id }
                taskIds.forEach {
                    projectCoordinator1.addTaskToSprint(it, stubSprintResult.result.id)
                }
            }
        }
    }
    println(loggingNotificationService.getLogs())
    println(stubTaskOperation.calls)
    println(stubNotificationService.calls)
}