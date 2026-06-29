package com.lolaspeak.lolaspeak.modules.familyplanlist.activity;

import com.lolaspeak.lolaspeak.modules.familyplanlist.model.FamilyPlanAccountIcon;
import com.lolaspeak.lolaspeak.networking.model.familyplan.FamilyPlanAccount;
import java.util.List;
import kotlin.Metadata;

/* compiled from: FamilyPlanListActivityInput.kt */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\u0010\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0006H&J\u0010\u0010\u0007\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\u0006H&J\u0016\u0010\t\u001a\u00020\u00032\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bH&J\u0016\u0010\r\u001a\u00020\u00032\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000bH&J\u0018\u0010\u0010\u001a\u00020\u00032\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0012H&J\b\u0010\u0014\u001a\u00020\u0003H&¨\u0006\u0015À\u0006\u0003"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/familyplanlist/activity/FamilyPlanListActivityInput;", "", "close", "", "displayAddButtonState", "enabled", "", "displayLoaderState", "visible", "displayAccountIcons", "accountIcons", "", "Lcom/lolaspeak/lolaspeak/modules/familyplanlist/model/FamilyPlanAccountIcon;", "displayAccountItems", "accounts", "Lcom/lolaspeak/lolaspeak/networking/model/familyplan/FamilyPlanAccount;", "displayUsageText", "usedAmount", "", "totalAmount", "displayAddAccount", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public interface FamilyPlanListActivityInput {
    void close();

    void displayAccountIcons(List<FamilyPlanAccountIcon> accountIcons);

    void displayAccountItems(List<FamilyPlanAccount> accounts);

    void displayAddAccount();

    void displayAddButtonState(boolean enabled);

    void displayLoaderState(boolean visible);

    void displayUsageText(int usedAmount, int totalAmount);
}
