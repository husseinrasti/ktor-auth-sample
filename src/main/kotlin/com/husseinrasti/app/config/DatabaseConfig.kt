package com.husseinrasti.app.config

import io.ktor.server.application.Application


fun Application.databaseConfig(): DatabaseConfig {
    return DatabaseConfig(
        url = environment.config.property("database.url").getString(),
        driver = environment.config.property("database.driver").getString(),
        user = environment.config.property("database.username").getString(),
        password = environment.config.property("database.password").getString(),
    )
}
data class DatabaseConfig(
    val url: String,
    val user: String,
    val password: String,
    val driver: String,
)
