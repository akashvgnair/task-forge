package com.akashvgnair.taskForge.application.validation

import com.akashvgnair.taskForge.domain.model.Task
import com.akashvgnair.taskForge.domain.valueObjects.UserId
import com.akashvgnair.taskForge.domain.valueObjects.ValidationResult
import com.akashvgnair.taskForge.domain.valueObjects.task.TaskDescription
import com.akashvgnair.taskForge.domain.valueObjects.task.TaskPriority
import com.akashvgnair.taskForge.domain.valueObjects.task.TaskStatus
import com.akashvgnair.taskForge.domain.valueObjects.task.TaskTitle
import java.time.LocalDate

object TaskValidator {
    private const val MAX_TASK_DESCRIPTION_LENGTH = 500

    fun validateTaskCreation(title: TaskTitle, description: TaskDescription): ValidationResult {
        val errors = mutableListOf<String>()
        this.validateTitleNotBlank(title, errors)
        this.validateDescriptionNotBlank(description, errors)
        this.validateDescriptionMaxLength(description, errors)
        if (errors.isNotEmpty()) {
            return ValidationResult.Failure(errors.toList())
        }
        return ValidationResult.Success()
    }

    private fun validateTitleNotBlank(title: TaskTitle, errors: MutableList<String>) {
        if (title.value.isBlank()) {
            errors.add("Task Cannot be blank")
        }
    }

    private fun validateDescriptionNotBlank(description: TaskDescription, errors: MutableList<String>) {
        if (description.value.isBlank()) {
            errors.add("Description cannot be blank")
        }
    }

    private fun validateDescriptionMaxLength(description: TaskDescription, errors: MutableList<String>) {
        if (description.value.length > MAX_TASK_DESCRIPTION_LENGTH) {
            errors.add("Description must be under 500 characters")
        }
    }

    fun validateTitleChange(oldVal: TaskTitle, newVal: TaskTitle): ValidationResult {
        val errors = mutableListOf<String>()
        if (oldVal == newVal) {
            errors.add("Title cannot be same")
        }
        validateTitleNotBlank(newVal, errors)
        if (errors.isNotEmpty()) {
            return ValidationResult.Failure(errors.toList())
        }

        return ValidationResult.Success()
    }

    fun validateDueDateChange(oldVal: LocalDate?, newVal: LocalDate?): ValidationResult {
        val errors: MutableList<String> = mutableListOf()
        if (oldVal == null && newVal == null) {
            errors.add("Task cannot be unassigned when it is already not assigned")
        }
        if (errors.isNotEmpty()) {
            return ValidationResult.Failure(errors)
        }
        return ValidationResult.Success()
    }


    fun validateDescriptionChange(oldVal: TaskDescription, newVal: TaskDescription): ValidationResult {
        val errors = mutableListOf<String>()

        if (oldVal == newVal) {
            errors.add("Description cannot be same")
        }
        validateDescriptionNotBlank(newVal, errors)
        validateDescriptionMaxLength(newVal, errors)

        if (errors.isNotEmpty()) {
            return ValidationResult.Failure(errors.toList())
        }

        return ValidationResult.Success()
    }

    fun validateStatusChange(oldVal: TaskStatus, newVal: TaskStatus): ValidationResult {
        val errors = mutableListOf<String>()
        if (oldVal == newVal) {
            errors.add("Status cannot be the same")
        }

        when (oldVal) {
            TaskStatus.TODO -> {
                if (newVal != TaskStatus.IN_PROGRESS) {
                    errors.add("Status can only move from TODO to IN_PROGRESS")
                }
            }

            TaskStatus.IN_PROGRESS -> {
                if (newVal != TaskStatus.IN_REVIEW) {
                    errors.add("Status can only move from IN_PROGRESS to IN_REVIEW")
                }
            }

            TaskStatus.IN_REVIEW -> {
                if (newVal !in listOf(TaskStatus.IN_PROGRESS, TaskStatus.DONE)) {
                    errors.add("Status can only move from IN_REVIEW to IN_PROGRESS or DONE")
                }
            }

            TaskStatus.DONE -> {
                if (newVal != TaskStatus.TODO) {
                    errors.add("Status can only move from DONE to TODO")
                }
            }
        }

        if (errors.isNotEmpty()) {
            return ValidationResult.Failure(errors.toList())
        }

        return ValidationResult.Success()
    }

    fun validatePriorityChange(oldVal: TaskPriority, newVal: TaskPriority): ValidationResult {
        val errors = mutableListOf<String>()
        if (oldVal == newVal) {
            errors.add("Priority cannot be the same")
        }

        if (errors.isNotEmpty()) {
            return ValidationResult.Failure(errors.toList())
        }

        return ValidationResult.Success()
    }

    fun validateAssigneeChange(oldVal: UserId?, newVal: UserId): ValidationResult {
        val errors = mutableListOf<String>()
        if (oldVal == newVal) {
            errors.add("Assignee cannot be the same")
        }
        if (errors.isNotEmpty()) {
            return ValidationResult.Failure(errors.toList())
        }

        return ValidationResult.Success()
    }

    fun validateTask(task: Task): ValidationResult {
        val errors = mutableListOf<String>()
        this.validateTitleNotBlank(task.title, errors)
        this.validateDescriptionNotBlank(task.description, errors)
        this.validateDescriptionMaxLength(task.description, errors)
        if (errors.isNotEmpty()) {
            return ValidationResult.Failure(errors.toList())
        }
        return ValidationResult.Success()
    }
}