package com.husseinrasti.app.features.user

import com.husseinrasti.app.security.JwtUtils
import io.ktor.http.HttpStatusCode
import io.ktor.server.auth.authenticate
import io.ktor.server.auth.jwt.JWTPrincipal
import io.ktor.server.auth.principal
import io.ktor.server.response.*
import io.ktor.server.routing.*
import java.util.UUID

fun Route.userRoutes(userService: UserService) {

    authenticate {
        route("/users") {
            get("/me") {
                val principal = call.principal<JWTPrincipal>()

                val userId = JwtUtils.getUserIdFromToken(principal)
                    ?: return@get call.respond(HttpStatusCode.Unauthorized)

                val user = userService.findById(UUID.fromString(userId))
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
