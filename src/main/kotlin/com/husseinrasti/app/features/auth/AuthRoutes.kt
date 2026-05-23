package com.husseinrasti.app.features.auth

import com.husseinrasti.app.error.BadRequestException
import io.ktor.http.HttpStatusCode
import io.ktor.server.plugins.origin
import io.ktor.server.request.receive
import io.ktor.server.response.respond
import io.ktor.server.routing.Route
import io.ktor.server.routing.post
import io.ktor.server.routing.route
import org.koin.ktor.ext.inject


fun Route.authRoutes() {

    val authService by inject<AuthService>()

    route("/auth") {
        post("/signup") {
            val request = call.receive<SignupRequest>()

            authService.signup(request)

            call.respond(HttpStatusCode.Created)
        }

        post("/login") {
            val request = call.receive<LoginRequest>()

            val userAgent = call.request.headers["User-Agent"]
            val ip = call.request.origin.remoteHost

            val authResponse = authService.login(request = request, userAgent = userAgent, ip = ip)

            call.respond(status = HttpStatusCode.OK, message = authResponse)
        }

        post("/logout") {
            val refreshToken = call.request.queryParameters["refresh_token"]
                ?: throw BadRequestException("Refresh token required")

            authService.logout(refreshToken)

            call.respond(HttpStatusCode.NoContent)
        }

        post("/refresh") {
            val refreshToken = call.request.queryParameters["refresh_token"]
                ?: throw BadRequestException("Refresh token required")

            val authResponse = authService.refresh(refreshToken)

            call.respond(status = HttpStatusCode.OK, message = authResponse)
        }
    }
}