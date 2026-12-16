package dev.cocot3ro.smartac.data.network.dto.ws

import dev.cocot3ro.smartac.data.network.dto.UserModel
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
@SerialName("USER_CREATED")
data class UserCreatedPayload(
    val user: UserModel
) : WsMessage()