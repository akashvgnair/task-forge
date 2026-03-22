package com.akashvgnair.taskForge.domain.model

interface Assignable {
    fun assign(userId: String)
    fun unassign()
}

fun List<Assignable>.assignAll(userId: String) {
    this.forEach {
        it.assign(userId)
    }
}


fun List<Assignable>.unAssignAll() {
    this.forEach {
        it.unassign()
    }
}