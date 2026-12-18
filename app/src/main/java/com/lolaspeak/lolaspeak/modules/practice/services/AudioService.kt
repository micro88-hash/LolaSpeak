package com.lolaspeak.lolaspeak.modules.practice.services

import com.lolaspeak.lolaspeak.services.jsonassets.setDbAnimation
import android.animation.Animator
import android.media.AudioAttributes
import android.media.MediaPlayer
import android.os.Handler
import android.os.Looper
import com.airbnb.lottie.LottieAnimationView
import com.lolaspeak.lolaspeak.networking.SimpleFileDownloader
import java.io.File
import java.io.FileOutputStream
import java.io.IOException
import rm.com.audiowave.AudioWaveView

class AudioService(
    tracksByIndex: Map<Int, String>,
    private val playInTitle: LottieAnimationView,
    private val callback: AudioServiceInput.Callback
) : AudioServiceInput {

    private val tracks: MutableMap<Int, ByteArray> = HashMap()
    private val TAG = "AudioService"
    private val audioProgressUpdateHandler = Handler(Looper.getMainLooper())
    private var mediaPlayer: MediaPlayer? = null
    private var audioProgressUpdateRunnable: Runnable

    init {
        playInTitle.setDbAnimation("playback_static.json")
        playInTitle.repeatMode = 1
        playInTitle.repeatCount = -1
        playInTitle.playAnimation()
        playInTitle.addAnimatorListener(object : Animator.AnimatorListener {
            override fun onAnimationCancel(animation: Animator) {
            }

            override fun onAnimationEnd(animation: Animator) {
            }

            override fun onAnimationStart(animation: Animator) {
            }

            override fun onAnimationRepeat(animation: Animator) {
                val player = mediaPlayer
                if (player != null && !player.isPlaying) {
                    playInTitle.setDbAnimation("playback_static.json")
                    playInTitle.playAnimation()
                }
            }
        })
        audioProgressUpdateRunnable = Runnable {
            val player = mediaPlayer
            if (player != null) {
                callback.onProgress(player.currentPosition, player.duration)
            }
            audioProgressUpdateHandler.postDelayed(audioProgressUpdateRunnable, 40L)
        }
        for (index in tracksByIndex.keys) {
            Thread {
                try {
                    val bytes = SimpleFileDownloader.getBytesFromUrl(tracksByIndex[index] as String)
                    tracks[index] = bytes
                } catch (_: Exception) {
                }
            }.start()
        }
    }

    private fun prepareAudio(trackData: ByteArray) {
        try {
            val tempFile = File.createTempFile("segment", "mp3")
            tempFile.deleteOnExit()
            val outputStream = FileOutputStream(tempFile)
            outputStream.write(trackData)
            outputStream.close()
            mediaPlayer = MediaPlayer()
            mediaPlayer!!.setOnCompletionListener { completedPlayer ->
                completedPlayer.seekTo(0)
                callback.onCompleted()
            }
            mediaPlayer!!.setDataSource(tempFile.absolutePath)
            mediaPlayer!!.setAudioAttributes(
                AudioAttributes.Builder()
                    .setContentType(AudioAttributes.CONTENT_TYPE_MUSIC)
                    .setUsage(AudioAttributes.USAGE_MEDIA)
                    .build()
            )
            mediaPlayer!!.prepare()
        } catch (_: IOException) {
        }
    }

    override fun play(trackIndex: Int) {
        val trackData = tracks[trackIndex]
        if (trackData == null) {
            return
        }
        if (mediaPlayer == null) {
            prepareAudio(trackData)
        }
        mediaPlayer!!.start()
        playInTitle.setDbAnimation("playback_dynamic.json")
        playInTitle.playAnimation()
        audioProgressUpdateHandler.post(audioProgressUpdateRunnable)
    }

    override fun pause() {
        audioProgressUpdateHandler.removeCallbacks(audioProgressUpdateRunnable)
        if (mediaPlayer == null) {
            return
        }
        playInTitle.pauseAnimation()
        mediaPlayer!!.pause()
    }

    override fun stop() {
        audioProgressUpdateHandler.removeCallbacks(audioProgressUpdateRunnable)
        if (mediaPlayer == null) {
            return
        }
        mediaPlayer!!.stop()
        mediaPlayer!!.reset()
        mediaPlayer!!.release()
        mediaPlayer = null
        playInTitle.pauseAnimation()
        playInTitle.setDbAnimation("playback_static.json")
    }

    override fun isPlaying(): Boolean {
        val player = mediaPlayer
        return player != null && player.isPlaying
    }

    override fun drawWave(audioWaveView: AudioWaveView, trackIndex: Int) {
        val trackData = tracks[trackIndex]
        if (trackData == null) {
            return
        }
        audioWaveView.setRawData(trackData)
    }

    override fun seekToPercent(percent: Float) {
        val player = mediaPlayer
        if (player == null) {
            return
        }
        player.seekTo((player.duration.toFloat() * percent).toInt() / 100)
    }
}
