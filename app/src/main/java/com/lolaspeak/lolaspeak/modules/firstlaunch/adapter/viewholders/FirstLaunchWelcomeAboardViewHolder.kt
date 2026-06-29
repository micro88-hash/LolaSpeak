package com.lolaspeak.lolaspeak.modules.firstlaunch.adapter.viewholders

import android.content.Context
import android.net.Uri
import android.text.SpannableString
import android.text.style.ForegroundColorSpan
import android.widget.TextView
import androidx.core.content.ContextCompat
import androidx.media3.common.MediaItem
import androidx.media3.exoplayer.ExoPlayer
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.databinding.FirstLaunchWelcomeAboardViewBinding
import com.lolaspeak.lolaspeak.modules.firstlaunch.adapter.FirstLaunchPageAdapter
import com.lolaspeak.lolaspeak.modules.firstlaunch.model.FirstLaunchPageItem
import kotlin.text.StringsKt
class FirstLaunchWelcomeAboardViewHolder {
    private var xi: ,
    private var item: FirstLaunchPageItem
    private var player: ExoPlayer
    fun FirstLaunchWelcomeAboardViewHolder(r3: FirstLaunchWelcomeAboardViewBinding): public {
        /*
        r2 = this
        val r0: String = "binding"
        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
        val r0: ConstraintLayout = r3.getRoot()
        val r1: String = "getRoot(...)"
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r1)
        val r0: View = (android.view.View) r0
        r2.<init>(r0)
        r2.binding = r3
        val r2: View = r2.itemView
        val r2: Context = r2.getContext()
        if (r2 == 0) goto L39
        val r0: Int = com.lolaspeak.lolaspeak.R.string.onboarding_welcome_screen_personal_plan
        val r0: String = r2.getString(r0)
        val r1: String = "getString(...)"
        kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r1)
        val r3: TextView = r3.titleTextView
        val r1: Int = com.lolaspeak.lolaspeak.R.string.onboarding_welcome_screen_create_plan
        val r0: Array<Any> = java.lang.Object[]{r0}
        val r2: String = r2.getString(r1, r0)
        val r2: CharSequence = (java.lang.CharSequence) r2
        r3.setText(r2)
        L39:
        return
        */
        throw UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.firstlaunch.adapter.viewholders.FirstLaunchWelcomeAboardViewHolder.<init>(com.lolaspeak.lolaspeak.databinding.FirstLaunchWelcomeAboardViewBinding):void")
    }
    fun bind(item: FirstLaunchPageItem): Unit {
        super.bind(item)
        item = item
        if (itemView.getContext() != null) {
        val build: ExoPlayer = ExoPlayer.Builder(itemView.getContext()).build()
        player = build
        Intrinsics.checkNotNull(build)
        build.setRepeatMode(1)
        val exoPlayer: ExoPlayer = player
        Intrinsics.checkNotNull(exoPlayer)
        exoPlayer.setVolume(0.0f)
        val exoPlayer2: ExoPlayer = player
        Intrinsics.checkNotNull(exoPlayer2)
        exoPlayer2.setVideoSurfaceView(binding.videoTexture)
        val fromUri: MediaItem = MediaItem.fromUri(Uri.Builder().scheme("android.resource").path(String.valueOf(R.raw.onboarding_graph)).build())
        Intrinsics.checkNotNullExpressionValue(fromUri, "fromUri(...)")
        val exoPlayer3: ExoPlayer = player
        if (exoPlayer3 != null) {
        exoPlayer3.setMediaItem(fromUri)
        val exoPlayer4: ExoPlayer = player
        if (exoPlayer4 != null) {
        exoPlayer4.prepare()
    }
    fun pauseVideo(): Unit {
        ExoPlayer exoPlayer
        val exoPlayer2: ExoPlayer = player
        if (exoPlayer2 == null || !exoPlayer2.isPlaying() || (exoPlayer = player) == null) {
        return
        exoPlayer.pause()
    }
    fun playVideo(): Unit {
        ExoPlayer exoPlayer
        if (item == null || (exoPlayer = player) == null) {
        return
        exoPlayer.play()
    }
    fun releaseResources(): Unit {
        val exoPlayer: ExoPlayer = player
        if (exoPlayer != null) {
        exoPlayer.clearVideoSurface()
        val exoPlayer2: ExoPlayer = player
        if (exoPlayer2 != null) {
        exoPlayer2.stop()
        val exoPlayer3: ExoPlayer = player
        if (exoPlayer3 != null) {
        exoPlayer3.release()
        player = null
    }
    fun updateWelcomeText(name: String): Unit {
        val context: Context = itemView.getContext()
        if (context == null) {
        return
        if (name.length() == 0) {
        binding.welcomeTextView.setText(context.getString(R.string.onboarding_welcome_screen_greetings))
        return
        val string: String = context.getString(R.string.onboarding_welcome_screen_greetings_with_name, name)
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)")
        val spannableString: SpannableString = SpannableString(string)
        val spannableString2: SpannableString = spannableString
        int indexOf$default = indexOf$default((CharSequence) spannableString2, name, 0, false, 6, (Object) null)
        spannableString.setSpan(ForegroundColorSpan(ContextCompat.getColor(context, R.color.text_label01)), indexOf$default, name.length() + indexOf$default, 33)
        binding.welcomeTextView.setText(spannableString2, TextView.BufferType.SPANNABLE)
    }
}
