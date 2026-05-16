package com.husseinrasti.app.service

import com.husseinrasti.app.auth.hashPassword
import com.husseinrasti.app.model.CreateUserRequest
import com.husseinrasti.app.model.User
import com.husseinrasti.app.repository.UserRepository
import java.util.UUID

class UserService(private val userRepository: UserRepository) {

    fun createUser(user: CreateUserRequest): User {
        val user = User(
            id = UUID.randomUUID().toString(),
            name = user.name,
            email = user.email,
            passwordHash = hashPassword(user.password)
        )

        return userRepository.create(user)
    }

}