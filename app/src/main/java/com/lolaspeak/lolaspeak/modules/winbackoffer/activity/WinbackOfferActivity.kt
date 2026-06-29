package com.lolaspeak.lolaspeak.modules.winbackoffer.activity;

import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.Editable;
import android.text.SpannableString;
import android.text.TextWatcher;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.activity.OnBackPressedCallback;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.Insets;
import androidx.core.view.OnApplyWindowInsetsListener;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.core.widget.NestedScrollView;
import androidx.media3.extractor.ts.TsExtractor;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.facebook.login.widget.ToolTipPopup;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.lolaspeak.lolaspeak.R;
import com.lolaspeak.lolaspeak.components.InnerNotificationBanner;
import com.lolaspeak.lolaspeak.components.LocalizedActivity;
import com.lolaspeak.lolaspeak.databinding.ActivityWinbackOfferBinding;
import com.lolaspeak.lolaspeak.extensions.ViewExtKt;
import com.lolaspeak.lolaspeak.helpers.BackgroundFactory;
import com.lolaspeak.lolaspeak.helpers.CountDownTimerHelper;
import com.lolaspeak.lolaspeak.modules.universalfeedback.adapters.UserComplaintReasonAdapter;
import com.lolaspeak.lolaspeak.modules.universalfeedback.model.UserComplaintReasonItem;
import com.lolaspeak.lolaspeak.modules.winbackoffer.WinbackOfferConfigurator;
import com.lolaspeak.lolaspeak.modules.winbackoffer.interactor.WinbackOfferInteractorInput;
import com.lolaspeak.lolaspeak.modules.winbackoffer.router.WinbackOfferRouterInput;
import com.revenuecat.purchases.common.Constants;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* compiled from: WinbackOfferActivity.kt */
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0005\u0018\u0000 52\u00020\u00012\u00020\u0002:\u00015B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0012\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012H\u0014J\u0016\u0010\u0013\u001a\u00020\u00102\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bJ\b\u0010\u0014\u001a\u00020\u0010H\u0002J\b\u0010\u0015\u001a\u00020\u0010H\u0002J\b\u0010\u0016\u001a\u00020\u0010H\u0016J\b\u0010\u0017\u001a\u00020\u0010H\u0014J\b\u0010\u0018\u001a\u00020\u0010H\u0016J\u0016\u0010\u0019\u001a\u00020\u00102\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001bH\u0016J\u0010\u0010\u001d\u001a\u00020\u00102\u0006\u0010\u001e\u001a\u00020\u001fH\u0016J\b\u0010 \u001a\u00020\u0010H\u0016J\b\u0010!\u001a\u00020\u0010H\u0016J\u0010\u0010\"\u001a\u00020\u00102\u0006\u0010#\u001a\u00020\u001fH\u0016J\b\u0010$\u001a\u00020\u0010H\u0016J\b\u0010%\u001a\u00020\u0010H\u0016J\u0010\u0010&\u001a\u00020\u00102\u0006\u0010'\u001a\u00020(H\u0016J\b\u0010)\u001a\u00020\u0010H\u0016J\u0010\u0010*\u001a\u00020\u00102\u0006\u0010+\u001a\u00020,H\u0016J\u0010\u0010-\u001a\u00020\u00102\u0006\u0010.\u001a\u00020,H\u0016J\u0010\u0010/\u001a\u00020\u00102\u0006\u00100\u001a\u000201H\u0016J\b\u00102\u001a\u00020\u0010H\u0016J\u0010\u00103\u001a\u00020\u00102\u0006\u00104\u001a\u00020,H\u0016R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000¨\u00066"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/winbackoffer/activity/WinbackOfferActivity;", "Lcom/lolaspeak/lolaspeak/components/LocalizedActivity;", "Lcom/lolaspeak/lolaspeak/modules/winbackoffer/activity/WinbackOfferActivityInput;", "<init>", "()V", "interactor", "Lcom/lolaspeak/lolaspeak/modules/winbackoffer/interactor/WinbackOfferInteractorInput;", "router", "Lcom/lolaspeak/lolaspeak/modules/winbackoffer/router/WinbackOfferRouterInput;", "binding", "Lcom/lolaspeak/lolaspeak/databinding/ActivityWinbackOfferBinding;", "reasonAdapter", "Lcom/lolaspeak/lolaspeak/modules/universalfeedback/adapters/UserComplaintReasonAdapter;", "offerTimer", "Lcom/lolaspeak/lolaspeak/helpers/CountDownTimerHelper;", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "configure", "configureView", "setupBackPressedHandler", "close", "onDestroy", "displayFeedbackScreen", "displayCancellationReasons", "reasons", "", "Lcom/lolaspeak/lolaspeak/modules/universalfeedback/model/UserComplaintReasonItem;", "displayFeedbackNextButtonState", "enabled", "", "displaySubscriptionScreen", "displayOnlyOffer", "displayLoaderState", "visible", "displayPrivacyPolicy", "displayTermsAndConditions", "displayDiscountImage", "discount", "", "displayDiscountImageAnimation", "displayFullPrice", "price", "", "displayPricePerWeek", "pricePerWeek", "displayOfferTimer", "expiresMillis", "", "displayGratitudeBanner", "displaySuccessScreen", "successVideoUrl", "Companion", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class WinbackOfferActivity extends LocalizedActivity implements WinbackOfferActivityInput {
    public static final String ACTIVITY_SOURCE_EXTRA = "ACTIVITY_SOURCE_EXTRA";
    public static final String EPISODE_NAME_EXTRA = "EPISODE_NAME_EXTRA";
    public static final String IS_FIRST_OFFER_EXTRA = "IS_FIRST_OFFER_EXTRA";
    private ActivityWinbackOfferBinding binding;
    private WinbackOfferInteractorInput interactor;
    private final CountDownTimerHelper offerTimer = new CountDownTimerHelper();
    private UserComplaintReasonAdapter reasonAdapter;
    private WinbackOfferRouterInput router;

    @Override // com.lolaspeak.lolaspeak.components.LocalizedActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ActivityWinbackOfferBinding inflate = ActivityWinbackOfferBinding.inflate(getLayoutInflater());
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        this.binding = inflate;
        WinbackOfferInteractorInput winbackOfferInteractorInput = null;
        if (inflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            inflate = null;
        }
        setContentView(inflate.getRoot());
        WinbackOfferConfigurator.INSTANCE.configure(this);
        configureView();
        WinbackOfferInteractorInput winbackOfferInteractorInput2 = this.interactor;
        if (winbackOfferInteractorInput2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
        } else {
            winbackOfferInteractorInput = winbackOfferInteractorInput2;
        }
        winbackOfferInteractorInput.initialize();
    }

    public final void configure(WinbackOfferInteractorInput interactor, WinbackOfferRouterInput router) {
        Intrinsics.checkNotNullParameter(interactor, "interactor");
        Intrinsics.checkNotNullParameter(router, "router");
        this.interactor = interactor;
        this.router = router;
    }

    private final void configureView() {
        final ActivityWinbackOfferBinding activityWinbackOfferBinding = this.binding;
        UserComplaintReasonAdapter userComplaintReasonAdapter = null;
        if (activityWinbackOfferBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityWinbackOfferBinding = null;
        }
        ViewCompat.setOnApplyWindowInsetsListener(getWindow().getDecorView(), new OnApplyWindowInsetsListener() { // from class: com.lolaspeak.lolaspeak.modules.winbackoffer.activity.WinbackOfferActivity$$ExternalSyntheticLambda4
            @Override // androidx.core.view.OnApplyWindowInsetsListener
            public final WindowInsetsCompat onApplyWindowInsets(View view, WindowInsetsCompat windowInsetsCompat) {
                WindowInsetsCompat configureView$lambda$0$0;
                configureView$lambda$0$0 = WinbackOfferActivity.configureView$lambda$0$0(ActivityWinbackOfferBinding.this, view, windowInsetsCompat);
                return configureView$lambda$0$0;
            }
        });
        activityWinbackOfferBinding.winBackSubscriptionScreen.closeButton.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.winbackoffer.activity.WinbackOfferActivity$$ExternalSyntheticLambda5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                WinbackOfferActivity.configureView$lambda$0$1(WinbackOfferActivity.this, view);
            }
        });
        WinbackOfferActivity winbackOfferActivity = this;
        activityWinbackOfferBinding.winBackStartScreen.nextButton.setBackground(BackgroundFactory.primaryButton$default(BackgroundFactory.INSTANCE, winbackOfferActivity, 0.0f, 0.0f, 6, null));
        activityWinbackOfferBinding.winBackStartScreen.nextButton.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.winbackoffer.activity.WinbackOfferActivity$$ExternalSyntheticLambda6
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                WinbackOfferActivity.configureView$lambda$0$2(WinbackOfferActivity.this, view);
            }
        });
        activityWinbackOfferBinding.winBackFeedbackScreen.reasonsRecyclerView.setLayoutManager(new LinearLayoutManager(winbackOfferActivity));
        this.reasonAdapter = new UserComplaintReasonAdapter(new Function1() { // from class: com.lolaspeak.lolaspeak.modules.winbackoffer.activity.WinbackOfferActivity$$ExternalSyntheticLambda7
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit configureView$lambda$0$3;
                configureView$lambda$0$3 = WinbackOfferActivity.configureView$lambda$0$3(ActivityWinbackOfferBinding.this, this, (UserComplaintReasonItem) obj);
                return configureView$lambda$0$3;
            }
        });
        RecyclerView recyclerView = activityWinbackOfferBinding.winBackFeedbackScreen.reasonsRecyclerView;
        UserComplaintReasonAdapter userComplaintReasonAdapter2 = this.reasonAdapter;
        if (userComplaintReasonAdapter2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("reasonAdapter");
        } else {
            userComplaintReasonAdapter = userComplaintReasonAdapter2;
        }
        recyclerView.setAdapter(userComplaintReasonAdapter);
        activityWinbackOfferBinding.winBackFeedbackScreen.reasonTextInput.setBackground(BackgroundFactory.textInput$default(BackgroundFactory.INSTANCE, winbackOfferActivity, 0.0f, 0.0f, 6, null));
        EditText reasonTextInput = activityWinbackOfferBinding.winBackFeedbackScreen.reasonTextInput;
        Intrinsics.checkNotNullExpressionValue(reasonTextInput, "reasonTextInput");
        reasonTextInput.addTextChangedListener(new TextWatcher() { // from class: com.lolaspeak.lolaspeak.modules.winbackoffer.activity.WinbackOfferActivity$configureView$lambda$0$$inlined$doOnTextChanged$1
            @Override // android.text.TextWatcher
            public void afterTextChanged(Editable s) {
            }

            @Override // android.text.TextWatcher
            public void beforeTextChanged(CharSequence text, int start, int count, int after) {
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(CharSequence text, int start, int before, int count) {
                WinbackOfferInteractorInput winbackOfferInteractorInput;
                winbackOfferInteractorInput = WinbackOfferActivity.this.interactor;
                if (winbackOfferInteractorInput == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("interactor");
                    winbackOfferInteractorInput = null;
                }
                if (text == null) {
                }
                winbackOfferInteractorInput.reasonTextChanged(text.toString());
            }
        });
        activityWinbackOfferBinding.winBackFeedbackScreen.nextButton.setBackground(BackgroundFactory.primaryButton$default(BackgroundFactory.INSTANCE, winbackOfferActivity, 0.0f, 0.0f, 6, null));
        activityWinbackOfferBinding.winBackFeedbackScreen.nextButton.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.winbackoffer.activity.WinbackOfferActivity$$ExternalSyntheticLambda8
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                WinbackOfferActivity.configureView$lambda$0$5(ActivityWinbackOfferBinding.this, this, view);
            }
        });
        activityWinbackOfferBinding.winBackSubscriptionScreen.termsConditionsView.setPrivacyPolicyClickListener(new Function0() { // from class: com.lolaspeak.lolaspeak.modules.winbackoffer.activity.WinbackOfferActivity$$ExternalSyntheticLambda9
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Unit configureView$lambda$0$6;
                configureView$lambda$0$6 = WinbackOfferActivity.configureView$lambda$0$6(WinbackOfferActivity.this);
                return configureView$lambda$0$6;
            }
        });
        activityWinbackOfferBinding.winBackSubscriptionScreen.termsConditionsView.setTermsAndConditionsClickListener(new Function0() { // from class: com.lolaspeak.lolaspeak.modules.winbackoffer.activity.WinbackOfferActivity$$ExternalSyntheticLambda10
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Unit configureView$lambda$0$7;
                configureView$lambda$0$7 = WinbackOfferActivity.configureView$lambda$0$7(WinbackOfferActivity.this);
                return configureView$lambda$0$7;
            }
        });
        activityWinbackOfferBinding.winBackSubscriptionScreen.nextButton.setBackground(BackgroundFactory.primaryButton$default(BackgroundFactory.INSTANCE, winbackOfferActivity, 0.0f, 0.0f, 6, null));
        activityWinbackOfferBinding.winBackSubscriptionScreen.nextButton.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.winbackoffer.activity.WinbackOfferActivity$$ExternalSyntheticLambda11
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                WinbackOfferActivity.configureView$lambda$0$8(WinbackOfferActivity.this, view);
            }
        });
        activityWinbackOfferBinding.successScreen.setOnStartButtonClickListener(new Function0() { // from class: com.lolaspeak.lolaspeak.modules.winbackoffer.activity.WinbackOfferActivity$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Unit configureView$lambda$0$9;
                configureView$lambda$0$9 = WinbackOfferActivity.configureView$lambda$0$9(WinbackOfferActivity.this);
                return configureView$lambda$0$9;
            }
        });
        activityWinbackOfferBinding.successScreen.setOnVideoCompletionListener(new Function0() { // from class: com.lolaspeak.lolaspeak.modules.winbackoffer.activity.WinbackOfferActivity$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Unit configureView$lambda$0$10;
                configureView$lambda$0$10 = WinbackOfferActivity.configureView$lambda$0$10(WinbackOfferActivity.this);
                return configureView$lambda$0$10;
            }
        });
        setupBackPressedHandler();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final WindowInsetsCompat configureView$lambda$0$0(final ActivityWinbackOfferBinding activityWinbackOfferBinding, View view, WindowInsetsCompat insets) {
        Intrinsics.checkNotNullParameter(view, "<unused var>");
        Intrinsics.checkNotNullParameter(insets, "insets");
        boolean isVisible = insets.isVisible(WindowInsetsCompat.Type.ime());
        int i = insets.getInsets(WindowInsetsCompat.Type.ime()).bottom;
        Insets insets2 = insets.getInsets(WindowInsetsCompat.Type.systemBars() | WindowInsetsCompat.Type.displayCutout());
        Intrinsics.checkNotNullExpressionValue(insets2, "getInsets(...)");
        NestedScrollView reasonsContainer = activityWinbackOfferBinding.winBackFeedbackScreen.reasonsContainer;
        Intrinsics.checkNotNullExpressionValue(reasonsContainer, "reasonsContainer");
        NestedScrollView nestedScrollView = reasonsContainer;
        nestedScrollView.setPadding(nestedScrollView.getPaddingLeft(), insets2.top, nestedScrollView.getPaddingRight(), nestedScrollView.getPaddingBottom());
        if (isVisible) {
            ConstraintLayout root = activityWinbackOfferBinding.winBackFeedbackScreen.getRoot();
            Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
            ConstraintLayout constraintLayout = root;
            constraintLayout.setPadding(constraintLayout.getPaddingLeft(), constraintLayout.getPaddingTop(), constraintLayout.getPaddingRight(), i);
            activityWinbackOfferBinding.winBackFeedbackScreen.reasonsContainer.post(new Runnable() { // from class: com.lolaspeak.lolaspeak.modules.winbackoffer.activity.WinbackOfferActivity$$ExternalSyntheticLambda3
                @Override // java.lang.Runnable
                public final void run() {
                    WinbackOfferActivity.configureView$lambda$0$0$0(ActivityWinbackOfferBinding.this);
                }
            });
            return insets;
        }
        ConstraintLayout root2 = activityWinbackOfferBinding.winBackFeedbackScreen.getRoot();
        Intrinsics.checkNotNullExpressionValue(root2, "getRoot(...)");
        ConstraintLayout constraintLayout2 = root2;
        constraintLayout2.setPadding(constraintLayout2.getPaddingLeft(), constraintLayout2.getPaddingTop(), constraintLayout2.getPaddingRight(), insets2.bottom);
        return insets;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void configureView$lambda$0$0$0(ActivityWinbackOfferBinding activityWinbackOfferBinding) {
        activityWinbackOfferBinding.winBackFeedbackScreen.reasonsContainer.fullScroll(TsExtractor.TS_STREAM_TYPE_HDMV_DTS);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void configureView$lambda$0$1(WinbackOfferActivity winbackOfferActivity, View view) {
        WinbackOfferInteractorInput winbackOfferInteractorInput = winbackOfferActivity.interactor;
        WinbackOfferInteractorInput winbackOfferInteractorInput2 = null;
        if (winbackOfferInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            winbackOfferInteractorInput = null;
        }
        winbackOfferInteractorInput.trackCloseEvent();
        WinbackOfferInteractorInput winbackOfferInteractorInput3 = winbackOfferActivity.interactor;
        if (winbackOfferInteractorInput3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
        } else {
            winbackOfferInteractorInput2 = winbackOfferInteractorInput3;
        }
        winbackOfferInteractorInput2.close();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void configureView$lambda$0$2(WinbackOfferActivity winbackOfferActivity, View view) {
        Intrinsics.checkNotNull(view);
        ViewExtKt.performHapticFeedback(view);
        WinbackOfferInteractorInput winbackOfferInteractorInput = winbackOfferActivity.interactor;
        if (winbackOfferInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            winbackOfferInteractorInput = null;
        }
        winbackOfferInteractorInput.requestFeedbackScreen();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit configureView$lambda$0$3(ActivityWinbackOfferBinding activityWinbackOfferBinding, WinbackOfferActivity winbackOfferActivity, UserComplaintReasonItem it) {
        Intrinsics.checkNotNullParameter(it, "it");
        RecyclerView reasonsRecyclerView = activityWinbackOfferBinding.winBackFeedbackScreen.reasonsRecyclerView;
        Intrinsics.checkNotNullExpressionValue(reasonsRecyclerView, "reasonsRecyclerView");
        ViewExtKt.performHapticFeedback(reasonsRecyclerView);
        WinbackOfferInteractorInput winbackOfferInteractorInput = winbackOfferActivity.interactor;
        if (winbackOfferInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            winbackOfferInteractorInput = null;
        }
        winbackOfferInteractorInput.reasonSelected(it);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void configureView$lambda$0$5(ActivityWinbackOfferBinding activityWinbackOfferBinding, WinbackOfferActivity winbackOfferActivity, View view) {
        Intrinsics.checkNotNull(view);
        ViewExtKt.performHapticFeedback(view);
        EditText reasonTextInput = activityWinbackOfferBinding.winBackFeedbackScreen.reasonTextInput;
        Intrinsics.checkNotNullExpressionValue(reasonTextInput, "reasonTextInput");
        ViewExtKt.hideKeyboard(reasonTextInput);
        WinbackOfferInteractorInput winbackOfferInteractorInput = winbackOfferActivity.interactor;
        if (winbackOfferInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            winbackOfferInteractorInput = null;
        }
        winbackOfferInteractorInput.requestSubscriptionScreen();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit configureView$lambda$0$6(WinbackOfferActivity winbackOfferActivity) {
        WinbackOfferInteractorInput winbackOfferInteractorInput = winbackOfferActivity.interactor;
        if (winbackOfferInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            winbackOfferInteractorInput = null;
        }
        winbackOfferInteractorInput.requestPrivacyPolicy();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit configureView$lambda$0$7(WinbackOfferActivity winbackOfferActivity) {
        WinbackOfferInteractorInput winbackOfferInteractorInput = winbackOfferActivity.interactor;
        if (winbackOfferInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            winbackOfferInteractorInput = null;
        }
        winbackOfferInteractorInput.requestTermsAndConditions();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void configureView$lambda$0$8(WinbackOfferActivity winbackOfferActivity, View view) {
        WinbackOfferInteractorInput winbackOfferInteractorInput = winbackOfferActivity.interactor;
        if (winbackOfferInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            winbackOfferInteractorInput = null;
        }
        winbackOfferInteractorInput.requestPayment(winbackOfferActivity);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit configureView$lambda$0$9(WinbackOfferActivity winbackOfferActivity) {
        WinbackOfferInteractorInput winbackOfferInteractorInput = winbackOfferActivity.interactor;
        if (winbackOfferInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            winbackOfferInteractorInput = null;
        }
        winbackOfferInteractorInput.close();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit configureView$lambda$0$10(WinbackOfferActivity winbackOfferActivity) {
        WinbackOfferInteractorInput winbackOfferInteractorInput = winbackOfferActivity.interactor;
        if (winbackOfferInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            winbackOfferInteractorInput = null;
        }
        winbackOfferInteractorInput.close();
        return Unit.INSTANCE;
    }

    private final void setupBackPressedHandler() {
        getOnBackPressedDispatcher().addCallback(this, new OnBackPressedCallback() { // from class: com.lolaspeak.lolaspeak.modules.winbackoffer.activity.WinbackOfferActivity$setupBackPressedHandler$1
            @Override // androidx.activity.OnBackPressedCallback
            public void handleOnBackPressed() {
            }
        });
    }

    @Override // com.lolaspeak.lolaspeak.modules.winbackoffer.activity.WinbackOfferActivityInput
    public void close() {
        WinbackOfferRouterInput winbackOfferRouterInput = this.router;
        if (winbackOfferRouterInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("router");
            winbackOfferRouterInput = null;
        }
        winbackOfferRouterInput.close();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        this.offerTimer.stop();
    }

    @Override // com.lolaspeak.lolaspeak.modules.winbackoffer.activity.WinbackOfferActivityInput
    public void displayFeedbackScreen() {
        ActivityWinbackOfferBinding activityWinbackOfferBinding = this.binding;
        if (activityWinbackOfferBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityWinbackOfferBinding = null;
        }
        activityWinbackOfferBinding.viewPager.setCurrentItem(1);
    }

    @Override // com.lolaspeak.lolaspeak.modules.winbackoffer.activity.WinbackOfferActivityInput
    public void displayCancellationReasons(List<UserComplaintReasonItem> reasons) {
        Intrinsics.checkNotNullParameter(reasons, "reasons");
        UserComplaintReasonAdapter userComplaintReasonAdapter = this.reasonAdapter;
        if (userComplaintReasonAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("reasonAdapter");
            userComplaintReasonAdapter = null;
        }
        userComplaintReasonAdapter.submitList(reasons);
    }

    @Override // com.lolaspeak.lolaspeak.modules.winbackoffer.activity.WinbackOfferActivityInput
    public void displayFeedbackNextButtonState(boolean enabled) {
        ActivityWinbackOfferBinding activityWinbackOfferBinding = this.binding;
        if (activityWinbackOfferBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityWinbackOfferBinding = null;
        }
        activityWinbackOfferBinding.winBackFeedbackScreen.nextButton.setEnabled(enabled);
    }

    @Override // com.lolaspeak.lolaspeak.modules.winbackoffer.activity.WinbackOfferActivityInput
    public void displaySubscriptionScreen() {
        ActivityWinbackOfferBinding activityWinbackOfferBinding = this.binding;
        if (activityWinbackOfferBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityWinbackOfferBinding = null;
        }
        activityWinbackOfferBinding.viewPager.setCurrentItem(2);
    }

    @Override // com.lolaspeak.lolaspeak.modules.winbackoffer.activity.WinbackOfferActivityInput
    public void displayOnlyOffer() {
        ActivityWinbackOfferBinding activityWinbackOfferBinding = this.binding;
        ActivityWinbackOfferBinding activityWinbackOfferBinding2 = null;
        if (activityWinbackOfferBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityWinbackOfferBinding = null;
        }
        activityWinbackOfferBinding.viewPager.removeViewAt(0);
        ActivityWinbackOfferBinding activityWinbackOfferBinding3 = this.binding;
        if (activityWinbackOfferBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            activityWinbackOfferBinding2 = activityWinbackOfferBinding3;
        }
        activityWinbackOfferBinding2.viewPager.removeViewAt(0);
    }

    @Override // com.lolaspeak.lolaspeak.modules.winbackoffer.activity.WinbackOfferActivityInput
    public void displayLoaderState(boolean visible) {
        ActivityWinbackOfferBinding activityWinbackOfferBinding = this.binding;
        if (activityWinbackOfferBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityWinbackOfferBinding = null;
        }
        LinearLayout loader = activityWinbackOfferBinding.loader;
        Intrinsics.checkNotNullExpressionValue(loader, "loader");
        loader.setVisibility(visible ? 0 : 8);
    }

    @Override // com.lolaspeak.lolaspeak.modules.winbackoffer.activity.WinbackOfferActivityInput
    public void displayPrivacyPolicy() {
        WinbackOfferRouterInput winbackOfferRouterInput = this.router;
        if (winbackOfferRouterInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("router");
            winbackOfferRouterInput = null;
        }
        winbackOfferRouterInput.openPrivacyPolicy();
    }

    @Override // com.lolaspeak.lolaspeak.modules.winbackoffer.activity.WinbackOfferActivityInput
    public void displayTermsAndConditions() {
        WinbackOfferRouterInput winbackOfferRouterInput = this.router;
        if (winbackOfferRouterInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("router");
            winbackOfferRouterInput = null;
        }
        winbackOfferRouterInput.openTermsAndConditions();
    }

    @Override // com.lolaspeak.lolaspeak.modules.winbackoffer.activity.WinbackOfferActivityInput
    public void displayDiscountImage(int discount) {
        int i;
        if (discount >= 70) {
            i = R.drawable.special_offer_70_percent_off;
        } else if (discount >= 65) {
            i = R.drawable.special_offer_65_percent_off;
        } else if (discount >= 60) {
            i = R.drawable.special_offer_60_percent_off;
        } else if (discount >= 55) {
            i = R.drawable.special_offer_55_percent_off;
        } else if (discount >= 50) {
            i = R.drawable.special_offer_50_percent_off;
        } else if (discount >= 45) {
            i = R.drawable.special_offer_45_percent_off;
        } else if (discount >= 40) {
            i = R.drawable.special_offer_40_percent_off;
        } else if (discount >= 35) {
            i = R.drawable.special_offer_35_percent_off;
        } else if (discount >= 30) {
            i = R.drawable.special_offer_30_percent_off;
        } else if (discount >= 27) {
            i = R.drawable.special_offer_27_percent_off;
        } else if (discount >= 25) {
            i = R.drawable.special_offer_25_percent_off;
        } else if (discount >= 22) {
            i = R.drawable.special_offer_22_percent_off;
        } else if (discount >= 20) {
            i = R.drawable.special_offer_20_percent_off;
        } else if (discount >= 17) {
            i = R.drawable.special_offer_17_percent_off;
        } else if (discount >= 15) {
            i = R.drawable.special_offer_15_percent_off;
        } else if (discount >= 12) {
            i = R.drawable.special_offer_12_percent_off;
        } else if (discount >= 10) {
            i = R.drawable.special_offer_10_percent_off;
        } else if (discount >= 7) {
            i = R.drawable.special_offer_7_percent_off;
        } else {
            i = R.drawable.special_offer_5_percent_off;
        }
        Drawable drawable = AppCompatResources.getDrawable(this, i);
        if (drawable != null) {
            ActivityWinbackOfferBinding activityWinbackOfferBinding = this.binding;
            if (activityWinbackOfferBinding == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityWinbackOfferBinding = null;
            }
            activityWinbackOfferBinding.winBackSubscriptionScreen.offerDiscountAnimation.setDrawable(drawable);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.winbackoffer.activity.WinbackOfferActivityInput
    public void displayDiscountImageAnimation() {
        ActivityWinbackOfferBinding activityWinbackOfferBinding = this.binding;
        if (activityWinbackOfferBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityWinbackOfferBinding = null;
        }
        activityWinbackOfferBinding.winBackSubscriptionScreen.offerDiscountAnimation.play();
    }

    @Override // com.lolaspeak.lolaspeak.modules.winbackoffer.activity.WinbackOfferActivityInput
    public void displayFullPrice(String price) {
        Intrinsics.checkNotNullParameter(price, "price");
        String quantityString = getResources().getQuantityString(R.plurals.common_plural_months, 3, 3);
        Intrinsics.checkNotNullExpressionValue(quantityString, "getQuantityString(...)");
        ActivityWinbackOfferBinding activityWinbackOfferBinding = this.binding;
        if (activityWinbackOfferBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityWinbackOfferBinding = null;
        }
        activityWinbackOfferBinding.winBackSubscriptionScreen.fullPriceView.setText(getResources().getString(R.string.screen_winback_paywall_cost_label, quantityString, price));
    }

    @Override // com.lolaspeak.lolaspeak.modules.winbackoffer.activity.WinbackOfferActivityInput
    public void displayPricePerWeek(String pricePerWeek) {
        Intrinsics.checkNotNullParameter(pricePerWeek, "pricePerWeek");
        String string = getResources().getString(R.string.screen_winback_paywall_per_week_label, pricePerWeek);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        SpannableString spannableString = new SpannableString(string);
        SpannableString spannableString2 = spannableString;
        int indexOf$default = StringsKt.indexOf$default((CharSequence) spannableString2, pricePerWeek, 0, false, 6, (Object) null);
        spannableString.setSpan(new ForegroundColorSpan(ContextCompat.getColor(this, R.color.blue_diamond)), indexOf$default, pricePerWeek.length() + indexOf$default, 33);
        ActivityWinbackOfferBinding activityWinbackOfferBinding = this.binding;
        if (activityWinbackOfferBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityWinbackOfferBinding = null;
        }
        activityWinbackOfferBinding.winBackSubscriptionScreen.pricePerWeekView.setText(spannableString2, TextView.BufferType.SPANNABLE);
    }

    @Override // com.lolaspeak.lolaspeak.modules.winbackoffer.activity.WinbackOfferActivityInput
    public void displayOfferTimer(long expiresMillis) {
        this.offerTimer.setOnTickListener(new Function4() { // from class: com.lolaspeak.lolaspeak.modules.winbackoffer.activity.WinbackOfferActivity$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function4
            public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                Unit displayOfferTimer$lambda$0;
                displayOfferTimer$lambda$0 = WinbackOfferActivity.displayOfferTimer$lambda$0(WinbackOfferActivity.this, (String) obj, (String) obj2, (String) obj3, ((Boolean) obj4).booleanValue());
                return displayOfferTimer$lambda$0;
            }
        });
        this.offerTimer.start(expiresMillis - System.currentTimeMillis(), 1800000L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit displayOfferTimer$lambda$0(WinbackOfferActivity winbackOfferActivity, String hours, String minutes, String seconds, boolean z) {
        Intrinsics.checkNotNullParameter(hours, "hours");
        Intrinsics.checkNotNullParameter(minutes, "minutes");
        Intrinsics.checkNotNullParameter(seconds, "seconds");
        String str = hours + Constants.SUBS_ID_BASE_PLAN_ID_SEPARATOR + minutes + Constants.SUBS_ID_BASE_PLAN_ID_SEPARATOR + seconds;
        String string = winbackOfferActivity.getString(R.string.screen_winback_paywall_timer_label, new Object[]{str});
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        SpannableString spannableString = new SpannableString(string);
        if (z) {
            int indexOf$default = StringsKt.indexOf$default((CharSequence) spannableString, str, 0, false, 6, (Object) null);
            spannableString.setSpan(new ForegroundColorSpan(ContextCompat.getColor(winbackOfferActivity, R.color.warnings_red)), indexOf$default, str.length() + indexOf$default, 33);
        }
        ActivityWinbackOfferBinding activityWinbackOfferBinding = winbackOfferActivity.binding;
        if (activityWinbackOfferBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityWinbackOfferBinding = null;
        }
        activityWinbackOfferBinding.winBackSubscriptionScreen.offerEndsView.setText(spannableString, TextView.BufferType.SPANNABLE);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.lolaspeak.lolaspeak.modules.winbackoffer.activity.WinbackOfferActivityInput
    public void displayGratitudeBanner() {
        InnerNotificationBanner.Builder duration = new InnerNotificationBanner.Builder(this, null, 2, 0 == true ? 1 : 0).type(InnerNotificationBanner.NotificationType.SUCCESS).duration(ToolTipPopup.DEFAULT_POPUP_DISPLAY_TIME);
        String string = getString(R.string.screen_winback_gratitude_title);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        InnerNotificationBanner.Builder title = duration.title(string);
        String string2 = getString(R.string.screen_winback_gratitude_subtitle);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        title.message(string2).show();
    }

    @Override // com.lolaspeak.lolaspeak.modules.winbackoffer.activity.WinbackOfferActivityInput
    public void displaySuccessScreen(String successVideoUrl) {
        Intrinsics.checkNotNullParameter(successVideoUrl, "successVideoUrl");
        ActivityWinbackOfferBinding activityWinbackOfferBinding = this.binding;
        if (activityWinbackOfferBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityWinbackOfferBinding = null;
        }
        activityWinbackOfferBinding.successScreen.showSuccessScreen(successVideoUrl);
    }
}
