package com.akashvgnair.taskForge.application.reports

abstract class ReportGenerator {
    abstract fun gatherData()
    abstract fun formatHeader(): String
    abstract fun formatBody(): String
    abstract fun formatFooter(): String

    fun generate(): String {
        val data = gatherData()
        val header = formatHeader()
        val body = formatBody()
        val footer = formatFooter()

        return """
            header =   $header
            body   =   $body
            footer =   $footer
        """.trimIndent()
    }
}