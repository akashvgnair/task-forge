package com.akashvgnair.taskForge.application.dtos

data class CreateProjectResponseDto(val projectId: String, val success: Boolean, val errors: List<String>)
