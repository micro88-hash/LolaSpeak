package com.lolaspeak.lolaspeak.modules.firstlaunch.adapter.viewholders;

import android.content.Context;
import android.net.Uri;
import androidx.media3.common.MediaItem;
import androidx.media3.exoplayer.ExoPlayer;
import com.lolaspeak.lolaspeak.R;
import com.lolaspeak.lolaspeak.databinding.FirstLaunchGoodHandsViewBinding;
import com.lolaspeak.lolaspeak.modules.firstlaunch.adapter.FirstLaunchPageAdapter;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;

/* compiled from: FirstLaunchGoodHandsViewHolder.kt */
@Metadata(d1 = {"\u0000%\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\b\u0007*\u0001\u000b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\b\u001a\u00020\tH\u0014J\u0006\u0010\r\u001a\u00020\tJ\u0006\u0010\u000e\u001a\u00020\tJ\b\u0010\u000f\u001a\u00020\tH\u0002J\u0006\u0010\u0010\u001a\u00020\tR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\f¨\u0006\u0011"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/firstlaunch/adapter/viewholders/FirstLaunchGoodHandsViewHolder;", "Lcom/lolaspeak/lolaspeak/modules/firstlaunch/adapter/FirstLaunchPageAdapter$FirstLaunchPageViewHolder;", "binding", "Lcom/lolaspeak/lolaspeak/databinding/FirstLaunchGoodHandsViewBinding;", "<init>", "(Lcom/lolaspeak/lolaspeak/databinding/FirstLaunchGoodHandsViewBinding;)V", "player", "Landroidx/media3/exoplayer/ExoPlayer;", "applyWindowInsets", "", "loopListener", "com/lolaspeak/lolaspeak/modules/firstlaunch/adapter/viewholders/FirstLaunchGoodHandsViewHolder$loopListener$1", "Lcom/lolaspeak/lolaspeak/modules/firstlaunch/adapter/viewholders/FirstLaunchGoodHandsViewHolder$loopListener$1;", "startPlayback", "pausePlayback", "seekToStart", "releaseResources", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class FirstLaunchGoodHandsViewHolder extends FirstLaunchPageAdapter.FirstLaunchPageViewHolder {
    private final FirstLaunchGoodHandsViewBinding binding;
    private final FirstLaunchGoodHandsViewHolder$loopListener$1 loopListener;
    private ExoPlayer player;

    /* JADX WARN: Illegal instructions before constructor call */
    /* JADX WARN: Type inference failed for: r0v3, types: [com.lolaspeak.lolaspeak.modules.firstlaunch.adapter.viewholders.FirstLaunchGoodHandsViewHolder$loopListener$1] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public FirstLaunchGoodHandsViewHolder(com.lolaspeak.lolaspeak.databinding.FirstLaunchGoodHandsViewBinding r4) {
        /*
            r3 = this;
            java.lang.String r0 = "binding"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            androidx.constraintlayout.widget.ConstraintLayout r0 = r4.getRoot()
            java.lang.String r1 = "getRoot(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r1)
            android.view.View r0 = (android.view.View) r0
            r3.<init>(r0)
            r3.binding = r4
            com.lolaspeak.lolaspeak.modules.firstlaunch.adapter.viewholders.FirstLaunchGoodHandsViewHolder$loopListener$1 r0 = new com.lolaspeak.lolaspeak.modules.firstlaunch.adapter.viewholders.FirstLaunchGoodHandsViewHolder$loopListener$1
            r0.<init>()
            r3.loopListener = r0
            android.view.View r3 = r3.itemView
            android.content.Context r3 = r3.getContext()
            if (r3 == 0) goto L62
            android.util.Size r0 = com.lolaspeak.lolaspeak.extensions.ContextExtKt.getFullScreenSize(r3)
            int r0 = r0.getWidth()
            float r0 = (float) r0
            android.util.Size r3 = com.lolaspeak.lolaspeak.extensions.ContextExtKt.getFullScreenSize(r3)
            int r3 = r3.getHeight()
            float r3 = (float) r3
            r1 = 0
            int r2 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r2 != 0) goto L3c
            return
        L3c:
            int r1 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r1 != 0) goto L41
            return
        L41:
            float r0 = r0 / r3
            r3 = 1055846127(0x3eeeeeef, float:0.46666667)
            int r1 = (r0 > r3 ? 1 : (r0 == r3 ? 0 : -1))
            r2 = 1065353216(0x3f800000, float:1.0)
            if (r1 <= 0) goto L57
            android.view.TextureView r1 = r4.videoTexture
            r1.setScaleX(r2)
            android.view.TextureView r4 = r4.videoTexture
            float r0 = r0 / r3
            r4.setScaleY(r0)
            return
        L57:
            android.view.TextureView r1 = r4.videoTexture
            float r3 = r3 / r0
            r1.setScaleX(r3)
            android.view.TextureView r3 = r4.videoTexture
            r3.setScaleY(r2)
        L62:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.firstlaunch.adapter.viewholders.FirstLaunchGoodHandsViewHolder.<init>(com.lolaspeak.lolaspeak.databinding.FirstLaunchGoodHandsViewBinding):void");
    }

    @Override // com.lolaspeak.lolaspeak.modules.firstlaunch.adapter.FirstLaunchPageAdapter.FirstLaunchPageViewHolder
    protected void applyWindowInsets() {
        this.itemView.setPadding(0, 0, 0, 0);
    }

    public final void startPlayback() {
        if (this.player != null) {
            seekToStart();
            ExoPlayer exoPlayer = this.player;
            if (exoPlayer != null) {
                exoPlayer.play();
                return;
            }
            return;
        }
        Context context = this.itemView.getContext();
        if (context == null) {
            return;
        }
        ExoPlayer build = new ExoPlayer.Builder(context).build();
        build.setRepeatMode(0);
        build.setVolume(0.0f);
        build.setVideoTextureView(this.binding.videoTexture);
        build.setMediaItems(CollectionsKt.listOf((Object[]) new MediaItem[]{MediaItem.fromUri(startPlayback$resIdToUri(R.raw.first_launch_good_hands)), MediaItem.fromUri(startPlayback$resIdToUri(R.raw.first_launch_good_hands_loop))}));
        build.addListener(this.loopListener);
        build.prepare();
        build.play();
        this.player = build;
    }

    private static final Uri startPlayback$resIdToUri(int i) {
        return new Uri.Builder().scheme("android.resource").path(String.valueOf(i)).build();
    }

    public final void pausePlayback() {
        ExoPlayer exoPlayer = this.player;
        if (exoPlayer != null) {
            exoPlayer.pause();
        }
    }

    private final void seekToStart() {
        ExoPlayer exoPlayer = this.player;
        if (exoPlayer != null) {
            exoPlayer.setRepeatMode(0);
            exoPlayer.seekTo(0, 0L);
        }
    }

    public final void releaseResources() {
        ExoPlayer exoPlayer = this.player;
        if (exoPlayer != null) {
            exoPlayer.release();
        }
        this.player = null;
    }
}
