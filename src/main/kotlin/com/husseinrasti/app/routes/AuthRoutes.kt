package com.husseinrasti.app.routes

import com.husseinrasti.app.model.AuthResponse
import com.husseinrasti.app.model.LoginRequest
import com.husseinrasti.app.model.SignupRequest
import com.husseinrasti.app.service.AuthService
import com.husseinrasti.app.validation.AuthValidator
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

            AuthValidator.validateSignup(request)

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