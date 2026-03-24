package com.akashvgnair.taskForge

import com.akashvgnair.taskForge.application.events.SimpleEventPublisher
import com.akashvgnair.taskForge.application.usecases.AssignTaskUseCase
import com.akashvgnair.taskForge.application.usecases.CreateProjectUseCase
import com.akashvgnair.taskForge.application.usecases.CreateTaskUseCase
import com.akashvgnair.taskForge.application.usecases.MoveTaskUseCase
import com.akashvgnair.taskForge.infrastructure.persistence.InMemoryProjectRepository
import com.akashvgnair.taskForge.presentation.ConsoleApp

class AppContext {
    private val projectRepository = InMemoryProjectRepository
    private val eventPublisher = SimpleEventPublisher

    private val createTaskUseCase = CreateTaskUseCase(
        projectRepository = projectRepository,
        eventPublisher = eventPublisher
    )
    private val moveTaskUseCase = MoveTaskUseCase(projectRepository, eventPublisher)
    private val assignTaskUseCase = AssignTaskUseCase(projectRepository, eventPublisher)
    private val createProjectUseCase = CreateProjectUseCase(projectRepository, eventPublisher)

    private val consoleApp = ConsoleApp(
        createTaskUseCase = createTaskUseCase,
        moveTaskUseCase = moveTaskUseCase,
        assignTaskUseCase = assignTaskUseCase,
        createProjectUseCase = createProjectUseCase
    )

    fun run() {
        return consoleApp.run()
    }
}