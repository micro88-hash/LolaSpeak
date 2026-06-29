package com.lolaspeak.lolaspeak.modules.giftpurchaselist.activity;

import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import androidx.core.content.FileProvider;
import androidx.core.graphics.Insets;
import androidx.core.view.OnApplyWindowInsetsListener;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.lolaspeak.lolaspeak.R;
import com.lolaspeak.lolaspeak.components.LocalizedActivity;
import com.lolaspeak.lolaspeak.databinding.ActivityGiftPurchaseListBinding;
import com.lolaspeak.lolaspeak.extensions.ContextExtKt;
import com.lolaspeak.lolaspeak.extensions.ViewExtKt;
import com.lolaspeak.lolaspeak.modules.giftpurchaselist.GiftPurchaseListConfigurator;
import com.lolaspeak.lolaspeak.modules.giftpurchaselist.adapters.GiftPurchaseListItemAdapter;
import com.lolaspeak.lolaspeak.modules.giftpurchaselist.interactor.GiftPurchaseListInteractorInput;
import com.lolaspeak.lolaspeak.modules.giftpurchaselist.router.GiftPurchaseListRouterInput;
import com.lolaspeak.lolaspeak.networking.model.gift.GiftPurchase;
import java.io.File;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: GiftPurchaseListActivity.kt */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0012\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u0014J\u0016\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bJ\b\u0010\u0012\u001a\u00020\u000eH\u0002J\b\u0010\u0013\u001a\u00020\u000eH\u0016J\u0010\u0010\u0014\u001a\u00020\u000e2\u0006\u0010\u0015\u001a\u00020\u0016H\u0016J\u0016\u0010\u0017\u001a\u00020\u000e2\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u001a0\u0019H\u0016J\u0018\u0010\u001b\u001a\u00020\u000e2\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001fH\u0016R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082.¢\u0006\u0002\n\u0000¨\u0006 "}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/giftpurchaselist/activity/GiftPurchaseListActivity;", "Lcom/lolaspeak/lolaspeak/components/LocalizedActivity;", "Lcom/lolaspeak/lolaspeak/modules/giftpurchaselist/activity/GiftPurchaseListActivityInput;", "<init>", "()V", "interactor", "Lcom/lolaspeak/lolaspeak/modules/giftpurchaselist/interactor/GiftPurchaseListInteractorInput;", "router", "Lcom/lolaspeak/lolaspeak/modules/giftpurchaselist/router/GiftPurchaseListRouterInput;", "binding", "Lcom/lolaspeak/lolaspeak/databinding/ActivityGiftPurchaseListBinding;", "giftPurchaseListItemAdapter", "Lcom/lolaspeak/lolaspeak/modules/giftpurchaselist/adapters/GiftPurchaseListItemAdapter;", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "configure", "configureView", "close", "displayLoaderState", "visible", "", "displayGiftPurchaseList", "purchases", "", "Lcom/lolaspeak/lolaspeak/networking/model/gift/GiftPurchase;", "displayActivationCodeShare", "totalMonths", "", "code", "", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class GiftPurchaseListActivity extends LocalizedActivity implements GiftPurchaseListActivityInput {
    private ActivityGiftPurchaseListBinding binding;
    private GiftPurchaseListItemAdapter giftPurchaseListItemAdapter;
    private GiftPurchaseListInteractorInput interactor;
    private GiftPurchaseListRouterInput router;

    @Override // com.lolaspeak.lolaspeak.components.LocalizedActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ActivityGiftPurchaseListBinding inflate = ActivityGiftPurchaseListBinding.inflate(getLayoutInflater());
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        this.binding = inflate;
        GiftPurchaseListInteractorInput giftPurchaseListInteractorInput = null;
        if (inflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            inflate = null;
        }
        setContentView(inflate.getRoot());
        GiftPurchaseListConfigurator.INSTANCE.configure(this);
        configureView();
        GiftPurchaseListInteractorInput giftPurchaseListInteractorInput2 = this.interactor;
        if (giftPurchaseListInteractorInput2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
        } else {
            giftPurchaseListInteractorInput = giftPurchaseListInteractorInput2;
        }
        giftPurchaseListInteractorInput.initialize();
    }

    public final void configure(GiftPurchaseListInteractorInput interactor, GiftPurchaseListRouterInput router) {
        Intrinsics.checkNotNullParameter(interactor, "interactor");
        Intrinsics.checkNotNullParameter(router, "router");
        this.interactor = interactor;
        this.router = router;
    }

    private final void configureView() {
        ActivityGiftPurchaseListBinding activityGiftPurchaseListBinding = this.binding;
        GiftPurchaseListItemAdapter giftPurchaseListItemAdapter = null;
        if (activityGiftPurchaseListBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityGiftPurchaseListBinding = null;
        }
        ViewCompat.setOnApplyWindowInsetsListener(activityGiftPurchaseListBinding.giftPurchaseRecyclerView, new OnApplyWindowInsetsListener() { // from class: com.lolaspeak.lolaspeak.modules.giftpurchaselist.activity.GiftPurchaseListActivity$$ExternalSyntheticLambda0
            @Override // androidx.core.view.OnApplyWindowInsetsListener
            public final WindowInsetsCompat onApplyWindowInsets(View view, WindowInsetsCompat windowInsetsCompat) {
                WindowInsetsCompat configureView$lambda$0;
                configureView$lambda$0 = GiftPurchaseListActivity.configureView$lambda$0(view, windowInsetsCompat);
                return configureView$lambda$0;
            }
        });
        ActivityGiftPurchaseListBinding activityGiftPurchaseListBinding2 = this.binding;
        if (activityGiftPurchaseListBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityGiftPurchaseListBinding2 = null;
        }
        activityGiftPurchaseListBinding2.closeButton.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.giftpurchaselist.activity.GiftPurchaseListActivity$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                GiftPurchaseListActivity.configureView$lambda$1(GiftPurchaseListActivity.this, view);
            }
        });
        this.giftPurchaseListItemAdapter = new GiftPurchaseListItemAdapter(new Function1() { // from class: com.lolaspeak.lolaspeak.modules.giftpurchaselist.activity.GiftPurchaseListActivity$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit configureView$lambda$2;
                configureView$lambda$2 = GiftPurchaseListActivity.configureView$lambda$2(GiftPurchaseListActivity.this, (GiftPurchase) obj);
                return configureView$lambda$2;
            }
        });
        ActivityGiftPurchaseListBinding activityGiftPurchaseListBinding3 = this.binding;
        if (activityGiftPurchaseListBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityGiftPurchaseListBinding3 = null;
        }
        activityGiftPurchaseListBinding3.giftPurchaseRecyclerView.setLayoutManager(new LinearLayoutManager(this));
        ActivityGiftPurchaseListBinding activityGiftPurchaseListBinding4 = this.binding;
        if (activityGiftPurchaseListBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityGiftPurchaseListBinding4 = null;
        }
        RecyclerView recyclerView = activityGiftPurchaseListBinding4.giftPurchaseRecyclerView;
        GiftPurchaseListItemAdapter giftPurchaseListItemAdapter2 = this.giftPurchaseListItemAdapter;
        if (giftPurchaseListItemAdapter2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("giftPurchaseListItemAdapter");
        } else {
            giftPurchaseListItemAdapter = giftPurchaseListItemAdapter2;
        }
        recyclerView.setAdapter(giftPurchaseListItemAdapter);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final WindowInsetsCompat configureView$lambda$0(View v, WindowInsetsCompat insets) {
        Intrinsics.checkNotNullParameter(v, "v");
        Intrinsics.checkNotNullParameter(insets, "insets");
        Insets insets2 = insets.getInsets(WindowInsetsCompat.Type.systemBars() | WindowInsetsCompat.Type.displayCutout());
        Intrinsics.checkNotNullExpressionValue(insets2, "getInsets(...)");
        v.setPadding(v.getPaddingLeft(), v.getPaddingTop(), v.getPaddingRight(), insets2.bottom);
        return insets;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void configureView$lambda$1(GiftPurchaseListActivity giftPurchaseListActivity, View view) {
        GiftPurchaseListInteractorInput giftPurchaseListInteractorInput = giftPurchaseListActivity.interactor;
        if (giftPurchaseListInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            giftPurchaseListInteractorInput = null;
        }
        giftPurchaseListInteractorInput.close();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit configureView$lambda$2(GiftPurchaseListActivity giftPurchaseListActivity, GiftPurchase item) {
        Intrinsics.checkNotNullParameter(item, "item");
        ActivityGiftPurchaseListBinding activityGiftPurchaseListBinding = giftPurchaseListActivity.binding;
        GiftPurchaseListInteractorInput giftPurchaseListInteractorInput = null;
        if (activityGiftPurchaseListBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityGiftPurchaseListBinding = null;
        }
        RecyclerView giftPurchaseRecyclerView = activityGiftPurchaseListBinding.giftPurchaseRecyclerView;
        Intrinsics.checkNotNullExpressionValue(giftPurchaseRecyclerView, "giftPurchaseRecyclerView");
        ViewExtKt.performHapticFeedback(giftPurchaseRecyclerView);
        GiftPurchaseListInteractorInput giftPurchaseListInteractorInput2 = giftPurchaseListActivity.interactor;
        if (giftPurchaseListInteractorInput2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
        } else {
            giftPurchaseListInteractorInput = giftPurchaseListInteractorInput2;
        }
        giftPurchaseListInteractorInput.requestActivationCodeShare(item);
        return Unit.INSTANCE;
    }

    @Override // com.lolaspeak.lolaspeak.modules.giftpurchaselist.activity.GiftPurchaseListActivityInput
    public void close() {
        GiftPurchaseListRouterInput giftPurchaseListRouterInput = this.router;
        if (giftPurchaseListRouterInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("router");
            giftPurchaseListRouterInput = null;
        }
        giftPurchaseListRouterInput.close();
    }

    @Override // com.lolaspeak.lolaspeak.modules.giftpurchaselist.activity.GiftPurchaseListActivityInput
    public void displayLoaderState(boolean visible) {
        ActivityGiftPurchaseListBinding activityGiftPurchaseListBinding = this.binding;
        if (activityGiftPurchaseListBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityGiftPurchaseListBinding = null;
        }
        activityGiftPurchaseListBinding.loader.setVisibility(visible ? 0 : 8);
    }

    @Override // com.lolaspeak.lolaspeak.modules.giftpurchaselist.activity.GiftPurchaseListActivityInput
    public void displayGiftPurchaseList(List<GiftPurchase> purchases) {
        Intrinsics.checkNotNullParameter(purchases, "purchases");
        GiftPurchaseListItemAdapter giftPurchaseListItemAdapter = this.giftPurchaseListItemAdapter;
        if (giftPurchaseListItemAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("giftPurchaseListItemAdapter");
            giftPurchaseListItemAdapter = null;
        }
        giftPurchaseListItemAdapter.submitList(purchases);
    }

    @Override // com.lolaspeak.lolaspeak.modules.giftpurchaselist.activity.GiftPurchaseListActivityInput
    public void displayActivationCodeShare(int totalMonths, String code) {
        boolean copyRawFileToFile;
        Intrinsics.checkNotNullParameter(code, "code");
        File file = new File(getFilesDir(), "gift_image.jpg");
        file.deleteOnExit();
        if (totalMonths == 3) {
            int i = R.raw.gift_3_months_image;
            String absolutePath = file.getAbsolutePath();
            Intrinsics.checkNotNullExpressionValue(absolutePath, "getAbsolutePath(...)");
            copyRawFileToFile = ContextExtKt.copyRawFileToFile(this, i, absolutePath);
        } else if (totalMonths != 12) {
            copyRawFileToFile = false;
        } else {
            int i2 = R.raw.gift_12_months_image;
            String absolutePath2 = file.getAbsolutePath();
            Intrinsics.checkNotNullExpressionValue(absolutePath2, "getAbsolutePath(...)");
            copyRawFileToFile = ContextExtKt.copyRawFileToFile(this, i2, absolutePath2);
        }
        if (copyRawFileToFile) {
            Uri uriForFile = FileProvider.getUriForFile(this, getPackageName(), file);
            String quantityString = getResources().getQuantityString(R.plurals.common_plural_months, totalMonths, Integer.valueOf(totalMonths));
            Intrinsics.checkNotNullExpressionValue(quantityString, "getQuantityString(...)");
            String string = getString(R.string.screen_gift_purchase_share_text_content, new Object[]{quantityString, code});
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            GiftPurchaseListRouterInput giftPurchaseListRouterInput = this.router;
            if (giftPurchaseListRouterInput == null) {
                Intrinsics.throwUninitializedPropertyAccessException("router");
                giftPurchaseListRouterInput = null;
            }
            Intrinsics.checkNotNull(uriForFile);
            giftPurchaseListRouterInput.openActivationCodeShare(uriForFile, string);
        }
    }
}
