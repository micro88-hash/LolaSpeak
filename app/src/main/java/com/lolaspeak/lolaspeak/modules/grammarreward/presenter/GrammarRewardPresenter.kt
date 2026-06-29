package com.lolaspeak.lolaspeak.modules.grammarreward.presenter;

import android.app.Activity;
import android.content.res.Resources;
import com.lolaspeak.lolaspeak.R;
import com.lolaspeak.lolaspeak.helpers.StringRandomizer;
import com.lolaspeak.lolaspeak.modules.grammarreward.activity.GrammarRewardActivityInput;
import java.lang.ref.WeakReference;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: GrammarRewardPresenter.kt */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0016J\u0010\u0010\u000b\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0016J\u0010\u0010\f\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\u000eH\u0016J\b\u0010\u000f\u001a\u00020\bH\u0016J\b\u0010\u0010\u001a\u00020\bH\u0016J\b\u0010\u0011\u001a\u00020\bH\u0016J\b\u0010\u0012\u001a\u00020\bH\u0016J\b\u0010\u0013\u001a\u00020\bH\u0016R\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/grammarreward/presenter/GrammarRewardPresenter;", "Lcom/lolaspeak/lolaspeak/modules/grammarreward/presenter/GrammarRewardPresenterInput;", "activity", "Ljava/lang/ref/WeakReference;", "Lcom/lolaspeak/lolaspeak/modules/grammarreward/activity/GrammarRewardActivityInput;", "<init>", "(Ljava/lang/ref/WeakReference;)V", "presentTitle", "", "quality", "", "presentQuality", "presentButtons", "nextPracticeAvailable", "", "closeActivity", "presentTryAgain", "presentNextPractice", "stopProgressAudio", "presentProgressCompletedAudio", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class GrammarRewardPresenter implements GrammarRewardPresenterInput {
    private final WeakReference<GrammarRewardActivityInput> activity;

    public GrammarRewardPresenter(WeakReference<GrammarRewardActivityInput> activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.activity = activity;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.lolaspeak.lolaspeak.modules.grammarreward.presenter.GrammarRewardPresenterInput
    public void presentTitle(int quality) {
        int i;
        GrammarRewardActivityInput grammarRewardActivityInput = this.activity.get();
        if (grammarRewardActivityInput == 0) {
            return;
        }
        Resources resources = ((Activity) grammarRewardActivityInput).getResources();
        if (quality >= 80) {
            i = R.array.episode_info_practice_success;
        } else {
            i = R.array.episode_info_practice_failure;
        }
        String[] stringArray = resources.getStringArray(i);
        Intrinsics.checkNotNullExpressionValue(stringArray, "getStringArray(...)");
        String random = StringRandomizer.getRandom(stringArray);
        Intrinsics.checkNotNullExpressionValue(random, "getRandom(...)");
        grammarRewardActivityInput.displayTitle(random);
    }

    @Override // com.lolaspeak.lolaspeak.modules.grammarreward.presenter.GrammarRewardPresenterInput
    public void presentQuality(int quality) {
        GrammarRewardActivityInput grammarRewardActivityInput = this.activity.get();
        if (grammarRewardActivityInput != null) {
            grammarRewardActivityInput.displayQuality(quality);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.grammarreward.presenter.GrammarRewardPresenterInput
    public void presentButtons(boolean nextPracticeAvailable) {
        GrammarRewardActivityInput grammarRewardActivityInput = this.activity.get();
        if (grammarRewardActivityInput != null) {
            grammarRewardActivityInput.displayButtons(nextPracticeAvailable);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.grammarreward.presenter.GrammarRewardPresenterInput
    public void closeActivity() {
        GrammarRewardActivityInput grammarRewardActivityInput = this.activity.get();
        if (grammarRewardActivityInput != null) {
            grammarRewardActivityInput.closeActivity();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.grammarreward.presenter.GrammarRewardPresenterInput
    public void presentTryAgain() {
        GrammarRewardActivityInput grammarRewardActivityInput = this.activity.get();
        if (grammarRewardActivityInput != null) {
            grammarRewardActivityInput.displayTryAgain();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.grammarreward.presenter.GrammarRewardPresenterInput
    public void presentNextPractice() {
        GrammarRewardActivityInput grammarRewardActivityInput = this.activity.get();
        if (grammarRewardActivityInput != null) {
            grammarRewardActivityInput.displayNextPractice();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.grammarreward.presenter.GrammarRewardPresenterInput
    public void stopProgressAudio() {
        GrammarRewardActivityInput grammarRewardActivityInput = this.activity.get();
        if (grammarRewardActivityInput != null) {
            grammarRewardActivityInput.stopProgressAudio();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.grammarreward.presenter.GrammarRewardPresenterInput
    public void presentProgressCompletedAudio() {
        GrammarRewardActivityInput grammarRewardActivityInput = this.activity.get();
        if (grammarRewardActivityInput != null) {
            grammarRewardActivityInput.playProgressCompletedAudio();
        }
    }
}
