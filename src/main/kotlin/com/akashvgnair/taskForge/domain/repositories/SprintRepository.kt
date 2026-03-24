package com.akashvgnair.taskForge.domain.repositories

import com.akashvgnair.taskForge.domain.model.Sprint
import com.akashvgnair.taskForge.domain.valueObjects.SprintId

interface SprintRepository : Repository<Sprint, SprintId> {
    override fun save(item: Sprint)
    override fun findById(id: SprintId): Sprint?
    override fun findAll(): List<Sprint>
    override fun delete(id: SprintId): Boolean
}