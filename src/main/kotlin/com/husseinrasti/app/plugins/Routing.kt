package com.husseinrasti.app.plugins

import com.husseinrasti.app.features.auth.authRoutes
import com.husseinrasti.app.features.user.userRoutes
import com.husseinrasti.app.features.auth.AuthService
import com.husseinrasti.app.features.user.UserService
import io.ktor.server.application.*
import io.ktor.server.routing.*

fun Application.configureRouting(
    userService: UserService,
    authService: AuthService
) {
    routing {
        userRoutes(userService)
        authRoutes(authService)
    }
}