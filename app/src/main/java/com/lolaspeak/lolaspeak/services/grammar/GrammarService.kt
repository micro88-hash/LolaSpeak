package com.lolaspeak.lolaspeak.services.grammar

import com.arthenica.ffmpegkit.FFmpegKit
import com.google.gson.Gson
import com.google.gson.GsonBuilder
import com.google.gson.annotations.SerializedName
import com.lolaspeak.lolaspeak.services.grammar.model.GrammarResult
import com.lolaspeak.lolaspeak.networking.OfflineMode
import com.lolaspeak.lolaspeak.services.offlinespeech.LocalGrammarCompare
import com.lolaspeak.lolaspeak.services.offlinespeech.SherpaOnnxSpeech
import com.lolaspeak.lolaspeak.services.tutor.OfflineTutor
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
import okhttp3.RequestBody.Companion.toRequestBody
import okhttp3.ResponseBody

class GrammarService : GrammarServiceType, CoroutineScope by MainScope() {

    private var listener: GrammarServiceType.GrammarListener? = null

    override fun setListener(listener: GrammarServiceType.GrammarListener) {
        this.listener = listener
    }

    override fun recognizeWithCallback(
        filepath: String,
        target: String?,
        withNativeness: Boolean,
        goalText: String?,
        isNewRecognition: Boolean,
    ) {
        launch(Dispatchers.IO) {
            startGrammarRecognitionWithCallback(
                filepath,
                target,
                withNativeness,
                goalText,
                isNewRecognition,
            )
        }
    }

    private suspend fun startGrammarRecognitionWithCallback(
        filepath: String,
        target: String?,
        withNativeness: Boolean,
        goalText: String?,
        isNewRecognition: Boolean,
    ) {
        val startTime = System.currentTimeMillis()
        try {
            val recognizeResponse = recognizeText(filepath, isNewRecognition)
            val endTime = System.currentTimeMillis()
            val recognitionDurationSeconds = (endTime - startTime) / 1000f
            val grammarResponse = recognizeGrammar(
                recognizeResponse,
                target,
                withNativeness,
                goalText,
            )
            withContext(Dispatchers.Main) {
                listener?.onRecognized(recognizeResponse, grammarResponse, recognitionDurationSeconds)
            }
        } catch (e: Exception) {
            withContext(Dispatchers.Main) {
                listener?.onError(e)
            }
        }
    }

    override suspend fun recognizeText(filepath: String, isNewRecognition: Boolean): String {
        val preparedPath = filepath.replace(".wav", "-prepared.wav")
        FFmpegKit.execute(" -i $filepath -ar 16000 -b:a 16k -ac 1 -y $preparedPath")
        if (OfflineMode.enabled) {
            // offline: on-device speech recognition (sherpa-onnx, Moonshine) instead of masha.app /recognize
            return SherpaOnnxSpeech.transcribeWav(SherpaOnnxSpeech.context(), File(preparedPath))
        }
        return sendRecognizeTextRequest(
            MultipartBody.Builder()
                .setType(MultipartBody.FORM)
                .addFormDataPart(
                    "file",
                    File(preparedPath).name,
                    File(preparedPath).asRequestBody("audio/*".toMediaType()),
                )
                .build(),
            isNewRecognition,
        )
    }

    override suspend fun recognizeText(wavData: ByteArray): String {
        if (OfflineMode.enabled) {
            return SherpaOnnxSpeech.transcribeWav(SherpaOnnxSpeech.context(), wavData)
        }
        return sendRecognizeTextRequest(
            MultipartBody.Builder()
                .setType(MultipartBody.FORM)
                .addFormDataPart(
                    "file",
                    "file.wav",
                    wavData.toRequestBody("audio/*".toMediaType()),
                )
                .build(),
            isNewRecognition = false,
        )
    }

