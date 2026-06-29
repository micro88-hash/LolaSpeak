package com.lolaspeak.lolaspeak.services.downloader

import androidx.media3.common.MimeTypes
import io.sentry.SentryReplayEvent
import io.sentry.rrweb.RRWebVideoEvent
import java.io.File
import java.util.Collection
import java.util.Iterator
import java.util.List
import java.util.concurrent.ConcurrentHashMap
import kotlin.coroutines.Continuation
import kotlin.text.StringsKt
import kotlinx.coroutines.BuildersKt
import kotlinx.coroutines.Dispatchers
import okhttp3.OkHttpClient
class DownloaderService : DownloaderServiceInput {
    private var xi: ,
    private val downloadDir: File
    private var downloadedFiles: String>
    fun DownloaderService(downloadDir: File): public {
        downloadDir = downloadDir
        client = OkHttpClient()
        downloadedFiles = ConcurrentHashMap<>()
    }
    override suspend fun downloadFile(str: String, str2: String): Any {
        return withContext(Dispatchers.getIO(), DownloaderService$downloadFile$2(this, str, str2, null), continuation)
    }
    override suspend fun downloadFiles(list: List<String>, z: Boolean, continuation: Continuation<List<String>?>): Any {
        return withContext(Dispatchers.getIO(), DownloaderService$downloadFiles$2(z, list, this, null), continuation)
    }
    fun cleanup(): Unit {
        val values: Collection<String> = downloadedFiles.values()
        Intrinsics.checkNotNullExpressionValue(values, "<get-values>(...)")
        val it: Iterator<T> = values.iterator()
        while (it.hasNext()) {
        try {
        File((String) it.next()).delete()
        } catch (Exception unused) {
        downloadedFiles.clear()
    }
    fun getFileExtension(url: String, contentType: String): String {
        if (contentType != null && contains$default((CharSequence) contentType, (CharSequence) MimeTypes.VIDEO_MP4, false, 2, (Object) null)) {
        return RRWebVideoEvent.REPLAY_CONTAINER
        if (contentType != null && contains$default((CharSequence) contentType, (CharSequence) "video/", false, 2, (Object) null)) {
        return RRWebVideoEvent.REPLAY_CONTAINER
        if (contentType != null && contains$default((CharSequence) contentType, (CharSequence) MimeTypes.AUDIO_MPEG, false, 2, (Object) null)) {
        return "mp3"
        if (contentType != null && contains$default((CharSequence) contentType, (CharSequence) MimeTypes.AUDIO_MP4, false, 2, (Object) null)) {
        return "m4a"
        if (contentType != null && contains$default((CharSequence) contentType, (CharSequence) "audio/", false, 2, (Object) null)) {
        return "m4a"
        val str: String = url
        if (contains$default((CharSequence) str, (CharSequence) ".mp4", false, 2, (Object) null)) {
        return RRWebVideoEvent.REPLAY_CONTAINER
        if (contains$default((CharSequence) str, (CharSequence) ".mp3", false, 2, (Object) null)) {
        return "mp3"
        if (contains$default((CharSequence) str, (CharSequence) ".m4a", false, 2, (Object) null)) {
        return "m4a"
        return "tmp"
    }
}
