package com.lolaspeak.lolaspeak.components;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.util.AttributeSet;
import androidx.appcompat.widget.AppCompatTextView;
import com.facebook.appevents.AppEventsConstants;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.revenuecat.purchases.common.Constants;
import io.sentry.Session;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: TimerView.kt */
@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\f\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0006\u0010\u001b\u001a\u00020\u001aJ\u0006\u0010\u001c\u001a\u00020\u001aJ\u0006\u0010\u001d\u001a\u00020\u001aJ\u0006\u0010\u001e\u001a\u00020\u001aJ\u0006\u0010\u0011\u001a\u00020\u0012J\u0006\u0010\u0013\u001a\u00020\u0012J\u0006\u0010\u001f\u001a\u00020\u000fJ\u0006\u0010 \u001a\u00020\u0007J>\u0010!\u001a\u00020\u001a26\u0010\"\u001a2\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\u0016\u0012\b\b\u0017\u0012\u0004\b\b(\u0018\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\u0016\u0012\b\b\u0017\u0012\u0004\b\b(\u0019\u0012\u0004\u0012\u00020\u001a0\u0015J\b\u0010#\u001a\u00020\u001aH\u0002J\u0018\u0010$\u001a\u00020\u001a2\u0006\u0010\u0018\u001a\u00020\u00072\u0006\u0010\u0019\u001a\u00020\u0007H\u0002J\b\u0010%\u001a\u00020\u001aH\u0014R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R@\u0010\u0014\u001a4\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\u0016\u0012\b\b\u0017\u0012\u0004\b\b(\u0018\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\u0016\u0012\b\b\u0017\u0012\u0004\b\b(\u0019\u0012\u0004\u0012\u00020\u001a\u0018\u00010\u0015X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006&"}, d2 = {"Lcom/lolaspeak/lolaspeak/components/TimerView;", "Landroidx/appcompat/widget/AppCompatTextView;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "defStyleAttr", "", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "handler", "Landroid/os/Handler;", "runnable", "Ljava/lang/Runnable;", "startTime", "", "pausedTime", "isRunning", "", "isPaused", "onTickListener", "Lkotlin/Function2;", "Lkotlin/ParameterName;", "name", "minutes", "seconds", "", "start", "stop", "pause", "resume", "getElapsedTimeMillis", "getElapsedTimeSeconds", "setOnTickListener", "listener", "startTicking", "updateDisplay", "onDetachedFromWindow", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class TimerView extends AppCompatTextView {
    private Handler handler;
    private boolean isPaused;
    private boolean isRunning;
    private Function2<? super Integer, ? super Integer, Unit> onTickListener;
    private long pausedTime;
    private Runnable runnable;
    private long startTime;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public TimerView(Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public TimerView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TimerView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        setText("00:00");
        this.handler = new Handler(Looper.getMainLooper());
    }

    public /* synthetic */ TimerView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    public final void start() {
        if (this.isRunning) {
            return;
        }
        this.startTime = System.currentTimeMillis();
        this.pausedTime = 0L;
        this.isRunning = true;
        this.isPaused = false;
        startTicking();
    }

    public final void stop() {
        Handler handler;
        this.isRunning = false;
        this.isPaused = false;
        Runnable runnable = this.runnable;
        if (runnable != null && (handler = this.handler) != null) {
            handler.removeCallbacks(runnable);
        }
        this.startTime = 0L;
        this.pausedTime = 0L;
        updateDisplay(0, 0);
    }

    public final void pause() {
        Handler handler;
        if (!this.isRunning || this.isPaused) {
            return;
        }
        this.pausedTime = getElapsedTimeMillis();
        this.isPaused = true;
        Runnable runnable = this.runnable;
        if (runnable == null || (handler = this.handler) == null) {
            return;
        }
        handler.removeCallbacks(runnable);
    }

    public final void resume() {
        if (this.isRunning && this.isPaused) {
            this.isPaused = false;
            this.startTime = System.currentTimeMillis() - this.pausedTime;
            startTicking();
        }
    }

    public final boolean isRunning() {
        return this.isRunning && !this.isPaused;
    }

    /* renamed from: isPaused, reason: from getter */
    public final boolean getIsPaused() {
        return this.isPaused;
    }

    public final long getElapsedTimeMillis() {
        if (!this.isRunning) {
            return 0L;
        }
        if (this.isPaused) {
            return this.pausedTime;
        }
        return System.currentTimeMillis() - this.startTime;
    }

    public final int getElapsedTimeSeconds() {
        return (int) (getElapsedTimeMillis() / 1000);
    }

    public final void setOnTickListener(Function2<? super Integer, ? super Integer, Unit> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.onTickListener = listener;
    }

    private final void startTicking() {
        Runnable runnable = new Runnable() { // from class: com.lolaspeak.lolaspeak.components.TimerView$startTicking$1
            @Override // java.lang.Runnable
            public void run() {
                boolean z;
                boolean z2;
                long j;
                Function2 function2;
                Handler handler;
                z = TimerView.this.isRunning;
                if (z) {
                    z2 = TimerView.this.isPaused;
                    if (z2) {
                        return;
                    }
                    long currentTimeMillis = System.currentTimeMillis();
                    j = TimerView.this.startTime;
                    int i = (int) ((currentTimeMillis - j) / 1000);
                    int i2 = i / 60;
                    int i3 = i % 60;
                    TimerView.this.updateDisplay(i2, i3);
                    function2 = TimerView.this.onTickListener;
                    if (function2 != null) {
                        function2.invoke(Integer.valueOf(i2), Integer.valueOf(i3));
                    }
                    handler = TimerView.this.handler;
                    if (handler != null) {
                        handler.postDelayed(this, 1000L);
                    }
                }
            }
        };
        this.runnable = runnable;
        Handler handler = this.handler;
        if (handler != null) {
            handler.post(runnable);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void updateDisplay(int minutes, int seconds) {
        setText((minutes < 10 ? AppEventsConstants.EVENT_PARAM_VALUE_NO + minutes : String.valueOf(minutes)) + Constants.SUBS_ID_BASE_PLAN_ID_SEPARATOR + (seconds < 10 ? AppEventsConstants.EVENT_PARAM_VALUE_NO + seconds : String.valueOf(seconds)));
    }

    @Override // androidx.appcompat.widget.AppCompatTextView, android.view.View
    protected void onDetachedFromWindow() {
        Handler handler;
        super.onDetachedFromWindow();
        Runnable runnable = this.runnable;
        if (runnable == null || (handler = this.handler) == null) {
            return;
        }
        handler.removeCallbacks(runnable);
    }
}
