package dev.cocot3ro.smartac.domain.model

import dev.cocot3ro.smartac.data.network.dto.HealthResponse
import io.github.z4kn4fein.semver.Version

data class Health(
    val isSetup: Boolean,
    val version: Version
)

fun HealthResponse.toDomain(): Health = Health(
    isSetup = this.setup,
    version = this.version
)