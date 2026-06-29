package com.lolaspeak.lolaspeak.modules.paywall.activity;

import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.view.SurfaceView;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.activity.OnBackPressedCallback;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.appcompat.widget.SwitchCompat;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.ContextCompat;
import androidx.credentials.exceptions.publickeycredential.DomExceptionUtils;
import androidx.fragment.app.FragmentResultListener;
import androidx.localbroadcastmanager.content.LocalBroadcastManager;
import androidx.media3.common.MediaItem;
import androidx.media3.exoplayer.ExoPlayer;
import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.lolaspeak.lolaspeak.R;
import com.lolaspeak.lolaspeak.components.AutoScrollingImageView;
import com.lolaspeak.lolaspeak.components.EdgeToEdgeConstraintLayout;
import com.lolaspeak.lolaspeak.components.LocalizedActivity;
import com.lolaspeak.lolaspeak.databinding.ActivityPaywallBinding;
import com.lolaspeak.lolaspeak.databinding.PaywallOfferScreenBinding;
import com.lolaspeak.lolaspeak.extensions.ContextExtKt;
import com.lolaspeak.lolaspeak.extensions.TextViewExtKt;
import com.lolaspeak.lolaspeak.extensions.ViewExtKt;
import com.lolaspeak.lolaspeak.helpers.BackgroundFactory;
import com.lolaspeak.lolaspeak.helpers.CountDownTimerHelper;
import com.lolaspeak.lolaspeak.helpers.UIHelper;
import com.lolaspeak.lolaspeak.modules.paywall.PaywallConfigurator;
import com.lolaspeak.lolaspeak.modules.paywall.components.PaywallOptionsModal;
import com.lolaspeak.lolaspeak.modules.paywall.interactor.PaywallInteractorInput;
import com.lolaspeak.lolaspeak.modules.paywall.model.OfferDuration;
import com.lolaspeak.lolaspeak.modules.paywall.router.PaywallRouterInput;
import com.lolaspeak.lolaspeak.utils.ExoPlayerFactory;
import com.revenuecat.purchases.common.Constants;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* compiled from: PaywallActivity.kt */
@Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b-\u0018\u0000 Y2\u00020\u00012\u00020\u0002:\u0002YZB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0012\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017H\u0014J\u0016\u0010\u0018\u001a\u00020\u00152\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bJ\b\u0010\u0019\u001a\u00020\u0015H\u0002J\b\u0010\u001a\u001a\u00020\u0015H\u0002J\u0018\u0010\u001b\u001a\u00020\u00152\u0006\u0010\u001c\u001a\u00020\u00132\u0006\u0010\u001d\u001a\u00020\u0013H\u0016J\b\u0010\u001e\u001a\u00020\u0015H\u0002J\u001a\u0010\u001f\u001a\u00020\u00152\u0006\u0010 \u001a\u00020!2\b\b\u0001\u0010\"\u001a\u00020#H\u0002J\b\u0010$\u001a\u00020\u0015H\u0016J\b\u0010%\u001a\u00020\u0015H\u0016J\b\u0010&\u001a\u00020\u0015H\u0002J\u0010\u0010'\u001a\u00020\u00152\u0006\u0010(\u001a\u00020)H\u0016JP\u0010*\u001a\u00020\u00152\u0006\u0010+\u001a\u00020,2\u0006\u0010-\u001a\u00020.2\u0006\u0010/\u001a\u00020.2\u0006\u00100\u001a\u00020#2\u0006\u00101\u001a\u00020,2\u0006\u00102\u001a\u00020.2\u0006\u00103\u001a\u00020.2\u0006\u00104\u001a\u00020#2\u0006\u00105\u001a\u00020\u0013H\u0016J\u0018\u00106\u001a\u00020\u00152\u0006\u00107\u001a\u00020#2\u0006\u00108\u001a\u00020\u0013H\u0016J\b\u00109\u001a\u00020\u0015H\u0016J\b\u0010:\u001a\u00020\u0015H\u0016J\b\u0010;\u001a\u00020\u0015H\u0016J8\u0010<\u001a\u00020\u00152\u0006\u0010+\u001a\u00020,2\u0006\u0010-\u001a\u00020.2\u0006\u00101\u001a\u00020,2\u0006\u00102\u001a\u00020.2\u0006\u0010=\u001a\u00020.2\u0006\u0010>\u001a\u00020.H\u0016J\u0018\u0010?\u001a\u00020\u00152\u0006\u00102\u001a\u00020.2\u0006\u0010=\u001a\u00020.H\u0016J\u0018\u0010@\u001a\u00020\u00152\u0006\u0010A\u001a\u00020.2\u0006\u0010B\u001a\u00020.H\u0002J\u0010\u0010C\u001a\u00020\u00152\u0006\u0010D\u001a\u00020#H\u0016J\b\u0010E\u001a\u00020\u0015H\u0016J\b\u0010F\u001a\u00020\u0015H\u0016J\b\u0010G\u001a\u00020\u0015H\u0016J\b\u0010H\u001a\u00020\u0015H\u0016J\b\u0010I\u001a\u00020\u0015H\u0016J\b\u0010J\u001a\u00020\u0015H\u0016J\u0010\u0010K\u001a\u00020\u00152\u0006\u0010L\u001a\u00020.H\u0016J\u0010\u0010M\u001a\u00020\u00152\u0006\u0010N\u001a\u00020#H\u0016J\b\u0010O\u001a\u00020\u0015H\u0016J \u0010P\u001a\u00020\u00152\u0006\u00107\u001a\u00020#2\u0006\u0010A\u001a\u00020.2\u0006\u0010Q\u001a\u00020,H\u0016J\b\u0010R\u001a\u00020\u0015H\u0016J\b\u0010S\u001a\u00020\u0015H\u0016J\b\u0010T\u001a\u00020\u0015H\u0014J\b\u0010U\u001a\u00020\u0015H\u0014J\b\u0010V\u001a\u00020\u0015H\u0002J\b\u0010W\u001a\u00020\u0015H\u0014J\b\u0010X\u001a\u00020\u0015H\u0002R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006["}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/paywall/activity/PaywallActivity;", "Lcom/lolaspeak/lolaspeak/components/LocalizedActivity;", "Lcom/lolaspeak/lolaspeak/modules/paywall/activity/PaywallActivityInput;", "<init>", "()V", "interactor", "Lcom/lolaspeak/lolaspeak/modules/paywall/interactor/PaywallInteractorInput;", "router", "Lcom/lolaspeak/lolaspeak/modules/paywall/router/PaywallRouterInput;", "binding", "Lcom/lolaspeak/lolaspeak/databinding/ActivityPaywallBinding;", "paywallOptionsModal", "Lcom/lolaspeak/lolaspeak/modules/paywall/components/PaywallOptionsModal;", "offerTimer", "Lcom/lolaspeak/lolaspeak/helpers/CountDownTimerHelper;", "videoPlayersStates", "", "Lcom/lolaspeak/lolaspeak/modules/paywall/activity/PaywallActivity$VideoPlayerState;", "isFirstStart", "", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "configure", "configureView", "setupBackPressedHandler", "displayFullPriceOfferScreen", "isFreeTrialAvailable", "isDualOptionPaywall", "hideLongPaywallScreens", "addVideoPlayer", "surfaceView", "Landroid/view/SurfaceView;", "videoResource", "", "displaySpecialOfferScreen", "displayBestOfferScreen", "showSpecialAndBestOffersCommonUI", "displayOfferTimer", "expiresMillis", "", "displayFullPriceOfferData", "shortOfferDuration", "Lcom/lolaspeak/lolaspeak/modules/paywall/model/OfferDuration;", "shortOfferPrice", "", "shortOfferPricePerMonthOrWeek", "shortOfferTrialPeriod", "longOfferDuration", "longOfferPrice", "longOfferPricePerMonthOrWeek", "longOfferTrialPeriod", "longSubscribeButtonText", "displayFreeTrialContinueButton", "trialPeriod", "longText", "displaySubscribeButton", "displayContinueButton", "displayNormalCloseButtons", "displaySpecialOfferData", "longOfferBasePrice", "longOfferPricePerMonth", "displayBestOfferData", "setSpecialAndBestOffersPrices", "price", "basePrice", "displayDiscountAnimation", "discount", "displayRepeatTap", "displayPaywallOptionsModal", "hidePaywallOptions", "displayTermsAndConditions", "displayPrivacyPolicy", "displayConfirmationAlert", "displaySuccessScreen", "successVideoUrl", "setActivityResult", "result", "closeActivity", "displayPriceAndDurationText", "offerDuration", "displayFirstPaywallClosedBroadcast", "displayLanguagesActivity", "onStop", "onStart", "updateVideoPlayersState", "onDestroy", "releaseBackgroundVideoPlayer", "Companion", "VideoPlayerState", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class PaywallActivity extends LocalizedActivity implements PaywallActivityInput {
    public static final String ACTIVITY_SOURCE_EXTRA = "ACTIVITY_SOURCE_EXTRA";
    public static final String EPISODE_NAME_EXTRA = "EPISODE_NAME_EXTRA";
    public static final String FIRST_PAYWALL_CLOSED_ACTION = "FIRST_PAYWALL_CLOSED_ACTION";
    private ActivityPaywallBinding binding;
    private PaywallInteractorInput interactor;
    private PaywallOptionsModal paywallOptionsModal;
    private PaywallRouterInput router;
    private final CountDownTimerHelper offerTimer = new CountDownTimerHelper();
    private final List<VideoPlayerState> videoPlayersStates = new ArrayList();
    private boolean isFirstStart = true;

    /* compiled from: PaywallActivity.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[OfferDuration.values().length];
            try {
                iArr[OfferDuration.THREE_MONTH.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[OfferDuration.ANNUAL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[OfferDuration.WEEKLY.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[OfferDuration.MONTHLY.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void displayConfirmationAlert$lambda$1(DialogInterface dialogInterface, int i) {
    }

    @Override // com.lolaspeak.lolaspeak.components.LocalizedActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ActivityPaywallBinding inflate = ActivityPaywallBinding.inflate(getLayoutInflater());
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        this.binding = inflate;
        PaywallInteractorInput paywallInteractorInput = null;
        if (inflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            inflate = null;
        }
        setContentView(inflate.getRoot());
        PaywallConfigurator.INSTANCE.configure(this);
        configureView();
        PaywallInteractorInput paywallInteractorInput2 = this.interactor;
        if (paywallInteractorInput2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
        } else {
            paywallInteractorInput = paywallInteractorInput2;
        }
        paywallInteractorInput.initialize();
    }

    public final void configure(PaywallInteractorInput interactor, PaywallRouterInput router) {
        Intrinsics.checkNotNullParameter(interactor, "interactor");
        Intrinsics.checkNotNullParameter(router, "router");
        this.interactor = interactor;
        this.router = router;
    }

    private final void configureView() {
        final ActivityPaywallBinding activityPaywallBinding = this.binding;
        if (activityPaywallBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityPaywallBinding = null;
        }
        activityPaywallBinding.contentScrollView.setOnScrollChangeListener(new View.OnScrollChangeListener() { // from class: com.lolaspeak.lolaspeak.modules.paywall.activity.PaywallActivity$$ExternalSyntheticLambda0
            @Override // android.view.View.OnScrollChangeListener
            public final void onScrollChange(View view, int i, int i2, int i3, int i4) {
                PaywallActivity.configureView$lambda$0$0(PaywallActivity.this, view, i, i2, i3, i4);
            }
        });
        ConstraintLayout root = activityPaywallBinding.mainOfferScreen.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        ConstraintLayout constraintLayout = root;
        ViewGroup.LayoutParams layoutParams = constraintLayout.getLayoutParams();
        if (layoutParams != null) {
            PaywallActivity paywallActivity = this;
            layoutParams.height = ContextExtKt.getFullScreenSize(paywallActivity).getHeight();
            constraintLayout.setLayoutParams(layoutParams);
            EdgeToEdgeConstraintLayout root2 = activityPaywallBinding.trialGuideScreen.getRoot();
            Intrinsics.checkNotNullExpressionValue(root2, "getRoot(...)");
            EdgeToEdgeConstraintLayout edgeToEdgeConstraintLayout = root2;
            ViewGroup.LayoutParams layoutParams2 = edgeToEdgeConstraintLayout.getLayoutParams();
            if (layoutParams2 != null) {
                layoutParams2.height = ContextExtKt.getFullScreenSize(paywallActivity).getHeight();
                edgeToEdgeConstraintLayout.setLayoutParams(layoutParams2);
                TextView specialOfferBasePrice = activityPaywallBinding.mainOfferScreen.specialOfferScreen.specialOfferBasePrice;
                Intrinsics.checkNotNullExpressionValue(specialOfferBasePrice, "specialOfferBasePrice");
                TextViewExtKt.strikeThrough(specialOfferBasePrice);
                activityPaywallBinding.mainOfferScreen.closeButton.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.paywall.activity.PaywallActivity$$ExternalSyntheticLambda1
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        PaywallActivity.configureView$lambda$0$3(PaywallActivity.this, view);
                    }
                });
                activityPaywallBinding.trialGuideScreen.closeButtonTrialGuide.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.paywall.activity.PaywallActivity$$ExternalSyntheticLambda2
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        PaywallActivity.configureView$lambda$0$4(PaywallActivity.this, view);
                    }
                });
                activityPaywallBinding.mainOfferScreen.continueButton.setBackground(BackgroundFactory.primaryButton$default(BackgroundFactory.INSTANCE, paywallActivity, 0.0f, 0.0f, 6, null));
                activityPaywallBinding.mainOfferScreen.continueButton.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.paywall.activity.PaywallActivity$$ExternalSyntheticLambda3
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        PaywallActivity.configureView$lambda$0$5(PaywallActivity.this, view);
                    }
                });
                activityPaywallBinding.mainOfferScreen.allPlansTextView.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.paywall.activity.PaywallActivity$$ExternalSyntheticLambda4
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        PaywallActivity.configureView$lambda$0$6(PaywallActivity.this, view);
                    }
                });
                activityPaywallBinding.mainOfferScreen.termsTextView.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.paywall.activity.PaywallActivity$$ExternalSyntheticLambda5
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        PaywallActivity.configureView$lambda$0$7(PaywallActivity.this, view);
                    }
                });
                activityPaywallBinding.mainOfferScreen.conditionsTextView.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.paywall.activity.PaywallActivity$$ExternalSyntheticLambda6
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        PaywallActivity.configureView$lambda$0$8(PaywallActivity.this, view);
                    }
                });
                activityPaywallBinding.mainOfferScreen.fullPriceOfferScreen.paywallTrialOptions.onOptionClick(new Function1() { // from class: com.lolaspeak.lolaspeak.modules.paywall.activity.PaywallActivity$$ExternalSyntheticLambda7
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        Unit configureView$lambda$0$9;
                        configureView$lambda$0$9 = PaywallActivity.configureView$lambda$0$9(PaywallActivity.this, activityPaywallBinding, (OfferDuration) obj);
                        return configureView$lambda$0$9;
                    }
                });
                activityPaywallBinding.trialGuideScreen.continueButton.setBackground(BackgroundFactory.primaryButton$default(BackgroundFactory.INSTANCE, paywallActivity, 0.0f, 0.0f, 6, null));
                activityPaywallBinding.trialGuideScreen.continueButton.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.paywall.activity.PaywallActivity$$ExternalSyntheticLambda8
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        PaywallActivity.configureView$lambda$0$10(PaywallActivity.this, view);
                    }
                });
                activityPaywallBinding.trialGuideScreen.allPlansTextView.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.paywall.activity.PaywallActivity$$ExternalSyntheticLambda9
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        PaywallActivity.configureView$lambda$0$11(PaywallActivity.this, view);
                    }
                });
                activityPaywallBinding.trialGuideScreen.termsTextView.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.paywall.activity.PaywallActivity$$ExternalSyntheticLambda11
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        PaywallActivity.configureView$lambda$0$12(PaywallActivity.this, view);
                    }
                });
                activityPaywallBinding.trialGuideScreen.conditionsTextView.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.paywall.activity.PaywallActivity$$ExternalSyntheticLambda14
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        PaywallActivity.configureView$lambda$0$13(PaywallActivity.this, view);
                    }
                });
                activityPaywallBinding.trialGuideScreen.fullPriceOfferScreen.paywallTrialOptions.onOptionClick(new Function1() { // from class: com.lolaspeak.lolaspeak.modules.paywall.activity.PaywallActivity$$ExternalSyntheticLambda15
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        Unit configureView$lambda$0$14;
                        configureView$lambda$0$14 = PaywallActivity.configureView$lambda$0$14(PaywallActivity.this, activityPaywallBinding, (OfferDuration) obj);
                        return configureView$lambda$0$14;
                    }
                });
                activityPaywallBinding.successScreen.setOnStartButtonClickListener(new Function0() { // from class: com.lolaspeak.lolaspeak.modules.paywall.activity.PaywallActivity$$ExternalSyntheticLambda16
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit configureView$lambda$0$15;
                        configureView$lambda$0$15 = PaywallActivity.configureView$lambda$0$15(PaywallActivity.this);
                        return configureView$lambda$0$15;
                    }
                });
                activityPaywallBinding.successScreen.setOnVideoCompletionListener(new Function0() { // from class: com.lolaspeak.lolaspeak.modules.paywall.activity.PaywallActivity$$ExternalSyntheticLambda17
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        Unit configureView$lambda$0$16;
                        configureView$lambda$0$16 = PaywallActivity.configureView$lambda$0$16(PaywallActivity.this);
                        return configureView$lambda$0$16;
                    }
                });
                PaywallActivity paywallActivity2 = this;
                getSupportFragmentManager().setFragmentResultListener(PaywallOptionsModal.OFFER_DURATION_RESULT_KEY, paywallActivity2, new FragmentResultListener() { // from class: com.lolaspeak.lolaspeak.modules.paywall.activity.PaywallActivity$$ExternalSyntheticLambda18
                    @Override // androidx.fragment.app.FragmentResultListener
                    public final void onFragmentResult(String str, Bundle bundle) {
                        PaywallActivity.configureView$lambda$1(PaywallActivity.this, str, bundle);
                    }
                });
                getSupportFragmentManager().setFragmentResultListener(PaywallOptionsModal.TERMS_RESULT_KEY, paywallActivity2, new FragmentResultListener() { // from class: com.lolaspeak.lolaspeak.modules.paywall.activity.PaywallActivity$$ExternalSyntheticLambda19
                    @Override // androidx.fragment.app.FragmentResultListener
                    public final void onFragmentResult(String str, Bundle bundle) {
                        PaywallActivity.configureView$lambda$2(PaywallActivity.this, str, bundle);
                    }
                });
                getSupportFragmentManager().setFragmentResultListener(PaywallOptionsModal.PRIVACY_RESULT_KEY, paywallActivity2, new FragmentResultListener() { // from class: com.lolaspeak.lolaspeak.modules.paywall.activity.PaywallActivity$$ExternalSyntheticLambda20
                    @Override // androidx.fragment.app.FragmentResultListener
                    public final void onFragmentResult(String str, Bundle bundle) {
                        PaywallActivity.configureView$lambda$3(PaywallActivity.this, str, bundle);
                    }
                });
                getSupportFragmentManager().setFragmentResultListener("CONTINUE_RESULT_KEY", paywallActivity2, new FragmentResultListener() { // from class: com.lolaspeak.lolaspeak.modules.paywall.activity.PaywallActivity$$ExternalSyntheticLambda21
                    @Override // androidx.fragment.app.FragmentResultListener
                    public final void onFragmentResult(String str, Bundle bundle) {
                        PaywallActivity.configureView$lambda$4(PaywallActivity.this, str, bundle);
                    }
                });
                setupBackPressedHandler();
                return;
            }
            throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
        }
        throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void configureView$lambda$0$0(PaywallActivity paywallActivity, View view, int i, int i2, int i3, int i4) {
        paywallActivity.updateVideoPlayersState();
        PaywallInteractorInput paywallInteractorInput = paywallActivity.interactor;
        if (paywallInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            paywallInteractorInput = null;
        }
        paywallInteractorInput.onScroll();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void configureView$lambda$0$3(PaywallActivity paywallActivity, View view) {
        PaywallInteractorInput paywallInteractorInput = paywallActivity.interactor;
        if (paywallInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            paywallInteractorInput = null;
        }
        paywallInteractorInput.closeButtonClick();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void configureView$lambda$0$4(PaywallActivity paywallActivity, View view) {
        PaywallInteractorInput paywallInteractorInput = paywallActivity.interactor;
        if (paywallInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            paywallInteractorInput = null;
        }
        paywallInteractorInput.closeButtonClick();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void configureView$lambda$0$5(PaywallActivity paywallActivity, View view) {
        Intrinsics.checkNotNull(view);
        ViewExtKt.performHapticFeedback(view);
        PaywallInteractorInput paywallInteractorInput = paywallActivity.interactor;
        PaywallInteractorInput paywallInteractorInput2 = null;
        if (paywallInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            paywallInteractorInput = null;
        }
        paywallInteractorInput.resetOfferDuration();
        PaywallInteractorInput paywallInteractorInput3 = paywallActivity.interactor;
        if (paywallInteractorInput3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
        } else {
            paywallInteractorInput2 = paywallInteractorInput3;
        }
        paywallInteractorInput2.requestPayment(paywallActivity);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void configureView$lambda$0$6(PaywallActivity paywallActivity, View view) {
        Intrinsics.checkNotNull(view);
        ViewExtKt.performHapticFeedback(view);
        PaywallInteractorInput paywallInteractorInput = paywallActivity.interactor;
        if (paywallInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            paywallInteractorInput = null;
        }
        paywallInteractorInput.requestPaywallOptionsModal();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void configureView$lambda$0$7(PaywallActivity paywallActivity, View view) {
        Intrinsics.checkNotNull(view);
        ViewExtKt.performHapticFeedback(view);
        PaywallInteractorInput paywallInteractorInput = paywallActivity.interactor;
        if (paywallInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            paywallInteractorInput = null;
        }
        paywallInteractorInput.requestTermsAndConditions();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void configureView$lambda$0$8(PaywallActivity paywallActivity, View view) {
        Intrinsics.checkNotNull(view);
        ViewExtKt.performHapticFeedback(view);
        PaywallInteractorInput paywallInteractorInput = paywallActivity.interactor;
        if (paywallInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            paywallInteractorInput = null;
        }
        paywallInteractorInput.requestPrivacyPolicy();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit configureView$lambda$0$9(PaywallActivity paywallActivity, ActivityPaywallBinding activityPaywallBinding, OfferDuration offerDuration) {
        Intrinsics.checkNotNullParameter(offerDuration, "offerDuration");
        PaywallInteractorInput paywallInteractorInput = paywallActivity.interactor;
        PaywallInteractorInput paywallInteractorInput2 = null;
        if (paywallInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            paywallInteractorInput = null;
        }
        paywallInteractorInput.requestOfferByDuration(offerDuration);
        PaywallInteractorInput paywallInteractorInput3 = paywallActivity.interactor;
        if (paywallInteractorInput3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
        } else {
            paywallInteractorInput2 = paywallInteractorInput3;
        }
        paywallInteractorInput2.requestPriceAndDurationTextUpdate(offerDuration);
        activityPaywallBinding.trialGuideScreen.fullPriceOfferScreen.paywallTrialOptions.selectOfferDuration(offerDuration);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void configureView$lambda$0$10(PaywallActivity paywallActivity, View view) {
        Intrinsics.checkNotNull(view);
        ViewExtKt.performHapticFeedback(view);
        PaywallInteractorInput paywallInteractorInput = paywallActivity.interactor;
        PaywallInteractorInput paywallInteractorInput2 = null;
        if (paywallInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            paywallInteractorInput = null;
        }
        paywallInteractorInput.resetOfferDuration();
        PaywallInteractorInput paywallInteractorInput3 = paywallActivity.interactor;
        if (paywallInteractorInput3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
        } else {
            paywallInteractorInput2 = paywallInteractorInput3;
        }
        paywallInteractorInput2.requestPayment(paywallActivity);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void configureView$lambda$0$11(PaywallActivity paywallActivity, View view) {
        Intrinsics.checkNotNull(view);
        ViewExtKt.performHapticFeedback(view);
        PaywallInteractorInput paywallInteractorInput = paywallActivity.interactor;
        if (paywallInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            paywallInteractorInput = null;
        }
        paywallInteractorInput.requestPaywallOptionsModal();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void configureView$lambda$0$12(PaywallActivity paywallActivity, View view) {
        Intrinsics.checkNotNull(view);
        ViewExtKt.performHapticFeedback(view);
        PaywallInteractorInput paywallInteractorInput = paywallActivity.interactor;
        if (paywallInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            paywallInteractorInput = null;
        }
        paywallInteractorInput.requestTermsAndConditions();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void configureView$lambda$0$13(PaywallActivity paywallActivity, View view) {
        Intrinsics.checkNotNull(view);
        ViewExtKt.performHapticFeedback(view);
        PaywallInteractorInput paywallInteractorInput = paywallActivity.interactor;
        if (paywallInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            paywallInteractorInput = null;
        }
        paywallInteractorInput.requestPrivacyPolicy();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit configureView$lambda$0$14(PaywallActivity paywallActivity, ActivityPaywallBinding activityPaywallBinding, OfferDuration offerDuration) {
        Intrinsics.checkNotNullParameter(offerDuration, "offerDuration");
        PaywallInteractorInput paywallInteractorInput = paywallActivity.interactor;
        PaywallInteractorInput paywallInteractorInput2 = null;
        if (paywallInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            paywallInteractorInput = null;
        }
        paywallInteractorInput.requestOfferByDuration(offerDuration);
        PaywallInteractorInput paywallInteractorInput3 = paywallActivity.interactor;
        if (paywallInteractorInput3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
        } else {
            paywallInteractorInput2 = paywallInteractorInput3;
        }
        paywallInteractorInput2.requestPriceAndDurationTextUpdate(offerDuration);
        activityPaywallBinding.mainOfferScreen.fullPriceOfferScreen.paywallTrialOptions.selectOfferDuration(offerDuration);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit configureView$lambda$0$15(PaywallActivity paywallActivity) {
        PaywallInteractorInput paywallInteractorInput = paywallActivity.interactor;
        if (paywallInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            paywallInteractorInput = null;
        }
        paywallInteractorInput.requestClose();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit configureView$lambda$0$16(PaywallActivity paywallActivity) {
        PaywallInteractorInput paywallInteractorInput = paywallActivity.interactor;
        if (paywallInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            paywallInteractorInput = null;
        }
        paywallInteractorInput.requestClose();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void configureView$lambda$1(PaywallActivity paywallActivity, String str, Bundle bundle) {
        Intrinsics.checkNotNullParameter(str, "<unused var>");
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        Serializable serializable = bundle.getSerializable(PaywallOptionsModal.OFFER_DURATION_PARAM);
        PaywallInteractorInput paywallInteractorInput = null;
        OfferDuration offerDuration = serializable instanceof OfferDuration ? (OfferDuration) serializable : null;
        if (offerDuration == null) {
            offerDuration = OfferDuration.ANNUAL;
        }
        PaywallInteractorInput paywallInteractorInput2 = paywallActivity.interactor;
        if (paywallInteractorInput2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
        } else {
            paywallInteractorInput = paywallInteractorInput2;
        }
        paywallInteractorInput.requestOfferByDuration(offerDuration);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void configureView$lambda$2(PaywallActivity paywallActivity, String str, Bundle bundle) {
        Intrinsics.checkNotNullParameter(str, "<unused var>");
        Intrinsics.checkNotNullParameter(bundle, "<unused var>");
        PaywallInteractorInput paywallInteractorInput = paywallActivity.interactor;
        if (paywallInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            paywallInteractorInput = null;
        }
        paywallInteractorInput.requestTermsAndConditions();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void configureView$lambda$3(PaywallActivity paywallActivity, String str, Bundle bundle) {
        Intrinsics.checkNotNullParameter(str, "<unused var>");
        Intrinsics.checkNotNullParameter(bundle, "<unused var>");
        PaywallInteractorInput paywallInteractorInput = paywallActivity.interactor;
        if (paywallInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            paywallInteractorInput = null;
        }
        paywallInteractorInput.requestPrivacyPolicy();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void configureView$lambda$4(PaywallActivity paywallActivity, String str, Bundle bundle) {
        Intrinsics.checkNotNullParameter(str, "<unused var>");
        Intrinsics.checkNotNullParameter(bundle, "<unused var>");
        PaywallInteractorInput paywallInteractorInput = paywallActivity.interactor;
        if (paywallInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            paywallInteractorInput = null;
        }
        paywallInteractorInput.requestPayment(paywallActivity);
    }

    private final void setupBackPressedHandler() {
        getOnBackPressedDispatcher().addCallback(this, new OnBackPressedCallback() { // from class: com.lolaspeak.lolaspeak.modules.paywall.activity.PaywallActivity$setupBackPressedHandler$1
            @Override // androidx.activity.OnBackPressedCallback
            public void handleOnBackPressed() {
            }
        });
    }

    @Override // com.lolaspeak.lolaspeak.modules.paywall.activity.PaywallActivityInput
    public void displayFullPriceOfferScreen(boolean isFreeTrialAvailable, boolean isDualOptionPaywall) {
        ActivityPaywallBinding activityPaywallBinding = this.binding;
        if (activityPaywallBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityPaywallBinding = null;
        }
        activityPaywallBinding.mainOfferScreen.specialOfferScreenBg.setVisibility(8);
        activityPaywallBinding.mainOfferScreen.specialOfferScreen.getRoot().setVisibility(8);
        if (isFreeTrialAvailable) {
            activityPaywallBinding.mainOfferScreen.fullPriceOfferScreen.paywallTrialOptions.showBestOfferLabel(true);
            TextView cheaperThanTutorText = activityPaywallBinding.mainOfferScreen.fullPriceOfferScreen.cheaperThanTutorText;
            Intrinsics.checkNotNullExpressionValue(cheaperThanTutorText, "cheaperThanTutorText");
            cheaperThanTutorText.setVisibility(0);
            SwitchCompat notificationSwitch = activityPaywallBinding.mainOfferScreen.fullPriceOfferScreen.notificationSwitch;
            Intrinsics.checkNotNullExpressionValue(notificationSwitch, "notificationSwitch");
            notificationSwitch.setVisibility(0);
            PaywallActivity paywallActivity = this;
            activityPaywallBinding.mainOfferScreen.fullPriceOfferScreen.notificationSwitch.setBackground(BackgroundFactory.INSTANCE.secondaryButton(paywallActivity, 28.0f, 1.0f));
            ConstraintLayout trialPromoAnimationContainer = activityPaywallBinding.mainOfferScreen.fullPriceOfferScreen.trialPromoAnimationContainer;
            Intrinsics.checkNotNullExpressionValue(trialPromoAnimationContainer, "trialPromoAnimationContainer");
            ConstraintLayout constraintLayout = trialPromoAnimationContainer;
            ViewGroup.LayoutParams layoutParams = constraintLayout.getLayoutParams();
            if (layoutParams != null) {
                layoutParams.height = UIHelper.dip2px(paywallActivity, 170.0f);
                constraintLayout.setLayoutParams(layoutParams);
                int dip2px = UIHelper.dip2px(paywallActivity, 223.0f);
                activityPaywallBinding.mainOfferScreen.fullPriceOfferScreen.trialPromoAnimation.setDrawableHeight(dip2px);
                AutoScrollingImageView trialPromoAnimation = activityPaywallBinding.mainOfferScreen.fullPriceOfferScreen.trialPromoAnimation;
                Intrinsics.checkNotNullExpressionValue(trialPromoAnimation, "trialPromoAnimation");
                AutoScrollingImageView autoScrollingImageView = trialPromoAnimation;
                ViewGroup.LayoutParams layoutParams2 = autoScrollingImageView.getLayoutParams();
                if (layoutParams2 != null) {
                    layoutParams2.height = dip2px;
                    autoScrollingImageView.setLayoutParams(layoutParams2);
                    activityPaywallBinding.mainOfferScreen.fullPriceOfferScreen.paywallTrialGuideTitle.setTextSize(1, 28.0f);
                    activityPaywallBinding.mainOfferScreen.fullPriceOfferScreen.paywallTrialGuideTitle.setLineHeight(UIHelper.dip2px(paywallActivity, 34.0f));
                    if (isDualOptionPaywall) {
                        activityPaywallBinding.mainOfferScreen.allPlansTextView.setVisibility(8);
                        activityPaywallBinding.trialGuideScreen.allPlansTextView.setVisibility(8);
                        activityPaywallBinding.mainOfferScreen.fullPriceOfferScreen.paywallTrialOptions.setVisibility(0);
                        activityPaywallBinding.trialGuideScreen.fullPriceOfferScreen.paywallTrialOptions.setVisibility(0);
                    }
                    activityPaywallBinding.mainOfferScreen.fullPriceOfferScreen.trialGuideContainer.setVisibility(8);
                    activityPaywallBinding.mainOfferScreen.backgroundVideoSurfaceView.setVisibility(8);
                    activityPaywallBinding.mainOfferScreen.backgroundVideoOverlay.setVisibility(8);
                    activityPaywallBinding.mainOfferScreen.fullPriceOfferScreen.trialPromoAnimationContainer.setVisibility(0);
                    activityPaywallBinding.mainOfferScreen.getRoot().setBackgroundResource(R.drawable.background_paywall_free_trial);
                    Drawable drawable = AppCompatResources.getDrawable(paywallActivity, R.drawable.paywall_trial_long_image);
                    if (drawable != null) {
                        activityPaywallBinding.mainOfferScreen.fullPriceOfferScreen.trialPromoAnimation.setDrawable(drawable);
                        activityPaywallBinding.mainOfferScreen.fullPriceOfferScreen.trialPromoAnimation.play();
                    }
                    activityPaywallBinding.mainOfferScreen.fullPriceOfferScreen.paywallTrialGuideTitle.setText(R.string.paywall_free_trial_guide);
                    SurfaceView interactiveVideoSurfaceView = activityPaywallBinding.videoClipsScreen.interactiveVideoSurfaceView;
                    Intrinsics.checkNotNullExpressionValue(interactiveVideoSurfaceView, "interactiveVideoSurfaceView");
                    addVideoPlayer(interactiveVideoSurfaceView, R.raw.paywall_episodes_video);
                    SurfaceView pronunciationPracticeSurfaceView = activityPaywallBinding.videoClipsScreen.pronunciationPracticeSurfaceView;
                    Intrinsics.checkNotNullExpressionValue(pronunciationPracticeSurfaceView, "pronunciationPracticeSurfaceView");
                    addVideoPlayer(pronunciationPracticeSurfaceView, R.raw.paywall_pronunciation_video);
                    SurfaceView speakingPracticeSurfaceView = activityPaywallBinding.videoClipsScreen.speakingPracticeSurfaceView;
                    Intrinsics.checkNotNullExpressionValue(speakingPracticeSurfaceView, "speakingPracticeSurfaceView");
                    addVideoPlayer(speakingPracticeSurfaceView, R.raw.paywall_chats_video);
                    return;
                }
                throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
            }
            throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
        }
        activityPaywallBinding.mainOfferScreen.fullPriceOfferScreen.trialGuideContainer.setVisibility(8);
        activityPaywallBinding.mainOfferScreen.fullPriceOfferScreen.paywallTrialGuideTitle.setText(R.string.common_subscribe);
        activityPaywallBinding.mainOfferScreen.closeButton.setImageResource(R.drawable.ic_close_glassy);
        SurfaceView backgroundVideoSurfaceView = activityPaywallBinding.mainOfferScreen.backgroundVideoSurfaceView;
        Intrinsics.checkNotNullExpressionValue(backgroundVideoSurfaceView, "backgroundVideoSurfaceView");
        addVideoPlayer(backgroundVideoSurfaceView, R.raw.paywall_background_video);
        VideoPlayerState videoPlayerState = (VideoPlayerState) CollectionsKt.firstOrNull((List) this.videoPlayersStates);
        if (videoPlayerState != null) {
            videoPlayerState.getPlayer().play();
            videoPlayerState.setPlaying(true);
        }
        ConstraintLayout root = activityPaywallBinding.mainOfferScreen.fullPriceOfferScreen.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        ConstraintLayout constraintLayout2 = root;
        ViewGroup.LayoutParams layoutParams3 = constraintLayout2.getLayoutParams();
        if (layoutParams3 != null) {
            ConstraintLayout.LayoutParams layoutParams4 = (ConstraintLayout.LayoutParams) layoutParams3;
            layoutParams4.topToTop = -1;
            constraintLayout2.setLayoutParams(layoutParams4);
            TextView paywallTrialGuideTitle = activityPaywallBinding.mainOfferScreen.fullPriceOfferScreen.paywallTrialGuideTitle;
            Intrinsics.checkNotNullExpressionValue(paywallTrialGuideTitle, "paywallTrialGuideTitle");
            TextView textView = paywallTrialGuideTitle;
            ViewGroup.LayoutParams layoutParams5 = textView.getLayoutParams();
            if (layoutParams5 != null) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams5;
                PaywallActivity paywallActivity2 = this;
                marginLayoutParams.bottomMargin = UIHelper.dip2px(paywallActivity2, 32.0f);
                textView.setLayoutParams(marginLayoutParams);
                TextView priceTextView = activityPaywallBinding.mainOfferScreen.fullPriceOfferScreen.priceTextView;
                Intrinsics.checkNotNullExpressionValue(priceTextView, "priceTextView");
                TextView textView2 = priceTextView;
                ViewGroup.LayoutParams layoutParams6 = textView2.getLayoutParams();
                if (layoutParams6 != null) {
                    ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams6;
                    marginLayoutParams2.bottomMargin = UIHelper.dip2px(paywallActivity2, 40.0f);
                    textView2.setLayoutParams(marginLayoutParams2);
                    hideLongPaywallScreens();
                    return;
                }
                throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            }
            throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        }
        throw new NullPointerException("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
    }

    private final void hideLongPaywallScreens() {
        ActivityPaywallBinding activityPaywallBinding = this.binding;
        if (activityPaywallBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityPaywallBinding = null;
        }
        activityPaywallBinding.nextLevelScreen.getRoot().setVisibility(8);
        activityPaywallBinding.videoClipsScreen.getRoot().setVisibility(8);
        activityPaywallBinding.palmsAndStarsScreen.getRoot().setVisibility(8);
        activityPaywallBinding.trialGuideScreen.getRoot().setVisibility(8);
    }

    private final void addVideoPlayer(SurfaceView surfaceView, int videoResource) {
        MediaItem fromUri = MediaItem.fromUri(new Uri.Builder().scheme("android.resource").path(String.valueOf(videoResource)).build());
        Intrinsics.checkNotNullExpressionValue(fromUri, "fromUri(...)");
        ExoPlayer create = ExoPlayerFactory.INSTANCE.create(this);
        create.setVideoSurfaceView(surfaceView);
        create.setRepeatMode(1);
        create.setPlayWhenReady(false);
        create.setVolume(0.0f);
        create.setMediaItem(fromUri);
        create.prepare();
        this.videoPlayersStates.add(new VideoPlayerState(create, surfaceView, false, 4, null));
    }

    @Override // com.lolaspeak.lolaspeak.modules.paywall.activity.PaywallActivityInput
    public void displaySpecialOfferScreen() {
        showSpecialAndBestOffersCommonUI();
        ActivityPaywallBinding activityPaywallBinding = this.binding;
        if (activityPaywallBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityPaywallBinding = null;
        }
        PaywallOfferScreenBinding paywallOfferScreenBinding = activityPaywallBinding.mainOfferScreen;
        paywallOfferScreenBinding.specialOfferScreen.specialOfferTitle.setText(R.string.paywall_special_offer_for_you);
        paywallOfferScreenBinding.specialOfferScreenBg.setImageResource(R.drawable.paywall_special_offer_bg);
        paywallOfferScreenBinding.allPlansTextView.setVisibility(0);
    }

    @Override // com.lolaspeak.lolaspeak.modules.paywall.activity.PaywallActivityInput
    public void displayBestOfferScreen() {
        showSpecialAndBestOffersCommonUI();
        ActivityPaywallBinding activityPaywallBinding = this.binding;
        if (activityPaywallBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityPaywallBinding = null;
        }
        PaywallOfferScreenBinding paywallOfferScreenBinding = activityPaywallBinding.mainOfferScreen;
        paywallOfferScreenBinding.specialOfferScreen.specialOfferTitle.setText(R.string.paywall_one_time_offer);
        paywallOfferScreenBinding.specialOfferScreenBg.setImageResource(R.drawable.paywall_best_offer_bg);
        paywallOfferScreenBinding.allPlansTextView.setVisibility(8);
    }

    private final void showSpecialAndBestOffersCommonUI() {
        hideLongPaywallScreens();
        ActivityPaywallBinding activityPaywallBinding = this.binding;
        if (activityPaywallBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityPaywallBinding = null;
        }
        PaywallOfferScreenBinding paywallOfferScreenBinding = activityPaywallBinding.mainOfferScreen;
        paywallOfferScreenBinding.backgroundVideoSurfaceView.setVisibility(8);
        paywallOfferScreenBinding.backgroundVideoOverlay.setVisibility(8);
        paywallOfferScreenBinding.fullPriceOfferScreen.getRoot().setVisibility(8);
        paywallOfferScreenBinding.specialOfferScreen.offerEndsView.setVisibility(8);
        paywallOfferScreenBinding.getRoot().setVisibility(0);
        paywallOfferScreenBinding.specialOfferScreen.getRoot().setVisibility(0);
        paywallOfferScreenBinding.continueButton.setText(R.string.common_continue);
    }

    @Override // com.lolaspeak.lolaspeak.modules.paywall.activity.PaywallActivityInput
    public void displayOfferTimer(long expiresMillis) {
        ActivityPaywallBinding activityPaywallBinding = this.binding;
        if (activityPaywallBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityPaywallBinding = null;
        }
        activityPaywallBinding.mainOfferScreen.specialOfferScreen.offerEndsView.setVisibility(0);
        this.offerTimer.setOnTickListener(new Function4() { // from class: com.lolaspeak.lolaspeak.modules.paywall.activity.PaywallActivity$$ExternalSyntheticLambda10
            @Override // kotlin.jvm.functions.Function4
            public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                Unit displayOfferTimer$lambda$0;
                displayOfferTimer$lambda$0 = PaywallActivity.displayOfferTimer$lambda$0(PaywallActivity.this, (String) obj, (String) obj2, (String) obj3, ((Boolean) obj4).booleanValue());
                return displayOfferTimer$lambda$0;
            }
        });
        this.offerTimer.start(expiresMillis - System.currentTimeMillis(), 1800000L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit displayOfferTimer$lambda$0(PaywallActivity paywallActivity, String hours, String minutes, String seconds, boolean z) {
        Intrinsics.checkNotNullParameter(hours, "hours");
        Intrinsics.checkNotNullParameter(minutes, "minutes");
        Intrinsics.checkNotNullParameter(seconds, "seconds");
        String str = hours + Constants.SUBS_ID_BASE_PLAN_ID_SEPARATOR + minutes + Constants.SUBS_ID_BASE_PLAN_ID_SEPARATOR + seconds;
        String string = paywallActivity.getString(R.string.screen_winback_paywall_timer_label, new Object[]{str});
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        SpannableString spannableString = new SpannableString(string);
        if (z) {
            int indexOf$default = StringsKt.indexOf$default((CharSequence) spannableString, str, 0, false, 6, (Object) null);
            spannableString.setSpan(new ForegroundColorSpan(ContextCompat.getColor(paywallActivity, R.color.warnings_red)), indexOf$default, str.length() + indexOf$default, 33);
        }
        ActivityPaywallBinding activityPaywallBinding = paywallActivity.binding;
        if (activityPaywallBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityPaywallBinding = null;
        }
        activityPaywallBinding.mainOfferScreen.specialOfferScreen.offerEndsView.setText(spannableString, TextView.BufferType.SPANNABLE);
        return Unit.INSTANCE;
    }

    @Override // com.lolaspeak.lolaspeak.modules.paywall.activity.PaywallActivityInput
    public void displayFullPriceOfferData(OfferDuration shortOfferDuration, String shortOfferPrice, String shortOfferPricePerMonthOrWeek, int shortOfferTrialPeriod, OfferDuration longOfferDuration, String longOfferPrice, String longOfferPricePerMonthOrWeek, int longOfferTrialPeriod, boolean longSubscribeButtonText) {
        String quantityString;
        String str;
        Intrinsics.checkNotNullParameter(shortOfferDuration, "shortOfferDuration");
        Intrinsics.checkNotNullParameter(shortOfferPrice, "shortOfferPrice");
        Intrinsics.checkNotNullParameter(shortOfferPricePerMonthOrWeek, "shortOfferPricePerMonthOrWeek");
        Intrinsics.checkNotNullParameter(longOfferDuration, "longOfferDuration");
        Intrinsics.checkNotNullParameter(longOfferPrice, "longOfferPrice");
        Intrinsics.checkNotNullParameter(longOfferPricePerMonthOrWeek, "longOfferPricePerMonthOrWeek");
        this.paywallOptionsModal = PaywallOptionsModal.INSTANCE.newInstance(shortOfferDuration, shortOfferPrice, shortOfferPricePerMonthOrWeek, shortOfferTrialPeriod, longOfferDuration, longOfferPrice, "", longOfferPricePerMonthOrWeek, longOfferTrialPeriod, false, longSubscribeButtonText);
        int i = WhenMappings.$EnumSwitchMapping$0[longOfferDuration.ordinal()];
        if (i == 1) {
            quantityString = getResources().getQuantityString(R.plurals.common_plural_months, longOfferDuration.getDuration(), Integer.valueOf(longOfferDuration.getDuration()));
        } else if (i == 2) {
            quantityString = getResources().getQuantityString(R.plurals.common_plural_years_without_digits, longOfferDuration.getDuration());
        } else {
            quantityString = "";
        }
        Intrinsics.checkNotNull(quantityString);
        String str2 = longOfferPrice + " / " + quantityString;
        ActivityPaywallBinding activityPaywallBinding = null;
        if (longOfferTrialPeriod > 0) {
            String quantityString2 = getResources().getQuantityString(R.plurals.common_plural_days, longOfferTrialPeriod, Integer.valueOf(longOfferTrialPeriod));
            Intrinsics.checkNotNullExpressionValue(quantityString2, "getQuantityString(...)");
            String string = getResources().getString(R.string.paywall_some_days_free, quantityString2);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            String string2 = getResources().getString(R.string.paywall_then_price_per_period, str2);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            SpannableString spannableString = new SpannableString(string + " " + string2);
            SpannableString spannableString2 = spannableString;
            int indexOf$default = StringsKt.indexOf$default((CharSequence) spannableString2, string, 0, false, 6, (Object) null);
            spannableString.setSpan(new ForegroundColorSpan(ContextCompat.getColor(this, R.color.text_label01)), indexOf$default, string.length() + indexOf$default, 33);
            ActivityPaywallBinding activityPaywallBinding2 = this.binding;
            if (activityPaywallBinding2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityPaywallBinding2 = null;
            }
            activityPaywallBinding2.mainOfferScreen.fullPriceOfferScreen.priceTextView.setText(spannableString2);
            ActivityPaywallBinding activityPaywallBinding3 = this.binding;
            if (activityPaywallBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityPaywallBinding3 = null;
            }
            activityPaywallBinding3.trialGuideScreen.fullPriceOfferScreen.priceTextView.setText(spannableString2);
            ActivityPaywallBinding activityPaywallBinding4 = this.binding;
            if (activityPaywallBinding4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityPaywallBinding4 = null;
            }
            activityPaywallBinding4.mainOfferScreen.fullPriceOfferScreen.paywallTrialOptions.setOffersDurations(longOfferDuration, shortOfferDuration);
            ActivityPaywallBinding activityPaywallBinding5 = this.binding;
            if (activityPaywallBinding5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityPaywallBinding5 = null;
            }
            activityPaywallBinding5.trialGuideScreen.fullPriceOfferScreen.paywallTrialOptions.setOffersDurations(longOfferDuration, shortOfferDuration);
            ActivityPaywallBinding activityPaywallBinding6 = this.binding;
            if (activityPaywallBinding6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityPaywallBinding6 = null;
            }
            activityPaywallBinding6.mainOfferScreen.fullPriceOfferScreen.paywallTrialOptions.setPricePerMonthOrWeek(longOfferPricePerMonthOrWeek, shortOfferPricePerMonthOrWeek, shortOfferDuration);
            ActivityPaywallBinding activityPaywallBinding7 = this.binding;
            if (activityPaywallBinding7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                activityPaywallBinding = activityPaywallBinding7;
            }
            activityPaywallBinding.trialGuideScreen.fullPriceOfferScreen.paywallTrialOptions.setPricePerMonthOrWeek(longOfferPricePerMonthOrWeek, shortOfferPricePerMonthOrWeek, shortOfferDuration);
            return;
        }
        if (shortOfferDuration == OfferDuration.WEEKLY) {
            String quantityString3 = getResources().getQuantityString(R.plurals.common_plural_weeks_without_digits, 1);
            Intrinsics.checkNotNullExpressionValue(quantityString3, "getQuantityString(...)");
            str = longOfferPricePerMonthOrWeek + " / " + quantityString3;
        } else {
            String quantityString4 = getResources().getQuantityString(R.plurals.common_plural_months_without_digits, 1);
            Intrinsics.checkNotNullExpressionValue(quantityString4, "getQuantityString(...)");
            str = longOfferPricePerMonthOrWeek + " / " + quantityString4;
        }
        String string3 = getResources().getString(R.string.paywall_price_full, str2, str);
        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
        ActivityPaywallBinding activityPaywallBinding8 = this.binding;
        if (activityPaywallBinding8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityPaywallBinding8 = null;
        }
        String str3 = string3;
        activityPaywallBinding8.mainOfferScreen.fullPriceOfferScreen.priceTextView.setText(str3);
        ActivityPaywallBinding activityPaywallBinding9 = this.binding;
        if (activityPaywallBinding9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            activityPaywallBinding = activityPaywallBinding9;
        }
        activityPaywallBinding.trialGuideScreen.fullPriceOfferScreen.priceTextView.setText(str3);
    }

    @Override // com.lolaspeak.lolaspeak.modules.paywall.activity.PaywallActivityInput
    public void displayFreeTrialContinueButton(int trialPeriod, boolean longText) {
        String string;
        String quantityString = getResources().getQuantityString(R.plurals.common_plural_days, trialPeriod, Integer.valueOf(trialPeriod));
        Intrinsics.checkNotNullExpressionValue(quantityString, "getQuantityString(...)");
        if (longText) {
            string = getResources().getString(R.string.paywall_free_trial_purchase_button_long, quantityString);
        } else {
            string = getResources().getString(R.string.paywall_free_trial_purchase_button, quantityString);
        }
        Intrinsics.checkNotNull(string);
        ActivityPaywallBinding activityPaywallBinding = this.binding;
        ActivityPaywallBinding activityPaywallBinding2 = null;
        if (activityPaywallBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityPaywallBinding = null;
        }
        String str = string;
        activityPaywallBinding.mainOfferScreen.continueButton.setText(str);
        ActivityPaywallBinding activityPaywallBinding3 = this.binding;
        if (activityPaywallBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            activityPaywallBinding2 = activityPaywallBinding3;
        }
        activityPaywallBinding2.trialGuideScreen.continueButton.setText(str);
    }

    @Override // com.lolaspeak.lolaspeak.modules.paywall.activity.PaywallActivityInput
    public void displaySubscribeButton() {
        ActivityPaywallBinding activityPaywallBinding = this.binding;
        ActivityPaywallBinding activityPaywallBinding2 = null;
        if (activityPaywallBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityPaywallBinding = null;
        }
        activityPaywallBinding.mainOfferScreen.continueButton.setTextSize(1, 20.0f);
        ActivityPaywallBinding activityPaywallBinding3 = this.binding;
        if (activityPaywallBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityPaywallBinding3 = null;
        }
        activityPaywallBinding3.mainOfferScreen.continueButton.setText(R.string.common_subscribe);
        ActivityPaywallBinding activityPaywallBinding4 = this.binding;
        if (activityPaywallBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            activityPaywallBinding2 = activityPaywallBinding4;
        }
        activityPaywallBinding2.trialGuideScreen.continueButton.setText(R.string.common_subscribe);
    }

    @Override // com.lolaspeak.lolaspeak.modules.paywall.activity.PaywallActivityInput
    public void displayContinueButton() {
        ActivityPaywallBinding activityPaywallBinding = this.binding;
        ActivityPaywallBinding activityPaywallBinding2 = null;
        if (activityPaywallBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityPaywallBinding = null;
        }
        activityPaywallBinding.mainOfferScreen.continueButton.setText(R.string.common_continue);
        ActivityPaywallBinding activityPaywallBinding3 = this.binding;
        if (activityPaywallBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            activityPaywallBinding2 = activityPaywallBinding3;
        }
        activityPaywallBinding2.trialGuideScreen.continueButton.setText(R.string.common_continue);
    }

    @Override // com.lolaspeak.lolaspeak.modules.paywall.activity.PaywallActivityInput
    public void displayNormalCloseButtons() {
        ActivityPaywallBinding activityPaywallBinding = this.binding;
        ActivityPaywallBinding activityPaywallBinding2 = null;
        if (activityPaywallBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityPaywallBinding = null;
        }
        activityPaywallBinding.mainOfferScreen.closeButton.setImageResource(R.drawable.ic_close_glassy);
        ActivityPaywallBinding activityPaywallBinding3 = this.binding;
        if (activityPaywallBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            activityPaywallBinding2 = activityPaywallBinding3;
        }
        activityPaywallBinding2.trialGuideScreen.closeButtonTrialGuide.setVisibility(0);
    }

    @Override // com.lolaspeak.lolaspeak.modules.paywall.activity.PaywallActivityInput
    public void displaySpecialOfferData(OfferDuration shortOfferDuration, String shortOfferPrice, OfferDuration longOfferDuration, String longOfferPrice, String longOfferBasePrice, String longOfferPricePerMonth) {
        Intrinsics.checkNotNullParameter(shortOfferDuration, "shortOfferDuration");
        Intrinsics.checkNotNullParameter(shortOfferPrice, "shortOfferPrice");
        Intrinsics.checkNotNullParameter(longOfferDuration, "longOfferDuration");
        Intrinsics.checkNotNullParameter(longOfferPrice, "longOfferPrice");
        Intrinsics.checkNotNullParameter(longOfferBasePrice, "longOfferBasePrice");
        Intrinsics.checkNotNullParameter(longOfferPricePerMonth, "longOfferPricePerMonth");
        this.paywallOptionsModal = PaywallOptionsModal.INSTANCE.newInstance(shortOfferDuration, shortOfferPrice, shortOfferPrice, 0, longOfferDuration, longOfferPrice, longOfferBasePrice, longOfferPricePerMonth, 0, true, false);
        setSpecialAndBestOffersPrices(longOfferPrice, longOfferBasePrice);
    }

    @Override // com.lolaspeak.lolaspeak.modules.paywall.activity.PaywallActivityInput
    public void displayBestOfferData(String longOfferPrice, String longOfferBasePrice) {
        Intrinsics.checkNotNullParameter(longOfferPrice, "longOfferPrice");
        Intrinsics.checkNotNullParameter(longOfferBasePrice, "longOfferBasePrice");
        setSpecialAndBestOffersPrices(longOfferPrice, longOfferBasePrice);
    }

    private final void setSpecialAndBestOffersPrices(String price, String basePrice) {
        String quantityString = getResources().getQuantityString(R.plurals.common_plural_years_without_digits, 1);
        Intrinsics.checkNotNullExpressionValue(quantityString, "getQuantityString(...)");
        String str = price + DomExceptionUtils.SEPARATOR + quantityString;
        ActivityPaywallBinding activityPaywallBinding = this.binding;
        ActivityPaywallBinding activityPaywallBinding2 = null;
        if (activityPaywallBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityPaywallBinding = null;
        }
        activityPaywallBinding.mainOfferScreen.specialOfferScreen.specialOfferPrice.setText(str);
        ActivityPaywallBinding activityPaywallBinding3 = this.binding;
        if (activityPaywallBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            activityPaywallBinding2 = activityPaywallBinding3;
        }
        activityPaywallBinding2.mainOfferScreen.specialOfferScreen.specialOfferBasePrice.setText(basePrice);
    }

    @Override // com.lolaspeak.lolaspeak.modules.paywall.activity.PaywallActivityInput
    public void displayDiscountAnimation(int discount) {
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
            ActivityPaywallBinding activityPaywallBinding = this.binding;
            ActivityPaywallBinding activityPaywallBinding2 = null;
            if (activityPaywallBinding == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityPaywallBinding = null;
            }
            activityPaywallBinding.mainOfferScreen.specialOfferScreen.offerDiscountAnimation.setDrawable(drawable);
            ActivityPaywallBinding activityPaywallBinding3 = this.binding;
            if (activityPaywallBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                activityPaywallBinding2 = activityPaywallBinding3;
            }
            activityPaywallBinding2.mainOfferScreen.specialOfferScreen.offerDiscountAnimation.play();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.paywall.activity.PaywallActivityInput
    public void displayRepeatTap() {
        PaywallInteractorInput paywallInteractorInput = this.interactor;
        if (paywallInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            paywallInteractorInput = null;
        }
        paywallInteractorInput.requestPayment(this);
    }

    @Override // com.lolaspeak.lolaspeak.modules.paywall.activity.PaywallActivityInput
    public void displayPaywallOptionsModal() {
        PaywallOptionsModal paywallOptionsModal = this.paywallOptionsModal;
        if (paywallOptionsModal == null || !paywallOptionsModal.isAdded()) {
            PaywallInteractorInput paywallInteractorInput = this.interactor;
            if (paywallInteractorInput == null) {
                Intrinsics.throwUninitializedPropertyAccessException("interactor");
                paywallInteractorInput = null;
            }
            paywallInteractorInput.resetOfferDuration();
            PaywallOptionsModal paywallOptionsModal2 = this.paywallOptionsModal;
            if (paywallOptionsModal2 != null) {
                paywallOptionsModal2.show(getSupportFragmentManager(), PaywallOptionsModal.TAG);
            }
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.paywall.activity.PaywallActivityInput
    public void hidePaywallOptions() {
        PaywallOptionsModal paywallOptionsModal;
        PaywallOptionsModal paywallOptionsModal2 = this.paywallOptionsModal;
        if (paywallOptionsModal2 == null || !paywallOptionsModal2.isAdded() || (paywallOptionsModal = this.paywallOptionsModal) == null) {
            return;
        }
        paywallOptionsModal.dismiss();
    }

    @Override // com.lolaspeak.lolaspeak.modules.paywall.activity.PaywallActivityInput
    public void displayTermsAndConditions() {
        PaywallRouterInput paywallRouterInput = this.router;
        if (paywallRouterInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("router");
            paywallRouterInput = null;
        }
        paywallRouterInput.openTermsAndConditions();
    }

    @Override // com.lolaspeak.lolaspeak.modules.paywall.activity.PaywallActivityInput
    public void displayPrivacyPolicy() {
        PaywallRouterInput paywallRouterInput = this.router;
        if (paywallRouterInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("router");
            paywallRouterInput = null;
        }
        paywallRouterInput.openPrivacyPolicy();
    }

    @Override // com.lolaspeak.lolaspeak.modules.paywall.activity.PaywallActivityInput
    public void displayConfirmationAlert() {
        AlertDialog create = new AlertDialog.Builder(this, R.style.Dialog).setMessage(R.string.paywall_one_time_offer_close_confirmation).setCancelable(false).setPositiveButton(R.string.paywall_close_the_discount, new DialogInterface.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.paywall.activity.PaywallActivity$$ExternalSyntheticLambda12
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                PaywallActivity.displayConfirmationAlert$lambda$0(PaywallActivity.this, dialogInterface, i);
            }
        }).setNegativeButton(R.string.paywall_go_back, new DialogInterface.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.paywall.activity.PaywallActivity$$ExternalSyntheticLambda13
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                PaywallActivity.displayConfirmationAlert$lambda$1(dialogInterface, i);
            }
        }).create();
        Intrinsics.checkNotNullExpressionValue(create, "create(...)");
        create.show();
        Button button = create.getButton(-2);
        button.setTextColor(getColor(R.color.maya_blue));
        Intrinsics.checkNotNull(button);
        Button button2 = button;
        ViewGroup.LayoutParams layoutParams = button2.getLayoutParams();
        if (layoutParams != null) {
            LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) layoutParams;
            layoutParams2.gravity = 17;
            button2.setLayoutParams(layoutParams2);
            Button button3 = create.getButton(-1);
            button3.setTextColor(getColor(R.color.bittersweet));
            Intrinsics.checkNotNull(button3);
            Button button4 = button3;
            ViewGroup.LayoutParams layoutParams3 = button4.getLayoutParams();
            if (layoutParams3 != null) {
                LinearLayout.LayoutParams layoutParams4 = (LinearLayout.LayoutParams) layoutParams3;
                layoutParams4.gravity = 17;
                button4.setLayoutParams(layoutParams4);
                return;
            }
            throw new NullPointerException("null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
        }
        throw new NullPointerException("null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void displayConfirmationAlert$lambda$0(PaywallActivity paywallActivity, DialogInterface dialogInterface, int i) {
        PaywallInteractorInput paywallInteractorInput = paywallActivity.interactor;
        if (paywallInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            paywallInteractorInput = null;
        }
        paywallInteractorInput.requestClose();
    }

    @Override // com.lolaspeak.lolaspeak.modules.paywall.activity.PaywallActivityInput
    public void displaySuccessScreen(String successVideoUrl) {
        Intrinsics.checkNotNullParameter(successVideoUrl, "successVideoUrl");
        releaseBackgroundVideoPlayer();
        ActivityPaywallBinding activityPaywallBinding = this.binding;
        if (activityPaywallBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityPaywallBinding = null;
        }
        activityPaywallBinding.successScreen.showSuccessScreen(successVideoUrl);
    }

    @Override // com.lolaspeak.lolaspeak.modules.paywall.activity.PaywallActivityInput
    public void setActivityResult(int result) {
        setResult(result);
    }

    @Override // com.lolaspeak.lolaspeak.modules.paywall.activity.PaywallActivityInput
    public void closeActivity() {
        PaywallRouterInput paywallRouterInput = this.router;
        if (paywallRouterInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("router");
            paywallRouterInput = null;
        }
        paywallRouterInput.closeActivity();
    }

    @Override // com.lolaspeak.lolaspeak.modules.paywall.activity.PaywallActivityInput
    public void displayPriceAndDurationText(int trialPeriod, String price, OfferDuration offerDuration) {
        String quantityString;
        Intrinsics.checkNotNullParameter(price, "price");
        Intrinsics.checkNotNullParameter(offerDuration, "offerDuration");
        int i = WhenMappings.$EnumSwitchMapping$0[offerDuration.ordinal()];
        if (i == 1) {
            quantityString = getResources().getQuantityString(R.plurals.common_plural_months, offerDuration.getDuration(), Integer.valueOf(offerDuration.getDuration()));
        } else if (i == 2) {
            quantityString = getResources().getQuantityString(R.plurals.common_plural_years_without_digits, offerDuration.getDuration());
        } else if (i == 3) {
            quantityString = getResources().getQuantityString(R.plurals.common_plural_weeks_without_digits, offerDuration.getDuration());
        } else {
            if (i != 4) {
                throw new NoWhenBranchMatchedException();
            }
            quantityString = getResources().getQuantityString(R.plurals.common_plural_months_without_digits, offerDuration.getDuration());
        }
        Intrinsics.checkNotNull(quantityString);
        String str = price + " / " + quantityString;
        if (trialPeriod > 0) {
            String quantityString2 = getResources().getQuantityString(R.plurals.common_plural_days, trialPeriod, Integer.valueOf(trialPeriod));
            Intrinsics.checkNotNullExpressionValue(quantityString2, "getQuantityString(...)");
            String string = getResources().getString(R.string.paywall_some_days_free, quantityString2);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            String string2 = getResources().getString(R.string.paywall_then_price_per_period, str);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            SpannableString spannableString = new SpannableString(string + " " + string2);
            SpannableString spannableString2 = spannableString;
            int indexOf$default = StringsKt.indexOf$default((CharSequence) spannableString2, string, 0, false, 6, (Object) null);
            spannableString.setSpan(new ForegroundColorSpan(ContextCompat.getColor(this, R.color.text_label01)), indexOf$default, string.length() + indexOf$default, 33);
            ActivityPaywallBinding activityPaywallBinding = this.binding;
            ActivityPaywallBinding activityPaywallBinding2 = null;
            if (activityPaywallBinding == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityPaywallBinding = null;
            }
            activityPaywallBinding.mainOfferScreen.fullPriceOfferScreen.priceTextView.setText(spannableString2);
            ActivityPaywallBinding activityPaywallBinding3 = this.binding;
            if (activityPaywallBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                activityPaywallBinding2 = activityPaywallBinding3;
            }
            activityPaywallBinding2.trialGuideScreen.fullPriceOfferScreen.priceTextView.setText(spannableString2);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.paywall.activity.PaywallActivityInput
    public void displayFirstPaywallClosedBroadcast() {
        LocalBroadcastManager.getInstance(this).sendBroadcast(new Intent(FIRST_PAYWALL_CLOSED_ACTION));
    }

    @Override // com.lolaspeak.lolaspeak.modules.paywall.activity.PaywallActivityInput
    public void displayLanguagesActivity() {
        PaywallRouterInput paywallRouterInput = this.router;
        if (paywallRouterInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("router");
            paywallRouterInput = null;
        }
        paywallRouterInput.openLanguagesActivity();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onStop() {
        super.onStop();
        for (VideoPlayerState videoPlayerState : this.videoPlayersStates) {
            videoPlayerState.getPlayer().pause();
            videoPlayerState.setPlaying(false);
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onStart() {
        super.onStart();
        if (this.isFirstStart) {
            this.isFirstStart = false;
        } else {
            updateVideoPlayersState();
        }
    }

    private final void updateVideoPlayersState() {
        for (VideoPlayerState videoPlayerState : this.videoPlayersStates) {
            if (ViewExtKt.isVisibleOnScreen(videoPlayerState.getSurfaceView())) {
                if (!videoPlayerState.isPlaying()) {
                    videoPlayerState.setPlaying(true);
                    videoPlayerState.getPlayer().play();
                }
            } else if (videoPlayerState.isPlaying()) {
                videoPlayerState.setPlaying(false);
                videoPlayerState.getPlayer().pause();
            }
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        this.offerTimer.stop();
        releaseBackgroundVideoPlayer();
    }

    private final void releaseBackgroundVideoPlayer() {
        for (VideoPlayerState videoPlayerState : this.videoPlayersStates) {
            videoPlayerState.getPlayer().stop();
            videoPlayerState.getPlayer().release();
            videoPlayerState.setPlaying(false);
        }
        this.videoPlayersStates.clear();
    }

    /* compiled from: PaywallActivity.kt */
    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0010\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0082\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0007HÆ\u0003J'\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00072\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u001a\u0010\u0006\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u000e\"\u0004\b\u000f\u0010\u0010¨\u0006\u001b"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/paywall/activity/PaywallActivity$VideoPlayerState;", "", "player", "Landroidx/media3/exoplayer/ExoPlayer;", "surfaceView", "Landroid/view/SurfaceView;", "isPlaying", "", "<init>", "(Landroidx/media3/exoplayer/ExoPlayer;Landroid/view/SurfaceView;Z)V", "getPlayer", "()Landroidx/media3/exoplayer/ExoPlayer;", "getSurfaceView", "()Landroid/view/SurfaceView;", "()Z", "setPlaying", "(Z)V", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "", "toString", "", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    private static final /* data */ class VideoPlayerState {
        private boolean isPlaying;
        private final ExoPlayer player;
        private final SurfaceView surfaceView;

        public static /* synthetic */ VideoPlayerState copy$default(VideoPlayerState videoPlayerState, ExoPlayer exoPlayer, SurfaceView surfaceView, boolean z, int i, Object obj) {
            if ((i & 1) != 0) {
                exoPlayer = videoPlayerState.player;
            }
            if ((i & 2) != 0) {
                surfaceView = videoPlayerState.surfaceView;
            }
            if ((i & 4) != 0) {
                z = videoPlayerState.isPlaying;
            }
            return videoPlayerState.copy(exoPlayer, surfaceView, z);
        }

        /* renamed from: component1, reason: from getter */
        public final ExoPlayer getPlayer() {
            return this.player;
        }

        /* renamed from: component2, reason: from getter */
        public final SurfaceView getSurfaceView() {
            return this.surfaceView;
        }

        /* renamed from: component3, reason: from getter */
        public final boolean getIsPlaying() {
            return this.isPlaying;
        }

        public final VideoPlayerState copy(ExoPlayer player, SurfaceView surfaceView, boolean isPlaying) {
            Intrinsics.checkNotNullParameter(player, "player");
            Intrinsics.checkNotNullParameter(surfaceView, "surfaceView");
            return new VideoPlayerState(player, surfaceView, isPlaying);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof VideoPlayerState)) {
                return false;
            }
            VideoPlayerState videoPlayerState = (VideoPlayerState) other;
            return Intrinsics.areEqual(this.player, videoPlayerState.player) && Intrinsics.areEqual(this.surfaceView, videoPlayerState.surfaceView) && this.isPlaying == videoPlayerState.isPlaying;
        }

        public int hashCode() {
            return (((this.player.hashCode() * 31) + this.surfaceView.hashCode()) * 31) + Boolean.hashCode(this.isPlaying);
        }

        public String toString() {
            return "VideoPlayerState(player=" + this.player + ", surfaceView=" + this.surfaceView + ", isPlaying=" + this.isPlaying + ")";
        }

        public VideoPlayerState(ExoPlayer player, SurfaceView surfaceView, boolean z) {
            Intrinsics.checkNotNullParameter(player, "player");
            Intrinsics.checkNotNullParameter(surfaceView, "surfaceView");
            this.player = player;
            this.surfaceView = surfaceView;
            this.isPlaying = z;
        }

        public /* synthetic */ VideoPlayerState(ExoPlayer exoPlayer, SurfaceView surfaceView, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(exoPlayer, surfaceView, (i & 4) != 0 ? false : z);
        }



        public final boolean isPlaying() {
            return this.isPlaying;
        }

        public final void setPlaying(boolean z) {
            this.isPlaying = z;
        }
    }
}
