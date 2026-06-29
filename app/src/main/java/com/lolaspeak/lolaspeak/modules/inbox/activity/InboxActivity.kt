package com.lolaspeak.lolaspeak.modules.inbox.activity;

import android.os.Bundle;
import android.view.View;
import androidx.core.graphics.Insets;
import androidx.core.view.OnApplyWindowInsetsListener;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.ConcatAdapter;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.lolaspeak.lolaspeak.components.LocalizedActivity;
import com.lolaspeak.lolaspeak.databinding.ActivityInboxBinding;
import com.lolaspeak.lolaspeak.modules.inbox.InboxConfigurator;
import com.lolaspeak.lolaspeak.modules.inbox.adapters.InboxHeaderAdapter;
import com.lolaspeak.lolaspeak.modules.inbox.adapters.InboxItemAdapter;
import com.lolaspeak.lolaspeak.modules.inbox.interactor.InboxInteractorInput;
import com.lolaspeak.lolaspeak.modules.inbox.model.InboxItem;
import com.lolaspeak.lolaspeak.modules.inbox.router.InboxRouterInput;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: InboxActivity.kt */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0012\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u0014J\b\u0010\u0011\u001a\u00020\u000eH\u0014J\u0016\u0010\u0012\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bJ\b\u0010\u0013\u001a\u00020\u000eH\u0002J\b\u0010\u0014\u001a\u00020\u000eH\u0016J\b\u0010\u0015\u001a\u00020\u000eH\u0016J\u0016\u0010\u0016\u001a\u00020\u000e2\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00190\u0018H\u0016J\u0010\u0010\u001a\u001a\u00020\u000e2\u0006\u0010\u001b\u001a\u00020\u001cH\u0016J\u0010\u0010\u001d\u001a\u00020\u000e2\u0006\u0010\u001e\u001a\u00020\u001cH\u0016R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082.¢\u0006\u0002\n\u0000¨\u0006\u001f"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/inbox/activity/InboxActivity;", "Lcom/lolaspeak/lolaspeak/components/LocalizedActivity;", "Lcom/lolaspeak/lolaspeak/modules/inbox/activity/InboxActivityInput;", "<init>", "()V", "interactor", "Lcom/lolaspeak/lolaspeak/modules/inbox/interactor/InboxInteractorInput;", "router", "Lcom/lolaspeak/lolaspeak/modules/inbox/router/InboxRouterInput;", "binding", "Lcom/lolaspeak/lolaspeak/databinding/ActivityInboxBinding;", "inboxItemAdapter", "Lcom/lolaspeak/lolaspeak/modules/inbox/adapters/InboxItemAdapter;", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "onResume", "configure", "configureView", "hideLoader", "close", "displayInboxItems", "items", "", "Lcom/lolaspeak/lolaspeak/modules/inbox/model/InboxItem;", "displayInboxTip", "tipId", "", "updateInboxItemsAt", "index", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class InboxActivity extends LocalizedActivity implements InboxActivityInput {
    private ActivityInboxBinding binding;
    private InboxItemAdapter inboxItemAdapter;
    private InboxInteractorInput interactor;
    private InboxRouterInput router;

    @Override // com.lolaspeak.lolaspeak.components.LocalizedActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ActivityInboxBinding inflate = ActivityInboxBinding.inflate(getLayoutInflater());
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        this.binding = inflate;
        if (inflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            inflate = null;
        }
        setContentView(inflate.getRoot());
        InboxConfigurator.INSTANCE.configure(this);
        configureView();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onResume() {
        super.onResume();
        InboxInteractorInput inboxInteractorInput = this.interactor;
        if (inboxInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            inboxInteractorInput = null;
        }
        inboxInteractorInput.initialize();
    }

    public final void configure(InboxInteractorInput interactor, InboxRouterInput router) {
        Intrinsics.checkNotNullParameter(interactor, "interactor");
        Intrinsics.checkNotNullParameter(router, "router");
        this.interactor = interactor;
        this.router = router;
    }

    private final void configureView() {
        ActivityInboxBinding activityInboxBinding = this.binding;
        InboxItemAdapter inboxItemAdapter = null;
        if (activityInboxBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityInboxBinding = null;
        }
        ViewCompat.setOnApplyWindowInsetsListener(activityInboxBinding.inboxRecyclerView, new OnApplyWindowInsetsListener() { // from class: com.lolaspeak.lolaspeak.modules.inbox.activity.InboxActivity$$ExternalSyntheticLambda0
            @Override // androidx.core.view.OnApplyWindowInsetsListener
            public final WindowInsetsCompat onApplyWindowInsets(View view, WindowInsetsCompat windowInsetsCompat) {
                WindowInsetsCompat configureView$lambda$0;
                configureView$lambda$0 = InboxActivity.configureView$lambda$0(view, windowInsetsCompat);
                return configureView$lambda$0;
            }
        });
        ActivityInboxBinding activityInboxBinding2 = this.binding;
        if (activityInboxBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityInboxBinding2 = null;
        }
        activityInboxBinding2.inboxRecyclerView.setLayoutManager(new LinearLayoutManager(this));
        this.inboxItemAdapter = new InboxItemAdapter(new Function1() { // from class: com.lolaspeak.lolaspeak.modules.inbox.activity.InboxActivity$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit configureView$lambda$1;
                configureView$lambda$1 = InboxActivity.configureView$lambda$1(InboxActivity.this, (InboxItem) obj);
                return configureView$lambda$1;
            }
        });
        ActivityInboxBinding activityInboxBinding3 = this.binding;
        if (activityInboxBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityInboxBinding3 = null;
        }
        RecyclerView recyclerView = activityInboxBinding3.inboxRecyclerView;
        RecyclerView.Adapter[] adapterArr = new RecyclerView.Adapter[2];
        adapterArr[0] = new InboxHeaderAdapter(new Function0() { // from class: com.lolaspeak.lolaspeak.modules.inbox.activity.InboxActivity$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Unit configureView$lambda$2;
                configureView$lambda$2 = InboxActivity.configureView$lambda$2(InboxActivity.this);
                return configureView$lambda$2;
            }
        });
        InboxItemAdapter inboxItemAdapter2 = this.inboxItemAdapter;
        if (inboxItemAdapter2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("inboxItemAdapter");
        } else {
            inboxItemAdapter = inboxItemAdapter2;
        }
        adapterArr[1] = inboxItemAdapter;
        recyclerView.setAdapter(new ConcatAdapter((RecyclerView.Adapter<? extends RecyclerView.ViewHolder>[]) adapterArr));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final WindowInsetsCompat configureView$lambda$0(View v, WindowInsetsCompat insets) {
        Intrinsics.checkNotNullParameter(v, "v");
        Intrinsics.checkNotNullParameter(insets, "insets");
        Insets insets2 = insets.getInsets(WindowInsetsCompat.Type.systemBars() | WindowInsetsCompat.Type.displayCutout());
        Intrinsics.checkNotNullExpressionValue(insets2, "getInsets(...)");
        v.setPadding(v.getPaddingLeft(), insets2.top, v.getPaddingRight(), insets2.bottom);
        return insets;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit configureView$lambda$1(InboxActivity inboxActivity, InboxItem it) {
        Intrinsics.checkNotNullParameter(it, "it");
        InboxInteractorInput inboxInteractorInput = inboxActivity.interactor;
        if (inboxInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            inboxInteractorInput = null;
        }
        inboxInteractorInput.requestInboxTip(it);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit configureView$lambda$2(InboxActivity inboxActivity) {
        InboxInteractorInput inboxInteractorInput = inboxActivity.interactor;
        if (inboxInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            inboxInteractorInput = null;
        }
        inboxInteractorInput.close();
        return Unit.INSTANCE;
    }

    @Override // com.lolaspeak.lolaspeak.modules.inbox.activity.InboxActivityInput
    public void hideLoader() {
        ActivityInboxBinding activityInboxBinding = this.binding;
        if (activityInboxBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityInboxBinding = null;
        }
        activityInboxBinding.loader.setVisibility(8);
    }

    @Override // com.lolaspeak.lolaspeak.modules.inbox.activity.InboxActivityInput
    public void close() {
        InboxRouterInput inboxRouterInput = this.router;
        if (inboxRouterInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("router");
            inboxRouterInput = null;
        }
        inboxRouterInput.close();
    }

    @Override // com.lolaspeak.lolaspeak.modules.inbox.activity.InboxActivityInput
    public void displayInboxItems(List<InboxItem> items) {
        Intrinsics.checkNotNullParameter(items, "items");
        InboxItemAdapter inboxItemAdapter = this.inboxItemAdapter;
        if (inboxItemAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("inboxItemAdapter");
            inboxItemAdapter = null;
        }
        inboxItemAdapter.submitList(items);
    }

    @Override // com.lolaspeak.lolaspeak.modules.inbox.activity.InboxActivityInput
    public void displayInboxTip(int tipId) {
        InboxRouterInput inboxRouterInput = this.router;
        if (inboxRouterInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("router");
            inboxRouterInput = null;
        }
        inboxRouterInput.openTipsActivity(tipId);
    }

    @Override // com.lolaspeak.lolaspeak.modules.inbox.activity.InboxActivityInput
    public void updateInboxItemsAt(int index) {
        InboxItemAdapter inboxItemAdapter = this.inboxItemAdapter;
        if (inboxItemAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("inboxItemAdapter");
            inboxItemAdapter = null;
        }
        inboxItemAdapter.notifyItemChanged(index);
    }
}
