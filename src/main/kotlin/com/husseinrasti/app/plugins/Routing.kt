package com.husseinrasti.app.plugins

import com.husseinrasti.app.routes.authRoutes
import com.husseinrasti.app.routes.userRoutes
import com.husseinrasti.app.service.AuthService
import com.husseinrasti.app.service.UserService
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