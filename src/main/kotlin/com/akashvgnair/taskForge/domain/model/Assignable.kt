package com.akashvgnair.taskForge.domain.model

import com.akashvgnair.taskForge.domain.valueObjects.UserId

interface Assignable {
    fun assign(userId: UserId)
    fun unassign()
}

fun List<Assignable>.assignAll(userId: UserId) {
    this.forEach {
        it.assign(userId)
    }
}


fun List<Assignable>.unAssignAll() {
    this.forEach {
        it.unassign()
    }
}