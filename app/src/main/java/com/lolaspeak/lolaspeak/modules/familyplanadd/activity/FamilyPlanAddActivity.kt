package com.lolaspeak.lolaspeak.modules.familyplanadd.activity;

import android.content.res.Resources;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.graphics.Insets;
import androidx.core.view.OnApplyWindowInsetsListener;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.media3.common.C;
import com.lolaspeak.lolaspeak.R;
import com.lolaspeak.lolaspeak.components.InnerNotificationBanner;
import com.lolaspeak.lolaspeak.components.LocalizedActivity;
import com.lolaspeak.lolaspeak.databinding.ActivityFamilyPlanAddBinding;
import com.lolaspeak.lolaspeak.extensions.ResourcesExtKt;
import com.lolaspeak.lolaspeak.extensions.ViewExtKt;
import com.lolaspeak.lolaspeak.helpers.BackgroundFactory;
import com.lolaspeak.lolaspeak.modules.familyplanadd.FamilyPlanAddConfigurator;
import com.lolaspeak.lolaspeak.modules.familyplanadd.interactor.FamilyPlanAddInteractorInput;
import com.lolaspeak.lolaspeak.modules.familyplanadd.router.FamilyPlanAddRouterInput;
import com.r0adkll.slidr.Slidr;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: FamilyPlanAddActivity.kt */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0005\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0012\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eH\u0014J\u0016\u0010\u000f\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bJ\b\u0010\u0010\u001a\u00020\fH\u0002J\b\u0010\u0011\u001a\u00020\fH\u0016J\u0010\u0010\u0012\u001a\u00020\f2\u0006\u0010\u0013\u001a\u00020\u0014H\u0016J\u0010\u0010\u0015\u001a\u00020\f2\u0006\u0010\u0016\u001a\u00020\u0014H\u0016J\b\u0010\u0017\u001a\u00020\fH\u0016J\b\u0010\u0018\u001a\u00020\fH\u0016R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082.¢\u0006\u0002\n\u0000¨\u0006\u0019"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/familyplanadd/activity/FamilyPlanAddActivity;", "Lcom/lolaspeak/lolaspeak/components/LocalizedActivity;", "Lcom/lolaspeak/lolaspeak/modules/familyplanadd/activity/FamilyPlanAddActivityInput;", "<init>", "()V", "interactor", "Lcom/lolaspeak/lolaspeak/modules/familyplanadd/interactor/FamilyPlanAddInteractorInput;", "router", "Lcom/lolaspeak/lolaspeak/modules/familyplanadd/router/FamilyPlanAddRouterInput;", "binding", "Lcom/lolaspeak/lolaspeak/databinding/ActivityFamilyPlanAddBinding;", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "configure", "configureView", "close", "displaySendButtonState", "enabled", "", "displayButtonLoader", "visible", "displayIncorrectEmailBanner", "displayHideKeyboard", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class FamilyPlanAddActivity extends LocalizedActivity implements FamilyPlanAddActivityInput {
    private ActivityFamilyPlanAddBinding binding;
    private FamilyPlanAddInteractorInput interactor;
    private FamilyPlanAddRouterInput router;

    @Override // com.lolaspeak.lolaspeak.components.LocalizedActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ActivityFamilyPlanAddBinding inflate = ActivityFamilyPlanAddBinding.inflate(getLayoutInflater());
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        this.binding = inflate;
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
        FamilyPlanAddConfigurator.INSTANCE.configure(this);
        configureView();
    }

    public final void configure(FamilyPlanAddInteractorInput interactor, FamilyPlanAddRouterInput router) {
        Intrinsics.checkNotNullParameter(interactor, "interactor");
        Intrinsics.checkNotNullParameter(router, "router");
        this.interactor = interactor;
        this.router = router;
    }

    private final void configureView() {
        final ActivityFamilyPlanAddBinding activityFamilyPlanAddBinding = this.binding;
        if (activityFamilyPlanAddBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityFamilyPlanAddBinding = null;
        }
        ViewCompat.setOnApplyWindowInsetsListener(getWindow().getDecorView(), new OnApplyWindowInsetsListener() { // from class: com.lolaspeak.lolaspeak.modules.familyplanadd.activity.FamilyPlanAddActivity$$ExternalSyntheticLambda0
            @Override // androidx.core.view.OnApplyWindowInsetsListener
            public final WindowInsetsCompat onApplyWindowInsets(View view, WindowInsetsCompat windowInsetsCompat) {
                WindowInsetsCompat configureView$lambda$0$0;
                configureView$lambda$0$0 = FamilyPlanAddActivity.configureView$lambda$0$0(FamilyPlanAddActivity.this, view, windowInsetsCompat);
                return configureView$lambda$0$0;
            }
        });
        activityFamilyPlanAddBinding.backButton.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.familyplanadd.activity.FamilyPlanAddActivity$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                FamilyPlanAddActivity.configureView$lambda$0$1(FamilyPlanAddActivity.this, view);
            }
        });
        FamilyPlanAddActivity familyPlanAddActivity = this;
        activityFamilyPlanAddBinding.textEdit.setBackground(BackgroundFactory.textInput$default(BackgroundFactory.INSTANCE, familyPlanAddActivity, 0.0f, 0.0f, 6, null));
        activityFamilyPlanAddBinding.textEdit.setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: com.lolaspeak.lolaspeak.modules.familyplanadd.activity.FamilyPlanAddActivity$$ExternalSyntheticLambda2
            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
                boolean configureView$lambda$0$2;
                configureView$lambda$0$2 = FamilyPlanAddActivity.configureView$lambda$0$2(ActivityFamilyPlanAddBinding.this, this, textView, i, keyEvent);
                return configureView$lambda$0$2;
            }
        });
        activityFamilyPlanAddBinding.sendButton.setBackground(BackgroundFactory.primaryButton$default(BackgroundFactory.INSTANCE, familyPlanAddActivity, 0.0f, 0.0f, 6, null));
        activityFamilyPlanAddBinding.sendButton.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.familyplanadd.activity.FamilyPlanAddActivity$$ExternalSyntheticLambda3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                FamilyPlanAddActivity.configureView$lambda$0$3(FamilyPlanAddActivity.this, activityFamilyPlanAddBinding, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final WindowInsetsCompat configureView$lambda$0$0(FamilyPlanAddActivity familyPlanAddActivity, View view, WindowInsetsCompat insets) {
        Intrinsics.checkNotNullParameter(view, "<unused var>");
        Intrinsics.checkNotNullParameter(insets, "insets");
        boolean isVisible = insets.isVisible(WindowInsetsCompat.Type.ime());
        int i = insets.getInsets(WindowInsetsCompat.Type.ime()).bottom;
        Insets insets2 = insets.getInsets(WindowInsetsCompat.Type.systemBars() | WindowInsetsCompat.Type.displayCutout());
        Intrinsics.checkNotNullExpressionValue(insets2, "getInsets(...)");
        ActivityFamilyPlanAddBinding activityFamilyPlanAddBinding = null;
        if (isVisible) {
            ActivityFamilyPlanAddBinding activityFamilyPlanAddBinding2 = familyPlanAddActivity.binding;
            if (activityFamilyPlanAddBinding2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                activityFamilyPlanAddBinding = activityFamilyPlanAddBinding2;
            }
            ConstraintLayout root = activityFamilyPlanAddBinding.getRoot();
            Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
            ConstraintLayout constraintLayout = root;
            constraintLayout.setPadding(constraintLayout.getPaddingLeft(), insets2.top, constraintLayout.getPaddingRight(), i);
            return insets;
        }
        ActivityFamilyPlanAddBinding activityFamilyPlanAddBinding3 = familyPlanAddActivity.binding;
        if (activityFamilyPlanAddBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            activityFamilyPlanAddBinding = activityFamilyPlanAddBinding3;
        }
        ConstraintLayout root2 = activityFamilyPlanAddBinding.getRoot();
        Intrinsics.checkNotNullExpressionValue(root2, "getRoot(...)");
        ConstraintLayout constraintLayout2 = root2;
        constraintLayout2.setPadding(constraintLayout2.getPaddingLeft(), insets2.top, constraintLayout2.getPaddingRight(), insets2.bottom);
        return insets;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void configureView$lambda$0$1(FamilyPlanAddActivity familyPlanAddActivity, View view) {
        FamilyPlanAddInteractorInput familyPlanAddInteractorInput = familyPlanAddActivity.interactor;
        if (familyPlanAddInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            familyPlanAddInteractorInput = null;
        }
        familyPlanAddInteractorInput.close();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean configureView$lambda$0$2(ActivityFamilyPlanAddBinding activityFamilyPlanAddBinding, FamilyPlanAddActivity familyPlanAddActivity, TextView textView, int i, KeyEvent keyEvent) {
        if (i != 4) {
            return false;
        }
        Button sendButton = activityFamilyPlanAddBinding.sendButton;
        Intrinsics.checkNotNullExpressionValue(sendButton, "sendButton");
        ViewExtKt.performHapticFeedback(sendButton);
        FamilyPlanAddInteractorInput familyPlanAddInteractorInput = familyPlanAddActivity.interactor;
        if (familyPlanAddInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            familyPlanAddInteractorInput = null;
        }
        familyPlanAddInteractorInput.requestAddAccount(textView.getText().toString());
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void configureView$lambda$0$3(FamilyPlanAddActivity familyPlanAddActivity, ActivityFamilyPlanAddBinding activityFamilyPlanAddBinding, View view) {
        Intrinsics.checkNotNull(view);
        ViewExtKt.performHapticFeedback(view);
        FamilyPlanAddInteractorInput familyPlanAddInteractorInput = familyPlanAddActivity.interactor;
        if (familyPlanAddInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            familyPlanAddInteractorInput = null;
        }
        CharSequence text = activityFamilyPlanAddBinding.textEdit.getText();
        if (text == null) {
            text = "";
        }
        familyPlanAddInteractorInput.requestAddAccount(text.toString());
    }

    @Override // com.lolaspeak.lolaspeak.modules.familyplanadd.activity.FamilyPlanAddActivityInput
    public void close() {
        FamilyPlanAddRouterInput familyPlanAddRouterInput = this.router;
        if (familyPlanAddRouterInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("router");
            familyPlanAddRouterInput = null;
        }
        familyPlanAddRouterInput.close();
    }

    @Override // com.lolaspeak.lolaspeak.modules.familyplanadd.activity.FamilyPlanAddActivityInput
    public void displaySendButtonState(boolean enabled) {
        ActivityFamilyPlanAddBinding activityFamilyPlanAddBinding = this.binding;
        if (activityFamilyPlanAddBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityFamilyPlanAddBinding = null;
        }
        activityFamilyPlanAddBinding.sendButton.setEnabled(enabled);
    }

    @Override // com.lolaspeak.lolaspeak.modules.familyplanadd.activity.FamilyPlanAddActivityInput
    public void displayButtonLoader(boolean visible) {
        ActivityFamilyPlanAddBinding activityFamilyPlanAddBinding = this.binding;
        if (activityFamilyPlanAddBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityFamilyPlanAddBinding = null;
        }
        if (visible) {
            activityFamilyPlanAddBinding.progressButton.setVisibility(0);
            activityFamilyPlanAddBinding.sendButton.setText("");
        } else {
            activityFamilyPlanAddBinding.progressButton.setVisibility(8);
            activityFamilyPlanAddBinding.sendButton.setText(R.string.settings_family_members_sending_action_button);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.lolaspeak.lolaspeak.modules.familyplanadd.activity.FamilyPlanAddActivityInput
    public void displayIncorrectEmailBanner() {
        InnerNotificationBanner.Builder duration = new InnerNotificationBanner.Builder(this, null, 2, 0 == true ? 1 : 0).type(InnerNotificationBanner.NotificationType.ERROR).duration(C.DEFAULT_MAX_SEEK_TO_PREVIOUS_POSITION_MS);
        String string = getString(R.string.screen_setting_auth_error_incorrect_email);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        duration.title(string).show();
    }

    @Override // com.lolaspeak.lolaspeak.modules.familyplanadd.activity.FamilyPlanAddActivityInput
    public void displayHideKeyboard() {
        ActivityFamilyPlanAddBinding activityFamilyPlanAddBinding = this.binding;
        if (activityFamilyPlanAddBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityFamilyPlanAddBinding = null;
        }
        EditText textEdit = activityFamilyPlanAddBinding.textEdit;
        Intrinsics.checkNotNullExpressionValue(textEdit, "textEdit");
        ViewExtKt.hideKeyboard(textEdit);
    }
}
