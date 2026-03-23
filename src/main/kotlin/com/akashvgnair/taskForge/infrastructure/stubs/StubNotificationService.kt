package com.akashvgnair.taskForge.infrastructure.stubs

import com.akashvgnair.taskForge.domain.model.NotificationService
import com.akashvgnair.taskForge.domain.valueObjects.UserId

class StubNotificationService : NotificationService {
    val calls: MutableList<String> = mutableListOf()
    override fun notify(userId: UserId, message: String) {
        calls.add("[${userId.value}]: $message")
    }
}