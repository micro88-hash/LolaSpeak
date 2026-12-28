package com.lolaspeak.lolaspeak.networking

import android.content.Context
import com.lolaspeak.lolaspeak.Application
import com.lolaspeak.lolaspeak.BuildConfig
import okhttp3.Call
import okhttp3.EventListener
import okhttp3.OkHttpClient
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import java.io.IOException
import java.util.concurrent.TimeUnit

class NetworkApi private constructor() {
    var onConnectionError = { }

    private val httpClient: OkHttpClient by lazy {
        OkHttpClient.Builder().eventListener(
            object : EventListener() {
                override fun callFailed(call: Call, ioe: IOException) {
                    super.callFailed(call, ioe)
                    // Offline mode blocks every request on purpose (ApiTraceInterceptor, logged as
                    // "BLOCKED (offline)" under LolaApi): that is not a lost connection, so no banner.
                    if (!call.isCanceled() && !OfflineMode.enabled) {
                        INSTANCE.onConnectionError.invoke()
                    }
                }
            })
            .connectTimeout(2L, TimeUnit.MINUTES)
            .readTimeout(2L, TimeUnit.MINUTES)
            .writeTimeout(2L, TimeUnit.MINUTES)
            .addInterceptor(ApiTraceInterceptor())
            .addInterceptor(TokenInterceptor())
            .authenticator(TokenAuthenticator())
            .build()
    }

    private val retrofit: Retrofit by lazy {
        Retrofit.Builder()
            .baseUrl(BuildConfig.SERVER_URL)
            .client(INSTANCE.httpClient)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
    }

    val netService: NetworkApiService by lazy { INSTANCE.retrofit.create(NetworkApiService::class.java) }
    lateinit var service: BackendService

    fun init(context: Context) {
        service = BackendService((context.applicationContext as Application).backendDatabase, netService)
    }

    companion object {
        @JvmField
        val INSTANCE: NetworkApi = NetworkApi()
    }
}
