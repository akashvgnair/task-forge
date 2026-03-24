package com.akashvgnair.taskForge.infrastructure.eventHandler

import com.akashvgnair.taskForge.domain.events.DomainEvent
import com.akashvgnair.taskForge.domain.events.EventHandler
import com.akashvgnair.taskForge.domain.valueObjects.EventType

object MetricHandler : EventHandler {
    private val metricMap: MutableMap<EventType, Int> = mutableMapOf()

    override fun handle(event: DomainEvent) {
        metricMap[event.eventType] = metricMap.getOrDefault(event.eventType, 0) + 1
    }

    fun getMetrics() = metricMap.toMap()
}