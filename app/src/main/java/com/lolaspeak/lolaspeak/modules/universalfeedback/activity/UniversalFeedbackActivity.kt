package com.lolaspeak.lolaspeak.modules.universalfeedback.activity;

import android.content.res.Resources;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.graphics.Insets;
import androidx.core.view.OnApplyWindowInsetsListener;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.core.widget.NestedScrollView;
import androidx.media3.extractor.ts.TsExtractor;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.lolaspeak.lolaspeak.components.LocalizedActivity;
import com.lolaspeak.lolaspeak.databinding.ActivityUniversalFeedbackBinding;
import com.lolaspeak.lolaspeak.extensions.ResourcesExtKt;
import com.lolaspeak.lolaspeak.extensions.ViewExtKt;
import com.lolaspeak.lolaspeak.helpers.BackgroundFactory;
import com.lolaspeak.lolaspeak.helpers.UIHelper;
import com.lolaspeak.lolaspeak.modules.universalfeedback.UniversalFeedbackConfigurator;
import com.lolaspeak.lolaspeak.modules.universalfeedback.adapters.UserComplaintReasonAdapter;
import com.lolaspeak.lolaspeak.modules.universalfeedback.interactor.UniversalFeedbackInteractorInput;
import com.lolaspeak.lolaspeak.modules.universalfeedback.model.UserComplaintReasonItem;
import com.lolaspeak.lolaspeak.modules.universalfeedback.router.UniversalFeedbackRouterInput;
import com.r0adkll.slidr.Slidr;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: UniversalFeedbackActivity.kt */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\u0018\u0000 \u001d2\u00020\u00012\u00020\u0002:\u0001\u001dB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0012\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u0014J\u0016\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bJ\b\u0010\u0012\u001a\u00020\u000eH\u0002J\b\u0010\u0013\u001a\u00020\u000eH\u0016J\u0016\u0010\u0014\u001a\u00020\u000e2\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00170\u0016H\u0016J\b\u0010\u0018\u001a\u00020\u000eH\u0016J\u0010\u0010\u0019\u001a\u00020\u000e2\u0006\u0010\u001a\u001a\u00020\u001bH\u0016J\b\u0010\u001c\u001a\u00020\u000eH\u0016R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082.¢\u0006\u0002\n\u0000¨\u0006\u001e"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/universalfeedback/activity/UniversalFeedbackActivity;", "Lcom/lolaspeak/lolaspeak/components/LocalizedActivity;", "Lcom/lolaspeak/lolaspeak/modules/universalfeedback/activity/UniversalFeedbackActivityInput;", "<init>", "()V", "interactor", "Lcom/lolaspeak/lolaspeak/modules/universalfeedback/interactor/UniversalFeedbackInteractorInput;", "router", "Lcom/lolaspeak/lolaspeak/modules/universalfeedback/router/UniversalFeedbackRouterInput;", "binding", "Lcom/lolaspeak/lolaspeak/databinding/ActivityUniversalFeedbackBinding;", "reasonAdapter", "Lcom/lolaspeak/lolaspeak/modules/universalfeedback/adapters/UserComplaintReasonAdapter;", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "configure", "configureView", "close", "displayUserComplaintReasons", "reasons", "", "Lcom/lolaspeak/lolaspeak/modules/universalfeedback/model/UserComplaintReasonItem;", "displayNoComplaintReasons", "displayContinueButtonState", "enabled", "", "displayActivityResult", "Companion", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class UniversalFeedbackActivity extends LocalizedActivity implements UniversalFeedbackActivityInput {
    public static final String CONTAINER_ID_EXTRA = "CONTAINER_ID_EXTRA";
    public static final String FEEDBACK_SOURCE_EXTRA = "FEEDBACK_SOURCE_EXTRA";
    public static final String ITEM_ID_EXTRA = "ITEM_ID_EXTRA";
    public static final String RATE_EXTRA = "RATE_EXTRA";
    public static final String REASONS_EXTRA = "REASONS_EXTRA";
    private ActivityUniversalFeedbackBinding binding;
    private UniversalFeedbackInteractorInput interactor;
    private UserComplaintReasonAdapter reasonAdapter;
    private UniversalFeedbackRouterInput router;

    @Override // com.lolaspeak.lolaspeak.components.LocalizedActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ActivityUniversalFeedbackBinding inflate = ActivityUniversalFeedbackBinding.inflate(getLayoutInflater());
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        this.binding = inflate;
        UniversalFeedbackInteractorInput universalFeedbackInteractorInput = null;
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
        UniversalFeedbackConfigurator.INSTANCE.configure(this);
        configureView();
        UniversalFeedbackInteractorInput universalFeedbackInteractorInput2 = this.interactor;
        if (universalFeedbackInteractorInput2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
        } else {
            universalFeedbackInteractorInput = universalFeedbackInteractorInput2;
        }
        universalFeedbackInteractorInput.initialize();
    }

    public final void configure(UniversalFeedbackInteractorInput interactor, UniversalFeedbackRouterInput router) {
        Intrinsics.checkNotNullParameter(interactor, "interactor");
        Intrinsics.checkNotNullParameter(router, "router");
        this.interactor = interactor;
        this.router = router;
    }

    private final void configureView() {
        final ActivityUniversalFeedbackBinding activityUniversalFeedbackBinding = this.binding;
        UserComplaintReasonAdapter userComplaintReasonAdapter = null;
        if (activityUniversalFeedbackBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityUniversalFeedbackBinding = null;
        }
        ViewCompat.setOnApplyWindowInsetsListener(getWindow().getDecorView(), new OnApplyWindowInsetsListener() { // from class: com.lolaspeak.lolaspeak.modules.universalfeedback.activity.UniversalFeedbackActivity$$ExternalSyntheticLambda1
            @Override // androidx.core.view.OnApplyWindowInsetsListener
            public final WindowInsetsCompat onApplyWindowInsets(View view, WindowInsetsCompat windowInsetsCompat) {
                WindowInsetsCompat configureView$lambda$0$0;
                configureView$lambda$0$0 = UniversalFeedbackActivity.configureView$lambda$0$0(ActivityUniversalFeedbackBinding.this, view, windowInsetsCompat);
                return configureView$lambda$0$0;
            }
        });
        activityUniversalFeedbackBinding.backButton.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.universalfeedback.activity.UniversalFeedbackActivity$$ExternalSyntheticLambda2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                UniversalFeedbackActivity.configureView$lambda$0$1(UniversalFeedbackActivity.this, view);
            }
        });
        UniversalFeedbackActivity universalFeedbackActivity = this;
        activityUniversalFeedbackBinding.reasonsRecyclerView.setLayoutManager(new LinearLayoutManager(universalFeedbackActivity));
        this.reasonAdapter = new UserComplaintReasonAdapter(new Function1() { // from class: com.lolaspeak.lolaspeak.modules.universalfeedback.activity.UniversalFeedbackActivity$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit configureView$lambda$0$2;
                configureView$lambda$0$2 = UniversalFeedbackActivity.configureView$lambda$0$2(ActivityUniversalFeedbackBinding.this, this, (UserComplaintReasonItem) obj);
                return configureView$lambda$0$2;
            }
        });
        RecyclerView recyclerView = activityUniversalFeedbackBinding.reasonsRecyclerView;
        UserComplaintReasonAdapter userComplaintReasonAdapter2 = this.reasonAdapter;
        if (userComplaintReasonAdapter2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("reasonAdapter");
        } else {
            userComplaintReasonAdapter = userComplaintReasonAdapter2;
        }
        recyclerView.setAdapter(userComplaintReasonAdapter);
        activityUniversalFeedbackBinding.reasonTextInput.setBackground(BackgroundFactory.textInput$default(BackgroundFactory.INSTANCE, universalFeedbackActivity, 0.0f, 0.0f, 6, null));
        EditText reasonTextInput = activityUniversalFeedbackBinding.reasonTextInput;
        Intrinsics.checkNotNullExpressionValue(reasonTextInput, "reasonTextInput");
        reasonTextInput.addTextChangedListener(new TextWatcher() { // from class: com.lolaspeak.lolaspeak.modules.universalfeedback.activity.UniversalFeedbackActivity$configureView$lambda$0$$inlined$doOnTextChanged$1
            @Override // android.text.TextWatcher
            public void afterTextChanged(Editable s) {
            }

            @Override // android.text.TextWatcher
            public void beforeTextChanged(CharSequence text, int start, int count, int after) {
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(CharSequence text, int start, int before, int count) {
                UniversalFeedbackInteractorInput universalFeedbackInteractorInput;
                universalFeedbackInteractorInput = UniversalFeedbackActivity.this.interactor;
                if (universalFeedbackInteractorInput == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("interactor");
                    universalFeedbackInteractorInput = null;
                }
                if (text == null) {
                }
                universalFeedbackInteractorInput.reasonTextChanged(text.toString());
            }
        });
        activityUniversalFeedbackBinding.continueButton.setBackground(BackgroundFactory.primaryButton$default(BackgroundFactory.INSTANCE, universalFeedbackActivity, 0.0f, 0.0f, 6, null));
        activityUniversalFeedbackBinding.continueButton.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.universalfeedback.activity.UniversalFeedbackActivity$$ExternalSyntheticLambda4
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                UniversalFeedbackActivity.configureView$lambda$0$4(ActivityUniversalFeedbackBinding.this, this, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final WindowInsetsCompat configureView$lambda$0$0(final ActivityUniversalFeedbackBinding activityUniversalFeedbackBinding, View view, WindowInsetsCompat insets) {
        Intrinsics.checkNotNullParameter(view, "<unused var>");
        Intrinsics.checkNotNullParameter(insets, "insets");
        boolean isVisible = insets.isVisible(WindowInsetsCompat.Type.ime());
        int i = insets.getInsets(WindowInsetsCompat.Type.ime()).bottom;
        Insets insets2 = insets.getInsets(WindowInsetsCompat.Type.systemBars() | WindowInsetsCompat.Type.displayCutout());
        Intrinsics.checkNotNullExpressionValue(insets2, "getInsets(...)");
        NestedScrollView reasonsContainer = activityUniversalFeedbackBinding.reasonsContainer;
        Intrinsics.checkNotNullExpressionValue(reasonsContainer, "reasonsContainer");
        NestedScrollView nestedScrollView = reasonsContainer;
        nestedScrollView.setPadding(nestedScrollView.getPaddingLeft(), insets2.top, nestedScrollView.getPaddingRight(), nestedScrollView.getPaddingBottom());
        if (isVisible) {
            ConstraintLayout root = activityUniversalFeedbackBinding.getRoot();
            Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
            ConstraintLayout constraintLayout = root;
            constraintLayout.setPadding(constraintLayout.getPaddingLeft(), constraintLayout.getPaddingTop(), constraintLayout.getPaddingRight(), i);
            activityUniversalFeedbackBinding.reasonsContainer.post(new Runnable() { // from class: com.lolaspeak.lolaspeak.modules.universalfeedback.activity.UniversalFeedbackActivity$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    UniversalFeedbackActivity.configureView$lambda$0$0$0(ActivityUniversalFeedbackBinding.this);
                }
            });
            return insets;
        }
        ConstraintLayout root2 = activityUniversalFeedbackBinding.getRoot();
        Intrinsics.checkNotNullExpressionValue(root2, "getRoot(...)");
        ConstraintLayout constraintLayout2 = root2;
        constraintLayout2.setPadding(constraintLayout2.getPaddingLeft(), constraintLayout2.getPaddingTop(), constraintLayout2.getPaddingRight(), insets2.bottom);
        return insets;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void configureView$lambda$0$0$0(ActivityUniversalFeedbackBinding activityUniversalFeedbackBinding) {
        activityUniversalFeedbackBinding.reasonsContainer.fullScroll(TsExtractor.TS_STREAM_TYPE_HDMV_DTS);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void configureView$lambda$0$1(UniversalFeedbackActivity universalFeedbackActivity, View view) {
        UniversalFeedbackInteractorInput universalFeedbackInteractorInput = universalFeedbackActivity.interactor;
        if (universalFeedbackInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            universalFeedbackInteractorInput = null;
        }
        universalFeedbackInteractorInput.close();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit configureView$lambda$0$2(ActivityUniversalFeedbackBinding activityUniversalFeedbackBinding, UniversalFeedbackActivity universalFeedbackActivity, UserComplaintReasonItem it) {
        Intrinsics.checkNotNullParameter(it, "it");
        RecyclerView reasonsRecyclerView = activityUniversalFeedbackBinding.reasonsRecyclerView;
        Intrinsics.checkNotNullExpressionValue(reasonsRecyclerView, "reasonsRecyclerView");
        ViewExtKt.performHapticFeedback(reasonsRecyclerView);
        UniversalFeedbackInteractorInput universalFeedbackInteractorInput = universalFeedbackActivity.interactor;
        if (universalFeedbackInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            universalFeedbackInteractorInput = null;
        }
        universalFeedbackInteractorInput.reasonSelected(it);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void configureView$lambda$0$4(ActivityUniversalFeedbackBinding activityUniversalFeedbackBinding, UniversalFeedbackActivity universalFeedbackActivity, View view) {
        EditText reasonTextInput = activityUniversalFeedbackBinding.reasonTextInput;
        Intrinsics.checkNotNullExpressionValue(reasonTextInput, "reasonTextInput");
        ViewExtKt.hideKeyboard(reasonTextInput);
        Intrinsics.checkNotNull(view);
        ViewExtKt.performHapticFeedback(view);
        UniversalFeedbackInteractorInput universalFeedbackInteractorInput = universalFeedbackActivity.interactor;
        if (universalFeedbackInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            universalFeedbackInteractorInput = null;
        }
        universalFeedbackInteractorInput.sendFeedback();
    }

    @Override // com.lolaspeak.lolaspeak.modules.universalfeedback.activity.UniversalFeedbackActivityInput
    public void close() {
        UniversalFeedbackRouterInput universalFeedbackRouterInput = this.router;
        if (universalFeedbackRouterInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("router");
            universalFeedbackRouterInput = null;
        }
        universalFeedbackRouterInput.close();
    }

    @Override // com.lolaspeak.lolaspeak.modules.universalfeedback.activity.UniversalFeedbackActivityInput
    public void displayUserComplaintReasons(List<UserComplaintReasonItem> reasons) {
        Intrinsics.checkNotNullParameter(reasons, "reasons");
        UserComplaintReasonAdapter userComplaintReasonAdapter = this.reasonAdapter;
        if (userComplaintReasonAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("reasonAdapter");
            userComplaintReasonAdapter = null;
        }
        userComplaintReasonAdapter.submitList(reasons);
    }

    @Override // com.lolaspeak.lolaspeak.modules.universalfeedback.activity.UniversalFeedbackActivityInput
    public void displayNoComplaintReasons() {
        ActivityUniversalFeedbackBinding activityUniversalFeedbackBinding = this.binding;
        ActivityUniversalFeedbackBinding activityUniversalFeedbackBinding2 = null;
        if (activityUniversalFeedbackBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityUniversalFeedbackBinding = null;
        }
        activityUniversalFeedbackBinding.reasonsRecyclerView.setVisibility(8);
        ActivityUniversalFeedbackBinding activityUniversalFeedbackBinding3 = this.binding;
        if (activityUniversalFeedbackBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            activityUniversalFeedbackBinding2 = activityUniversalFeedbackBinding3;
        }
        EditText reasonTextInput = activityUniversalFeedbackBinding2.reasonTextInput;
        Intrinsics.checkNotNullExpressionValue(reasonTextInput, "reasonTextInput");
        EditText editText = reasonTextInput;
        ViewGroup.LayoutParams layoutParams = editText.getLayoutParams();
        if (layoutParams != null) {
            layoutParams.height = UIHelper.dip2px(this, 340.0f);
            editText.setLayoutParams(layoutParams);
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
    }

    @Override // com.lolaspeak.lolaspeak.modules.universalfeedback.activity.UniversalFeedbackActivityInput
    public void displayContinueButtonState(boolean enabled) {
        ActivityUniversalFeedbackBinding activityUniversalFeedbackBinding = this.binding;
        if (activityUniversalFeedbackBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityUniversalFeedbackBinding = null;
        }
        activityUniversalFeedbackBinding.continueButton.setEnabled(enabled);
    }

    @Override // com.lolaspeak.lolaspeak.modules.universalfeedback.activity.UniversalFeedbackActivityInput
    public void displayActivityResult() {
        setResult(-1);
    }
}
