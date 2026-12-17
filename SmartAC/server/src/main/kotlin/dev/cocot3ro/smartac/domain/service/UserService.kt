package dev.cocot3ro.smartac.domain.service

import dev.cocot3ro.smartac.data.database.model.AppUserEntity
import dev.cocot3ro.smartac.data.database.repository.AppUserRepository
import dev.cocot3ro.smartac.data.network.dto.UserModel
import dev.cocot3ro.smartac.data.network.http.dto.toResponse
import org.koin.core.annotation.Factory
import org.koin.core.annotation.Provided
import kotlin.uuid.Uuid

@Factory
class UserService(
    @Provided private val userRepository: AppUserRepository
) {

    suspend fun getAll(): List<UserModel> = userRepository.getAll().map(AppUserEntity::toResponse)

    suspend fun getById(userId: Uuid): UserModel? = userRepository.getById(userId)?.toResponse()

    suspend fun create(username: String, password: String, verifyPassword: String): UserModel? {

        // TODO: Change error message?
        require(password == verifyPassword) { "Passwords must be equals" }

        return userRepository.create(username, password)?.toResponse()
    }

    suspend fun delete(userId: Uuid): Boolean = userRepository.delete(userId)
}
