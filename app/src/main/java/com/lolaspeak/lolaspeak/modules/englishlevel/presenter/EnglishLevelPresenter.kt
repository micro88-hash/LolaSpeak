package com.lolaspeak.lolaspeak.modules.englishlevel.presenter;

import com.lolaspeak.lolaspeak.modules.englishlevel.activity.EnglishLevelActivityInput;
import com.lolaspeak.lolaspeak.modules.englishlevel.model.EnglishLevelDetails;
import com.lolaspeak.lolaspeak.modules.englishlevel.model.EnglishLevelItem;
import com.lolaspeak.lolaspeak.modules.firstlaunch.model.EnglishLevel;
import java.lang.ref.WeakReference;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: EnglishLevelPresenter.kt */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\b\u0010\u0007\u001a\u00020\bH\u0016J\u0016\u0010\t\u001a\u00020\b2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bH\u0016J\u0010\u0010\r\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\u000fH\u0016J\u0010\u0010\u0010\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\u0012H\u0016J\u0010\u0010\u0013\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\u0012H\u0016R\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/englishlevel/presenter/EnglishLevelPresenter;", "Lcom/lolaspeak/lolaspeak/modules/englishlevel/presenter/EnglishLevelPresenterInput;", "activity", "Ljava/lang/ref/WeakReference;", "Lcom/lolaspeak/lolaspeak/modules/englishlevel/activity/EnglishLevelActivityInput;", "<init>", "(Ljava/lang/ref/WeakReference;)V", "close", "", "presentEnglishLevelItems", "items", "", "Lcom/lolaspeak/lolaspeak/modules/englishlevel/model/EnglishLevelItem;", "presentDetailsScreen", "englishLevelDetails", "Lcom/lolaspeak/lolaspeak/modules/englishlevel/model/EnglishLevelDetails;", "presentActivityResult", "selectedEnglishLevel", "Lcom/lolaspeak/lolaspeak/modules/firstlaunch/model/EnglishLevel;", "presentEnglishLevelChangedBroadcast", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class EnglishLevelPresenter implements EnglishLevelPresenterInput {
    private final WeakReference<EnglishLevelActivityInput> activity;

    public EnglishLevelPresenter(WeakReference<EnglishLevelActivityInput> activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.activity = activity;
    }

    @Override // com.lolaspeak.lolaspeak.modules.englishlevel.presenter.EnglishLevelPresenterInput
    public void close() {
        EnglishLevelActivityInput englishLevelActivityInput = this.activity.get();
        if (englishLevelActivityInput != null) {
            englishLevelActivityInput.close();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.englishlevel.presenter.EnglishLevelPresenterInput
    public void presentEnglishLevelItems(List<EnglishLevelItem> items) {
        Intrinsics.checkNotNullParameter(items, "items");
        EnglishLevelActivityInput englishLevelActivityInput = this.activity.get();
        if (englishLevelActivityInput != null) {
            englishLevelActivityInput.displayEnglishLevelItems(items);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.englishlevel.presenter.EnglishLevelPresenterInput
    public void presentDetailsScreen(EnglishLevelDetails englishLevelDetails) {
        Intrinsics.checkNotNullParameter(englishLevelDetails, "englishLevelDetails");
        EnglishLevelActivityInput englishLevelActivityInput = this.activity.get();
        if (englishLevelActivityInput != null) {
            englishLevelActivityInput.displayDetailsScreen(englishLevelDetails);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.englishlevel.presenter.EnglishLevelPresenterInput
    public void presentActivityResult(EnglishLevel selectedEnglishLevel) {
        Intrinsics.checkNotNullParameter(selectedEnglishLevel, "selectedEnglishLevel");
        EnglishLevelActivityInput englishLevelActivityInput = this.activity.get();
        if (englishLevelActivityInput != null) {
            englishLevelActivityInput.displayActivityResult(selectedEnglishLevel);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.englishlevel.presenter.EnglishLevelPresenterInput
    public void presentEnglishLevelChangedBroadcast(EnglishLevel selectedEnglishLevel) {
        Intrinsics.checkNotNullParameter(selectedEnglishLevel, "selectedEnglishLevel");
        EnglishLevelActivityInput englishLevelActivityInput = this.activity.get();
        if (englishLevelActivityInput != null) {
            englishLevelActivityInput.displayEnglishLevelChangedBroadcast(selectedEnglishLevel);
        }
    }
}
