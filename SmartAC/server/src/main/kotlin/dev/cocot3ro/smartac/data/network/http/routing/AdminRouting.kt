package dev.cocot3ro.smartac.data.network.http.routing

import com.cocot3ro.smartac.generated.BuildConfig
import dev.cocot3ro.smartac.core.auth.AdminAuthRepository
import dev.cocot3ro.smartac.core.auth.AdminPasswordVerifier
import dev.cocot3ro.smartac.core.auth.AdminSession
import dev.cocot3ro.smartac.data.network.dto.CreateUserRequest
import dev.cocot3ro.smartac.data.network.dto.HealthResponse
import dev.cocot3ro.smartac.data.network.dto.LoginRequest
import dev.cocot3ro.smartac.data.network.dto.SetupRequest
import dev.cocot3ro.smartac.data.network.dto.UserModel
import dev.cocot3ro.smartac.data.network.dto.VersionCheckResponse
import dev.cocot3ro.smartac.data.network.dto.ws.UserCreatedPayload
import dev.cocot3ro.smartac.data.network.dto.ws.UserDeletedPayload
import dev.cocot3ro.smartac.data.network.http.websocket.WebSocketManager
import dev.cocot3ro.smartac.data.network.routes.ChangePasswordRoute
import dev.cocot3ro.smartac.data.network.routes.HealthRoute
import dev.cocot3ro.smartac.data.network.routes.LoginRoute
import dev.cocot3ro.smartac.data.network.routes.LogoutRoute
import dev.cocot3ro.smartac.data.network.routes.SessionRoute
import dev.cocot3ro.smartac.data.network.routes.SetupRoute
import dev.cocot3ro.smartac.data.network.routes.UsersRoute
import dev.cocot3ro.smartac.data.network.routes.VersionCheckRoute
import dev.cocot3ro.smartac.data.network.routes.WsRoute
import dev.cocot3ro.smartac.domain.service.UserService
import dev.cocot3ro.smartac.modules.adminSessionAuth
import dev.cocot3ro.smartac.plugins.setupCheck
import dev.cocot3ro.smartac.utils.IsSetup
import io.github.z4kn4fein.semver.Version
import io.github.z4kn4fein.semver.toVersion
import io.ktor.http.HttpStatusCode
import io.ktor.server.resources.delete
import io.ktor.server.resources.get
import io.ktor.server.resources.post
import io.ktor.server.response.respond
import io.ktor.server.routing.Route
import io.ktor.server.routing.application
import io.ktor.server.sessions.clear
import io.ktor.server.sessions.sessions
import io.ktor.server.sessions.set
import io.ktor.server.websocket.webSocket
import kotlinx.coroutines.launch
import org.koin.ktor.ext.get
import org.koin.ktor.ext.inject

fun Route.adminRouting() {

    get<HealthRoute> { _: HealthRoute ->
        val isSetup: IsSetup by inject<IsSetup>()

        call.respond(
            message = HealthResponse(
                setup = isSetup(),
                version = BuildConfig.VERSION.toVersion()
            )
        )
    }

    get<VersionCheckRoute> { _: VersionCheckRoute ->

        val current: Version = BuildConfig.VERSION.toVersion()

        // TODO: Replace with the real version, result of querying github/releases/latest
        val latest: Version = "0.0.2".toVersion()

        call.respond(
            message = VersionCheckResponse(
                current = current,
                latest = latest,
                updateAvailable = latest > current
            )
        )
    }

    post<SetupRoute, SetupRequest> { _: SetupRoute, body: SetupRequest ->
        val isSetup: IsSetup by inject<IsSetup>()

        if (isSetup()) {
            call.respond(
                status = HttpStatusCode.NotAcceptable,
                message = "Admin password is already set up."
            )
            return@post
        }

        val adminAuthRepository: AdminAuthRepository by inject<AdminAuthRepository>()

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

            val passwordVerifier: AdminPasswordVerifier by inject<AdminPasswordVerifier>()

            if (!passwordVerifier.verifyAdminPassword(body.password)) {
                call.respond(message = HttpStatusCode.Unauthorized)
                return@post
            }

            call.sessions.clear<AdminSession>()
            call.sessions.set(value = AdminSession())

            call.respond(message = HttpStatusCode.NoContent)
        }

        adminSessionAuth {

            val webSocketManager: WebSocketManager by inject<WebSocketManager>()

            get<SessionRoute> { _: SessionRoute ->
                call.respond(HttpStatusCode.NoContent)
            }

            post<ChangePasswordRoute, LoginRequest> { _: ChangePasswordRoute, body: LoginRequest ->
                val adminAuthRepository: AdminAuthRepository by inject<AdminAuthRepository>()

                val success: Boolean = adminAuthRepository.setAdminPassword(body.password)

                if (!success) {
                    return@post call.respond(
                        status = HttpStatusCode.BadRequest,
                        message = "Invalid password. Password must be at least 8 characters long " +
                                "and contain at least one uppercase letter, one lowercase letter, " +
                                "one digit, and one special character."
                    )
                }

                application.launch {
                    webSocketManager.closeAll()
                }

                call.sessions.clear<AdminSession>()
                call.respond(message = HttpStatusCode.NoContent)
            }

            post<LogoutRoute> { _: LogoutRoute ->
                call.sessions.clear<AdminSession>()
                call.respond(message = HttpStatusCode.NoContent)
            }

            usersRoutes(webSocketManager)

            webSocket(path = WsRoute.getPath()) {
                webSocketManager.register(this)

                try {
                    closeReason.await()
                } finally {
                    webSocketManager.unregister(this)
                }
            }
        }
    }
}

@OptIn(ExperimentalStdlibApi::class)
private fun Route.usersRoutes(
    webSocketManager: WebSocketManager,
    userService: UserService = get<UserService>()
) {
    get<UsersRoute> { _: UsersRoute ->
        val users: List<UserModel> = userService.getAll()

        call.respond(message = users)
    }

    get<UsersRoute.Id> { route: UsersRoute.Id ->
        val user: UserModel? = userService.getById(userId = route.id)

        call.respond(user ?: HttpStatusCode.NotFound)
    }

    post<UsersRoute, CreateUserRequest> { _: UsersRoute, (username, password, verifyPassword): CreateUserRequest ->
        runCatching { userService.create(username, password, verifyPassword) }
            .onFailure { cause ->
                call.respond(
                    status = if (cause.message != null) HttpStatusCode.BadRequest else HttpStatusCode.InternalServerError,
                    message = cause.message ?: "Unknown error"
                )
            }
            .onSuccess { user: UserModel? ->
                call.respond(
                    message = user?.also { webSocketManager.broadcast(UserCreatedPayload(user)) }
                        ?: call.respond(HttpStatusCode.InternalServerError))
            }
    }

    delete<UsersRoute.Id> { route: UsersRoute.Id ->
        userService.delete(route.id).onTrue {
            webSocketManager.broadcast(UserDeletedPayload(route.id))
            call.respond(HttpStatusCode.NoContent)
        }.onFalse {
            call.respond(HttpStatusCode.NotFound)
        }
    }
}
