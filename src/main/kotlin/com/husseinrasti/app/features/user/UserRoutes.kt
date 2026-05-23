package com.husseinrasti.app.features.user

import com.husseinrasti.app.error.NotFoundException
import com.husseinrasti.app.error.UnauthorizedException
import com.husseinrasti.app.security.JwtUtils
import io.ktor.http.HttpStatusCode
import io.ktor.server.auth.authenticate
import io.ktor.server.auth.jwt.JWTPrincipal
import io.ktor.server.auth.principal
import io.ktor.server.response.*
import io.ktor.server.routing.*
import org.koin.ktor.ext.inject
import java.util.UUID

fun Route.userRoutes() {

    val userService by inject<UserService>()

    authenticate {
        route("/users") {
            get("/me") {
                val principal = call.principal<JWTPrincipal>()
                    ?: throw UnauthorizedException("Missing or invalid token")

                val userId = JwtUtils.getUserIdFromToken(principal)
                    ?: throw UnauthorizedException("Not logged in")

                val uuid = try {
                    UUID.fromString(userId)
                } catch (_: IllegalArgumentException) {
                    throw UnauthorizedException("Invalid user ID")
                }

                val user = userService.findById(uuid)
                    ?: throw NotFoundException("Not found")

                call.respond(
                    status = HttpStatusCode.OK,
                    message = user.toResponse()
                )
            }

            get {
                val page = call.request.queryParameters["page"]?.toIntOrNull() ?: 1
                val pageSize = call.request.queryParameters["size"]?.toIntOrNull() ?: 10

                val email = call.request.queryParameters["email"]
                val sort = call.request.queryParameters["sort"]
                val sortDesc = sort.isNullOrEmpty() || sort == "desc"

                val users = if (email.isNullOrEmpty()) {
                    userService.getUsers(page = page, size = pageSize)
                } else {
                    userService.getFilteredUsers(email = email, sortDesc = sortDesc)
                }

                call.respond(HttpStatusCode.OK, users.map { user -> user.toResponse() })
            }
        }
    }
}
