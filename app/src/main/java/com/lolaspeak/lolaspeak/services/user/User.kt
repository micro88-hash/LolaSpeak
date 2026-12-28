package com.lolaspeak.lolaspeak.services.user

import android.net.Uri

/**
 * Offline app: there is no sign-in. The device is the account, so the user id and e-mail are empty and every
 * authorization check succeeds without a network round trip.
 */
class User : UserInput {

    override val id: String = ""

    override val email: String = ""

    override suspend fun userHasAuthorized(): Boolean = true

    override suspend fun authorize(): Boolean = true

    override suspend fun authorize(emailLink: Uri, email: String): UserInput.AuthorizationResult =
        UserInput.AuthorizationResult(success = false, error = null)

    override suspend fun delete(): Boolean = false

    override fun sendSignInLink(
        email: String,
        packageName: String,
        callback: UserInput.AuthorizationCallback,
    ) {
        callback.failure(UnsupportedOperationException("Signing in by e-mail link needs the online service"))
    }

    override fun logout(callback: UserInput.AuthorizationCallback) {
        callback.success()
    }
}
