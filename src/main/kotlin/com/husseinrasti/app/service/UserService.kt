package com.husseinrasti.app.service

import com.husseinrasti.app.model.CreateUserRequest
import com.husseinrasti.app.model.User
import com.husseinrasti.app.repository.UserRepository
import com.husseinrasti.app.utils.PasswordHasher
import java.util.UUID

class UserService(private val userRepository: UserRepository) {

    fun createUser(user: CreateUserRequest): User {
        val user = User(
            id = UUID.randomUUID().toString(),
            name = user.name,
            email = user.email,
            passwordHash = PasswordHasher.hash(user.password)
        )

        return userRepository.create(user)
    }

}