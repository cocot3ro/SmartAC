package dev.cocot3ro.smartac.data.network

import dev.cocot3ro.smartac.data.network.dto.CreateUserRequest
import dev.cocot3ro.smartac.data.network.dto.HealthResponse
import dev.cocot3ro.smartac.data.network.dto.LoginRequest
import dev.cocot3ro.smartac.data.network.dto.UserModel
import io.ktor.client.call.body
import io.ktor.client.statement.HttpResponse
import io.ktor.http.isSuccess
import org.koin.core.annotation.Factory
import org.koin.core.annotation.Provided
import kotlin.uuid.Uuid

@Factory
class NetworkRepository(
    @Provided private val apiClient: ApiClient
) {

    suspend fun getHealth(): Result<HealthResponse> = apiClient.runCatching {
        val response: HttpResponse = getHealth()
        return@runCatching response.body<HealthResponse>()
    }

    suspend fun checkSession(): Result<Boolean> = apiClient.runCatching {
        val response: HttpResponse = checkSession()
        return@runCatching response.status.isSuccess()
    }

    suspend fun setup(password: String): Result<Boolean> = apiClient.runCatching {
        val response: HttpResponse = setup(req = LoginRequest(password))
        return@runCatching response.status.isSuccess()
    }

    suspend fun login(password: String): Result<Boolean> = apiClient.runCatching {
        val response: HttpResponse = login(req = LoginRequest(password))
        return@runCatching response.status.isSuccess()
    }

    suspend fun logout(): Result<Unit> = apiClient.runCatching { logout() }

    suspend fun getAllUsers(): Result<List<UserModel>> = apiClient.runCatching {
        val response: HttpResponse = getAllUsers()
        return@runCatching response.body<List<UserModel>>()
    }

    suspend fun createUser(
        username: String,
        password: String,
        verifyPassword: String
    ): Result<UserModel> = apiClient.runCatching {
        val response: HttpResponse =
            createUser(CreateUserRequest(username, password, verifyPassword))
        return@runCatching response.body<UserModel>()
    }

    suspend fun deleteUser(userId: Uuid): Result<Boolean> = apiClient.runCatching {
        val response: HttpResponse = deleteUser(userId)
        return@runCatching response.status.isSuccess()
    }
}
