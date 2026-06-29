package com.lolaspeak.lolaspeak.modules.readingchats.activity;

import android.content.res.Resources;
import android.os.Bundle;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.DecelerateInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.ViewGroupKt;
import androidx.fragment.app.FragmentResultListener;
import androidx.lifecycle.Lifecycle;
import androidx.media3.exoplayer.ExoPlayer;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import com.lolaspeak.lolaspeak.R;
import com.lolaspeak.lolaspeak.components.LocalizedActivity;
import com.lolaspeak.lolaspeak.components.ModalTextTooltip;
import com.lolaspeak.lolaspeak.components.NestedScrollableConstraintLayout;
import com.lolaspeak.lolaspeak.databinding.ActivityReadingChatsBinding;
import com.lolaspeak.lolaspeak.extensions.ContextExtKt;
import com.lolaspeak.lolaspeak.extensions.ResourcesExtKt;
import com.lolaspeak.lolaspeak.extensions.ViewExtKt;
import com.lolaspeak.lolaspeak.helpers.BackgroundFactory;
import com.lolaspeak.lolaspeak.helpers.UIHelper;
import com.lolaspeak.lolaspeak.listeners.TouchClickListener;
import com.lolaspeak.lolaspeak.modules.feedback.model.FeedbackDialogKind;
import com.lolaspeak.lolaspeak.modules.readingchats.ReadingChatsConfigurator;
import com.lolaspeak.lolaspeak.modules.readingchats.adapters.ChatPartnersAdapter;
import com.lolaspeak.lolaspeak.modules.readingchats.adapters.ChatPreviewAdapter;
import com.lolaspeak.lolaspeak.modules.readingchats.components.ChatDifficultySelector;
import com.lolaspeak.lolaspeak.modules.readingchats.interactor.ReadingChatsInteractorInput;
import com.lolaspeak.lolaspeak.modules.readingchats.model.ChatDifficulty;
import com.lolaspeak.lolaspeak.modules.readingchats.model.ChatPartnerItem;
import com.lolaspeak.lolaspeak.modules.readingchats.model.ChatPreviewItem;
import com.lolaspeak.lolaspeak.modules.readingchats.router.ReadingChatsRouterInput;
import com.r0adkll.slidr.Slidr;
import com.skydoves.balloon.BalloonAlign;
import java.io.Serializable;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;

