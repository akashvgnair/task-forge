package com.akashvgnair.taskForge.application.validation

import com.akashvgnair.taskForge.domain.valueObjects.SprintResult
import java.time.LocalDate

object SprintValidator {
    fun validateCreateSprint(
        name: String,
        description: String,
        startDate: LocalDate,
        endDate: LocalDate
    ): SprintResult<Boolean> {
        val errors = mutableListOf<String>()
        if (name.isBlank()) {
            errors.add("Name of the sprint cannot be blank")
        }
        if (description.isBlank()) {
            errors.add("Description of a sprint cannot be blank")
        }
        if (endDate.isBefore(startDate)) {
            errors.add("End date of the Sprint should be after the start date")
        }
        if (errors.isNotEmpty()) {
            return SprintResult.Failure(errors)
        }
        return SprintResult.Success(true)
    }



}