package com.husseinrasti.app.features.session

import com.husseinrasti.app.error.BadRequestException
import com.husseinrasti.app.error.UnauthorizedException
import com.husseinrasti.app.security.JwtUtils
import com.husseinrasti.app.security.TokenService
import io.ktor.http.HttpStatusCode
import io.ktor.server.auth.authenticate
import io.ktor.server.auth.jwt.JWTPrincipal
import io.ktor.server.auth.principal
import io.ktor.server.response.respond
import io.ktor.server.routing.Route
import io.ktor.server.routing.delete
import io.ktor.server.routing.get
import io.ktor.server.routing.route
import org.koin.ktor.ext.inject


fun Route.sessionRoutes() {

    val tokenService by inject<TokenService>()

    authenticate {
        route("/sessions") {
            get {
                val principal = call.principal<JWTPrincipal>()
                    ?: throw UnauthorizedException("Missing or invalid token")

                val userId = JwtUtils.getUserIdFromToken(principal)
                    ?: throw UnauthorizedException("Not logged in")

                val sessions = tokenService.getUserSession(userId)

                call.respond(
                    status = HttpStatusCode.OK,
                    message = sessions.map { it.toResponse() }
                )
            }

            delete {
                val principal = call.principal<JWTPrincipal>()
                    ?: throw UnauthorizedException("Missing or invalid token")

                val userId = JwtUtils.getUserIdFromToken(principal)
                    ?: throw UnauthorizedException("Not logged in")

                tokenService.deleteSession(userId)

                call.respond(HttpStatusCode.NoContent)
            }

            delete("/{userId}") {
                val sessionId = call.parameters["userId"]
                    ?: throw BadRequestException("Missing session id")

                tokenService.deleteSession(sessionId)

                call.respond(HttpStatusCode.NoContent)
            }
        }
    }
}