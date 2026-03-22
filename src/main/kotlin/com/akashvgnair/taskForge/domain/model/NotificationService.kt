package com.akashvgnair.taskForge.domain.model

interface NotificationService {
    fun notify(userId: String, message: String)
}