package com.husseinrasti.app.config

import io.ktor.server.application.Application


fun Application.jwtConfig(): JwtConfig {
    return JwtConfig(
        secret = environment.config.property("jwt.secret").getString(),
        audience = environment.config.property("jwt.audience").getString(),
        realm = environment.config.property("jwt.realm").getString(),
        issuer = environment.config.property("jwt.issuer").getString(),
        refreshTokenExpiresAt = environment.config.property("jwt.refresh_expire").getString().toLong(),
        accessTokenExpiresAt = environment.config.property("jwt.access_expire").getString().toLong()
    )
}

data class JwtConfig(
    val secret: String,
    val issuer: String,
    val audience: String,
    val realm: String,
    val refreshTokenExpiresAt: Long,
    val accessTokenExpiresAt: Long
)
