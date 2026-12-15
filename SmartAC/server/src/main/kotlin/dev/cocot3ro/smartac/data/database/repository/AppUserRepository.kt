package dev.cocot3ro.smartac.data.database.repository

import dev.cocot3ro.smartac.data.database.dao.AppUserDao
import dev.cocot3ro.smartac.data.database.model.AppUserEntity
import kotlinx.coroutines.flow.Flow
import org.koin.core.annotation.Factory
import org.koin.core.annotation.Provided

@Factory
class AppUserRepository(
    @Provided private val appUserDao: AppUserDao
) {

    fun observeAll(): Flow<List<AppUserEntity>> = appUserDao.getAll()

}
