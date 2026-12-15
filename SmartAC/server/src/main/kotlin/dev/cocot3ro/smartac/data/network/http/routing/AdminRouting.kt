package dev.cocot3ro.smartac.data.network.http.routing

import com.cocot3ro.smartac.generated.BuildConfig
import dev.cocot3ro.smartac.core.auth.AdminAuthRepository
import dev.cocot3ro.smartac.core.auth.AdminPasswordVerifier
import dev.cocot3ro.smartac.core.auth.AdminSession
import dev.cocot3ro.smartac.data.network.http.websocket.DefaultWebSocketManager
import dev.cocot3ro.smartac.data.network.http.websocket.WebSocketManager
import dev.cocot3ro.smartac.data.network.model.HealthResponse
import dev.cocot3ro.smartac.data.network.model.LoginRequest
import dev.cocot3ro.smartac.data.network.model.VersionCheckResponse
import dev.cocot3ro.smartac.data.network.routes.ChangePasswordRoute
import dev.cocot3ro.smartac.data.network.routes.HealthRoute
import dev.cocot3ro.smartac.data.network.routes.LoginRoute
import dev.cocot3ro.smartac.data.network.routes.LogoutRoute
import dev.cocot3ro.smartac.data.network.routes.SessionRoute
import dev.cocot3ro.smartac.data.network.routes.SetupRoute
import dev.cocot3ro.smartac.data.network.routes.UsersRoute
import dev.cocot3ro.smartac.data.network.routes.VersionCheckRoute
import dev.cocot3ro.smartac.data.network.routes.WsRoute
import dev.cocot3ro.smartac.modules.adminSessionAuth
import dev.cocot3ro.smartac.plugins.setupCheck
import dev.cocot3ro.smartac.utils.IsSetup
import io.github.z4kn4fein.semver.toVersion
import io.ktor.http.HttpStatusCode
import io.ktor.server.resources.delete
import io.ktor.server.resources.get
import io.ktor.server.resources.patch
import io.ktor.server.resources.post
import io.ktor.server.resources.put
import io.ktor.server.response.respond
import io.ktor.server.routing.Route
import io.ktor.server.sessions.clear
import io.ktor.server.sessions.sessions
import io.ktor.server.sessions.set
import io.ktor.server.websocket.webSocket
import org.koin.ktor.ext.inject

fun Route.adminRouting() {

    get<HealthRoute> { _: HealthRoute ->
        val isSetup by inject<IsSetup>()

        call.respond(
            message = HealthResponse(
                setup = isSetup(),
                version = BuildConfig.VERSION.toVersion()
            )
        )
    }

    get<VersionCheckRoute> { _: VersionCheckRoute ->

        val current = BuildConfig.VERSION.toVersion()

        // TODO: Replace with the real version, result of querying github/releases/latest
        val latest = "0.0.2".toVersion()

        call.respond(
            message = VersionCheckResponse(
                current = current,
                latest = latest,
                updateAvailable = latest > current
            )
        )
    }

    post<SetupRoute, LoginRequest> { _: SetupRoute, body: LoginRequest ->
        val isSetup by inject<IsSetup>()

        if (isSetup()) {
            call.respond(
                status = HttpStatusCode.NotAcceptable,
                message = "Admin password is already set up."
            )
            return@post
        }

        val adminAuthRepository by inject<AdminAuthRepository>()

        val success: Boolean = adminAuthRepository.setAdminPassword(body.password)

        if (!success) {
            return@post call.respond(
                status = HttpStatusCode.BadRequest,
                message = "Invalid password. Password must be at least 8 characters long " +
                        "and contain at least one uppercase letter, one lowercase letter, " +
                        "one digit, and one special character."
            )
        }

        call.respond(message = HttpStatusCode.NoContent)
    }

    setupCheck {
        post<LoginRoute, LoginRequest> { _: LoginRoute, body: LoginRequest ->

            val passwordVerifier by inject<AdminPasswordVerifier>()

            if (!passwordVerifier.verifyAdminPassword(body.password)) {
                call.respond(message = HttpStatusCode.Unauthorized)
                return@post
            }

            call.sessions.clear<AdminSession>()
            call.sessions.set(value = AdminSession())

            call.respond(message = HttpStatusCode.NoContent)
        }

        adminSessionAuth {
            get<SessionRoute> { _: SessionRoute ->
                call.respond(HttpStatusCode.NoContent)
            }

            post<ChangePasswordRoute, LoginRequest> { _: ChangePasswordRoute, body: LoginRequest ->
                val adminAuthRepository by inject<AdminAuthRepository>()

                val success: Boolean = adminAuthRepository.setAdminPassword(body.password)

                if (!success) {
                    return@post call.respond(
                        status = HttpStatusCode.BadRequest,
                        message = "Invalid password. Password must be at least 8 characters long " +
                                "and contain at least one uppercase letter, one lowercase letter, " +
                                "one digit, and one special character."
                    )
                }

                call.respond(message = HttpStatusCode.NoContent)
            }

            post<LogoutRoute> { _: LogoutRoute ->
                call.sessions.clear<AdminSession>()
                call.respond(message = HttpStatusCode.NoContent)
            }

            usersRoutes()

            webSocket(path = WsRoute.getPath()) {
                val websocketManager: WebSocketManager by inject<DefaultWebSocketManager>()

                websocketManager.run { handle() }
            }
        }
    }
}

private fun Route.usersRoutes() {
    get<UsersRoute> { _: UsersRoute ->
        TODO("Not implemented yet")
    }

    post<UsersRoute> { _: UsersRoute ->
        TODO("Not implemented yet")
    }

    put<UsersRoute> { _: UsersRoute ->
        TODO("Not implemented yet")
    }

    patch<UsersRoute> { _: UsersRoute ->
        TODO("Not implemented yet")
    }

    delete<UsersRoute> { _: UsersRoute ->
        TODO("Not implemented yet")
    }
}
