package dev.cocot3ro.smartac.data.network.routes

import io.ktor.resources.Resource
import kotlin.uuid.Uuid

@Resource(UsersRoute.PATH)
class UsersRoute {
    companion object {
        private const val PATH = "/api/users"

        fun getPath(): String = PATH
    }

    @Resource(Id.PATH)
    data class Id(
        val parent: UsersRoute = UsersRoute(),
        val id: Uuid
    ) {
        companion object {
            private const val PATH = "/{id}"

            fun getPath(): String = UsersRoute.getPath() + PATH
        }
    }
}
