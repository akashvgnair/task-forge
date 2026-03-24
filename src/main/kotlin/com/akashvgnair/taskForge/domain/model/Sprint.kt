package com.akashvgnair.taskForge.domain.model

import com.akashvgnair.taskForge.domain.valueObjects.SprintId
import com.akashvgnair.taskForge.domain.valueObjects.TaskId
import java.time.LocalDate
import java.util.UUID

class Sprint private constructor(
    val id: SprintId,
    var name: String,
    val description: String,
    var startDate: LocalDate,
    var endDate: LocalDate,
    initialTaskIds: List<TaskId>
) {
    private val taskIds = initialTaskIds.toMutableList()

    fun getTaskIds(): List<TaskId> = taskIds.toList()

    fun addTask(taskId: TaskId) {
        taskIds.add(taskId)
    }

    fun removeTask(taskId: TaskId): Boolean {
        return taskIds.remove(taskId)
    }

    override fun toString(): String {
        return "Sprint(id='$id', name='$name', startDate=$startDate, endDate=$endDate, taskIds=${taskIds.toList()})"
    }

    override fun equals(other: Any?): Boolean {
        if (this === other) return true
        if (javaClass != other?.javaClass) return false

        other as Sprint

        return id == other.id
    }

    override fun hashCode(): Int {
        return id.hashCode()
    }

    companion object {
        fun from(
            name: String,
            description: String,
            startDate: LocalDate,
            endDate: LocalDate,
            taskIds: List<TaskId> = emptyList()
        ): Sprint {
            val id = UUID.randomUUID().toString()
            return Sprint(SprintId(id), name, description, startDate, endDate, taskIds)
        }
    }
}