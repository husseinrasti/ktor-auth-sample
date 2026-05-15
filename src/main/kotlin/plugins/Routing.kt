package plugins

import io.ktor.server.application.*
import io.ktor.server.response.respond
import io.ktor.server.response.respondText
import io.ktor.server.routing.*
import routes.userRoutes
import service.UserService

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