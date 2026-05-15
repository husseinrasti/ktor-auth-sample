package com.husseinrasti.app.model

import kotlinx.serialization.Serializable

@Serializable
data class CreateUserResponse(
    val message: String,
    val user: User,
)
