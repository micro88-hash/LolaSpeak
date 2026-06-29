package com.lolaspeak.lolaspeak.modules.giftactivation.activity;

import android.content.DialogInterface;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import androidx.appcompat.app.AlertDialog;
import com.lolaspeak.lolaspeak.R;
import com.lolaspeak.lolaspeak.components.LocalizedActivity;
import com.lolaspeak.lolaspeak.databinding.ActivityGiftActivationBinding;
import com.lolaspeak.lolaspeak.extensions.ViewExtKt;
import com.lolaspeak.lolaspeak.helpers.BackgroundFactory;
import com.lolaspeak.lolaspeak.modules.giftactivation.GiftActivationConfigurator;
import com.lolaspeak.lolaspeak.modules.giftactivation.interactor.GiftActivationInteractorInput;
import com.lolaspeak.lolaspeak.modules.giftactivation.router.GiftActivationRouterInput;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* compiled from: GiftActivationActivity.kt */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0012\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eH\u0014J\u0016\u0010\u000f\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bJ\b\u0010\u0010\u001a\u00020\fH\u0002J\b\u0010\u0011\u001a\u00020\fH\u0002J\b\u0010\u0012\u001a\u00020\fH\u0016J\u0010\u0010\u0013\u001a\u00020\f2\u0006\u0010\u0014\u001a\u00020\u0015H\u0016J\u0010\u0010\u0016\u001a\u00020\f2\u0006\u0010\u0017\u001a\u00020\u0018H\u0016J\b\u0010\u0019\u001a\u00020\fH\u0016J\u0010\u0010\u001a\u001a\u00020\f2\u0006\u0010\u001b\u001a\u00020\u001cH\u0016J\b\u0010\u001d\u001a\u00020\fH\u0016R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082.¢\u0006\u0002\n\u0000¨\u0006\u001e"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/giftactivation/activity/GiftActivationActivity;", "Lcom/lolaspeak/lolaspeak/components/LocalizedActivity;", "Lcom/lolaspeak/lolaspeak/modules/giftactivation/activity/GiftActivationActivityInput;", "<init>", "()V", "interactor", "Lcom/lolaspeak/lolaspeak/modules/giftactivation/interactor/GiftActivationInteractorInput;", "router", "Lcom/lolaspeak/lolaspeak/modules/giftactivation/router/GiftActivationRouterInput;", "binding", "Lcom/lolaspeak/lolaspeak/databinding/ActivityGiftActivationBinding;", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "configure", "configureView", "processActivationCode", "close", "displayApplyButtonState", "loading", "", "displaySuccessDialog", "totalMonths", "", "displayFailedDialog", "displaySuccessScreen", "successVideoUrl", "", "displayJourneyScreen", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class GiftActivationActivity extends LocalizedActivity implements GiftActivationActivityInput {
    private ActivityGiftActivationBinding binding;
    private GiftActivationInteractorInput interactor;
    private GiftActivationRouterInput router;

    @Override // com.lolaspeak.lolaspeak.components.LocalizedActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ActivityGiftActivationBinding inflate = ActivityGiftActivationBinding.inflate(getLayoutInflater());
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        this.binding = inflate;
        if (inflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            inflate = null;
        }
        setContentView(inflate.getRoot());
        GiftActivationConfigurator.INSTANCE.configure(this);
        configureView();
    }

    public final void configure(GiftActivationInteractorInput interactor, GiftActivationRouterInput router) {
        Intrinsics.checkNotNullParameter(interactor, "interactor");
        Intrinsics.checkNotNullParameter(router, "router");
        this.interactor = interactor;
        this.router = router;
    }

    private final void configureView() {
        ActivityGiftActivationBinding activityGiftActivationBinding = this.binding;
        if (activityGiftActivationBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityGiftActivationBinding = null;
        }
        activityGiftActivationBinding.closeButton.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.giftactivation.activity.GiftActivationActivity$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                GiftActivationActivity.configureView$lambda$0$0(GiftActivationActivity.this, view);
            }
        });
        GiftActivationActivity giftActivationActivity = this;
        activityGiftActivationBinding.codeInput.setBackground(BackgroundFactory.textInput$default(BackgroundFactory.INSTANCE, giftActivationActivity, 0.0f, 0.0f, 6, null));
        activityGiftActivationBinding.codeInput.setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: com.lolaspeak.lolaspeak.modules.giftactivation.activity.GiftActivationActivity$$ExternalSyntheticLambda2
            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
                boolean configureView$lambda$0$1;
                configureView$lambda$0$1 = GiftActivationActivity.configureView$lambda$0$1(GiftActivationActivity.this, textView, i, keyEvent);
                return configureView$lambda$0$1;
            }
        });
        activityGiftActivationBinding.applyButton.setBackground(BackgroundFactory.primaryButton$default(BackgroundFactory.INSTANCE, giftActivationActivity, 0.0f, 0.0f, 6, null));
        activityGiftActivationBinding.applyButton.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.giftactivation.activity.GiftActivationActivity$$ExternalSyntheticLambda3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                GiftActivationActivity.this.processActivationCode();
            }
        });
        activityGiftActivationBinding.successScreen.setOnStartButtonClickListener(new Function0() { // from class: com.lolaspeak.lolaspeak.modules.giftactivation.activity.GiftActivationActivity$$ExternalSyntheticLambda4
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Unit configureView$lambda$0$3;
                configureView$lambda$0$3 = GiftActivationActivity.configureView$lambda$0$3(GiftActivationActivity.this);
                return configureView$lambda$0$3;
            }
        });
        activityGiftActivationBinding.successScreen.setOnVideoCompletionListener(new Function0() { // from class: com.lolaspeak.lolaspeak.modules.giftactivation.activity.GiftActivationActivity$$ExternalSyntheticLambda5
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Unit configureView$lambda$0$4;
                configureView$lambda$0$4 = GiftActivationActivity.configureView$lambda$0$4(GiftActivationActivity.this);
                return configureView$lambda$0$4;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void configureView$lambda$0$0(GiftActivationActivity giftActivationActivity, View view) {
        GiftActivationInteractorInput giftActivationInteractorInput = giftActivationActivity.interactor;
        if (giftActivationInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            giftActivationInteractorInput = null;
        }
        giftActivationInteractorInput.close();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean configureView$lambda$0$1(GiftActivationActivity giftActivationActivity, TextView textView, int i, KeyEvent keyEvent) {
        if (i != 6) {
            return true;
        }
        giftActivationActivity.processActivationCode();
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit configureView$lambda$0$3(GiftActivationActivity giftActivationActivity) {
        GiftActivationInteractorInput giftActivationInteractorInput = giftActivationActivity.interactor;
        if (giftActivationInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            giftActivationInteractorInput = null;
        }
        giftActivationInteractorInput.requestJourneyScreen();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit configureView$lambda$0$4(GiftActivationActivity giftActivationActivity) {
        GiftActivationInteractorInput giftActivationInteractorInput = giftActivationActivity.interactor;
        if (giftActivationInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            giftActivationInteractorInput = null;
        }
        giftActivationInteractorInput.requestJourneyScreen();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void processActivationCode() {
        ActivityGiftActivationBinding activityGiftActivationBinding = this.binding;
        GiftActivationInteractorInput giftActivationInteractorInput = null;
        if (activityGiftActivationBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityGiftActivationBinding = null;
        }
        EditText codeInput = activityGiftActivationBinding.codeInput;
        Intrinsics.checkNotNullExpressionValue(codeInput, "codeInput");
        ViewExtKt.performHapticFeedback(codeInput);
        ActivityGiftActivationBinding activityGiftActivationBinding2 = this.binding;
        if (activityGiftActivationBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityGiftActivationBinding2 = null;
        }
        EditText codeInput2 = activityGiftActivationBinding2.codeInput;
        Intrinsics.checkNotNullExpressionValue(codeInput2, "codeInput");
        ViewExtKt.hideKeyboard(codeInput2);
        ActivityGiftActivationBinding activityGiftActivationBinding3 = this.binding;
        if (activityGiftActivationBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityGiftActivationBinding3 = null;
        }
        CharSequence text = activityGiftActivationBinding3.codeInput.getText();
        if (text == null) {
            text = "";
        }
        String obj = StringsKt.trim(text).toString();
        if (obj.length() > 0) {
            GiftActivationInteractorInput giftActivationInteractorInput2 = this.interactor;
            if (giftActivationInteractorInput2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("interactor");
            } else {
                giftActivationInteractorInput = giftActivationInteractorInput2;
            }
            giftActivationInteractorInput.requestCodeActivation(obj);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.giftactivation.activity.GiftActivationActivityInput
    public void close() {
        GiftActivationRouterInput giftActivationRouterInput = this.router;
        if (giftActivationRouterInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("router");
            giftActivationRouterInput = null;
        }
        giftActivationRouterInput.close();
    }

    @Override // com.lolaspeak.lolaspeak.modules.giftactivation.activity.GiftActivationActivityInput
    public void displayApplyButtonState(boolean loading) {
        ActivityGiftActivationBinding activityGiftActivationBinding = this.binding;
        if (activityGiftActivationBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityGiftActivationBinding = null;
        }
        if (loading) {
            activityGiftActivationBinding.applyButtonProgress.setVisibility(0);
            activityGiftActivationBinding.applyButton.setText("");
        } else {
            activityGiftActivationBinding.applyButtonProgress.setVisibility(8);
            activityGiftActivationBinding.applyButton.setText(getResources().getString(R.string.common_apply));
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.giftactivation.activity.GiftActivationActivityInput
    public void displaySuccessDialog(int totalMonths) {
        String string = getString(R.string.screen_gift_activation_successful_message, new Object[]{Integer.valueOf(totalMonths)});
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        new AlertDialog.Builder(this, R.style.Dialog).setTitle(R.string.screen_gift_activation_successful_title).setMessage(string).setCancelable(false).setPositiveButton(R.string.common_ok, new DialogInterface.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.giftactivation.activity.GiftActivationActivity$$ExternalSyntheticLambda0
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                GiftActivationActivity.displaySuccessDialog$lambda$0(GiftActivationActivity.this, dialogInterface, i);
            }
        }).create().show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void displaySuccessDialog$lambda$0(GiftActivationActivity giftActivationActivity, DialogInterface dialogInterface, int i) {
        GiftActivationInteractorInput giftActivationInteractorInput = giftActivationActivity.interactor;
        if (giftActivationInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            giftActivationInteractorInput = null;
        }
        giftActivationInteractorInput.requestSuccessScreen();
    }

    @Override // com.lolaspeak.lolaspeak.modules.giftactivation.activity.GiftActivationActivityInput
    public void displayFailedDialog() {
        new AlertDialog.Builder(this, R.style.Dialog).setTitle(R.string.screen_gift_activation_failed_title).setMessage(R.string.screen_gift_activation_failed_message).setCancelable(false).setPositiveButton(R.string.common_ok, (DialogInterface.OnClickListener) null).create().show();
    }

    @Override // com.lolaspeak.lolaspeak.modules.giftactivation.activity.GiftActivationActivityInput
    public void displaySuccessScreen(String successVideoUrl) {
        Intrinsics.checkNotNullParameter(successVideoUrl, "successVideoUrl");
        ActivityGiftActivationBinding activityGiftActivationBinding = this.binding;
        if (activityGiftActivationBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityGiftActivationBinding = null;
        }
        activityGiftActivationBinding.successScreen.showSuccessScreen(successVideoUrl);
    }

    @Override // com.lolaspeak.lolaspeak.modules.giftactivation.activity.GiftActivationActivityInput
    public void displayJourneyScreen() {
        GiftActivationRouterInput giftActivationRouterInput = this.router;
        if (giftActivationRouterInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("router");
            giftActivationRouterInput = null;
        }
        giftActivationRouterInput.openMainActivity();
    }
}
