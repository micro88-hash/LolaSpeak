package com.lolaspeak.lolaspeak.networking

import com.lolaspeak.lolaspeak.BuildConfig
import java.io.IOException
import java.util.concurrent.TimeUnit
import kotlin.Lazy
import kotlin.LazyKt
import kotlin.Unit
import kotlin.jvm.functions.Function0
import okhttp3.Call
import okhttp3.EventListener
import okhttp3.OkHttpClient
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
object NetworkApi {
    private var xi: ,
    private val httpClient: Lazy
    private val retrofit: Lazy
    private val service: Lazy
    fun NetworkApi(): private {

    }
    fun getOnConnectionError(): Function0<Unit> {
        return onConnectionError
    }
    fun setOnConnectionError(function0: Function0<Unit>): Unit {
        onConnectionError = function0
    }
    fun getHttpClient(): OkHttpClient {
        return (OkHttpClient) httpClient.getValue()
    }
    fun getRetrofit(): Retrofit {
        return (Retrofit) retrofit.getValue()
    }
    fun getService(): NetworkApiService {
        return (NetworkApiService) service.getValue()
    }
}
