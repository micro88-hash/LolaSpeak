package com.lolaspeak.lolaspeak.modules.faqitem.activity;

import android.content.res.Resources;
import android.os.Bundle;
import android.view.View;
import com.lolaspeak.lolaspeak.components.LocalizedActivity;
import com.lolaspeak.lolaspeak.databinding.ActivityFaqItemBinding;
import com.lolaspeak.lolaspeak.extensions.ResourcesExtKt;
import com.lolaspeak.lolaspeak.modules.faqitem.FaqItemConfigurator;
import com.lolaspeak.lolaspeak.modules.faqitem.interactor.FaqItemInteractorInput;
import com.lolaspeak.lolaspeak.modules.faqitem.router.FaqItemRouterInput;
import com.lolaspeak.lolaspeak.networking.model.faq.FaqItem;
import com.r0adkll.slidr.Slidr;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: FaqItemActivity.kt */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 \u00152\u00020\u00012\u00020\u0002:\u0001\u0015B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0012\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eH\u0014J\u0016\u0010\u000f\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bJ\b\u0010\u0010\u001a\u00020\fH\u0002J\b\u0010\u0011\u001a\u00020\fH\u0016J\u0010\u0010\u0012\u001a\u00020\f2\u0006\u0010\u0013\u001a\u00020\u0014H\u0016R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082.¢\u0006\u0002\n\u0000¨\u0006\u0016"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/faqitem/activity/FaqItemActivity;", "Lcom/lolaspeak/lolaspeak/components/LocalizedActivity;", "Lcom/lolaspeak/lolaspeak/modules/faqitem/activity/FaqItemActivityInput;", "<init>", "()V", "interactor", "Lcom/lolaspeak/lolaspeak/modules/faqitem/interactor/FaqItemInteractorInput;", "router", "Lcom/lolaspeak/lolaspeak/modules/faqitem/router/FaqItemRouterInput;", "binding", "Lcom/lolaspeak/lolaspeak/databinding/ActivityFaqItemBinding;", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "configure", "configureView", "close", "displayFaqItem", "item", "Lcom/lolaspeak/lolaspeak/networking/model/faq/FaqItem;", "Companion", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class FaqItemActivity extends LocalizedActivity implements FaqItemActivityInput {
    public static final String FAQ_ITEM_EXTRA = "FAQ_ITEM_EXTRA";
    private ActivityFaqItemBinding binding;
    private FaqItemInteractorInput interactor;
    private FaqItemRouterInput router;

    @Override // com.lolaspeak.lolaspeak.components.LocalizedActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ActivityFaqItemBinding inflate = ActivityFaqItemBinding.inflate(getLayoutInflater());
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        this.binding = inflate;
        FaqItemInteractorInput faqItemInteractorInput = null;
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
        FaqItemConfigurator.INSTANCE.configure(this);
        configureView();
        FaqItemInteractorInput faqItemInteractorInput2 = this.interactor;
        if (faqItemInteractorInput2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
        } else {
            faqItemInteractorInput = faqItemInteractorInput2;
        }
        faqItemInteractorInput.initialize();
    }

    public final void configure(FaqItemInteractorInput interactor, FaqItemRouterInput router) {
        Intrinsics.checkNotNullParameter(interactor, "interactor");
        Intrinsics.checkNotNullParameter(router, "router");
        this.interactor = interactor;
        this.router = router;
    }

    private final void configureView() {
        ActivityFaqItemBinding activityFaqItemBinding = this.binding;
        if (activityFaqItemBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityFaqItemBinding = null;
        }
        activityFaqItemBinding.closeButton.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.faqitem.activity.FaqItemActivity$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                FaqItemActivity.configureView$lambda$0(FaqItemActivity.this, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void configureView$lambda$0(FaqItemActivity faqItemActivity, View view) {
        FaqItemInteractorInput faqItemInteractorInput = faqItemActivity.interactor;
        if (faqItemInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            faqItemInteractorInput = null;
        }
        faqItemInteractorInput.close();
    }

    @Override // com.lolaspeak.lolaspeak.modules.faqitem.activity.FaqItemActivityInput
    public void close() {
        FaqItemRouterInput faqItemRouterInput = this.router;
        if (faqItemRouterInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("router");
            faqItemRouterInput = null;
        }
        faqItemRouterInput.close();
    }

    @Override // com.lolaspeak.lolaspeak.modules.faqitem.activity.FaqItemActivityInput
    public void displayFaqItem(FaqItem item) {
        Intrinsics.checkNotNullParameter(item, "item");
        ActivityFaqItemBinding activityFaqItemBinding = this.binding;
        ActivityFaqItemBinding activityFaqItemBinding2 = null;
        if (activityFaqItemBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityFaqItemBinding = null;
        }
        activityFaqItemBinding.titleTextView.setText(item.getName());
        ActivityFaqItemBinding activityFaqItemBinding3 = this.binding;
        if (activityFaqItemBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            activityFaqItemBinding2 = activityFaqItemBinding3;
        }
        activityFaqItemBinding2.descriptionTextView.setText(item.getDescription());
    }
}
