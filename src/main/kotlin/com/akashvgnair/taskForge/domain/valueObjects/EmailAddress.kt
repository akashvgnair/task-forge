package com.akashvgnair.taskForge.domain.valueObjects

data class EmailAddress(val value: String) {
    init {
        require(value.contains('@')) {
            "Email must contain @"
        }
        require(value.substringAfter('@').contains(".")) {
            "Email must have a domain with a dot"
        }
    }
}