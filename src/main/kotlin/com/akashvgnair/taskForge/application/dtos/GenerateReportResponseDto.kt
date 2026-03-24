package com.akashvgnair.taskForge.application.dtos

data class GenerateReportResponseDto(val report: String?, val success: Boolean, val errors: List<String>)
