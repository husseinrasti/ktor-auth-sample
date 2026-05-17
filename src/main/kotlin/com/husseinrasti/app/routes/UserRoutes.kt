package com.husseinrasti.app.routes

import com.husseinrasti.app.model.UserResponse
import com.husseinrasti.app.security.JwtUtils
import com.husseinrasti.app.service.UserService
import io.ktor.http.HttpStatusCode
import io.ktor.server.auth.authenticate
import io.ktor.server.auth.jwt.JWTPrincipal
import io.ktor.server.auth.principal
import io.ktor.server.response.*
import io.ktor.server.routing.*

fun Route.userRoutes(userService: UserService) {

    authenticate {
        route("/users") {
            get("/me") {
                val principal = call.principal<JWTPrincipal>()

                val userId = JwtUtils.getUserIdFromToken(principal)
                    ?: return@get call.respond(HttpStatusCode.Unauthorized)

                val user = userService.findById(userId)
                    ?: return@get call.respond(HttpStatusCode.NotFound)

                call.respond(
                    status = HttpStatusCode.OK,
                    message = UserResponse(
                        name = user.name,
                        email = user.email,
                    )
                )
            }
        }
    }
}
