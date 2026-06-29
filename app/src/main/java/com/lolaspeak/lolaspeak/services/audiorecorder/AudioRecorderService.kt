package com.lolaspeak.lolaspeak.services.audiorecorder;

import android.content.Context;
import android.media.AudioRecord;
import android.os.Handler;
import android.os.Looper;
import androidx.media3.extractor.AacUtil;
import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.lolaspeak.lolaspeak.extensions.ShortArrayExtKt;
import com.lolaspeak.lolaspeak.services.audiorecorder.AudioRecorderServiceType;
import com.sun.jna.Callback;
import java.io.File;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;

/* compiled from: AudioRecorderService.kt */
@Metadata(d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0014\n\u0000\n\u0002\u0010!\n\u0002\u0010\n\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u000b\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u0000 52\u00020\u0001:\u00015B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010 \u001a\u00020!2\u0006\u0010\b\u001a\u00020\tH\u0016J\b\u0010\"\u001a\u00020!H\u0017J \u0010#\u001a\u00020!2\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010$\u001a\u00020\u001bH\u0016J\b\u0010%\u001a\u00020\u000bH\u0002J\u0010\u0010&\u001a\u00020!2\u0006\u0010'\u001a\u00020\u001eH\u0002J\b\u0010(\u001a\u00020!H\u0016J\b\u0010)\u001a\u00020!H\u0016J\b\u0010*\u001a\u00020!H\u0016J\b\u0010+\u001a\u00020!H\u0002J\u000e\u0010,\u001a\u00020-H\u0096@¢\u0006\u0002\u0010.J\b\u0010/\u001a\u000200H\u0016J\u0018\u00101\u001a\u0002002\u0006\u00102\u001a\u0002032\u0006\u00104\u001a\u000203H\u0002R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0016X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0016X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0016X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u0016X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u001bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u001bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001d\u001a\u00020\u001eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020\u001bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u00066"}, d2 = {"Lcom/lolaspeak/lolaspeak/services/audiorecorder/AudioRecorderService;", "Lcom/lolaspeak/lolaspeak/services/audiorecorder/AudioRecorderServiceType;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "filesDir", "Ljava/io/File;", Callback.METHOD_NAME, "Lcom/lolaspeak/lolaspeak/services/audiorecorder/AudioRecorderServiceType$Callback;", "floatWindow", "", "recordingBuffer", "", "", "isRecording", "Ljava/util/concurrent/atomic/AtomicBoolean;", "audioRecord", "Landroid/media/AudioRecord;", "recordingThread", "Ljava/lang/Thread;", "mainHandler", "Landroid/os/Handler;", "startOfSpeechHandler", "endOfSpeechHandler", "wholeSpeechHandler", "startOfSpeechTimeout", "", "endOfSpeechTimeout", "hasStartedWholeTimeout", "", "recordingThreadStartTime", "setListener", "", "initialize", "start", "wholeSpeechTimeout", "getFloatWindow", "stopInternal", "notifyListener", "stop", "cancel", "release", "clearBuffers", "saveToWavFile", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getWavData", "", "createWavHeader", "pcmDataSize", "", "sampleRate", "Companion", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class AudioRecorderService implements AudioRecorderServiceType {
    private static final int FULL_BUFFER_SIZE = 16000;
    private static final long INITIAL_CALLBACK_DELAY = 200;
    private static final int INPUT_BUFFER_SIZE = 1600;
    private static final int MINIMAL_AMPLITUDE = 4000;
    private static final int SAMPLE_RATE = 16000;
    private AudioRecord audioRecord;
    private AudioRecorderServiceType.Callback callback;
    private final Handler endOfSpeechHandler;
    private long endOfSpeechTimeout;
    private final File filesDir;
    private final float[] floatWindow;
    private boolean hasStartedWholeTimeout;
    private final AtomicBoolean isRecording;
    private final Handler mainHandler;
    private final List<Short> recordingBuffer;
    private Thread recordingThread;
    private long recordingThreadStartTime;
    private final Handler startOfSpeechHandler;
    private long startOfSpeechTimeout;
    private final Handler wholeSpeechHandler;

    public AudioRecorderService(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        File filesDir = context.getFilesDir();
        Intrinsics.checkNotNullExpressionValue(filesDir, "getFilesDir(...)");
        this.filesDir = filesDir;
        this.floatWindow = new float[AacUtil.AAC_HE_V1_MAX_RATE_BYTES_PER_SECOND];
        this.recordingBuffer = new ArrayList();
        this.isRecording = new AtomicBoolean(false);
        this.mainHandler = new Handler(Looper.getMainLooper());
        this.startOfSpeechHandler = new Handler(Looper.getMainLooper());
        this.endOfSpeechHandler = new Handler(Looper.getMainLooper());
        this.wholeSpeechHandler = new Handler(Looper.getMainLooper());
    }

    @Override // com.lolaspeak.lolaspeak.services.audiorecorder.AudioRecorderServiceType
    public void setListener(AudioRecorderServiceType.Callback callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.callback = callback;
    }

    @Override // com.lolaspeak.lolaspeak.services.audiorecorder.AudioRecorderServiceType
    public void initialize() {
        if (this.audioRecord != null) {
            return;
        }
        AudioRecord audioRecord = new AudioRecord(1, AacUtil.AAC_HE_V1_MAX_RATE_BYTES_PER_SECOND, 16, 2, 3200);
        this.audioRecord = audioRecord;
        audioRecord.startRecording();
    }

    @Override // com.lolaspeak.lolaspeak.services.audiorecorder.AudioRecorderServiceType
    public void start(long startOfSpeechTimeout, final long endOfSpeechTimeout, final long wholeSpeechTimeout) {
        if (this.isRecording.get() || this.audioRecord == null) {
            return;
        }
        this.startOfSpeechTimeout = startOfSpeechTimeout;
        this.endOfSpeechTimeout = endOfSpeechTimeout;
        this.hasStartedWholeTimeout = false;
        this.startOfSpeechHandler.removeCallbacksAndMessages(null);
        this.endOfSpeechHandler.removeCallbacksAndMessages(null);
        this.wholeSpeechHandler.removeCallbacksAndMessages(null);
        clearBuffers();
        this.isRecording.set(true);
        this.startOfSpeechHandler.postDelayed(new Runnable() { // from class: com.lolaspeak.lolaspeak.services.audiorecorder.AudioRecorderService$$ExternalSyntheticLambda3
            @Override // java.lang.Runnable
            public final void run() {
                AudioRecorderService.this.stop();
            }
        }, startOfSpeechTimeout);
        this.recordingThreadStartTime = System.currentTimeMillis();
        Thread thread = new Thread(new Runnable() { // from class: com.lolaspeak.lolaspeak.services.audiorecorder.AudioRecorderService$$ExternalSyntheticLambda4
            @Override // java.lang.Runnable
            public final void run() {
                AudioRecorderService.start$lambda$1(AudioRecorderService.this, endOfSpeechTimeout, wholeSpeechTimeout);
            }
        });
        thread.start();
        this.recordingThread = thread;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void start$lambda$1(final AudioRecorderService audioRecorderService, long j, long j2) {
        AudioRecord audioRecord;
        short[] sArr = new short[INPUT_BUFFER_SIZE];
        while (audioRecorderService.isRecording.get() && (audioRecord = audioRecorderService.audioRecord) != null) {
            final boolean z = false;
            int read = audioRecord.read(sArr, 0, INPUT_BUFFER_SIZE);
            if (read > 0) {
                float[] fArr = new float[read];
                for (int i = 0; i < read; i++) {
                    fArr[i] = sArr[i] / 32768.0f;
                }
                synchronized (audioRecorderService.floatWindow) {
                    float[] fArr2 = audioRecorderService.floatWindow;
                    System.arraycopy(fArr2, INPUT_BUFFER_SIZE, fArr2, 0, 14400);
                    System.arraycopy(fArr, 0, audioRecorderService.floatWindow, 14400, INPUT_BUFFER_SIZE);
                    Unit unit = Unit.INSTANCE;
                }
                synchronized (audioRecorderService.recordingBuffer) {
                    for (int i2 = 0; i2 < read; i2++) {
                        audioRecorderService.recordingBuffer.add(Short.valueOf(sArr[i2]));
                    }
                    Unit unit2 = Unit.INSTANCE;
                }
                final int maxAmplitude = ShortArrayExtKt.getMaxAmplitude(sArr);
                if (System.currentTimeMillis() - audioRecorderService.recordingThreadStartTime >= INITIAL_CALLBACK_DELAY && maxAmplitude > MINIMAL_AMPLITUDE) {
                    z = true;
                }
                if (z) {
                    audioRecorderService.startOfSpeechHandler.removeCallbacksAndMessages(null);
                    audioRecorderService.endOfSpeechHandler.removeCallbacksAndMessages(null);
                    audioRecorderService.endOfSpeechHandler.postDelayed(new Runnable() { // from class: com.lolaspeak.lolaspeak.services.audiorecorder.AudioRecorderService$$ExternalSyntheticLambda0
                        @Override // java.lang.Runnable
                        public final void run() {
                            AudioRecorderService.this.stop();
                        }
                    }, j);
                    if (!audioRecorderService.hasStartedWholeTimeout) {
                        audioRecorderService.hasStartedWholeTimeout = true;
                        audioRecorderService.wholeSpeechHandler.postDelayed(new Runnable() { // from class: com.lolaspeak.lolaspeak.services.audiorecorder.AudioRecorderService$$ExternalSyntheticLambda1
                            @Override // java.lang.Runnable
                            public final void run() {
                                AudioRecorderService.this.stop();
                            }
                        }, j2);
                    }
                }
                audioRecorderService.mainHandler.post(new Runnable() { // from class: com.lolaspeak.lolaspeak.services.audiorecorder.AudioRecorderService$$ExternalSyntheticLambda2
                    @Override // java.lang.Runnable
                    public final void run() {
                        AudioRecorderService.start$lambda$1$4(AudioRecorderService.this, z, maxAmplitude);
                    }
                });
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void start$lambda$1$4(AudioRecorderService audioRecorderService, boolean z, int i) {
        AudioRecorderServiceType.Callback callback = audioRecorderService.callback;
        if (callback != null) {
            callback.onUserIsSpeaking(z);
        }
        AudioRecorderServiceType.Callback callback2 = audioRecorderService.callback;
        if (callback2 != null) {
            callback2.onUserSpeechAmplitude(i);
        }
        AudioRecorderServiceType.Callback callback3 = audioRecorderService.callback;
        if (callback3 != null) {
            callback3.onSlidingWindowResult(audioRecorderService.getFloatWindow());
        }
    }

    private final float[] getFloatWindow() {
        float[] copyOf;
        synchronized (this.floatWindow) {
            float[] fArr = this.floatWindow;
            copyOf = Arrays.copyOf(fArr, fArr.length);
            Intrinsics.checkNotNullExpressionValue(copyOf, "copyOf(...)");
        }
        return copyOf;
    }

    private final void stopInternal(boolean notifyListener) {
        boolean andSet = this.isRecording.getAndSet(false);
        try {
            Thread thread = this.recordingThread;
            if (thread != null) {
                thread.join();
            }
        } catch (InterruptedException unused) {
            Thread.currentThread().interrupt();
        }
        this.recordingThread = null;
        this.startOfSpeechHandler.removeCallbacksAndMessages(null);
        this.endOfSpeechHandler.removeCallbacksAndMessages(null);
        this.wholeSpeechHandler.removeCallbacksAndMessages(null);
        if (notifyListener && andSet) {
            this.mainHandler.post(new Runnable() { // from class: com.lolaspeak.lolaspeak.services.audiorecorder.AudioRecorderService$$ExternalSyntheticLambda5
                @Override // java.lang.Runnable
                public final void run() {
                    AudioRecorderService.stopInternal$lambda$0(AudioRecorderService.this);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void stopInternal$lambda$0(AudioRecorderService audioRecorderService) {
        AudioRecorderServiceType.Callback callback = audioRecorderService.callback;
        if (callback != null) {
            callback.onRecordingFinished();
        }
    }

    @Override // com.lolaspeak.lolaspeak.services.audiorecorder.AudioRecorderServiceType
    public void stop() {
        stopInternal(true);
    }

    @Override // com.lolaspeak.lolaspeak.services.audiorecorder.AudioRecorderServiceType
    public void cancel() {
        stopInternal(false);
    }

    @Override // com.lolaspeak.lolaspeak.services.audiorecorder.AudioRecorderServiceType
    public void release() {
        cancel();
        clearBuffers();
        AudioRecord audioRecord = this.audioRecord;
        if (audioRecord != null) {
            try {
                audioRecord.stop();
            } catch (IllegalStateException unused) {
            }
            audioRecord.release();
        }
        this.audioRecord = null;
    }

    private final void clearBuffers() {
        synchronized (this.floatWindow) {
            ArraysKt.fill$default(this.floatWindow, 0.0f, 0, 0, 6, (Object) null);
            Unit unit = Unit.INSTANCE;
        }
        synchronized (this.recordingBuffer) {
            this.recordingBuffer.clear();
            Unit unit2 = Unit.INSTANCE;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
    @Override // com.lolaspeak.lolaspeak.services.audiorecorder.AudioRecorderServiceType
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object saveToWavFile(kotlin.coroutines.Continuation<? super java.lang.String> r6) throws java.io.IOException {
        /*
            r5 = this;
            boolean r0 = r6 instanceof com.lolaspeak.lolaspeak.services.audiorecorder.AudioRecorderService$saveToWavFile$1
            if (r0 == 0) goto L14
            r0 = r6
            com.lolaspeak.lolaspeak.services.audiorecorder.AudioRecorderService$saveToWavFile$1 r0 = (com.lolaspeak.lolaspeak.services.audiorecorder.AudioRecorderService$saveToWavFile$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r6 = r0.label
            int r6 = r6 - r2
            r0.label = r6
            goto L19
        L14:
            com.lolaspeak.lolaspeak.services.audiorecorder.AudioRecorderService$saveToWavFile$1 r0 = new com.lolaspeak.lolaspeak.services.audiorecorder.AudioRecorderService$saveToWavFile$1
            r0.<init>(r5, r6)
        L19:
            java.lang.Object r6 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L32
            if (r2 != r3) goto L2a
            kotlin.ResultKt.throwOnFailure(r6)
            goto L4c
        L2a:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L32:
            kotlin.ResultKt.throwOnFailure(r6)
            kotlinx.coroutines.CoroutineDispatcher r6 = kotlinx.coroutines.Dispatchers.getIO()
            kotlin.coroutines.CoroutineContext r6 = (kotlin.coroutines.CoroutineContext) r6
            com.lolaspeak.lolaspeak.services.audiorecorder.AudioRecorderService$saveToWavFile$2 r2 = new com.lolaspeak.lolaspeak.services.audiorecorder.AudioRecorderService$saveToWavFile$2
            r4 = 0
            r2.<init>(r5, r4)
            kotlin.jvm.functions.Function2 r2 = (kotlin.jvm.functions.Function2) r2
            r0.label = r3
            java.lang.Object r6 = kotlinx.coroutines.BuildersKt.withContext(r6, r2, r0)
            if (r6 != r1) goto L4c
            return r1
        L4c:
            java.lang.String r5 = "withContext(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r6, r5)
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.services.audiorecorder.AudioRecorderService.saveToWavFile(kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // com.lolaspeak.lolaspeak.services.audiorecorder.AudioRecorderServiceType
    public byte[] getWavData() throws IOException {
        byte[] array;
        synchronized (this.recordingBuffer) {
            if (this.recordingBuffer.isEmpty()) {
                throw new IOException("Recording buffer is empty, cannot save WAV file.");
            }
            short[] shortArray = CollectionsKt.toShortArray(this.recordingBuffer);
            ByteBuffer order = ByteBuffer.allocate(shortArray.length * 2).order(ByteOrder.LITTLE_ENDIAN);
            for (short s : shortArray) {
                order.putShort(s);
            }
            array = order.array();
        }
        Intrinsics.checkNotNullExpressionValue(array, "synchronized(...)");
        return ArraysKt.plus(createWavHeader(array.length, AacUtil.AAC_HE_V1_MAX_RATE_BYTES_PER_SECOND), array);
    }

    private final byte[] createWavHeader(int pcmDataSize, int sampleRate) {
        ByteBuffer order = ByteBuffer.allocate(44).order(ByteOrder.LITTLE_ENDIAN);
        byte[] bytes = "RIFF".getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        order.put(bytes);
        order.putInt(pcmDataSize + 36);
        byte[] bytes2 = "WAVE".getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes2, "getBytes(...)");
        order.put(bytes2);
        byte[] bytes3 = "fmt ".getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes3, "getBytes(...)");
        order.put(bytes3);
        order.putInt(16);
        order.putShort((short) 1);
        order.putShort((short) 1);
        order.putInt(sampleRate);
        order.putInt(sampleRate * 2);
        order.putShort((short) 2);
        order.putShort((short) 16);
        byte[] bytes4 = "data".getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes4, "getBytes(...)");
        order.put(bytes4);
        order.putInt(pcmDataSize);
        byte[] array = order.array();
        Intrinsics.checkNotNullExpressionValue(array, "array(...)");
        return array;
    }
}
