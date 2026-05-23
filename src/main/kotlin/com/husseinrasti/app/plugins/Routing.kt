package com.husseinrasti.app.plugins

import com.husseinrasti.app.features.auth.authRoutes
import com.husseinrasti.app.features.user.userRoutes
import com.husseinrasti.app.features.session.sessionRoutes
import io.ktor.server.application.*
import io.ktor.server.routing.*

fun Application.configureRouting() {
    routing {
        userRoutes()
        authRoutes()
        sessionRoutes()
    }
}