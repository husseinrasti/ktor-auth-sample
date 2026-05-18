package com.husseinrasti.app.features.user

import com.husseinrasti.app.database.dbQuery
import com.husseinrasti.app.database.tables.UsersTable
import org.jetbrains.exposed.v1.core.eq
import org.jetbrains.exposed.v1.jdbc.insert
import org.jetbrains.exposed.v1.jdbc.selectAll
import java.util.UUID

class UserRepository {

    fun create(user: User) = dbQuery {
        UsersTable.insert {
            it[UsersTable.name] = user.name
            it[UsersTable.email] = user.email
            it[UsersTable.password] = user.passwordHash

        }
    }

    fun findById(userId: UUID): User? = dbQuery {
        UsersTable
            .selectAll()
            .where { UsersTable.id eq userId }
            .map {
                User(
                    id = it[UsersTable.id].toString(),
                    name = it[UsersTable.name],
                    email = it[UsersTable.email],
                    passwordHash = it[UsersTable.password],
                )
            }
            .singleOrNull()
    }

    fun findByEmail(email: String): User? = dbQuery {
        UsersTable
            .selectAll()
            .where { UsersTable.email eq email }
            .map {
                User(
                    id = it[UsersTable.id].toString(),
                    name = it[UsersTable.name],
                    email = it[UsersTable.email],
                    passwordHash = it[UsersTable.password],
                )
            }
            .singleOrNull()
    }
}