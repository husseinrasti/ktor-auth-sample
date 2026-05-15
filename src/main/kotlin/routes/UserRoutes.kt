package routes

import io.ktor.http.HttpStatusCode
import io.ktor.server.request.*
import io.ktor.server.response.*
import io.ktor.server.routing.*
import model.CreateUserRequest
import model.CreateUserResponse
import service.UserService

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
