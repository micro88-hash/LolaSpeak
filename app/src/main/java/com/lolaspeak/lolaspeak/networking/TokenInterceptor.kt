package com.lolaspeak.lolaspeak.networking

import okhttp3.Interceptor
import okhttp3.Response

/** JSON content type for every backend request. The offline app has no account, so there is no auth token. */
class TokenInterceptor : Interceptor {
    override fun intercept(chain: Interceptor.Chain): Response =
        chain.proceed(chain.request().newBuilder().header("Content-Type", "application/json").build())
}
