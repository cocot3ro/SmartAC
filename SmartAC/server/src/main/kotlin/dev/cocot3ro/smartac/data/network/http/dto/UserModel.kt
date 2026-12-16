package dev.cocot3ro.smartac.data.network.http.dto

import dev.cocot3ro.smartac.data.database.model.AppUserEntity
import dev.cocot3ro.smartac.data.network.dto.UserModel

fun AppUserEntity.toResponse(): UserModel = UserModel(
    id = id,
    username = username
)