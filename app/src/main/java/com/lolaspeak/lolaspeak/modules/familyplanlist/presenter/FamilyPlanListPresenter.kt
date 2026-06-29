package com.lolaspeak.lolaspeak.modules.familyplanlist.presenter;

import com.lolaspeak.lolaspeak.modules.familyplanlist.activity.FamilyPlanListActivityInput;
import com.lolaspeak.lolaspeak.modules.familyplanlist.model.FamilyPlanAccountIcon;
import com.lolaspeak.lolaspeak.networking.model.familyplan.FamilyPlanAccount;
import java.lang.ref.WeakReference;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: FamilyPlanListPresenter.kt */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\b\u0010\u0007\u001a\u00020\bH\u0016J\u0010\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u000bH\u0016J\u0016\u0010\f\u001a\u00020\b2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eH\u0016J\u0018\u0010\u0010\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0012H\u0016J\u0016\u0010\u0014\u001a\u00020\b2\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00160\u000eH\u0016J\u0010\u0010\u0017\u001a\u00020\b2\u0006\u0010\u0018\u001a\u00020\u000bH\u0016J\b\u0010\u0019\u001a\u00020\bH\u0016R\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u001a"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/familyplanlist/presenter/FamilyPlanListPresenter;", "Lcom/lolaspeak/lolaspeak/modules/familyplanlist/presenter/FamilyPlanListPresenterInput;", "activity", "Ljava/lang/ref/WeakReference;", "Lcom/lolaspeak/lolaspeak/modules/familyplanlist/activity/FamilyPlanListActivityInput;", "<init>", "(Ljava/lang/ref/WeakReference;)V", "close", "", "presentLoaderState", "visible", "", "presentAccountIcons", "accountIcons", "", "Lcom/lolaspeak/lolaspeak/modules/familyplanlist/model/FamilyPlanAccountIcon;", "presentUsageText", "usedAmount", "", "totalAmount", "presentAccountItems", "accounts", "Lcom/lolaspeak/lolaspeak/networking/model/familyplan/FamilyPlanAccount;", "presentAddButtonState", "enabled", "presentAddAccount", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class FamilyPlanListPresenter implements FamilyPlanListPresenterInput {
    private final WeakReference<FamilyPlanListActivityInput> activity;

    public FamilyPlanListPresenter(WeakReference<FamilyPlanListActivityInput> activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.activity = activity;
    }

    @Override // com.lolaspeak.lolaspeak.modules.familyplanlist.presenter.FamilyPlanListPresenterInput
    public void close() {
        FamilyPlanListActivityInput familyPlanListActivityInput = this.activity.get();
        if (familyPlanListActivityInput != null) {
            familyPlanListActivityInput.close();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.familyplanlist.presenter.FamilyPlanListPresenterInput
    public void presentLoaderState(boolean visible) {
        FamilyPlanListActivityInput familyPlanListActivityInput = this.activity.get();
        if (familyPlanListActivityInput != null) {
            familyPlanListActivityInput.displayLoaderState(visible);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.familyplanlist.presenter.FamilyPlanListPresenterInput
    public void presentAccountIcons(List<FamilyPlanAccountIcon> accountIcons) {
        Intrinsics.checkNotNullParameter(accountIcons, "accountIcons");
        FamilyPlanListActivityInput familyPlanListActivityInput = this.activity.get();
        if (familyPlanListActivityInput != null) {
            familyPlanListActivityInput.displayAccountIcons(accountIcons);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.familyplanlist.presenter.FamilyPlanListPresenterInput
    public void presentUsageText(int usedAmount, int totalAmount) {
        FamilyPlanListActivityInput familyPlanListActivityInput = this.activity.get();
        if (familyPlanListActivityInput != null) {
            familyPlanListActivityInput.displayUsageText(usedAmount, totalAmount);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.familyplanlist.presenter.FamilyPlanListPresenterInput
    public void presentAccountItems(List<FamilyPlanAccount> accounts) {
        Intrinsics.checkNotNullParameter(accounts, "accounts");
        FamilyPlanListActivityInput familyPlanListActivityInput = this.activity.get();
        if (familyPlanListActivityInput != null) {
            familyPlanListActivityInput.displayAccountItems(accounts);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.familyplanlist.presenter.FamilyPlanListPresenterInput
    public void presentAddButtonState(boolean enabled) {
        FamilyPlanListActivityInput familyPlanListActivityInput = this.activity.get();
        if (familyPlanListActivityInput != null) {
            familyPlanListActivityInput.displayAddButtonState(enabled);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.familyplanlist.presenter.FamilyPlanListPresenterInput
    public void presentAddAccount() {
        FamilyPlanListActivityInput familyPlanListActivityInput = this.activity.get();
        if (familyPlanListActivityInput != null) {
            familyPlanListActivityInput.displayAddAccount();
        }
    }
}
