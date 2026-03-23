package com.akashvgnair.taskForge.application.services

import com.akashvgnair.taskForge.application.validation.SprintValidator
import com.akashvgnair.taskForge.domain.model.Sprint
import com.akashvgnair.taskForge.domain.model.SprintId
import com.akashvgnair.taskForge.domain.model.SprintOperations
import com.akashvgnair.taskForge.domain.model.Task
import com.akashvgnair.taskForge.domain.model.TaskOperations
import com.akashvgnair.taskForge.domain.repositories.SprintRepository
import com.akashvgnair.taskForge.domain.valueObjects.SprintResult
import com.akashvgnair.taskForge.domain.valueObjects.TaskId
import com.akashvgnair.taskForge.domain.valueObjects.task.TaskResult
import java.time.LocalDate

class SprintService(private val sprintRepository: SprintRepository, private val taskOperations: TaskOperations) :
    SprintOperations {
    private val sprintNotFound = "Sprint not found."

    override fun createSprint(
        name: String,
        description: String,
        startDate: LocalDate,
        endDate: LocalDate
    ): SprintResult<Sprint> {
        when (val result = SprintValidator.validateCreateSprint(name, description, startDate, endDate)) {
            is SprintResult.Failure<*> -> return SprintResult.Failure(result.errors)
            is SprintResult.Success<*> -> {
                val sprint = Sprint.from(name, description, startDate, endDate)
                sprintRepository.save(sprint)
                return SprintResult.Success(sprint)
            }
        }
    }

    override fun addTaskToSprint(
        taskId: TaskId,
        sprintId: SprintId
    ): SprintResult<Boolean> {
        when (val taskResult = taskOperations.getTask(taskId)) {
            is TaskResult.Failure<Task> -> return SprintResult.Failure(taskResult.errors)
            is TaskResult.Success<Task> -> {
                val sprint = sprintRepository.findById(sprintId) ?: return SprintResult.Failure(listOf(sprintNotFound))
                sprint.addTask(taskResult.result.id)
                sprintRepository.save(sprint)
                return SprintResult.Success(true)
            }
        }
    }

    override fun removeSprint(sprintId: SprintId): SprintResult<Boolean> {
        val sprint = sprintRepository.findById(sprintId) ?: return SprintResult.Failure(listOf(sprintNotFound))
        val sprintResult = sprintRepository.delete(sprint)
        return SprintResult.Success(sprintResult)
    }

    fun getSprint(sprintId: SprintId): SprintResult<Sprint> {
        val sprint = sprintRepository.findById(sprintId) ?: return SprintResult.Failure(listOf(sprintNotFound))
        return SprintResult.Success(sprint)
    }

    fun getAllSprints(): SprintResult<List<Sprint>> {
        val sprints = sprintRepository.findAll()
        return SprintResult.Success(sprints)
    }

}