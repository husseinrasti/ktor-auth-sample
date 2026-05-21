package com.husseinrasti.app

import com.husseinrasti.app.config.AppConfig
import com.husseinrasti.app.database.DatabaseFactory
import com.husseinrasti.app.di.AppModule
import com.husseinrasti.app.plugins.configureJWT
import com.husseinrasti.app.plugins.configureLogging
import io.ktor.server.application.Application
import com.husseinrasti.app.plugins.configureRouting
import com.husseinrasti.app.plugins.configureSerialization
import com.husseinrasti.app.plugins.configureStatusPage

fun Application.module() {

    val dbConfig = AppConfig.database(this)
    DatabaseFactory.init(dbConfig)

    val appModule = AppModule(this)

    // Plugins
    configureLogging()
    configureStatusPage()
    configureSerialization()
    configureJWT(AppConfig.jwt(this))

    // Routing
    configureRouting(
        userService = appModule.userService,
        authService = appModule.authService,
        tokenService = appModule.tokenService,
    )
}