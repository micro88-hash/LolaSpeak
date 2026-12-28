package com.lolaspeak.lolaspeak.networking

import com.google.android.gms.tasks.Tasks
import com.google.common.net.HttpHeaders
import com.google.firebase.auth.FirebaseAuth
import okhttp3.Interceptor
import okhttp3.Response

class TokenInterceptor : Interceptor {
    override fun intercept(chain: Interceptor.Chain): Response {
        val requestBuilder = chain.request().newBuilder()
            .header(HttpHeaders.CONTENT_TYPE, "application/json")
        FirebaseAuth.getInstance().currentUser?.let { currentUser ->
            try {
                val token = Tasks.await(currentUser.getIdToken(false)).token.orEmpty()
                requestBuilder.header(HttpHeaders.AUTHORIZATION, "Bearer $token")
            } catch (_: Exception) {
            }
        }
        return chain.proceed(requestBuilder.build())
    }
}
