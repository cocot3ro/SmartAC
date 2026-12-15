package dev.cocot3ro.smartac.data.network.routes

import io.ktor.resources.Resource

@Resource(WsRoute.PATH)
class WsRoute {
    companion object {
        private const val PATH = "/api/ws"

        fun getPath(): String = PATH
    }
}