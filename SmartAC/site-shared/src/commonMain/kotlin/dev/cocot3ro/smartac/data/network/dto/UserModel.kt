package dev.cocot3ro.smartac.data.network.dto

import kotlinx.serialization.Serializable
import kotlin.uuid.Uuid

@Serializable
data class UserModel(
    val id: Uuid,
    val username: String
)
