package com.akashvgnair.taskForge.domain.model

import com.akashvgnair.taskForge.domain.events.DomainEvent
import com.akashvgnair.taskForge.domain.events.TaskAssigned
import com.akashvgnair.taskForge.domain.events.TaskCreated
import com.akashvgnair.taskForge.domain.events.TaskDeleted
import com.akashvgnair.taskForge.domain.events.TaskDescriptionChanged
import com.akashvgnair.taskForge.domain.events.TaskDueDateChanged
import com.akashvgnair.taskForge.domain.events.TaskPriorityChanged
import com.akashvgnair.taskForge.domain.events.TaskStatusChanged
import com.akashvgnair.taskForge.domain.events.TaskTitleChanged
import com.akashvgnair.taskForge.domain.valueObjects.ProjectId
import com.akashvgnair.taskForge.domain.valueObjects.ProjectName
import com.akashvgnair.taskForge.domain.valueObjects.TaskId
import com.akashvgnair.taskForge.domain.valueObjects.UserId
import com.akashvgnair.taskForge.domain.valueObjects.task.TaskDescription
import com.akashvgnair.taskForge.domain.valueObjects.task.TaskPriority
import com.akashvgnair.taskForge.domain.valueObjects.task.TaskStatus
import com.akashvgnair.taskForge.domain.valueObjects.task.TaskTitle
import java.time.LocalDate

class Project(override val id: ProjectId, val name: ProjectName) : Entity<ProjectId>(id) {
    private val tasks: MutableMap<TaskId, Task> = mutableMapOf()
    private val events: MutableList<DomainEvent> = mutableListOf()

    fun pullEvents(): List<DomainEvent> {
        val eventList = events.toList()
        events.clear()
        return eventList
    }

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
        events.add(TaskCreated(task.id, id, task.title))
        return task
    }

    fun removeTask(taskId: TaskId): Boolean {
        val task = tasks.remove(taskId)
        if (task != null) {
            events.add(TaskDeleted(taskId))
            return true
        }
        return false
    }

    fun getTaskById(taskId: TaskId): Task? = tasks[taskId]

    fun getAllTasks(): List<Task> = tasks.values.toList()

    fun moveTaskStatus(taskId: TaskId, newStatus: TaskStatus): Task? {
        val task = tasks[taskId] ?: return null
        val oldStatus = task.status
        when (newStatus) {
            TaskStatus.TODO -> task.moveToTodo()
            TaskStatus.IN_PROGRESS -> task.moveToInprogress()
            TaskStatus.IN_REVIEW -> task.moveToInReview()
            TaskStatus.DONE -> task.moveToDone()
        }
        tasks[taskId] = task
        events.add(TaskStatusChanged(taskId, oldStatus, newStatus))
        return task
    }

    fun moveTaskPriority(taskId: TaskId, newPriority: TaskPriority): Task? {
        val task = tasks[taskId] ?: return null
        val oldPriority = task.priority
        task.changePriority(newPriority)
        events.add(TaskPriorityChanged(taskId, oldPriority, newPriority))
        return task
    }

    fun updateTaskTitle(taskId: TaskId, newTitle: TaskTitle): Task? {
        val task = tasks[taskId] ?: return null
        val oldTitle = task.title
        task.changeTitle(newTitle)
        events.add(TaskTitleChanged(taskId, oldTitle, newTitle))
        return task
    }

    fun updateTaskDescription(taskId: TaskId, newDescription: TaskDescription): Task? {
        val task = tasks[taskId] ?: return null
        val oldDescription = task.description
        task.changeDescription(newDescription)
        events.add(TaskDescriptionChanged(taskId, oldDescription, newDescription))
        return task
    }

    fun updateTaskDueDate(taskId: TaskId, newDueDate: LocalDate?): Task? {
        val task = tasks[taskId] ?: return null
        val oldDueDate = task.dueDate
        task.changeDueDate(newDueDate)
        tasks[taskId] = task
        events.add(TaskDueDateChanged(taskId, oldDueDate, newDueDate))
        return task
    }

    fun assignUserToTask(taskId: TaskId, userId: UserId): Task? {
        val task = tasks[taskId] ?: return null
        task.assign(userId)
        events.add(TaskAssigned(taskId, userId))
        return task
    }
}