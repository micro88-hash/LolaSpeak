package com.lolaspeak.lolaspeak.services.pronunciation

import com.google.common.net.HttpHeaders
import com.google.gson.Gson
import com.lolaspeak.lolaspeak.networking.OfflineMode
import com.lolaspeak.lolaspeak.services.offlinespeech.SherpaOnnxSpeech
import com.lolaspeak.lolaspeak.services.pronunciation.model.PronunciationResponse
import com.lolaspeak.lolaspeak.services.pronunciation.offline.OfflinePronunciationScorer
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

class PronunciationService(
    private var isBeginnerModel: Boolean,
) : PronunciationServiceType, CoroutineScope by MainScope() {

    private var listener: PronunciationServiceType.PronunciationListener? = null
    private var waitingForRecognitionResult = false
    private var serverUrl: String = PronunciationServiceType.SERVICE_PATH

    init {
        // offline: load the phone recognizer now, so the first answer is not slower than the following ones
        if (OfflineMode.enabled) {
            launch(Dispatchers.IO) { OfflinePronunciationScorer.warmUp(SherpaOnnxSpeech.context()) }
        }
    }

    override fun setServerUrl(url: String) {
        serverUrl = url.ifEmpty { PronunciationServiceType.SERVICE_PATH }
    }

    override fun recognize(filepath: String, target: String) {
        waitingForRecognitionResult = true
        val preparedFilepath = filepath.replace(".wav", "-prepared.wav")
        val exe = " -i $filepath -ar 16000 -b:a 16k -ac 1 -y $preparedFilepath"
        launch(Dispatchers.IO) {
            com.arthenica.ffmpegkit.FFmpegKit.execute(exe)
            if (OfflineMode.enabled) {
                startOfflineRecognition(preparedFilepath, target)
            } else {
                startServerSideRecognition(preparedFilepath, target)
            }
        }
    }

    /** Offline mode: no server. The Pronunciada phone recognizer runs on the device (OfflinePronunciationScorer). */
    private suspend fun startOfflineRecognition(preparedFilepath: String, target: String) {
        try {
            val response = OfflinePronunciationScorer.score(SherpaOnnxSpeech.context(), preparedFilepath, target)
            if (waitingForRecognitionResult) {
                waitingForRecognitionResult = false
                withContext(Dispatchers.Main) {
                    listener?.pronunciationOnRecognized(response, preparedFilepath)
                }
            }
        } catch (e: Exception) {
            waitingForRecognitionResult = false
            withContext(Dispatchers.Main) {
                listener?.pronunciationOnError(e)
            }
        }
    }

    private suspend fun startServerSideRecognition(preparedFilepath: String, target: String) {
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
                .addFormDataPart(
                    "calculate_intonation",
                    "1",
                )
                .addFormDataPart(
                    "beginner_model",
                    if (isBeginnerModel) "1" else "0",
                )
                .build()
            val credential = Credentials.basic(
                PronunciationServiceType.SERVICE_USER_NAME,
                PronunciationServiceType.SERVICE_PASSWORD,
            )
            val okHttpClient = OkHttpClient.Builder()
                .connectTimeout(2, TimeUnit.MINUTES)
                .readTimeout(2, TimeUnit.MINUTES)
                .writeTimeout(2, TimeUnit.MINUTES)
                .build()
            val request = Request.Builder()
                .url(serverUrl)
                .addHeader(HttpHeaders.AUTHORIZATION, credential)
                .post(requestBody)
                .build()
            val response = okHttpClient.newCall(request).execute()
            val responseResult = Gson().fromJson(
                response.body?.string(),
                PronunciationResponse::class.java,
            )
            if (waitingForRecognitionResult) {
                waitingForRecognitionResult = false
                withContext(Dispatchers.Main) {
                    listener?.pronunciationOnRecognized(responseResult, preparedFilepath)
                }
            }
        } catch (e: Exception) {
            waitingForRecognitionResult = false
            withContext(Dispatchers.Main) {
                listener?.pronunciationOnError(e)
            }
        }
    }

    override fun cancel() {
        waitingForRecognitionResult = false
    }

    override fun setListener(listener: PronunciationServiceType.PronunciationListener) {
        this.listener = listener
    }

    override fun setIsBeginnerModel(value: Boolean) {
        isBeginnerModel = value
    }
}
