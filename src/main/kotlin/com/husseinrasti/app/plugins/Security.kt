package com.husseinrasti.app.plugins

import com.auth0.jwt.JWT
import com.auth0.jwt.algorithms.Algorithm
import com.husseinrasti.app.config.jwtConfig
import com.husseinrasti.app.model.ApiError
import io.ktor.http.HttpStatusCode
import io.ktor.server.application.Application
import io.ktor.server.application.install
import io.ktor.server.auth.Authentication
import io.ktor.server.auth.jwt.JWTPrincipal
import io.ktor.server.auth.jwt.jwt
import io.ktor.server.response.respond


fun Application.configureJWT() {

    val jwtConfig = jwtConfig()

    install(Authentication) {
        jwt {
            realm = jwtConfig.realm

            verifier(
                JWT
                    .require(Algorithm.HMAC256(jwtConfig.secret))
                    .withIssuer(jwtConfig.issuer)
                    .withAudience(jwtConfig.audience)
                    .build()
            )

            validate { credential ->
                val userId = credential.payload.getClaim("userId").asString()

                if (userId.isNotEmpty()) JWTPrincipal(credential.payload)
                else null
            }

            challenge { defaultScheme, realm ->
                call.respond(
                    status = HttpStatusCode.Unauthorized,
                    message = ApiError(
                        error = "UNAUTHORIZED",
                        message = "Token is not valid or has expired"
                    )
                )
            }
        }
    }
}