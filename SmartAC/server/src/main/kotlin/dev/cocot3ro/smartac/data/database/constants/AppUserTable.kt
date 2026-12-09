package dev.cocot3ro.smartac.data.database.constants

object AppUserTable {

    const val TABLE_NAME: String = "app_user";

    object Columns {
        const val ID: String = "id"
        const val NAME: String = "name"
        const val PASSWORD_HASH: String = "password_hash"
    }
}
