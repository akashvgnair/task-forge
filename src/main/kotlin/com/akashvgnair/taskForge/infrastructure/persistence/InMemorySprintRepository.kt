package com.akashvgnair.taskForge.infrastructure.persistence

import com.akashvgnair.taskForge.domain.model.Sprint
import com.akashvgnair.taskForge.domain.model.SprintId
import com.akashvgnair.taskForge.domain.repositories.SprintRepository

object InMemorySprintRepository : SprintRepository {
    private val sprintMap = mutableMapOf<SprintId, Sprint>()

    override fun save(sprint: Sprint) {
        sprintMap[sprint.id] = sprint
    }

    override fun findById(id: SprintId): Sprint? {
        return sprintMap[id]
    }

    override fun findAll(): List<Sprint> {
        return sprintMap.values.toList()
    }

    override fun delete(sprint: Sprint): Boolean {
        return sprintMap.remove(sprint.id) != null
    }
}