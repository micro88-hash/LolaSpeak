package com.lolaspeak.lolaspeak.modules.settings.activity;

import android.content.ActivityNotFoundException;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.res.Resources;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.Window;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import androidx.activity.result.ActivityResult;
import androidx.activity.result.ActivityResultCallback;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AlertDialog;
import androidx.core.app.NotificationManagerCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsControllerCompat;
import androidx.fragment.app.FragmentResultListener;
import androidx.media3.common.C;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.lolaspeak.lolaspeak.BuildConfig;
import com.lolaspeak.lolaspeak.R;
import com.lolaspeak.lolaspeak.components.DailyWordsWidgetModal;
import com.lolaspeak.lolaspeak.components.InnerNotificationBanner;
import com.lolaspeak.lolaspeak.components.LocalizedActivity;
import com.lolaspeak.lolaspeak.databinding.ActivitySettingsBinding;
import com.lolaspeak.lolaspeak.databinding.DeleteAccountDialogFieldBinding;
import com.lolaspeak.lolaspeak.databinding.SuccessSentEmailDialogBinding;
import com.lolaspeak.lolaspeak.extensions.ContextExtKt;
import com.lolaspeak.lolaspeak.extensions.ResourcesExtKt;
import com.lolaspeak.lolaspeak.helpers.BackgroundFactory;
import com.lolaspeak.lolaspeak.modules.englishlevel.activity.EnglishLevelActivity;
import com.lolaspeak.lolaspeak.modules.firstlaunch.model.EnglishLevel;
import com.lolaspeak.lolaspeak.modules.languages.model.LanguagesScreenType;
import com.lolaspeak.lolaspeak.modules.settings.SettingsConfigurator;
import com.lolaspeak.lolaspeak.modules.settings.adapter.SettingsViewAdapter;
import com.lolaspeak.lolaspeak.modules.settings.interactor.SettingsInteractorInput;
import com.lolaspeak.lolaspeak.modules.settings.model.SettingsItem;
import com.lolaspeak.lolaspeak.modules.settings.router.SettingsRouterInput;
import com.lolaspeak.lolaspeak.notifications.NotificationHelper;
import com.lolaspeak.lolaspeak.notifications.ScheduledNotificationHelper;
import com.lolaspeak.lolaspeak.services.localstorage.model.DailyNotificationTime;
import com.r0adkll.slidr.Slidr;
import java.io.Serializable;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* compiled from: SettingsActivity.kt */
@Metadata(d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b(\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 a2\u00020\u00012\u00020\u00022\u00020\u0003:\u0001aB\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0012\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019H\u0016J\b\u0010\u001a\u001a\u00020\u0017H\u0002J\u0016\u0010\u001b\u001a\u00020\u00172\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tJ\u0010\u0010\u001c\u001a\u00020\u00172\u0006\u0010\u001d\u001a\u00020\u001eH\u0016J\u0010\u0010\u001f\u001a\u00020\u00172\u0006\u0010 \u001a\u00020\u001eH\u0016J\u0010\u0010!\u001a\u00020\u00172\u0006\u0010\"\u001a\u00020#H\u0016J\u0010\u0010$\u001a\u00020\u00172\u0006\u0010%\u001a\u00020#H\u0016J\u0010\u0010&\u001a\u00020\u00172\u0006\u0010'\u001a\u00020\u001eH\u0016J\u0010\u0010(\u001a\u00020\u00172\u0006\u0010)\u001a\u00020\u001eH\u0016J\u0010\u0010*\u001a\u00020\u00172\u0006\u0010+\u001a\u00020,H\u0016J\u0010\u0010-\u001a\u00020\u00172\u0006\u0010.\u001a\u00020/H\u0016J\b\u00100\u001a\u00020\u0017H\u0016J\b\u00101\u001a\u00020\u0017H\u0016J\u0016\u00102\u001a\u00020\u00172\f\u00103\u001a\b\u0012\u0004\u0012\u00020504H\u0016J\b\u00106\u001a\u00020\u0017H\u0016J\u0010\u00107\u001a\u00020\u00172\u0006\u00108\u001a\u00020\u001eH\u0002J\b\u00109\u001a\u00020\u0017H\u0016J\b\u0010:\u001a\u00020\u0017H\u0016J\b\u0010;\u001a\u00020\u0017H\u0016J\b\u0010<\u001a\u00020\u0017H\u0016J\b\u0010=\u001a\u00020\u0017H\u0016J\b\u0010>\u001a\u00020\u0017H\u0016J\b\u0010?\u001a\u00020\u0017H\u0016J\b\u0010@\u001a\u00020\u0017H\u0016J\b\u0010A\u001a\u00020\u0017H\u0016J\b\u0010B\u001a\u00020\u0017H\u0016J\b\u0010C\u001a\u00020\u0017H\u0016J\b\u0010D\u001a\u00020\u0017H\u0016J\b\u0010E\u001a\u00020\u0017H\u0016J\b\u0010F\u001a\u00020\u0017H\u0016J\b\u0010G\u001a\u00020\u0017H\u0016J\b\u0010H\u001a\u00020\u0017H\u0002J\b\u0010I\u001a\u00020\u0017H\u0016J\b\u0010J\u001a\u00020\u0017H\u0016J\b\u0010K\u001a\u00020\u0017H\u0016J\b\u0010L\u001a\u00020\u0017H\u0016J\b\u0010M\u001a\u00020\u0017H\u0016J\b\u0010N\u001a\u00020\u0017H\u0016J\b\u0010O\u001a\u00020\u0017H\u0016J\b\u0010P\u001a\u00020\u0017H\u0016J\b\u0010Q\u001a\u00020\u0017H\u0016J\b\u0010R\u001a\u00020\u0017H\u0016J\b\u0010S\u001a\u00020\u0017H\u0016J\b\u0010T\u001a\u00020\u0017H\u0016J\b\u0010U\u001a\u00020\u0017H\u0016J\b\u0010V\u001a\u00020\u0017H\u0016J\u0018\u0010W\u001a\u00020\u00172\u0006\u0010\"\u001a\u00020#2\u0006\u0010X\u001a\u00020#H\u0016J\b\u0010Y\u001a\u00020\u0017H\u0016J\u0010\u0010Z\u001a\u00020\u00172\u0006\u0010[\u001a\u00020\u001eH\u0016J\u0010\u0010\\\u001a\u00020\u00172\u0006\u0010]\u001a\u00020^H\u0016J\u0010\u0010_\u001a\u00020\u00172\u0006\u0010`\u001a\u00020#H\u0016R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\u000e\u001a\u0010\u0012\f\u0012\n \u0011*\u0004\u0018\u00010\u00100\u00100\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\u0012\u001a\u0010\u0012\f\u0012\n \u0011*\u0004\u0018\u00010\u00100\u00100\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\u0013\u001a\u0010\u0012\f\u0012\n \u0011*\u0004\u0018\u00010\u00100\u00100\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\u0014\u001a\u0010\u0012\f\u0012\n \u0011*\u0004\u0018\u00010\u00100\u00100\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\u0015\u001a\u0010\u0012\f\u0012\n \u0011*\u0004\u0018\u00010\u00100\u00100\u000fX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006b"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/settings/activity/SettingsActivity;", "Lcom/lolaspeak/lolaspeak/components/LocalizedActivity;", "Lcom/lolaspeak/lolaspeak/modules/settings/activity/SettingsActivityInput;", "Lcom/lolaspeak/lolaspeak/modules/settings/adapter/SettingsViewAdapter$Listener;", "<init>", "()V", "interactor", "Lcom/lolaspeak/lolaspeak/modules/settings/interactor/SettingsInteractorInput;", "router", "Lcom/lolaspeak/lolaspeak/modules/settings/router/SettingsRouterInput;", "binding", "Lcom/lolaspeak/lolaspeak/databinding/ActivitySettingsBinding;", "adapter", "Lcom/lolaspeak/lolaspeak/modules/settings/adapter/SettingsViewAdapter;", "settingsResultLauncher", "Landroidx/activity/result/ActivityResultLauncher;", "Landroid/content/Intent;", "kotlin.jvm.PlatformType", "englishLevelResultLauncher", "giveAGiftResultLauncher", "journeySettingsResultLauncher", "paywallResultLauncher", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "configureView", "configure", "displayRecordingSwitch", "enabled", "", "displayButtonLoader", "loading", "displaySuccessEmailSent", "email", "", "displayAuthorizedUser", "userEmail", "displayLoaderState", "showLoader", "displayMainActivity", "fromLogout", "displayEnglishLevelActivity", "currentEnglishLevel", "Lcom/lolaspeak/lolaspeak/modules/firstlaunch/model/EnglishLevel;", "displayLanguagesScreen", "screenType", "Lcom/lolaspeak/lolaspeak/modules/languages/model/LanguagesScreenType;", "displayChangeLanguageScreen", "displayJourneySettingsActivity", "displayMenu", "data", "", "Lcom/lolaspeak/lolaspeak/modules/settings/model/SettingsItem;", "requestNotification", "onNotificationsPermissionResult", "granted", "onFamilyPlanButtonClicked", "onFamilyPlanToggleButtonClicked", "onGiveAGiftButtonClicked", "onPurchasedGiftsButtonClicked", "onGiftActivationButtonClicked", "disableNotification", "onChangeDifficultyButtonClicked", "onChangeLanguageButtonClicked", "onJourneySettingsButtonClicked", "onAddWidgetButtonClicked", "onLeaveReviewButtonClicked", "onFaqButtonClicked", "onTermsButtonClicked", "onCancelSubscriptionButtonClicked", "onDeleteAccountButtonClicked", "showDeleteAccountAlert", "onIssueButtonClicked", "onInviteFriendButtonClicked", "displaySharePopup", "close", "displayIssueReportModal", "displayCancelSubscription", "displayFaqList", "displayDailyWordsWidgetModal", "displayGiftPurchaseScreen", "displayGiftPurchaseList", "displayGiftActivationScreen", "displayFamilyPlanListScreen", "displayPaywall", "displayWinbackOffer", "onAuthorizeButtonClicked", "packageName", "onLogoutButtonClicked", "onNotificationToggleChanged", "value", "onNotificationTimeChanged", "time", "Lcom/lolaspeak/lolaspeak/services/localstorage/model/DailyNotificationTime;", "onVersionClicked", "text", "Companion", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class SettingsActivity extends LocalizedActivity implements SettingsActivityInput, SettingsViewAdapter.Listener {
    public static final String MENU_TYPE_EXTRA = "MENU_TYPE_EXTRA";
    private SettingsViewAdapter adapter;
    private ActivitySettingsBinding binding;
    private final ActivityResultLauncher<Intent> englishLevelResultLauncher;
    private final ActivityResultLauncher<Intent> giveAGiftResultLauncher;
    private SettingsInteractorInput interactor;
    private final ActivityResultLauncher<Intent> journeySettingsResultLauncher;
    private final ActivityResultLauncher<Intent> paywallResultLauncher;
    private SettingsRouterInput router;
    private final ActivityResultLauncher<Intent> settingsResultLauncher;

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showDeleteAccountAlert$lambda$0(DialogInterface dialogInterface, int i) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showDeleteAccountAlert$lambda$1(DialogInterface dialogInterface, int i) {
    }

    @Override // com.lolaspeak.lolaspeak.modules.settings.activity.SettingsActivityInput
    public void displayAuthorizedUser(String userEmail) {
        Intrinsics.checkNotNullParameter(userEmail, "userEmail");
    }

    @Override // com.lolaspeak.lolaspeak.modules.settings.activity.SettingsActivityInput
    public void displayRecordingSwitch(boolean enabled) {
    }

    public SettingsActivity() {
        ActivityResultLauncher<Intent> registerForActivityResult = registerForActivityResult(new ActivityResultContracts.StartActivityForResult(), new ActivityResultCallback() { // from class: com.lolaspeak.lolaspeak.modules.settings.activity.SettingsActivity$$ExternalSyntheticLambda1
            @Override // androidx.activity.result.ActivityResultCallback
            public final void onActivityResult(Object obj) {
                SettingsActivity.settingsResultLauncher$lambda$0(SettingsActivity.this, (ActivityResult) obj);
            }
        });
        Intrinsics.checkNotNullExpressionValue(registerForActivityResult, "registerForActivityResult(...)");
        this.settingsResultLauncher = registerForActivityResult;
        ActivityResultLauncher<Intent> registerForActivityResult2 = registerForActivityResult(new ActivityResultContracts.StartActivityForResult(), new ActivityResultCallback() { // from class: com.lolaspeak.lolaspeak.modules.settings.activity.SettingsActivity$$ExternalSyntheticLambda2
            @Override // androidx.activity.result.ActivityResultCallback
            public final void onActivityResult(Object obj) {
                SettingsActivity.englishLevelResultLauncher$lambda$0(SettingsActivity.this, (ActivityResult) obj);
            }
        });
        Intrinsics.checkNotNullExpressionValue(registerForActivityResult2, "registerForActivityResult(...)");
        this.englishLevelResultLauncher = registerForActivityResult2;
        ActivityResultLauncher<Intent> registerForActivityResult3 = registerForActivityResult(new ActivityResultContracts.StartActivityForResult(), new ActivityResultCallback() { // from class: com.lolaspeak.lolaspeak.modules.settings.activity.SettingsActivity$$ExternalSyntheticLambda3
            @Override // androidx.activity.result.ActivityResultCallback
            public final void onActivityResult(Object obj) {
                SettingsActivity.giveAGiftResultLauncher$lambda$0(SettingsActivity.this, (ActivityResult) obj);
            }
        });
        Intrinsics.checkNotNullExpressionValue(registerForActivityResult3, "registerForActivityResult(...)");
        this.giveAGiftResultLauncher = registerForActivityResult3;
        ActivityResultLauncher<Intent> registerForActivityResult4 = registerForActivityResult(new ActivityResultContracts.StartActivityForResult(), new ActivityResultCallback() { // from class: com.lolaspeak.lolaspeak.modules.settings.activity.SettingsActivity$$ExternalSyntheticLambda4
            @Override // androidx.activity.result.ActivityResultCallback
            public final void onActivityResult(Object obj) {
                SettingsActivity.journeySettingsResultLauncher$lambda$0(SettingsActivity.this, (ActivityResult) obj);
            }
        });
        Intrinsics.checkNotNullExpressionValue(registerForActivityResult4, "registerForActivityResult(...)");
        this.journeySettingsResultLauncher = registerForActivityResult4;
        ActivityResultLauncher<Intent> registerForActivityResult5 = registerForActivityResult(new ActivityResultContracts.StartActivityForResult(), new ActivityResultCallback() { // from class: com.lolaspeak.lolaspeak.modules.settings.activity.SettingsActivity$$ExternalSyntheticLambda5
            @Override // androidx.activity.result.ActivityResultCallback
            public final void onActivityResult(Object obj) {
                SettingsActivity.paywallResultLauncher$lambda$0(SettingsActivity.this, (ActivityResult) obj);
            }
        });
        Intrinsics.checkNotNullExpressionValue(registerForActivityResult5, "registerForActivityResult(...)");
        this.paywallResultLauncher = registerForActivityResult5;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void settingsResultLauncher$lambda$0(SettingsActivity settingsActivity, ActivityResult activityResult) {
        settingsActivity.onNotificationsPermissionResult(NotificationManagerCompat.from(settingsActivity).areNotificationsEnabled());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void englishLevelResultLauncher$lambda$0(SettingsActivity settingsActivity, ActivityResult activityResult) {
        if (activityResult.getResultCode() != -1 || activityResult.getData() == null) {
            return;
        }
        Intent data = activityResult.getData();
        Intrinsics.checkNotNull(data);
        Serializable serializableExtra = data.getSerializableExtra(EnglishLevelActivity.SELECTED_ENGLISH_LEVEL_EXTRA);
        SettingsInteractorInput settingsInteractorInput = null;
        EnglishLevel englishLevel = serializableExtra instanceof EnglishLevel ? (EnglishLevel) serializableExtra : null;
        if (englishLevel != null) {
            SettingsInteractorInput settingsInteractorInput2 = settingsActivity.interactor;
            if (settingsInteractorInput2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("interactor");
            } else {
                settingsInteractorInput = settingsInteractorInput2;
            }
            settingsInteractorInput.setSelectedEnglishLevel(englishLevel);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void giveAGiftResultLauncher$lambda$0(SettingsActivity settingsActivity, ActivityResult activityResult) {
        SettingsInteractorInput settingsInteractorInput = settingsActivity.interactor;
        if (settingsInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            settingsInteractorInput = null;
        }
        settingsInteractorInput.updateGiftPurchases();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void journeySettingsResultLauncher$lambda$0(SettingsActivity settingsActivity, ActivityResult activityResult) {
        if (activityResult.getResultCode() == -1) {
            InnerNotificationBanner.Builder duration = new InnerNotificationBanner.Builder(settingsActivity, null, 2, null).type(InnerNotificationBanner.NotificationType.SUCCESS).duration(C.DEFAULT_MAX_SEEK_TO_PREVIOUS_POSITION_MS);
            String string = settingsActivity.getString(R.string.screen_journey_settings_changes_saved);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            duration.title(string).show();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void paywallResultLauncher$lambda$0(SettingsActivity settingsActivity, ActivityResult activityResult) {
        SettingsInteractorInput settingsInteractorInput = settingsActivity.interactor;
        if (settingsInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            settingsInteractorInput = null;
        }
        settingsInteractorInput.updateSubscriptionData();
    }

    @Override // com.lolaspeak.lolaspeak.components.LocalizedActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ActivitySettingsBinding inflate = ActivitySettingsBinding.inflate(getLayoutInflater());
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        this.binding = inflate;
        SettingsInteractorInput settingsInteractorInput = null;
        if (inflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            inflate = null;
        }
        setContentView(inflate.getRoot());
        Resources resources = getResources();
        Intrinsics.checkNotNullExpressionValue(resources, "getResources(...)");
        if (!ResourcesExtKt.isRtl(resources)) {
            Slidr.attach(this);
        }
        SettingsConfigurator.INSTANCE.configure(this);
        configureView();
        boolean areNotificationsEnabled = NotificationManagerCompat.from(this).areNotificationsEnabled();
        SettingsInteractorInput settingsInteractorInput2 = this.interactor;
        if (settingsInteractorInput2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
        } else {
            settingsInteractorInput = settingsInteractorInput2;
        }
        settingsInteractorInput.initialize(areNotificationsEnabled);
    }

    private final void configureView() {
        ActivitySettingsBinding activitySettingsBinding = this.binding;
        if (activitySettingsBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activitySettingsBinding = null;
        }
        activitySettingsBinding.closeButton.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.settings.activity.SettingsActivity$$ExternalSyntheticLambda12
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SettingsActivity.configureView$lambda$0(SettingsActivity.this, view);
            }
        });
        getSupportFragmentManager().setFragmentResultListener(DailyWordsWidgetModal.DAILY_WORDS_WIDGET_MODAL_REQUEST_KEY, this, new FragmentResultListener() { // from class: com.lolaspeak.lolaspeak.modules.settings.activity.SettingsActivity$$ExternalSyntheticLambda13
            @Override // androidx.fragment.app.FragmentResultListener
            public final void onFragmentResult(String str, Bundle bundle) {
                SettingsActivity.configureView$lambda$1(SettingsActivity.this, str, bundle);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void configureView$lambda$0(SettingsActivity settingsActivity, View view) {
        SettingsInteractorInput settingsInteractorInput = settingsActivity.interactor;
        if (settingsInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            settingsInteractorInput = null;
        }
        settingsInteractorInput.close();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void configureView$lambda$1(SettingsActivity settingsActivity, String str, Bundle bundle) {
        Intrinsics.checkNotNullParameter(str, "<unused var>");
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        boolean z = bundle.getBoolean(DailyWordsWidgetModal.DAILY_WORDS_WIDGET_MODAL_RESULT_PARAM, false);
        SettingsInteractorInput settingsInteractorInput = settingsActivity.interactor;
        if (settingsInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            settingsInteractorInput = null;
        }
        settingsInteractorInput.trackDailyWordsWidgetModalResult(z);
    }

    public final void configure(SettingsInteractorInput interactor, SettingsRouterInput router) {
        Intrinsics.checkNotNullParameter(interactor, "interactor");
        Intrinsics.checkNotNullParameter(router, "router");
        this.interactor = interactor;
        this.router = router;
    }

    @Override // com.lolaspeak.lolaspeak.modules.settings.activity.SettingsActivityInput
    public void displayButtonLoader(boolean loading) {
        SettingsViewAdapter settingsViewAdapter = this.adapter;
        if (settingsViewAdapter != null) {
            settingsViewAdapter.displayAuthorizationButtonLoader(loading);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.settings.activity.SettingsActivityInput
    public void displaySuccessEmailSent(String email) {
        Intrinsics.checkNotNullParameter(email, "email");
        SettingsActivity settingsActivity = this;
        AlertDialog.Builder builder = new AlertDialog.Builder(settingsActivity, R.style.FullscreenDialogBlack);
        SuccessSentEmailDialogBinding inflate = SuccessSentEmailDialogBinding.inflate(LayoutInflater.from(settingsActivity), null, false);
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        inflate.getRoot().setMinimumWidth(ContextExtKt.getFullScreenSize(settingsActivity).getWidth());
        inflate.getRoot().setMinimumHeight(ContextExtKt.getFullScreenSize(settingsActivity).getHeight());
        LinearLayout root = inflate.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        LinearLayout linearLayout = root;
        linearLayout.setPadding(linearLayout.getPaddingLeft(), ContextExtKt.getSystemInsets(settingsActivity).top, linearLayout.getPaddingRight(), ContextExtKt.getSystemInsets(settingsActivity).bottom);
        inflate.openEmail.setBackground(BackgroundFactory.primaryButton$default(BackgroundFactory.INSTANCE, settingsActivity, 0.0f, 0.0f, 6, null));
        inflate.openEmail.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.settings.activity.SettingsActivity$$ExternalSyntheticLambda14
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SettingsActivity.displaySuccessEmailSent$lambda$0(SettingsActivity.this, view);
            }
        });
        builder.setView(inflate.getRoot());
        final AlertDialog create = builder.create();
        Intrinsics.checkNotNullExpressionValue(create, "create(...)");
        if (create.getWindow() != null) {
            Window window = create.getWindow();
            Intrinsics.checkNotNull(window);
            WindowCompat.enableEdgeToEdge(window);
            Window window2 = create.getWindow();
            Intrinsics.checkNotNull(window2);
            Window window3 = create.getWindow();
            Intrinsics.checkNotNull(window3);
            WindowInsetsControllerCompat insetsController = WindowCompat.getInsetsController(window2, window3.getDecorView());
            insetsController.setAppearanceLightStatusBars(false);
            insetsController.setAppearanceLightNavigationBars(false);
            Window window4 = create.getWindow();
            Intrinsics.checkNotNull(window4);
            window4.setNavigationBarContrastEnforced(false);
        }
        create.show();
        inflate.closeDialog.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.settings.activity.SettingsActivity$$ExternalSyntheticLambda15
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AlertDialog.this.dismiss();
            }
        });
        inflate.emailLabel.setText(email);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void displaySuccessEmailSent$lambda$0(SettingsActivity settingsActivity, View view) {
        try {
            Intent intent = new Intent("android.intent.action.MAIN");
            intent.addCategory("android.intent.category.APP_EMAIL");
            settingsActivity.startActivity(intent);
        } catch (ActivityNotFoundException unused) {
            Toast.makeText(settingsActivity, "There is no email client installed.", 0).show();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.settings.activity.SettingsActivityInput
    public void displayLoaderState(boolean showLoader) {
        ActivitySettingsBinding activitySettingsBinding = null;
        if (showLoader) {
            ActivitySettingsBinding activitySettingsBinding2 = this.binding;
            if (activitySettingsBinding2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                activitySettingsBinding = activitySettingsBinding2;
            }
            activitySettingsBinding.loaderProfile.setVisibility(0);
            return;
        }
        ActivitySettingsBinding activitySettingsBinding3 = this.binding;
        if (activitySettingsBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            activitySettingsBinding = activitySettingsBinding3;
        }
        activitySettingsBinding.loaderProfile.setVisibility(8);
    }

    @Override // com.lolaspeak.lolaspeak.modules.settings.activity.SettingsActivityInput
    public void displayMainActivity(boolean fromLogout) {
        SettingsRouterInput settingsRouterInput = this.router;
        if (settingsRouterInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("router");
            settingsRouterInput = null;
        }
        settingsRouterInput.openMainActivity(fromLogout);
    }

    @Override // com.lolaspeak.lolaspeak.modules.settings.activity.SettingsActivityInput
    public void displayEnglishLevelActivity(EnglishLevel currentEnglishLevel) {
        Intrinsics.checkNotNullParameter(currentEnglishLevel, "currentEnglishLevel");
        SettingsRouterInput settingsRouterInput = this.router;
        if (settingsRouterInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("router");
            settingsRouterInput = null;
        }
        settingsRouterInput.openEnglishLevelActivity(this.englishLevelResultLauncher, currentEnglishLevel);
    }

    @Override // com.lolaspeak.lolaspeak.modules.settings.activity.SettingsActivityInput
    public void displayLanguagesScreen(LanguagesScreenType screenType) {
        Intrinsics.checkNotNullParameter(screenType, "screenType");
        SettingsRouterInput settingsRouterInput = this.router;
        if (settingsRouterInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("router");
            settingsRouterInput = null;
        }
        settingsRouterInput.openLanguagesScreen(screenType);
    }

    @Override // com.lolaspeak.lolaspeak.modules.settings.activity.SettingsActivityInput
    public void displayChangeLanguageScreen() {
        SettingsRouterInput settingsRouterInput = this.router;
        if (settingsRouterInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("router");
            settingsRouterInput = null;
        }
        settingsRouterInput.openChangeLanguageScreen();
    }

    @Override // com.lolaspeak.lolaspeak.modules.settings.activity.SettingsActivityInput
    public void displayJourneySettingsActivity() {
        SettingsRouterInput settingsRouterInput = this.router;
        if (settingsRouterInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("router");
            settingsRouterInput = null;
        }
        settingsRouterInput.openJourneySettingsActivity(this.journeySettingsResultLauncher);
    }

    @Override // com.lolaspeak.lolaspeak.modules.settings.activity.SettingsActivityInput
    public void displayMenu(List<? extends SettingsItem> data) {
        Intrinsics.checkNotNullParameter(data, "data");
        String packageName = getPackageName();
        Intrinsics.checkNotNullExpressionValue(packageName, "getPackageName(...)");
        this.adapter = new SettingsViewAdapter(data, packageName, this);
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(this);
        ActivitySettingsBinding activitySettingsBinding = this.binding;
        ActivitySettingsBinding activitySettingsBinding2 = null;
        if (activitySettingsBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activitySettingsBinding = null;
        }
        activitySettingsBinding.settingRecyclerView.setLayoutManager(linearLayoutManager);
        ActivitySettingsBinding activitySettingsBinding3 = this.binding;
        if (activitySettingsBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            activitySettingsBinding2 = activitySettingsBinding3;
        }
        activitySettingsBinding2.settingRecyclerView.setAdapter(this.adapter);
    }

    @Override // com.lolaspeak.lolaspeak.modules.settings.activity.SettingsActivityInput
    public void requestNotification() {
        if (Build.VERSION.SDK_INT >= 33) {
            NotificationHelper.INSTANCE.requestPermission(this, true, new Function1() { // from class: com.lolaspeak.lolaspeak.modules.settings.activity.SettingsActivity$$ExternalSyntheticLambda6
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    Unit requestNotification$lambda$0;
                    requestNotification$lambda$0 = SettingsActivity.requestNotification$lambda$0(SettingsActivity.this, ((Boolean) obj).booleanValue());
                    return requestNotification$lambda$0;
                }
            });
            return;
        }
        if (NotificationManagerCompat.from(this).areNotificationsEnabled()) {
            onNotificationsPermissionResult(true);
            return;
        }
        SettingsRouterInput settingsRouterInput = this.router;
        if (settingsRouterInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("router");
            settingsRouterInput = null;
        }
        settingsRouterInput.openSettings(this.settingsResultLauncher);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit requestNotification$lambda$0(SettingsActivity settingsActivity, boolean z) {
        settingsActivity.onNotificationsPermissionResult(z);
        return Unit.INSTANCE;
    }

    private final void onNotificationsPermissionResult(boolean granted) {
        if (granted) {
            SettingsActivity settingsActivity = this;
            NotificationHelper.INSTANCE.createNotificationChannel(settingsActivity, BuildConfig.NOTIFICATION_CHANNEL_ID, "Lola Speak");
            ScheduledNotificationHelper.INSTANCE.scheduleDailyNotifications(settingsActivity);
            ScheduledNotificationHelper.INSTANCE.enableBootReceiver(settingsActivity);
        }
        SettingsInteractorInput settingsInteractorInput = this.interactor;
        if (settingsInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            settingsInteractorInput = null;
        }
        settingsInteractorInput.notificationPermissionCompleted(granted);
    }

    @Override // com.lolaspeak.lolaspeak.modules.settings.adapter.SettingsViewAdapter.Listener
    public void onFamilyPlanButtonClicked() {
        SettingsInteractorInput settingsInteractorInput = this.interactor;
        if (settingsInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            settingsInteractorInput = null;
        }
        settingsInteractorInput.requestFamilyPlanListScreen();
    }

    @Override // com.lolaspeak.lolaspeak.modules.settings.adapter.SettingsViewAdapter.Listener
    public void onFamilyPlanToggleButtonClicked() {
        SettingsInteractorInput settingsInteractorInput = this.interactor;
        if (settingsInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            settingsInteractorInput = null;
        }
        settingsInteractorInput.requestFamilyPlanPaywall();
    }

    @Override // com.lolaspeak.lolaspeak.modules.settings.adapter.SettingsViewAdapter.Listener
    public void onGiveAGiftButtonClicked() {
        SettingsInteractorInput settingsInteractorInput = this.interactor;
        if (settingsInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            settingsInteractorInput = null;
        }
        settingsInteractorInput.requestGiftPurchaseScreen();
    }

    @Override // com.lolaspeak.lolaspeak.modules.settings.adapter.SettingsViewAdapter.Listener
    public void onPurchasedGiftsButtonClicked() {
        SettingsInteractorInput settingsInteractorInput = this.interactor;
        if (settingsInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            settingsInteractorInput = null;
        }
        settingsInteractorInput.requestGiftPurchaseList();
    }

    @Override // com.lolaspeak.lolaspeak.modules.settings.adapter.SettingsViewAdapter.Listener
    public void onGiftActivationButtonClicked() {
        SettingsInteractorInput settingsInteractorInput = this.interactor;
        if (settingsInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            settingsInteractorInput = null;
        }
        settingsInteractorInput.requestGiftActivationScreen();
    }

    @Override // com.lolaspeak.lolaspeak.modules.settings.activity.SettingsActivityInput
    public void disableNotification() {
        ScheduledNotificationHelper.INSTANCE.cancelDailyNotifications(this);
    }

    @Override // com.lolaspeak.lolaspeak.modules.settings.adapter.SettingsViewAdapter.Listener
    public void onChangeDifficultyButtonClicked() {
        SettingsInteractorInput settingsInteractorInput = this.interactor;
        if (settingsInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            settingsInteractorInput = null;
        }
        settingsInteractorInput.requestEnglishLevelActivity();
    }

    @Override // com.lolaspeak.lolaspeak.modules.settings.adapter.SettingsViewAdapter.Listener
    public void onChangeLanguageButtonClicked() {
        SettingsInteractorInput settingsInteractorInput = this.interactor;
        if (settingsInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            settingsInteractorInput = null;
        }
        settingsInteractorInput.requestChangeLanguageDialog();
    }

    @Override // com.lolaspeak.lolaspeak.modules.settings.adapter.SettingsViewAdapter.Listener
    public void onJourneySettingsButtonClicked() {
        SettingsInteractorInput settingsInteractorInput = this.interactor;
        if (settingsInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            settingsInteractorInput = null;
        }
        settingsInteractorInput.requestJourneySettingsActivity();
    }

    @Override // com.lolaspeak.lolaspeak.modules.settings.adapter.SettingsViewAdapter.Listener
    public void onAddWidgetButtonClicked() {
        SettingsInteractorInput settingsInteractorInput = this.interactor;
        if (settingsInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            settingsInteractorInput = null;
        }
        settingsInteractorInput.requestDailyWordsWidgetModal();
    }

    @Override // com.lolaspeak.lolaspeak.modules.settings.adapter.SettingsViewAdapter.Listener
    public void onLeaveReviewButtonClicked() {
        ContextExtKt.openGooglePlayAppDetails(this);
    }

    @Override // com.lolaspeak.lolaspeak.modules.settings.adapter.SettingsViewAdapter.Listener
    public void onFaqButtonClicked() {
        SettingsInteractorInput settingsInteractorInput = this.interactor;
        if (settingsInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            settingsInteractorInput = null;
        }
        settingsInteractorInput.requestFaqList();
    }

    @Override // com.lolaspeak.lolaspeak.modules.settings.adapter.SettingsViewAdapter.Listener
    public void onTermsButtonClicked() {
        startActivity(new Intent("android.intent.action.VIEW", Uri.parse(BuildConfig.TERMS_LINK)));
    }

    @Override // com.lolaspeak.lolaspeak.modules.settings.adapter.SettingsViewAdapter.Listener
    public void onCancelSubscriptionButtonClicked() {
        SettingsInteractorInput settingsInteractorInput = this.interactor;
        if (settingsInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            settingsInteractorInput = null;
        }
        settingsInteractorInput.cancelSubscription();
    }

    @Override // com.lolaspeak.lolaspeak.modules.settings.adapter.SettingsViewAdapter.Listener
    public void onDeleteAccountButtonClicked() {
        showDeleteAccountAlert();
    }

    private final void showDeleteAccountAlert() {
        SettingsActivity settingsActivity = this;
        AlertDialog.Builder negativeButton = new AlertDialog.Builder(settingsActivity, R.style.Dialog).setTitle(R.string.screen_setting_delete_account).setMessage(R.string.screen_setting_delete_account_alert_message).setCancelable(false).setPositiveButton(R.string.common_confirm, new DialogInterface.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.settings.activity.SettingsActivity$$ExternalSyntheticLambda0
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                SettingsActivity.showDeleteAccountAlert$lambda$0(dialogInterface, i);
            }
        }).setNegativeButton(R.string.common_cancel, new DialogInterface.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.settings.activity.SettingsActivity$$ExternalSyntheticLambda7
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                SettingsActivity.showDeleteAccountAlert$lambda$1(dialogInterface, i);
            }
        });
        DeleteAccountDialogFieldBinding inflate = DeleteAccountDialogFieldBinding.inflate(LayoutInflater.from(settingsActivity), null, false);
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        negativeButton.setView(inflate.getRoot());
        final AlertDialog create = negativeButton.create();
        Intrinsics.checkNotNullExpressionValue(create, "create(...)");
        final Function0 function0 = new Function0() { // from class: com.lolaspeak.lolaspeak.modules.settings.activity.SettingsActivity$$ExternalSyntheticLambda8
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Unit showDeleteAccountAlert$lambda$2;
                showDeleteAccountAlert$lambda$2 = SettingsActivity.showDeleteAccountAlert$lambda$2(AlertDialog.this, this);
                return showDeleteAccountAlert$lambda$2;
            }
        };
        final Function1 function1 = new Function1() { // from class: com.lolaspeak.lolaspeak.modules.settings.activity.SettingsActivity$$ExternalSyntheticLambda9
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                boolean showDeleteAccountAlert$lambda$3;
                showDeleteAccountAlert$lambda$3 = SettingsActivity.showDeleteAccountAlert$lambda$3((String) obj);
                return Boolean.valueOf(showDeleteAccountAlert$lambda$3);
            }
        };
        create.show();
        create.getButton(-1).setEnabled(false);
        create.getButton(-1).setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.settings.activity.SettingsActivity$$ExternalSyntheticLambda10
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                Function0.this.invoke();
            }
        });
        EditText editText = inflate.deleteAccountTextInputLayout.getEditText();
        if (editText != null) {
            editText.requestFocus();
        }
        EditText editText2 = inflate.deleteAccountTextInputLayout.getEditText();
        if (editText2 != null) {
            editText2.addTextChangedListener(new TextWatcher() { // from class: com.lolaspeak.lolaspeak.modules.settings.activity.SettingsActivity$showDeleteAccountAlert$lambda$5$$inlined$doOnTextChanged$1
                @Override // android.text.TextWatcher
                public void afterTextChanged(Editable s) {
                }

                @Override // android.text.TextWatcher
                public void beforeTextChanged(CharSequence text, int start, int count, int after) {
                }

                @Override // android.text.TextWatcher
                public void onTextChanged(CharSequence text, int start, int before, int count) {
                    AlertDialog.this.getButton(-1).setEnabled(((Boolean) function1.invoke(String.valueOf(text))).booleanValue());
                }
            });
        }
        EditText editText3 = inflate.deleteAccountTextInputLayout.getEditText();
        if (editText3 != null) {
            editText3.setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: com.lolaspeak.lolaspeak.modules.settings.activity.SettingsActivity$$ExternalSyntheticLambda11
                @Override // android.widget.TextView.OnEditorActionListener
                public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
                    boolean showDeleteAccountAlert$lambda$5$1;
                    showDeleteAccountAlert$lambda$5$1 = SettingsActivity.showDeleteAccountAlert$lambda$5$1(Function1.this, function0, textView, i, keyEvent);
                    return showDeleteAccountAlert$lambda$5$1;
                }
            });
        }
        Window window = create.getWindow();
        if (window != null) {
            window.clearFlags(131080);
        }
        if (window != null) {
            window.setSoftInputMode(5);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit showDeleteAccountAlert$lambda$2(AlertDialog alertDialog, SettingsActivity settingsActivity) {
        alertDialog.dismiss();
        SettingsInteractorInput settingsInteractorInput = settingsActivity.interactor;
        if (settingsInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            settingsInteractorInput = null;
        }
        settingsInteractorInput.deleteAccount();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean showDeleteAccountAlert$lambda$3(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        String lowerCase = text.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        return Intrinsics.areEqual(StringsKt.trim((CharSequence) lowerCase).toString(), "delete account");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean showDeleteAccountAlert$lambda$5$1(Function1 function1, Function0 function0, TextView textView, int i, KeyEvent keyEvent) {
        if (i != 6) {
            return false;
        }
        if (!((Boolean) function1.invoke(textView.getText().toString())).booleanValue()) {
            return true;
        }
        function0.invoke();
        return true;
    }

    @Override // com.lolaspeak.lolaspeak.modules.settings.adapter.SettingsViewAdapter.Listener
    public void onIssueButtonClicked() {
        SettingsInteractorInput settingsInteractorInput = this.interactor;
        if (settingsInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            settingsInteractorInput = null;
        }
        settingsInteractorInput.requestIssueReportModal();
    }

    @Override // com.lolaspeak.lolaspeak.modules.settings.adapter.SettingsViewAdapter.Listener
    public void onInviteFriendButtonClicked() {
        SettingsInteractorInput settingsInteractorInput = this.interactor;
        if (settingsInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            settingsInteractorInput = null;
        }
        settingsInteractorInput.requestSharePopup();
    }

    @Override // com.lolaspeak.lolaspeak.modules.settings.activity.SettingsActivityInput
    public void displaySharePopup() {
        Intent intent = new Intent();
        intent.setAction("android.intent.action.SEND");
        intent.putExtra("android.intent.extra.TEXT", "https://lolaspeak.onelink.me/lJ2C/friend");
        intent.putExtra("android.intent.extra.SUBJECT", getString(R.string.screen_practice_my_records_settings_invite_message));
        intent.setType("text/plain");
        startActivity(Intent.createChooser(intent, null));
    }

    @Override // com.lolaspeak.lolaspeak.modules.settings.activity.SettingsActivityInput
    public void close() {
        SettingsRouterInput settingsRouterInput = this.router;
        if (settingsRouterInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("router");
            settingsRouterInput = null;
        }
        settingsRouterInput.close();
    }

    @Override // com.lolaspeak.lolaspeak.modules.settings.activity.SettingsActivityInput
    public void displayIssueReportModal() {
        SettingsRouterInput settingsRouterInput = this.router;
        if (settingsRouterInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("router");
            settingsRouterInput = null;
        }
        settingsRouterInput.openIssueReportModal();
    }

    @Override // com.lolaspeak.lolaspeak.modules.settings.activity.SettingsActivityInput
    public void displayCancelSubscription() {
        SettingsRouterInput settingsRouterInput = this.router;
        if (settingsRouterInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("router");
            settingsRouterInput = null;
        }
        settingsRouterInput.openCancelSubscriptionActivity();
    }

    @Override // com.lolaspeak.lolaspeak.modules.settings.activity.SettingsActivityInput
    public void displayFaqList() {
        SettingsRouterInput settingsRouterInput = this.router;
        if (settingsRouterInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("router");
            settingsRouterInput = null;
        }
        settingsRouterInput.openFaqList();
    }

    @Override // com.lolaspeak.lolaspeak.modules.settings.activity.SettingsActivityInput
    public void displayDailyWordsWidgetModal() {
        SettingsRouterInput settingsRouterInput = this.router;
        if (settingsRouterInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("router");
            settingsRouterInput = null;
        }
        settingsRouterInput.openDailyWordsWidgetModal();
    }

    @Override // com.lolaspeak.lolaspeak.modules.settings.activity.SettingsActivityInput
    public void displayGiftPurchaseScreen() {
        SettingsRouterInput settingsRouterInput = this.router;
        if (settingsRouterInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("router");
            settingsRouterInput = null;
        }
        settingsRouterInput.openGiftPurchaseScreen(this.giveAGiftResultLauncher);
    }

    @Override // com.lolaspeak.lolaspeak.modules.settings.activity.SettingsActivityInput
    public void displayGiftPurchaseList() {
        SettingsRouterInput settingsRouterInput = this.router;
        if (settingsRouterInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("router");
            settingsRouterInput = null;
        }
        settingsRouterInput.openGiftPurchaseList();
    }

    @Override // com.lolaspeak.lolaspeak.modules.settings.activity.SettingsActivityInput
    public void displayGiftActivationScreen() {
        SettingsRouterInput settingsRouterInput = this.router;
        if (settingsRouterInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("router");
            settingsRouterInput = null;
        }
        settingsRouterInput.openGiftActivationScreen();
    }

    @Override // com.lolaspeak.lolaspeak.modules.settings.activity.SettingsActivityInput
    public void displayFamilyPlanListScreen() {
        SettingsRouterInput settingsRouterInput = this.router;
        if (settingsRouterInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("router");
            settingsRouterInput = null;
        }
        settingsRouterInput.openFamilyPlanListScreen();
    }

    @Override // com.lolaspeak.lolaspeak.modules.settings.activity.SettingsActivityInput
    public void displayPaywall() {
        SettingsRouterInput settingsRouterInput = this.router;
        if (settingsRouterInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("router");
            settingsRouterInput = null;
        }
        settingsRouterInput.openPaywall(this.paywallResultLauncher);
    }

    @Override // com.lolaspeak.lolaspeak.modules.settings.activity.SettingsActivityInput
    public void displayWinbackOffer() {
        SettingsRouterInput settingsRouterInput = this.router;
        if (settingsRouterInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("router");
            settingsRouterInput = null;
        }
        settingsRouterInput.openWinbackOffer(this.paywallResultLauncher);
    }

    @Override // com.lolaspeak.lolaspeak.modules.settings.adapter.SettingsViewAdapter.Listener
    public void onAuthorizeButtonClicked(String email, String packageName) {
        Intrinsics.checkNotNullParameter(email, "email");
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        SettingsInteractorInput settingsInteractorInput = this.interactor;
        if (settingsInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            settingsInteractorInput = null;
        }
        settingsInteractorInput.requestAuthorization(email, packageName);
    }

    @Override // com.lolaspeak.lolaspeak.modules.settings.adapter.SettingsViewAdapter.Listener
    public void onLogoutButtonClicked() {
        SettingsInteractorInput settingsInteractorInput = this.interactor;
        if (settingsInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            settingsInteractorInput = null;
        }
        settingsInteractorInput.requestLogout();
    }

    @Override // com.lolaspeak.lolaspeak.modules.settings.adapter.SettingsViewAdapter.Listener
    public void onNotificationToggleChanged(boolean value) {
        SettingsInteractorInput settingsInteractorInput = this.interactor;
        if (settingsInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            settingsInteractorInput = null;
        }
        settingsInteractorInput.requestNotificationStateChanged(value);
    }

    @Override // com.lolaspeak.lolaspeak.modules.settings.adapter.SettingsViewAdapter.Listener
    public void onNotificationTimeChanged(DailyNotificationTime time) {
        Intrinsics.checkNotNullParameter(time, "time");
        SettingsInteractorInput settingsInteractorInput = this.interactor;
        if (settingsInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            settingsInteractorInput = null;
        }
        settingsInteractorInput.requestNotificationTimeChanged(time);
    }

    @Override // com.lolaspeak.lolaspeak.modules.settings.adapter.SettingsViewAdapter.Listener
    public void onVersionClicked(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        Object systemService = getSystemService("clipboard");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.content.ClipboardManager");
        ((ClipboardManager) systemService).setPrimaryClip(ClipData.newPlainText("Application info", text));
        if (Build.VERSION.SDK_INT <= 32) {
            Toast.makeText(this, R.string.common_copied_to_clipboard, 0).show();
        }
    }
}
