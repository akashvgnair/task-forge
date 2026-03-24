package com.akashvgnair.taskForge.application.dtos

data class CreateTaskResponseDto(val taskId: String?, val success: Boolean, val errors: List<String>)
