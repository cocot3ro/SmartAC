package dev.cocot3ro.smartac.core.auth

interface AdminPasswordVerifier {

    suspend fun verifyAdminPassword(password: String): Boolean

}