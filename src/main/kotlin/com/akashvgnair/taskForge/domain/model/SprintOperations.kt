package com.akashvgnair.taskForge.domain.model

import com.akashvgnair.taskForge.domain.valueObjects.SprintId
import com.akashvgnair.taskForge.domain.valueObjects.SprintResult
import com.akashvgnair.taskForge.domain.valueObjects.TaskId
import java.time.LocalDate

interface SprintOperations {
    fun createSprint(name: String, description: String, startDate: LocalDate, endDate: LocalDate): SprintResult<Sprint>
    fun addTaskToSprint(taskId: TaskId, sprintId: SprintId): SprintResult<Boolean>
    fun removeSprint(sprintId: SprintId): SprintResult<Boolean>
}