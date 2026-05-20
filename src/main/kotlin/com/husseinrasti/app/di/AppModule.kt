package com.husseinrasti.app.di

import com.husseinrasti.app.config.AppConfig
import com.husseinrasti.app.features.user.UserRepository
import com.husseinrasti.app.security.TokenService
import com.husseinrasti.app.features.auth.AuthService
import com.husseinrasti.app.features.user.UserService
import io.ktor.server.application.Application

class AppModule(application: Application) {
    private val jwtConfig = AppConfig.jwt(application)

    val tokenService = TokenService(jwtConfig)
    val userRepository = UserRepository()
    val userService = UserService(userRepository)
    val authService = AuthService(
        userRepository = userRepository,
        tokenService = tokenService
    )
}