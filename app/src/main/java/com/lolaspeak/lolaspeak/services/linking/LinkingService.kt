package com.lolaspeak.lolaspeak.services.linking

import com.google.common.net.HttpHeaders
import com.google.gson.Gson
import com.lolaspeak.lolaspeak.services.linking.model.LinkingResponse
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

class LinkingService : LinkingServiceType, CoroutineScope by MainScope() {

    private var listener: LinkingServiceType.LinkingListener? = null

    override fun setListener(listener: LinkingServiceType.LinkingListener) {
        this.listener = listener
    }

    override fun recognize(filepath: String) {
        if (com.lolaspeak.lolaspeak.networking.OfflineMode.enabled) {
            listener?.onError(java.io.IOException("Offline mode: linking server is not available"))
            return
        }
        val preparedFilepath = filepath.replace(".wav", "-prepared.wav")
        val exe = " -i $filepath -ar 16000 -b:a 16k -ac 1 -y $preparedFilepath"
        launch(Dispatchers.IO) {
            com.arthenica.ffmpegkit.FFmpegKit.execute(exe)
            startLinkingRecognition(preparedFilepath)
        }
    }

    private suspend fun startLinkingRecognition(preparedFilepath: String) {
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
                .build()
            val credential = Credentials.basic(
                LinkingServiceType.SERVICE_USER_NAME,
                LinkingServiceType.SERVICE_PASSWORD,
            )
            val okHttpClient = OkHttpClient.Builder()
                .connectTimeout(2, TimeUnit.MINUTES)
                .readTimeout(2, TimeUnit.MINUTES)
                .writeTimeout(2, TimeUnit.MINUTES)
                .build()
            val request = Request.Builder()
                .url(LinkingServiceType.SERVICE_PATH)
                .addHeader(HttpHeaders.AUTHORIZATION, credential)
                .post(requestBody)
                .build()
            val response = okHttpClient.newCall(request).execute()
            val responseResult = Gson().fromJson(
                response.body?.string(),
                LinkingResponse::class.java,
            )
            withContext(Dispatchers.Main) {
                listener?.onRecognized(responseResult)
            }
        } catch (e: Exception) {
            withContext(Dispatchers.Main) {
                listener?.onError(e)
            }
        }
    }
}
