package com.akashvgnair.taskForge.domain.repositories

import com.akashvgnair.taskForge.domain.model.Sprint
import com.akashvgnair.taskForge.domain.model.SprintId

interface SprintRepository {
    fun save(sprint: Sprint)
    fun findById(id: SprintId): Sprint?
    fun findAll(): List<Sprint>
    fun delete(sprint: Sprint): Boolean
}