package com.husseinrasti.app.database

import com.zaxxer.hikari.HikariConfig
import com.zaxxer.hikari.HikariDataSource
import javax.sql.DataSource

object DatabaseFactory {
    fun init(): DataSource {
        val config = HikariConfig().apply {
            jdbcUrl = "jdbc:postgresql://localhost:5432/ktor_db"
            username = "hussein"
            password = "admin"
            driverClassName = "org.postgresql.Driver"

            maximumPoolSize = 10
            isAutoCommit = true
        }

        return HikariDataSource(config)
    }
}