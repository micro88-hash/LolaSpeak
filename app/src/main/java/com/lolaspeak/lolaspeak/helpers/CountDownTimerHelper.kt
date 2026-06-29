package com.lolaspeak.lolaspeak.helpers;

import android.os.CountDownTimer;
import com.facebook.appevents.AppEventsConstants;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: CountDownTimerHelper.kt */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0013\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0015J\u0006\u0010\u0017\u001a\u00020\u0006J\b\u0010\u0018\u001a\u00020\u0006H\u0002J\u0014\u0010\u0019\u001a\u00020\u00062\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005Jh\u0010\u001b\u001a\u00020\u00062`\u0010\u001a\u001a\\\u0012\u0013\u0012\u00110\t¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\f\u0012\u0013\u0012\u00110\t¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\r\u0012\u0013\u0012\u00110\t¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\u000e\u0012\u0013\u0012\u00110\u000f¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\u0010\u0012\u0004\u0012\u00020\u00060\bR\u0016\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000Rj\u0010\u0007\u001a^\u0012\u0013\u0012\u00110\t¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\f\u0012\u0013\u0012\u00110\t¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\r\u0012\u0013\u0012\u00110\t¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\u000e\u0012\u0013\u0012\u00110\u000f¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\u0010\u0012\u0004\u0012\u00020\u0006\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0012X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001c"}, d2 = {"Lcom/lolaspeak/lolaspeak/helpers/CountDownTimerHelper;", "", "<init>", "()V", "onFinishListener", "Lkotlin/Function0;", "", "onTickListener", "Lkotlin/Function4;", "", "Lkotlin/ParameterName;", "name", "hours", "minutes", "seconds", "", "warning", "timer", "Landroid/os/CountDownTimer;", "start", "expiresInMillis", "", "warnUntilExpiredMillis", "stop", "onFinish", "setOnFinishListener", "listener", "setOnTickListener", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class CountDownTimerHelper {
    private Function0<Unit> onFinishListener;
    private Function4<? super String, ? super String, ? super String, ? super Boolean, Unit> onTickListener;
    private CountDownTimer timer;

    /* JADX WARN: Type inference failed for: r1v0, types: [com.lolaspeak.lolaspeak.helpers.CountDownTimerHelper$start$1] */
    public final void start(final long expiresInMillis, final long warnUntilExpiredMillis) {
        CountDownTimer countDownTimer = this.timer;
        if (countDownTimer != null) {
            countDownTimer.cancel();
        }
        if (expiresInMillis > 0) {
            this.timer = new CountDownTimer(expiresInMillis) { // from class: com.lolaspeak.lolaspeak.helpers.CountDownTimerHelper$start$1
                @Override // android.os.CountDownTimer
                public void onTick(long millisUntilFinished) {
                    Function4 function4;
                    long j = 60;
                    long j2 = j * 1000;
                    long j3 = j * j2;
                    long j4 = millisUntilFinished / j3;
                    long j5 = millisUntilFinished % j3;
                    long j6 = j5 / j2;
                    long j7 = (j5 % j2) / 1000;
                    String valueOf = j7 < 10 ? AppEventsConstants.EVENT_PARAM_VALUE_NO + j7 : String.valueOf(j7);
                    String valueOf2 = j6 < 10 ? AppEventsConstants.EVENT_PARAM_VALUE_NO + j6 : String.valueOf(j6);
                    String valueOf3 = j4 < 10 ? AppEventsConstants.EVENT_PARAM_VALUE_NO + j4 : String.valueOf(j4);
                    function4 = this.onTickListener;
                    if (function4 != null) {
                        function4.invoke(valueOf3, valueOf2, valueOf, Boolean.valueOf(millisUntilFinished < warnUntilExpiredMillis));
                    }
                }

                @Override // android.os.CountDownTimer
                public void onFinish() {
                    this.onFinish();
                }
            }.start();
        } else {
            onFinish();
        }
    }

    public final void stop() {
        CountDownTimer countDownTimer = this.timer;
        if (countDownTimer != null) {
            countDownTimer.cancel();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onFinish() {
        Function4<? super String, ? super String, ? super String, ? super Boolean, Unit> function4 = this.onTickListener;
        if (function4 != null) {
            function4.invoke("00", "00", "00", true);
        }
        Function0<Unit> function0 = this.onFinishListener;
        if (function0 != null) {
            function0.invoke();
        }
    }

    public final void setOnFinishListener(Function0<Unit> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.onFinishListener = listener;
    }

    public final void setOnTickListener(Function4<? super String, ? super String, ? super String, ? super Boolean, Unit> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.onTickListener = listener;
    }
}
