package com.husseinrasti.app.config

import io.ktor.server.application.Application

object AppConfig {

    fun jwt(application: Application): JwtConfig {
        val config = application.environment.config

        return JwtConfig(
            secret = System.getenv("JWT_SECRET"),
            audience = config.property("jwt.audience").getString(),
            realm = config.property("jwt.realm").getString(),
            issuer = config.property("jwt.issuer").getString(),
            refreshTokenExpiresAt = config.property("jwt.refresh_expire").getString().toLong(),
            accessTokenExpiresAt = config.property("jwt.access_expire").getString().toLong()
        )
    }

    fun database(application: Application): DatabaseConfig {
        val config = application.environment.config

        return DatabaseConfig(
            url = System.getenv("DATABASE_URL"),
            driver = config.property("database.driver").getString(),
            user = System.getenv("DATABASE_USERNAME"),
            password = System.getenv("DATABASE_PASSWORD"),
        )
    }
}