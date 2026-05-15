package module

import io.ktor.server.application.Application
import plugins.configureRouting
import plugins.configureSerialization

fun Application.module() {
    configureRouting()
    configureSerialization()
}