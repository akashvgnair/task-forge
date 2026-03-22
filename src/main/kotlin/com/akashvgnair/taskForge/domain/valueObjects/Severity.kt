package com.akashvgnair.taskForge.domain.valueObjects

enum class Severity(val effort: Int) {
    LOW(2),
    MEDIUM(4),
    HIGH(8),
    CRITICAL(16)
}