package dev.cocot3ro.smartac.data.database.dao

import androidx.room3.Dao
import androidx.room3.Delete
import androidx.room3.Insert
import androidx.room3.Query
import androidx.room3.Update
import dev.cocot3ro.smartac.data.database.constants.AppUserTable.TABLE_NAME
import dev.cocot3ro.smartac.data.database.model.AppUserEntity
import kotlin.uuid.Uuid

@Dao
interface AppUserDao {

    @Insert
    suspend fun insert(user: AppUserEntity): Long

    @Query("SELECT * FROM $TABLE_NAME")
    suspend fun getAll(): List<AppUserEntity>

    @Query("SELECT * FROM $TABLE_NAME WHERE id = :userId")
    suspend fun getById(userId: Uuid): AppUserEntity?

    @Update
    suspend fun update(user: AppUserEntity): Int

    @Delete
    suspend fun delete(user: AppUserEntity): Int
}
