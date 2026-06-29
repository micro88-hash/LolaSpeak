package com.lolaspeak.lolaspeak.modules.shareimage.activity;

import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.LinearLayout;
import com.lolaspeak.lolaspeak.components.LocalizedActivity;
import com.lolaspeak.lolaspeak.databinding.ActivityShareImageBinding;
import com.lolaspeak.lolaspeak.extensions.ViewExtKt;
import com.lolaspeak.lolaspeak.helpers.BackgroundFactory;
import com.lolaspeak.lolaspeak.modules.shareimage.ShareImageConfigurator;
import com.lolaspeak.lolaspeak.modules.shareimage.interactor.ShareImageInteractorInput;
import com.lolaspeak.lolaspeak.modules.shareimage.router.ShareImageRouterInput;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ShareImageActivity.kt */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \u00162\u00020\u00012\u00020\u0002:\u0001\u0016B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0012\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eH\u0014J\u0016\u0010\u000f\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bJ\b\u0010\u0010\u001a\u00020\fH\u0002J\b\u0010\u0011\u001a\u00020\fH\u0016J\u0010\u0010\u0012\u001a\u00020\f2\u0006\u0010\u0013\u001a\u00020\u0014H\u0016J\u0010\u0010\u0015\u001a\u00020\f2\u0006\u0010\u0013\u001a\u00020\u0014H\u0016R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082.¢\u0006\u0002\n\u0000¨\u0006\u0017"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/shareimage/activity/ShareImageActivity;", "Lcom/lolaspeak/lolaspeak/components/LocalizedActivity;", "Lcom/lolaspeak/lolaspeak/modules/shareimage/activity/ShareImageActivityInput;", "<init>", "()V", "interactor", "Lcom/lolaspeak/lolaspeak/modules/shareimage/interactor/ShareImageInteractorInput;", "router", "Lcom/lolaspeak/lolaspeak/modules/shareimage/router/ShareImageRouterInput;", "binding", "Lcom/lolaspeak/lolaspeak/databinding/ActivityShareImageBinding;", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "configure", "configureView", "close", "displayShareImage", "imageUri", "Landroid/net/Uri;", "displayImage", "Companion", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class ShareImageActivity extends LocalizedActivity implements ShareImageActivityInput {
    public static final String IMAGE_URL_EXTRA = "IMAGE_URL_EXTRA";
    public static final String STREAK_COUNT_EXTRA = "STREAK_COUNT_EXTRA";
    private ActivityShareImageBinding binding;
    private ShareImageInteractorInput interactor;
    private ShareImageRouterInput router;

    @Override // com.lolaspeak.lolaspeak.components.LocalizedActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ActivityShareImageBinding inflate = ActivityShareImageBinding.inflate(getLayoutInflater());
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        this.binding = inflate;
        ShareImageInteractorInput shareImageInteractorInput = null;
        if (inflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            inflate = null;
        }
        setContentView(inflate.getRoot());
        ShareImageConfigurator.INSTANCE.configure(this);
        configureView();
        ShareImageInteractorInput shareImageInteractorInput2 = this.interactor;
        if (shareImageInteractorInput2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
        } else {
            shareImageInteractorInput = shareImageInteractorInput2;
        }
        shareImageInteractorInput.initialize(this);
    }

    public final void configure(ShareImageInteractorInput interactor, ShareImageRouterInput router) {
        Intrinsics.checkNotNullParameter(interactor, "interactor");
        Intrinsics.checkNotNullParameter(router, "router");
        this.interactor = interactor;
        this.router = router;
    }

    private final void configureView() {
        ActivityShareImageBinding activityShareImageBinding = this.binding;
        ActivityShareImageBinding activityShareImageBinding2 = null;
        if (activityShareImageBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityShareImageBinding = null;
        }
        activityShareImageBinding.continueButton.setBackground(BackgroundFactory.primaryButton$default(BackgroundFactory.INSTANCE, this, 0.0f, 0.0f, 6, null));
        ActivityShareImageBinding activityShareImageBinding3 = this.binding;
        if (activityShareImageBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityShareImageBinding3 = null;
        }
        activityShareImageBinding3.continueButton.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.shareimage.activity.ShareImageActivity$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ShareImageActivity.configureView$lambda$0(ShareImageActivity.this, view);
            }
        });
        ActivityShareImageBinding activityShareImageBinding4 = this.binding;
        if (activityShareImageBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            activityShareImageBinding2 = activityShareImageBinding4;
        }
        activityShareImageBinding2.closeButton.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.shareimage.activity.ShareImageActivity$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ShareImageActivity.configureView$lambda$1(ShareImageActivity.this, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void configureView$lambda$0(ShareImageActivity shareImageActivity, View view) {
        ShareImageInteractorInput shareImageInteractorInput = shareImageActivity.interactor;
        if (shareImageInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            shareImageInteractorInput = null;
        }
        shareImageInteractorInput.requestShareImage();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void configureView$lambda$1(ShareImageActivity shareImageActivity, View view) {
        ShareImageInteractorInput shareImageInteractorInput = shareImageActivity.interactor;
        if (shareImageInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            shareImageInteractorInput = null;
        }
        shareImageInteractorInput.close();
    }

    @Override // com.lolaspeak.lolaspeak.modules.shareimage.activity.ShareImageActivityInput
    public void close() {
        ShareImageRouterInput shareImageRouterInput = this.router;
        if (shareImageRouterInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("router");
            shareImageRouterInput = null;
        }
        shareImageRouterInput.close();
    }

    @Override // com.lolaspeak.lolaspeak.modules.shareimage.activity.ShareImageActivityInput
    public void displayShareImage(Uri imageUri) {
        Intrinsics.checkNotNullParameter(imageUri, "imageUri");
        ShareImageRouterInput shareImageRouterInput = this.router;
        if (shareImageRouterInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("router");
            shareImageRouterInput = null;
        }
        shareImageRouterInput.openShareImage(imageUri);
    }

    @Override // com.lolaspeak.lolaspeak.modules.shareimage.activity.ShareImageActivityInput
    public void displayImage(Uri imageUri) {
        Intrinsics.checkNotNullParameter(imageUri, "imageUri");
        ActivityShareImageBinding activityShareImageBinding = this.binding;
        ActivityShareImageBinding activityShareImageBinding2 = null;
        if (activityShareImageBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityShareImageBinding = null;
        }
        activityShareImageBinding.shareImageView.setImageURI(imageUri);
        ActivityShareImageBinding activityShareImageBinding3 = this.binding;
        if (activityShareImageBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            activityShareImageBinding2 = activityShareImageBinding3;
        }
        LinearLayout loader = activityShareImageBinding2.loader;
        Intrinsics.checkNotNullExpressionValue(loader, "loader");
        ViewExtKt.gone$default(loader, false, 0L, 3, null);
    }
}
