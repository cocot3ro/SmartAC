package dev.cocot3ro.smartac.data.network.dto

import kotlinx.serialization.Serializable

@Serializable
data class CreateUserRequest(
    val username: String,
    val password: String,
    val verifyPassword: String
)
