package com.lolaspeak.lolaspeak.modules.cancelsubscription.activity;

import android.content.DialogInterface;
import android.content.res.Resources;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import androidx.appcompat.app.AlertDialog;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.graphics.Insets;
import androidx.core.view.OnApplyWindowInsetsListener;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.media3.extractor.ts.TsExtractor;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.lolaspeak.lolaspeak.R;
import com.lolaspeak.lolaspeak.components.LocalizedActivity;
import com.lolaspeak.lolaspeak.databinding.ActivityCancelSubscriptionBinding;
import com.lolaspeak.lolaspeak.extensions.ContextExtKt;
import com.lolaspeak.lolaspeak.extensions.ResourcesExtKt;
import com.lolaspeak.lolaspeak.extensions.ViewExtKt;
import com.lolaspeak.lolaspeak.helpers.BackgroundFactory;
import com.lolaspeak.lolaspeak.modules.cancelsubscription.CancelSubscriptionConfigurator;
import com.lolaspeak.lolaspeak.modules.cancelsubscription.interactor.CancelSubscriptionInteractorInput;
import com.lolaspeak.lolaspeak.modules.cancelsubscription.router.CancelSubscriptionRouterInput;
import com.lolaspeak.lolaspeak.modules.universalfeedback.adapters.UserComplaintReasonAdapter;
import com.lolaspeak.lolaspeak.modules.universalfeedback.model.UserComplaintReasonItem;
import com.r0adkll.slidr.Slidr;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: CancelSubscriptionActivity.kt */
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0012\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u0014J\u0016\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bJ\b\u0010\u0012\u001a\u00020\u000eH\u0002J\b\u0010\u0013\u001a\u00020\u000eH\u0016J\u0016\u0010\u0014\u001a\u00020\u000e2\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00170\u0016H\u0016J\u0010\u0010\u0018\u001a\u00020\u000e2\u0006\u0010\u0019\u001a\u00020\u001aH\u0016J\b\u0010\u001b\u001a\u00020\u000eH\u0016J\b\u0010\u001c\u001a\u00020\u000eH\u0016J\b\u0010\u001d\u001a\u00020\u000eH\u0016J\u0010\u0010\u001e\u001a\u00020\u000e2\u0006\u0010\u001f\u001a\u00020 H\u0002J\b\u0010!\u001a\u00020\u000eH\u0016R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082.¢\u0006\u0002\n\u0000¨\u0006\""}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/cancelsubscription/activity/CancelSubscriptionActivity;", "Lcom/lolaspeak/lolaspeak/components/LocalizedActivity;", "Lcom/lolaspeak/lolaspeak/modules/cancelsubscription/activity/CancelSubscriptionActivityInput;", "<init>", "()V", "interactor", "Lcom/lolaspeak/lolaspeak/modules/cancelsubscription/interactor/CancelSubscriptionInteractorInput;", "router", "Lcom/lolaspeak/lolaspeak/modules/cancelsubscription/router/CancelSubscriptionRouterInput;", "reasonAdapter", "Lcom/lolaspeak/lolaspeak/modules/universalfeedback/adapters/UserComplaintReasonAdapter;", "binding", "Lcom/lolaspeak/lolaspeak/databinding/ActivityCancelSubscriptionBinding;", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "configure", "configureView", "close", "displayCancellationReasons", "reasons", "", "Lcom/lolaspeak/lolaspeak/modules/universalfeedback/model/UserComplaintReasonItem;", "displayContinueButtonState", "enabled", "", "displayConfirmationAlert", "displayStoreInstructions", "displayWebInstructions", "displayInstructions", "instructionsContainer", "Landroid/view/View;", "displayGooglePlayStartScreen", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class CancelSubscriptionActivity extends LocalizedActivity implements CancelSubscriptionActivityInput {
    private ActivityCancelSubscriptionBinding binding;
    private CancelSubscriptionInteractorInput interactor;
    private UserComplaintReasonAdapter reasonAdapter;
    private CancelSubscriptionRouterInput router;

    /* JADX INFO: Access modifiers changed from: private */
    public static final void displayConfirmationAlert$lambda$1(DialogInterface dialogInterface, int i) {
    }

    @Override // com.lolaspeak.lolaspeak.components.LocalizedActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ActivityCancelSubscriptionBinding inflate = ActivityCancelSubscriptionBinding.inflate(getLayoutInflater());
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        this.binding = inflate;
        CancelSubscriptionInteractorInput cancelSubscriptionInteractorInput = null;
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
        CancelSubscriptionConfigurator.INSTANCE.configure(this);
        configureView();
        CancelSubscriptionInteractorInput cancelSubscriptionInteractorInput2 = this.interactor;
        if (cancelSubscriptionInteractorInput2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
        } else {
            cancelSubscriptionInteractorInput = cancelSubscriptionInteractorInput2;
        }
        cancelSubscriptionInteractorInput.initialize();
    }

    public final void configure(CancelSubscriptionInteractorInput interactor, CancelSubscriptionRouterInput router) {
        Intrinsics.checkNotNullParameter(interactor, "interactor");
        Intrinsics.checkNotNullParameter(router, "router");
        this.interactor = interactor;
        this.router = router;
    }

    private final void configureView() {
        ViewCompat.setOnApplyWindowInsetsListener(getWindow().getDecorView(), new OnApplyWindowInsetsListener() { // from class: com.lolaspeak.lolaspeak.modules.cancelsubscription.activity.CancelSubscriptionActivity$$ExternalSyntheticLambda4
            @Override // androidx.core.view.OnApplyWindowInsetsListener
            public final WindowInsetsCompat onApplyWindowInsets(View view, WindowInsetsCompat windowInsetsCompat) {
                WindowInsetsCompat configureView$lambda$0;
                configureView$lambda$0 = CancelSubscriptionActivity.configureView$lambda$0(CancelSubscriptionActivity.this, view, windowInsetsCompat);
                return configureView$lambda$0;
            }
        });
        ActivityCancelSubscriptionBinding activityCancelSubscriptionBinding = this.binding;
        ActivityCancelSubscriptionBinding activityCancelSubscriptionBinding2 = null;
        if (activityCancelSubscriptionBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityCancelSubscriptionBinding = null;
        }
        activityCancelSubscriptionBinding.closeButton.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.cancelsubscription.activity.CancelSubscriptionActivity$$ExternalSyntheticLambda5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                CancelSubscriptionActivity.configureView$lambda$1(CancelSubscriptionActivity.this, view);
            }
        });
        ActivityCancelSubscriptionBinding activityCancelSubscriptionBinding3 = this.binding;
        if (activityCancelSubscriptionBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityCancelSubscriptionBinding3 = null;
        }
        activityCancelSubscriptionBinding3.backButton.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.cancelsubscription.activity.CancelSubscriptionActivity$$ExternalSyntheticLambda6
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                CancelSubscriptionActivity.configureView$lambda$2(CancelSubscriptionActivity.this, view);
            }
        });
        ActivityCancelSubscriptionBinding activityCancelSubscriptionBinding4 = this.binding;
        if (activityCancelSubscriptionBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityCancelSubscriptionBinding4 = null;
        }
        CancelSubscriptionActivity cancelSubscriptionActivity = this;
        activityCancelSubscriptionBinding4.reasonsRecyclerView.setLayoutManager(new LinearLayoutManager(cancelSubscriptionActivity));
        this.reasonAdapter = new UserComplaintReasonAdapter(new Function1() { // from class: com.lolaspeak.lolaspeak.modules.cancelsubscription.activity.CancelSubscriptionActivity$$ExternalSyntheticLambda7
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit configureView$lambda$3;
                configureView$lambda$3 = CancelSubscriptionActivity.configureView$lambda$3(CancelSubscriptionActivity.this, (UserComplaintReasonItem) obj);
                return configureView$lambda$3;
            }
        });
        ActivityCancelSubscriptionBinding activityCancelSubscriptionBinding5 = this.binding;
        if (activityCancelSubscriptionBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityCancelSubscriptionBinding5 = null;
        }
        RecyclerView recyclerView = activityCancelSubscriptionBinding5.reasonsRecyclerView;
        UserComplaintReasonAdapter userComplaintReasonAdapter = this.reasonAdapter;
        if (userComplaintReasonAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("reasonAdapter");
            userComplaintReasonAdapter = null;
        }
        recyclerView.setAdapter(userComplaintReasonAdapter);
        ActivityCancelSubscriptionBinding activityCancelSubscriptionBinding6 = this.binding;
        if (activityCancelSubscriptionBinding6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityCancelSubscriptionBinding6 = null;
        }
        activityCancelSubscriptionBinding6.reasonTextInput.setBackground(BackgroundFactory.textInput$default(BackgroundFactory.INSTANCE, cancelSubscriptionActivity, 0.0f, 0.0f, 6, null));
        ActivityCancelSubscriptionBinding activityCancelSubscriptionBinding7 = this.binding;
        if (activityCancelSubscriptionBinding7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityCancelSubscriptionBinding7 = null;
        }
        EditText reasonTextInput = activityCancelSubscriptionBinding7.reasonTextInput;
        Intrinsics.checkNotNullExpressionValue(reasonTextInput, "reasonTextInput");
        reasonTextInput.addTextChangedListener(new TextWatcher() { // from class: com.lolaspeak.lolaspeak.modules.cancelsubscription.activity.CancelSubscriptionActivity$configureView$$inlined$doOnTextChanged$1
            @Override // android.text.TextWatcher
            public void afterTextChanged(Editable s) {
            }

            @Override // android.text.TextWatcher
            public void beforeTextChanged(CharSequence text, int start, int count, int after) {
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(CharSequence text, int start, int before, int count) {
                CancelSubscriptionInteractorInput cancelSubscriptionInteractorInput;
                cancelSubscriptionInteractorInput = CancelSubscriptionActivity.this.interactor;
                if (cancelSubscriptionInteractorInput == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("interactor");
                    cancelSubscriptionInteractorInput = null;
                }
                if (text == null) {
                }
                cancelSubscriptionInteractorInput.reasonTextChanged(text.toString());
            }
        });
        ActivityCancelSubscriptionBinding activityCancelSubscriptionBinding8 = this.binding;
        if (activityCancelSubscriptionBinding8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityCancelSubscriptionBinding8 = null;
        }
        activityCancelSubscriptionBinding8.continueButton.setBackground(BackgroundFactory.primaryButton$default(BackgroundFactory.INSTANCE, cancelSubscriptionActivity, 0.0f, 0.0f, 6, null));
        ActivityCancelSubscriptionBinding activityCancelSubscriptionBinding9 = this.binding;
        if (activityCancelSubscriptionBinding9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            activityCancelSubscriptionBinding2 = activityCancelSubscriptionBinding9;
        }
        activityCancelSubscriptionBinding2.continueButton.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.cancelsubscription.activity.CancelSubscriptionActivity$$ExternalSyntheticLambda8
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                CancelSubscriptionActivity.configureView$lambda$5(CancelSubscriptionActivity.this, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final WindowInsetsCompat configureView$lambda$0(final CancelSubscriptionActivity cancelSubscriptionActivity, View view, WindowInsetsCompat insets) {
        Intrinsics.checkNotNullParameter(view, "<unused var>");
        Intrinsics.checkNotNullParameter(insets, "insets");
        boolean isVisible = insets.isVisible(WindowInsetsCompat.Type.ime());
        int i = insets.getInsets(WindowInsetsCompat.Type.ime()).bottom;
        Insets insets2 = insets.getInsets(WindowInsetsCompat.Type.systemBars() | WindowInsetsCompat.Type.displayCutout());
        Intrinsics.checkNotNullExpressionValue(insets2, "getInsets(...)");
        ActivityCancelSubscriptionBinding activityCancelSubscriptionBinding = null;
        if (isVisible) {
            ActivityCancelSubscriptionBinding activityCancelSubscriptionBinding2 = cancelSubscriptionActivity.binding;
            if (activityCancelSubscriptionBinding2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityCancelSubscriptionBinding2 = null;
            }
            ConstraintLayout root = activityCancelSubscriptionBinding2.getRoot();
            Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
            ConstraintLayout constraintLayout = root;
            constraintLayout.setPadding(constraintLayout.getPaddingLeft(), insets2.top, constraintLayout.getPaddingRight(), i);
            ActivityCancelSubscriptionBinding activityCancelSubscriptionBinding3 = cancelSubscriptionActivity.binding;
            if (activityCancelSubscriptionBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                activityCancelSubscriptionBinding = activityCancelSubscriptionBinding3;
            }
            activityCancelSubscriptionBinding.reasonsContainer.post(new Runnable() { // from class: com.lolaspeak.lolaspeak.modules.cancelsubscription.activity.CancelSubscriptionActivity$$ExternalSyntheticLambda3
                @Override // java.lang.Runnable
                public final void run() {
                    CancelSubscriptionActivity.configureView$lambda$0$0(CancelSubscriptionActivity.this);
                }
            });
            return insets;
        }
        ActivityCancelSubscriptionBinding activityCancelSubscriptionBinding4 = cancelSubscriptionActivity.binding;
        if (activityCancelSubscriptionBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            activityCancelSubscriptionBinding = activityCancelSubscriptionBinding4;
        }
        ConstraintLayout root2 = activityCancelSubscriptionBinding.getRoot();
        Intrinsics.checkNotNullExpressionValue(root2, "getRoot(...)");
        ConstraintLayout constraintLayout2 = root2;
        constraintLayout2.setPadding(constraintLayout2.getPaddingLeft(), insets2.top, constraintLayout2.getPaddingRight(), insets2.bottom);
        return insets;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void configureView$lambda$0$0(CancelSubscriptionActivity cancelSubscriptionActivity) {
        ActivityCancelSubscriptionBinding activityCancelSubscriptionBinding = cancelSubscriptionActivity.binding;
        if (activityCancelSubscriptionBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityCancelSubscriptionBinding = null;
        }
        activityCancelSubscriptionBinding.reasonsContainer.fullScroll(TsExtractor.TS_STREAM_TYPE_HDMV_DTS);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void configureView$lambda$1(CancelSubscriptionActivity cancelSubscriptionActivity, View view) {
        CancelSubscriptionInteractorInput cancelSubscriptionInteractorInput = cancelSubscriptionActivity.interactor;
        if (cancelSubscriptionInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            cancelSubscriptionInteractorInput = null;
        }
        cancelSubscriptionInteractorInput.close();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void configureView$lambda$2(CancelSubscriptionActivity cancelSubscriptionActivity, View view) {
        CancelSubscriptionInteractorInput cancelSubscriptionInteractorInput = cancelSubscriptionActivity.interactor;
        if (cancelSubscriptionInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            cancelSubscriptionInteractorInput = null;
        }
        cancelSubscriptionInteractorInput.close();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit configureView$lambda$3(CancelSubscriptionActivity cancelSubscriptionActivity, UserComplaintReasonItem it) {
        Intrinsics.checkNotNullParameter(it, "it");
        ActivityCancelSubscriptionBinding activityCancelSubscriptionBinding = cancelSubscriptionActivity.binding;
        CancelSubscriptionInteractorInput cancelSubscriptionInteractorInput = null;
        if (activityCancelSubscriptionBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityCancelSubscriptionBinding = null;
        }
        RecyclerView reasonsRecyclerView = activityCancelSubscriptionBinding.reasonsRecyclerView;
        Intrinsics.checkNotNullExpressionValue(reasonsRecyclerView, "reasonsRecyclerView");
        ViewExtKt.performHapticFeedback(reasonsRecyclerView);
        CancelSubscriptionInteractorInput cancelSubscriptionInteractorInput2 = cancelSubscriptionActivity.interactor;
        if (cancelSubscriptionInteractorInput2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
        } else {
            cancelSubscriptionInteractorInput = cancelSubscriptionInteractorInput2;
        }
        cancelSubscriptionInteractorInput.reasonSelected(it);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void configureView$lambda$5(CancelSubscriptionActivity cancelSubscriptionActivity, View view) {
        ActivityCancelSubscriptionBinding activityCancelSubscriptionBinding = cancelSubscriptionActivity.binding;
        CancelSubscriptionInteractorInput cancelSubscriptionInteractorInput = null;
        if (activityCancelSubscriptionBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityCancelSubscriptionBinding = null;
        }
        EditText reasonTextInput = activityCancelSubscriptionBinding.reasonTextInput;
        Intrinsics.checkNotNullExpressionValue(reasonTextInput, "reasonTextInput");
        ViewExtKt.hideKeyboard(reasonTextInput);
        ActivityCancelSubscriptionBinding activityCancelSubscriptionBinding2 = cancelSubscriptionActivity.binding;
        if (activityCancelSubscriptionBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityCancelSubscriptionBinding2 = null;
        }
        Button continueButton = activityCancelSubscriptionBinding2.continueButton;
        Intrinsics.checkNotNullExpressionValue(continueButton, "continueButton");
        ViewExtKt.performHapticFeedback(continueButton);
        CancelSubscriptionInteractorInput cancelSubscriptionInteractorInput2 = cancelSubscriptionActivity.interactor;
        if (cancelSubscriptionInteractorInput2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
        } else {
            cancelSubscriptionInteractorInput = cancelSubscriptionInteractorInput2;
        }
        cancelSubscriptionInteractorInput.requestContinue();
    }

    @Override // com.lolaspeak.lolaspeak.modules.cancelsubscription.activity.CancelSubscriptionActivityInput
    public void close() {
        CancelSubscriptionRouterInput cancelSubscriptionRouterInput = this.router;
        if (cancelSubscriptionRouterInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("router");
            cancelSubscriptionRouterInput = null;
        }
        cancelSubscriptionRouterInput.close();
    }

    @Override // com.lolaspeak.lolaspeak.modules.cancelsubscription.activity.CancelSubscriptionActivityInput
    public void displayCancellationReasons(List<UserComplaintReasonItem> reasons) {
        Intrinsics.checkNotNullParameter(reasons, "reasons");
        UserComplaintReasonAdapter userComplaintReasonAdapter = this.reasonAdapter;
        if (userComplaintReasonAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("reasonAdapter");
            userComplaintReasonAdapter = null;
        }
        userComplaintReasonAdapter.submitList(reasons);
    }

    @Override // com.lolaspeak.lolaspeak.modules.cancelsubscription.activity.CancelSubscriptionActivityInput
    public void displayContinueButtonState(boolean enabled) {
        ActivityCancelSubscriptionBinding activityCancelSubscriptionBinding = this.binding;
        if (activityCancelSubscriptionBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityCancelSubscriptionBinding = null;
        }
        activityCancelSubscriptionBinding.continueButton.setEnabled(enabled);
    }

    @Override // com.lolaspeak.lolaspeak.modules.cancelsubscription.activity.CancelSubscriptionActivityInput
    public void displayConfirmationAlert() {
        new AlertDialog.Builder(this, R.style.Dialog).setTitle(R.string.screen_settings_cancel_subscription_alert_title).setMessage(R.string.screen_settings_cancel_subscription_alert_message).setCancelable(false).setPositiveButton(R.string.common_ok, new DialogInterface.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.cancelsubscription.activity.CancelSubscriptionActivity$$ExternalSyntheticLambda1
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                CancelSubscriptionActivity.displayConfirmationAlert$lambda$0(CancelSubscriptionActivity.this, dialogInterface, i);
            }
        }).setNegativeButton(R.string.common_cancel, new DialogInterface.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.cancelsubscription.activity.CancelSubscriptionActivity$$ExternalSyntheticLambda2
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                CancelSubscriptionActivity.displayConfirmationAlert$lambda$1(dialogInterface, i);
            }
        }).create().show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void displayConfirmationAlert$lambda$0(CancelSubscriptionActivity cancelSubscriptionActivity, DialogInterface dialogInterface, int i) {
        CancelSubscriptionInteractorInput cancelSubscriptionInteractorInput = cancelSubscriptionActivity.interactor;
        if (cancelSubscriptionInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            cancelSubscriptionInteractorInput = null;
        }
        cancelSubscriptionInteractorInput.continueCancellation();
    }

    @Override // com.lolaspeak.lolaspeak.modules.cancelsubscription.activity.CancelSubscriptionActivityInput
    public void displayStoreInstructions() {
        ActivityCancelSubscriptionBinding activityCancelSubscriptionBinding = this.binding;
        ActivityCancelSubscriptionBinding activityCancelSubscriptionBinding2 = null;
        if (activityCancelSubscriptionBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityCancelSubscriptionBinding = null;
        }
        activityCancelSubscriptionBinding.continueButton.setText(R.string.screen_settings_cancel_subscription_open_google_play);
        ActivityCancelSubscriptionBinding activityCancelSubscriptionBinding3 = this.binding;
        if (activityCancelSubscriptionBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityCancelSubscriptionBinding3 = null;
        }
        activityCancelSubscriptionBinding3.continueButton.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.cancelsubscription.activity.CancelSubscriptionActivity$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                CancelSubscriptionActivity.displayStoreInstructions$lambda$0(CancelSubscriptionActivity.this, view);
            }
        });
        ActivityCancelSubscriptionBinding activityCancelSubscriptionBinding4 = this.binding;
        if (activityCancelSubscriptionBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            activityCancelSubscriptionBinding2 = activityCancelSubscriptionBinding4;
        }
        LinearLayout storeInstructionsContainer = activityCancelSubscriptionBinding2.storeInstructionsContainer;
        Intrinsics.checkNotNullExpressionValue(storeInstructionsContainer, "storeInstructionsContainer");
        displayInstructions(storeInstructionsContainer);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void displayStoreInstructions$lambda$0(CancelSubscriptionActivity cancelSubscriptionActivity, View view) {
        ActivityCancelSubscriptionBinding activityCancelSubscriptionBinding = cancelSubscriptionActivity.binding;
        CancelSubscriptionInteractorInput cancelSubscriptionInteractorInput = null;
        if (activityCancelSubscriptionBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityCancelSubscriptionBinding = null;
        }
        Button continueButton = activityCancelSubscriptionBinding.continueButton;
        Intrinsics.checkNotNullExpressionValue(continueButton, "continueButton");
        ViewExtKt.performHapticFeedback(continueButton);
        CancelSubscriptionInteractorInput cancelSubscriptionInteractorInput2 = cancelSubscriptionActivity.interactor;
        if (cancelSubscriptionInteractorInput2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
        } else {
            cancelSubscriptionInteractorInput = cancelSubscriptionInteractorInput2;
        }
        cancelSubscriptionInteractorInput.requestGooglePlayStartScreen();
    }

    @Override // com.lolaspeak.lolaspeak.modules.cancelsubscription.activity.CancelSubscriptionActivityInput
    public void displayWebInstructions() {
        ActivityCancelSubscriptionBinding activityCancelSubscriptionBinding = this.binding;
        ActivityCancelSubscriptionBinding activityCancelSubscriptionBinding2 = null;
        if (activityCancelSubscriptionBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityCancelSubscriptionBinding = null;
        }
        activityCancelSubscriptionBinding.continueButton.setVisibility(8);
        ActivityCancelSubscriptionBinding activityCancelSubscriptionBinding3 = this.binding;
        if (activityCancelSubscriptionBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            activityCancelSubscriptionBinding2 = activityCancelSubscriptionBinding3;
        }
        ConstraintLayout webInstructionsContainer = activityCancelSubscriptionBinding2.webInstructionsContainer;
        Intrinsics.checkNotNullExpressionValue(webInstructionsContainer, "webInstructionsContainer");
        displayInstructions(webInstructionsContainer);
    }

    private final void displayInstructions(View instructionsContainer) {
        ActivityCancelSubscriptionBinding activityCancelSubscriptionBinding = this.binding;
        ActivityCancelSubscriptionBinding activityCancelSubscriptionBinding2 = null;
        if (activityCancelSubscriptionBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityCancelSubscriptionBinding = null;
        }
        Button continueButton = activityCancelSubscriptionBinding.continueButton;
        Intrinsics.checkNotNullExpressionValue(continueButton, "continueButton");
        ViewExtKt.performHapticFeedback(continueButton);
        ActivityCancelSubscriptionBinding activityCancelSubscriptionBinding3 = this.binding;
        if (activityCancelSubscriptionBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityCancelSubscriptionBinding3 = null;
        }
        activityCancelSubscriptionBinding3.reasonsContainer.setVisibility(8);
        instructionsContainer.setVisibility(0);
        ActivityCancelSubscriptionBinding activityCancelSubscriptionBinding4 = this.binding;
        if (activityCancelSubscriptionBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityCancelSubscriptionBinding4 = null;
        }
        activityCancelSubscriptionBinding4.backButton.setVisibility(8);
        ActivityCancelSubscriptionBinding activityCancelSubscriptionBinding5 = this.binding;
        if (activityCancelSubscriptionBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            activityCancelSubscriptionBinding2 = activityCancelSubscriptionBinding5;
        }
        activityCancelSubscriptionBinding2.closeButton.setVisibility(0);
    }

    @Override // com.lolaspeak.lolaspeak.modules.cancelsubscription.activity.CancelSubscriptionActivityInput
    public void displayGooglePlayStartScreen() {
        ContextExtKt.openGooglePlayStartScreen(this);
    }
}
