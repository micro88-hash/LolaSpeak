package com.lolaspeak.lolaspeak.utils

import android.content.Context
import android.os.Build
import androidx.media3.common.util.UnstableApi
import androidx.media3.exoplayer.DefaultRenderersFactory
import androidx.media3.exoplayer.ExoPlayer
import androidx.media3.exoplayer.mediacodec.MediaCodecSelector

object ExoPlayerFactory {

    @UnstableApi
    fun create(context: Context): ExoPlayer {
        val renderersFactory = DefaultRenderersFactory(context).apply {
            setExtensionRendererMode(DefaultRenderersFactory.EXTENSION_RENDERER_MODE_ON)
            setEnableDecoderFallback(true)
            setMediaCodecSelector { mimeType, requiresSecureDecoder, requiresTunnelingDecoder ->
                try {
                    MediaCodecSelector.DEFAULT
                        .getDecoderInfos(mimeType, requiresSecureDecoder, requiresTunnelingDecoder)
                        .filterNot { codecInfo ->
                            codecInfo.name.contains("OMX.qcom") &&
                                    Build.MANUFACTURER.equals("Xiaomi", ignoreCase = true)
                        }
                } catch (_: Exception) {
                    MediaCodecSelector.DEFAULT.getDecoderInfos(
                        mimeType,
                        requiresSecureDecoder,
                        requiresTunnelingDecoder,
                    )
                }
            }
        }
        return ExoPlayer.Builder(context)
            .setRenderersFactory(renderersFactory)
            .build()
    }
}
