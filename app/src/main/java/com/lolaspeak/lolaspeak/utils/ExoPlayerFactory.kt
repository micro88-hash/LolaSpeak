package com.lolaspeak.lolaspeak.utils;

import android.content.Context;
import android.os.Build;
import androidx.media3.exoplayer.DefaultRenderersFactory;
import androidx.media3.exoplayer.ExoPlayer;
import androidx.media3.exoplayer.mediacodec.MediaCodecInfo;
import androidx.media3.exoplayer.mediacodec.MediaCodecSelector;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* compiled from: ExoPlayerFactory.kt */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0007¨\u0006\b"}, d2 = {"Lcom/lolaspeak/lolaspeak/utils/ExoPlayerFactory;", "", "<init>", "()V", "create", "Landroidx/media3/exoplayer/ExoPlayer;", "context", "Landroid/content/Context;", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class ExoPlayerFactory {
    public static final ExoPlayerFactory INSTANCE = new ExoPlayerFactory();

    private ExoPlayerFactory() {
    }

    public final ExoPlayer create(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        DefaultRenderersFactory defaultRenderersFactory = new DefaultRenderersFactory(context);
        defaultRenderersFactory.setExtensionRendererMode(1);
        defaultRenderersFactory.setEnableDecoderFallback(true);
        defaultRenderersFactory.setMediaCodecSelector(new MediaCodecSelector() { // from class: com.lolaspeak.lolaspeak.utils.ExoPlayerFactory$$ExternalSyntheticLambda0
            @Override // androidx.media3.exoplayer.mediacodec.MediaCodecSelector
            public final List getDecoderInfos(String str, boolean z, boolean z2) {
                List create$lambda$0$0;
                create$lambda$0$0 = ExoPlayerFactory.create$lambda$0$0(str, z, z2);
                return create$lambda$0$0;
            }
        });
        ExoPlayer build = new ExoPlayer.Builder(context).setRenderersFactory(defaultRenderersFactory).build();
        Intrinsics.checkNotNullExpressionValue(build, "build(...)");
        return build;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List create$lambda$0$0(String mimeType, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(mimeType, "mimeType");
        try {
            List<MediaCodecInfo> decoderInfos = MediaCodecSelector.DEFAULT.getDecoderInfos(mimeType, z, z2);
            Intrinsics.checkNotNullExpressionValue(decoderInfos, "getDecoderInfos(...)");
            ArrayList arrayList = new ArrayList();
            for (Object obj : decoderInfos) {
                String name = ((MediaCodecInfo) obj).name;
                Intrinsics.checkNotNullExpressionValue(name, "name");
                boolean z3 = false;
                if (StringsKt.contains$default((CharSequence) name, (CharSequence) "OMX.qcom", false, 2, (Object) null) && StringsKt.equals(Build.MANUFACTURER, "Xiaomi", true)) {
                    z3 = true;
                }
                if (!z3) {
                    arrayList.add(obj);
                }
            }
            return arrayList;
        } catch (Exception unused) {
            return MediaCodecSelector.DEFAULT.getDecoderInfos(mimeType, z, z2);
        }
    }
}
