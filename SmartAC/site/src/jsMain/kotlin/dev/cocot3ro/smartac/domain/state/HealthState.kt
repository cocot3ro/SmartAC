package dev.cocot3ro.smartac.domain.state

import dev.cocot3ro.smartac.domain.model.Health

sealed class HealthState {
    data object Idle : HealthState()
    data class Healthy(val data: Health) : HealthState()
    data class Unhealthy(val cause: Throwable?) : HealthState()
}