package com.akashvgnair.taskForge

import com.akashvgnair.taskForge.application.dtos.CreateProjectRequestDto
import com.akashvgnair.taskForge.application.dtos.CreateTaskRequestDto
import com.akashvgnair.taskForge.application.dtos.GenerateReportRequestDto
import com.akashvgnair.taskForge.application.dtos.MoveTaskRequestDto
import com.akashvgnair.taskForge.application.events.SimpleEventPublisher
import com.akashvgnair.taskForge.application.usecases.AssignTaskUseCase
import com.akashvgnair.taskForge.application.usecases.CreateProjectUseCase
import com.akashvgnair.taskForge.application.usecases.CreateTaskUseCase
import com.akashvgnair.taskForge.application.usecases.GenerateReportUseCase
import com.akashvgnair.taskForge.application.usecases.MoveTaskUseCase
import com.akashvgnair.taskForge.domain.valueObjects.EventType
import com.akashvgnair.taskForge.infrastructure.eventHandler.AuditLogHandler
import com.akashvgnair.taskForge.infrastructure.eventHandler.MetricHandler
import com.akashvgnair.taskForge.infrastructure.eventHandler.NotificationHandler
import com.akashvgnair.taskForge.infrastructure.persistence.InMemoryProjectRepository
import com.akashvgnair.taskForge.presentation.ConsoleApp

class AppContext {
    private val projectRepository = InMemoryProjectRepository
    private val eventPublisher = SimpleEventPublisher

    init {
        eventPublisher.registerHandler(EventType.TASK_CREATED, AuditLogHandler)
        eventPublisher.registerHandler(EventType.TASK_STATUS_CHANGED, AuditLogHandler)
        eventPublisher.registerHandler(EventType.TASK_ASSIGNED, AuditLogHandler)
        eventPublisher.registerHandler(EventType.TASK_ASSIGNED, NotificationHandler)  // only assigned events
        eventPublisher.registerHandler(EventType.TASK_CREATED, MetricHandler)
        eventPublisher.registerHandler(EventType.TASK_STATUS_CHANGED, MetricHandler)
        eventPublisher.registerHandler(EventType.TASK_ASSIGNED, MetricHandler)

    }

    private val createTaskUseCase = CreateTaskUseCase(
        projectRepository = projectRepository,
        eventPublisher = eventPublisher
    )
    private val moveTaskUseCase = MoveTaskUseCase(projectRepository, eventPublisher)
    private val assignTaskUseCase = AssignTaskUseCase(projectRepository, eventPublisher)
    private val createProjectUseCase = CreateProjectUseCase(projectRepository, eventPublisher)
    private val generateReportUseCase = GenerateReportUseCase(projectRepository)


    fun run() {
        val projectResponse = createProjectUseCase.execute(CreateProjectRequestDto("My project"))

        val projectId = projectResponse.projectId
        val taskResponse =
            createTaskUseCase.execute(CreateTaskRequestDto(projectResponse.projectId, "My Task", "My Task Description"))

        val taskId = taskResponse.taskId

        moveTaskUseCase.execute(MoveTaskRequestDto(projectId, taskId!!, "IN_PROGRESS"))


        try {
            moveTaskUseCase.execute(MoveTaskRequestDto(projectId, taskId, "TODO"))
        } catch (e: IllegalStateException) {
            println(e.message)
        }

        createTaskUseCase.execute(CreateTaskRequestDto(projectResponse.projectId, "My Task 2", "My Task Description 2"))

        val projectReport = generateReportUseCase.execute(GenerateReportRequestDto(projectResponse.projectId))
        println(projectReport.report)

        println("======")

        val taskReport =
            generateReportUseCase.execute(GenerateReportRequestDto(projectResponse.projectId, taskResponse.taskId))

        println(taskReport.report)


        println("Audit Log")
        println(AuditLogHandler.getLogs().joinToString("\n"))

        println("=========== Metric Handler")
        println(MetricHandler.getMetrics().toString())
    }
}