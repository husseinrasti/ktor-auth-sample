package plugins

import io.ktor.server.application.*
import io.ktor.server.request.receive
import io.ktor.server.response.respond
import io.ktor.server.response.respondText
import io.ktor.server.routing.*
import model.CreateUserRequest

fun Application.configureRouting() {
    routing {
        get("/") {
            call.respondText("Hello World!")
        }

        get("/health") {
            call.respond(mapOf("status" to "UP"))
        }

        post("/users") {
            val request = call.receive<CreateUserRequest>()

            call.respond(
                mapOf(
                    "message" to "User Created",
                    "user" to request,
                )
            )
        }
    }
}