    private fun sendRecognizeTextRequest(requestBody: MultipartBody, isNewRecognition: Boolean): String {
        val auth = Credentials.basic(
            GrammarServiceType.SERVICE_RECOGNIZE_USER_NAME,
            GrammarServiceType.SERVICE_RECOGNIZE_PASSWORD,
        )
        val url = if (isNewRecognition) {
            GrammarServiceType.SERVICE_RECOGNIZE_PATH_NEW
        } else {
            GrammarServiceType.SERVICE_RECOGNIZE_PATH
        }
        val response = OkHttpClient.Builder()
            .connectTimeout(2, TimeUnit.MINUTES)
            .readTimeout(2, TimeUnit.MINUTES)
            .writeTimeout(2, TimeUnit.MINUTES)
            .build()
            .newCall(
                Request.Builder()
                    .url(url)
                    .addHeader(HttpHeaders.AUTHORIZATION, auth)
                    .post(requestBody)
                    .build(),
            )
            .execute()
        val body = response.body?.string()
        return Gson()
            .fromJson(body, RecognizeResponse::class.java)
            .result
            .trim()
    }

    override suspend fun recognizeGrammar(
        recognizedText: String,
        target: String?,
        withNativeness: Boolean,
        goalText: String?,
    ): GrammarResult {
        val trimmed = recognizedText.trim()
        if (trimmed.isEmpty()) {
            throw Exception("Recognized text is empty.")
        }
        if (trimmed.length > 500) {
            throw TextLengthLimitException("Text length exceeds the limit of 500 characters.")
        }
        if (OfflineMode.enabled) {
            // offline: grammar of the learner's sentence from the offline tutor (rules + T5 grammar model),
            // meaning against the target sentence by a local word comparison
            val context = SherpaOnnxSpeech.context()
            val correction = runCatching {
                OfflineTutor.checkGrammar(context, trimmed, OfflineTutor.userLevel(context))
            }.onFailure { android.util.Log.e("LolaTutor", "offline grammar check failed", it) }.getOrNull()
            return LocalGrammarCompare.fromCorrection(
                trimmed, correction?.corrected, correction?.natural, target, withNativeness, goalText,
            )
        }
        return getGrammarResultResponse(trimmed, target, withNativeness, goalText)
    }

    private fun getGrammarResultResponse(
        recognized: String,
        target: String?,
        withNativeness: Boolean,
        goalText: String?,
    ): GrammarResult {
        val gson = GsonBuilder().serializeNulls().create()
        val compareRequest = CompareRequest(recognized, target, goalText)
        val requestBody = gson.toJson(compareRequest)
            .toRequestBody("application/json; charset=utf-8".toMediaType())
        val auth = Credentials.basic(
            GrammarServiceType.SERVICE_COMPARE_USER_NAME,
            GrammarServiceType.SERVICE_COMPARE_PASSWORD,
        )
        val url = if (withNativeness) {
            GrammarServiceType.SERVICE_COMPARE_NATIVENESS_PATH
        } else {
            GrammarServiceType.SERVICE_COMPARE_PATH
        }
        val body: ResponseBody? = OkHttpClient.Builder()
            .connectTimeout(2, TimeUnit.MINUTES)
            .readTimeout(2, TimeUnit.MINUTES)
            .writeTimeout(2, TimeUnit.MINUTES)
            .build()
            .newCall(
                Request.Builder()
                    .url(url)
                    .addHeader(HttpHeaders.AUTHORIZATION, auth)
                    .post(requestBody)
                    .build(),
            )
            .execute()
            .body
        return gson.fromJson(body?.string(), GrammarResult::class.java)
    }

    private data class RecognizeResponse(val result: String)

    private data class CompareRequest(
        @SerializedName("recognized_sentence")
        val recognizedSentence: String,
        @SerializedName("target_sentence")
        val targetSentence: String?,
        @SerializedName("goal_text")
        val goalText: String?,
    )

    class TextLengthLimitException(message: String) : Exception(message)
}
