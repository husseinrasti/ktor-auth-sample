package com.husseinrasti.app

import com.husseinrasti.app.database.DatabaseFactory
import io.ktor.server.application.Application
import com.husseinrasti.app.plugins.configureRouting
import com.husseinrasti.app.plugins.configureSerialization
import com.husseinrasti.app.repository.UserRepository
import com.husseinrasti.app.service.UserService

fun Application.module() {

    val dataSource = DatabaseFactory.init()
    val connection = dataSource.connection

    val userRepository = UserRepository(connection)
    val userService = UserService(userRepository)

    configureSerialization()
    configureRouting(userService)
}