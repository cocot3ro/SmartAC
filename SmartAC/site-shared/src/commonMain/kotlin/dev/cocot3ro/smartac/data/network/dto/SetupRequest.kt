package dev.cocot3ro.smartac.data.network.dto

import kotlinx.serialization.Serializable

@Serializable
data class SetupRequest(
    val password: String
)