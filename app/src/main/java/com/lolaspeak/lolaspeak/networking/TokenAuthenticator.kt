package com.lolaspeak.lolaspeak.networking

import com.google.android.gms.tasks.Tasks
import com.google.common.net.HttpHeaders
import com.google.firebase.auth.FirebaseAuth
import okhttp3.Authenticator
import okhttp3.Request
import okhttp3.Response
import okhttp3.Route

class TokenAuthenticator : Authenticator {
    override fun authenticate(route: Route?, response: Response): Request? {
        val updatedToken = getUpdatedToken()
        if (updatedToken.isNullOrEmpty()) {
            return null
        }
        return response.request.newBuilder()
            .header(HttpHeaders.AUTHORIZATION, "Bearer $updatedToken")
            .build()
    }

    private fun getUpdatedToken(): String? {
        val currentUser = FirebaseAuth.getInstance().currentUser ?: return null
        return try {
            Tasks.await(currentUser.getIdToken(true)).token
        } catch (_: Exception) {
            null
        }
    }
}
