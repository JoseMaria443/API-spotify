package org.example

import io.ktor.server.engine.*
import io.ktor.server.netty.*
import org.example.data.DatabaseFactory
import org.example.plugins.configureRouting
import org.example.plugins.configureSerialization

fun main() {
    embeddedServer(Netty, port = 8080, host = "0.0.0.0") {
        DatabaseFactory.init()
        configureSerialization()
        configureRouting()
    }.start(wait = true)
}