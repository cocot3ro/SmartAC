package dev.cocot3ro.smartac.data.network.http

import io.ktor.server.websocket.DefaultWebSocketServerSession

interface WebSocketManager {

    suspend fun DefaultWebSocketServerSession.handle()
}
