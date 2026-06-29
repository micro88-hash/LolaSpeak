package com.lolaspeak.lolaspeak.modules.grammartheory.activity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.webkit.WebView;
import android.widget.Button;
import android.widget.LinearLayout;
import com.lolaspeak.lolaspeak.components.LocalizedActivity;
import com.lolaspeak.lolaspeak.databinding.ActivityGrammarTheoryBinding;
import com.lolaspeak.lolaspeak.extensions.WebViewExtKt;
import com.lolaspeak.lolaspeak.helpers.BackgroundFactory;
import com.lolaspeak.lolaspeak.modules.grammartheory.GrammarTheoryConfigurator;
import com.lolaspeak.lolaspeak.modules.grammartheory.interactor.GrammarTheoryInteractorInput;
import com.lolaspeak.lolaspeak.modules.grammartheory.router.GrammarTheoryRouterInput;
import com.lolaspeak.lolaspeak.networking.model.grammar.GrammarNextPractice;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: GrammarTheoryActivity.kt */
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u0000 \u001f2\u00020\u00012\u00020\u0002:\u0001\u001fB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0012\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eH\u0014J\u0016\u0010\u000f\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bJ\b\u0010\u0010\u001a\u00020\fH\u0003J\b\u0010\u0011\u001a\u00020\fH\u0016J\u0010\u0010\u0012\u001a\u00020\f2\u0006\u0010\u0013\u001a\u00020\u0014H\u0016J\u0010\u0010\u0015\u001a\u00020\f2\u0006\u0010\u0016\u001a\u00020\u0017H\u0016J\u0010\u0010\u0018\u001a\u00020\f2\u0006\u0010\u0019\u001a\u00020\u001aH\u0016J\u0010\u0010\u001b\u001a\u00020\f2\u0006\u0010\u001c\u001a\u00020\u001dH\u0016J\u0010\u0010\u001e\u001a\u00020\f2\u0006\u0010\u0013\u001a\u00020\u0014H\u0016R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082.¢\u0006\u0002\n\u0000¨\u0006 "}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/grammartheory/activity/GrammarTheoryActivity;", "Lcom/lolaspeak/lolaspeak/components/LocalizedActivity;", "Lcom/lolaspeak/lolaspeak/modules/grammartheory/activity/GrammarTheoryActivityInput;", "<init>", "()V", "interactor", "Lcom/lolaspeak/lolaspeak/modules/grammartheory/interactor/GrammarTheoryInteractorInput;", "router", "Lcom/lolaspeak/lolaspeak/modules/grammartheory/router/GrammarTheoryRouterInput;", "binding", "Lcom/lolaspeak/lolaspeak/databinding/ActivityGrammarTheoryBinding;", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "configure", "configureView", "close", "displayLoaderState", "visible", "", "displayGrammarTheory", "data", "", "displayActivityResult", "nextPractice", "Lcom/lolaspeak/lolaspeak/networking/model/grammar/GrammarNextPractice;", "displayIssueReportModal", "contentId", "", "displayNextButtonState", "Companion", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class GrammarTheoryActivity extends LocalizedActivity implements GrammarTheoryActivityInput {
    public static final String GRAMMAR_EXERCISE_SOURCE_EXTRA = "GRAMMAR_EXERCISE_SOURCE_EXTRA";
    public static final String GRAMMAR_PROGRAM_ID_EXTRA = "GRAMMAR_PROGRAM_ID_EXTRA";
    public static final String GRAMMAR_THEORY_ID_EXTRA = "GRAMMAR_THEORY_ID_EXTRA";
    public static final String IS_AI_CONTENT_EXTRA = "IS_AI_CONTENT_EXTRA";
    public static final String NEXT_PRACTICE_EXTRA = "NEXT_PRACTICE_EXTRA";
    public static final String SHOW_NEXT_BUTTON_EXTRA = "SHOW_NEXT_BUTTON_EXTRA";
    private ActivityGrammarTheoryBinding binding;
    private GrammarTheoryInteractorInput interactor;
    private GrammarTheoryRouterInput router;

    @Override // com.lolaspeak.lolaspeak.components.LocalizedActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ActivityGrammarTheoryBinding inflate = ActivityGrammarTheoryBinding.inflate(getLayoutInflater());
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        this.binding = inflate;
        GrammarTheoryInteractorInput grammarTheoryInteractorInput = null;
        if (inflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            inflate = null;
        }
        setContentView(inflate.getRoot());
        GrammarTheoryConfigurator.INSTANCE.configure(this);
        configureView();
        GrammarTheoryInteractorInput grammarTheoryInteractorInput2 = this.interactor;
        if (grammarTheoryInteractorInput2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
        } else {
            grammarTheoryInteractorInput = grammarTheoryInteractorInput2;
        }
        grammarTheoryInteractorInput.initialize();
    }

    public final void configure(GrammarTheoryInteractorInput interactor, GrammarTheoryRouterInput router) {
        Intrinsics.checkNotNullParameter(interactor, "interactor");
        Intrinsics.checkNotNullParameter(router, "router");
        this.interactor = interactor;
        this.router = router;
    }

    private final void configureView() {
        ActivityGrammarTheoryBinding activityGrammarTheoryBinding = this.binding;
        if (activityGrammarTheoryBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityGrammarTheoryBinding = null;
        }
        activityGrammarTheoryBinding.issueButton.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.grammartheory.activity.GrammarTheoryActivity$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                GrammarTheoryActivity.configureView$lambda$0$0(GrammarTheoryActivity.this, view);
            }
        });
        activityGrammarTheoryBinding.closeButton.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.grammartheory.activity.GrammarTheoryActivity$$ExternalSyntheticLambda2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                GrammarTheoryActivity.configureView$lambda$0$1(GrammarTheoryActivity.this, view);
            }
        });
        activityGrammarTheoryBinding.nextButton.setBackground(BackgroundFactory.primaryButton$default(BackgroundFactory.INSTANCE, this, 0.0f, 0.0f, 6, null));
        activityGrammarTheoryBinding.nextButton.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.grammartheory.activity.GrammarTheoryActivity$$ExternalSyntheticLambda3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                GrammarTheoryActivity.configureView$lambda$0$2(GrammarTheoryActivity.this, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void configureView$lambda$0$0(GrammarTheoryActivity grammarTheoryActivity, View view) {
        GrammarTheoryInteractorInput grammarTheoryInteractorInput = grammarTheoryActivity.interactor;
        if (grammarTheoryInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            grammarTheoryInteractorInput = null;
        }
        grammarTheoryInteractorInput.requestIssue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void configureView$lambda$0$1(GrammarTheoryActivity grammarTheoryActivity, View view) {
        GrammarTheoryInteractorInput grammarTheoryInteractorInput = grammarTheoryActivity.interactor;
        if (grammarTheoryInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            grammarTheoryInteractorInput = null;
        }
        grammarTheoryInteractorInput.requestClose();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void configureView$lambda$0$2(GrammarTheoryActivity grammarTheoryActivity, View view) {
        GrammarTheoryInteractorInput grammarTheoryInteractorInput = grammarTheoryActivity.interactor;
        if (grammarTheoryInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            grammarTheoryInteractorInput = null;
        }
        grammarTheoryInteractorInput.requestNextPractice();
    }

    @Override // com.lolaspeak.lolaspeak.modules.grammartheory.activity.GrammarTheoryActivityInput
    public void close() {
        GrammarTheoryRouterInput grammarTheoryRouterInput = this.router;
        if (grammarTheoryRouterInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("router");
            grammarTheoryRouterInput = null;
        }
        grammarTheoryRouterInput.close();
    }

    @Override // com.lolaspeak.lolaspeak.modules.grammartheory.activity.GrammarTheoryActivityInput
    public void displayLoaderState(boolean visible) {
        ActivityGrammarTheoryBinding activityGrammarTheoryBinding = this.binding;
        if (activityGrammarTheoryBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityGrammarTheoryBinding = null;
        }
        LinearLayout loader = activityGrammarTheoryBinding.loader;
        Intrinsics.checkNotNullExpressionValue(loader, "loader");
        loader.setVisibility(visible ? 0 : 8);
    }

    @Override // com.lolaspeak.lolaspeak.modules.grammartheory.activity.GrammarTheoryActivityInput
    public void displayGrammarTheory(String data) {
        Intrinsics.checkNotNullParameter(data, "data");
        ActivityGrammarTheoryBinding activityGrammarTheoryBinding = this.binding;
        if (activityGrammarTheoryBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityGrammarTheoryBinding = null;
        }
        WebView webView = activityGrammarTheoryBinding.webView;
        Intrinsics.checkNotNullExpressionValue(webView, "webView");
        WebViewExtKt.loadHtml(webView, data, new Function0() { // from class: com.lolaspeak.lolaspeak.modules.grammartheory.activity.GrammarTheoryActivity$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Unit displayGrammarTheory$lambda$0;
                displayGrammarTheory$lambda$0 = GrammarTheoryActivity.displayGrammarTheory$lambda$0(GrammarTheoryActivity.this);
                return displayGrammarTheory$lambda$0;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit displayGrammarTheory$lambda$0(GrammarTheoryActivity grammarTheoryActivity) {
        GrammarTheoryInteractorInput grammarTheoryInteractorInput = grammarTheoryActivity.interactor;
        if (grammarTheoryInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            grammarTheoryInteractorInput = null;
        }
        grammarTheoryInteractorInput.onPageLoaded();
        return Unit.INSTANCE;
    }

    @Override // com.lolaspeak.lolaspeak.modules.grammartheory.activity.GrammarTheoryActivityInput
    public void displayActivityResult(GrammarNextPractice nextPractice) {
        Intrinsics.checkNotNullParameter(nextPractice, "nextPractice");
        Intent intent = new Intent();
        intent.putExtra("NEXT_PRACTICE_EXTRA", nextPractice);
        setResult(-1, intent);
    }

    @Override // com.lolaspeak.lolaspeak.modules.grammartheory.activity.GrammarTheoryActivityInput
    public void displayIssueReportModal(int contentId) {
        GrammarTheoryRouterInput grammarTheoryRouterInput = this.router;
        if (grammarTheoryRouterInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("router");
            grammarTheoryRouterInput = null;
        }
        grammarTheoryRouterInput.openIssueReportModal(contentId);
    }

    @Override // com.lolaspeak.lolaspeak.modules.grammartheory.activity.GrammarTheoryActivityInput
    public void displayNextButtonState(boolean visible) {
        ActivityGrammarTheoryBinding activityGrammarTheoryBinding = this.binding;
        if (activityGrammarTheoryBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityGrammarTheoryBinding = null;
        }
        Button nextButton = activityGrammarTheoryBinding.nextButton;
        Intrinsics.checkNotNullExpressionValue(nextButton, "nextButton");
        nextButton.setVisibility(visible ? 0 : 8);
    }
}
