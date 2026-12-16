package dev.cocot3ro.smartac.data.network

import dev.cocot3ro.smartac.data.network.dto.ws.UserCreatedPayload
import dev.cocot3ro.smartac.data.network.dto.ws.WsMessage
import io.ktor.client.plugins.websocket.DefaultClientWebSocketSession
import io.ktor.client.plugins.websocket.receiveDeserialized
import kotlinx.coroutines.currentCoroutineContext
import kotlinx.coroutines.isActive
import org.koin.core.annotation.Factory

@Factory
class WebSocketService {

    suspend fun handle(session: DefaultClientWebSocketSession) = with(session) {
        while (currentCoroutineContext().isActive) {
            val message = receiveDeserialized<WsMessage>()

            when (message) {
                is UserCreatedPayload -> TODO()
            }
        }
    }
}
