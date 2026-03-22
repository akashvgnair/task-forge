package com.akashvgnair.taskForge.infrastructure.notifications

import com.akashvgnair.taskForge.domain.model.NotificationService

object ConsoleNotificationService : NotificationService {
    override fun notify(userId: String, message: String) {
        println("Printing the notification to console. $userId is notified with message as $message")
    }
}