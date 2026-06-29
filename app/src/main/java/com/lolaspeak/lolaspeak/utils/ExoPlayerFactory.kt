package com.lolaspeak.lolaspeak.utils

import android.content.Context
import android.os.Build
import androidx.media3.exoplayer.DefaultRenderersFactory
import androidx.media3.exoplayer.ExoPlayer
import androidx.media3.exoplayer.mediacodec.MediaCodecInfo
import androidx.media3.exoplayer.mediacodec.MediaCodecSelector
import java.util.ArrayList
import java.util.List
import kotlin.text.StringsKt
object ExoPlayerFactory {
    private var xi: ,
    private var defaultRenderersFactory: DefaultRenderersFactory
    fun MediaCodecSelector(): new {
        override // androidx.media3.exoplayer.mediacodec.MediaCodecSelector
        List getDecoderInfos(String str, boolean z, boolean z2) {
        List create$lambda$0$0
        create$lambda$0$0 = ExoPlayerFactory.create$lambda$0$0(str, z, z2)
        return create$lambda$0$0
    }
    private var build: ExoPlayer
    private var build: return
    private var decoderInfos: List<MediaCodecInfo>
    private var arrayList: ArrayList
    private var name: String
    private var z3: Boolean
    private var arrayList: return
}
