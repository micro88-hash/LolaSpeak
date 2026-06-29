package com.lolaspeak.lolaspeak.modules.shareimage.interactor

import android.content.Context
import android.net.Uri
import androidx.core.content.FileProvider
import com.lolaspeak.lolaspeak.modules.shareimage.presenter.ShareImagePresenterInput
import java.io.File
import kotlin.coroutines.CoroutineContext
import kotlin.io.CloseableKt
import kotlinx.coroutines.BuildersKt
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.CoroutineScopeKt
import kotlinx.coroutines.Dispatchers
import okhttp3.OkHttpClient
import okhttp3.Request
import okhttp3.ResponseBody
import okio.BufferedSink
import okio.Okio
import okio.Okio__JvmOkioKt
class ShareImageInteractor : ShareImageInteractorInput, CoroutineScope {
    private var xi: ,
    private var imageUri: Uri
    private val imageUrl: String
    private val presenter: ShareImagePresenterInput
    private val streakCount: String
    fun getCoroutineContext(): CoroutineContext {
        return $$delegate_0.getCoroutineContext()
    }
    fun ShareImageInteractor(presenter: ShareImagePresenterInput, imageUrl: String, streakCount: String): public {
        $$delegate_0 = CoroutineScopeKt.MainScope()
        presenter = presenter
        imageUrl = imageUrl
        streakCount = streakCount
    }
    fun initialize(context: Context): Unit {
        launch(this, Dispatchers.getIO(), null, ShareImageInteractor$initialize$1(this, context, null), 2, null)
    }
    fun requestShareImage(): Unit {
        val uri: Uri = imageUri
        if (uri != null) {
        val shareImagePresenterInput: ShareImagePresenterInput = presenter
        Intrinsics.checkNotNull(uri)
        shareImagePresenterInput.presentShareImage(uri)
    }
    fun downloadImage(context: Context, imageUrl: String): Uri {
        try {
        val file: File = File(context.getFilesDir(), "achievement.webp")
        file.deleteOnExit()
        val body: ResponseBody = OkHttpClient().newCall(Request.Builder().url(imageUrl).build()).execute().body()
        if (body != null) {
        val buffer: BufferedSink = Okio.buffer(Okio__JvmOkioKt.sink$default(file, false, 1, null))
        val source: BufferedSink = body.getSource()
        try {
        source = buffer
        try {
        source.writeAll(source)
        CloseableKt.closeFinally(source, null)
        CloseableKt.closeFinally(source, null)
        } finally {
        } finally {
        return FileProvider.getUriForFile(context, context.getPackageName(), file)
        } catch (Exception unused) {
        return null
    }
    fun close(): Unit {
        presenter.close()
    }
}