/* compiled from: ReadingChatsActivity.kt */
@Metadata(d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0012\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014H\u0014J\b\u0010\u0015\u001a\u00020\u0012H\u0003J\b\u0010\u0016\u001a\u00020\u0012H\u0002J\u0016\u0010\u0017\u001a\u00020\u00122\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bJ\b\u0010\u0018\u001a\u00020\u0012H\u0016J\u0010\u0010\u0019\u001a\u00020\u00122\u0006\u0010\u001a\u001a\u00020\u001bH\u0016J\u0016\u0010\u001c\u001a\u00020\u00122\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001f0\u001eH\u0016J&\u0010 \u001a\u00020\u00122\f\u0010!\u001a\b\u0012\u0004\u0012\u00020\"0\u001e2\u0006\u0010#\u001a\u00020\u001b2\u0006\u0010$\u001a\u00020%H\u0016J\u001e\u0010&\u001a\u00020\u00122\f\u0010!\u001a\b\u0012\u0004\u0012\u00020\"0\u001e2\u0006\u0010$\u001a\u00020%H\u0002J\b\u0010'\u001a\u00020\u0012H\u0002J\b\u0010(\u001a\u00020\u0012H\u0002J\u0010\u0010)\u001a\u00020\u00122\u0006\u0010*\u001a\u00020+H\u0002J\u0018\u0010,\u001a\u00020\u00122\u0006\u0010-\u001a\u00020+2\u0006\u0010.\u001a\u00020/H\u0016J\u0010\u00100\u001a\u00020\u00122\u0006\u0010.\u001a\u00020%H\u0016J\u0010\u00101\u001a\u00020\u00122\u0006\u0010$\u001a\u00020%H\u0016J \u00102\u001a\u00020\u00122\u0006\u00103\u001a\u0002042\u0006\u0010-\u001a\u00020+2\u0006\u0010.\u001a\u00020/H\u0016J\b\u00105\u001a\u00020\u0012H\u0016J\b\u00106\u001a\u00020\u0012H\u0016J\u0018\u00107\u001a\u00020\u00122\u0006\u00108\u001a\u00020+2\u0006\u00109\u001a\u00020\u001bH\u0016J\b\u0010:\u001a\u00020\u0012H\u0016J\b\u0010;\u001a\u00020\u0012H\u0014J\b\u0010<\u001a\u00020\u0012H\u0014J\b\u0010=\u001a\u00020\u0012H\u0014R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006>"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/readingchats/activity/ReadingChatsActivity;", "Lcom/lolaspeak/lolaspeak/components/LocalizedActivity;", "Lcom/lolaspeak/lolaspeak/modules/readingchats/activity/ReadingChatsActivityInput;", "<init>", "()V", "interactor", "Lcom/lolaspeak/lolaspeak/modules/readingchats/interactor/ReadingChatsInteractorInput;", "router", "Lcom/lolaspeak/lolaspeak/modules/readingchats/router/ReadingChatsRouterInput;", "binding", "Lcom/lolaspeak/lolaspeak/databinding/ActivityReadingChatsBinding;", "chatPartnersAdapter", "Lcom/lolaspeak/lolaspeak/modules/readingchats/adapters/ChatPartnersAdapter;", "chatPreviewAdapter", "Lcom/lolaspeak/lolaspeak/modules/readingchats/adapters/ChatPreviewAdapter;", "player", "Landroidx/media3/exoplayer/ExoPlayer;", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "configureView", "positionChatDifficultyButton", "configure", "close", "displayLoaderState", "visible", "", "displayChatPartners", "chatPartners", "", "Lcom/lolaspeak/lolaspeak/modules/readingchats/model/ChatPartnerItem;", "displaySelectedPartnerPreviews", "chatPreviews", "Lcom/lolaspeak/lolaspeak/modules/readingchats/model/ChatPreviewItem;", "animateChatPreviews", "difficulty", "Lcom/lolaspeak/lolaspeak/modules/readingchats/model/ChatDifficulty;", "setupChatPreviewAdapter", "hideChatPreviews", "stopVideo", "playVideo", "position", "", "displayChatPractice", "chatId", "chatDifficulty", "", "displaySelectedChatDifficulty", "displayChatDifficultySelector", "displayFeedbackModal", "feedbackKind", "Lcom/lolaspeak/lolaspeak/modules/feedback/model/FeedbackDialogKind;", "displayPaywall", "displayWinbackOffer", "displayStartChatButton", "buttonTextKey", "available", "displayChatDifficultyTooltip", "onResume", "onPause", "onDestroy", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class ReadingChatsActivity extends LocalizedActivity implements ReadingChatsActivityInput {
    private ActivityReadingChatsBinding binding;
    private ChatPartnersAdapter chatPartnersAdapter;
    private ChatPreviewAdapter chatPreviewAdapter;
    private ReadingChatsInteractorInput interactor;
    private ExoPlayer player;
    private ReadingChatsRouterInput router;

    /* compiled from: ReadingChatsActivity.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ChatDifficulty.values().length];
            try {
                iArr[ChatDifficulty.BEGINNER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ChatDifficulty.INTERMEDIATE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ChatDifficulty.ADVANCED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[ChatDifficulty.GUIDED_SPEAKING.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @Override // com.lolaspeak.lolaspeak.components.LocalizedActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ActivityReadingChatsBinding inflate = ActivityReadingChatsBinding.inflate(getLayoutInflater());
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
        ReadingChatsConfigurator.INSTANCE.configure(this);
        configureView();
    }

    private final void configureView() {
        ReadingChatsActivity readingChatsActivity = this;
        ExoPlayer build = new ExoPlayer.Builder(readingChatsActivity).build();
        this.player = build;
        if (build != null) {
            build.setRepeatMode(1);
        }
        ExoPlayer exoPlayer = this.player;
        if (exoPlayer != null) {
            exoPlayer.setVolume(0.0f);
        }
        final ActivityReadingChatsBinding activityReadingChatsBinding = this.binding;
        ChatPartnersAdapter chatPartnersAdapter = null;
        if (activityReadingChatsBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityReadingChatsBinding = null;
        }
        activityReadingChatsBinding.closeButton.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.readingchats.activity.ReadingChatsActivity$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ReadingChatsActivity.configureView$lambda$0$0(ReadingChatsActivity.this, view);
            }
        });
        activityReadingChatsBinding.partnersRecyclerView.setLayoutManager(new LinearLayoutManager(readingChatsActivity, 0, false));
        this.chatPartnersAdapter = new ChatPartnersAdapter(new Function1() { // from class: com.lolaspeak.lolaspeak.modules.readingchats.activity.ReadingChatsActivity$$ExternalSyntheticLambda4
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit configureView$lambda$0$1;
                configureView$lambda$0$1 = ReadingChatsActivity.configureView$lambda$0$1(ReadingChatsActivity.this, (ChatPartnerItem) obj);
                return configureView$lambda$0$1;
            }
        });
        RecyclerView recyclerView = activityReadingChatsBinding.partnersRecyclerView;
        ChatPartnersAdapter chatPartnersAdapter2 = this.chatPartnersAdapter;
        if (chatPartnersAdapter2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("chatPartnersAdapter");
        } else {
            chatPartnersAdapter = chatPartnersAdapter2;
        }
        recyclerView.setAdapter(chatPartnersAdapter);
        activityReadingChatsBinding.startChatButton.setBackground(BackgroundFactory.primaryButton$default(BackgroundFactory.INSTANCE, readingChatsActivity, 0.0f, 0.0f, 6, null));
        activityReadingChatsBinding.startChatButton.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.readingchats.activity.ReadingChatsActivity$$ExternalSyntheticLambda5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ReadingChatsActivity.configureView$lambda$0$2(ActivityReadingChatsBinding.this, this, view);
            }
        });
        activityReadingChatsBinding.chatDifficultyButtonContainer.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.readingchats.activity.ReadingChatsActivity$$ExternalSyntheticLambda6
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ReadingChatsActivity.configureView$lambda$0$3(ActivityReadingChatsBinding.this, this, view);
            }
        });
        getSupportFragmentManager().setFragmentResultListener(ChatDifficultySelector.DIFFICULTY_REQUEST_KEY, this, new FragmentResultListener() { // from class: com.lolaspeak.lolaspeak.modules.readingchats.activity.ReadingChatsActivity$$ExternalSyntheticLambda7
            @Override // androidx.fragment.app.FragmentResultListener
            public final void onFragmentResult(String str, Bundle bundle) {
                ReadingChatsActivity.configureView$lambda$0$4(ActivityReadingChatsBinding.this, this, str, bundle);
            }
        });
        View childAt = activityReadingChatsBinding.chatPreviewPager.getChildAt(0);
        Intrinsics.checkNotNull(childAt, "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView");
        ((RecyclerView) childAt).setOverScrollMode(2);
        activityReadingChatsBinding.viewPagerSwipeViewLeft.setOnTouchListener(new TouchClickListener(readingChatsActivity, new Function1() { // from class: com.lolaspeak.lolaspeak.modules.readingchats.activity.ReadingChatsActivity$$ExternalSyntheticLambda8
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit configureView$lambda$0$5;
                configureView$lambda$0$5 = ReadingChatsActivity.configureView$lambda$0$5(ActivityReadingChatsBinding.this, (MotionEvent) obj);
                return configureView$lambda$0$5;
            }
        }, new Function0() { // from class: com.lolaspeak.lolaspeak.modules.readingchats.activity.ReadingChatsActivity$$ExternalSyntheticLambda9
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Unit configureView$lambda$0$6;
                configureView$lambda$0$6 = ReadingChatsActivity.configureView$lambda$0$6(ActivityReadingChatsBinding.this);
                return configureView$lambda$0$6;
            }
        }));
        activityReadingChatsBinding.viewPagerSwipeViewRight.setOnTouchListener(new TouchClickListener(readingChatsActivity, new Function1() { // from class: com.lolaspeak.lolaspeak.modules.readingchats.activity.ReadingChatsActivity$$ExternalSyntheticLambda10
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit configureView$lambda$0$7;
                configureView$lambda$0$7 = ReadingChatsActivity.configureView$lambda$0$7(ActivityReadingChatsBinding.this, (MotionEvent) obj);
                return configureView$lambda$0$7;
            }
        }, new Function0() { // from class: com.lolaspeak.lolaspeak.modules.readingchats.activity.ReadingChatsActivity$$ExternalSyntheticLambda11
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Unit configureView$lambda$0$8;
                configureView$lambda$0$8 = ReadingChatsActivity.configureView$lambda$0$8(ActivityReadingChatsBinding.this);
                return configureView$lambda$0$8;
            }
        }));
        activityReadingChatsBinding.chatPreviewPager.registerOnPageChangeCallback(new ViewPager2.OnPageChangeCallback() { // from class: com.lolaspeak.lolaspeak.modules.readingchats.activity.ReadingChatsActivity$configureView$1$10
            @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
            public void onPageSelected(int position) {
                ReadingChatsInteractorInput readingChatsInteractorInput;
                super.onPageSelected(position);
                readingChatsInteractorInput = ReadingChatsActivity.this.interactor;
                if (readingChatsInteractorInput == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("interactor");
                    readingChatsInteractorInput = null;
                }
                readingChatsInteractorInput.setSelectedChatId(position);
                ViewPager2 chatPreviewPager = activityReadingChatsBinding.chatPreviewPager;
                Intrinsics.checkNotNullExpressionValue(chatPreviewPager, "chatPreviewPager");
                ViewExtKt.performHapticFeedback(chatPreviewPager);
                if (position == 0) {
                    activityReadingChatsBinding.viewPagerSwipeViewLeft.setVisibility(4);
                } else {
                    activityReadingChatsBinding.viewPagerSwipeViewLeft.setVisibility(0);
                }
                if (position == (activityReadingChatsBinding.chatPreviewPager.getAdapter() != null ? r2.getItemCount() : 0) - 1) {
                    activityReadingChatsBinding.viewPagerSwipeViewRight.setVisibility(4);
                } else {
                    activityReadingChatsBinding.viewPagerSwipeViewRight.setVisibility(0);
                }
                ReadingChatsActivity.this.stopVideo();
                ReadingChatsActivity.this.playVideo(position);
            }
        });
        NestedScrollableConstraintLayout chatPreviewPagerContainer = activityReadingChatsBinding.chatPreviewPagerContainer;
        Intrinsics.checkNotNullExpressionValue(chatPreviewPagerContainer, "chatPreviewPagerContainer");
        NestedScrollableConstraintLayout nestedScrollableConstraintLayout = chatPreviewPagerContainer;
        if (nestedScrollableConstraintLayout.isLaidOut() && !nestedScrollableConstraintLayout.isLayoutRequested()) {
            int min = Math.min(UIHelper.dip2px(readingChatsActivity, 210.0f), activityReadingChatsBinding.chatPreviewPagerContainer.getHeight() / 2);
            ViewPager2 chatPreviewPager = activityReadingChatsBinding.chatPreviewPager;
            Intrinsics.checkNotNullExpressionValue(chatPreviewPager, "chatPreviewPager");
            ViewPager2 viewPager2 = chatPreviewPager;
            ViewGroup.LayoutParams layoutParams = viewPager2.getLayoutParams();
            if (layoutParams != null) {
                ConstraintLayout.LayoutParams layoutParams2 = (ConstraintLayout.LayoutParams) layoutParams;
                layoutParams2.width = min;
                viewPager2.setLayoutParams(layoutParams2);
                ViewPager2 chatPreviewPager2 = activityReadingChatsBinding.chatPreviewPager;
                Intrinsics.checkNotNullExpressionValue(chatPreviewPager2, "chatPreviewPager");
                ViewPager2 viewPager22 = chatPreviewPager2;
                if (viewPager22.isLaidOut() && !viewPager22.isLayoutRequested()) {
                    activityReadingChatsBinding.chatPreviewPager.setPageTransformer(new ReadingChatsActivity$configureView$1$11$2$pageTransformer$1(activityReadingChatsBinding, ContextExtKt.getFullScreenSize(readingChatsActivity).getWidth(), this));
                    return;
                } else {
                    viewPager22.addOnLayoutChangeListener(new ReadingChatsActivity$configureView$lambda$0$9$$inlined$doOnLayout$1(this, activityReadingChatsBinding));
                    return;
                }
            }
            throw new NullPointerException("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        }
        nestedScrollableConstraintLayout.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: com.lolaspeak.lolaspeak.modules.readingchats.activity.ReadingChatsActivity$configureView$lambda$0$$inlined$doOnLayout$1
            @Override // android.view.View.OnLayoutChangeListener
            public void onLayoutChange(View view, int left, int top, int right, int bottom, int oldLeft, int oldTop, int oldRight, int oldBottom) {
                view.removeOnLayoutChangeListener(this);
                int min2 = Math.min(UIHelper.dip2px(ReadingChatsActivity.this, 210.0f), activityReadingChatsBinding.chatPreviewPagerContainer.getHeight() / 2);
                ViewPager2 chatPreviewPager3 = activityReadingChatsBinding.chatPreviewPager;
                Intrinsics.checkNotNullExpressionValue(chatPreviewPager3, "chatPreviewPager");
                ViewPager2 viewPager23 = chatPreviewPager3;
                ViewGroup.LayoutParams layoutParams3 = viewPager23.getLayoutParams();
                if (layoutParams3 == null) {
                    throw new NullPointerException("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
                }
                ConstraintLayout.LayoutParams layoutParams4 = (ConstraintLayout.LayoutParams) layoutParams3;
                layoutParams4.width = min2;
                viewPager23.setLayoutParams(layoutParams4);
                ViewPager2 chatPreviewPager4 = activityReadingChatsBinding.chatPreviewPager;
                Intrinsics.checkNotNullExpressionValue(chatPreviewPager4, "chatPreviewPager");
                ViewPager2 viewPager24 = chatPreviewPager4;
                if (viewPager24.isLaidOut() && !viewPager24.isLayoutRequested()) {
                    activityReadingChatsBinding.chatPreviewPager.setPageTransformer(new ReadingChatsActivity$configureView$1$11$2$pageTransformer$1(activityReadingChatsBinding, ContextExtKt.getFullScreenSize(ReadingChatsActivity.this).getWidth(), ReadingChatsActivity.this));
                    return;
                }
                viewPager24.addOnLayoutChangeListener(new ReadingChatsActivity$configureView$lambda$0$9$$inlined$doOnLayout$1(ReadingChatsActivity.this, activityReadingChatsBinding));
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void configureView$lambda$0$0(ReadingChatsActivity readingChatsActivity, View view) {
        ReadingChatsInteractorInput readingChatsInteractorInput = readingChatsActivity.interactor;
        if (readingChatsInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            readingChatsInteractorInput = null;
        }
        readingChatsInteractorInput.close();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit configureView$lambda$0$1(ReadingChatsActivity readingChatsActivity, ChatPartnerItem it) {
        Intrinsics.checkNotNullParameter(it, "it");
        ReadingChatsInteractorInput readingChatsInteractorInput = readingChatsActivity.interactor;
        if (readingChatsInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            readingChatsInteractorInput = null;
        }
        readingChatsInteractorInput.selectChatPartner(it);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void configureView$lambda$0$2(ActivityReadingChatsBinding activityReadingChatsBinding, ReadingChatsActivity readingChatsActivity, View view) {
        LinearLayout startChatButton = activityReadingChatsBinding.startChatButton;
        Intrinsics.checkNotNullExpressionValue(startChatButton, "startChatButton");
        ViewExtKt.performHapticFeedback(startChatButton);
        ReadingChatsInteractorInput readingChatsInteractorInput = readingChatsActivity.interactor;
        if (readingChatsInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            readingChatsInteractorInput = null;
        }
        readingChatsInteractorInput.startSelectedChat();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void configureView$lambda$0$3(ActivityReadingChatsBinding activityReadingChatsBinding, ReadingChatsActivity readingChatsActivity, View view) {
        FrameLayout chatDifficultyButtonContainer = activityReadingChatsBinding.chatDifficultyButtonContainer;
        Intrinsics.checkNotNullExpressionValue(chatDifficultyButtonContainer, "chatDifficultyButtonContainer");
        ViewExtKt.performHapticFeedback(chatDifficultyButtonContainer);
        ReadingChatsInteractorInput readingChatsInteractorInput = readingChatsActivity.interactor;
        if (readingChatsInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            readingChatsInteractorInput = null;
        }
        readingChatsInteractorInput.requestChatDifficultySelector();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void configureView$lambda$0$4(ActivityReadingChatsBinding activityReadingChatsBinding, ReadingChatsActivity readingChatsActivity, String str, Bundle bundle) {
        Intrinsics.checkNotNullParameter(str, "<unused var>");
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        Serializable serializable = bundle.getSerializable(ChatDifficultySelector.DIFFICULTY_PARAM);
        ReadingChatsInteractorInput readingChatsInteractorInput = null;
        ChatDifficulty chatDifficulty = serializable instanceof ChatDifficulty ? (ChatDifficulty) serializable : null;
        if (chatDifficulty == null) {
            chatDifficulty = ChatDifficulty.BEGINNER;
        }
        FrameLayout chatDifficultyButtonContainer = activityReadingChatsBinding.chatDifficultyButtonContainer;
        Intrinsics.checkNotNullExpressionValue(chatDifficultyButtonContainer, "chatDifficultyButtonContainer");
        ViewExtKt.performHapticFeedback(chatDifficultyButtonContainer);
        ReadingChatsInteractorInput readingChatsInteractorInput2 = readingChatsActivity.interactor;
        if (readingChatsInteractorInput2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
        } else {
            readingChatsInteractorInput = readingChatsInteractorInput2;
        }
        readingChatsInteractorInput.setSelectedChatDifficulty(chatDifficulty, true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit configureView$lambda$0$5(ActivityReadingChatsBinding activityReadingChatsBinding, MotionEvent motionEvent) {
        Intrinsics.checkNotNullParameter(motionEvent, "motionEvent");
        activityReadingChatsBinding.chatPreviewPager.dispatchTouchEvent(motionEvent);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit configureView$lambda$0$6(ActivityReadingChatsBinding activityReadingChatsBinding) {
        activityReadingChatsBinding.chatPreviewPager.setCurrentItem(r1.getCurrentItem() - 1);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit configureView$lambda$0$7(ActivityReadingChatsBinding activityReadingChatsBinding, MotionEvent motionEvent) {
        Intrinsics.checkNotNullParameter(motionEvent, "motionEvent");
        activityReadingChatsBinding.chatPreviewPager.dispatchTouchEvent(motionEvent);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit configureView$lambda$0$8(ActivityReadingChatsBinding activityReadingChatsBinding) {
        ViewPager2 viewPager2 = activityReadingChatsBinding.chatPreviewPager;
        viewPager2.setCurrentItem(viewPager2.getCurrentItem() + 1);
        return Unit.INSTANCE;
    }

    private final void positionChatDifficultyButton() {
        ActivityReadingChatsBinding activityReadingChatsBinding = this.binding;
        if (activityReadingChatsBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityReadingChatsBinding = null;
        }
        int height = (((activityReadingChatsBinding.chatPreviewPagerContainer.getHeight() - activityReadingChatsBinding.chatPreviewPager.getWidth()) - MathKt.roundToInt(90 * Resources.getSystem().getDisplayMetrics().density)) / 2) + activityReadingChatsBinding.chatPreviewPager.getWidth() + MathKt.roundToInt(32 * Resources.getSystem().getDisplayMetrics().density);
        int height2 = activityReadingChatsBinding.chatPreviewPagerContainer.getHeight() - MathKt.roundToInt(88 * Resources.getSystem().getDisplayMetrics().density);
        FrameLayout chatDifficultyButtonContainer = activityReadingChatsBinding.chatDifficultyButtonContainer;
        Intrinsics.checkNotNullExpressionValue(chatDifficultyButtonContainer, "chatDifficultyButtonContainer");
        FrameLayout frameLayout = chatDifficultyButtonContainer;
        ViewGroup.LayoutParams layoutParams = frameLayout.getLayoutParams();
        if (layoutParams != null) {
            ConstraintLayout.LayoutParams layoutParams2 = (ConstraintLayout.LayoutParams) layoutParams;
            layoutParams2.topMargin = Math.min(height, height2);
            frameLayout.setLayoutParams(layoutParams2);
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
    }

    public final void configure(ReadingChatsInteractorInput interactor, ReadingChatsRouterInput router) {
        Intrinsics.checkNotNullParameter(interactor, "interactor");
        Intrinsics.checkNotNullParameter(router, "router");
        this.interactor = interactor;
        this.router = router;
    }

    @Override // com.lolaspeak.lolaspeak.modules.readingchats.activity.ReadingChatsActivityInput
    public void close() {
        ReadingChatsRouterInput readingChatsRouterInput = this.router;
        if (readingChatsRouterInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("router");
            readingChatsRouterInput = null;
        }
        readingChatsRouterInput.close();
    }

    @Override // com.lolaspeak.lolaspeak.modules.readingchats.activity.ReadingChatsActivityInput
    public void displayLoaderState(boolean visible) {
        ActivityReadingChatsBinding activityReadingChatsBinding = this.binding;
        if (activityReadingChatsBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityReadingChatsBinding = null;
        }
        LinearLayout loader = activityReadingChatsBinding.loader;
        Intrinsics.checkNotNullExpressionValue(loader, "loader");
        loader.setVisibility(visible ? 0 : 8);
    }

    @Override // com.lolaspeak.lolaspeak.modules.readingchats.activity.ReadingChatsActivityInput
    public void displayChatPartners(List<ChatPartnerItem> chatPartners) {
        Intrinsics.checkNotNullParameter(chatPartners, "chatPartners");
        ChatPartnersAdapter chatPartnersAdapter = this.chatPartnersAdapter;
        if (chatPartnersAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("chatPartnersAdapter");
            chatPartnersAdapter = null;
        }
        chatPartnersAdapter.submitList(chatPartners);
    }

    @Override // com.lolaspeak.lolaspeak.modules.readingchats.activity.ReadingChatsActivityInput
    public void displaySelectedPartnerPreviews(List<ChatPreviewItem> chatPreviews, boolean animateChatPreviews, ChatDifficulty difficulty) {
        Intrinsics.checkNotNullParameter(chatPreviews, "chatPreviews");
        Intrinsics.checkNotNullParameter(difficulty, "difficulty");
        ActivityReadingChatsBinding activityReadingChatsBinding = null;
        if (animateChatPreviews) {
            hideChatPreviews();
            setupChatPreviewAdapter(chatPreviews, difficulty);
            positionChatDifficultyButton();
            ActivityReadingChatsBinding activityReadingChatsBinding2 = this.binding;
            if (activityReadingChatsBinding2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityReadingChatsBinding2 = null;
            }
            activityReadingChatsBinding2.chatPreviewPagerContainer.setVisibility(0);
            ActivityReadingChatsBinding activityReadingChatsBinding3 = this.binding;
            if (activityReadingChatsBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                activityReadingChatsBinding = activityReadingChatsBinding3;
            }
            activityReadingChatsBinding.chatPreviewPagerContainer.animate().translationX(0.0f).setInterpolator(new DecelerateInterpolator()).setDuration(300L).withLayer().withEndAction(new Runnable() { // from class: com.lolaspeak.lolaspeak.modules.readingchats.activity.ReadingChatsActivity$$ExternalSyntheticLambda2
                @Override // java.lang.Runnable
                public final void run() {
                    ReadingChatsActivity.displaySelectedPartnerPreviews$lambda$0(ReadingChatsActivity.this);
                }
            }).start();
            return;
        }
        if (this.chatPreviewAdapter != null) {
            ActivityReadingChatsBinding activityReadingChatsBinding4 = this.binding;
            if (activityReadingChatsBinding4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                activityReadingChatsBinding = activityReadingChatsBinding4;
            }
            if (activityReadingChatsBinding.chatPreviewPager.getAdapter() != null) {
                ChatPreviewAdapter chatPreviewAdapter = this.chatPreviewAdapter;
                if (chatPreviewAdapter != null) {
                    chatPreviewAdapter.update(chatPreviews);
                    return;
                }
                return;
            }
        }
        setupChatPreviewAdapter(chatPreviews, difficulty);
        positionChatDifficultyButton();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void displaySelectedPartnerPreviews$lambda$0(ReadingChatsActivity readingChatsActivity) {
        ActivityReadingChatsBinding activityReadingChatsBinding = readingChatsActivity.binding;
        ActivityReadingChatsBinding activityReadingChatsBinding2 = null;
        if (activityReadingChatsBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityReadingChatsBinding = null;
        }
        activityReadingChatsBinding.chatDifficultyButtonContainer.setEnabled(true);
        ActivityReadingChatsBinding activityReadingChatsBinding3 = readingChatsActivity.binding;
        if (activityReadingChatsBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            activityReadingChatsBinding2 = activityReadingChatsBinding3;
        }
        activityReadingChatsBinding2.chatDifficultyButtonContainer.animate().alpha(1.0f).setInterpolator(new DecelerateInterpolator()).setDuration(300L).withLayer().start();
    }

    private final void setupChatPreviewAdapter(List<ChatPreviewItem> chatPreviews, ChatDifficulty difficulty) {
        this.chatPreviewAdapter = new ChatPreviewAdapter(chatPreviews, difficulty, new Function1() { // from class: com.lolaspeak.lolaspeak.modules.readingchats.activity.ReadingChatsActivity$$ExternalSyntheticLambda12
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit unit;
                unit = ReadingChatsActivity.setupChatPreviewAdapter$lambda$0(ReadingChatsActivity.this, ((Integer) obj).intValue());
                return unit;
            }
        });
        ActivityReadingChatsBinding activityReadingChatsBinding = this.binding;
        ActivityReadingChatsBinding activityReadingChatsBinding2 = null;
        if (activityReadingChatsBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityReadingChatsBinding = null;
        }
        activityReadingChatsBinding.chatPreviewPager.setOffscreenPageLimit(Math.max(3, chatPreviews.size() - 1));
        ActivityReadingChatsBinding activityReadingChatsBinding3 = this.binding;
        if (activityReadingChatsBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            activityReadingChatsBinding2 = activityReadingChatsBinding3;
        }
        activityReadingChatsBinding2.chatPreviewPager.setAdapter(this.chatPreviewAdapter);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setupChatPreviewAdapter$lambda$0(ReadingChatsActivity readingChatsActivity, int i) {
        ActivityReadingChatsBinding activityReadingChatsBinding = readingChatsActivity.binding;
        ReadingChatsInteractorInput readingChatsInteractorInput = null;
        if (activityReadingChatsBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityReadingChatsBinding = null;
        }
        if (activityReadingChatsBinding.chatPreviewPager.getCurrentItem() == i) {
            ActivityReadingChatsBinding activityReadingChatsBinding2 = readingChatsActivity.binding;
            if (activityReadingChatsBinding2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityReadingChatsBinding2 = null;
            }
            ViewPager2 chatPreviewPager = activityReadingChatsBinding2.chatPreviewPager;
            Intrinsics.checkNotNullExpressionValue(chatPreviewPager, "chatPreviewPager");
            ViewExtKt.performHapticFeedback(chatPreviewPager);
            ReadingChatsInteractorInput readingChatsInteractorInput2 = readingChatsActivity.interactor;
            if (readingChatsInteractorInput2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("interactor");
            } else {
                readingChatsInteractorInput = readingChatsInteractorInput2;
            }
            readingChatsInteractorInput.startSelectedChat();
        }
        return Unit.INSTANCE;
    }

    private final void hideChatPreviews() {
        ActivityReadingChatsBinding activityReadingChatsBinding = this.binding;
        if (activityReadingChatsBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityReadingChatsBinding = null;
        }
        NestedScrollableConstraintLayout nestedScrollableConstraintLayout = activityReadingChatsBinding.chatPreviewPagerContainer;
        float width = activityReadingChatsBinding.chatPreviewPagerContainer.getWidth();
        Intrinsics.checkNotNullExpressionValue(getResources(), "getResources(...)");
        nestedScrollableConstraintLayout.setTranslationX(width * ResourcesExtKt.getLayoutDirectionSign(r3));
        activityReadingChatsBinding.chatPreviewPagerContainer.setVisibility(4);
        activityReadingChatsBinding.chatDifficultyButtonContainer.setAlpha(0.0f);
        activityReadingChatsBinding.chatDifficultyButtonContainer.setEnabled(false);
        stopVideo();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void stopVideo() {
        ExoPlayer exoPlayer = this.player;
        if (exoPlayer != null) {
            exoPlayer.clearVideoSurface();
        }
        ExoPlayer exoPlayer2 = this.player;
        if (exoPlayer2 != null) {
            exoPlayer2.stop();
        }
        ActivityReadingChatsBinding activityReadingChatsBinding = this.binding;
        if (activityReadingChatsBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityReadingChatsBinding = null;
        }
        ViewPager2 chatPreviewPager = activityReadingChatsBinding.chatPreviewPager;
        Intrinsics.checkNotNullExpressionValue(chatPreviewPager, "chatPreviewPager");
        View view = ViewGroupKt.get(chatPreviewPager, 0);
        Intrinsics.checkNotNull(view, "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView");
        RecyclerView recyclerView = (RecyclerView) view;
        ChatPreviewAdapter chatPreviewAdapter = this.chatPreviewAdapter;
        int itemCount = chatPreviewAdapter != null ? chatPreviewAdapter.getItemCount() : 0;
        for (int i = 0; i < itemCount; i++) {
            RecyclerView.ViewHolder findViewHolderForAdapterPosition = recyclerView.findViewHolderForAdapterPosition(i);
            ChatPreviewAdapter.ViewHolder viewHolder = findViewHolderForAdapterPosition instanceof ChatPreviewAdapter.ViewHolder ? (ChatPreviewAdapter.ViewHolder) findViewHolderForAdapterPosition : null;
            if (viewHolder != null) {
                viewHolder.hideTextureView(this.player);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void playVideo(int position) {
        ActivityReadingChatsBinding activityReadingChatsBinding = this.binding;
        if (activityReadingChatsBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityReadingChatsBinding = null;
        }
        ViewPager2 chatPreviewPager = activityReadingChatsBinding.chatPreviewPager;
        Intrinsics.checkNotNullExpressionValue(chatPreviewPager, "chatPreviewPager");
        View view = ViewGroupKt.get(chatPreviewPager, 0);
        Intrinsics.checkNotNull(view, "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView");
        RecyclerView.ViewHolder findViewHolderForAdapterPosition = ((RecyclerView) view).findViewHolderForAdapterPosition(position);
        ChatPreviewAdapter.ViewHolder viewHolder = findViewHolderForAdapterPosition instanceof ChatPreviewAdapter.ViewHolder ? (ChatPreviewAdapter.ViewHolder) findViewHolderForAdapterPosition : null;
        if (viewHolder != null) {
            viewHolder.playVideo(this.player);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.readingchats.activity.ReadingChatsActivityInput
    public void displayChatPractice(int chatId, String chatDifficulty) {
        Intrinsics.checkNotNullParameter(chatDifficulty, "chatDifficulty");
        ReadingChatsRouterInput readingChatsRouterInput = this.router;
        if (readingChatsRouterInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("router");
            readingChatsRouterInput = null;
        }
        readingChatsRouterInput.openChatPractice(chatId, chatDifficulty);
    }

    @Override // com.lolaspeak.lolaspeak.modules.readingchats.activity.ReadingChatsActivityInput
    public void displaySelectedChatDifficulty(ChatDifficulty chatDifficulty) {
        final int i;
        Intrinsics.checkNotNullParameter(chatDifficulty, "chatDifficulty");
        int i2 = WhenMappings.$EnumSwitchMapping$0[chatDifficulty.ordinal()];
        if (i2 == 1) {
            i = R.drawable.chat_level_button_beginner;
        } else if (i2 == 2) {
            i = R.drawable.chat_level_button_intermediate;
        } else if (i2 == 3) {
            i = R.drawable.chat_level_button_advanced;
        } else {
            if (i2 != 4) {
                throw new NoWhenBranchMatchedException();
            }
            i = R.drawable.chat_level_button_guided;
        }
        ActivityReadingChatsBinding activityReadingChatsBinding = this.binding;
        ActivityReadingChatsBinding activityReadingChatsBinding2 = null;
        if (activityReadingChatsBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityReadingChatsBinding = null;
        }
        activityReadingChatsBinding.chatDifficultyButtonOverlay.setImageResource(i);
        ActivityReadingChatsBinding activityReadingChatsBinding3 = this.binding;
        if (activityReadingChatsBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            activityReadingChatsBinding2 = activityReadingChatsBinding3;
        }
        activityReadingChatsBinding2.chatDifficultyButtonOverlay.animate().alpha(1.0f).setDuration(400L).withLayer().withEndAction(new Runnable() { // from class: com.lolaspeak.lolaspeak.modules.readingchats.activity.ReadingChatsActivity$$ExternalSyntheticLambda3
            @Override // java.lang.Runnable
            public final void run() {
                ReadingChatsActivity.displaySelectedChatDifficulty$lambda$0(ReadingChatsActivity.this, i);
            }
        });
        ChatPreviewAdapter chatPreviewAdapter = this.chatPreviewAdapter;
        if (chatPreviewAdapter != null) {
            chatPreviewAdapter.setCurrentDifficulty(chatDifficulty);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void displaySelectedChatDifficulty$lambda$0(ReadingChatsActivity readingChatsActivity, int i) {
        ActivityReadingChatsBinding activityReadingChatsBinding = readingChatsActivity.binding;
        ActivityReadingChatsBinding activityReadingChatsBinding2 = null;
        if (activityReadingChatsBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityReadingChatsBinding = null;
        }
        activityReadingChatsBinding.chatDifficultyButtonOverlay.setAlpha(0.0f);
        ActivityReadingChatsBinding activityReadingChatsBinding3 = readingChatsActivity.binding;
        if (activityReadingChatsBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityReadingChatsBinding3 = null;
        }
        activityReadingChatsBinding3.chatDifficultyButtonBase.setAlpha(1.0f);
        ActivityReadingChatsBinding activityReadingChatsBinding4 = readingChatsActivity.binding;
        if (activityReadingChatsBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            activityReadingChatsBinding2 = activityReadingChatsBinding4;
        }
        activityReadingChatsBinding2.chatDifficultyButtonBase.setImageResource(i);
    }

    @Override // com.lolaspeak.lolaspeak.modules.readingchats.activity.ReadingChatsActivityInput
    public void displayChatDifficultySelector(ChatDifficulty difficulty) {
        Intrinsics.checkNotNullParameter(difficulty, "difficulty");
        ReadingChatsRouterInput readingChatsRouterInput = this.router;
        if (readingChatsRouterInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("router");
            readingChatsRouterInput = null;
        }
        readingChatsRouterInput.openChatDifficultySelector(difficulty);
    }

    @Override // com.lolaspeak.lolaspeak.modules.readingchats.activity.ReadingChatsActivityInput
    public void displayFeedbackModal(FeedbackDialogKind feedbackKind, int chatId, String chatDifficulty) {
        Intrinsics.checkNotNullParameter(feedbackKind, "feedbackKind");
        Intrinsics.checkNotNullParameter(chatDifficulty, "chatDifficulty");
        if (getLifecycle().getState().isAtLeast(Lifecycle.State.RESUMED)) {
            ReadingChatsRouterInput readingChatsRouterInput = this.router;
            if (readingChatsRouterInput == null) {
                Intrinsics.throwUninitializedPropertyAccessException("router");
                readingChatsRouterInput = null;
            }
            readingChatsRouterInput.openFeedbackModal(feedbackKind, chatId, chatDifficulty);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.readingchats.activity.ReadingChatsActivityInput
    public void displayPaywall() {
        ReadingChatsRouterInput readingChatsRouterInput = this.router;
        if (readingChatsRouterInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("router");
            readingChatsRouterInput = null;
        }
        readingChatsRouterInput.openPaywall();
    }

    @Override // com.lolaspeak.lolaspeak.modules.readingchats.activity.ReadingChatsActivityInput
    public void displayWinbackOffer() {
        ReadingChatsRouterInput readingChatsRouterInput = this.router;
        if (readingChatsRouterInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("router");
            readingChatsRouterInput = null;
        }
        readingChatsRouterInput.openWinbackOffer();
    }

    @Override // com.lolaspeak.lolaspeak.modules.readingchats.activity.ReadingChatsActivityInput
    public void displayStartChatButton(final int buttonTextKey, final boolean available) {
        ActivityReadingChatsBinding activityReadingChatsBinding = this.binding;
        if (activityReadingChatsBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityReadingChatsBinding = null;
        }
        activityReadingChatsBinding.startChatButtonText.post(new Runnable() { // from class: com.lolaspeak.lolaspeak.modules.readingchats.activity.ReadingChatsActivity$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                ReadingChatsActivity.displayStartChatButton$lambda$0(ReadingChatsActivity.this, buttonTextKey, available);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void displayStartChatButton$lambda$0(ReadingChatsActivity readingChatsActivity, int i, boolean z) {
        ActivityReadingChatsBinding activityReadingChatsBinding = readingChatsActivity.binding;
        ActivityReadingChatsBinding activityReadingChatsBinding2 = null;
        if (activityReadingChatsBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityReadingChatsBinding = null;
        }
        activityReadingChatsBinding.startChatButtonText.setText(i);
        ActivityReadingChatsBinding activityReadingChatsBinding3 = readingChatsActivity.binding;
        if (activityReadingChatsBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            activityReadingChatsBinding2 = activityReadingChatsBinding3;
        }
        ImageView startChatButtonLockIcon = activityReadingChatsBinding2.startChatButtonLockIcon;
        Intrinsics.checkNotNullExpressionValue(startChatButtonLockIcon, "startChatButtonLockIcon");
        startChatButtonLockIcon.setVisibility(!z ? 0 : 8);
    }

    @Override // com.lolaspeak.lolaspeak.modules.readingchats.activity.ReadingChatsActivityInput
    public void displayChatDifficultyTooltip() {
        if (getLifecycle().getState().isAtLeast(Lifecycle.State.RESUMED)) {
            ReadingChatsActivity readingChatsActivity = this;
            ReadingChatsActivity readingChatsActivity2 = this;
            ActivityReadingChatsBinding activityReadingChatsBinding = this.binding;
            if (activityReadingChatsBinding == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityReadingChatsBinding = null;
            }
            FrameLayout chatDifficultyButtonContainer = activityReadingChatsBinding.chatDifficultyButtonContainer;
            Intrinsics.checkNotNullExpressionValue(chatDifficultyButtonContainer, "chatDifficultyButtonContainer");
            new ModalTextTooltip(readingChatsActivity, readingChatsActivity2, chatDifficultyButtonContainer, BalloonAlign.TOP, -2, ModalTextTooltip.HighlightShape.OVAL, ModalTextTooltip.AnchorActionType.CLICK, R.string.chats_list_difficulty_hint).show();
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onResume() {
        super.onResume();
        ActivityReadingChatsBinding activityReadingChatsBinding = this.binding;
        ReadingChatsInteractorInput readingChatsInteractorInput = null;
        if (activityReadingChatsBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityReadingChatsBinding = null;
        }
        RecyclerView partnersRecyclerView = activityReadingChatsBinding.partnersRecyclerView;
        Intrinsics.checkNotNullExpressionValue(partnersRecyclerView, "partnersRecyclerView");
        RecyclerView recyclerView = partnersRecyclerView;
        ViewGroup.LayoutParams layoutParams = recyclerView.getLayoutParams();
        if (layoutParams != null) {
            layoutParams.width = ContextExtKt.getFullScreenSize(this).getWidth();
            recyclerView.setLayoutParams(layoutParams);
            ActivityReadingChatsBinding activityReadingChatsBinding2 = this.binding;
            if (activityReadingChatsBinding2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityReadingChatsBinding2 = null;
            }
            playVideo(activityReadingChatsBinding2.chatPreviewPager.getCurrentItem());
            ReadingChatsInteractorInput readingChatsInteractorInput2 = this.interactor;
            if (readingChatsInteractorInput2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("interactor");
            } else {
                readingChatsInteractorInput = readingChatsInteractorInput2;
            }
            readingChatsInteractorInput.onResume();
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onPause() {
        super.onPause();
        stopVideo();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        ExoPlayer exoPlayer = this.player;
        if (exoPlayer != null) {
            exoPlayer.stop();
        }
        ExoPlayer exoPlayer2 = this.player;
        if (exoPlayer2 != null) {
            exoPlayer2.release();
        }
        this.player = null;
    }
}
