package com.lolaspeak.lolaspeak.services.intonation

import com.google.common.net.HttpHeaders
import java.io.File
import java.util.concurrent.TimeUnit
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.MainScope
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import okhttp3.Credentials
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.MultipartBody
import okhttp3.OkHttpClient
import okhttp3.Request
import okhttp3.RequestBody.Companion.asRequestBody
import okio.buffer
import okio.sink

class IntonationService : IntonationServiceType, CoroutineScope by MainScope() {

    private var listener: IntonationServiceType.IntonationListener? = null

    override fun setListener(listener: IntonationServiceType.IntonationListener) {
        this.listener = listener
    }

    override fun recognize(filepath: String, target: String) {
        if (com.lolaspeak.lolaspeak.networking.OfflineMode.enabled) {
            // no server offline: the caller shows the recording without the intonation chart
            listener?.onError(java.io.IOException("Offline mode: intonation server is not available"))
            return
        }
        val preparedFilepath = filepath.replace(".wav", "-prepared.wav")
        val exe = " -i $filepath -ar 16000 -b:a 16k -ac 1 -y $preparedFilepath"
        launch(Dispatchers.IO) {
            com.arthenica.ffmpegkit.FFmpegKit.execute(exe)
            startIntonationRecognition(preparedFilepath, target)
        }
    }

    private suspend fun startIntonationRecognition(preparedFilepath: String, target: String) {
        try {
            val preparedFile = File(preparedFilepath)
            val audioType = "audio/*".toMediaType()
            val requestBody = MultipartBody.Builder()
                .setType(MultipartBody.FORM)
                .addFormDataPart(
                    "file",
                    preparedFile.name,
                    preparedFile.asRequestBody(audioType),
                )
                .addFormDataPart(
                    "target",
                    target,
                )
                .build()
            val credential = Credentials.basic(
                IntonationServiceType.SERVICE_USER_NAME,
                IntonationServiceType.SERVICE_PASSWORD,
            )
            val okHttpClient = OkHttpClient.Builder()
                .connectTimeout(2, TimeUnit.MINUTES)
                .readTimeout(2, TimeUnit.MINUTES)
                .writeTimeout(2, TimeUnit.MINUTES)
                .build()
            val request = Request.Builder()
                .url(IntonationServiceType.SERVICE_PATH)
                .addHeader(HttpHeaders.AUTHORIZATION, credential)
                .post(requestBody)
                .build()
            val response = okHttpClient.newCall(request).execute()
            val responseBody = response.body
            if (response.code != 200 || responseBody == null) {
                withContext(Dispatchers.Main) {
                    listener?.onError(Exception(response.message))
                }
                return
            }
            val resultFile = File(
                preparedFile.parentFile,
                "intonation_${System.currentTimeMillis()}.png",
            )
            resultFile.deleteOnExit()
            responseBody.source().use { source ->
                resultFile.sink().buffer().use { sink ->
                    sink.writeAll(source)
                }
            }
            withContext(Dispatchers.Main) {
                listener?.onRecognized(resultFile.absolutePath)
            }
        } catch (e: Exception) {
            withContext(Dispatchers.Main) {
                listener?.onError(e)
            }
        }
    }
}
