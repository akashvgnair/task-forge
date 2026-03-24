package com.akashvgnair.taskForge.application.usecases

interface UseCase<in REQUEST, out RESPONSE> {
    fun execute(request: REQUEST): RESPONSE
}