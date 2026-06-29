package com.lolaspeak.lolaspeak.modules.firstlaunch.activity;

import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.TextView;
import androidx.activity.OnBackPressedCallback;
import androidx.activity.result.ActivityResult;
import androidx.activity.result.ActivityResultCallback;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.graphics.Insets;
import androidx.core.view.OnApplyWindowInsetsListener;
import androidx.core.view.ViewCompat;
import androidx.core.view.ViewGroupKt;
import androidx.core.view.WindowInsetsCompat;
import androidx.localbroadcastmanager.content.LocalBroadcastManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import com.lolaspeak.lolaspeak.BuildConfig;
import com.lolaspeak.lolaspeak.R;
import com.lolaspeak.lolaspeak.components.LocalizedActivity;
import com.lolaspeak.lolaspeak.components.SegmentedProgressBar;
import com.lolaspeak.lolaspeak.databinding.ActivityFirstLaunchBinding;
import com.lolaspeak.lolaspeak.extensions.ViewExtKt;
import com.lolaspeak.lolaspeak.helpers.BackgroundFactory;
import com.lolaspeak.lolaspeak.helpers.InAppReviewHelper;
import com.lolaspeak.lolaspeak.helpers.UIHelper;
import com.lolaspeak.lolaspeak.modules.englishlevel.activity.EnglishLevelActivity;
import com.lolaspeak.lolaspeak.modules.firstlaunch.FirstLaunchConfigurator;
import com.lolaspeak.lolaspeak.modules.firstlaunch.adapter.FirstLaunchPageAdapter;
import com.lolaspeak.lolaspeak.modules.firstlaunch.adapter.viewholders.FirstLaunchGoodCompanyViewHolder;
import com.lolaspeak.lolaspeak.modules.firstlaunch.adapter.viewholders.FirstLaunchGoodHandsViewHolder;
import com.lolaspeak.lolaspeak.modules.firstlaunch.adapter.viewholders.FirstLaunchNameViewHolder;
import com.lolaspeak.lolaspeak.modules.firstlaunch.adapter.viewholders.FirstLaunchPersonalizationViewHolder;
import com.lolaspeak.lolaspeak.modules.firstlaunch.adapter.viewholders.FirstLaunchSummaryViewHolder;
import com.lolaspeak.lolaspeak.modules.firstlaunch.adapter.viewholders.FirstLaunchWelcomeAboardViewHolder;
import com.lolaspeak.lolaspeak.modules.firstlaunch.interactor.FirstLaunchInteractorInput;
import com.lolaspeak.lolaspeak.modules.firstlaunch.model.EnglishLevel;
import com.lolaspeak.lolaspeak.modules.firstlaunch.model.FirstLaunchPageItem;
import com.lolaspeak.lolaspeak.modules.firstlaunch.model.FirstLaunchPageType;
import com.lolaspeak.lolaspeak.modules.firstlaunch.model.FirstLaunchSummaryListItem;
import com.lolaspeak.lolaspeak.modules.firstlaunch.model.PracticeGoal;
import com.lolaspeak.lolaspeak.modules.firstlaunch.router.FirstLaunchRouterInput;
import com.lolaspeak.lolaspeak.modules.languagetest.activity.LanguageTestActivity;
import com.lolaspeak.lolaspeak.modules.tips.activity.TipsActivity;
import com.lolaspeak.lolaspeak.networking.DownloadImageTask;
import com.lolaspeak.lolaspeak.networking.model.firstlaunch.Topic;
import com.lolaspeak.lolaspeak.networking.model.tips.TipData;
import com.lolaspeak.lolaspeak.notifications.NotificationHelper;
import com.lolaspeak.lolaspeak.notifications.ScheduledNotificationHelper;
import io.sentry.protocol.User;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: FirstLaunchActivity.kt */
@Metadata(d1 = {"\u0000\u0096\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0012\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013H\u0014J\b\u0010\u0014\u001a\u00020\u0011H\u0002J\b\u0010\u0015\u001a\u00020\u0011H\u0002J\u0016\u0010\u0016\u001a\u00020\u00112\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bJ\u0016\u0010\u0017\u001a\u00020\u00112\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u001a0\u0019H\u0016J\u0010\u0010\u001b\u001a\u00020\u00112\u0006\u0010\u001c\u001a\u00020\u001dH\u0016J\u0010\u0010\u001e\u001a\u00020\u00112\u0006\u0010\u001c\u001a\u00020\u001dH\u0002J\b\u0010\u001f\u001a\u00020\u0011H\u0016J\b\u0010 \u001a\u00020\u0011H\u0016J\u001e\u0010!\u001a\u00020\u00112\u0006\u0010\"\u001a\u00020\u001d2\f\u0010#\u001a\b\u0012\u0004\u0012\u00020$0\u0019H\u0016J\u0010\u0010%\u001a\u00020\u00112\u0006\u0010\"\u001a\u00020\u001dH\u0016J\u0018\u0010&\u001a\u00020\u00112\u0006\u0010\"\u001a\u00020\u001d2\u0006\u0010'\u001a\u00020(H\u0016J\u0010\u0010)\u001a\u00020\u00112\u0006\u0010\"\u001a\u00020\u001dH\u0016J\u0010\u0010*\u001a\u00020\u00112\u0006\u0010\"\u001a\u00020\u001dH\u0016J\u0010\u0010+\u001a\u00020\u00112\u0006\u0010\"\u001a\u00020\u001dH\u0016J\u0010\u0010,\u001a\u00020\u00112\u0006\u0010\"\u001a\u00020\u001dH\u0016J\u0010\u0010-\u001a\u00020\u00112\u0006\u0010\"\u001a\u00020\u001dH\u0016Jp\u0010.\u001a\u00020\u00112\u0006\u0010\"\u001a\u00020\u001d2\u0006\u0010/\u001a\u00020(2\u0006\u00100\u001a\u0002012\u0006\u00102\u001a\u0002032\u0006\u00104\u001a\u00020(2\u0006\u00105\u001a\u00020(2\f\u00106\u001a\b\u0012\u0004\u0012\u0002070\u00192\f\u00108\u001a\b\u0012\u0004\u0012\u0002070\u00192\f\u00109\u001a\b\u0012\u0004\u0012\u0002070\u00192\f\u0010:\u001a\b\u0012\u0004\u0012\u0002070\u0019H\u0016J\u0012\u0010;\u001a\u0004\u0018\u00010<2\u0006\u0010\"\u001a\u00020\u001dH\u0002J\u0010\u0010=\u001a\u00020\u00112\u0006\u0010>\u001a\u00020?H\u0016J\u0010\u0010@\u001a\u00020\u00112\u0006\u0010A\u001a\u00020?H\u0016J\u0010\u0010B\u001a\u00020\u00112\u0006\u0010C\u001a\u00020?H\u0016J\u0010\u0010D\u001a\u00020\u00112\u0006\u0010C\u001a\u00020?H\u0016J\u0016\u0010E\u001a\u00020\u00112\f\u0010F\u001a\b\u0012\u0004\u0012\u00020G0\u0019H\u0016J\u0010\u0010H\u001a\u00020\u00112\u0006\u0010I\u001a\u00020?H\u0016J9\u0010J\u001a\u00020\u00112\u0006\u00102\u001a\u0002032\u0006\u0010K\u001a\u00020L2\b\u0010M\u001a\u0004\u0018\u00010(2\b\u0010N\u001a\u0004\u0018\u00010\u001d2\u0006\u0010O\u001a\u00020(H\u0016¢\u0006\u0002\u0010PJ\u0018\u0010Q\u001a\u00020\u00112\u0006\u0010\"\u001a\u00020\u001d2\u0006\u0010C\u001a\u00020?H\u0016J\u0010\u0010R\u001a\u00020\u00112\u0006\u00100\u001a\u000201H\u0016R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082.¢\u0006\u0002\n\u0000R\u001c\u0010\u000b\u001a\u0010\u0012\f\u0012\n \u000e*\u0004\u0018\u00010\r0\r0\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\u000f\u001a\u0010\u0012\f\u0012\n \u000e*\u0004\u0018\u00010\r0\r0\fX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006S"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/firstlaunch/activity/FirstLaunchActivity;", "Lcom/lolaspeak/lolaspeak/components/LocalizedActivity;", "Lcom/lolaspeak/lolaspeak/modules/firstlaunch/activity/FirstLaunchActivityInput;", "<init>", "()V", "interactor", "Lcom/lolaspeak/lolaspeak/modules/firstlaunch/interactor/FirstLaunchInteractorInput;", "router", "Lcom/lolaspeak/lolaspeak/modules/firstlaunch/router/FirstLaunchRouterInput;", "binding", "Lcom/lolaspeak/lolaspeak/databinding/ActivityFirstLaunchBinding;", "tipsResultLauncher", "Landroidx/activity/result/ActivityResultLauncher;", "Landroid/content/Intent;", "kotlin.jvm.PlatformType", "languageTestResultLauncher", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "configureView", "setupBackPressedHandler", "configure", "displayPager", "pages", "", "Lcom/lolaspeak/lolaspeak/modules/firstlaunch/model/FirstLaunchPageItem;", "displayScreen", "step", "", "updateTopProgress", "requestNotification", "displayHowDidYouFindStep", "displayPersonalizingStep", "position", "topics", "Lcom/lolaspeak/lolaspeak/networking/model/firstlaunch/Topic;", "displayNameStep", "displayWelcomeAboardHeader", "name", "", "displayWelcomeVideoPlay", "displayWelcomeVideoPause", "displayGoodHandsStep", "displayGoodHandsVideoPause", "displayGoodCompanyStep", "displaySummaryStep", "username", "englishLevel", "Lcom/lolaspeak/lolaspeak/modules/firstlaunch/model/EnglishLevel;", "practiceGoal", "Lcom/lolaspeak/lolaspeak/modules/firstlaunch/model/PracticeGoal;", "currentLanguage", "currentLanguageName", "struggleItems", "Lcom/lolaspeak/lolaspeak/modules/firstlaunch/model/FirstLaunchSummaryListItem;", "whysItems", "topicItems", "howsItems", "getViewHolder", "Lcom/lolaspeak/lolaspeak/modules/firstlaunch/adapter/FirstLaunchPageAdapter$FirstLaunchPageViewHolder;", "displayContinueButtonAsStart", "showStartText", "", "displayContinueButtonEnabled", "enabled", "displaySkipButtonVisible", "visible", "displayBackButtonVisible", "displayTips", "tips", "Lcom/lolaspeak/lolaspeak/networking/model/tips/TipData;", "displayLanguageTest", "showExtendedTest", "displayEstimatedResults", "engagementRate", "", "ageTitle", "howId", "userLevel", "(Lcom/lolaspeak/lolaspeak/modules/firstlaunch/model/PracticeGoal;FLjava/lang/String;Ljava/lang/Integer;Ljava/lang/String;)V", "displayKeyboardStateChanged", "displayEnglishLevelChangedBroadcast", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class FirstLaunchActivity extends LocalizedActivity implements FirstLaunchActivityInput {
    private ActivityFirstLaunchBinding binding;
    private FirstLaunchInteractorInput interactor;
    private final ActivityResultLauncher<Intent> languageTestResultLauncher;
    private FirstLaunchRouterInput router;
    private final ActivityResultLauncher<Intent> tipsResultLauncher;

    public FirstLaunchActivity() {
        ActivityResultLauncher<Intent> registerForActivityResult = registerForActivityResult(new ActivityResultContracts.StartActivityForResult(), new ActivityResultCallback() { // from class: com.lolaspeak.lolaspeak.modules.firstlaunch.activity.FirstLaunchActivity$$ExternalSyntheticLambda2
            @Override // androidx.activity.result.ActivityResultCallback
            public final void onActivityResult(Object obj) {
                FirstLaunchActivity.tipsResultLauncher$lambda$0(FirstLaunchActivity.this, (ActivityResult) obj);
            }
        });
        Intrinsics.checkNotNullExpressionValue(registerForActivityResult, "registerForActivityResult(...)");
        this.tipsResultLauncher = registerForActivityResult;
        ActivityResultLauncher<Intent> registerForActivityResult2 = registerForActivityResult(new ActivityResultContracts.StartActivityForResult(), new ActivityResultCallback() { // from class: com.lolaspeak.lolaspeak.modules.firstlaunch.activity.FirstLaunchActivity$$ExternalSyntheticLambda3
            @Override // androidx.activity.result.ActivityResultCallback
            public final void onActivityResult(Object obj) {
                FirstLaunchActivity.languageTestResultLauncher$lambda$0(FirstLaunchActivity.this, (ActivityResult) obj);
            }
        });
        Intrinsics.checkNotNullExpressionValue(registerForActivityResult2, "registerForActivityResult(...)");
        this.languageTestResultLauncher = registerForActivityResult2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void tipsResultLauncher$lambda$0(FirstLaunchActivity firstLaunchActivity, ActivityResult activityResult) {
        int i = 0;
        if (activityResult.getResultCode() == -1 && activityResult.getData() != null) {
            Intent data = activityResult.getData();
            Intrinsics.checkNotNull(data);
            i = data.getIntExtra(TipsActivity.FINISHED_TIPS_COUNT_EXTRA, 0);
        }
        FirstLaunchInteractorInput firstLaunchInteractorInput = firstLaunchActivity.interactor;
        if (firstLaunchInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            firstLaunchInteractorInput = null;
        }
        firstLaunchInteractorInput.struggleTipsCompleted(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void languageTestResultLauncher$lambda$0(FirstLaunchActivity firstLaunchActivity, ActivityResult activityResult) {
        FirstLaunchInteractorInput firstLaunchInteractorInput = null;
        if (activityResult.getResultCode() == -1 && activityResult.getData() != null) {
            Intent data = activityResult.getData();
            Intrinsics.checkNotNull(data);
            boolean booleanExtra = data.getBooleanExtra(LanguageTestActivity.VOCABULARY_TEST_COMPLETED_EXTRA, false);
            FirstLaunchInteractorInput firstLaunchInteractorInput2 = firstLaunchActivity.interactor;
            if (firstLaunchInteractorInput2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("interactor");
            } else {
                firstLaunchInteractorInput = firstLaunchInteractorInput2;
            }
            firstLaunchInteractorInput.vocabularyTestCompleted(booleanExtra);
            return;
        }
        FirstLaunchInteractorInput firstLaunchInteractorInput3 = firstLaunchActivity.interactor;
        if (firstLaunchInteractorInput3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
        } else {
            firstLaunchInteractorInput = firstLaunchInteractorInput3;
        }
        firstLaunchInteractorInput.vocabularyTestCompleted(false);
    }

    @Override // com.lolaspeak.lolaspeak.components.LocalizedActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ActivityFirstLaunchBinding inflate = ActivityFirstLaunchBinding.inflate(getLayoutInflater());
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        this.binding = inflate;
        FirstLaunchInteractorInput firstLaunchInteractorInput = null;
        if (inflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            inflate = null;
        }
        setContentView(inflate.getRoot());
        configureView();
        FirstLaunchConfigurator.INSTANCE.configure(this);
        FirstLaunchInteractorInput firstLaunchInteractorInput2 = this.interactor;
        if (firstLaunchInteractorInput2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
        } else {
            firstLaunchInteractorInput = firstLaunchInteractorInput2;
        }
        firstLaunchInteractorInput.initialize();
    }

    private final void configureView() {
        final ActivityFirstLaunchBinding activityFirstLaunchBinding = this.binding;
        if (activityFirstLaunchBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityFirstLaunchBinding = null;
        }
        activityFirstLaunchBinding.framesContainer.setOffscreenPageLimit(1);
        activityFirstLaunchBinding.framesContainer.setUserInputEnabled(false);
        activityFirstLaunchBinding.framesContainer.registerOnPageChangeCallback(new ViewPager2.OnPageChangeCallback() { // from class: com.lolaspeak.lolaspeak.modules.firstlaunch.activity.FirstLaunchActivity$configureView$1$1
            @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
            public void onPageSelected(int position) {
                FirstLaunchInteractorInput firstLaunchInteractorInput;
                super.onPageSelected(position);
                firstLaunchInteractorInput = FirstLaunchActivity.this.interactor;
                if (firstLaunchInteractorInput == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("interactor");
                    firstLaunchInteractorInput = null;
                }
                firstLaunchInteractorInput.onPageSelected(position);
            }
        });
        FirstLaunchActivity firstLaunchActivity = this;
        activityFirstLaunchBinding.continueButton.setBackground(BackgroundFactory.primaryButton$default(BackgroundFactory.INSTANCE, firstLaunchActivity, 0.0f, 0.0f, 6, null));
        activityFirstLaunchBinding.continueButton.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.firstlaunch.activity.FirstLaunchActivity$$ExternalSyntheticLambda10
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                FirstLaunchActivity.configureView$lambda$0$0(ActivityFirstLaunchBinding.this, this, view);
            }
        });
        activityFirstLaunchBinding.skipTextView.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.firstlaunch.activity.FirstLaunchActivity$$ExternalSyntheticLambda11
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                FirstLaunchActivity.configureView$lambda$0$1(ActivityFirstLaunchBinding.this, this, view);
            }
        });
        activityFirstLaunchBinding.prevButton.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.firstlaunch.activity.FirstLaunchActivity$$ExternalSyntheticLambda12
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                FirstLaunchActivity.configureView$lambda$0$2(ActivityFirstLaunchBinding.this, this, view);
            }
        });
        Drawable segmentedProgressNormal$default = BackgroundFactory.segmentedProgressNormal$default(BackgroundFactory.INSTANCE, firstLaunchActivity, 0.0f, 0.0f, 6, null);
        Drawable segmentedProgressCurrent$default = BackgroundFactory.segmentedProgressCurrent$default(BackgroundFactory.INSTANCE, firstLaunchActivity, 0.0f, 0.0f, 6, null);
        activityFirstLaunchBinding.progressBar.setNormalBackground(segmentedProgressNormal$default);
        activityFirstLaunchBinding.progressBar.setCurrentBackground(segmentedProgressCurrent$default);
        activityFirstLaunchBinding.progressBar.setPassedBackground(segmentedProgressCurrent$default);
        ViewCompat.setOnApplyWindowInsetsListener(getWindow().getDecorView(), new OnApplyWindowInsetsListener() { // from class: com.lolaspeak.lolaspeak.modules.firstlaunch.activity.FirstLaunchActivity$$ExternalSyntheticLambda13
            @Override // androidx.core.view.OnApplyWindowInsetsListener
            public final WindowInsetsCompat onApplyWindowInsets(View view, WindowInsetsCompat windowInsetsCompat) {
                WindowInsetsCompat configureView$lambda$1;
                configureView$lambda$1 = FirstLaunchActivity.configureView$lambda$1(FirstLaunchActivity.this, view, windowInsetsCompat);
                return configureView$lambda$1;
            }
        });
        setupBackPressedHandler();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void configureView$lambda$0$0(ActivityFirstLaunchBinding activityFirstLaunchBinding, FirstLaunchActivity firstLaunchActivity, View view) {
        Button continueButton = activityFirstLaunchBinding.continueButton;
        Intrinsics.checkNotNullExpressionValue(continueButton, "continueButton");
        ViewExtKt.hideKeyboard(continueButton);
        Button continueButton2 = activityFirstLaunchBinding.continueButton;
        Intrinsics.checkNotNullExpressionValue(continueButton2, "continueButton");
        ViewExtKt.performHapticFeedback(continueButton2);
        FirstLaunchInteractorInput firstLaunchInteractorInput = firstLaunchActivity.interactor;
        if (firstLaunchInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            firstLaunchInteractorInput = null;
        }
        firstLaunchInteractorInput.requestNextStep();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void configureView$lambda$0$1(ActivityFirstLaunchBinding activityFirstLaunchBinding, FirstLaunchActivity firstLaunchActivity, View view) {
        TextView skipTextView = activityFirstLaunchBinding.skipTextView;
        Intrinsics.checkNotNullExpressionValue(skipTextView, "skipTextView");
        ViewExtKt.hideKeyboard(skipTextView);
        TextView skipTextView2 = activityFirstLaunchBinding.skipTextView;
        Intrinsics.checkNotNullExpressionValue(skipTextView2, "skipTextView");
        ViewExtKt.performHapticFeedback(skipTextView2);
        FirstLaunchInteractorInput firstLaunchInteractorInput = firstLaunchActivity.interactor;
        if (firstLaunchInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            firstLaunchInteractorInput = null;
        }
        firstLaunchInteractorInput.requestSkipToNextStep();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void configureView$lambda$0$2(ActivityFirstLaunchBinding activityFirstLaunchBinding, FirstLaunchActivity firstLaunchActivity, View view) {
        ImageButton prevButton = activityFirstLaunchBinding.prevButton;
        Intrinsics.checkNotNullExpressionValue(prevButton, "prevButton");
        ViewExtKt.performHapticFeedback(prevButton);
        FirstLaunchInteractorInput firstLaunchInteractorInput = firstLaunchActivity.interactor;
        if (firstLaunchInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            firstLaunchInteractorInput = null;
        }
        firstLaunchInteractorInput.prevStep();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final WindowInsetsCompat configureView$lambda$1(FirstLaunchActivity firstLaunchActivity, View view, WindowInsetsCompat insets) {
        Intrinsics.checkNotNullParameter(view, "<unused var>");
        Intrinsics.checkNotNullParameter(insets, "insets");
        boolean isVisible = insets.isVisible(WindowInsetsCompat.Type.ime());
        int i = insets.getInsets(WindowInsetsCompat.Type.ime()).bottom;
        Insets insets2 = insets.getInsets(WindowInsetsCompat.Type.systemBars() | WindowInsetsCompat.Type.displayCutout());
        Intrinsics.checkNotNullExpressionValue(insets2, "getInsets(...)");
        ActivityFirstLaunchBinding activityFirstLaunchBinding = firstLaunchActivity.binding;
        FirstLaunchInteractorInput firstLaunchInteractorInput = null;
        if (activityFirstLaunchBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityFirstLaunchBinding = null;
        }
        if (isVisible) {
            int dip2px = UIHelper.dip2px(firstLaunchActivity, 10.0f);
            ConstraintLayout buttonsContainer = activityFirstLaunchBinding.buttonsContainer;
            Intrinsics.checkNotNullExpressionValue(buttonsContainer, "buttonsContainer");
            ConstraintLayout constraintLayout = buttonsContainer;
            constraintLayout.setPadding(constraintLayout.getPaddingLeft(), insets2.top, constraintLayout.getPaddingRight(), i + dip2px);
        } else {
            ConstraintLayout buttonsContainer2 = activityFirstLaunchBinding.buttonsContainer;
            Intrinsics.checkNotNullExpressionValue(buttonsContainer2, "buttonsContainer");
            ConstraintLayout constraintLayout2 = buttonsContainer2;
            constraintLayout2.setPadding(constraintLayout2.getPaddingLeft(), insets2.top, constraintLayout2.getPaddingRight(), insets2.bottom);
        }
        FirstLaunchInteractorInput firstLaunchInteractorInput2 = firstLaunchActivity.interactor;
        if (firstLaunchInteractorInput2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
        } else {
            firstLaunchInteractorInput = firstLaunchInteractorInput2;
        }
        firstLaunchInteractorInput.onKeyboardStateChanged(isVisible);
        return insets;
    }

    private final void setupBackPressedHandler() {
        getOnBackPressedDispatcher().addCallback(this, new OnBackPressedCallback() { // from class: com.lolaspeak.lolaspeak.modules.firstlaunch.activity.FirstLaunchActivity$setupBackPressedHandler$1
            {
                super(true);
            }

            @Override // androidx.activity.OnBackPressedCallback
            public void handleOnBackPressed() {
                FirstLaunchInteractorInput firstLaunchInteractorInput;
                firstLaunchInteractorInput = FirstLaunchActivity.this.interactor;
                if (firstLaunchInteractorInput == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("interactor");
                    firstLaunchInteractorInput = null;
                }
                firstLaunchInteractorInput.prevStep();
            }
        });
    }

    public final void configure(FirstLaunchInteractorInput interactor, FirstLaunchRouterInput router) {
        Intrinsics.checkNotNullParameter(interactor, "interactor");
        Intrinsics.checkNotNullParameter(router, "router");
        this.interactor = interactor;
        this.router = router;
    }

    @Override // com.lolaspeak.lolaspeak.modules.firstlaunch.activity.FirstLaunchActivityInput
    public void displayPager(List<FirstLaunchPageItem> pages) {
        Intrinsics.checkNotNullParameter(pages, "pages");
        FirstLaunchPageAdapter firstLaunchPageAdapter = new FirstLaunchPageAdapter(pages, new Function2() { // from class: com.lolaspeak.lolaspeak.modules.firstlaunch.activity.FirstLaunchActivity$$ExternalSyntheticLambda5
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                Unit displayPager$lambda$0;
                displayPager$lambda$0 = FirstLaunchActivity.displayPager$lambda$0(FirstLaunchActivity.this, (FirstLaunchPageType) obj, (List) obj2);
                return displayPager$lambda$0;
            }
        }, new Function2() { // from class: com.lolaspeak.lolaspeak.modules.firstlaunch.activity.FirstLaunchActivity$$ExternalSyntheticLambda6
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                Unit displayPager$lambda$1;
                displayPager$lambda$1 = FirstLaunchActivity.displayPager$lambda$1(FirstLaunchActivity.this, ((Integer) obj).intValue(), ((Integer) obj2).intValue());
                return displayPager$lambda$1;
            }
        }, new Function1() { // from class: com.lolaspeak.lolaspeak.modules.firstlaunch.activity.FirstLaunchActivity$$ExternalSyntheticLambda7
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit displayPager$lambda$2;
                displayPager$lambda$2 = FirstLaunchActivity.displayPager$lambda$2(FirstLaunchActivity.this, (String) obj);
                return displayPager$lambda$2;
            }
        }, new Function0() { // from class: com.lolaspeak.lolaspeak.modules.firstlaunch.activity.FirstLaunchActivity$$ExternalSyntheticLambda8
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Unit displayPager$lambda$3;
                displayPager$lambda$3 = FirstLaunchActivity.displayPager$lambda$3(FirstLaunchActivity.this);
                return displayPager$lambda$3;
            }
        }, new Function0() { // from class: com.lolaspeak.lolaspeak.modules.firstlaunch.activity.FirstLaunchActivity$$ExternalSyntheticLambda9
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Unit displayPager$lambda$4;
                displayPager$lambda$4 = FirstLaunchActivity.displayPager$lambda$4(FirstLaunchActivity.this);
                return displayPager$lambda$4;
            }
        });
        ActivityFirstLaunchBinding activityFirstLaunchBinding = this.binding;
        ActivityFirstLaunchBinding activityFirstLaunchBinding2 = null;
        if (activityFirstLaunchBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityFirstLaunchBinding = null;
        }
        activityFirstLaunchBinding.framesContainer.setAdapter(firstLaunchPageAdapter);
        ActivityFirstLaunchBinding activityFirstLaunchBinding3 = this.binding;
        if (activityFirstLaunchBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityFirstLaunchBinding3 = null;
        }
        SegmentedProgressBar progressBar = activityFirstLaunchBinding3.progressBar;
        Intrinsics.checkNotNullExpressionValue(progressBar, "progressBar");
        SegmentedProgressBar.initialize$default(progressBar, pages.size() - 1, 0, 2, null);
        updateTopProgress(0);
        ActivityFirstLaunchBinding activityFirstLaunchBinding4 = this.binding;
        if (activityFirstLaunchBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            activityFirstLaunchBinding2 = activityFirstLaunchBinding4;
        }
        activityFirstLaunchBinding2.loader.setVisibility(8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit displayPager$lambda$0(FirstLaunchActivity firstLaunchActivity, FirstLaunchPageType pageType, List selectedItems) {
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        Intrinsics.checkNotNullParameter(selectedItems, "selectedItems");
        FirstLaunchInteractorInput firstLaunchInteractorInput = firstLaunchActivity.interactor;
        if (firstLaunchInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            firstLaunchInteractorInput = null;
        }
        firstLaunchInteractorInput.onListItemsSelected(pageType, selectedItems);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit displayPager$lambda$1(FirstLaunchActivity firstLaunchActivity, int i, int i2) {
        FirstLaunchInteractorInput firstLaunchInteractorInput = firstLaunchActivity.interactor;
        if (firstLaunchInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            firstLaunchInteractorInput = null;
        }
        firstLaunchInteractorInput.onChangeTime(i, i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit displayPager$lambda$2(FirstLaunchActivity firstLaunchActivity, String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        FirstLaunchInteractorInput firstLaunchInteractorInput = firstLaunchActivity.interactor;
        if (firstLaunchInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            firstLaunchInteractorInput = null;
        }
        firstLaunchInteractorInput.onNameChanged(name);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit displayPager$lambda$3(FirstLaunchActivity firstLaunchActivity) {
        FirstLaunchInteractorInput firstLaunchInteractorInput = firstLaunchActivity.interactor;
        if (firstLaunchInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            firstLaunchInteractorInput = null;
        }
        firstLaunchInteractorInput.requestNextStep();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit displayPager$lambda$4(FirstLaunchActivity firstLaunchActivity) {
        ActivityFirstLaunchBinding activityFirstLaunchBinding = firstLaunchActivity.binding;
        if (activityFirstLaunchBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityFirstLaunchBinding = null;
        }
        Button continueButton = activityFirstLaunchBinding.continueButton;
        Intrinsics.checkNotNullExpressionValue(continueButton, "continueButton");
        ViewExtKt.visible$default(continueButton, false, 0L, 3, null);
        return Unit.INSTANCE;
    }

    @Override // com.lolaspeak.lolaspeak.modules.firstlaunch.activity.FirstLaunchActivityInput
    public void displayScreen(int step) {
        ActivityFirstLaunchBinding activityFirstLaunchBinding = this.binding;
        if (activityFirstLaunchBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityFirstLaunchBinding = null;
        }
        activityFirstLaunchBinding.framesContainer.setCurrentItem(step);
        updateTopProgress(step);
    }

    private final void updateTopProgress(int step) {
        ActivityFirstLaunchBinding activityFirstLaunchBinding = this.binding;
        if (activityFirstLaunchBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityFirstLaunchBinding = null;
        }
        activityFirstLaunchBinding.progressBar.setProgress(step + 1);
    }

    @Override // com.lolaspeak.lolaspeak.modules.firstlaunch.activity.FirstLaunchActivityInput
    public void requestNotification() {
        NotificationHelper.INSTANCE.requestPermission(this, false, new Function1() { // from class: com.lolaspeak.lolaspeak.modules.firstlaunch.activity.FirstLaunchActivity$$ExternalSyntheticLambda4
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit requestNotification$lambda$0;
                requestNotification$lambda$0 = FirstLaunchActivity.requestNotification$lambda$0(FirstLaunchActivity.this, ((Boolean) obj).booleanValue());
                return requestNotification$lambda$0;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit requestNotification$lambda$0(FirstLaunchActivity firstLaunchActivity, boolean z) {
        if (z) {
            FirstLaunchActivity firstLaunchActivity2 = firstLaunchActivity;
            NotificationHelper.INSTANCE.createNotificationChannel(firstLaunchActivity2, BuildConfig.NOTIFICATION_CHANNEL_ID, "Lola Speak");
            ScheduledNotificationHelper.INSTANCE.scheduleDailyNotifications(firstLaunchActivity2);
            ScheduledNotificationHelper.INSTANCE.enableBootReceiver(firstLaunchActivity2);
        }
        FirstLaunchInteractorInput firstLaunchInteractorInput = firstLaunchActivity.interactor;
        if (firstLaunchInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            firstLaunchInteractorInput = null;
        }
        firstLaunchInteractorInput.notificationPermissionCompleted(z);
        return Unit.INSTANCE;
    }

    @Override // com.lolaspeak.lolaspeak.modules.firstlaunch.activity.FirstLaunchActivityInput
    public void displayHowDidYouFindStep() {
        ActivityFirstLaunchBinding activityFirstLaunchBinding = this.binding;
        if (activityFirstLaunchBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityFirstLaunchBinding = null;
        }
        Button continueButton = activityFirstLaunchBinding.continueButton;
        Intrinsics.checkNotNullExpressionValue(continueButton, "continueButton");
        ViewExtKt.hideKeyboard(continueButton);
    }

    @Override // com.lolaspeak.lolaspeak.modules.firstlaunch.activity.FirstLaunchActivityInput
    public void displayPersonalizingStep(int position, List<Topic> topics) {
        Intrinsics.checkNotNullParameter(topics, "topics");
        ActivityFirstLaunchBinding activityFirstLaunchBinding = this.binding;
        if (activityFirstLaunchBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityFirstLaunchBinding = null;
        }
        activityFirstLaunchBinding.continueButton.setVisibility(8);
        ActivityFirstLaunchBinding activityFirstLaunchBinding2 = this.binding;
        if (activityFirstLaunchBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityFirstLaunchBinding2 = null;
        }
        activityFirstLaunchBinding2.progressBar.setVisibility(8);
        Iterator<T> it = topics.iterator();
        while (it.hasNext()) {
            DownloadImageTask.INSTANCE.preload(this, ((Topic) it.next()).getCoverImage());
        }
        FirstLaunchPageAdapter.FirstLaunchPageViewHolder viewHolder = getViewHolder(position);
        FirstLaunchPersonalizationViewHolder firstLaunchPersonalizationViewHolder = viewHolder instanceof FirstLaunchPersonalizationViewHolder ? (FirstLaunchPersonalizationViewHolder) viewHolder : null;
        if (firstLaunchPersonalizationViewHolder != null) {
            firstLaunchPersonalizationViewHolder.startPersonalizing(topics);
        }
        new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: com.lolaspeak.lolaspeak.modules.firstlaunch.activity.FirstLaunchActivity$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                FirstLaunchActivity.displayPersonalizingStep$lambda$1(FirstLaunchActivity.this);
            }
        }, 1000L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void displayPersonalizingStep$lambda$1(FirstLaunchActivity firstLaunchActivity) {
        try {
            InAppReviewHelper.INSTANCE.launchReviewFlow(firstLaunchActivity, new Function0() { // from class: com.lolaspeak.lolaspeak.modules.firstlaunch.activity.FirstLaunchActivity$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    Unit unit;
                    unit = Unit.INSTANCE;
                    return unit;
                }
            });
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.firstlaunch.activity.FirstLaunchActivityInput
    public void displayNameStep(int position) {
        FirstLaunchPageAdapter.FirstLaunchPageViewHolder viewHolder = getViewHolder(position);
        FirstLaunchNameViewHolder firstLaunchNameViewHolder = viewHolder instanceof FirstLaunchNameViewHolder ? (FirstLaunchNameViewHolder) viewHolder : null;
        if (firstLaunchNameViewHolder != null) {
            firstLaunchNameViewHolder.initialize();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.firstlaunch.activity.FirstLaunchActivityInput
    public void displayWelcomeAboardHeader(int position, String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        FirstLaunchPageAdapter.FirstLaunchPageViewHolder viewHolder = getViewHolder(position);
        FirstLaunchWelcomeAboardViewHolder firstLaunchWelcomeAboardViewHolder = viewHolder instanceof FirstLaunchWelcomeAboardViewHolder ? (FirstLaunchWelcomeAboardViewHolder) viewHolder : null;
        if (firstLaunchWelcomeAboardViewHolder != null) {
            firstLaunchWelcomeAboardViewHolder.updateWelcomeText(name);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.firstlaunch.activity.FirstLaunchActivityInput
    public void displayWelcomeVideoPlay(int position) {
        FirstLaunchPageAdapter.FirstLaunchPageViewHolder viewHolder = getViewHolder(position);
        FirstLaunchWelcomeAboardViewHolder firstLaunchWelcomeAboardViewHolder = viewHolder instanceof FirstLaunchWelcomeAboardViewHolder ? (FirstLaunchWelcomeAboardViewHolder) viewHolder : null;
        if (firstLaunchWelcomeAboardViewHolder != null) {
            firstLaunchWelcomeAboardViewHolder.playVideo();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.firstlaunch.activity.FirstLaunchActivityInput
    public void displayWelcomeVideoPause(int position) {
        FirstLaunchPageAdapter.FirstLaunchPageViewHolder viewHolder = getViewHolder(position);
        FirstLaunchWelcomeAboardViewHolder firstLaunchWelcomeAboardViewHolder = viewHolder instanceof FirstLaunchWelcomeAboardViewHolder ? (FirstLaunchWelcomeAboardViewHolder) viewHolder : null;
        if (firstLaunchWelcomeAboardViewHolder != null) {
            firstLaunchWelcomeAboardViewHolder.pauseVideo();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.firstlaunch.activity.FirstLaunchActivityInput
    public void displayGoodHandsStep(int position) {
        FirstLaunchPageAdapter.FirstLaunchPageViewHolder viewHolder = getViewHolder(position);
        FirstLaunchGoodHandsViewHolder firstLaunchGoodHandsViewHolder = viewHolder instanceof FirstLaunchGoodHandsViewHolder ? (FirstLaunchGoodHandsViewHolder) viewHolder : null;
        if (firstLaunchGoodHandsViewHolder != null) {
            firstLaunchGoodHandsViewHolder.startPlayback();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.firstlaunch.activity.FirstLaunchActivityInput
    public void displayGoodHandsVideoPause(int position) {
        FirstLaunchPageAdapter.FirstLaunchPageViewHolder viewHolder = getViewHolder(position);
        FirstLaunchGoodHandsViewHolder firstLaunchGoodHandsViewHolder = viewHolder instanceof FirstLaunchGoodHandsViewHolder ? (FirstLaunchGoodHandsViewHolder) viewHolder : null;
        if (firstLaunchGoodHandsViewHolder != null) {
            firstLaunchGoodHandsViewHolder.pausePlayback();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.firstlaunch.activity.FirstLaunchActivityInput
    public void displayGoodCompanyStep(int position) {
        FirstLaunchPageAdapter.FirstLaunchPageViewHolder viewHolder = getViewHolder(position);
        FirstLaunchGoodCompanyViewHolder firstLaunchGoodCompanyViewHolder = viewHolder instanceof FirstLaunchGoodCompanyViewHolder ? (FirstLaunchGoodCompanyViewHolder) viewHolder : null;
        if (firstLaunchGoodCompanyViewHolder != null) {
            firstLaunchGoodCompanyViewHolder.playAnimation();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.firstlaunch.activity.FirstLaunchActivityInput
    public void displaySummaryStep(int position, String username, EnglishLevel englishLevel, PracticeGoal practiceGoal, String currentLanguage, String currentLanguageName, List<FirstLaunchSummaryListItem> struggleItems, List<FirstLaunchSummaryListItem> whysItems, List<FirstLaunchSummaryListItem> topicItems, List<FirstLaunchSummaryListItem> howsItems) {
        Intrinsics.checkNotNullParameter(username, "username");
        Intrinsics.checkNotNullParameter(englishLevel, "englishLevel");
        Intrinsics.checkNotNullParameter(practiceGoal, "practiceGoal");
        Intrinsics.checkNotNullParameter(currentLanguage, "currentLanguage");
        Intrinsics.checkNotNullParameter(currentLanguageName, "currentLanguageName");
        Intrinsics.checkNotNullParameter(struggleItems, "struggleItems");
        Intrinsics.checkNotNullParameter(whysItems, "whysItems");
        Intrinsics.checkNotNullParameter(topicItems, "topicItems");
        Intrinsics.checkNotNullParameter(howsItems, "howsItems");
        FirstLaunchPageAdapter.FirstLaunchPageViewHolder viewHolder = getViewHolder(position);
        FirstLaunchSummaryViewHolder firstLaunchSummaryViewHolder = viewHolder instanceof FirstLaunchSummaryViewHolder ? (FirstLaunchSummaryViewHolder) viewHolder : null;
        if (firstLaunchSummaryViewHolder != null) {
            firstLaunchSummaryViewHolder.setSummaryData(username, englishLevel, practiceGoal, currentLanguage, currentLanguageName, struggleItems, whysItems, topicItems, howsItems);
        }
    }

    private final FirstLaunchPageAdapter.FirstLaunchPageViewHolder getViewHolder(int position) {
        ActivityFirstLaunchBinding activityFirstLaunchBinding = this.binding;
        if (activityFirstLaunchBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityFirstLaunchBinding = null;
        }
        ViewPager2 framesContainer = activityFirstLaunchBinding.framesContainer;
        Intrinsics.checkNotNullExpressionValue(framesContainer, "framesContainer");
        View view = ViewGroupKt.get(framesContainer, 0);
        Intrinsics.checkNotNull(view, "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView");
        RecyclerView.ViewHolder findViewHolderForAdapterPosition = ((RecyclerView) view).findViewHolderForAdapterPosition(position);
        if (findViewHolderForAdapterPosition instanceof FirstLaunchPageAdapter.FirstLaunchPageViewHolder) {
            return (FirstLaunchPageAdapter.FirstLaunchPageViewHolder) findViewHolderForAdapterPosition;
        }
        return null;
    }

    @Override // com.lolaspeak.lolaspeak.modules.firstlaunch.activity.FirstLaunchActivityInput
    public void displayContinueButtonAsStart(boolean showStartText) {
        int i;
        ActivityFirstLaunchBinding activityFirstLaunchBinding = this.binding;
        if (activityFirstLaunchBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityFirstLaunchBinding = null;
        }
        Button button = activityFirstLaunchBinding.continueButton;
        if (showStartText) {
            i = R.string.personalizing_button_start;
        } else {
            i = R.string.screen_practice_guide_control_next;
        }
        button.setText(i);
    }

    @Override // com.lolaspeak.lolaspeak.modules.firstlaunch.activity.FirstLaunchActivityInput
    public void displayContinueButtonEnabled(boolean enabled) {
        ActivityFirstLaunchBinding activityFirstLaunchBinding = this.binding;
        if (activityFirstLaunchBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityFirstLaunchBinding = null;
        }
        activityFirstLaunchBinding.continueButton.setEnabled(enabled);
    }

    @Override // com.lolaspeak.lolaspeak.modules.firstlaunch.activity.FirstLaunchActivityInput
    public void displaySkipButtonVisible(boolean visible) {
        ActivityFirstLaunchBinding activityFirstLaunchBinding = this.binding;
        if (activityFirstLaunchBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityFirstLaunchBinding = null;
        }
        TextView skipTextView = activityFirstLaunchBinding.skipTextView;
        Intrinsics.checkNotNullExpressionValue(skipTextView, "skipTextView");
        skipTextView.setVisibility(visible ? 0 : 8);
    }

    @Override // com.lolaspeak.lolaspeak.modules.firstlaunch.activity.FirstLaunchActivityInput
    public void displayBackButtonVisible(boolean visible) {
        ActivityFirstLaunchBinding activityFirstLaunchBinding = this.binding;
        if (activityFirstLaunchBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityFirstLaunchBinding = null;
        }
        ImageButton prevButton = activityFirstLaunchBinding.prevButton;
        Intrinsics.checkNotNullExpressionValue(prevButton, "prevButton");
        prevButton.setVisibility(visible ? 0 : 8);
    }

    @Override // com.lolaspeak.lolaspeak.modules.firstlaunch.activity.FirstLaunchActivityInput
    public void displayTips(List<TipData> tips) {
        Intrinsics.checkNotNullParameter(tips, "tips");
        FirstLaunchRouterInput firstLaunchRouterInput = this.router;
        if (firstLaunchRouterInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("router");
            firstLaunchRouterInput = null;
        }
        firstLaunchRouterInput.openTips(this.tipsResultLauncher, tips);
    }

    @Override // com.lolaspeak.lolaspeak.modules.firstlaunch.activity.FirstLaunchActivityInput
    public void displayLanguageTest(boolean showExtendedTest) {
        FirstLaunchRouterInput firstLaunchRouterInput = this.router;
        if (firstLaunchRouterInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("router");
            firstLaunchRouterInput = null;
        }
        firstLaunchRouterInput.openLanguageTest(this.languageTestResultLauncher, showExtendedTest);
    }

    @Override // com.lolaspeak.lolaspeak.modules.firstlaunch.activity.FirstLaunchActivityInput
    public void displayEstimatedResults(PracticeGoal practiceGoal, float engagementRate, String ageTitle, Integer howId, String userLevel) {
        Intrinsics.checkNotNullParameter(practiceGoal, "practiceGoal");
        Intrinsics.checkNotNullParameter(userLevel, "userLevel");
        FirstLaunchRouterInput firstLaunchRouterInput = this.router;
        if (firstLaunchRouterInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("router");
            firstLaunchRouterInput = null;
        }
        firstLaunchRouterInput.openEstimatedResults(practiceGoal, engagementRate, ageTitle, howId, userLevel);
    }

    @Override // com.lolaspeak.lolaspeak.modules.firstlaunch.activity.FirstLaunchActivityInput
    public void displayKeyboardStateChanged(int position, boolean visible) {
        FirstLaunchPageAdapter.FirstLaunchPageViewHolder viewHolder = getViewHolder(position);
        FirstLaunchNameViewHolder firstLaunchNameViewHolder = viewHolder instanceof FirstLaunchNameViewHolder ? (FirstLaunchNameViewHolder) viewHolder : null;
        if (firstLaunchNameViewHolder != null) {
            firstLaunchNameViewHolder.onKeyboardStateChanged(visible);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.firstlaunch.activity.FirstLaunchActivityInput
    public void displayEnglishLevelChangedBroadcast(EnglishLevel englishLevel) {
        Intrinsics.checkNotNullParameter(englishLevel, "englishLevel");
        Intent intent = new Intent(EnglishLevelActivity.ACTION_SELECTED_ENGLISH_LEVEL_CHANGED);
        intent.putExtra(EnglishLevelActivity.SELECTED_ENGLISH_LEVEL_EXTRA, englishLevel);
        LocalBroadcastManager.getInstance(this).sendBroadcast(intent);
    }
}
