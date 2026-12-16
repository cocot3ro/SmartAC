package dev.cocot3ro.smartac.data.network.dto.ws

import dev.cocot3ro.smartac.data.network.dto.UserModel
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import kotlin.uuid.Uuid

@Serializable
@SerialName("USER_CREATED")
data class UserCreatedPayload(
    val user: UserModel
) : WsMessage()

@Serializable
@SerialName("USER_CREATED")
data class UserModifiedPayload(
    val user: UserModel
) : WsMessage()

@Serializable
@SerialName("USER_CREATED")
data class UserDeletedPayload(
    val userId: Uuid
) : WsMessage()
