package com.husseinrasti.app.features.user

import com.husseinrasti.app.database.dbQuery
import com.husseinrasti.app.database.tables.UsersTable
import org.jetbrains.exposed.v1.core.SortOrder
import org.jetbrains.exposed.v1.core.eq
import org.jetbrains.exposed.v1.jdbc.andWhere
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

    fun findAll(offset: Long, limit: Int): List<User> = dbQuery {
        UsersTable
            .selectAll()
            .limit(limit)
            .offset(offset)
            .map {
                User(
                    id = it[UsersTable.id].toString(),
                    name = it[UsersTable.name],
                    email = it[UsersTable.email],
                    passwordHash = it[UsersTable.password],
                )
            }
    }

    fun findFiltered(email: String?, sortDesc: Boolean): List<User> = dbQuery {
        val query = UsersTable.selectAll()

        if (email.isNullOrEmpty().not()) {
            query.andWhere { UsersTable.email eq email }
        }

        query.orderBy(
            UsersTable.id,
            if (sortDesc) SortOrder.DESC else SortOrder.ASC
        ).map {
            User(
                id = it[UsersTable.id].toString(),
                name = it[UsersTable.name],
                email = it[UsersTable.email],
                passwordHash = it[UsersTable.password],
            )
        }
    }
}