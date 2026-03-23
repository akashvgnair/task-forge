package com.akashvgnair.taskForge.domain.model

import com.akashvgnair.taskForge.domain.valueObjects.task.TaskTitle
import java.time.Instant

abstract class ProjectItem<ID>(override val id: ID, title: TaskTitle, createdAt: Instant) : Entity<ID>(id) {
    abstract fun estimateEffort(): Int
}

fun <ID> List<ProjectItem<ID>>.totalEfforts(): Int {
    return this.sumOf { it.estimateEffort() }
}