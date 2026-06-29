package com.lolaspeak.lolaspeak.services.audiorecorder

import android.content.Context
import android.media.AudioRecord
import android.os.Handler
import android.os.Looper
import androidx.media3.extractor.AacUtil
import com.facebook.appevents.iap.InAppPurchaseConstants
import com.lolaspeak.lolaspeak.extensions.ShortArrayExtKt
import com.lolaspeak.lolaspeak.services.audiorecorder.AudioRecorderServiceType
import com.sun.jna.Callback
import java.io.File
import java.io.IOException
import java.nio.ByteBuffer
import java.nio.ByteOrder
import java.util.ArrayList
import java.util.Arrays
import java.util.List
import java.util.concurrent.atomic.AtomicBoolean
import kotlin.Unit
import kotlin.collections.ArraysKt
import kotlin.collections.CollectionsKt
import kotlin.text.Charsets
class AudioRecorderService : AudioRecorderServiceType {
    private var k: ,
    private val INITIAL_CALLBACK_DELAY: Long
    private val INPUT_BUFFER_SIZE: Int
    private val MINIMAL_AMPLITUDE: Int
    private val SAMPLE_RATE: Int
    private var audioRecord: AudioRecord
    private var callback: Callback
    private val endOfSpeechHandler: Handler
    private var endOfSpeechTimeout: Long
    private val filesDir: File
    private val floatWindow: Array<Float>
    private var hasStartedWholeTimeout: Boolean
    private val isRecording: AtomicBoolean
    private val mainHandler: Handler
    private val recordingBuffer: List<Short>
    private var recordingThread: Thread
    private var recordingThreadStartTime: Long
    private val startOfSpeechHandler: Handler
    private var startOfSpeechTimeout: Long
    private val wholeSpeechHandler: Handler
    fun AudioRecorderService(context: Context): public {
        val filesDir: File = context.getFilesDir()
        Intrinsics.checkNotNullExpressionValue(filesDir, "getFilesDir(...)")
        filesDir = filesDir
        floatWindow = float[AacUtil.AAC_HE_V1_MAX_RATE_BYTES_PER_SECOND]
        recordingBuffer = ArrayList()
        isRecording = AtomicBoolean(false)
        mainHandler = Handler(Looper.getMainLooper())
        startOfSpeechHandler = Handler(Looper.getMainLooper())
        endOfSpeechHandler = Handler(Looper.getMainLooper())
        wholeSpeechHandler = Handler(Looper.getMainLooper())
    }
    fun setListener(callback: Callback): Unit {
        callback = callback
    }
    fun initialize(): Unit {
        if (audioRecord != null) {
        return
        val audioRecord: AudioRecord = AudioRecord(1, AacUtil.AAC_HE_V1_MAX_RATE_BYTES_PER_SECOND, 16, 2, 3200)
        audioRecord = audioRecord
        audioRecord.startRecording()
    }
    fun start(startOfSpeechTimeout: Long, endOfSpeechTimeout: Long, wholeSpeechTimeout: Long): Unit {
        if (isRecording.get() || audioRecord == null) {
        return
        startOfSpeechTimeout = startOfSpeechTimeout
        endOfSpeechTimeout = endOfSpeechTimeout
        hasStartedWholeTimeout = false
        startOfSpeechHandler.removeCallbacksAndMessages(null)
        endOfSpeechHandler.removeCallbacksAndMessages(null)
        wholeSpeechHandler.removeCallbacksAndMessages(null)
        clearBuffers()
        isRecording.set(true)
        startOfSpeechHandler.postDelayed(Runnable() {             override // java.lang.Runnable
        void run() {
        AudioRecorderService.stop()
        }, startOfSpeechTimeout)
        recordingThreadStartTime = System.currentTimeMillis()
        val thread: Thread = Thread(Runnable() {             override // java.lang.Runnable
        void run() {
        AudioRecorderService.start$lambda$1(AudioRecorderService.this, endOfSpeechTimeout, wholeSpeechTimeout)
        })
        thread.start()
        recordingThread = thread
    }
    private var audioRecord: AudioRecord
    private var sArr: Array<Short>
    private val z: Boolean
    private var read: Int
    private var fArr: Array<Float>
    private var i: Int
    private var read: <
    private var fArr2: Array<Float>
    private var unit: Unit
    private var i2: Int
    private var read: <
    private var unit2: Unit
    private val maxAmplitude: Int
    fun Runnable(): new {
        override // java.lang.Runnable
        void run() {
        AudioRecorderService.stop()
    }
    fun Runnable(): new {
        override // java.lang.Runnable
        void run() {
        AudioRecorderService.stop()
    }
    fun Runnable(): new {
        override // java.lang.Runnable
        void run() {
        AudioRecorderService.start$lambda$1$4(AudioRecorderService.this, z, maxAmplitude)
    }
    private var callback: Callback
    private var callback2: Callback
    private var callback3: Callback
    fun getFloatWindow(): Array<Float> {
        float[] copyOf
        synchronized (floatWindow) {
        val fArr: Array<Float> = floatWindow
        copyOf = Arrays.copyOf(fArr, fArr.length)
        Intrinsics.checkNotNullExpressionValue(copyOf, "copyOf(...)")
        return copyOf
    }
    fun stopInternal(notifyListener: Boolean): Unit {
        val andSet: Boolean = isRecording.getAndSet(false)
        try {
        val thread: Thread = recordingThread
        if (thread != null) {
        thread.join()
        } catch (InterruptedException unused) {
        Thread.currentThread().interrupt()
        recordingThread = null
        startOfSpeechHandler.removeCallbacksAndMessages(null)
        endOfSpeechHandler.removeCallbacksAndMessages(null)
        wholeSpeechHandler.removeCallbacksAndMessages(null)
        if (notifyListener && andSet) {
        mainHandler.post(Runnable() {                 override // java.lang.Runnable
        void run() {
        AudioRecorderService.stopInternal$lambda$0(AudioRecorderService.this)
        })
    }
    private var callback: Callback
    fun stop(): Unit {
        stopInternal(true)
    }
    fun cancel(): Unit {
        stopInternal(false)
    }
    fun release(): Unit {
        cancel()
        clearBuffers()
        val audioRecord: AudioRecord = audioRecord
        if (audioRecord != null) {
        try {
        audioRecord.stop()
        } catch (IllegalStateException unused) {
        audioRecord.release()
        audioRecord = null
    }
    fun clearBuffers(): Unit {
        synchronized (floatWindow) {
        fill$default(floatWindow, 0.0f, 0, 0, 6, (Object) null)
        val unit: Unit = Unit
        synchronized (recordingBuffer) {
        recordingBuffer.clear()
        val unit2: Unit = Unit
    }
    private var r0: Boolean
    private var array: Array<Byte>
    private var shortArray: Array<Short>
    private var order: ByteBuffer
    fun createWavHeader(pcmDataSize: Int, sampleRate: Int): Array<Byte> {
        val order: ByteBuffer = ByteBuffer.allocate(44).order(ByteOrder.LITTLE_ENDIAN)
        val bytes: Array<Byte> = "RIFF".getBytes(Charsets.UTF_8)
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)")
        order.put(bytes)
        order.putInt(pcmDataSize + 36)
        val bytes2: Array<Byte> = "WAVE".getBytes(Charsets.UTF_8)
        Intrinsics.checkNotNullExpressionValue(bytes2, "getBytes(...)")
        order.put(bytes2)
        val bytes3: Array<Byte> = "fmt ".getBytes(Charsets.UTF_8)
        Intrinsics.checkNotNullExpressionValue(bytes3, "getBytes(...)")
        order.put(bytes3)
        order.putInt(16)
        order.putShort((short) 1)
        order.putShort((short) 1)
        order.putInt(sampleRate)
        order.putInt(sampleRate * 2)
        order.putShort((short) 2)
        order.putShort((short) 16)
        val bytes4: Array<Byte> = "data".getBytes(Charsets.UTF_8)
        Intrinsics.checkNotNullExpressionValue(bytes4, "getBytes(...)")
        order.put(bytes4)
        order.putInt(pcmDataSize)
        val array: Array<Byte> = order.array()
        Intrinsics.checkNotNullExpressionValue(array, "array(...)")
        return array
    }
}
