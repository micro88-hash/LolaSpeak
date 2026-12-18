package com.lolaspeak.lolaspeak.services.texttospeech

import android.content.Context
import com.lolaspeak.lolaspeak.networking.OfflineMode
import com.lolaspeak.lolaspeak.services.offlinespeech.SherpaOnnxSpeech
import java.io.File
import java.io.FileOutputStream
import java.lang.ref.WeakReference
import java.security.MessageDigest
import okhttp3.Credentials
import okhttp3.OkHttpClient
import okhttp3.ResponseBody
import retrofit2.Response
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import retrofit2.http.GET
import retrofit2.http.Header
import retrofit2.http.Query

class TextToSpeechService(
    private val context: WeakReference<Context>,
) : TextToSpeechServiceInput {

    override suspend fun getAudioFile(text: String, voice: String): File? {
        val ctx = context.get() ?: return null
        return Companion.getAudioFile(ctx, voice, text)
    }

    private companion object {
        private const val BASE_URL = "https://masha.app:8883"
        private const val TTS_DIRECTORY = "tts"
        private const val LOGIN = "tts-user-01"
        private const val PASSWORD = "t-t-s-passwd-007"

        private val credentials = Credentials.basic(LOGIN, PASSWORD)
        private val httpClient by lazy { OkHttpClient.Builder().build() }
        private val retrofit by lazy {
            Retrofit.Builder()
                .baseUrl(BASE_URL)
                .client(httpClient)
                .addConverterFactory(GsonConverterFactory.create())
                .build()
        }
        private val service by lazy { retrofit.create(TtsApi::class.java) }

        private interface TtsApi {
            @GET("/tts")
            suspend fun downloadAudio(
                @Header("Authorization") credentials: String,
                @Query("gender") voice: String,
                @Query("text") text: String,
            ): Response<ResponseBody>
        }

        private suspend fun getAudioFile(context: Context, voice: String, text: String): File? {
            if (OfflineMode.enabled) return getOfflineAudioFile(context, voice, text)
            return try {
                val fileName = generateFileName(voice, text)
                val file = getTtsFile(context, fileName)
                if (file.exists() && file.length() > 0) {
                    return file
                }

                val response = service.downloadAudio(credentials, voice, text)
                if (!response.isSuccessful) {
                    return null
                }
                val body = response.body() ?: return null
                saveAudioFile(body, file)
            } catch (_: Exception) {
                null
            }
        }

        /** Offline mode: on-device synthesis (sherpa-onnx, Piper VITS), cached like the server files. */
        private suspend fun getOfflineAudioFile(context: Context, voice: String, text: String): File? {
            return try {
                val file = getTtsFile(context, "offline-" + generateFileName(voice, text))
                if (file.exists() && file.length() > 0) return file
                if (SherpaOnnxSpeech.synthesizeToWav(context, text, voice, file)) file else null
            } catch (e: Throwable) {
                android.util.Log.e("LolaSherpa", "offline TTS failed", e)
                null
            }
        }

        private fun saveAudioFile(responseBody: ResponseBody, file: File): File? {
            return try {
                responseBody.byteStream().use { input ->
                    FileOutputStream(file).use { output -> input.copyTo(output) }
                }
                file
            } catch (_: Exception) {
                null
            }
        }

        private fun getTtsFile(context: Context, fileName: String): File {
            val dir = File(context.filesDir, TTS_DIRECTORY)
            if (!dir.exists()) {
                dir.mkdirs()
            }
            return File(dir, fileName)
        }

        private fun generateFileName(voice: String, text: String): String {
            val digest = MessageDigest.getInstance("MD5")
                .digest("$voice:$text".toByteArray(Charsets.UTF_8))
            val hex = digest.joinToString("") { byte -> "%02x".format(byte) }
            return "$hex.wav"
        }
    }
}
