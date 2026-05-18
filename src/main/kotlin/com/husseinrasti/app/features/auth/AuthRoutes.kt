package com.husseinrasti.app.features.auth

import com.husseinrasti.app.utils.validateSignup
import io.ktor.http.HttpStatusCode
import io.ktor.server.request.receive
import io.ktor.server.response.respond
import io.ktor.server.routing.Route
import io.ktor.server.routing.post
import io.ktor.server.routing.route


fun Route.authRoutes(authService: AuthService) {

    route("/auth") {
        post("/signup") {
            val request = call.receive<SignupRequest>()

            validateSignup(request)

            val token = authService.signup(request)

            call.respond(HttpStatusCode.OK, AuthResponse(accessToken = token))
        }

        post("/login") {
            val request = call.receive<LoginRequest>()
            val token = authService.login(request)

            call.respond(HttpStatusCode.OK, AuthResponse(accessToken = token))
        }
    }
}