package com.akashvgnair.taskForge.domain.model

import com.akashvgnair.taskForge.domain.valueObjects.ProjectId
import com.akashvgnair.taskForge.domain.valueObjects.ProjectName
import com.akashvgnair.taskForge.domain.valueObjects.TaskId
import com.akashvgnair.taskForge.domain.valueObjects.UserId
import com.akashvgnair.taskForge.domain.valueObjects.task.TaskDescription
import com.akashvgnair.taskForge.domain.valueObjects.task.TaskPriority
import com.akashvgnair.taskForge.domain.valueObjects.task.TaskStatus
import com.akashvgnair.taskForge.domain.valueObjects.task.TaskTitle
import java.time.LocalDate

class Project(override val id: ProjectId, name: ProjectName) : Entity<ProjectId>(id) {
    private val tasks: MutableMap<TaskId, Task> = mutableMapOf()

    fun addTask(title: TaskTitle, description: TaskDescription): Task {
        require(tasks.size < 100) {
            "A project can have maximum 100 tasks"
        }
        require(tasks.values.none() {
            it.title == title
        }) {
            "Task in a project with the same title exist"
        }
        val task = Task.from(title, description)
        tasks[task.id] = task
        return task
    }

    fun removeTask(taskId: TaskId): Boolean {
        return tasks.remove(taskId) != null
    }

    fun getTaskById(taskId: TaskId): Task? = tasks[taskId]

    fun getAllTasks(): List<Task> = tasks.values.toList()

    fun moveTaskStatus(taskId: TaskId, newStatus: TaskStatus): Task? {
        val task = tasks[taskId] ?: return null
        task.changeStatus(newStatus)
        tasks[taskId] = task
        return task
    }

    fun moveTaskPriority(taskId: TaskId, newPriority: TaskPriority): Task? {
        val task = tasks[taskId] ?: return null
        task.changePriority(newPriority)
        return task
    }

    fun updateTaskTitle(taskId: TaskId, newTitle: TaskTitle): Task? {
        val task = tasks[taskId] ?: return null
        task.changeTitle(newTitle)
        return task
    }

    fun updateTaskDescription(taskId: TaskId, newDescription: TaskDescription): Task? {
        val task = tasks[taskId] ?: return null
        task.changeDescription(newDescription)
        return task
    }

    fun updateTaskDueDate(taskId: TaskId, newDueDate: LocalDate): Task? {
        val task = tasks[taskId] ?: return null
        task.changeDueDate(newDueDate)
        tasks[taskId] = task
        return task
    }

    fun assignUserToTask(taskId: TaskId, userId: UserId): Task? {
        val task = tasks[taskId] ?: return null
        task.assign(userId)
        return task
    }
}