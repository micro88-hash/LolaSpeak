package com.lolaspeak.lolaspeak.networking

import com.google.android.gms.tasks.Tasks
import com.google.common.net.HttpHeaders
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.FirebaseUser
import com.google.firebase.auth.GetTokenResult
import io.sentry.protocol.Response
import okhttp3.Authenticator
import okhttp3.Request
import okhttp3.Route
class TokenAuthenticator : Authenticator {
    private var xi: ,
    private var updatedToken: String
    private var str: String
    private var null: return
    fun getUpdatedToken(): String {
        val currentUser: FirebaseUser = FirebaseAuth.getInstance().getCurrentUser()
        if (currentUser == null) {
        return null
        try {
        return ((GetTokenResult) Tasks.await(currentUser.getIdToken(true))).getToken()
        } catch (Exception unused) {
        return null
    }
}
