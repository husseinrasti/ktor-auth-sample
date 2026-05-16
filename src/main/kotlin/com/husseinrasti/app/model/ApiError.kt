package com.husseinrasti.app.model

import kotlinx.serialization.Serializable

@Serializable
data class ApiError(
    val error: String,
    val message: String
)