package dev.cocot3ro.smartac.data.database.repository

import dev.cocot3ro.smartac.core.auth.ArgonRepository
import dev.cocot3ro.smartac.data.database.dao.AppUserDao
import dev.cocot3ro.smartac.data.database.model.AppUserEntity
import org.koin.core.annotation.Factory
import org.koin.core.annotation.Provided
import kotlin.uuid.Uuid

@Factory
class AppUserRepository(
    @Provided private val appUserDao: AppUserDao,
    @Provided private val argonRepository: ArgonRepository
) {

    suspend fun getAll(): List<AppUserEntity> = appUserDao.getAll()

    suspend fun getById(userId: Uuid): AppUserEntity? = appUserDao.getById(userId)

    suspend fun create(username: String, password: String): AppUserEntity? {
        val hash: String = argonRepository.hash(password)

        val userEntity = AppUserEntity(
            id = Uuid.generateV7(),
            username = username,
            passwordHash = hash
        )

        val res: Long = appUserDao.insert(userEntity)

        return userEntity.takeIf { res != -1L }
    }

    suspend fun delete(userId: Uuid): Boolean {
        val user: AppUserEntity = getById(userId) ?: return false

        return appUserDao.delete(user) == 1
    }
}
