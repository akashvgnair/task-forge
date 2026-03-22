package com.akashvgnair.taskForge.domain.model

import java.time.Instant

abstract class ProjectItem(open val id: String, title: String, createdAt: Instant) {
    abstract fun estimateEffort(): Int
}

fun List<ProjectItem>.totalEfforts(): Int {
    return this.sumOf { it.estimateEffort() }
}