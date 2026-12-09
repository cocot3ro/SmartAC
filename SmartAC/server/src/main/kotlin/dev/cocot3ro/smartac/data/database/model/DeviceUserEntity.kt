package dev.cocot3ro.smartac.data.database.model

import androidx.room3.ColumnInfo
import androidx.room3.Entity
import androidx.room3.PrimaryKey
import dev.cocot3ro.smartac.data.database.constants.DeviceUserTable
import dev.cocot3ro.smartac.data.database.constants.DeviceUserTable.Columns
import kotlin.uuid.Uuid

@Entity(DeviceUserTable.TABLE_NAME)
data class DeviceUserEntity(
    @PrimaryKey
    @ColumnInfo(name = Columns.ID)
    val id: Uuid,

    @ColumnInfo(name = Columns.PASSWORD_HASH)
    val passwordHash: String
)
