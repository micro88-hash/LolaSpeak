package com.lolaspeak.lolaspeak.components;

import androidx.media3.common.audio.AudioProcessor;
import androidx.media3.common.audio.BaseAudioProcessor;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: AmplitudeAudioProcessor.kt */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\nH\u0014J\u0010\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0016J\b\u0010\u0010\u001a\u00020\u0011H\u0017J\b\u0010\u0012\u001a\u00020\rH\u0015J\b\u0010\u0013\u001a\u00020\rH\u0015R\u001e\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0005@BX\u0086\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\u0014"}, d2 = {"Lcom/lolaspeak/lolaspeak/components/AmplitudeAudioProcessor;", "Landroidx/media3/common/audio/BaseAudioProcessor;", "<init>", "()V", "value", "", "currentAmplitude", "getCurrentAmplitude", "()I", "onConfigure", "Landroidx/media3/common/audio/AudioProcessor$AudioFormat;", "inputAudioFormat", "queueInput", "", "inputBuffer", "Ljava/nio/ByteBuffer;", "isActive", "", "onFlush", "onReset", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class AmplitudeAudioProcessor extends BaseAudioProcessor {
    private volatile int currentAmplitude;

    public final int getCurrentAmplitude() {
        return this.currentAmplitude;
    }

    @Override // androidx.media3.common.audio.BaseAudioProcessor
    protected AudioProcessor.AudioFormat onConfigure(AudioProcessor.AudioFormat inputAudioFormat) throws AudioProcessor.UnhandledAudioFormatException {
        Intrinsics.checkNotNullParameter(inputAudioFormat, "inputAudioFormat");
        if (inputAudioFormat.encoding != 2) {
            throw new AudioProcessor.UnhandledAudioFormatException("Unsupported encoding: " + inputAudioFormat.encoding, inputAudioFormat);
        }
        if (inputAudioFormat.channelCount != 0) {
            return inputAudioFormat;
        }
        throw new AudioProcessor.UnhandledAudioFormatException("Invalid channel count: " + inputAudioFormat.channelCount, inputAudioFormat);
    }

    @Override // androidx.media3.common.audio.AudioProcessor
    public void queueInput(ByteBuffer inputBuffer) {
        Intrinsics.checkNotNullParameter(inputBuffer, "inputBuffer");
        int position = inputBuffer.position();
        int limit = inputBuffer.limit();
        int remaining = inputBuffer.remaining();
        inputBuffer.order(ByteOrder.LITTLE_ENDIAN);
        int i = 0;
        while (inputBuffer.remaining() >= 2) {
            i = Math.max(i, Math.abs((int) inputBuffer.getShort()));
        }
        this.currentAmplitude = i;
        inputBuffer.position(position);
        inputBuffer.limit(limit);
        if (remaining > 0) {
            ByteBuffer replaceOutputBuffer = replaceOutputBuffer(remaining);
            Intrinsics.checkNotNullExpressionValue(replaceOutputBuffer, "replaceOutputBuffer(...)");
            replaceOutputBuffer.put(inputBuffer);
            replaceOutputBuffer.flip();
            return;
        }
        if (remaining == 0) {
            ByteBuffer replaceOutputBuffer2 = replaceOutputBuffer(0);
            Intrinsics.checkNotNullExpressionValue(replaceOutputBuffer2, "replaceOutputBuffer(...)");
            replaceOutputBuffer2.flip();
        }
    }

    @Override // androidx.media3.common.audio.BaseAudioProcessor, androidx.media3.common.audio.AudioProcessor
    public boolean isActive() {
        return super.isActive();
    }

    @Override // androidx.media3.common.audio.BaseAudioProcessor
    protected void onFlush() {
        super.onFlush();
        this.currentAmplitude = 0;
    }

    @Override // androidx.media3.common.audio.BaseAudioProcessor
    protected void onReset() {
        super.onReset();
        this.currentAmplitude = 0;
    }
}
