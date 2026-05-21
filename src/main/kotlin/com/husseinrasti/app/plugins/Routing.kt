package com.husseinrasti.app.plugins

import com.husseinrasti.app.features.auth.authRoutes
import com.husseinrasti.app.features.user.userRoutes
import com.husseinrasti.app.features.auth.AuthService
import com.husseinrasti.app.features.session.sessionRoutes
import com.husseinrasti.app.features.user.UserService
import com.husseinrasti.app.security.TokenService
import io.ktor.server.application.*
import io.ktor.server.routing.*

fun Application.configureRouting(
    userService: UserService,
    authService: AuthService,
    tokenService: TokenService,
) {
    routing {
        userRoutes(userService)
        authRoutes(authService)
        sessionRoutes(tokenService)
    }
}