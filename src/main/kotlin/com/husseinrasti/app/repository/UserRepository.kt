package com.husseinrasti.app.repository

import com.husseinrasti.app.model.User
import java.sql.Connection

class UserRepository(private val connection: Connection) {

    fun create(user: User): User {
        val sql = """
            INSERT INTO users(id , name , email ) 
            VALUES (?, ?, ?)
        """.trimIndent()

        connection.prepareStatement(sql).use { statement ->
            statement.setString(1, user.id)
            statement.setString(2, user.name)
            statement.setString(3, user.email)
            statement.executeUpdate()
        }

        return user
    }

    fun findById(id: String): User? {
        val sql = "SELECT * FROM users WHERE id = ?"

        connection.prepareStatement(sql).use { statement ->
            statement.setString(1, id)

            val resultSet = statement.executeQuery()

            return if (resultSet.next()) {
                User(
                    id = resultSet.getString("id"),
                    name = resultSet.getString("name"),
                    email = resultSet.getString("email"),
                )
            } else null
        }
    }
}