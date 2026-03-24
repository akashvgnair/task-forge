package com.akashvgnair.taskForge.infrastructure.persistence

import com.akashvgnair.taskForge.domain.model.Sprint
import com.akashvgnair.taskForge.domain.repositories.SprintRepository
import com.akashvgnair.taskForge.domain.valueObjects.SprintId

object InMemorySprintRepository : SprintRepository {
    private val sprintMap = mutableMapOf<SprintId, Sprint>()

    override fun save(item: Sprint) {
        sprintMap[item.id] = item
    }

    override fun findById(id: SprintId): Sprint? {
        return sprintMap[id]
    }

    override fun findAll(): List<Sprint> {
        return sprintMap.values.toList()
    }

    override fun delete(id: SprintId): Boolean {
        return sprintMap.remove(id) != null
    }
}