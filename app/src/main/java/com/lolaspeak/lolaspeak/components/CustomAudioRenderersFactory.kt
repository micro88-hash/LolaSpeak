package com.lolaspeak.lolaspeak.components

import android.content.Context
import android.os.Handler
import androidx.media3.common.audio.AudioProcessor
import androidx.media3.exoplayer.DefaultRenderersFactory
import androidx.media3.exoplayer.Renderer
import androidx.media3.exoplayer.audio.AudioRendererEventListener
import androidx.media3.exoplayer.audio.AudioSink
import androidx.media3.exoplayer.audio.DefaultAudioSink
import androidx.media3.exoplayer.audio.MediaCodecAudioRenderer
import androidx.media3.exoplayer.mediacodec.MediaCodecSelector
import java.util.ArrayList
class CustomAudioRenderersFactory : DefaultRenderersFactory {
    private var xi: ,
    private val customAudioProcessors: Array<AudioProcessor>
    fun CustomAudioRenderersFactory(context: Context, customAudioProcessors: Array<AudioProcessor>): public {
        super(context)
        context = context
        customAudioProcessors = customAudioProcessors
    }
    fun buildAudioRenderers(context: Context, extensionRendererMode: Int, mediaCodecSelector: MediaCodecSelector, enableDecoderFallback: Boolean, audioSink: AudioSink, eventHandler: Handler, eventListener: AudioRendererEventListener, out: ArrayList<Renderer>): Unit {
        val build: DefaultAudioSink = DefaultAudioSink.Builder(context).setAudioProcessors(customAudioProcessors).build()
        Intrinsics.checkNotNullExpressionValue(build, "build(...)")
        out.add(MediaCodecAudioRenderer(context, mediaCodecSelector, enableDecoderFallback, eventHandler, eventListener, build))
    }
}
