package com.husseinrasti.app.features.user

import com.husseinrasti.app.database.dbQuery
import com.husseinrasti.app.database.tables.UsersTable
import org.jetbrains.exposed.v1.core.SortOrder
import org.jetbrains.exposed.v1.core.eq
import org.jetbrains.exposed.v1.jdbc.andWhere
import org.jetbrains.exposed.v1.jdbc.insert
import org.jetbrains.exposed.v1.jdbc.selectAll
import org.koin.core.annotation.Singleton
import java.util.UUID

interface UserRepository {
    fun create(user: User): Boolean
    fun findById(userId: UUID): User?
    fun findByEmail(email: String): User?
    fun findAll(offset: Long, limit: Int): List<User>
    fun findFiltered(email: String?, sortDesc: Boolean): List<User>
}

@Singleton
class UserRepositoryImpl : UserRepository {

    override fun create(user: User): Boolean = dbQuery {
        UsersTable.insert {
            it[UsersTable.name] = user.name
            it[UsersTable.email] = user.email
            it[UsersTable.password] = user.passwordHash
        }.isIgnore
    }

    override fun findById(userId: UUID): User? = dbQuery {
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

    override fun findByEmail(email: String): User? = dbQuery {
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

    override fun findAll(offset: Long, limit: Int): List<User> = dbQuery {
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

    override fun findFiltered(email: String?, sortDesc: Boolean): List<User> = dbQuery {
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