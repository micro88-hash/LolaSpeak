package com.lolaspeak.lolaspeak.modules.familyplanlist.presenter;

import com.lolaspeak.lolaspeak.modules.familyplanlist.model.FamilyPlanAccountIcon;
import com.lolaspeak.lolaspeak.networking.model.familyplan.FamilyPlanAccount;
import java.util.List;
import kotlin.Metadata;

/* compiled from: FamilyPlanListPresenterInput.kt */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\u0010\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0006H&J\u0016\u0010\u0007\u001a\u00020\u00032\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tH&J\u0018\u0010\u000b\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\rH&J\u0016\u0010\u000f\u001a\u00020\u00032\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00110\tH&J\u0010\u0010\u0012\u001a\u00020\u00032\u0006\u0010\u0013\u001a\u00020\u0006H&J\b\u0010\u0014\u001a\u00020\u0003H&¨\u0006\u0015À\u0006\u0003"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/familyplanlist/presenter/FamilyPlanListPresenterInput;", "", "close", "", "presentLoaderState", "visible", "", "presentAccountIcons", "accountIcons", "", "Lcom/lolaspeak/lolaspeak/modules/familyplanlist/model/FamilyPlanAccountIcon;", "presentUsageText", "usedAmount", "", "totalAmount", "presentAccountItems", "accounts", "Lcom/lolaspeak/lolaspeak/networking/model/familyplan/FamilyPlanAccount;", "presentAddButtonState", "enabled", "presentAddAccount", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public interface FamilyPlanListPresenterInput {
    void close();

    void presentAccountIcons(List<FamilyPlanAccountIcon> accountIcons);

    void presentAccountItems(List<FamilyPlanAccount> accounts);

    void presentAddAccount();

    void presentAddButtonState(boolean enabled);

    void presentLoaderState(boolean visible);

    void presentUsageText(int usedAmount, int totalAmount);
}
