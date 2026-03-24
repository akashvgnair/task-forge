package com.akashvgnair.taskForge.infrastructure.eventHandler

import com.akashvgnair.taskForge.domain.events.DomainEvent
import com.akashvgnair.taskForge.domain.events.EventHandler

object AuditLogHandler : EventHandler {
    private val logs: MutableList<DomainEvent> = mutableListOf()

    override fun handle(event: DomainEvent) {
        logs.add(event)
    }

    fun getLogs() = logs.toList()
}