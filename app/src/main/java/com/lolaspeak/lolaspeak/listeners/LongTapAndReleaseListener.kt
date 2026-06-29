package com.lolaspeak.lolaspeak.listeners;

import android.os.Handler;
import android.os.Looper;
import android.view.MotionEvent;
import android.view.View;
import androidx.core.app.NotificationCompat;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: LongTapAndReleaseListener.kt */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b&\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\b\u001a\u00020\tH&J\b\u0010\n\u001a\u00020\tH&J\u0018\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J\u0010\u0010\u0011\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u0010H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0012"}, d2 = {"Lcom/lolaspeak/lolaspeak/listeners/LongTapAndReleaseListener;", "Landroid/view/View$OnTouchListener;", "<init>", "()V", "clickThreshold", "", "handler", "Landroid/os/Handler;", "onActionStart", "", "onActionEnd", "onTouch", "", "v", "Landroid/view/View;", "event", "Landroid/view/MotionEvent;", "isAClick", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public abstract class LongTapAndReleaseListener implements View.OnTouchListener {
    private final long clickThreshold = 200;
    private final Handler handler = new Handler(Looper.getMainLooper());

    public abstract void onActionEnd();

    public abstract void onActionStart();

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View v, MotionEvent event) {
        Intrinsics.checkNotNullParameter(v, "v");
        Intrinsics.checkNotNullParameter(event, "event");
        int action = event.getAction();
        if (action == 0) {
            this.handler.removeCallbacksAndMessages(null);
            this.handler.postDelayed(new Runnable() { // from class: com.lolaspeak.lolaspeak.listeners.LongTapAndReleaseListener$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    LongTapAndReleaseListener.this.onActionStart();
                }
            }, this.clickThreshold);
        } else if (action == 1) {
            if (isAClick(event)) {
                this.handler.removeCallbacksAndMessages(null);
                v.performClick();
            } else {
                onActionEnd();
            }
        }
        return true;
    }

    private final boolean isAClick(MotionEvent event) {
        return event.getEventTime() - event.getDownTime() < this.clickThreshold;
    }
}
