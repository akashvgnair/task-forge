package com.akashvgnair.taskForge.domain.model

import com.akashvgnair.taskForge.domain.valueObjects.Severity
import java.time.Instant

typealias BugId = String

class Bug(
    override val id: BugId,
    val title: String,
    val createdAt: Instant,
    initialSeverity: Severity,
    initialUserId: String? = null
) : Assignable,
    ProjectItem(id, title, createdAt) {
    var userId = initialUserId
        private set
    var severity = initialSeverity
        private set

    fun changeSeverity(newSeverity: Severity) {
        severity = newSeverity
    }

    override fun estimateEffort(): Int {
        return severity.effort
    }

    override fun assign(userId: String) {
        this@Bug.userId = userId
    }

    override fun unassign() {
        userId = null
    }
}