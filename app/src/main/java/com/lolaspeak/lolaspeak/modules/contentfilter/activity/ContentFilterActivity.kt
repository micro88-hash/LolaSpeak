package com.lolaspeak.lolaspeak.modules.contentfilter.activity;

import android.os.Bundle;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.lolaspeak.lolaspeak.components.LocalizedActivity;
import com.lolaspeak.lolaspeak.components.RecyclerViewSpacerItemDecoration;
import com.lolaspeak.lolaspeak.databinding.ActivityContentFilterBinding;
import com.lolaspeak.lolaspeak.extensions.ViewExtKt;
import com.lolaspeak.lolaspeak.helpers.UIHelper;
import com.lolaspeak.lolaspeak.modules.contentfilter.ContentFilterConfigurator;
import com.lolaspeak.lolaspeak.modules.contentfilter.adapters.ContentFilterAdapter;
import com.lolaspeak.lolaspeak.modules.contentfilter.interactor.ContentFilterInteractorInput;
import com.lolaspeak.lolaspeak.modules.contentfilter.model.ContentFilter;
import com.lolaspeak.lolaspeak.modules.contentfilter.router.ContentFilterRouterInput;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ContentFilterActivity.kt */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0002\u0018\u0000 \u001a2\u00020\u00012\u00020\u0002:\u0001\u001aB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0012\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u0014J\u0016\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bJ\b\u0010\u0012\u001a\u00020\u000eH\u0002J\b\u0010\u0013\u001a\u00020\u000eH\u0016J\u0010\u0010\u0014\u001a\u00020\u000e2\u0006\u0010\u0015\u001a\u00020\u0016H\u0016J\u0016\u0010\u0017\u001a\u00020\u000e2\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00160\u0019H\u0016R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082.¢\u0006\u0002\n\u0000¨\u0006\u001b"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/contentfilter/activity/ContentFilterActivity;", "Lcom/lolaspeak/lolaspeak/components/LocalizedActivity;", "Lcom/lolaspeak/lolaspeak/modules/contentfilter/activity/ContentFilterActivityInput;", "<init>", "()V", "interactor", "Lcom/lolaspeak/lolaspeak/modules/contentfilter/interactor/ContentFilterInteractorInput;", "router", "Lcom/lolaspeak/lolaspeak/modules/contentfilter/router/ContentFilterRouterInput;", "binding", "Lcom/lolaspeak/lolaspeak/databinding/ActivityContentFilterBinding;", "contentFilterAdapter", "Lcom/lolaspeak/lolaspeak/modules/contentfilter/adapters/ContentFilterAdapter;", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "configure", "configureView", "close", "closeWithResult", "contentFilter", "Lcom/lolaspeak/lolaspeak/modules/contentfilter/model/ContentFilter;", "displayContentFilterItems", "items", "", "Companion", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class ContentFilterActivity extends LocalizedActivity implements ContentFilterActivityInput {
    public static final String CONTENT_FILTER_REQUEST_EXTRA = "CONTENT_FILTER_REQUEST_EXTRA";
    public static final String CONTENT_FILTER_RESULT_EXTRA = "CONTENT_FILTER_RESULT_EXTRA";
    private ActivityContentFilterBinding binding;
    private ContentFilterAdapter contentFilterAdapter;
    private ContentFilterInteractorInput interactor;
    private ContentFilterRouterInput router;

    @Override // com.lolaspeak.lolaspeak.components.LocalizedActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ActivityContentFilterBinding inflate = ActivityContentFilterBinding.inflate(getLayoutInflater());
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        this.binding = inflate;
        ContentFilterInteractorInput contentFilterInteractorInput = null;
        if (inflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            inflate = null;
        }
        setContentView(inflate.getRoot());
        ContentFilterConfigurator.INSTANCE.configure(this);
        configureView();
        ContentFilterInteractorInput contentFilterInteractorInput2 = this.interactor;
        if (contentFilterInteractorInput2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
        } else {
            contentFilterInteractorInput = contentFilterInteractorInput2;
        }
        contentFilterInteractorInput.initialize();
    }

    public final void configure(ContentFilterInteractorInput interactor, ContentFilterRouterInput router) {
        Intrinsics.checkNotNullParameter(interactor, "interactor");
        Intrinsics.checkNotNullParameter(router, "router");
        this.interactor = interactor;
        this.router = router;
    }

    private final void configureView() {
        final ActivityContentFilterBinding activityContentFilterBinding = this.binding;
        ContentFilterAdapter contentFilterAdapter = null;
        if (activityContentFilterBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityContentFilterBinding = null;
        }
        activityContentFilterBinding.closeButton.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.contentfilter.activity.ContentFilterActivity$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ContentFilterActivity.configureView$lambda$0$0(ContentFilterActivity.this, view);
            }
        });
        ContentFilterActivity contentFilterActivity = this;
        activityContentFilterBinding.contentFilterRecyclerView.setLayoutManager(new LinearLayoutManager(contentFilterActivity));
        activityContentFilterBinding.contentFilterRecyclerView.addItemDecoration(new RecyclerViewSpacerItemDecoration(UIHelper.dip2px(contentFilterActivity, 12.0f), 0, false, 6, null));
        this.contentFilterAdapter = new ContentFilterAdapter(new Function1() { // from class: com.lolaspeak.lolaspeak.modules.contentfilter.activity.ContentFilterActivity$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit configureView$lambda$0$1;
                configureView$lambda$0$1 = ContentFilterActivity.configureView$lambda$0$1(ActivityContentFilterBinding.this, this, (ContentFilter) obj);
                return configureView$lambda$0$1;
            }
        });
        RecyclerView recyclerView = activityContentFilterBinding.contentFilterRecyclerView;
        ContentFilterAdapter contentFilterAdapter2 = this.contentFilterAdapter;
        if (contentFilterAdapter2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("contentFilterAdapter");
        } else {
            contentFilterAdapter = contentFilterAdapter2;
        }
        recyclerView.setAdapter(contentFilterAdapter);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void configureView$lambda$0$0(ContentFilterActivity contentFilterActivity, View view) {
        ContentFilterInteractorInput contentFilterInteractorInput = contentFilterActivity.interactor;
        if (contentFilterInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            contentFilterInteractorInput = null;
        }
        contentFilterInteractorInput.close();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit configureView$lambda$0$1(ActivityContentFilterBinding activityContentFilterBinding, ContentFilterActivity contentFilterActivity, ContentFilter it) {
        Intrinsics.checkNotNullParameter(it, "it");
        RecyclerView contentFilterRecyclerView = activityContentFilterBinding.contentFilterRecyclerView;
        Intrinsics.checkNotNullExpressionValue(contentFilterRecyclerView, "contentFilterRecyclerView");
        ViewExtKt.performHapticFeedback(contentFilterRecyclerView);
        ContentFilterInteractorInput contentFilterInteractorInput = contentFilterActivity.interactor;
        if (contentFilterInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            contentFilterInteractorInput = null;
        }
        contentFilterInteractorInput.contentFilterSelected(it);
        return Unit.INSTANCE;
    }

    @Override // com.lolaspeak.lolaspeak.modules.contentfilter.activity.ContentFilterActivityInput
    public void close() {
        ContentFilterRouterInput contentFilterRouterInput = this.router;
        if (contentFilterRouterInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("router");
            contentFilterRouterInput = null;
        }
        contentFilterRouterInput.close();
    }

    @Override // com.lolaspeak.lolaspeak.modules.contentfilter.activity.ContentFilterActivityInput
    public void closeWithResult(ContentFilter contentFilter) {
        Intrinsics.checkNotNullParameter(contentFilter, "contentFilter");
        ContentFilterRouterInput contentFilterRouterInput = this.router;
        if (contentFilterRouterInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("router");
            contentFilterRouterInput = null;
        }
        contentFilterRouterInput.closeWithResult(contentFilter);
    }

    @Override // com.lolaspeak.lolaspeak.modules.contentfilter.activity.ContentFilterActivityInput
    public void displayContentFilterItems(List<ContentFilter> items) {
        Intrinsics.checkNotNullParameter(items, "items");
        ContentFilterAdapter contentFilterAdapter = this.contentFilterAdapter;
        if (contentFilterAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("contentFilterAdapter");
            contentFilterAdapter = null;
        }
        contentFilterAdapter.submitList(items);
    }
}
