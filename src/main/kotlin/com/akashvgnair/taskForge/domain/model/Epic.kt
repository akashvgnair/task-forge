package com.akashvgnair.taskForge.domain.model

import java.time.Instant

typealias EpicId = String

class Epic(override val id: EpicId, val title: String, val createdAt: Instant, val projectItems: List<ProjectItem>) :
    ProjectItem(id, title, createdAt) {

    override fun estimateEffort(): Int {
        return projectItems.sumOf { it.estimateEffort() }
    }

}