package com.husseinrasti.app.plugins

import com.husseinrasti.app.routes.userRoutes
import com.husseinrasti.app.service.UserService
import io.ktor.server.application.*
import io.ktor.server.response.respond
import io.ktor.server.response.respondText
import io.ktor.server.routing.*

fun Application.configureRouting() {

    val userService = UserService()

    routing {
        get("/") {
            call.respondText("Hello World!")
        }

        get("/health") {
            call.respond(mapOf("status" to "UP"))
        }

        userRoutes(userService)
    }
}