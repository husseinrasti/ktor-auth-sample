package com.husseinrasti.app.config

import io.ktor.server.application.Application

object AppConfig {

    fun jwt(application: Application): JwtConfig {
        val config = application.environment.config

        return JwtConfig(
            secret = config.property("jwt.secret").getString(),
            audience = config.property("jwt.audience").getString(),
            realm = config.property("jwt.realm").getString(),
            issuer = config.property("jwt.issuer").getString(),
        )
    }
}