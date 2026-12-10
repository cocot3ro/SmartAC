package dev.cocot3ro.smartac.core.auth

import dev.cocot3ro.smartac.data.database.repository.AppConfigRepository
import dev.cocot3ro.smartac.validatePassword
import org.koin.core.annotation.Factory
import org.koin.core.annotation.Provided

@Factory
class AuthRepository(
    @Provided private val appConfigRepository: AppConfigRepository,
    @Provided private val argonRepository: ArgonRepository
) : AdminPasswordVerifier, AdminAuthRepository {

    override suspend fun verifyAdminPassword(password: String): Boolean {
        val adminPassword: String = appConfigRepository.getAdminConfig()?.configValue
            ?: return false

        return argonRepository.verify(adminPassword, password)
    }

    override suspend fun setAdminPassword(password: String): Boolean {
        if (validatePassword(password).isNotEmpty()) {
            return false
        }

        val hashedPassword: String = argonRepository.hash(password)
        return appConfigRepository.setAdminPassword(hashedPassword)
    }


    fun verifyPassword(encodedHash: String, password: String): Boolean =
        argonRepository.verify(encodedHash, password)
}
