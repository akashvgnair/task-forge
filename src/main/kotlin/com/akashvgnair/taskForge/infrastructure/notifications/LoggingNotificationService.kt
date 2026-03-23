package com.akashvgnair.taskForge.infrastructure.notifications

import com.akashvgnair.taskForge.domain.model.NotificationService
import com.akashvgnair.taskForge.domain.valueObjects.UserId

object LoggingNotificationService : NotificationService {
    private val logs = mutableListOf<String>()
    override fun notify(userId: UserId, message: String) {
        logs.add("[${userId.value}]: $message")
    }

    fun getLogs(): List<String> = logs.toList()
}