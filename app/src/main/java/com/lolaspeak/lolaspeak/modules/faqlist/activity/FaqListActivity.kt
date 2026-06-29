package com.lolaspeak.lolaspeak.modules.faqlist.activity;

import android.content.res.Resources;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.MotionEvent;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.FrameLayout;
import androidx.core.graphics.Insets;
import androidx.core.view.OnApplyWindowInsetsListener;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.core.widget.NestedScrollView;
import androidx.media3.extractor.ts.TsExtractor;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.facebook.login.widget.ToolTipPopup;
import com.lolaspeak.lolaspeak.R;
import com.lolaspeak.lolaspeak.components.InnerNotificationBanner;
import com.lolaspeak.lolaspeak.components.LocalizedActivity;
import com.lolaspeak.lolaspeak.databinding.ActivityFaqListBinding;
import com.lolaspeak.lolaspeak.extensions.ResourcesExtKt;
import com.lolaspeak.lolaspeak.extensions.ViewExtKt;
import com.lolaspeak.lolaspeak.helpers.BackgroundFactory;
import com.lolaspeak.lolaspeak.modules.faqlist.FaqListConfigurator;
import com.lolaspeak.lolaspeak.modules.faqlist.adapters.FaqListItemAdapter;
import com.lolaspeak.lolaspeak.modules.faqlist.interactor.FaqListInteractorInput;
import com.lolaspeak.lolaspeak.modules.faqlist.router.FaqListRouterInput;
import com.lolaspeak.lolaspeak.networking.model.faq.FaqItem;
import com.r0adkll.slidr.Slidr;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: FaqListActivity.kt */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0012\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u0014J\u0016\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bJ\b\u0010\u0012\u001a\u00020\u000eH\u0003J\b\u0010\u0013\u001a\u00020\u000eH\u0002J\b\u0010\u0014\u001a\u00020\u000eH\u0016J\u0010\u0010\u0015\u001a\u00020\u000e2\u0006\u0010\u0016\u001a\u00020\u0017H\u0016J\u0010\u0010\u0018\u001a\u00020\u000e2\u0006\u0010\u0019\u001a\u00020\u0017H\u0016J\u0016\u0010\u001a\u001a\u00020\u000e2\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001d0\u001cH\u0016J\u0010\u0010\u001e\u001a\u00020\u000e2\u0006\u0010\u001f\u001a\u00020\u001dH\u0016J\b\u0010 \u001a\u00020\u000eH\u0016R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082.¢\u0006\u0002\n\u0000¨\u0006!"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/faqlist/activity/FaqListActivity;", "Lcom/lolaspeak/lolaspeak/components/LocalizedActivity;", "Lcom/lolaspeak/lolaspeak/modules/faqlist/activity/FaqListActivityInput;", "<init>", "()V", "interactor", "Lcom/lolaspeak/lolaspeak/modules/faqlist/interactor/FaqListInteractorInput;", "router", "Lcom/lolaspeak/lolaspeak/modules/faqlist/router/FaqListRouterInput;", "binding", "Lcom/lolaspeak/lolaspeak/databinding/ActivityFaqListBinding;", "faqListItemAdapter", "Lcom/lolaspeak/lolaspeak/modules/faqlist/adapters/FaqListItemAdapter;", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "configure", "configureView", "textInputClearFocus", "close", "displayLoaderState", "visible", "", "displaySendButtonState", "enabled", "displayFaqItems", "items", "", "Lcom/lolaspeak/lolaspeak/networking/model/faq/FaqItem;", "displayFaqItem", "item", "displayGratitudeBanner", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class FaqListActivity extends LocalizedActivity implements FaqListActivityInput {
    private ActivityFaqListBinding binding;
    private FaqListItemAdapter faqListItemAdapter;
    private FaqListInteractorInput interactor;
    private FaqListRouterInput router;

    @Override // com.lolaspeak.lolaspeak.components.LocalizedActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ActivityFaqListBinding inflate = ActivityFaqListBinding.inflate(getLayoutInflater());
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        this.binding = inflate;
        FaqListInteractorInput faqListInteractorInput = null;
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
        FaqListConfigurator.INSTANCE.configure(this);
        configureView();
        FaqListInteractorInput faqListInteractorInput2 = this.interactor;
        if (faqListInteractorInput2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
        } else {
            faqListInteractorInput = faqListInteractorInput2;
        }
        faqListInteractorInput.initialize();
    }

    public final void configure(FaqListInteractorInput interactor, FaqListRouterInput router) {
        Intrinsics.checkNotNullParameter(interactor, "interactor");
        Intrinsics.checkNotNullParameter(router, "router");
        this.interactor = interactor;
        this.router = router;
    }

    private final void configureView() {
        final ActivityFaqListBinding activityFaqListBinding = this.binding;
        FaqListItemAdapter faqListItemAdapter = null;
        if (activityFaqListBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityFaqListBinding = null;
        }
        activityFaqListBinding.closeButton.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.faqlist.activity.FaqListActivity$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                FaqListActivity.configureView$lambda$0$0(FaqListActivity.this, view);
            }
        });
        FaqListActivity faqListActivity = this;
        activityFaqListBinding.faqRecyclerView.setLayoutManager(new LinearLayoutManager(faqListActivity));
        this.faqListItemAdapter = new FaqListItemAdapter(new Function1() { // from class: com.lolaspeak.lolaspeak.modules.faqlist.activity.FaqListActivity$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit configureView$lambda$0$1;
                configureView$lambda$0$1 = FaqListActivity.configureView$lambda$0$1(FaqListActivity.this, activityFaqListBinding, (FaqItem) obj);
                return configureView$lambda$0$1;
            }
        });
        RecyclerView recyclerView = activityFaqListBinding.faqRecyclerView;
        FaqListItemAdapter faqListItemAdapter2 = this.faqListItemAdapter;
        if (faqListItemAdapter2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("faqListItemAdapter");
        } else {
            faqListItemAdapter = faqListItemAdapter2;
        }
        recyclerView.setAdapter(faqListItemAdapter);
        ViewCompat.setOnApplyWindowInsetsListener(getWindow().getDecorView(), new OnApplyWindowInsetsListener() { // from class: com.lolaspeak.lolaspeak.modules.faqlist.activity.FaqListActivity$$ExternalSyntheticLambda3
            @Override // androidx.core.view.OnApplyWindowInsetsListener
            public final WindowInsetsCompat onApplyWindowInsets(View view, WindowInsetsCompat windowInsetsCompat) {
                WindowInsetsCompat configureView$lambda$0$2;
                configureView$lambda$0$2 = FaqListActivity.configureView$lambda$0$2(ActivityFaqListBinding.this, view, windowInsetsCompat);
                return configureView$lambda$0$2;
            }
        });
        activityFaqListBinding.questionTextInput.setBackground(BackgroundFactory.textInput$default(BackgroundFactory.INSTANCE, faqListActivity, 0.0f, 0.0f, 6, null));
        EditText questionTextInput = activityFaqListBinding.questionTextInput;
        Intrinsics.checkNotNullExpressionValue(questionTextInput, "questionTextInput");
        questionTextInput.addTextChangedListener(new TextWatcher() { // from class: com.lolaspeak.lolaspeak.modules.faqlist.activity.FaqListActivity$configureView$lambda$0$$inlined$doOnTextChanged$1
            @Override // android.text.TextWatcher
            public void afterTextChanged(Editable s) {
            }

            @Override // android.text.TextWatcher
            public void beforeTextChanged(CharSequence text, int start, int count, int after) {
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(CharSequence text, int start, int before, int count) {
                FaqListInteractorInput faqListInteractorInput;
                faqListInteractorInput = FaqListActivity.this.interactor;
                if (faqListInteractorInput == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("interactor");
                    faqListInteractorInput = null;
                }
                if (text == null) {
                }
                faqListInteractorInput.questionTextChanged(text.toString());
            }
        });
        activityFaqListBinding.sendButton.setBackground(BackgroundFactory.primaryButton$default(BackgroundFactory.INSTANCE, faqListActivity, 0.0f, 0.0f, 6, null));
        activityFaqListBinding.sendButton.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.faqlist.activity.FaqListActivity$$ExternalSyntheticLambda4
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                FaqListActivity.configureView$lambda$0$4(FaqListActivity.this, activityFaqListBinding, view);
            }
        });
        activityFaqListBinding.contentScrollView.setOnTouchListener(new View.OnTouchListener() { // from class: com.lolaspeak.lolaspeak.modules.faqlist.activity.FaqListActivity$$ExternalSyntheticLambda5
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                boolean configureView$lambda$0$5;
                configureView$lambda$0$5 = FaqListActivity.configureView$lambda$0$5(ActivityFaqListBinding.this, this, view, motionEvent);
                return configureView$lambda$0$5;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void configureView$lambda$0$0(FaqListActivity faqListActivity, View view) {
        FaqListInteractorInput faqListInteractorInput = faqListActivity.interactor;
        if (faqListInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            faqListInteractorInput = null;
        }
        faqListInteractorInput.close();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit configureView$lambda$0$1(FaqListActivity faqListActivity, ActivityFaqListBinding activityFaqListBinding, FaqItem it) {
        Intrinsics.checkNotNullParameter(it, "it");
        faqListActivity.textInputClearFocus();
        RecyclerView faqRecyclerView = activityFaqListBinding.faqRecyclerView;
        Intrinsics.checkNotNullExpressionValue(faqRecyclerView, "faqRecyclerView");
        ViewExtKt.performHapticFeedback(faqRecyclerView);
        FaqListInteractorInput faqListInteractorInput = faqListActivity.interactor;
        if (faqListInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            faqListInteractorInput = null;
        }
        faqListInteractorInput.requestFaqItem(it);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final WindowInsetsCompat configureView$lambda$0$2(final ActivityFaqListBinding activityFaqListBinding, View view, WindowInsetsCompat insets) {
        Intrinsics.checkNotNullParameter(view, "<unused var>");
        Intrinsics.checkNotNullParameter(insets, "insets");
        boolean isVisible = insets.isVisible(WindowInsetsCompat.Type.ime());
        int i = insets.getInsets(WindowInsetsCompat.Type.ime()).bottom;
        Insets insets2 = insets.getInsets(WindowInsetsCompat.Type.systemBars() | WindowInsetsCompat.Type.displayCutout());
        Intrinsics.checkNotNullExpressionValue(insets2, "getInsets(...)");
        if (isVisible) {
            NestedScrollView contentScrollView = activityFaqListBinding.contentScrollView;
            Intrinsics.checkNotNullExpressionValue(contentScrollView, "contentScrollView");
            NestedScrollView nestedScrollView = contentScrollView;
            nestedScrollView.setPadding(nestedScrollView.getPaddingLeft(), insets2.top, nestedScrollView.getPaddingRight(), i);
            activityFaqListBinding.contentScrollView.post(new Runnable() { // from class: com.lolaspeak.lolaspeak.modules.faqlist.activity.FaqListActivity$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    FaqListActivity.configureView$lambda$0$2$0(ActivityFaqListBinding.this);
                }
            });
            return insets;
        }
        NestedScrollView contentScrollView2 = activityFaqListBinding.contentScrollView;
        Intrinsics.checkNotNullExpressionValue(contentScrollView2, "contentScrollView");
        NestedScrollView nestedScrollView2 = contentScrollView2;
        nestedScrollView2.setPadding(nestedScrollView2.getPaddingLeft(), insets2.top, nestedScrollView2.getPaddingRight(), insets2.bottom);
        return insets;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void configureView$lambda$0$2$0(ActivityFaqListBinding activityFaqListBinding) {
        activityFaqListBinding.contentScrollView.fullScroll(TsExtractor.TS_STREAM_TYPE_HDMV_DTS);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void configureView$lambda$0$4(FaqListActivity faqListActivity, ActivityFaqListBinding activityFaqListBinding, View view) {
        faqListActivity.textInputClearFocus();
        Button sendButton = activityFaqListBinding.sendButton;
        Intrinsics.checkNotNullExpressionValue(sendButton, "sendButton");
        ViewExtKt.performHapticFeedback(sendButton);
        FaqListInteractorInput faqListInteractorInput = faqListActivity.interactor;
        if (faqListInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            faqListInteractorInput = null;
        }
        CharSequence text = activityFaqListBinding.questionTextInput.getText();
        if (text == null) {
            text = "";
        }
        faqListInteractorInput.sendQuestion(text.toString());
        activityFaqListBinding.questionTextInput.getText().clear();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean configureView$lambda$0$5(ActivityFaqListBinding activityFaqListBinding, FaqListActivity faqListActivity, View view, MotionEvent motionEvent) {
        if (motionEvent.getAction() != 0 || !activityFaqListBinding.questionTextInput.isFocused()) {
            return false;
        }
        faqListActivity.textInputClearFocus();
        return false;
    }

    private final void textInputClearFocus() {
        ActivityFaqListBinding activityFaqListBinding = this.binding;
        ActivityFaqListBinding activityFaqListBinding2 = null;
        if (activityFaqListBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityFaqListBinding = null;
        }
        EditText questionTextInput = activityFaqListBinding.questionTextInput;
        Intrinsics.checkNotNullExpressionValue(questionTextInput, "questionTextInput");
        ViewExtKt.hideKeyboard(questionTextInput);
        ActivityFaqListBinding activityFaqListBinding3 = this.binding;
        if (activityFaqListBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            activityFaqListBinding2 = activityFaqListBinding3;
        }
        activityFaqListBinding2.questionTextInput.clearFocus();
    }

    @Override // com.lolaspeak.lolaspeak.modules.faqlist.activity.FaqListActivityInput
    public void close() {
        FaqListRouterInput faqListRouterInput = this.router;
        if (faqListRouterInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("router");
            faqListRouterInput = null;
        }
        faqListRouterInput.close();
    }

    @Override // com.lolaspeak.lolaspeak.modules.faqlist.activity.FaqListActivityInput
    public void displayLoaderState(boolean visible) {
        ActivityFaqListBinding activityFaqListBinding = this.binding;
        if (activityFaqListBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityFaqListBinding = null;
        }
        FrameLayout loader = activityFaqListBinding.loader;
        Intrinsics.checkNotNullExpressionValue(loader, "loader");
        loader.setVisibility(visible ? 0 : 8);
    }

    @Override // com.lolaspeak.lolaspeak.modules.faqlist.activity.FaqListActivityInput
    public void displaySendButtonState(boolean enabled) {
        ActivityFaqListBinding activityFaqListBinding = this.binding;
        if (activityFaqListBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityFaqListBinding = null;
        }
        activityFaqListBinding.sendButton.setEnabled(enabled);
    }

    @Override // com.lolaspeak.lolaspeak.modules.faqlist.activity.FaqListActivityInput
    public void displayFaqItems(List<FaqItem> items) {
        Intrinsics.checkNotNullParameter(items, "items");
        FaqListItemAdapter faqListItemAdapter = this.faqListItemAdapter;
        if (faqListItemAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("faqListItemAdapter");
            faqListItemAdapter = null;
        }
        faqListItemAdapter.submitList(items);
    }

    @Override // com.lolaspeak.lolaspeak.modules.faqlist.activity.FaqListActivityInput
    public void displayFaqItem(FaqItem item) {
        Intrinsics.checkNotNullParameter(item, "item");
        FaqListRouterInput faqListRouterInput = this.router;
        if (faqListRouterInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("router");
            faqListRouterInput = null;
        }
        faqListRouterInput.openFaqItem(item);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.lolaspeak.lolaspeak.modules.faqlist.activity.FaqListActivityInput
    public void displayGratitudeBanner() {
        InnerNotificationBanner.Builder duration = new InnerNotificationBanner.Builder(this, null, 2, 0 == true ? 1 : 0).type(InnerNotificationBanner.NotificationType.SUCCESS).duration(ToolTipPopup.DEFAULT_POPUP_DISPLAY_TIME);
        String string = getString(R.string.banner_issue_gratitude_title);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        InnerNotificationBanner.Builder title = duration.title(string);
        String string2 = getString(R.string.banner_issue_gratitude_subtitle);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        title.message(string2).show();
    }
}
