package dev.cocot3ro.smartac.data.database.model

import androidx.room3.ColumnInfo
import androidx.room3.Entity
import androidx.room3.PrimaryKey
import dev.cocot3ro.smartac.data.database.constants.AppUserTable
import dev.cocot3ro.smartac.data.database.constants.AppUserTable.Columns
import kotlin.uuid.Uuid

@Entity(AppUserTable.TABLE_NAME)
data class AppUserEntity(

    @PrimaryKey
    @ColumnInfo(Columns.ID)
    val id: Uuid,

    @ColumnInfo(Columns.USERNAME)
    val username: String,

    @ColumnInfo(Columns.PASSWORD_HASH)
    val passwordHash: String
)
