package com.husseinrasti.app

import com.husseinrasti.app.config.databaseConfig
import com.husseinrasti.app.database.DatabaseFactory
import com.husseinrasti.app.plugins.configureJWT
import com.husseinrasti.app.plugins.configureKoin
import com.husseinrasti.app.plugins.configureLogging
import io.ktor.server.application.Application
import com.husseinrasti.app.plugins.configureRouting
import com.husseinrasti.app.plugins.configureSerialization
import com.husseinrasti.app.plugins.configureStatusPage

fun Application.module() {

    DatabaseFactory.init(databaseConfig())

    // DI
    configureKoin()

    // Plugins
    configureLogging()
    configureStatusPage()
    configureSerialization()
    configureJWT()

    // Routing
    configureRouting()
}