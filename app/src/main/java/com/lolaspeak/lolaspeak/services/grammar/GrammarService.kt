package com.lolaspeak.lolaspeak.services.grammar

import androidx.constraintlayout.core.motion.utils.TypedValues
import com.arthenica.ffmpegkit.FFmpegKit
import com.facebook.appevents.iap.InAppPurchaseConstants
import com.facebook.share.internal.ShareInternalUtility
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs
import com.google.common.net.HttpHeaders
import com.google.gson.Gson
import com.google.gson.GsonBuilder
import com.google.gson.annotations.SerializedName
import com.lolaspeak.lolaspeak.services.grammar.GrammarServiceType
import com.lolaspeak.lolaspeak.services.grammar.model.GrammarResult
import java.io.File
import java.util.concurrent.TimeUnit
import kotlin.coroutines.Continuation
import kotlin.coroutines.CoroutineContext
import kotlin.text.StringsKt
import kotlinx.coroutines.BuildersKt
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.CoroutineScopeKt
import kotlinx.coroutines.Dispatchers
import okhttp3.Credentials
import okhttp3.MediaType
import okhttp3.MultipartBody
import okhttp3.OkHttpClient
import okhttp3.Request
import okhttp3.RequestBody
import okhttp3.Response
import okhttp3.ResponseBody
data class GrammarService(
    val result: String,
    @SerializedName("goal_text")
    val goalText: String,
    @SerializedName("recognized_sentence")
    val recognizedSentence: String,
    @SerializedName("target_sentence")
    val targetSentence: String
)
