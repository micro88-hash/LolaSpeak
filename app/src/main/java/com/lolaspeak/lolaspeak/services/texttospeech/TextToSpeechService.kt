package com.lolaspeak.lolaspeak.services.texttospeech

import android.content.Context
import androidx.core.app.NotificationCompat
import com.facebook.share.internal.ShareInternalUtility
import com.lolaspeak.lolaspeak.services.texttospeech.TextToSpeechService
import com.revenuecat.purchases.common.Constants
import java.io.File
import java.io.FileOutputStream
import java.io.InputStream
import java.lang.ref.WeakReference
import java.security.MessageDigest
import java.util.Arrays
import kotlin.Lazy
import kotlin.LazyKt
import kotlin.collections.ArraysKt
import kotlin.coroutines.Continuation
import kotlin.io.ByteStreamsKt
import kotlin.io.CloseableKt
import kotlin.jvm.functions.Function0
import kotlin.jvm.functions.Function1
import kotlin.text.Charsets
import okhttp3.Credentials
import okhttp3.OkHttpClient
import okhttp3.ResponseBody
import retrofit2.Response
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import retrofit2.http.GET
import retrofit2.http.Header
import retrofit2.http.Query
class TextToSpeechService : TextToSpeechServiceInput {
    private var xi: ,
    private val TTS_DIRECTORY: String
    private val context: WeakReference<Context>
    private val Companion: Companion
    private val LOGIN: String
    private val PASSWORD: String
    private val credentials: String
    fun Function0(): new {
        override // kotlin.jvm.functions.Function0
        Object invoke() {
        OkHttpClient httpClient_delegate$lambda$0
        httpClient_delegate$lambda$0 = TextToSpeechService.httpClient_delegate$lambda$0()
        return httpClient_delegate$lambda$0
    }
    fun Function0(): new {
        override // kotlin.jvm.functions.Function0
        Object invoke() {
        Retrofit retrofit_delegate$lambda$0
        retrofit_delegate$lambda$0 = TextToSpeechService.retrofit_delegate$lambda$0()
        return retrofit_delegate$lambda$0
    }
    fun Function0(): new {
        override // kotlin.jvm.functions.Function0
        Object invoke() {
        TextToSpeechService.Companion.Service service_delegate$lambda$0
        service_delegate$lambda$0 = TextToSpeechService.service_delegate$lambda$0()
        return service_delegate$lambda$0
    }
    fun TextToSpeechService(context: WeakReference<Context>): public {
        context = context
    }
    override suspend fun getAudioFile(str: String, str2: String): Any {
        val context: Context = context.get()
        if (context == null) {
        return null
        val audioFile: Any = Companion.getAudioFile(context, str2, str, continuation)
        val audioFile: return == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? audioFile : (File) audioFile
    }
    override suspend fun getAudioFile(r10: Context, r11: String, r12: String): Any {
        /*
        r9 = this
        val r0: Boolean = r13 instanceof com.lolaspeak.lolaspeak.services.texttospeech.TextToSpeechService$Companion$getAudioFile$1
        if (r0 == 0) goto L14
        r0 = r13
        val r0: TextToSpeechService$Companion$getAudioFile$1 = (com.lolaspeak.lolaspeak.services.texttospeech.TextToSpeechService$Companion$getAudioFile$1) r0
        val r1: Int = r0.label
        r2 = -2147483648(0xffffffff80000000, float:-0.0)
        r1 = r1 & r2
        if (r1 == 0) goto L14
        val r13: Int = r0.label
        val r13: Int = r13 - r2
        r0.label = r13
        goto L19
        L14:
        val r0: TextToSpeechService$Companion$getAudioFile$1 = com.lolaspeak.lolaspeak.services.texttospeech.TextToSpeechService$Companion$getAudioFile$1
        r0.<init>(r9, r13)
        L19:
        val r13: Any = r0.result
        val r1: Any = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
        val r2: Int = r0.label
        r3 = 1
        r4 = 0
        if (r2 == 0) goto L47
        if (r2 != r3) goto L3f
        val r9: Any = r0.L$4
        val r9: File = (java.io.File) r9
        val r10: Any = r0.L$3
        val r10: String = (java.lang.String) r10
        val r10: Any = r0.L$2
        val r10: String = (java.lang.String) r10
        val r10: Any = r0.L$1
        val r10: String = (java.lang.String) r10
        val r10: Any = r0.L$0
        val r10: Context = (android.content.Context) r10
        kotlin.ResultKt.throwOnFailure(r13)     // Catch: java.lang.Exception -> La8
        goto L8f
        L3f:
        val r9: IllegalStateException = java.lang.IllegalStateException
        val r10: String = "call to 'resume' before 'invoke' with coroutine"
        r9.<init>(r10)
        throw r9
        L47:
        kotlin.ResultKt.throwOnFailure(r13)
        val r13: String = r9.generateFileName(r11, r12)     // Catch: java.lang.Exception -> La8
        val r2: File = r9.getTTSFile(r10, r13)     // Catch: java.lang.Exception -> La8
        val r5: Boolean = r2.exists()     // Catch: java.lang.Exception -> La8
        if (r5 == 0) goto L63
        val r5: Long = r2.length()     // Catch: java.lang.Exception -> La8
        r7 = 0
        val r5: Int = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
        if (r5 <= 0) goto L63
        return r2
        L63:
        val r9: TextToSpeechService$Companion$Service = r9.getService()     // Catch: java.lang.Exception -> La8
        val r5: String = com.lolaspeak.lolaspeak.services.texttospeech.TextToSpeechService.access$getCredentials$cp()     // Catch: java.lang.Exception -> La8
        val r10: Any = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r10)     // Catch: java.lang.Exception -> La8
        r0.L$0 = r10     // Catch: java.lang.Exception -> La8
        val r10: Any = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r11)     // Catch: java.lang.Exception -> La8
        r0.L$1 = r10     // Catch: java.lang.Exception -> La8
        val r10: Any = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r12)     // Catch: java.lang.Exception -> La8
        r0.L$2 = r10     // Catch: java.lang.Exception -> La8
        val r10: Any = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r13)     // Catch: java.lang.Exception -> La8
        r0.L$3 = r10     // Catch: java.lang.Exception -> La8
        r0.L$4 = r2     // Catch: java.lang.Exception -> La8
        r0.label = r3     // Catch: java.lang.Exception -> La8
        val r13: Any = r9.downloadAudio(r5, r11, r12, r0)     // Catch: java.lang.Exception -> La8
        if (r13 != r1) goto L8e
        return r1
        L8e:
        r9 = r2
        L8f:
        val r13: Response = (retrofit2.Response) r13     // Catch: java.lang.Exception -> La8
        val r10: Boolean = r13.isSuccessful()     // Catch: java.lang.Exception -> La8
        if (r10 == 0) goto La8
        val r10: Any = r13.body()     // Catch: java.lang.Exception -> La8
        val r10: ResponseBody = (okhttp3.ResponseBody) r10     // Catch: java.lang.Exception -> La8
        if (r10 == 0) goto La8
        val r11: TextToSpeechService$Companion = com.lolaspeak.lolaspeak.services.texttospeech.TextToSpeechService.access$getCompanion$p()     // Catch: java.lang.Exception -> La8
        val r9: File = r11.saveAudioFile(r10, r9)     // Catch: java.lang.Exception -> La8
        return r9
        La8:
        return r4
        */
        throw UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.services.texttospeech.TextToSpeechService.Companion.getAudioFile(android.content.Context, java.lang.String, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object")
    }
    fun saveAudioFile(responseBody: ResponseBody, file: File): File {
        try {
        val byteStream: FileOutputStream = responseBody.byteStream()
        try {
        val inputStream: InputStream = byteStream
        byteStream = FileOutputStream(file)
        try {
        ByteStreamsKt.copyTo$default(inputStream, byteStream, 0, 2, null)
        CloseableKt.closeFinally(byteStream, null)
        CloseableKt.closeFinally(byteStream, null)
        return file
        } finally {
        } finally {
        } catch (Exception unused) {
        return null
    }
    fun getTTSFile(context: Context, fileName: String): File {
        val file: File = File(context.getFilesDir(), TextToSpeechService.TTS_DIRECTORY)
        if (!file.exists()) {
        file.mkdirs()
        return File(file, fileName)
    }
    fun generateFileName(voice: String, text: String): String {
        val str: String = voice + Constants.SUBS_ID_BASE_PLAN_ID_SEPARATOR + text
        val messageDigest: MessageDigest = MessageDigest.getInstance("MD5")
        val bytes: Array<Byte> = str.getBytes(Charsets.UTF_8)
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)")
        val digest: Array<Byte> = messageDigest.digest(bytes)
        Intrinsics.checkNotNull(digest)
        return joinToString$default(digest, (CharSequence) "", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, Function1() {                 override // kotlin.jvm.functions.Function1
        Object invoke(Object obj) {
        CharSequence generateFileName$lambda$0
        generateFileName$lambda$0 = TextToSpeechService.Companion.generateFileName$lambda$0(((Byte) obj).byteValue())
        return generateFileName$lambda$0
        }, 30, (Object) null) + ".wav"
    }
    fun getHttpClient(): OkHttpClient {
        return (OkHttpClient) TextToSpeechService.httpClient$delegate.getValue()
    }
    fun getRetrofit(): Retrofit {
        val value: Any = TextToSpeechService.retrofit$delegate.getValue()
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)")
        return (Retrofit) value
    }
    fun getService(): Service {
        val value: Any = TextToSpeechService.service$delegate.getValue()
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)")
        return (Service) value
    }
}
