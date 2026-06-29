package com.lolaspeak.lolaspeak.modules.firstlaunch.adapter.viewholders;

import com.lolaspeak.lolaspeak.databinding.FirstLaunchGoodCompanyViewBinding;
import com.lolaspeak.lolaspeak.helpers.UIHelper;
import com.lolaspeak.lolaspeak.modules.firstlaunch.adapter.FirstLaunchPageAdapter;
import kotlin.Metadata;

/* compiled from: FirstLaunchGoodCompanyViewHolder.kt */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0006\u0010\u0006\u001a\u00020\u0007R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\b"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/firstlaunch/adapter/viewholders/FirstLaunchGoodCompanyViewHolder;", "Lcom/lolaspeak/lolaspeak/modules/firstlaunch/adapter/FirstLaunchPageAdapter$FirstLaunchPageViewHolder;", "binding", "Lcom/lolaspeak/lolaspeak/databinding/FirstLaunchGoodCompanyViewBinding;", "<init>", "(Lcom/lolaspeak/lolaspeak/databinding/FirstLaunchGoodCompanyViewBinding;)V", "playAnimation", "", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class FirstLaunchGoodCompanyViewHolder extends FirstLaunchPageAdapter.FirstLaunchPageViewHolder {
    private final FirstLaunchGoodCompanyViewBinding binding;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public FirstLaunchGoodCompanyViewHolder(com.lolaspeak.lolaspeak.databinding.FirstLaunchGoodCompanyViewBinding r3) {
        /*
            r2 = this;
            java.lang.String r0 = "binding"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            androidx.constraintlayout.widget.ConstraintLayout r0 = r3.getRoot()
            java.lang.String r1 = "getRoot(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r1)
            android.view.View r0 = (android.view.View) r0
            r2.<init>(r0)
            r2.binding = r3
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.firstlaunch.adapter.viewholders.FirstLaunchGoodCompanyViewHolder.<init>(com.lolaspeak.lolaspeak.databinding.FirstLaunchGoodCompanyViewBinding):void");
    }

    public final void playAnimation() {
        if (this.itemView.getContext() == null) {
            return;
        }
        float f = -UIHelper.dip2px(r0, 140.0f);
        final FirstLaunchGoodCompanyViewBinding firstLaunchGoodCompanyViewBinding = this.binding;
        firstLaunchGoodCompanyViewBinding.usersView.animate().cancel();
        firstLaunchGoodCompanyViewBinding.usersView.setAlpha(0.0f);
        firstLaunchGoodCompanyViewBinding.usersView.setTranslationY(f);
        firstLaunchGoodCompanyViewBinding.ratingsView.animate().cancel();
        firstLaunchGoodCompanyViewBinding.ratingsView.setAlpha(0.0f);
        firstLaunchGoodCompanyViewBinding.ratingsView.setTranslationY(f);
        firstLaunchGoodCompanyViewBinding.averageRatingView.animate().cancel();
        firstLaunchGoodCompanyViewBinding.averageRatingView.setAlpha(0.0f);
        firstLaunchGoodCompanyViewBinding.averageRatingView.setTranslationY(f);
        firstLaunchGoodCompanyViewBinding.usersView.animate().alpha(1.0f).translationY(0.0f).setDuration(500L).withLayer().withEndAction(new Runnable() { // from class: com.lolaspeak.lolaspeak.modules.firstlaunch.adapter.viewholders.FirstLaunchGoodCompanyViewHolder$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                FirstLaunchGoodCompanyViewHolder.playAnimation$lambda$0$0(FirstLaunchGoodCompanyViewBinding.this);
            }
        }).setStartDelay(300L).start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void playAnimation$lambda$0$0(final FirstLaunchGoodCompanyViewBinding firstLaunchGoodCompanyViewBinding) {
        firstLaunchGoodCompanyViewBinding.ratingsView.animate().alpha(1.0f).translationY(0.0f).setDuration(500L).withLayer().withEndAction(new Runnable() { // from class: com.lolaspeak.lolaspeak.modules.firstlaunch.adapter.viewholders.FirstLaunchGoodCompanyViewHolder$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                FirstLaunchGoodCompanyViewHolder.playAnimation$lambda$0$0$0(FirstLaunchGoodCompanyViewBinding.this);
            }
        }).start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void playAnimation$lambda$0$0$0(FirstLaunchGoodCompanyViewBinding firstLaunchGoodCompanyViewBinding) {
        firstLaunchGoodCompanyViewBinding.averageRatingView.animate().alpha(1.0f).translationY(0.0f).setDuration(500L).withLayer().start();
    }
}
