package com.akashvgnair.taskForge.domain.events

interface EventHandler {
    fun handle(event: DomainEvent)
}