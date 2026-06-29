package com.lolaspeak.lolaspeak.modules.shareimage.interactor;

import android.content.Context;
import android.net.Uri;
import androidx.core.content.FileProvider;
import com.lolaspeak.lolaspeak.modules.shareimage.presenter.ShareImagePresenterInput;
import java.io.File;
import kotlin.Metadata;
import kotlin.coroutines.CoroutineContext;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.ResponseBody;
import okio.BufferedSink;
import okio.Okio;
import okio.Okio__JvmOkioKt;

/* compiled from: ShareImageInteractor.kt */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u00012\u00020\u0002B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0016J\b\u0010\u0010\u001a\u00020\rH\u0016J\u001a\u0010\u0011\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0005\u001a\u00020\u0006H\u0002J\b\u0010\u0012\u001a\u00020\rH\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u0013\u001a\u00020\u0014X\u0096\u0005¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/shareimage/interactor/ShareImageInteractor;", "Lcom/lolaspeak/lolaspeak/modules/shareimage/interactor/ShareImageInteractorInput;", "Lkotlinx/coroutines/CoroutineScope;", "presenter", "Lcom/lolaspeak/lolaspeak/modules/shareimage/presenter/ShareImagePresenterInput;", "imageUrl", "", "streakCount", "<init>", "(Lcom/lolaspeak/lolaspeak/modules/shareimage/presenter/ShareImagePresenterInput;Ljava/lang/String;Ljava/lang/String;)V", "imageUri", "Landroid/net/Uri;", "initialize", "", "context", "Landroid/content/Context;", "requestShareImage", "downloadImage", "close", "coroutineContext", "Lkotlin/coroutines/CoroutineContext;", "getCoroutineContext", "()Lkotlin/coroutines/CoroutineContext;", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class ShareImageInteractor implements ShareImageInteractorInput, CoroutineScope {
    private final /* synthetic */ CoroutineScope $$delegate_0;
    private Uri imageUri;
    private final String imageUrl;
    private final ShareImagePresenterInput presenter;
    private final String streakCount;

    @Override // kotlinx.coroutines.CoroutineScope
    public CoroutineContext getCoroutineContext() {
        return this.$$delegate_0.getCoroutineContext();
    }

    public ShareImageInteractor(ShareImagePresenterInput presenter, String imageUrl, String streakCount) {
        Intrinsics.checkNotNullParameter(presenter, "presenter");
        Intrinsics.checkNotNullParameter(imageUrl, "imageUrl");
        Intrinsics.checkNotNullParameter(streakCount, "streakCount");
        this.$$delegate_0 = CoroutineScopeKt.MainScope();
        this.presenter = presenter;
        this.imageUrl = imageUrl;
        this.streakCount = streakCount;
    }

    @Override // com.lolaspeak.lolaspeak.modules.shareimage.interactor.ShareImageInteractorInput
    public void initialize(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        BuildersKt.launch(this, Dispatchers.getIO(), null, new ShareImageInteractor$initialize$1(this, context, null), 2, null);
    }

    @Override // com.lolaspeak.lolaspeak.modules.shareimage.interactor.ShareImageInteractorInput
    public void requestShareImage() {
        Uri uri = this.imageUri;
        if (uri != null) {
            ShareImagePresenterInput shareImagePresenterInput = this.presenter;
            Intrinsics.checkNotNull(uri);
            shareImagePresenterInput.presentShareImage(uri);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Uri downloadImage(Context context, String imageUrl) {
        try {
            File file = new File(context.getFilesDir(), "achievement.webp");
            file.deleteOnExit();
            ResponseBody body = new OkHttpClient().newCall(new Request.Builder().url(imageUrl).build()).execute().body();
            if (body != null) {
                BufferedSink buffer = Okio.buffer(Okio__JvmOkioKt.sink$default(file, false, 1, null));
                BufferedSink source = body.getSource();
                try {
                    source = buffer;
                    try {
                        source.writeAll(source);
                        CloseableKt.closeFinally(source, null);
                        CloseableKt.closeFinally(source, null);
                    } finally {
                    }
                } finally {
                }
            }
            return FileProvider.getUriForFile(context, context.getPackageName(), file);
        } catch (Exception unused) {
            return null;
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.shareimage.interactor.ShareImageInteractorInput
    public void close() {
        this.presenter.close();
    }
}
