package com.lolaspeak.lolaspeak.modules.settings.presenter;

import android.app.Activity;
import android.content.res.Resources;
import com.facebook.gamingservices.cloudgaming.internal.SDKConstants;
import com.lolaspeak.lolaspeak.R;
import com.lolaspeak.lolaspeak.modules.firstlaunch.model.EnglishLevel;
import com.lolaspeak.lolaspeak.modules.languages.model.LanguagesScreenType;
import com.lolaspeak.lolaspeak.modules.settings.activity.SettingsActivityInput;
import com.lolaspeak.lolaspeak.modules.settings.model.SettingsItem;
import com.lolaspeak.lolaspeak.modules.settings.model.SettingsMenuType;
import com.lolaspeak.lolaspeak.services.localstorage.model.DailyNotificationTime;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: SettingsPresenter.kt */
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0014\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0016J\u0010\u0010\u000b\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\nH\u0016J\u0010\u0010\r\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\u000fH\u0016J\u0010\u0010\u0010\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\u000fH\u0016J\u0010\u0010\u0012\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\nH\u0016J\u0010\u0010\u0014\u001a\u00020\b2\u0006\u0010\u0015\u001a\u00020\nH\u0016J\u0010\u0010\u0016\u001a\u00020\b2\u0006\u0010\u0017\u001a\u00020\u0018H\u0016J\u0010\u0010\u0019\u001a\u00020\b2\u0006\u0010\u001a\u001a\u00020\u001bH\u0016J\b\u0010\u001c\u001a\u00020\bH\u0016J\b\u0010\u001d\u001a\u00020\bH\u0016Jj\u0010\u001e\u001a\u00020\b2\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\n2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\"\u001a\u00020\n2\u0006\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020\u000f2\u0006\u0010&\u001a\u00020'2\u0006\u0010(\u001a\u00020\u000f2\u0006\u0010)\u001a\u00020\n2\u0006\u0010*\u001a\u00020\n2\u0006\u0010+\u001a\u00020\n2\u0006\u0010,\u001a\u00020\nH\u0016J\b\u0010-\u001a\u00020\bH\u0016J\b\u0010.\u001a\u00020\bH\u0016J\b\u0010/\u001a\u00020\bH\u0016J\b\u00100\u001a\u00020\bH\u0016J\b\u00101\u001a\u00020\bH\u0016J\b\u00102\u001a\u00020\bH\u0016J\b\u00103\u001a\u00020\bH\u0016J\b\u00104\u001a\u00020\bH\u0016J\b\u00105\u001a\u00020\bH\u0016J\b\u00106\u001a\u00020\bH\u0016J\b\u00107\u001a\u00020\bH\u0016J\b\u00108\u001a\u00020\bH\u0016J\b\u00109\u001a\u00020\bH\u0016J\b\u0010:\u001a\u00020\bH\u0016R\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006;"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/settings/presenter/SettingsPresenter;", "Lcom/lolaspeak/lolaspeak/modules/settings/presenter/SettingsPresenterInput;", "activity", "Ljava/lang/ref/WeakReference;", "Lcom/lolaspeak/lolaspeak/modules/settings/activity/SettingsActivityInput;", "<init>", "(Ljava/lang/ref/WeakReference;)V", "presentRecordingSwitch", "", "enabled", "", "presentButtonLoader", "loading", "presentSuccessEmailSent", "email", "", "presentAuthorizedUser", "userEmail", "presentLoaderState", "showLoader", "presentMainActivity", "fromLogout", "presentEnglishLevelActivity", "currentEnglishLevel", "Lcom/lolaspeak/lolaspeak/modules/firstlaunch/model/EnglishLevel;", "presentLanguagesScreen", "screenType", "Lcom/lolaspeak/lolaspeak/modules/languages/model/LanguagesScreenType;", "presentChangeLanguageScreen", "presentJourneySettingsActivity", "presentMenu", "menuType", "Lcom/lolaspeak/lolaspeak/modules/settings/model/SettingsMenuType;", "isAuthorized", "notificationIsEnabled", "dailyNotificationTime", "Lcom/lolaspeak/lolaspeak/services/localstorage/model/DailyNotificationTime;", "versionName", "versionCode", "", "user_id", "isSubscribed", "hasGiftPurchases", "newJourneyFlow", "hasFamilyPlan", "requestNotification", "disableNotification", "presentSharePopup", "close", "presentIssueReportModal", "presentCancelSubscription", "presentFaqList", "presentDailyWordsWidgetModal", "presentGiftPurchaseScreen", "presentGiftPurchaseList", "presentGiftActivationScreen", "presentFamilyPlanListScreen", "presentPaywall", "presentWinbackOffer", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class SettingsPresenter implements SettingsPresenterInput {
    private final WeakReference<SettingsActivityInput> activity;

    public SettingsPresenter(WeakReference<SettingsActivityInput> activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.activity = activity;
    }

    @Override // com.lolaspeak.lolaspeak.modules.settings.presenter.SettingsPresenterInput
    public void presentRecordingSwitch(boolean enabled) {
        SettingsActivityInput settingsActivityInput = this.activity.get();
        if (settingsActivityInput != null) {
            settingsActivityInput.displayRecordingSwitch(enabled);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.settings.presenter.SettingsPresenterInput
    public void presentButtonLoader(boolean loading) {
        SettingsActivityInput settingsActivityInput = this.activity.get();
        if (settingsActivityInput != null) {
            settingsActivityInput.displayButtonLoader(loading);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.settings.presenter.SettingsPresenterInput
    public void presentSuccessEmailSent(String email) {
        Intrinsics.checkNotNullParameter(email, "email");
        SettingsActivityInput settingsActivityInput = this.activity.get();
        if (settingsActivityInput != null) {
            settingsActivityInput.displaySuccessEmailSent(email);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.settings.presenter.SettingsPresenterInput
    public void presentAuthorizedUser(String userEmail) {
        Intrinsics.checkNotNullParameter(userEmail, "userEmail");
        SettingsActivityInput settingsActivityInput = this.activity.get();
        if (settingsActivityInput != null) {
            settingsActivityInput.displayAuthorizedUser(userEmail);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.settings.presenter.SettingsPresenterInput
    public void presentLoaderState(boolean showLoader) {
        SettingsActivityInput settingsActivityInput = this.activity.get();
        if (settingsActivityInput != null) {
            settingsActivityInput.displayLoaderState(showLoader);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.settings.presenter.SettingsPresenterInput
    public void presentMainActivity(boolean fromLogout) {
        SettingsActivityInput settingsActivityInput = this.activity.get();
        if (settingsActivityInput != null) {
            settingsActivityInput.displayMainActivity(fromLogout);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.settings.presenter.SettingsPresenterInput
    public void presentEnglishLevelActivity(EnglishLevel currentEnglishLevel) {
        Intrinsics.checkNotNullParameter(currentEnglishLevel, "currentEnglishLevel");
        SettingsActivityInput settingsActivityInput = this.activity.get();
        if (settingsActivityInput != null) {
            settingsActivityInput.displayEnglishLevelActivity(currentEnglishLevel);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.settings.presenter.SettingsPresenterInput
    public void presentLanguagesScreen(LanguagesScreenType screenType) {
        Intrinsics.checkNotNullParameter(screenType, "screenType");
        SettingsActivityInput settingsActivityInput = this.activity.get();
        if (settingsActivityInput != null) {
            settingsActivityInput.displayLanguagesScreen(screenType);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.settings.presenter.SettingsPresenterInput
    public void presentChangeLanguageScreen() {
        SettingsActivityInput settingsActivityInput = this.activity.get();
        if (settingsActivityInput != null) {
            settingsActivityInput.displayChangeLanguageScreen();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.settings.presenter.SettingsPresenterInput
    public void presentJourneySettingsActivity() {
        SettingsActivityInput settingsActivityInput = this.activity.get();
        if (settingsActivityInput != null) {
            settingsActivityInput.displayJourneySettingsActivity();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.settings.presenter.SettingsPresenterInput
    public void presentMenu(SettingsMenuType menuType, boolean isAuthorized, String email, boolean notificationIsEnabled, DailyNotificationTime dailyNotificationTime, String versionName, int versionCode, String userID, boolean isSubscribed, boolean hasGiftPurchases, boolean newJourneyFlow, boolean hasFamilyPlan) {
        Resources resources;
        Intrinsics.checkNotNullParameter(menuType, "menuType");
        Intrinsics.checkNotNullParameter(dailyNotificationTime, "dailyNotificationTime");
        Intrinsics.checkNotNullParameter(versionName, "versionName");
        Intrinsics.checkNotNullParameter(userID, "userID");
        Object obj = this.activity.get();
        Activity activity = obj instanceof Activity ? (Activity) obj : null;
        if (activity == null || (resources = activity.getResources()) == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(new SettingsItem.Authorization(isAuthorized, email));
        if (menuType == SettingsMenuType.LOLA_SPEAK && hasFamilyPlan) {
            if (isSubscribed) {
                String string = resources.getString(R.string.settings_family_members_entrance_button);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                arrayList.add(new SettingsItem.Button(string, SettingsItem.ButtonAction.FAMILY_PLAN, true));
            } else {
                String string2 = resources.getString(R.string.settings_family_members_main_header);
                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                arrayList.add(new SettingsItem.ToggleButton(string2, SettingsItem.ToggleButtonAction.FAMILY_PLAN, false));
            }
        }
        arrayList.add(new SettingsItem.PushNotification(notificationIsEnabled, dailyNotificationTime));
        if (menuType == SettingsMenuType.LOLA_SPEAK) {
            if (isSubscribed) {
                String string3 = resources.getString(R.string.screen_settings_give_a_gift);
                Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
                arrayList.add(new SettingsItem.Button(string3, SettingsItem.ButtonAction.GIVE_A_GIFT, true));
            } else {
                String string4 = resources.getString(R.string.screen_settings_gift_activation);
                Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
                arrayList.add(new SettingsItem.Button(string4, SettingsItem.ButtonAction.GIFT_ACTIVATION, false, 4, null));
            }
            if (hasGiftPurchases) {
                String string5 = resources.getString(R.string.screen_settings_purchased_gifts);
                Intrinsics.checkNotNullExpressionValue(string5, "getString(...)");
                arrayList.add(new SettingsItem.Button(string5, SettingsItem.ButtonAction.PURCHASED_GIFTS, false, 4, null));
            }
            String string6 = resources.getString(R.string.screen_settings_change_difficulty);
            Intrinsics.checkNotNullExpressionValue(string6, "getString(...)");
            arrayList.add(new SettingsItem.Button(string6, SettingsItem.ButtonAction.DIFFICULTY, false, 4, null));
        }
        String string7 = resources.getString(R.string.screen_settings_change_language_title);
        Intrinsics.checkNotNullExpressionValue(string7, "getString(...)");
        arrayList.add(new SettingsItem.Button(string7, SettingsItem.ButtonAction.LANGUAGE, false, 4, null));
        if (menuType == SettingsMenuType.LOLA_SPEAK) {
            if (newJourneyFlow) {
                String string8 = resources.getString(R.string.screen_settings_journey_settings);
                Intrinsics.checkNotNullExpressionValue(string8, "getString(...)");
                arrayList.add(new SettingsItem.Button(string8, SettingsItem.ButtonAction.JOURNEY_SETTINGS, false, 4, null));
            }
            String string9 = resources.getString(R.string.screen_settings_add_widget);
            Intrinsics.checkNotNullExpressionValue(string9, "getString(...)");
            arrayList.add(new SettingsItem.Button(string9, SettingsItem.ButtonAction.WIDGET, false, 4, null));
            String string10 = resources.getString(R.string.screen_faq_title);
            Intrinsics.checkNotNullExpressionValue(string10, "getString(...)");
            arrayList.add(new SettingsItem.Button(string10, SettingsItem.ButtonAction.FAQ, false, 4, null));
        }
        String string11 = resources.getString(R.string.screen_practice_my_records_settings_help);
        Intrinsics.checkNotNullExpressionValue(string11, "getString(...)");
        arrayList.add(new SettingsItem.Button(string11, SettingsItem.ButtonAction.ISSUE, false, 4, null));
        String string12 = resources.getString(R.string.screen_practice_my_records_settings_invite);
        Intrinsics.checkNotNullExpressionValue(string12, "getString(...)");
        arrayList.add(new SettingsItem.Button(string12, SettingsItem.ButtonAction.INVITE, false, 4, null));
        String string13 = resources.getString(R.string.screen_settings_leave_review);
        Intrinsics.checkNotNullExpressionValue(string13, "getString(...)");
        arrayList.add(new SettingsItem.Button(string13, SettingsItem.ButtonAction.LEAVE_REVIEW, false, 4, null));
        String string14 = resources.getString(R.string.screen_settings_terms);
        Intrinsics.checkNotNullExpressionValue(string14, "getString(...)");
        arrayList.add(new SettingsItem.Button(string14, SettingsItem.ButtonAction.TERMS, false, 4, null));
        if (menuType == SettingsMenuType.LOLA_SPEAK) {
            if (isSubscribed) {
                String string15 = resources.getString(R.string.screen_settings_cancel_subscription);
                Intrinsics.checkNotNullExpressionValue(string15, "getString(...)");
                arrayList.add(new SettingsItem.Button(string15, SettingsItem.ButtonAction.CANCEL_SUBSCRIPTION, false, 4, null));
            }
            if (isAuthorized) {
                String string16 = resources.getString(R.string.screen_setting_delete_account);
                Intrinsics.checkNotNullExpressionValue(string16, "getString(...)");
                arrayList.add(new SettingsItem.Button(string16, SettingsItem.ButtonAction.DELETE_ACCOUNT, false, 4, null));
            }
        }
        arrayList.add(new SettingsItem.Version(versionCode, versionName, userID));
        SettingsActivityInput settingsActivityInput = this.activity.get();
        if (settingsActivityInput != null) {
            settingsActivityInput.displayMenu(arrayList);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.settings.presenter.SettingsPresenterInput
    public void requestNotification() {
        SettingsActivityInput settingsActivityInput = this.activity.get();
        if (settingsActivityInput != null) {
            settingsActivityInput.requestNotification();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.settings.presenter.SettingsPresenterInput
    public void disableNotification() {
        SettingsActivityInput settingsActivityInput = this.activity.get();
        if (settingsActivityInput != null) {
            settingsActivityInput.disableNotification();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.settings.presenter.SettingsPresenterInput
    public void presentSharePopup() {
        SettingsActivityInput settingsActivityInput = this.activity.get();
        if (settingsActivityInput != null) {
            settingsActivityInput.displaySharePopup();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.settings.presenter.SettingsPresenterInput
    public void close() {
        SettingsActivityInput settingsActivityInput = this.activity.get();
        if (settingsActivityInput != null) {
            settingsActivityInput.close();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.settings.presenter.SettingsPresenterInput
    public void presentIssueReportModal() {
        SettingsActivityInput settingsActivityInput = this.activity.get();
        if (settingsActivityInput != null) {
            settingsActivityInput.displayIssueReportModal();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.settings.presenter.SettingsPresenterInput
    public void presentCancelSubscription() {
        SettingsActivityInput settingsActivityInput = this.activity.get();
        if (settingsActivityInput != null) {
            settingsActivityInput.displayCancelSubscription();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.settings.presenter.SettingsPresenterInput
    public void presentFaqList() {
        SettingsActivityInput settingsActivityInput = this.activity.get();
        if (settingsActivityInput != null) {
            settingsActivityInput.displayFaqList();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.settings.presenter.SettingsPresenterInput
    public void presentDailyWordsWidgetModal() {
        SettingsActivityInput settingsActivityInput = this.activity.get();
        if (settingsActivityInput != null) {
            settingsActivityInput.displayDailyWordsWidgetModal();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.settings.presenter.SettingsPresenterInput
    public void presentGiftPurchaseScreen() {
        SettingsActivityInput settingsActivityInput = this.activity.get();
        if (settingsActivityInput != null) {
            settingsActivityInput.displayGiftPurchaseScreen();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.settings.presenter.SettingsPresenterInput
    public void presentGiftPurchaseList() {
        SettingsActivityInput settingsActivityInput = this.activity.get();
        if (settingsActivityInput != null) {
            settingsActivityInput.displayGiftPurchaseList();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.settings.presenter.SettingsPresenterInput
    public void presentGiftActivationScreen() {
        SettingsActivityInput settingsActivityInput = this.activity.get();
        if (settingsActivityInput != null) {
            settingsActivityInput.displayGiftActivationScreen();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.settings.presenter.SettingsPresenterInput
    public void presentFamilyPlanListScreen() {
        SettingsActivityInput settingsActivityInput = this.activity.get();
        if (settingsActivityInput != null) {
            settingsActivityInput.displayFamilyPlanListScreen();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.settings.presenter.SettingsPresenterInput
    public void presentPaywall() {
        SettingsActivityInput settingsActivityInput = this.activity.get();
        if (settingsActivityInput != null) {
            settingsActivityInput.displayPaywall();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.settings.presenter.SettingsPresenterInput
    public void presentWinbackOffer() {
        SettingsActivityInput settingsActivityInput = this.activity.get();
        if (settingsActivityInput != null) {
            settingsActivityInput.displayWinbackOffer();
        }
    }
}
