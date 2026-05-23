package com.husseinrasti.app.plugins

import com.husseinrasti.app.config.databaseConfig
import com.husseinrasti.app.config.jwtConfig
import io.ktor.server.application.Application
import io.ktor.server.application.install
import org.koin.core.annotation.KoinApplication
import org.koin.dsl.module
import org.koin.ktor.plugin.Koin
import org.koin.logger.slf4jLogger
import org.koin.plugin.module.dsl.withConfiguration

@KoinApplication
object KoinUserApplication

fun Application.configureKoin() {
    install(Koin) {
        slf4jLogger()
        withConfiguration<KoinUserApplication>()
        modules(
            module {
                single { jwtConfig() }
                single { databaseConfig() }
            }
        )
    }
}