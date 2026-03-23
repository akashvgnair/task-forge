package com.akashvgnair.taskForge

import com.akashvgnair.taskForge.domain.model.Project
import com.akashvgnair.taskForge.domain.model.Task
import com.akashvgnair.taskForge.domain.valueObjects.EmailAddress
import com.akashvgnair.taskForge.domain.valueObjects.ProjectId
import com.akashvgnair.taskForge.domain.valueObjects.ProjectName
import com.akashvgnair.taskForge.domain.valueObjects.UserId
import com.akashvgnair.taskForge.domain.valueObjects.task.TaskDescription
import com.akashvgnair.taskForge.domain.valueObjects.task.TaskStatus
import com.akashvgnair.taskForge.domain.valueObjects.task.TaskTitle

import java.util.UUID

fun main() {
    val project = Project(ProjectId(UUID.randomUUID().toString()), ProjectName("Project 1"))
    val taskName1 = TaskTitle("Task 1")
    val taskName2 = TaskTitle("Task 1")
    println(taskName1 == taskName2)


    try {
        TaskTitle("")
    } catch (exception: Exception) {
        println(exception.message)
    }

    try {
        EmailAddress("invalid")
    } catch (exception: Exception) {
        println(exception.message)
    }

    project.addTask(TaskTitle("Task 1"), TaskDescription("Task 1 description"))
    try {
        project.addTask(TaskTitle("Task 1"), TaskDescription("Task 1 description"))
    } catch (exception: Exception) {
        println(exception.message)
    }


    for (i in 2..100) {
        project.addTask(TaskTitle("Task $i"), TaskDescription("Task $i description"))
    }

    val tasks = project.getAllTasks()
    val task = tasks.first()
    println(tasks.size)

    try {
        project.addTask(TaskTitle("Task 101"), TaskDescription("Task 101 description"))
    } catch (exception: Exception) {
        println("Inside")
        println(exception.message)
    }
    val userId = UserId(UUID.randomUUID().toString())

    project.assignUserToTask(task.id, userId)
    println(task)

    project.moveTaskStatus(task.id, TaskStatus.IN_PROGRESS)
    println(task.status)


    val sameId = ProjectId(UUID.randomUUID().toString())
    val project1 = Project(sameId, ProjectName("Project Alpha"))
    val project2 = Project(sameId, ProjectName("Project Beta"))
    println(project1 == project2)


}