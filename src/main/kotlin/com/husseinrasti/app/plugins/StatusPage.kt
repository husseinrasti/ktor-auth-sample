package com.husseinrasti.app.plugins

import com.husseinrasti.app.error.NotFoundException
import com.husseinrasti.app.error.UnauthorizedException
import com.husseinrasti.app.model.ApiError
import io.ktor.http.HttpStatusCode
import io.ktor.server.application.*
import io.ktor.server.plugins.statuspages.StatusPages
import io.ktor.server.response.respond


fun Application.configureStatusPage() {
    install(StatusPages) {
        exception<NotFoundException> { call, cause ->
            call.respond(
                status = HttpStatusCode.NotFound,
                message = ApiError(
                    error = "NOT_FOUND",
                    message = cause.message ?: "Not Found"
                )
            )
        }

        exception<UnauthorizedException> { call, cause ->
            call.respond(
                status = HttpStatusCode.Unauthorized,
                message = ApiError(
                    error = "UNAUTHORIZED",
                    message = cause.message ?: "Unauthorized"
                )
            )
        }

        exception<Throwable> { call, cause ->
            call.respond(
                status = HttpStatusCode.InternalServerError,
                message = ApiError(
                    error = "INTERNAL_SERVER_ERROR",
                    message = cause.message ?: "Something went wrong"
                )
            )
        }
    }
}