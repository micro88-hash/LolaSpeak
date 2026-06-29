package com.lolaspeak.lolaspeak.modules.giftpurchase.activity;

import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.DialogInterface;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.util.Property;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.LinearInterpolator;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.Toast;
import androidx.appcompat.app.AlertDialog;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.FileProvider;
import com.google.android.material.imageview.ShapeableImageView;
import com.lolaspeak.lolaspeak.R;
import com.lolaspeak.lolaspeak.components.GradientBorderView;
import com.lolaspeak.lolaspeak.components.LocalizedActivity;
import com.lolaspeak.lolaspeak.databinding.ActivityGiftPurchaseBinding;
import com.lolaspeak.lolaspeak.databinding.GiftPurchaseScreenBinding;
import com.lolaspeak.lolaspeak.databinding.GiftShareScreenBinding;
import com.lolaspeak.lolaspeak.extensions.ContextExtKt;
import com.lolaspeak.lolaspeak.extensions.ViewExtKt;
import com.lolaspeak.lolaspeak.helpers.BackgroundFactory;
import com.lolaspeak.lolaspeak.helpers.UIHelper;
import com.lolaspeak.lolaspeak.modules.giftpurchase.GiftPurchaseConfigurator;
import com.lolaspeak.lolaspeak.modules.giftpurchase.interactor.GiftPurchaseInteractorInput;
import com.lolaspeak.lolaspeak.modules.giftpurchase.router.GiftPurchaseRouterInput;
import com.lolaspeak.lolaspeak.modules.paywall.model.OfferDuration;
import java.io.File;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: GiftPurchaseActivity.kt */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0006\u0018\u0000 *2\u00020\u00012\u00020\u0002:\u0001*B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0012\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u0014J\u0016\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bJ\b\u0010\u0012\u001a\u00020\u000eH\u0002J\b\u0010\u0013\u001a\u00020\u000eH\u0016J\b\u0010\u0014\u001a\u00020\u000eH\u0016J\u0018\u0010\u0015\u001a\u00020\u000e2\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0017H\u0016J\u0010\u0010\u0019\u001a\u00020\u000e2\u0006\u0010\u001a\u001a\u00020\u001bH\u0016J\b\u0010\u001c\u001a\u00020\u000eH\u0016J\u0018\u0010\u001d\u001a\u00020\u000e2\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\u0017H\u0016J\u0010\u0010!\u001a\u00020\u000e2\u0006\u0010 \u001a\u00020\u0017H\u0016J\u0018\u0010\"\u001a\u00020\u000e2\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\u0017H\u0016J\u0010\u0010#\u001a\u00020\u000e2\u0006\u0010$\u001a\u00020%H\u0016J\u0018\u0010&\u001a\u00020\u000e2\u0006\u0010'\u001a\u00020\u001b2\u0006\u0010(\u001a\u00020%H\u0002J\b\u0010)\u001a\u00020\u000eH\u0014R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006+"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/giftpurchase/activity/GiftPurchaseActivity;", "Lcom/lolaspeak/lolaspeak/components/LocalizedActivity;", "Lcom/lolaspeak/lolaspeak/modules/giftpurchase/activity/GiftPurchaseActivityInput;", "<init>", "()V", "interactor", "Lcom/lolaspeak/lolaspeak/modules/giftpurchase/interactor/GiftPurchaseInteractorInput;", "router", "Lcom/lolaspeak/lolaspeak/modules/giftpurchase/router/GiftPurchaseRouterInput;", "binding", "Lcom/lolaspeak/lolaspeak/databinding/ActivityGiftPurchaseBinding;", "starImageAnimator", "Landroid/animation/ObjectAnimator;", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "configure", "configureView", "close", "displayRepeatTap", "displayPriceData", "annualPrice", "", "threeMonthPrice", "displayOptionsAnimation", "currentOfferDuration", "Lcom/lolaspeak/lolaspeak/modules/paywall/model/OfferDuration;", "displayCloseAlert", "displayPurchaseCompleted", "purchasedDuration", "", "generatedGiftCode", "displayActivationCodeCopy", "displayActivationCodeShare", "displayContinueButtonState", "loading", "", "animateOption", "offerDuration", "selected", "onDestroy", "Companion", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class GiftPurchaseActivity extends LocalizedActivity implements GiftPurchaseActivityInput {
    public static final String ACTIVITY_SOURCE_EXTRA = "ACTIVITY_SOURCE_EXTRA";
    private ActivityGiftPurchaseBinding binding;
    private GiftPurchaseInteractorInput interactor;
    private GiftPurchaseRouterInput router;
    private ObjectAnimator starImageAnimator;

    /* compiled from: GiftPurchaseActivity.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[OfferDuration.values().length];
            try {
                iArr[OfferDuration.ANNUAL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[OfferDuration.THREE_MONTH.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @Override // com.lolaspeak.lolaspeak.components.LocalizedActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ActivityGiftPurchaseBinding inflate = ActivityGiftPurchaseBinding.inflate(getLayoutInflater());
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        this.binding = inflate;
        GiftPurchaseInteractorInput giftPurchaseInteractorInput = null;
        if (inflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            inflate = null;
        }
        setContentView(inflate.getRoot());
        GiftPurchaseConfigurator.INSTANCE.configure(this);
        configureView();
        GiftPurchaseInteractorInput giftPurchaseInteractorInput2 = this.interactor;
        if (giftPurchaseInteractorInput2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
        } else {
            giftPurchaseInteractorInput = giftPurchaseInteractorInput2;
        }
        giftPurchaseInteractorInput.initialize();
    }

    public final void configure(GiftPurchaseInteractorInput interactor, GiftPurchaseRouterInput router) {
        Intrinsics.checkNotNullParameter(interactor, "interactor");
        Intrinsics.checkNotNullParameter(router, "router");
        this.interactor = interactor;
        this.router = router;
    }

    private final void configureView() {
        ActivityGiftPurchaseBinding activityGiftPurchaseBinding = this.binding;
        ActivityGiftPurchaseBinding activityGiftPurchaseBinding2 = null;
        if (activityGiftPurchaseBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityGiftPurchaseBinding = null;
        }
        final GiftPurchaseScreenBinding giftPurchaseScreenBinding = activityGiftPurchaseBinding.giftPurchaseScreen;
        giftPurchaseScreenBinding.purchaseCloseButton.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.giftpurchase.activity.GiftPurchaseActivity$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                GiftPurchaseActivity.configureView$lambda$0$0(GiftPurchaseActivity.this, view);
            }
        });
        giftPurchaseScreenBinding.twelveMonthsOption.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.giftpurchase.activity.GiftPurchaseActivity$$ExternalSyntheticLambda2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                GiftPurchaseActivity.configureView$lambda$0$1(GiftPurchaseScreenBinding.this, this, view);
            }
        });
        giftPurchaseScreenBinding.threeMonthsOption.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.giftpurchase.activity.GiftPurchaseActivity$$ExternalSyntheticLambda3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                GiftPurchaseActivity.configureView$lambda$0$2(GiftPurchaseScreenBinding.this, this, view);
            }
        });
        GiftPurchaseActivity giftPurchaseActivity = this;
        giftPurchaseScreenBinding.continueButton.setBackground(BackgroundFactory.primaryButton$default(BackgroundFactory.INSTANCE, giftPurchaseActivity, 0.0f, 0.0f, 6, null));
        giftPurchaseScreenBinding.continueButton.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.giftpurchase.activity.GiftPurchaseActivity$$ExternalSyntheticLambda4
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                GiftPurchaseActivity.configureView$lambda$0$3(GiftPurchaseScreenBinding.this, this, view);
            }
        });
        ActivityGiftPurchaseBinding activityGiftPurchaseBinding3 = this.binding;
        if (activityGiftPurchaseBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            activityGiftPurchaseBinding2 = activityGiftPurchaseBinding3;
        }
        GiftShareScreenBinding giftShareScreenBinding = activityGiftPurchaseBinding2.giftShareScreen;
        giftShareScreenBinding.shareCloseButton.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.giftpurchase.activity.GiftPurchaseActivity$$ExternalSyntheticLambda5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                GiftPurchaseActivity.configureView$lambda$1$0(GiftPurchaseActivity.this, view);
            }
        });
        giftShareScreenBinding.copyIcon.setBackground(BackgroundFactory.INSTANCE.normalTextInput(giftPurchaseActivity, 12.0f, 1.0f));
        giftShareScreenBinding.copyCodeButton.setBackground(BackgroundFactory.secondaryButton$default(BackgroundFactory.INSTANCE, giftPurchaseActivity, 0.0f, 0.0f, 6, null));
        giftShareScreenBinding.copyCodeButton.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.giftpurchase.activity.GiftPurchaseActivity$$ExternalSyntheticLambda6
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                GiftPurchaseActivity.configureView$lambda$1$1(GiftPurchaseActivity.this, view);
            }
        });
        giftShareScreenBinding.shareButton.setBackground(BackgroundFactory.primaryButton$default(BackgroundFactory.INSTANCE, giftPurchaseActivity, 0.0f, 0.0f, 6, null));
        giftShareScreenBinding.shareButton.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.giftpurchase.activity.GiftPurchaseActivity$$ExternalSyntheticLambda7
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                GiftPurchaseActivity.configureView$lambda$1$2(GiftPurchaseActivity.this, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void configureView$lambda$0$0(GiftPurchaseActivity giftPurchaseActivity, View view) {
        GiftPurchaseInteractorInput giftPurchaseInteractorInput = giftPurchaseActivity.interactor;
        if (giftPurchaseInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            giftPurchaseInteractorInput = null;
        }
        giftPurchaseInteractorInput.requestToClose();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void configureView$lambda$0$1(GiftPurchaseScreenBinding giftPurchaseScreenBinding, GiftPurchaseActivity giftPurchaseActivity, View view) {
        ConstraintLayout twelveMonthsOption = giftPurchaseScreenBinding.twelveMonthsOption;
        Intrinsics.checkNotNullExpressionValue(twelveMonthsOption, "twelveMonthsOption");
        ViewExtKt.performHapticFeedback(twelveMonthsOption);
        GiftPurchaseInteractorInput giftPurchaseInteractorInput = giftPurchaseActivity.interactor;
        if (giftPurchaseInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            giftPurchaseInteractorInput = null;
        }
        giftPurchaseInteractorInput.requestOfferByDuration(OfferDuration.ANNUAL);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void configureView$lambda$0$2(GiftPurchaseScreenBinding giftPurchaseScreenBinding, GiftPurchaseActivity giftPurchaseActivity, View view) {
        ConstraintLayout threeMonthsOption = giftPurchaseScreenBinding.threeMonthsOption;
        Intrinsics.checkNotNullExpressionValue(threeMonthsOption, "threeMonthsOption");
        ViewExtKt.performHapticFeedback(threeMonthsOption);
        GiftPurchaseInteractorInput giftPurchaseInteractorInput = giftPurchaseActivity.interactor;
        if (giftPurchaseInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            giftPurchaseInteractorInput = null;
        }
        giftPurchaseInteractorInput.requestOfferByDuration(OfferDuration.THREE_MONTH);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void configureView$lambda$0$3(GiftPurchaseScreenBinding giftPurchaseScreenBinding, GiftPurchaseActivity giftPurchaseActivity, View view) {
        Button continueButton = giftPurchaseScreenBinding.continueButton;
        Intrinsics.checkNotNullExpressionValue(continueButton, "continueButton");
        ViewExtKt.performHapticFeedback(continueButton);
        GiftPurchaseInteractorInput giftPurchaseInteractorInput = giftPurchaseActivity.interactor;
        if (giftPurchaseInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            giftPurchaseInteractorInput = null;
        }
        giftPurchaseInteractorInput.requestPayment(giftPurchaseActivity);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void configureView$lambda$1$0(GiftPurchaseActivity giftPurchaseActivity, View view) {
        GiftPurchaseInteractorInput giftPurchaseInteractorInput = giftPurchaseActivity.interactor;
        if (giftPurchaseInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            giftPurchaseInteractorInput = null;
        }
        giftPurchaseInteractorInput.close();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void configureView$lambda$1$1(GiftPurchaseActivity giftPurchaseActivity, View view) {
        GiftPurchaseInteractorInput giftPurchaseInteractorInput = giftPurchaseActivity.interactor;
        if (giftPurchaseInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            giftPurchaseInteractorInput = null;
        }
        giftPurchaseInteractorInput.requestActivationCodeCopy();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void configureView$lambda$1$2(GiftPurchaseActivity giftPurchaseActivity, View view) {
        GiftPurchaseInteractorInput giftPurchaseInteractorInput = giftPurchaseActivity.interactor;
        if (giftPurchaseInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            giftPurchaseInteractorInput = null;
        }
        giftPurchaseInteractorInput.requestActivationCodeShare();
    }

    @Override // com.lolaspeak.lolaspeak.modules.giftpurchase.activity.GiftPurchaseActivityInput
    public void close() {
        GiftPurchaseRouterInput giftPurchaseRouterInput = this.router;
        if (giftPurchaseRouterInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("router");
            giftPurchaseRouterInput = null;
        }
        giftPurchaseRouterInput.close();
    }

    @Override // com.lolaspeak.lolaspeak.modules.giftpurchase.activity.GiftPurchaseActivityInput
    public void displayRepeatTap() {
        GiftPurchaseInteractorInput giftPurchaseInteractorInput = this.interactor;
        if (giftPurchaseInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            giftPurchaseInteractorInput = null;
        }
        giftPurchaseInteractorInput.requestPayment(this);
    }

    @Override // com.lolaspeak.lolaspeak.modules.giftpurchase.activity.GiftPurchaseActivityInput
    public void displayPriceData(String annualPrice, String threeMonthPrice) {
        Intrinsics.checkNotNullParameter(annualPrice, "annualPrice");
        Intrinsics.checkNotNullParameter(threeMonthPrice, "threeMonthPrice");
        ActivityGiftPurchaseBinding activityGiftPurchaseBinding = this.binding;
        if (activityGiftPurchaseBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityGiftPurchaseBinding = null;
        }
        GiftPurchaseScreenBinding giftPurchaseScreenBinding = activityGiftPurchaseBinding.giftPurchaseScreen;
        giftPurchaseScreenBinding.twelveMonthsPeriodText.setText(getResources().getQuantityString(R.plurals.common_plural_months, 12, 12));
        giftPurchaseScreenBinding.threeMonthsPeriodText.setText(getResources().getQuantityString(R.plurals.common_plural_months, 3, 3));
        giftPurchaseScreenBinding.twelveMonthsPriceText.setText(annualPrice);
        giftPurchaseScreenBinding.threeMonthsPriceText.setText(threeMonthPrice);
    }

    @Override // com.lolaspeak.lolaspeak.modules.giftpurchase.activity.GiftPurchaseActivityInput
    public void displayOptionsAnimation(OfferDuration currentOfferDuration) {
        Intrinsics.checkNotNullParameter(currentOfferDuration, "currentOfferDuration");
        int i = WhenMappings.$EnumSwitchMapping$0[currentOfferDuration.ordinal()];
        if (i == 1) {
            animateOption(OfferDuration.ANNUAL, true);
            animateOption(OfferDuration.THREE_MONTH, false);
        } else {
            if (i != 2) {
                return;
            }
            animateOption(OfferDuration.THREE_MONTH, true);
            animateOption(OfferDuration.ANNUAL, false);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.giftpurchase.activity.GiftPurchaseActivityInput
    public void displayCloseAlert() {
        new AlertDialog.Builder(this, R.style.Dialog).setMessage(R.string.screen_gift_purchase_available_in_profile).setCancelable(false).setPositiveButton(R.string.common_got_it, new DialogInterface.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.giftpurchase.activity.GiftPurchaseActivity$$ExternalSyntheticLambda8
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                GiftPurchaseActivity.displayCloseAlert$lambda$0(GiftPurchaseActivity.this, dialogInterface, i);
            }
        }).create().show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void displayCloseAlert$lambda$0(GiftPurchaseActivity giftPurchaseActivity, DialogInterface dialogInterface, int i) {
        GiftPurchaseInteractorInput giftPurchaseInteractorInput = giftPurchaseActivity.interactor;
        if (giftPurchaseInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            giftPurchaseInteractorInput = null;
        }
        giftPurchaseInteractorInput.close();
    }

    @Override // com.lolaspeak.lolaspeak.modules.giftpurchase.activity.GiftPurchaseActivityInput
    public void displayPurchaseCompleted(int purchasedDuration, String generatedGiftCode) {
        Intrinsics.checkNotNullParameter(generatedGiftCode, "generatedGiftCode");
        ActivityGiftPurchaseBinding activityGiftPurchaseBinding = this.binding;
        ActivityGiftPurchaseBinding activityGiftPurchaseBinding2 = null;
        if (activityGiftPurchaseBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityGiftPurchaseBinding = null;
        }
        GiftShareScreenBinding giftShareScreenBinding = activityGiftPurchaseBinding.giftShareScreen;
        if (purchasedDuration == 3) {
            giftShareScreenBinding.giftLogo.setImageResource(R.drawable.gift_purchase_completed_box);
        } else if (purchasedDuration == 12) {
            giftShareScreenBinding.giftLogo.setImageResource(R.drawable.gift_purchase_completed_heart);
        }
        giftShareScreenBinding.purchasedPeriodText.setText(getResources().getQuantityString(R.plurals.common_plural_months_of_premium, purchasedDuration, Integer.valueOf(purchasedDuration)));
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(giftShareScreenBinding.starImage, (Property<ImageView, Float>) View.ROTATION, 0.0f, 360.0f);
        ofFloat.setDuration(30000L);
        ofFloat.setRepeatCount(-1);
        ofFloat.setInterpolator(new LinearInterpolator());
        ofFloat.start();
        this.starImageAnimator = ofFloat;
        giftShareScreenBinding.activationCodeText.setText(generatedGiftCode);
        ActivityGiftPurchaseBinding activityGiftPurchaseBinding3 = this.binding;
        if (activityGiftPurchaseBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            activityGiftPurchaseBinding2 = activityGiftPurchaseBinding3;
        }
        activityGiftPurchaseBinding2.viewPager.setCurrentItem(1);
    }

    @Override // com.lolaspeak.lolaspeak.modules.giftpurchase.activity.GiftPurchaseActivityInput
    public void displayActivationCodeCopy(String generatedGiftCode) {
        Intrinsics.checkNotNullParameter(generatedGiftCode, "generatedGiftCode");
        Object systemService = getSystemService("clipboard");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.content.ClipboardManager");
        ((ClipboardManager) systemService).setPrimaryClip(ClipData.newPlainText("Generated Gift Code", generatedGiftCode));
        if (Build.VERSION.SDK_INT <= 32) {
            Toast.makeText(this, R.string.common_copied_to_clipboard, 0).show();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.giftpurchase.activity.GiftPurchaseActivityInput
    public void displayActivationCodeShare(int purchasedDuration, String generatedGiftCode) {
        boolean copyRawFileToFile;
        Intrinsics.checkNotNullParameter(generatedGiftCode, "generatedGiftCode");
        File file = new File(getFilesDir(), "gift_image.jpg");
        file.deleteOnExit();
        if (purchasedDuration == 3) {
            int i = R.raw.gift_3_months_image;
            String absolutePath = file.getAbsolutePath();
            Intrinsics.checkNotNullExpressionValue(absolutePath, "getAbsolutePath(...)");
            copyRawFileToFile = ContextExtKt.copyRawFileToFile(this, i, absolutePath);
        } else if (purchasedDuration != 12) {
            copyRawFileToFile = false;
        } else {
            int i2 = R.raw.gift_12_months_image;
            String absolutePath2 = file.getAbsolutePath();
            Intrinsics.checkNotNullExpressionValue(absolutePath2, "getAbsolutePath(...)");
            copyRawFileToFile = ContextExtKt.copyRawFileToFile(this, i2, absolutePath2);
        }
        if (copyRawFileToFile) {
            Uri uriForFile = FileProvider.getUriForFile(this, getPackageName(), file);
            String quantityString = getResources().getQuantityString(R.plurals.common_plural_months, purchasedDuration, Integer.valueOf(purchasedDuration));
            Intrinsics.checkNotNullExpressionValue(quantityString, "getQuantityString(...)");
            String string = getString(R.string.screen_gift_purchase_share_text_content, new Object[]{quantityString, generatedGiftCode});
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            GiftPurchaseRouterInput giftPurchaseRouterInput = this.router;
            if (giftPurchaseRouterInput == null) {
                Intrinsics.throwUninitializedPropertyAccessException("router");
                giftPurchaseRouterInput = null;
            }
            Intrinsics.checkNotNull(uriForFile);
            giftPurchaseRouterInput.openActivationCodeShare(uriForFile, string);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.giftpurchase.activity.GiftPurchaseActivityInput
    public void displayContinueButtonState(boolean loading) {
        ActivityGiftPurchaseBinding activityGiftPurchaseBinding = this.binding;
        if (activityGiftPurchaseBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityGiftPurchaseBinding = null;
        }
        GiftPurchaseScreenBinding giftPurchaseScreenBinding = activityGiftPurchaseBinding.giftPurchaseScreen;
        if (loading) {
            giftPurchaseScreenBinding.continueButtonProgress.setVisibility(0);
            giftPurchaseScreenBinding.continueButton.setText("");
        } else {
            giftPurchaseScreenBinding.continueButtonProgress.setVisibility(8);
            giftPurchaseScreenBinding.continueButton.setText(getResources().getString(R.string.common_continue));
        }
    }

    private final void animateOption(OfferDuration offerDuration, boolean selected) {
        int dip2px;
        ActivityGiftPurchaseBinding activityGiftPurchaseBinding = this.binding;
        if (activityGiftPurchaseBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityGiftPurchaseBinding = null;
        }
        GiftPurchaseScreenBinding giftPurchaseScreenBinding = activityGiftPurchaseBinding.giftPurchaseScreen;
        final ConstraintLayout constraintLayout = offerDuration == OfferDuration.ANNUAL ? giftPurchaseScreenBinding.twelveMonthsOptionBox : giftPurchaseScreenBinding.threeMonthsOptionBox;
        Intrinsics.checkNotNull(constraintLayout);
        ShapeableImageView shapeableImageView = offerDuration == OfferDuration.ANNUAL ? giftPurchaseScreenBinding.twelveMonthsBgSelected : giftPurchaseScreenBinding.threeMonthsBgSelected;
        Intrinsics.checkNotNull(shapeableImageView);
        View view = offerDuration == OfferDuration.ANNUAL ? giftPurchaseScreenBinding.twelveMonthsBorderSelected : giftPurchaseScreenBinding.threeMonthsBorderSelected;
        Intrinsics.checkNotNull(view);
        GradientBorderView gradientBorderView = offerDuration == OfferDuration.ANNUAL ? giftPurchaseScreenBinding.twelveMonthsBorderDeselected : giftPurchaseScreenBinding.threeMonthsBorderDeselected;
        Intrinsics.checkNotNull(gradientBorderView);
        View view2 = offerDuration == OfferDuration.ANNUAL ? giftPurchaseScreenBinding.twelveMonthsSelectedIcon : giftPurchaseScreenBinding.threeMonthsSelectedIcon;
        Intrinsics.checkNotNull(view2);
        ImageView imageView = offerDuration == OfferDuration.ANNUAL ? giftPurchaseScreenBinding.twelveMonthsLogo : giftPurchaseScreenBinding.threeMonthsLogo;
        Intrinsics.checkNotNull(imageView);
        if (selected) {
            dip2px = UIHelper.dip2px(this, 240.0f);
        } else {
            dip2px = UIHelper.dip2px(this, 216.0f);
        }
        ValueAnimator ofInt = ValueAnimator.ofInt(constraintLayout.getHeight(), dip2px);
        ofInt.setInterpolator(new LinearInterpolator());
        ofInt.setDuration(250L);
        ofInt.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.lolaspeak.lolaspeak.modules.giftpurchase.activity.GiftPurchaseActivity$$ExternalSyntheticLambda0
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                GiftPurchaseActivity.animateOption$lambda$0$0(ConstraintLayout.this, valueAnimator);
            }
        });
        ofInt.start();
        shapeableImageView.animate().alpha(selected ? 1.0f : 0.0f).setDuration(250L).withLayer().start();
        view.animate().alpha(selected ? 1.0f : 0.0f).setDuration(250L).withLayer().start();
        gradientBorderView.animate().alpha(selected ? 0.0f : 1.0f).setDuration(250L).withLayer().start();
        view2.animate().alpha(selected ? 1.0f : 0.0f).setDuration(250L).withLayer().start();
        float f = selected ? 1.0f : 0.8f;
        imageView.animate().scaleX(f).scaleY(f).setDuration(250L).withLayer().start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void animateOption$lambda$0$0(ConstraintLayout constraintLayout, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        int intValue = ((Integer) animatedValue).intValue();
        ConstraintLayout constraintLayout2 = constraintLayout;
        ViewGroup.LayoutParams layoutParams = constraintLayout2.getLayoutParams();
        if (layoutParams != null) {
            layoutParams.height = intValue;
            constraintLayout2.setLayoutParams(layoutParams);
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        ObjectAnimator objectAnimator = this.starImageAnimator;
        if (objectAnimator != null) {
            objectAnimator.cancel();
        }
    }
}
