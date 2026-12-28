package com.lolaspeak.lolaspeak.services.user

import android.net.Uri

interface UserInput {

    val id: String
    val email: String

    suspend fun userHasAuthorized(): Boolean

    suspend fun authorize(): Boolean

    suspend fun authorize(emailLink: Uri, email: String): AuthorizationResult

    suspend fun delete(): Boolean

    fun revenueCatLogIn()

    fun sendSignInLink(email: String, packageName: String, callback: AuthorizationCallback)

    fun logout(callback: AuthorizationCallback)

    interface AuthorizationCallback {
        fun success()
        fun failure(e: Exception)
    }

    data class AuthorizationResult(
        val success: Boolean,
        val error: Exception?,
    )
}
