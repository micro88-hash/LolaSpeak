package com.lolaspeak.lolaspeak.modules.chatpractice.components;

import android.content.Context;
import androidx.lifecycle.LifecycleOwner;
import com.lolaspeak.lolaspeak.R;
import com.skydoves.balloon.ArrowPositionRules;
import com.skydoves.balloon.Balloon;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ResultHintBalloon.kt */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\t¨\u0006\n"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/chatpractice/components/ResultHintBalloon;", "", "<init>", "()V", "create", "Lcom/skydoves/balloon/Balloon;", "context", "Landroid/content/Context;", "lifecycle", "Landroidx/lifecycle/LifecycleOwner;", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class ResultHintBalloon {
    public static final ResultHintBalloon INSTANCE = new ResultHintBalloon();

    private ResultHintBalloon() {
    }

    public final Balloon create(Context context, LifecycleOwner lifecycle) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new Balloon.Builder(context).setWidthRatio(1.0f).setHeight(Integer.MIN_VALUE).setLayout(R.layout.result_hint_balloon_content).setArrowSize(Integer.MIN_VALUE).setMarginBottom(10).setMarginLeft(10).setMarginRight(10).setArrowPositionRules(ArrowPositionRules.ALIGN_ANCHOR).setArrowDrawableResource(R.drawable.tooltip_arrow_white).setArrowPosition(0.5f).setCornerRadius(16.0f).setElevation(2).setBackgroundColorResource(R.color.bg_ui01).setArrowColorMatchBalloon(true).setDismissWhenTouchOutside(false).setDismissWhenShowAgain(true).setDismissWhenLifecycleOnPause(false).setLifecycleOwner(lifecycle).build();
    }
}
