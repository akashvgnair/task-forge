package com.akashvgnair.taskForge.domain.model

import com.akashvgnair.taskForge.domain.valueObjects.UserId

interface NotificationService {
    fun notify(userId: UserId, message: String)
}