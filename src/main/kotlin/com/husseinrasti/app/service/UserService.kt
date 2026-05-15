package com.husseinrasti.app.service

import com.husseinrasti.app.model.CreateUserRequest
import com.husseinrasti.app.model.User
import java.util.UUID

class UserService {

    fun createUser(user: CreateUserRequest): User {
        return User(
            id = UUID.randomUUID().toString(),
            name = user.name,
            email = user.email,
        )
    }

}