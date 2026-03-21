package com.akashvgnair.taskForge.domain.valueObjects

sealed class ValidationResult {
    class Success: ValidationResult()
    class Failure(val errors: List<String>): ValidationResult()
}