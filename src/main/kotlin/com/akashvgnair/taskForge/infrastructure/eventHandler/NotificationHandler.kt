package com.akashvgnair.taskForge.infrastructure.eventHandler

import com.akashvgnair.taskForge.domain.events.DomainEvent
import com.akashvgnair.taskForge.domain.events.EventHandler

object NotificationHandler : EventHandler {
    override fun handle(event: DomainEvent) {
        println(event)
    }
}