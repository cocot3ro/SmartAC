package dev.cocot3ro.smartac.data.network.http.websocket

import dev.cocot3ro.smartac.data.network.dto.ws.WsMessage
import io.ktor.server.websocket.DefaultWebSocketServerSession
import io.ktor.server.websocket.sendSerialized
import io.ktor.websocket.CloseReason
import io.ktor.websocket.close
import org.koin.core.annotation.Single
import java.util.concurrent.ConcurrentHashMap

@Single
class WebSocketManager {

    private val sessions = ConcurrentHashMap.newKeySet<DefaultWebSocketServerSession>()

    fun register(session: DefaultWebSocketServerSession) {
        sessions.add(session)
    }

    suspend fun broadcast(payload: WsMessage) {
        sessions.forEach {
            it.sendSerialized(data = payload)
        }
    }

    fun unregister(session: DefaultWebSocketServerSession) {
        sessions.remove(session)
    }

    suspend fun closeAll() {
        sessions.toList().forEach { session ->
            session.close(
                CloseReason(
                    CloseReason.Codes.VIOLATED_POLICY,
                    "Administrator password changed"
                )
            )
        }

        sessions.clear()
    }
}
