package com.lolaspeak.lolaspeak.modules.firstlaunch.adapter.viewholders;

import android.content.Context;
import android.net.Uri;
import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.media3.common.MediaItem;
import androidx.media3.exoplayer.ExoPlayer;
import com.lolaspeak.lolaspeak.R;
import com.lolaspeak.lolaspeak.databinding.FirstLaunchWelcomeAboardViewBinding;
import com.lolaspeak.lolaspeak.modules.firstlaunch.adapter.FirstLaunchPageAdapter;
import com.lolaspeak.lolaspeak.modules.firstlaunch.model.FirstLaunchPageItem;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* compiled from: FirstLaunchWelcomeAboardViewHolder.kt */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\u0006\u0010\f\u001a\u00020\u000bJ\u0006\u0010\r\u001a\u00020\u000bJ\u0006\u0010\u000e\u001a\u00020\u000bJ\u000e\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u0011R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/firstlaunch/adapter/viewholders/FirstLaunchWelcomeAboardViewHolder;", "Lcom/lolaspeak/lolaspeak/modules/firstlaunch/adapter/FirstLaunchPageAdapter$FirstLaunchPageViewHolder;", "binding", "Lcom/lolaspeak/lolaspeak/databinding/FirstLaunchWelcomeAboardViewBinding;", "<init>", "(Lcom/lolaspeak/lolaspeak/databinding/FirstLaunchWelcomeAboardViewBinding;)V", "item", "Lcom/lolaspeak/lolaspeak/modules/firstlaunch/model/FirstLaunchPageItem;", "player", "Landroidx/media3/exoplayer/ExoPlayer;", "bind", "", "pauseVideo", "playVideo", "releaseResources", "updateWelcomeText", "name", "", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class FirstLaunchWelcomeAboardViewHolder extends FirstLaunchPageAdapter.FirstLaunchPageViewHolder {
    private final FirstLaunchWelcomeAboardViewBinding binding;
    private FirstLaunchPageItem item;
    private ExoPlayer player;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public FirstLaunchWelcomeAboardViewHolder(com.lolaspeak.lolaspeak.databinding.FirstLaunchWelcomeAboardViewBinding r3) {
        /*
            r2 = this;
            java.lang.String r0 = "binding"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            androidx.constraintlayout.widget.ConstraintLayout r0 = r3.getRoot()
            java.lang.String r1 = "getRoot(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r1)
            android.view.View r0 = (android.view.View) r0
            r2.<init>(r0)
            r2.binding = r3
            android.view.View r2 = r2.itemView
            android.content.Context r2 = r2.getContext()
            if (r2 == 0) goto L39
            int r0 = com.lolaspeak.lolaspeak.R.string.onboarding_welcome_screen_personal_plan
            java.lang.String r0 = r2.getString(r0)
            java.lang.String r1 = "getString(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r1)
            android.widget.TextView r3 = r3.titleTextView
            int r1 = com.lolaspeak.lolaspeak.R.string.onboarding_welcome_screen_create_plan
            java.lang.Object[] r0 = new java.lang.Object[]{r0}
            java.lang.String r2 = r2.getString(r1, r0)
            java.lang.CharSequence r2 = (java.lang.CharSequence) r2
            r3.setText(r2)
        L39:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.firstlaunch.adapter.viewholders.FirstLaunchWelcomeAboardViewHolder.<init>(com.lolaspeak.lolaspeak.databinding.FirstLaunchWelcomeAboardViewBinding):void");
    }

    @Override // com.lolaspeak.lolaspeak.modules.firstlaunch.adapter.FirstLaunchPageAdapter.FirstLaunchPageViewHolder
    public void bind(FirstLaunchPageItem item) {
        Intrinsics.checkNotNullParameter(item, "item");
        super.bind(item);
        this.item = item;
        if (this.itemView.getContext() != null) {
            ExoPlayer build = new ExoPlayer.Builder(this.itemView.getContext()).build();
            this.player = build;
            Intrinsics.checkNotNull(build);
            build.setRepeatMode(1);
            ExoPlayer exoPlayer = this.player;
            Intrinsics.checkNotNull(exoPlayer);
            exoPlayer.setVolume(0.0f);
            ExoPlayer exoPlayer2 = this.player;
            Intrinsics.checkNotNull(exoPlayer2);
            exoPlayer2.setVideoSurfaceView(this.binding.videoTexture);
            MediaItem fromUri = MediaItem.fromUri(new Uri.Builder().scheme("android.resource").path(String.valueOf(R.raw.onboarding_graph)).build());
            Intrinsics.checkNotNullExpressionValue(fromUri, "fromUri(...)");
            ExoPlayer exoPlayer3 = this.player;
            if (exoPlayer3 != null) {
                exoPlayer3.setMediaItem(fromUri);
            }
            ExoPlayer exoPlayer4 = this.player;
            if (exoPlayer4 != null) {
                exoPlayer4.prepare();
            }
        }
    }

    public final void pauseVideo() {
        ExoPlayer exoPlayer;
        ExoPlayer exoPlayer2 = this.player;
        if (exoPlayer2 == null || !exoPlayer2.isPlaying() || (exoPlayer = this.player) == null) {
            return;
        }
        exoPlayer.pause();
    }

    public final void playVideo() {
        ExoPlayer exoPlayer;
        if (this.item == null || (exoPlayer = this.player) == null) {
            return;
        }
        exoPlayer.play();
    }

    public final void releaseResources() {
        ExoPlayer exoPlayer = this.player;
        if (exoPlayer != null) {
            exoPlayer.clearVideoSurface();
        }
        ExoPlayer exoPlayer2 = this.player;
        if (exoPlayer2 != null) {
            exoPlayer2.stop();
        }
        ExoPlayer exoPlayer3 = this.player;
        if (exoPlayer3 != null) {
            exoPlayer3.release();
        }
        this.player = null;
    }

    public final void updateWelcomeText(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        Context context = this.itemView.getContext();
        if (context == null) {
            return;
        }
        if (name.length() == 0) {
            this.binding.welcomeTextView.setText(context.getString(R.string.onboarding_welcome_screen_greetings));
            return;
        }
        String string = context.getString(R.string.onboarding_welcome_screen_greetings_with_name, name);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        SpannableString spannableString = new SpannableString(string);
        SpannableString spannableString2 = spannableString;
        int indexOf$default = StringsKt.indexOf$default((CharSequence) spannableString2, name, 0, false, 6, (Object) null);
        spannableString.setSpan(new ForegroundColorSpan(ContextCompat.getColor(context, R.color.text_label01)), indexOf$default, name.length() + indexOf$default, 33);
        this.binding.welcomeTextView.setText(spannableString2, TextView.BufferType.SPANNABLE);
    }
}
