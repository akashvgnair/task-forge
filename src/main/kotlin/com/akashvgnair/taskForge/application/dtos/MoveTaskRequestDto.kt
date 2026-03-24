package com.akashvgnair.taskForge.application.dtos

data class MoveTaskRequestDto(val projectId: String, val taskId: String, val newStatus: String)