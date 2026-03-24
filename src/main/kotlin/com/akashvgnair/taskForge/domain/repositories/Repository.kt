package com.akashvgnair.taskForge.domain.repositories

interface Repository<T, in ID> {
    fun save(item: T)
    fun findById(id: ID): T?
    fun findAll(): List<T>
    fun delete(id: ID): Boolean
}