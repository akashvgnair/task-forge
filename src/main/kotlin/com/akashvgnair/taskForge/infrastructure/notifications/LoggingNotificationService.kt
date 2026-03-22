package com.akashvgnair.taskForge.infrastructure.notifications

import com.akashvgnair.taskForge.domain.model.NotificationService

object LoggingNotificationService: NotificationService {
    private val logs = mutableListOf<String>()
    override fun notify(userId: String, message: String) {
        logs.add("[$userId]: $message")
    }
    fun getLogs(): List<String> = logs.toList()
}