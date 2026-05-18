package com.husseinrasti.app.di

import com.husseinrasti.app.config.AppConfig
import com.husseinrasti.app.database.DatabaseFactory
import com.husseinrasti.app.features.user.UserRepository
import com.husseinrasti.app.security.JwtService
import com.husseinrasti.app.features.auth.AuthService
import com.husseinrasti.app.features.user.UserService
import io.ktor.server.application.Application

class AppModule(application: Application) {
    private val dataSource = DatabaseFactory.init()
    private val connection = dataSource.connection

    private val jwtConfig = AppConfig.jwt(application)

    val jwtService = JwtService(jwtConfig)
    val userRepository = UserRepository(connection)
    val userService = UserService(userRepository)
    val authService = AuthService(
        userRepository = userRepository,
        jwtService = jwtService
    )
}