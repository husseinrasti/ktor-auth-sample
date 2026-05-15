package com.husseinrasti.app.routes

import com.husseinrasti.app.model.CreateUserRequest
import com.husseinrasti.app.model.CreateUserResponse
import com.husseinrasti.app.service.UserService
import io.ktor.http.HttpStatusCode
import io.ktor.server.request.*
import io.ktor.server.response.*
import io.ktor.server.routing.*

fun Route.userRoutes(userService: UserService) {

    route("/users") {
        post {
            val request = call.receive<CreateUserRequest>()
            val user = userService.createUser(request)

            call.respond(
                status = HttpStatusCode.Created,
                message = CreateUserResponse(
                    message = "User created",
                    user = user,
                )
            )
        }
    }
}
