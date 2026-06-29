package com.lolaspeak.lolaspeak.modules.youtubelist.activity;

import android.content.res.Resources;
import android.os.Bundle;
import android.view.View;
import android.widget.FrameLayout;
import androidx.core.graphics.Insets;
import androidx.core.view.OnApplyWindowInsetsListener;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.ConcatAdapter;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.lolaspeak.lolaspeak.R;
import com.lolaspeak.lolaspeak.components.GenericListHeaderAdapter;
import com.lolaspeak.lolaspeak.components.LocalizedActivity;
import com.lolaspeak.lolaspeak.databinding.ActivityYoutubeListBinding;
import com.lolaspeak.lolaspeak.extensions.ResourcesExtKt;
import com.lolaspeak.lolaspeak.extensions.ViewExtKt;
import com.lolaspeak.lolaspeak.modules.youtubelist.YoutubeListConfigurator;
import com.lolaspeak.lolaspeak.modules.youtubelist.adapters.YoutubeListVideoAdapter;
import com.lolaspeak.lolaspeak.modules.youtubelist.interactor.YoutubeListInteractorInput;
import com.lolaspeak.lolaspeak.modules.youtubelist.router.YoutubeListRouterInput;
import com.lolaspeak.lolaspeak.networking.model.youtubevideo.YoutubeVideo;
import com.r0adkll.slidr.Slidr;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: YoutubeListActivity.kt */
@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0012\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010H\u0014J\u0016\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bJ\b\u0010\u0012\u001a\u00020\u000eH\u0002J\b\u0010\u0013\u001a\u00020\u000eH\u0016J\u0010\u0010\u0014\u001a\u00020\u000e2\u0006\u0010\u0015\u001a\u00020\u0016H\u0016J\u0016\u0010\u0017\u001a\u00020\u000e2\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u001a0\u0019H\u0016J\u0010\u0010\u001b\u001a\u00020\u000e2\u0006\u0010\u001c\u001a\u00020\u001aH\u0016R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082.¢\u0006\u0002\n\u0000¨\u0006\u001d"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/youtubelist/activity/YoutubeListActivity;", "Lcom/lolaspeak/lolaspeak/components/LocalizedActivity;", "Lcom/lolaspeak/lolaspeak/modules/youtubelist/activity/YoutubeListActivityInput;", "<init>", "()V", "interactor", "Lcom/lolaspeak/lolaspeak/modules/youtubelist/interactor/YoutubeListInteractorInput;", "router", "Lcom/lolaspeak/lolaspeak/modules/youtubelist/router/YoutubeListRouterInput;", "binding", "Lcom/lolaspeak/lolaspeak/databinding/ActivityYoutubeListBinding;", "youtubeListVideoAdapter", "Lcom/lolaspeak/lolaspeak/modules/youtubelist/adapters/YoutubeListVideoAdapter;", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "configure", "configureView", "close", "displayLoaderState", "visible", "", "displayVideoList", "items", "", "Lcom/lolaspeak/lolaspeak/networking/model/youtubevideo/YoutubeVideo;", "displayYoutubeVideo", "youtubeVideo", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class YoutubeListActivity extends LocalizedActivity implements YoutubeListActivityInput {
    private ActivityYoutubeListBinding binding;
    private YoutubeListInteractorInput interactor;
    private YoutubeListRouterInput router;
    private YoutubeListVideoAdapter youtubeListVideoAdapter;

    @Override // com.lolaspeak.lolaspeak.components.LocalizedActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ActivityYoutubeListBinding inflate = ActivityYoutubeListBinding.inflate(getLayoutInflater());
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        this.binding = inflate;
        YoutubeListInteractorInput youtubeListInteractorInput = null;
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
        YoutubeListConfigurator.INSTANCE.configure(this);
        configureView();
        YoutubeListInteractorInput youtubeListInteractorInput2 = this.interactor;
        if (youtubeListInteractorInput2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
        } else {
            youtubeListInteractorInput = youtubeListInteractorInput2;
        }
        youtubeListInteractorInput.initialize();
    }

    public final void configure(YoutubeListInteractorInput interactor, YoutubeListRouterInput router) {
        Intrinsics.checkNotNullParameter(interactor, "interactor");
        Intrinsics.checkNotNullParameter(router, "router");
        this.interactor = interactor;
        this.router = router;
    }

    private final void configureView() {
        ActivityYoutubeListBinding activityYoutubeListBinding = this.binding;
        YoutubeListVideoAdapter youtubeListVideoAdapter = null;
        if (activityYoutubeListBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityYoutubeListBinding = null;
        }
        ViewCompat.setOnApplyWindowInsetsListener(activityYoutubeListBinding.videoRecyclerView, new OnApplyWindowInsetsListener() { // from class: com.lolaspeak.lolaspeak.modules.youtubelist.activity.YoutubeListActivity$$ExternalSyntheticLambda0
            @Override // androidx.core.view.OnApplyWindowInsetsListener
            public final WindowInsetsCompat onApplyWindowInsets(View view, WindowInsetsCompat windowInsetsCompat) {
                WindowInsetsCompat configureView$lambda$0;
                configureView$lambda$0 = YoutubeListActivity.configureView$lambda$0(view, windowInsetsCompat);
                return configureView$lambda$0;
            }
        });
        ActivityYoutubeListBinding activityYoutubeListBinding2 = this.binding;
        if (activityYoutubeListBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityYoutubeListBinding2 = null;
        }
        activityYoutubeListBinding2.videoRecyclerView.setLayoutManager(new LinearLayoutManager(this));
        this.youtubeListVideoAdapter = new YoutubeListVideoAdapter(new Function1() { // from class: com.lolaspeak.lolaspeak.modules.youtubelist.activity.YoutubeListActivity$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit configureView$lambda$1;
                configureView$lambda$1 = YoutubeListActivity.configureView$lambda$1(YoutubeListActivity.this, (YoutubeVideo) obj);
                return configureView$lambda$1;
            }
        });
        GenericListHeaderAdapter genericListHeaderAdapter = new GenericListHeaderAdapter(new Function0() { // from class: com.lolaspeak.lolaspeak.modules.youtubelist.activity.YoutubeListActivity$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Unit configureView$lambda$2;
                configureView$lambda$2 = YoutubeListActivity.configureView$lambda$2(YoutubeListActivity.this);
                return configureView$lambda$2;
            }
        });
        String string = getString(R.string.screen_watch_youtube_playlist_title);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        genericListHeaderAdapter.setTitleText(string);
        ActivityYoutubeListBinding activityYoutubeListBinding3 = this.binding;
        if (activityYoutubeListBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityYoutubeListBinding3 = null;
        }
        RecyclerView recyclerView = activityYoutubeListBinding3.videoRecyclerView;
        RecyclerView.Adapter[] adapterArr = new RecyclerView.Adapter[2];
        adapterArr[0] = genericListHeaderAdapter;
        YoutubeListVideoAdapter youtubeListVideoAdapter2 = this.youtubeListVideoAdapter;
        if (youtubeListVideoAdapter2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("youtubeListVideoAdapter");
        } else {
            youtubeListVideoAdapter = youtubeListVideoAdapter2;
        }
        adapterArr[1] = youtubeListVideoAdapter;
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
    public static final Unit configureView$lambda$1(YoutubeListActivity youtubeListActivity, YoutubeVideo it) {
        Intrinsics.checkNotNullParameter(it, "it");
        ActivityYoutubeListBinding activityYoutubeListBinding = youtubeListActivity.binding;
        YoutubeListInteractorInput youtubeListInteractorInput = null;
        if (activityYoutubeListBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityYoutubeListBinding = null;
        }
        RecyclerView videoRecyclerView = activityYoutubeListBinding.videoRecyclerView;
        Intrinsics.checkNotNullExpressionValue(videoRecyclerView, "videoRecyclerView");
        ViewExtKt.performHapticFeedback(videoRecyclerView);
        YoutubeListInteractorInput youtubeListInteractorInput2 = youtubeListActivity.interactor;
        if (youtubeListInteractorInput2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
        } else {
            youtubeListInteractorInput = youtubeListInteractorInput2;
        }
        youtubeListInteractorInput.requestYoutubeVideo(it);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit configureView$lambda$2(YoutubeListActivity youtubeListActivity) {
        YoutubeListInteractorInput youtubeListInteractorInput = youtubeListActivity.interactor;
        if (youtubeListInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            youtubeListInteractorInput = null;
        }
        youtubeListInteractorInput.close();
        return Unit.INSTANCE;
    }

    @Override // com.lolaspeak.lolaspeak.modules.youtubelist.activity.YoutubeListActivityInput
    public void close() {
        YoutubeListRouterInput youtubeListRouterInput = this.router;
        if (youtubeListRouterInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("router");
            youtubeListRouterInput = null;
        }
        youtubeListRouterInput.close();
    }

    @Override // com.lolaspeak.lolaspeak.modules.youtubelist.activity.YoutubeListActivityInput
    public void displayLoaderState(boolean visible) {
        ActivityYoutubeListBinding activityYoutubeListBinding = this.binding;
        if (activityYoutubeListBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityYoutubeListBinding = null;
        }
        FrameLayout loader = activityYoutubeListBinding.loader;
        Intrinsics.checkNotNullExpressionValue(loader, "loader");
        loader.setVisibility(visible ? 0 : 8);
    }

    @Override // com.lolaspeak.lolaspeak.modules.youtubelist.activity.YoutubeListActivityInput
    public void displayVideoList(List<YoutubeVideo> items) {
        Intrinsics.checkNotNullParameter(items, "items");
        YoutubeListVideoAdapter youtubeListVideoAdapter = this.youtubeListVideoAdapter;
        if (youtubeListVideoAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("youtubeListVideoAdapter");
            youtubeListVideoAdapter = null;
        }
        youtubeListVideoAdapter.submitList(items);
    }

    @Override // com.lolaspeak.lolaspeak.modules.youtubelist.activity.YoutubeListActivityInput
    public void displayYoutubeVideo(YoutubeVideo youtubeVideo) {
        Intrinsics.checkNotNullParameter(youtubeVideo, "youtubeVideo");
        YoutubeListRouterInput youtubeListRouterInput = this.router;
        if (youtubeListRouterInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("router");
            youtubeListRouterInput = null;
        }
        youtubeListRouterInput.openYoutubeVideo(youtubeVideo);
    }
}
