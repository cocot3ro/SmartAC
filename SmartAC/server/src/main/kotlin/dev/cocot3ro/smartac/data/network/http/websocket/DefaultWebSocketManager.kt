package dev.cocot3ro.smartac.data.network.http.websocket

import io.ktor.server.websocket.DefaultWebSocketServerSession
import org.koin.core.annotation.Factory

@Factory
class DefaultWebSocketManager : WebSocketManager {

    override suspend fun DefaultWebSocketServerSession.handle() {

    }
}
