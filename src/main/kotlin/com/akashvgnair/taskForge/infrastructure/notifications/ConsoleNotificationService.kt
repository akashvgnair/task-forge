package com.akashvgnair.taskForge.infrastructure.notifications

import com.akashvgnair.taskForge.domain.model.NotificationService
import com.akashvgnair.taskForge.domain.valueObjects.UserId

object ConsoleNotificationService : NotificationService {
    override fun notify(userId: UserId, message: String) {
        println("Printing the notification to console. ${userId.value} is notified with message as $message")
    }
}