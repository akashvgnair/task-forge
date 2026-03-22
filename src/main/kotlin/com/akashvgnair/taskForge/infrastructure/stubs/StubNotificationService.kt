package com.akashvgnair.taskForge.infrastructure.stubs

import com.akashvgnair.taskForge.domain.model.NotificationService

class StubNotificationService : NotificationService {
    val calls: MutableList<String> = mutableListOf()
    override fun notify(userId: String, message: String) {
        calls.add("[$userId]: $message")
    }
}