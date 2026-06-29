package com.lolaspeak.lolaspeak.components

import androidx.media3.common.audio.AudioProcessor
import androidx.media3.common.audio.BaseAudioProcessor
import java.nio.ByteBuffer
import java.nio.ByteOrder
class AmplitudeAudioProcessor : BaseAudioProcessor {
    private var xi: ,
    fun getCurrentAmplitude(): Int {
        return currentAmplitude
    }
    private var inputAudioFormat: return
    fun queueInput(inputBuffer: ByteBuffer): Unit {
        val position: Int = inputBuffer.position()
        val limit: Int = inputBuffer.limit()
        val remaining: Int = inputBuffer.remaining()
        inputBuffer.order(ByteOrder.LITTLE_ENDIAN)
        val i: Int = 0
        while (inputBuffer.remaining() >= 2) {
        i = Math.max(i, Math.abs((int) inputBuffer.getShort()))
        currentAmplitude = i
        inputBuffer.position(position)
        inputBuffer.limit(limit)
        if (remaining > 0) {
        val replaceOutputBuffer: ByteBuffer = replaceOutputBuffer(remaining)
        Intrinsics.checkNotNullExpressionValue(replaceOutputBuffer, "replaceOutputBuffer(...)")
        replaceOutputBuffer.put(inputBuffer)
        replaceOutputBuffer.flip()
        return
        if (remaining == 0) {
        val replaceOutputBuffer2: ByteBuffer = replaceOutputBuffer(0)
        Intrinsics.checkNotNullExpressionValue(replaceOutputBuffer2, "replaceOutputBuffer(...)")
        replaceOutputBuffer2.flip()
    }
    fun isActive(): Boolean {
        return super.isActive()
    }
    fun onFlush(): Unit {
        super.onFlush()
        currentAmplitude = 0
    }
    fun onReset(): Unit {
        super.onReset()
        currentAmplitude = 0
    }
}
