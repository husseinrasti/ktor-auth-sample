package com.husseinrasti.app

import com.husseinrasti.app.database.DatabaseFactory
import com.husseinrasti.app.plugins.configureJWT
import com.husseinrasti.app.plugins.configureLogging
import io.ktor.server.application.Application
import com.husseinrasti.app.plugins.configureRouting
import com.husseinrasti.app.plugins.configureSerialization
import com.husseinrasti.app.plugins.configureStatusPage
import com.husseinrasti.app.repository.UserRepository
import com.husseinrasti.app.security.JwtService
import com.husseinrasti.app.service.AuthService
import com.husseinrasti.app.service.UserService

fun Application.module() {
    val dataSource = DatabaseFactory.init()
    val connection = dataSource.connection

    val jwtService = JwtService()
    val userRepository = UserRepository(connection)
    val userService = UserService(userRepository)
    val authService = AuthService(
        userRepository = userRepository,
        jwtService = jwtService
    )

    // Plugins
    configureLogging()
    configureStatusPage()
    configureSerialization()
    configureJWT()

    // Routing
    configureRouting(
        userService = userService,
        authService = authService
    )
}