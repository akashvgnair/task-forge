package com.akashvgnair.taskForge.infrastructure.persistence

import com.akashvgnair.taskForge.domain.model.Project
import com.akashvgnair.taskForge.domain.repositories.ProjectRepository
import com.akashvgnair.taskForge.domain.valueObjects.ProjectId

object InMemoryProjectRepository : ProjectRepository {
    private val projects: MutableMap<ProjectId, Project> = mutableMapOf()

    override fun save(item: Project) {
        projects[item.id] = item
    }

    override fun findById(id: ProjectId): Project? {
        return projects[id]
    }

    override fun findAll(): List<Project> {
        return projects.values.toList()
    }

    override fun delete(id: ProjectId): Boolean {
        return projects.remove(id) != null
    }
}