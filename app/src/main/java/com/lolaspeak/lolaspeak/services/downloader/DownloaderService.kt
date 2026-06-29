package com.lolaspeak.lolaspeak.services.downloader;

import androidx.media3.common.MimeTypes;
import io.sentry.SentryReplayEvent;
import io.sentry.rrweb.RRWebVideoEvent;
import java.io.File;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.Dispatchers;
import okhttp3.OkHttpClient;

/* compiled from: DownloaderService.kt */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\"\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\f\u001a\u00020\n2\b\u0010\r\u001a\u0004\u0018\u00010\nH\u0096@¢\u0006\u0002\u0010\u000eJ,\u0010\u000f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\u00102\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\n0\u00102\u0006\u0010\u0012\u001a\u00020\u0013H\u0096@¢\u0006\u0002\u0010\u0014J\b\u0010\u0015\u001a\u00020\u0016H\u0016J\u001a\u0010\u0017\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\n2\b\u0010\u0018\u001a\u0004\u0018\u00010\nH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0019"}, d2 = {"Lcom/lolaspeak/lolaspeak/services/downloader/DownloaderService;", "Lcom/lolaspeak/lolaspeak/services/downloader/DownloaderServiceInput;", "downloadDir", "Ljava/io/File;", "<init>", "(Ljava/io/File;)V", "client", "Lokhttp3/OkHttpClient;", "downloadedFiles", "Ljava/util/concurrent/ConcurrentHashMap;", "", "downloadFile", "url", "fileName", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "downloadFiles", "", "urls", "parallel", "", "(Ljava/util/List;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "cleanup", "", "getFileExtension", "contentType", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class DownloaderService implements DownloaderServiceInput {
    private final OkHttpClient client;
    private final File downloadDir;
    private final ConcurrentHashMap<String, String> downloadedFiles;

    public DownloaderService(File downloadDir) {
        Intrinsics.checkNotNullParameter(downloadDir, "downloadDir");
        this.downloadDir = downloadDir;
        this.client = new OkHttpClient();
        this.downloadedFiles = new ConcurrentHashMap<>();
    }

    @Override // com.lolaspeak.lolaspeak.services.downloader.DownloaderServiceInput
    public Object downloadFile(String str, String str2, Continuation<? super String> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new DownloaderService$downloadFile$2(this, str, str2, null), continuation);
    }

    @Override // com.lolaspeak.lolaspeak.services.downloader.DownloaderServiceInput
    public Object downloadFiles(List<String> list, boolean z, Continuation<? super List<String>> continuation) {
        return BuildersKt.withContext(Dispatchers.getIO(), new DownloaderService$downloadFiles$2(z, list, this, null), continuation);
    }

    @Override // com.lolaspeak.lolaspeak.services.downloader.DownloaderServiceInput
    public void cleanup() {
        Collection<String> values = this.downloadedFiles.values();
        Intrinsics.checkNotNullExpressionValue(values, "<get-values>(...)");
        Iterator<T> it = values.iterator();
        while (it.hasNext()) {
            try {
                new File((String) it.next()).delete();
            } catch (Exception unused) {
            }
        }
        this.downloadedFiles.clear();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String getFileExtension(String url, String contentType) {
        if (contentType != null && StringsKt.contains$default((CharSequence) contentType, (CharSequence) MimeTypes.VIDEO_MP4, false, 2, (Object) null)) {
            return RRWebVideoEvent.REPLAY_CONTAINER;
        }
        if (contentType != null && StringsKt.contains$default((CharSequence) contentType, (CharSequence) "video/", false, 2, (Object) null)) {
            return RRWebVideoEvent.REPLAY_CONTAINER;
        }
        if (contentType != null && StringsKt.contains$default((CharSequence) contentType, (CharSequence) MimeTypes.AUDIO_MPEG, false, 2, (Object) null)) {
            return "mp3";
        }
        if (contentType != null && StringsKt.contains$default((CharSequence) contentType, (CharSequence) MimeTypes.AUDIO_MP4, false, 2, (Object) null)) {
            return "m4a";
        }
        if (contentType != null && StringsKt.contains$default((CharSequence) contentType, (CharSequence) "audio/", false, 2, (Object) null)) {
            return "m4a";
        }
        String str = url;
        if (StringsKt.contains$default((CharSequence) str, (CharSequence) ".mp4", false, 2, (Object) null)) {
            return RRWebVideoEvent.REPLAY_CONTAINER;
        }
        if (StringsKt.contains$default((CharSequence) str, (CharSequence) ".mp3", false, 2, (Object) null)) {
            return "mp3";
        }
        if (StringsKt.contains$default((CharSequence) str, (CharSequence) ".m4a", false, 2, (Object) null)) {
            return "m4a";
        }
        return "tmp";
    }
}
