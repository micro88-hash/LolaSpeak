package com.lolaspeak.lolaspeak.modules.practice.services

import rm.com.audiowave.AudioWaveView

interface AudioServiceInput {

    interface Callback {
        fun onCompleted()

        fun onProgress(currentPosition: Int, duration: Int)
    }

    fun drawWave(audioWaveView: AudioWaveView, trackIndex: Int)

    fun isPlaying(): Boolean

    fun pause()

    fun play(trackIndex: Int)

    fun seekToPercent(percent: Float)

    fun stop()
}
