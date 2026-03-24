package com.akashvgnair.taskForge.presentation

import com.akashvgnair.taskForge.application.dtos.AssignTaskRequestDto
import com.akashvgnair.taskForge.application.dtos.CreateProjectRequestDto
import com.akashvgnair.taskForge.application.dtos.CreateTaskRequestDto
import com.akashvgnair.taskForge.application.dtos.MoveTaskRequestDto
import com.akashvgnair.taskForge.application.usecases.AssignTaskUseCase
import com.akashvgnair.taskForge.application.usecases.CreateProjectUseCase
import com.akashvgnair.taskForge.application.usecases.CreateTaskUseCase
import com.akashvgnair.taskForge.application.usecases.MoveTaskUseCase

class ConsoleApp(
    private val createTaskUseCase: CreateTaskUseCase,
    private val moveTaskUseCase: MoveTaskUseCase,
    private val assignTaskUseCase: AssignTaskUseCase,
    private val createProjectUseCase: CreateProjectUseCase
) {
    fun run() {
        println("=== TaskForge ===")
        while (true) {
            println()
            println("1. Create project")
            println("2. Add task")
            println("3. Move task status")
            println("4. Assign task")
            println("5. Exit")
            print("Choose: ")

            when (readlnOrNull()?.trim()) {
                "1" -> createProject()
                "2" -> addTask()
                "3" -> moveTask()
                "4" -> assignTask()
                "5" -> {
                    println("Bye!")
                    return
                }

                else -> println("Invalid option")
            }
        }
    }

    private fun createProject() {
        println("Project Name")
        val projectName = readlnOrNull() ?: return
        val response = createProjectUseCase.execute(CreateProjectRequestDto(projectName))
        if (response.success) {
            println("Project created: ${response.projectId}")
        } else {
            println("Errors: ${response.errors}")
        }
    }

    private fun addTask() {
        print("Project ID: ")
        val projectId = readlnOrNull() ?: return
        print("Title: ")
        val title = readlnOrNull() ?: return
        print("Description: ")
        val description = readlnOrNull() ?: return

        val response = createTaskUseCase.execute(
            CreateTaskRequestDto(projectId, title, description)
        )

        if (response.success) {
            println("Task created: ${response.taskId}")
        } else {
            println("Failed: ${response.errors}")
        }
    }

    private fun moveTask() {
        print("Project ID: ")
        val projectId = readlnOrNull() ?: return
        print("Task ID: ")
        val taskId = readlnOrNull() ?: return
        print("New status (TODO, IN_PROGRESS, IN_REVIEW, DONE): ")
        val status = readlnOrNull() ?: return

        val response = moveTaskUseCase.execute(
            MoveTaskRequestDto(projectId, taskId, status)
        )

        if (response.success) {
            println("Status updated")
        } else {
            println("Failed: ${response.errors}")
        }
    }

    private fun assignTask() {
        println("Project ID")
        val projectId = readlnOrNull() ?: return
        println("Task ID")
        val taskId = readlnOrNull() ?: return
        println("User ID")
        val userId = readlnOrNull() ?: return

        val response = assignTaskUseCase.execute(AssignTaskRequestDto(projectId, taskId, userId))

        if (response.success) {
            println("User assigned to task")
        } else {
            println("User not assigned. Errors: ${response.errors}")
        }
    }
}