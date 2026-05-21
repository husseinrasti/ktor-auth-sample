package com.husseinrasti.app.features.user

import kotlinx.serialization.Serializable


@Serializable
data class User(
    val id: String,
    val name: String,
    val email: String,
    val passwordHash: String,
)

@Serializable
data class UserResponse(
    val id: String,
    val name: String,
    val email: String,
)

fun User.toResponse() = UserResponse(
    id = id,
    name = name,
    email = email,
)