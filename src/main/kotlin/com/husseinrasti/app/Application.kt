package com.husseinrasti.app

import io.ktor.server.application.Application
import com.husseinrasti.app.plugins.configureRouting
import com.husseinrasti.app.plugins.configureSerialization

fun Application.module() {
    configureSerialization()
    configureRouting()
}