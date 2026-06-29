package com.lolaspeak.lolaspeak.modules.speak.fragment;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.activity.result.ActivityResult;
import androidx.activity.result.ActivityResultCallback;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.graphics.Insets;
import androidx.core.view.OnApplyWindowInsetsListener;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.recyclerview.widget.DefaultItemAnimator;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.facebook.appevents.internal.ViewHierarchyConstants;
import com.google.android.material.progressindicator.CircularProgressIndicator;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.lolaspeak.lolaspeak.R;
import com.lolaspeak.lolaspeak.components.DashedCircularProgressView;
import com.lolaspeak.lolaspeak.components.EdgeToEdgeConstraintLayout;
import com.lolaspeak.lolaspeak.components.GradientBorderView;
import com.lolaspeak.lolaspeak.components.InnerNotificationBanner;
import com.lolaspeak.lolaspeak.components.ModalTextTooltip;
import com.lolaspeak.lolaspeak.components.NestedScrollableHost;
import com.lolaspeak.lolaspeak.components.RecyclerViewSpacerItemDecoration;
import com.lolaspeak.lolaspeak.components.ShimmerLayout;
import com.lolaspeak.lolaspeak.databinding.FragmentSpeakBinding;
import com.lolaspeak.lolaspeak.databinding.SpeakHeaderAiContentSkeletonBinding;
import com.lolaspeak.lolaspeak.databinding.SpeakHeaderSearchContainerBinding;
import com.lolaspeak.lolaspeak.extensions.ResourcesExtKt;
import com.lolaspeak.lolaspeak.extensions.StringExtKt;
import com.lolaspeak.lolaspeak.extensions.ViewExtKt;
import com.lolaspeak.lolaspeak.helpers.BackgroundFactory;
import com.lolaspeak.lolaspeak.helpers.UIHelper;
import com.lolaspeak.lolaspeak.modules.achievement.model.AchievementItem;
import com.lolaspeak.lolaspeak.modules.custompractice.adapters.SearchPromptItemAdapter;
import com.lolaspeak.lolaspeak.modules.custompractice.model.AiContentDisplayData;
import com.lolaspeak.lolaspeak.modules.custompractice.model.AiContentType;
import com.lolaspeak.lolaspeak.modules.custompractice.model.AiTabLayoutItemType;
import com.lolaspeak.lolaspeak.modules.custompractice.model.SearchPromptItem;
import com.lolaspeak.lolaspeak.modules.leaderboardresult.model.LeaderboardResultData;
import com.lolaspeak.lolaspeak.modules.main.components.BadgesAwareComponent;
import com.lolaspeak.lolaspeak.modules.main.components.PaywallBadge;
import com.lolaspeak.lolaspeak.modules.paywall.model.PaywallType;
import com.lolaspeak.lolaspeak.modules.speak.SpeakConfigurator;
import com.lolaspeak.lolaspeak.modules.speak.components.SpeakSectionComponent;
import com.lolaspeak.lolaspeak.modules.speak.interactor.SpeakInteractorInput;
import com.lolaspeak.lolaspeak.modules.speak.model.SpeakListItem;
import com.lolaspeak.lolaspeak.modules.speak.model.SpeakPracticeType;
import com.lolaspeak.lolaspeak.modules.speak.router.SpeakRouterInput;
import com.lolaspeak.lolaspeak.networking.DownloadImageTask;
import com.lolaspeak.lolaspeak.networking.model.grammar.GrammarNextPractice;
import com.lolaspeak.lolaspeak.networking.model.streak.StreakProgress;
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.Source;
import com.skydoves.balloon.BalloonAlign;
import io.sentry.SentryReplayEvent;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: SpeakFragment.kt */
@Metadata(d1 = {"\u0000Ì\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u000b\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J$\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bH\u0016J\u001a\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u00152\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bH\u0016J\b\u0010\u001f\u001a\u00020\u001dH\u0003J\u0016\u0010 \u001a\u00020\u001d2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tJ\u0016\u0010!\u001a\u00020\u001d2\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020$0#H\u0016J\u0010\u0010%\u001a\u00020\u001d2\u0006\u0010&\u001a\u00020'H\u0016J\u0010\u0010(\u001a\u00020\u001d2\u0006\u0010)\u001a\u00020*H\u0016J\u0010\u0010+\u001a\u00020\u001d2\u0006\u0010,\u001a\u00020-H\u0016J\u0010\u0010.\u001a\u00020\u001d2\u0006\u0010/\u001a\u000200H\u0016J\b\u00101\u001a\u00020\u001dH\u0016J\b\u00102\u001a\u00020\u001dH\u0016J\b\u00103\u001a\u00020\u001dH\u0016J\b\u00104\u001a\u00020\u001dH\u0016J\b\u00105\u001a\u00020\u001dH\u0016J\u0016\u00106\u001a\u00020\u001d2\f\u00107\u001a\b\u0012\u0004\u0012\u0002080#H\u0016J\u0016\u00109\u001a\u00020\u001d2\f\u0010:\u001a\b\u0012\u0004\u0012\u00020;0#H\u0016J\u0016\u0010<\u001a\u00020\u001d2\f\u0010:\u001a\b\u0012\u0004\u0012\u00020;0#H\u0016J\u0016\u0010=\u001a\u00020\u001d2\f\u0010:\u001a\b\u0012\u0004\u0012\u00020;0#H\u0016J\u0016\u0010>\u001a\u00020\u001d2\f\u0010:\u001a\b\u0012\u0004\u0012\u00020;0#H\u0016J(\u0010?\u001a\u00020\u001d2\u0006\u0010@\u001a\u00020*2\u0006\u0010A\u001a\u00020$2\u0006\u0010B\u001a\u00020'2\u0006\u0010C\u001a\u00020'H\u0016J\u0010\u0010D\u001a\u00020\u001d2\u0006\u0010E\u001a\u00020FH\u0016J\u0018\u0010G\u001a\u00020\u001d2\u0006\u0010H\u001a\u00020I2\u0006\u0010J\u001a\u00020'H\u0016J\u0016\u0010K\u001a\u00020\u001d2\f\u0010:\u001a\b\u0012\u0004\u0012\u00020L0#H\u0016J\u0018\u0010M\u001a\u00020\u001d2\u0006\u0010&\u001a\u00020'2\u0006\u0010N\u001a\u00020'H\u0016J\u0018\u0010O\u001a\u00020\u001d2\u0006\u0010\u0018\u001a\u00020\u00152\u0006\u0010P\u001a\u00020*H\u0002J\u0018\u0010Q\u001a\u00020\u001d2\u0006\u0010\u0018\u001a\u00020\u00152\u0006\u0010R\u001a\u00020*H\u0002J\u0010\u0010S\u001a\u00020\u001d2\u0006\u0010&\u001a\u00020'H\u0016J\u0010\u0010T\u001a\u00020\u001d2\u0006\u0010&\u001a\u00020'H\u0016J\u0010\u0010U\u001a\u00020\u001d2\u0006\u0010V\u001a\u00020$H\u0016J\b\u0010W\u001a\u00020\u001dH\u0016J\b\u0010X\u001a\u00020\u001dH\u0016J\b\u0010Y\u001a\u00020\u001dH\u0016J\b\u0010Z\u001a\u00020\u001dH\u0016J\u0010\u0010[\u001a\u00020\u001d2\u0006\u0010\\\u001a\u00020]H\u0016J\u0018\u0010^\u001a\u00020\u001d2\u0006\u0010_\u001a\u00020*2\u0006\u0010`\u001a\u00020'H\u0016J\u0010\u0010a\u001a\u00020\u001d2\u0006\u0010b\u001a\u00020cH\u0016J\u0010\u0010d\u001a\u00020\u001d2\u0006\u0010e\u001a\u00020*H\u0016J\u0016\u0010f\u001a\u00020\u001d2\f\u0010g\u001a\b\u0012\u0004\u0012\u00020*0#H\u0016J\b\u0010h\u001a\u00020\u001dH\u0016J\u0010\u0010i\u001a\u00020\u001d2\u0006\u0010e\u001a\u00020*H\u0016J\u0010\u0010j\u001a\u00020\u001d2\u0006\u0010e\u001a\u00020*H\u0016J\u0018\u0010k\u001a\u00020\u001d2\u0006\u0010l\u001a\u00020$2\u0006\u0010m\u001a\u00020*H\u0016J\u0010\u0010n\u001a\u00020\u001d2\u0006\u0010&\u001a\u00020'H\u0016J\b\u0010o\u001a\u00020\u001dH\u0016J(\u0010p\u001a\u00020\u001d2\u0006\u0010q\u001a\u00020r2\u0006\u0010s\u001a\u00020'2\u0006\u0010t\u001a\u00020u2\u0006\u0010v\u001a\u00020*H\u0016J(\u0010w\u001a\u00020\u001d2\u0006\u0010x\u001a\u00020$2\u0006\u0010y\u001a\u00020$2\u0006\u0010z\u001a\u00020$2\u0006\u0010{\u001a\u00020'H\u0016J\b\u0010|\u001a\u00020\u001dH\u0016J\u0018\u0010}\u001a\u00020\u001d2\u0006\u0010~\u001a\u00020$2\u0006\u0010V\u001a\u00020$H\u0016J\b\u0010\u007f\u001a\u00020\u001dH\u0016R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\u000e\u001a\u0010\u0012\f\u0012\n \u0011*\u0004\u0018\u00010\u00100\u00100\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\u0012\u001a\u0010\u0012\f\u0012\n \u0011*\u0004\u0018\u00010\u00100\u00100\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\u0013\u001a\u0010\u0012\f\u0012\n \u0011*\u0004\u0018\u00010\u00100\u00100\u000fX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0080\u0001"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/speak/fragment/SpeakFragment;", "Landroidx/fragment/app/Fragment;", "Lcom/lolaspeak/lolaspeak/modules/speak/fragment/SpeakFragmentInput;", "Lcom/lolaspeak/lolaspeak/modules/main/components/BadgesAwareComponent;", "<init>", "()V", "interactor", "Lcom/lolaspeak/lolaspeak/modules/speak/interactor/SpeakInteractorInput;", "router", "Lcom/lolaspeak/lolaspeak/modules/speak/router/SpeakRouterInput;", "headerPromptsItemAdapter", "Lcom/lolaspeak/lolaspeak/modules/custompractice/adapters/SearchPromptItemAdapter;", "binding", "Lcom/lolaspeak/lolaspeak/databinding/FragmentSpeakBinding;", "studyBuddyLanguagesLauncher", "Landroidx/activity/result/ActivityResultLauncher;", "Landroid/content/Intent;", "kotlin.jvm.PlatformType", "wordsToLearnResultLauncher", "grammarExerciseResultLauncher", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onViewCreated", "", "view", "configureView", "configure", "preloadPreviewImages", "urls", "", "", "displayLoaderState", "visible", "", "displayCourse", "id", "", "displayAchievement", "achievement", "Lcom/lolaspeak/lolaspeak/modules/achievement/model/AchievementItem;", "displayStreakDayCompleted", "streakProgress", "Lcom/lolaspeak/lolaspeak/networking/model/streak/StreakProgress;", "displayProfile", "displayCourseList", "displayPhrasePackList", "displayFreeSpeakingList", "displayReadingChats", "displaySectionsOrder", "sectionPositions", "Lcom/lolaspeak/lolaspeak/modules/speak/model/SpeakPracticeType;", "displayFreeSpeakingItems", "items", "Lcom/lolaspeak/lolaspeak/modules/speak/model/SpeakListItem;", "displayReadingChatItems", "displayCourseItems", "displayPronunciationItems", "displayChatPractice", "chatId", "chatDifficulty", "isFreeSpeaking", "isUserGenerated", "displayLeaderboardResult", "data", "Lcom/lolaspeak/lolaspeak/modules/leaderboardresult/model/LeaderboardResultData;", "displayGeneratedAiContentData", "aiContent", "Lcom/lolaspeak/lolaspeak/modules/custompractice/model/AiContentDisplayData;", "available", "displayHeaderPromptItems", "Lcom/lolaspeak/lolaspeak/modules/custompractice/model/SearchPromptItem;", "displayGeneratedAiContentVisibility", "animate", "setContainerHeight", "heightPx", "animateContainerHeight", "toHeightPx", "displayHeaderPromptsVisibility", "displaySkeletonVisibility", "displayHeaderSearchText", "text", "displayLanguagesForStudyBuddy", "displayStudyBuddy", "displayLimitExceededMessage", "onResume", "displayPaywall", "source", "Lcom/lolaspeak/lolaspeak/services/analytics/mixpanel/model/Source;", "displayPhrasePack", "packId", "isAiContent", "displayAiContentTypeIcon", "aiTabLayoutItemType", "Lcom/lolaspeak/lolaspeak/modules/custompractice/model/AiTabLayoutItemType;", "displayWordsToLearn", "aiContentId", "displayWordsPractice", "selectedWords", "displayGenerateCustomPracticeTooltip", "displayGrammarExercise", "displayGrammarSpeaking", "displaySearchHistory", "searchText", "selectedTab", "displaySearchHistoryButton", "displayGiftPurchaseScreen", "showPaywallBadge", "currentPaywallType", "Lcom/lolaspeak/lolaspeak/modules/paywall/model/PaywallType;", "trialAvailable", "expirationMillis", "", "discount", "updatePaywallBadgeTimer", "hours", "minutes", "seconds", "warning", "hidePaywallBadge", "showGiftBadge", "image", "hideGiftBadge", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class SpeakFragment extends Fragment implements SpeakFragmentInput, BadgesAwareComponent {
    private FragmentSpeakBinding binding;
    private final ActivityResultLauncher<Intent> grammarExerciseResultLauncher;
    private SearchPromptItemAdapter headerPromptsItemAdapter;
    private SpeakInteractorInput interactor;
    private SpeakRouterInput router;
    private final ActivityResultLauncher<Intent> studyBuddyLanguagesLauncher;
    private final ActivityResultLauncher<Intent> wordsToLearnResultLauncher;

    /* compiled from: SpeakFragment.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[SpeakPracticeType.values().length];
            try {
                iArr[SpeakPracticeType.FREE_SPEAKING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[SpeakPracticeType.READING_CHATS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[SpeakPracticeType.EXPERIENCES.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[SpeakPracticeType.PRONUNCIATION.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.speak.fragment.SpeakFragmentInput
    public void displaySearchHistoryButton(boolean visible) {
    }

    public SpeakFragment() {
        ActivityResultLauncher<Intent> registerForActivityResult = registerForActivityResult(new ActivityResultContracts.StartActivityForResult(), new ActivityResultCallback() { // from class: com.lolaspeak.lolaspeak.modules.speak.fragment.SpeakFragment$$ExternalSyntheticLambda11
            @Override // androidx.activity.result.ActivityResultCallback
            public final void onActivityResult(Object obj) {
                SpeakFragment.studyBuddyLanguagesLauncher$lambda$0(SpeakFragment.this, (ActivityResult) obj);
            }
        });
        Intrinsics.checkNotNullExpressionValue(registerForActivityResult, "registerForActivityResult(...)");
        this.studyBuddyLanguagesLauncher = registerForActivityResult;
        ActivityResultLauncher<Intent> registerForActivityResult2 = registerForActivityResult(new ActivityResultContracts.StartActivityForResult(), new ActivityResultCallback() { // from class: com.lolaspeak.lolaspeak.modules.speak.fragment.SpeakFragment$$ExternalSyntheticLambda16
            @Override // androidx.activity.result.ActivityResultCallback
            public final void onActivityResult(Object obj) {
                SpeakFragment.wordsToLearnResultLauncher$lambda$0(SpeakFragment.this, (ActivityResult) obj);
            }
        });
        Intrinsics.checkNotNullExpressionValue(registerForActivityResult2, "registerForActivityResult(...)");
        this.wordsToLearnResultLauncher = registerForActivityResult2;
        ActivityResultLauncher<Intent> registerForActivityResult3 = registerForActivityResult(new ActivityResultContracts.StartActivityForResult(), new ActivityResultCallback() { // from class: com.lolaspeak.lolaspeak.modules.speak.fragment.SpeakFragment$$ExternalSyntheticLambda17
            @Override // androidx.activity.result.ActivityResultCallback
            public final void onActivityResult(Object obj) {
                SpeakFragment.grammarExerciseResultLauncher$lambda$0(SpeakFragment.this, (ActivityResult) obj);
            }
        });
        Intrinsics.checkNotNullExpressionValue(registerForActivityResult3, "registerForActivityResult(...)");
        this.grammarExerciseResultLauncher = registerForActivityResult3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void studyBuddyLanguagesLauncher$lambda$0(SpeakFragment speakFragment, ActivityResult activityResult) {
        if (activityResult.getResultCode() == -1) {
            SpeakInteractorInput speakInteractorInput = speakFragment.interactor;
            if (speakInteractorInput == null) {
                Intrinsics.throwUninitializedPropertyAccessException("interactor");
                speakInteractorInput = null;
            }
            speakInteractorInput.onStudyBuddyLanguageSelected();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void wordsToLearnResultLauncher$lambda$0(SpeakFragment speakFragment, ActivityResult activityResult) {
        if (activityResult.getResultCode() != -1 || activityResult.getData() == null) {
            return;
        }
        Intent data = activityResult.getData();
        Intrinsics.checkNotNull(data);
        int[] intArrayExtra = data.getIntArrayExtra("WORDS_TO_LEARN_EXTRA");
        if (intArrayExtra != null) {
            if (intArrayExtra.length == 0) {
                return;
            }
            List<Integer> list = ArraysKt.toList(intArrayExtra);
            SpeakInteractorInput speakInteractorInput = speakFragment.interactor;
            if (speakInteractorInput == null) {
                Intrinsics.throwUninitializedPropertyAccessException("interactor");
                speakInteractorInput = null;
            }
            speakInteractorInput.requestSelectedWordsPractice(list);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void grammarExerciseResultLauncher$lambda$0(SpeakFragment speakFragment, ActivityResult activityResult) {
        if (activityResult.getResultCode() != -1 || activityResult.getData() == null) {
            return;
        }
        Intent data = activityResult.getData();
        Intrinsics.checkNotNull(data);
        Parcelable parcelableExtra = data.getParcelableExtra("NEXT_PRACTICE_EXTRA");
        SpeakInteractorInput speakInteractorInput = null;
        GrammarNextPractice grammarNextPractice = parcelableExtra instanceof GrammarNextPractice ? (GrammarNextPractice) parcelableExtra : null;
        if (grammarNextPractice != null) {
            SpeakInteractorInput speakInteractorInput2 = speakFragment.interactor;
            if (speakInteractorInput2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("interactor");
            } else {
                speakInteractorInput = speakInteractorInput2;
            }
            speakInteractorInput.requestGrammarNextPractice(grammarNextPractice);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        FragmentSpeakBinding inflate = FragmentSpeakBinding.inflate(inflater, container, false);
        this.binding = inflate;
        Intrinsics.checkNotNull(inflate);
        ConstraintLayout root = inflate.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        return root;
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        SpeakConfigurator.INSTANCE.configure(this);
        configureView();
        SpeakInteractorInput speakInteractorInput = this.interactor;
        if (speakInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            speakInteractorInput = null;
        }
        speakInteractorInput.requestPreviewImages();
    }

    private final void configureView() {
        final FragmentSpeakBinding fragmentSpeakBinding;
        final Context context = getContext();
        if (context == null || (fragmentSpeakBinding = this.binding) == null) {
            return;
        }
        ViewCompat.setOnApplyWindowInsetsListener(fragmentSpeakBinding.getRoot(), new OnApplyWindowInsetsListener() { // from class: com.lolaspeak.lolaspeak.modules.speak.fragment.SpeakFragment$$ExternalSyntheticLambda19
            @Override // androidx.core.view.OnApplyWindowInsetsListener
            public final WindowInsetsCompat onApplyWindowInsets(View view, WindowInsetsCompat windowInsetsCompat) {
                WindowInsetsCompat configureView$lambda$0$0;
                configureView$lambda$0$0 = SpeakFragment.configureView$lambda$0$0(FragmentSpeakBinding.this, context, view, windowInsetsCompat);
                return configureView$lambda$0$0;
            }
        });
        fragmentSpeakBinding.paywallBadge.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.speak.fragment.SpeakFragment$$ExternalSyntheticLambda5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SpeakFragment.configureView$lambda$0$1(SpeakFragment.this, view);
            }
        });
        fragmentSpeakBinding.giftBadge.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.speak.fragment.SpeakFragment$$ExternalSyntheticLambda6
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SpeakFragment.configureView$lambda$0$2(SpeakFragment.this, view);
            }
        });
        fragmentSpeakBinding.profileButton.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.speak.fragment.SpeakFragment$$ExternalSyntheticLambda7
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SpeakFragment.configureView$lambda$0$3(SpeakFragment.this, view);
            }
        });
        fragmentSpeakBinding.freeSpeakingSection.setOnAllClickListener(new Function0() { // from class: com.lolaspeak.lolaspeak.modules.speak.fragment.SpeakFragment$$ExternalSyntheticLambda8
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Unit configureView$lambda$0$4;
                configureView$lambda$0$4 = SpeakFragment.configureView$lambda$0$4(SpeakFragment.this);
                return configureView$lambda$0$4;
            }
        });
        fragmentSpeakBinding.freeSpeakingSection.setOnItemClickListener(new Function1() { // from class: com.lolaspeak.lolaspeak.modules.speak.fragment.SpeakFragment$$ExternalSyntheticLambda9
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit configureView$lambda$0$5;
                configureView$lambda$0$5 = SpeakFragment.configureView$lambda$0$5(SpeakFragment.this, (SpeakListItem) obj);
                return configureView$lambda$0$5;
            }
        });
        fragmentSpeakBinding.readingChatsSection.setOnAllClickListener(new Function0() { // from class: com.lolaspeak.lolaspeak.modules.speak.fragment.SpeakFragment$$ExternalSyntheticLambda10
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Unit configureView$lambda$0$6;
                configureView$lambda$0$6 = SpeakFragment.configureView$lambda$0$6(SpeakFragment.this);
                return configureView$lambda$0$6;
            }
        });
        fragmentSpeakBinding.readingChatsSection.setOnItemClickListener(new Function1() { // from class: com.lolaspeak.lolaspeak.modules.speak.fragment.SpeakFragment$$ExternalSyntheticLambda12
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit configureView$lambda$0$7;
                configureView$lambda$0$7 = SpeakFragment.configureView$lambda$0$7(SpeakFragment.this, (SpeakListItem) obj);
                return configureView$lambda$0$7;
            }
        });
        fragmentSpeakBinding.experiencesSection.setOnAllClickListener(new Function0() { // from class: com.lolaspeak.lolaspeak.modules.speak.fragment.SpeakFragment$$ExternalSyntheticLambda13
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Unit configureView$lambda$0$8;
                configureView$lambda$0$8 = SpeakFragment.configureView$lambda$0$8(SpeakFragment.this);
                return configureView$lambda$0$8;
            }
        });
        fragmentSpeakBinding.experiencesSection.setOnItemClickListener(new Function1() { // from class: com.lolaspeak.lolaspeak.modules.speak.fragment.SpeakFragment$$ExternalSyntheticLambda14
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit configureView$lambda$0$9;
                configureView$lambda$0$9 = SpeakFragment.configureView$lambda$0$9(SpeakFragment.this, (SpeakListItem) obj);
                return configureView$lambda$0$9;
            }
        });
        fragmentSpeakBinding.pronunciationSection.setOnAllClickListener(new Function0() { // from class: com.lolaspeak.lolaspeak.modules.speak.fragment.SpeakFragment$$ExternalSyntheticLambda20
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Unit configureView$lambda$0$10;
                configureView$lambda$0$10 = SpeakFragment.configureView$lambda$0$10(SpeakFragment.this);
                return configureView$lambda$0$10;
            }
        });
        fragmentSpeakBinding.pronunciationSection.setOnItemClickListener(new Function1() { // from class: com.lolaspeak.lolaspeak.modules.speak.fragment.SpeakFragment$$ExternalSyntheticLambda21
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit configureView$lambda$0$11;
                configureView$lambda$0$11 = SpeakFragment.configureView$lambda$0$11(SpeakFragment.this, (SpeakListItem) obj);
                return configureView$lambda$0$11;
            }
        });
        fragmentSpeakBinding.headerSearchContainer.startGeneratedAiContentButton.setBackground(BackgroundFactory.primaryButton$default(BackgroundFactory.INSTANCE, context, 0.0f, 0.0f, 6, null));
        fragmentSpeakBinding.headerSearchContainer.generatedAiContentClickableArea.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.speak.fragment.SpeakFragment$$ExternalSyntheticLambda22
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SpeakFragment.configureView$lambda$0$12(SpeakFragment.this, view);
            }
        });
        this.headerPromptsItemAdapter = new SearchPromptItemAdapter(new Function1() { // from class: com.lolaspeak.lolaspeak.modules.speak.fragment.SpeakFragment$$ExternalSyntheticLambda23
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit configureView$lambda$0$13;
                configureView$lambda$0$13 = SpeakFragment.configureView$lambda$0$13(FragmentSpeakBinding.this, this, (SearchPromptItem) obj);
                return configureView$lambda$0$13;
            }
        });
        RecyclerView recyclerView = fragmentSpeakBinding.headerSearchContainer.promptsRecyclerView;
        DefaultItemAnimator defaultItemAnimator = new DefaultItemAnimator();
        defaultItemAnimator.setAddDuration(250L);
        defaultItemAnimator.setRemoveDuration(250L);
        recyclerView.setItemAnimator(defaultItemAnimator);
        fragmentSpeakBinding.headerSearchContainer.promptsRecyclerView.setLayoutManager(new LinearLayoutManager(context, 0, false));
        fragmentSpeakBinding.headerSearchContainer.promptsRecyclerView.addItemDecoration(new RecyclerViewSpacerItemDecoration(0, UIHelper.dip2px(context, 12.0f), false, 5, null));
        RecyclerView recyclerView2 = fragmentSpeakBinding.headerSearchContainer.promptsRecyclerView;
        SearchPromptItemAdapter searchPromptItemAdapter = this.headerPromptsItemAdapter;
        if (searchPromptItemAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("headerPromptsItemAdapter");
            searchPromptItemAdapter = null;
        }
        recyclerView2.setAdapter(searchPromptItemAdapter);
        fragmentSpeakBinding.headerSearchContainer.searchTypeIcon.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.speak.fragment.SpeakFragment$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SpeakFragment.configureView$lambda$0$15(SpeakFragment.this, view);
            }
        });
        fragmentSpeakBinding.headerSearchContainer.searchTextView.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.speak.fragment.SpeakFragment$$ExternalSyntheticLambda2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SpeakFragment.configureView$lambda$0$16(SpeakFragment.this, view);
            }
        });
        fragmentSpeakBinding.headerSearchContainer.clearTextButton.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.speak.fragment.SpeakFragment$$ExternalSyntheticLambda3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SpeakFragment.configureView$lambda$0$17(SpeakFragment.this, view);
            }
        });
        fragmentSpeakBinding.studyBuddyButton.getRoot().setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.speak.fragment.SpeakFragment$$ExternalSyntheticLambda4
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                SpeakFragment.configureView$lambda$0$18(SpeakFragment.this, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final WindowInsetsCompat configureView$lambda$0$0(FragmentSpeakBinding fragmentSpeakBinding, Context context, View view, WindowInsetsCompat insets) {
        Intrinsics.checkNotNullParameter(view, "<unused var>");
        Intrinsics.checkNotNullParameter(insets, "insets");
        insets.isVisible(WindowInsetsCompat.Type.ime());
        int i = insets.getInsets(WindowInsetsCompat.Type.ime()).bottom;
        Insets insets2 = insets.getInsets(WindowInsetsCompat.Type.systemBars() | WindowInsetsCompat.Type.displayCutout());
        Intrinsics.checkNotNullExpressionValue(insets2, "getInsets(...)");
        CardView headerContainer = fragmentSpeakBinding.headerContainer;
        Intrinsics.checkNotNullExpressionValue(headerContainer, "headerContainer");
        CardView cardView = headerContainer;
        ViewGroup.LayoutParams layoutParams = cardView.getLayoutParams();
        if (layoutParams != null) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            marginLayoutParams.topMargin = insets2.top;
            cardView.setLayoutParams(marginLayoutParams);
            int dip2px = UIHelper.dip2px(context, 92.0f);
            CardView root = fragmentSpeakBinding.studyBuddyButton.getRoot();
            Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
            CardView cardView2 = root;
            ViewGroup.LayoutParams layoutParams2 = cardView2.getLayoutParams();
            if (layoutParams2 != null) {
                ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams2;
                marginLayoutParams2.bottomMargin = insets2.bottom + dip2px;
                cardView2.setLayoutParams(marginLayoutParams2);
                return insets;
            }
            throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        }
        throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void configureView$lambda$0$1(SpeakFragment speakFragment, View view) {
        Intrinsics.checkNotNull(view);
        ViewExtKt.performHapticFeedback(view);
        SpeakInteractorInput speakInteractorInput = speakFragment.interactor;
        if (speakInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            speakInteractorInput = null;
        }
        speakInteractorInput.requestPaywallFromBadge();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void configureView$lambda$0$2(SpeakFragment speakFragment, View view) {
        Intrinsics.checkNotNull(view);
        ViewExtKt.performHapticFeedback(view);
        SpeakInteractorInput speakInteractorInput = speakFragment.interactor;
        if (speakInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            speakInteractorInput = null;
        }
        speakInteractorInput.requestGiftPurchaseScreen();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void configureView$lambda$0$3(SpeakFragment speakFragment, View view) {
        Intrinsics.checkNotNull(view);
        ViewExtKt.performHapticFeedback(view);
        SpeakInteractorInput speakInteractorInput = speakFragment.interactor;
        if (speakInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            speakInteractorInput = null;
        }
        speakInteractorInput.requestProfile();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit configureView$lambda$0$4(SpeakFragment speakFragment) {
        SpeakInteractorInput speakInteractorInput = speakFragment.interactor;
        if (speakInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            speakInteractorInput = null;
        }
        speakInteractorInput.requestFreeSpeakingList();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit configureView$lambda$0$5(SpeakFragment speakFragment, SpeakListItem it) {
        Intrinsics.checkNotNullParameter(it, "it");
        SpeakInteractorInput speakInteractorInput = speakFragment.interactor;
        if (speakInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            speakInteractorInput = null;
        }
        speakInteractorInput.requestFreeSpeaking(it);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit configureView$lambda$0$6(SpeakFragment speakFragment) {
        SpeakInteractorInput speakInteractorInput = speakFragment.interactor;
        if (speakInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            speakInteractorInput = null;
        }
        speakInteractorInput.requestReadingChats();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit configureView$lambda$0$7(SpeakFragment speakFragment, SpeakListItem it) {
        Intrinsics.checkNotNullParameter(it, "it");
        SpeakInteractorInput speakInteractorInput = speakFragment.interactor;
        if (speakInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            speakInteractorInput = null;
        }
        speakInteractorInput.requestReadingChat(it);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit configureView$lambda$0$8(SpeakFragment speakFragment) {
        SpeakInteractorInput speakInteractorInput = speakFragment.interactor;
        if (speakInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            speakInteractorInput = null;
        }
        speakInteractorInput.requestCourseList();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit configureView$lambda$0$9(SpeakFragment speakFragment, SpeakListItem it) {
        Intrinsics.checkNotNullParameter(it, "it");
        SpeakInteractorInput speakInteractorInput = speakFragment.interactor;
        if (speakInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            speakInteractorInput = null;
        }
        speakInteractorInput.requestCourse(it);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit configureView$lambda$0$10(SpeakFragment speakFragment) {
        SpeakInteractorInput speakInteractorInput = speakFragment.interactor;
        if (speakInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            speakInteractorInput = null;
        }
        speakInteractorInput.requestPhrasePackList();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit configureView$lambda$0$11(SpeakFragment speakFragment, SpeakListItem it) {
        Intrinsics.checkNotNullParameter(it, "it");
        SpeakInteractorInput speakInteractorInput = speakFragment.interactor;
        if (speakInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            speakInteractorInput = null;
        }
        speakInteractorInput.requestPhrasePack(it);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void configureView$lambda$0$12(SpeakFragment speakFragment, View view) {
        Intrinsics.checkNotNull(view);
        ViewExtKt.performHapticFeedback(view);
        SpeakInteractorInput speakInteractorInput = speakFragment.interactor;
        if (speakInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            speakInteractorInput = null;
        }
        speakInteractorInput.requestLastGeneratedAiContent();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit configureView$lambda$0$13(FragmentSpeakBinding fragmentSpeakBinding, SpeakFragment speakFragment, SearchPromptItem it) {
        Intrinsics.checkNotNullParameter(it, "it");
        RecyclerView promptsRecyclerView = fragmentSpeakBinding.headerSearchContainer.promptsRecyclerView;
        Intrinsics.checkNotNullExpressionValue(promptsRecyclerView, "promptsRecyclerView");
        ViewExtKt.performHapticFeedback(promptsRecyclerView);
        SpeakInteractorInput speakInteractorInput = speakFragment.interactor;
        if (speakInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            speakInteractorInput = null;
        }
        speakInteractorInput.onPromptItemClickedFromHeader(it);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void configureView$lambda$0$15(SpeakFragment speakFragment, View view) {
        Intrinsics.checkNotNull(view);
        ViewExtKt.performHapticFeedback(view);
        SpeakInteractorInput speakInteractorInput = speakFragment.interactor;
        if (speakInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            speakInteractorInput = null;
        }
        speakInteractorInput.requestSearchHistory();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void configureView$lambda$0$16(SpeakFragment speakFragment, View view) {
        Intrinsics.checkNotNull(view);
        ViewExtKt.performHapticFeedback(view);
        SpeakInteractorInput speakInteractorInput = speakFragment.interactor;
        if (speakInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            speakInteractorInput = null;
        }
        speakInteractorInput.requestSearchHistory();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void configureView$lambda$0$17(SpeakFragment speakFragment, View view) {
        Intrinsics.checkNotNull(view);
        ViewExtKt.performHapticFeedback(view);
        SpeakInteractorInput speakInteractorInput = speakFragment.interactor;
        if (speakInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            speakInteractorInput = null;
        }
        speakInteractorInput.requestSearchHistory();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void configureView$lambda$0$18(SpeakFragment speakFragment, View view) {
        Intrinsics.checkNotNull(view);
        ViewExtKt.performHapticFeedback(view);
        SpeakInteractorInput speakInteractorInput = speakFragment.interactor;
        if (speakInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            speakInteractorInput = null;
        }
        speakInteractorInput.requestStudyBuddy();
    }

    public final void configure(SpeakInteractorInput interactor, SpeakRouterInput router) {
        Intrinsics.checkNotNullParameter(interactor, "interactor");
        Intrinsics.checkNotNullParameter(router, "router");
        this.interactor = interactor;
        this.router = router;
    }

    @Override // com.lolaspeak.lolaspeak.modules.speak.fragment.SpeakFragmentInput
    public void preloadPreviewImages(List<String> urls) {
        Intrinsics.checkNotNullParameter(urls, "urls");
        for (String str : urls) {
            if (getContext() != null) {
                DownloadImageTask.Companion companion = DownloadImageTask.INSTANCE;
                Context requireContext = requireContext();
                Intrinsics.checkNotNullExpressionValue(requireContext, "requireContext(...)");
                companion.preload(requireContext, str);
            }
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.speak.fragment.SpeakFragmentInput
    public void displayLoaderState(boolean visible) {
        CircularProgressIndicator circularProgressIndicator;
        EdgeToEdgeConstraintLayout edgeToEdgeConstraintLayout;
        FragmentSpeakBinding fragmentSpeakBinding = this.binding;
        if (fragmentSpeakBinding != null && (edgeToEdgeConstraintLayout = fragmentSpeakBinding.loader) != null) {
            edgeToEdgeConstraintLayout.setVisibility(visible ? 0 : 8);
        }
        FragmentSpeakBinding fragmentSpeakBinding2 = this.binding;
        if (fragmentSpeakBinding2 == null || (circularProgressIndicator = fragmentSpeakBinding2.loaderProgress) == null) {
            return;
        }
        circularProgressIndicator.setIndeterminate(visible);
    }

    @Override // com.lolaspeak.lolaspeak.modules.speak.fragment.SpeakFragmentInput
    public void displayCourse(int id) {
        SpeakRouterInput speakRouterInput = this.router;
        if (speakRouterInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("router");
            speakRouterInput = null;
        }
        speakRouterInput.openCourse(id);
    }

    @Override // com.lolaspeak.lolaspeak.modules.speak.fragment.SpeakFragmentInput
    public void displayAchievement(AchievementItem achievement) {
        Intrinsics.checkNotNullParameter(achievement, "achievement");
        SpeakRouterInput speakRouterInput = this.router;
        if (speakRouterInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("router");
            speakRouterInput = null;
        }
        speakRouterInput.openAchievement(achievement);
    }

    @Override // com.lolaspeak.lolaspeak.modules.speak.fragment.SpeakFragmentInput
    public void displayStreakDayCompleted(StreakProgress streakProgress) {
        Intrinsics.checkNotNullParameter(streakProgress, "streakProgress");
        SpeakRouterInput speakRouterInput = this.router;
        if (speakRouterInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("router");
            speakRouterInput = null;
        }
        speakRouterInput.openStreakDayCompleted(streakProgress);
    }

    @Override // com.lolaspeak.lolaspeak.modules.speak.fragment.SpeakFragmentInput
    public void displayProfile() {
        SpeakRouterInput speakRouterInput = this.router;
        if (speakRouterInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("router");
            speakRouterInput = null;
        }
        speakRouterInput.openProfile();
    }

    @Override // com.lolaspeak.lolaspeak.modules.speak.fragment.SpeakFragmentInput
    public void displayCourseList() {
        SpeakRouterInput speakRouterInput = this.router;
        if (speakRouterInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("router");
            speakRouterInput = null;
        }
        speakRouterInput.openCourseList();
    }

    @Override // com.lolaspeak.lolaspeak.modules.speak.fragment.SpeakFragmentInput
    public void displayPhrasePackList() {
        SpeakRouterInput speakRouterInput = this.router;
        if (speakRouterInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("router");
            speakRouterInput = null;
        }
        speakRouterInput.openPhrasePackList();
    }

    @Override // com.lolaspeak.lolaspeak.modules.speak.fragment.SpeakFragmentInput
    public void displayFreeSpeakingList() {
        SpeakRouterInput speakRouterInput = this.router;
        if (speakRouterInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("router");
            speakRouterInput = null;
        }
        speakRouterInput.openFreeSpeakingList();
    }

    @Override // com.lolaspeak.lolaspeak.modules.speak.fragment.SpeakFragmentInput
    public void displayReadingChats() {
        SpeakRouterInput speakRouterInput = this.router;
        if (speakRouterInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("router");
            speakRouterInput = null;
        }
        speakRouterInput.openReadingChats();
    }

    @Override // com.lolaspeak.lolaspeak.modules.speak.fragment.SpeakFragmentInput
    public void displaySectionsOrder(List<? extends SpeakPracticeType> sectionPositions) {
        Intrinsics.checkNotNullParameter(sectionPositions, "sectionPositions");
        FragmentSpeakBinding fragmentSpeakBinding = this.binding;
        if (fragmentSpeakBinding != null) {
            List<? extends SpeakPracticeType> list = sectionPositions;
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                int i = WhenMappings.$EnumSwitchMapping$0[((SpeakPracticeType) it.next()).ordinal()];
                if (i == 1) {
                    fragmentSpeakBinding.sectionsContainer.removeView(fragmentSpeakBinding.freeSpeakingSection);
                } else if (i == 2) {
                    fragmentSpeakBinding.sectionsContainer.removeView(fragmentSpeakBinding.readingChatsSection);
                } else if (i == 3) {
                    fragmentSpeakBinding.sectionsContainer.removeView(fragmentSpeakBinding.experiencesSection);
                } else {
                    if (i != 4) {
                        throw new NoWhenBranchMatchedException();
                    }
                    fragmentSpeakBinding.sectionsContainer.removeView(fragmentSpeakBinding.pronunciationSection);
                }
            }
            Iterator<T> it2 = list.iterator();
            while (it2.hasNext()) {
                int i2 = WhenMappings.$EnumSwitchMapping$0[((SpeakPracticeType) it2.next()).ordinal()];
                if (i2 == 1) {
                    fragmentSpeakBinding.sectionsContainer.addView(fragmentSpeakBinding.freeSpeakingSection);
                } else if (i2 == 2) {
                    fragmentSpeakBinding.sectionsContainer.addView(fragmentSpeakBinding.readingChatsSection);
                } else if (i2 == 3) {
                    fragmentSpeakBinding.sectionsContainer.addView(fragmentSpeakBinding.experiencesSection);
                } else {
                    if (i2 != 4) {
                        throw new NoWhenBranchMatchedException();
                    }
                    fragmentSpeakBinding.sectionsContainer.addView(fragmentSpeakBinding.pronunciationSection);
                }
            }
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.speak.fragment.SpeakFragmentInput
    public void displayFreeSpeakingItems(List<SpeakListItem> items) {
        SpeakSectionComponent speakSectionComponent;
        Intrinsics.checkNotNullParameter(items, "items");
        FragmentSpeakBinding fragmentSpeakBinding = this.binding;
        if (fragmentSpeakBinding == null || (speakSectionComponent = fragmentSpeakBinding.freeSpeakingSection) == null) {
            return;
        }
        speakSectionComponent.setItems(items);
    }

    @Override // com.lolaspeak.lolaspeak.modules.speak.fragment.SpeakFragmentInput
    public void displayReadingChatItems(List<SpeakListItem> items) {
        SpeakSectionComponent speakSectionComponent;
        Intrinsics.checkNotNullParameter(items, "items");
        FragmentSpeakBinding fragmentSpeakBinding = this.binding;
        if (fragmentSpeakBinding == null || (speakSectionComponent = fragmentSpeakBinding.readingChatsSection) == null) {
            return;
        }
        speakSectionComponent.setItems(items);
    }

    @Override // com.lolaspeak.lolaspeak.modules.speak.fragment.SpeakFragmentInput
    public void displayCourseItems(List<SpeakListItem> items) {
        SpeakSectionComponent speakSectionComponent;
        Intrinsics.checkNotNullParameter(items, "items");
        FragmentSpeakBinding fragmentSpeakBinding = this.binding;
        if (fragmentSpeakBinding == null || (speakSectionComponent = fragmentSpeakBinding.experiencesSection) == null) {
            return;
        }
        speakSectionComponent.setItems(items);
    }

    @Override // com.lolaspeak.lolaspeak.modules.speak.fragment.SpeakFragmentInput
    public void displayPronunciationItems(List<SpeakListItem> items) {
        SpeakSectionComponent speakSectionComponent;
        Intrinsics.checkNotNullParameter(items, "items");
        FragmentSpeakBinding fragmentSpeakBinding = this.binding;
        if (fragmentSpeakBinding == null || (speakSectionComponent = fragmentSpeakBinding.pronunciationSection) == null) {
            return;
        }
        speakSectionComponent.setItems(items);
    }

    @Override // com.lolaspeak.lolaspeak.modules.speak.fragment.SpeakFragmentInput
    public void displayChatPractice(int chatId, String chatDifficulty, boolean isFreeSpeaking, boolean isUserGenerated) {
        Intrinsics.checkNotNullParameter(chatDifficulty, "chatDifficulty");
        SpeakRouterInput speakRouterInput = this.router;
        if (speakRouterInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("router");
            speakRouterInput = null;
        }
        speakRouterInput.openChatPractice(chatId, chatDifficulty, isFreeSpeaking, isUserGenerated);
    }

    @Override // com.lolaspeak.lolaspeak.modules.speak.fragment.SpeakFragmentInput
    public void displayLeaderboardResult(LeaderboardResultData data) {
        Intrinsics.checkNotNullParameter(data, "data");
        SpeakRouterInput speakRouterInput = this.router;
        if (speakRouterInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("router");
            speakRouterInput = null;
        }
        speakRouterInput.openLeaderboardResult(data);
    }

    @Override // com.lolaspeak.lolaspeak.modules.speak.fragment.SpeakFragmentInput
    public void displayGeneratedAiContentData(AiContentDisplayData aiContent, boolean available) {
        Intrinsics.checkNotNullParameter(aiContent, "aiContent");
        Context context = getContext();
        if (context == null) {
            return;
        }
        int dip2px = UIHelper.dip2px(context, 132.0f);
        int dip2px2 = UIHelper.dip2px(context, 200.0f);
        FragmentSpeakBinding fragmentSpeakBinding = this.binding;
        if (fragmentSpeakBinding != null) {
            if (aiContent.getType() == AiContentType.AI_CHAT) {
                ImageView generatedAiContentLogo = fragmentSpeakBinding.headerSearchContainer.generatedAiContentLogo;
                Intrinsics.checkNotNullExpressionValue(generatedAiContentLogo, "generatedAiContentLogo");
                ImageView imageView = generatedAiContentLogo;
                ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
                if (layoutParams != null) {
                    layoutParams.height = dip2px2;
                    layoutParams.width = dip2px2;
                    imageView.setLayoutParams(layoutParams);
                    ImageView generatedAiContentLogo2 = fragmentSpeakBinding.headerSearchContainer.generatedAiContentLogo;
                    Intrinsics.checkNotNullExpressionValue(generatedAiContentLogo2, "generatedAiContentLogo");
                    DownloadImageTask.execute$default(new DownloadImageTask(generatedAiContentLogo2), aiContent.getImage(), null, 2, null);
                } else {
                    throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
                }
            } else {
                ImageView generatedAiContentLogo3 = fragmentSpeakBinding.headerSearchContainer.generatedAiContentLogo;
                Intrinsics.checkNotNullExpressionValue(generatedAiContentLogo3, "generatedAiContentLogo");
                ImageView imageView2 = generatedAiContentLogo3;
                ViewGroup.LayoutParams layoutParams2 = imageView2.getLayoutParams();
                if (layoutParams2 != null) {
                    layoutParams2.height = dip2px;
                    layoutParams2.width = dip2px;
                    imageView2.setLayoutParams(layoutParams2);
                    fragmentSpeakBinding.headerSearchContainer.generatedAiContentLogo.setImageResource(aiContent.getType().getCoverImage());
                } else {
                    throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
                }
            }
            fragmentSpeakBinding.headerSearchContainer.generatedAiContentTypeIcon.setImageResource(aiContent.getType().getInactiveIcon());
            fragmentSpeakBinding.headerSearchContainer.generatedAiContentTypeText.setText(aiContent.getType().getTitleRes());
            fragmentSpeakBinding.headerSearchContainer.generatedAiContentTitle.setText(aiContent.getTitle());
            fragmentSpeakBinding.headerSearchContainer.generatedAiContentProgress.setDashCount(aiContent.getTotal());
            if (aiContent.getStarted()) {
                DashedCircularProgressView generatedAiContentProgress = fragmentSpeakBinding.headerSearchContainer.generatedAiContentProgress;
                Intrinsics.checkNotNullExpressionValue(generatedAiContentProgress, "generatedAiContentProgress");
                generatedAiContentProgress.setVisibility(0);
                ImageView generatedAiContentGoalsStar = fragmentSpeakBinding.headerSearchContainer.generatedAiContentGoalsStar;
                Intrinsics.checkNotNullExpressionValue(generatedAiContentGoalsStar, "generatedAiContentGoalsStar");
                generatedAiContentGoalsStar.setVisibility(0);
                fragmentSpeakBinding.headerSearchContainer.generatedAiContentProgress.setProgress(aiContent.getCompleted());
                fragmentSpeakBinding.headerSearchContainer.generatedAiContentGoalsStar.setImageResource(aiContent.getCompleted() > 0 ? R.drawable.ic_star_24_yellow : R.drawable.ic_star_24_label03_70);
            } else {
                DashedCircularProgressView generatedAiContentProgress2 = fragmentSpeakBinding.headerSearchContainer.generatedAiContentProgress;
                Intrinsics.checkNotNullExpressionValue(generatedAiContentProgress2, "generatedAiContentProgress");
                generatedAiContentProgress2.setVisibility(8);
                ImageView generatedAiContentGoalsStar2 = fragmentSpeakBinding.headerSearchContainer.generatedAiContentGoalsStar;
                Intrinsics.checkNotNullExpressionValue(generatedAiContentGoalsStar2, "generatedAiContentGoalsStar");
                generatedAiContentGoalsStar2.setVisibility(8);
            }
            if (available) {
                ImageView startGeneratedAiContentButtonLockIcon = fragmentSpeakBinding.headerSearchContainer.startGeneratedAiContentButtonLockIcon;
                Intrinsics.checkNotNullExpressionValue(startGeneratedAiContentButtonLockIcon, "startGeneratedAiContentButtonLockIcon");
                startGeneratedAiContentButtonLockIcon.setVisibility(8);
                if (aiContent.getStarted()) {
                    fragmentSpeakBinding.headerSearchContainer.startGeneratedAiContentButtonText.setText(R.string.common_continue);
                    return;
                } else {
                    fragmentSpeakBinding.headerSearchContainer.startGeneratedAiContentButtonText.setText(R.string.personalizing_button_start);
                    return;
                }
            }
            ImageView startGeneratedAiContentButtonLockIcon2 = fragmentSpeakBinding.headerSearchContainer.startGeneratedAiContentButtonLockIcon;
            Intrinsics.checkNotNullExpressionValue(startGeneratedAiContentButtonLockIcon2, "startGeneratedAiContentButtonLockIcon");
            startGeneratedAiContentButtonLockIcon2.setVisibility(0);
            fragmentSpeakBinding.headerSearchContainer.startGeneratedAiContentButtonText.setText(R.string.screen_journey_unlock);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.speak.fragment.SpeakFragmentInput
    public void displayHeaderPromptItems(List<SearchPromptItem> items) {
        Intrinsics.checkNotNullParameter(items, "items");
        SearchPromptItemAdapter searchPromptItemAdapter = this.headerPromptsItemAdapter;
        if (searchPromptItemAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("headerPromptsItemAdapter");
            searchPromptItemAdapter = null;
        }
        searchPromptItemAdapter.submitList(items, new Runnable() { // from class: com.lolaspeak.lolaspeak.modules.speak.fragment.SpeakFragment$$ExternalSyntheticLambda18
            @Override // java.lang.Runnable
            public final void run() {
                SpeakFragment.displayHeaderPromptItems$lambda$0(SpeakFragment.this);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void displayHeaderPromptItems$lambda$0(final SpeakFragment speakFragment) {
        SpeakHeaderSearchContainerBinding speakHeaderSearchContainerBinding;
        RecyclerView recyclerView;
        FragmentSpeakBinding fragmentSpeakBinding = speakFragment.binding;
        if (fragmentSpeakBinding == null || (speakHeaderSearchContainerBinding = fragmentSpeakBinding.headerSearchContainer) == null || (recyclerView = speakHeaderSearchContainerBinding.promptsRecyclerView) == null) {
            return;
        }
        recyclerView.post(new Runnable() { // from class: com.lolaspeak.lolaspeak.modules.speak.fragment.SpeakFragment$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                SpeakFragment.displayHeaderPromptItems$lambda$0$0(SpeakFragment.this);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void displayHeaderPromptItems$lambda$0$0(SpeakFragment speakFragment) {
        SpeakHeaderSearchContainerBinding speakHeaderSearchContainerBinding;
        RecyclerView recyclerView;
        FragmentSpeakBinding fragmentSpeakBinding = speakFragment.binding;
        if (fragmentSpeakBinding == null || (speakHeaderSearchContainerBinding = fragmentSpeakBinding.headerSearchContainer) == null || (recyclerView = speakHeaderSearchContainerBinding.promptsRecyclerView) == null) {
            return;
        }
        recyclerView.scrollToPosition(0);
    }

    @Override // com.lolaspeak.lolaspeak.modules.speak.fragment.SpeakFragmentInput
    public void displayGeneratedAiContentVisibility(boolean visible, boolean animate) {
        SpeakHeaderSearchContainerBinding speakHeaderSearchContainerBinding;
        ConstraintLayout constraintLayout;
        Context context;
        FragmentSpeakBinding fragmentSpeakBinding = this.binding;
        if (fragmentSpeakBinding == null || (speakHeaderSearchContainerBinding = fragmentSpeakBinding.headerSearchContainer) == null || (constraintLayout = speakHeaderSearchContainerBinding.generatedAiContentContainer) == null || (context = getContext()) == null) {
            return;
        }
        int dip2px = visible ? UIHelper.dip2px(context, 246.0f) : 0;
        if (animate) {
            animateContainerHeight(constraintLayout, dip2px);
        } else {
            setContainerHeight(constraintLayout, dip2px);
        }
    }

    private final void animateContainerHeight(final View container, int toHeightPx) {
        ValueAnimator ofInt = ValueAnimator.ofInt(container.getHeight(), toHeightPx);
        ofInt.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.lolaspeak.lolaspeak.modules.speak.fragment.SpeakFragment$$ExternalSyntheticLambda15
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                SpeakFragment.animateContainerHeight$lambda$0(container, valueAnimator);
            }
        });
        ofInt.setDuration(250L);
        ofInt.start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void animateContainerHeight$lambda$0(View view, ValueAnimator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        Object animatedValue = animation.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        int intValue = ((Integer) animatedValue).intValue();
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams != null) {
            layoutParams.height = intValue;
            view.setLayoutParams(layoutParams);
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
    }

    @Override // com.lolaspeak.lolaspeak.modules.speak.fragment.SpeakFragmentInput
    public void displayHeaderPromptsVisibility(boolean visible) {
        SpeakHeaderSearchContainerBinding speakHeaderSearchContainerBinding;
        NestedScrollableHost nestedScrollableHost;
        FragmentSpeakBinding fragmentSpeakBinding = this.binding;
        if (fragmentSpeakBinding == null || (speakHeaderSearchContainerBinding = fragmentSpeakBinding.headerSearchContainer) == null || (nestedScrollableHost = speakHeaderSearchContainerBinding.promptsContainer) == null) {
            return;
        }
        nestedScrollableHost.setVisibility(visible ? 0 : 8);
    }

    @Override // com.lolaspeak.lolaspeak.modules.speak.fragment.SpeakFragmentInput
    public void displaySkeletonVisibility(boolean visible) {
        SpeakHeaderSearchContainerBinding speakHeaderSearchContainerBinding;
        SpeakHeaderAiContentSkeletonBinding speakHeaderAiContentSkeletonBinding;
        ShimmerLayout root;
        FragmentSpeakBinding fragmentSpeakBinding = this.binding;
        if (fragmentSpeakBinding == null || (speakHeaderSearchContainerBinding = fragmentSpeakBinding.headerSearchContainer) == null || (speakHeaderAiContentSkeletonBinding = speakHeaderSearchContainerBinding.skeletonView) == null || (root = speakHeaderAiContentSkeletonBinding.getRoot()) == null) {
            return;
        }
        root.setVisibility(visible ? 0 : 8);
    }

    @Override // com.lolaspeak.lolaspeak.modules.speak.fragment.SpeakFragmentInput
    public void displayHeaderSearchText(String text) {
        FragmentSpeakBinding fragmentSpeakBinding;
        Intrinsics.checkNotNullParameter(text, "text");
        if (getContext() == null || (fragmentSpeakBinding = this.binding) == null) {
            return;
        }
        String str = text;
        if (str.length() == 0) {
            fragmentSpeakBinding.headerSearchContainer.searchTextView.setText(R.string.screen_speak_search_placeholder);
        } else {
            fragmentSpeakBinding.headerSearchContainer.searchTextView.setText(str);
        }
        ImageView clearTextButton = fragmentSpeakBinding.headerSearchContainer.clearTextButton;
        Intrinsics.checkNotNullExpressionValue(clearTextButton, "clearTextButton");
        clearTextButton.setVisibility(str.length() > 0 ? 0 : 8);
        View textGradientView = fragmentSpeakBinding.headerSearchContainer.textGradientView;
        Intrinsics.checkNotNullExpressionValue(textGradientView, "textGradientView");
        textGradientView.setVisibility(8);
        boolean z = fragmentSpeakBinding.headerSearchContainer.searchTextView.getPaint().measureText(text) < ((float) fragmentSpeakBinding.headerSearchContainer.searchTextView.getWidth());
        Resources resources = getResources();
        Intrinsics.checkNotNullExpressionValue(resources, "getResources(...)");
        if (ResourcesExtKt.isRtl(resources)) {
            if (StringExtKt.isRtlText(text)) {
                View textGradientView2 = fragmentSpeakBinding.headerSearchContainer.textGradientView;
                Intrinsics.checkNotNullExpressionValue(textGradientView2, "textGradientView");
                textGradientView2.setVisibility(str.length() > 0 ? 0 : 8);
                fragmentSpeakBinding.headerSearchContainer.searchTextView.setTextAlignment(5);
                return;
            }
            if (z) {
                fragmentSpeakBinding.headerSearchContainer.searchTextView.setTextAlignment(5);
                return;
            } else {
                fragmentSpeakBinding.headerSearchContainer.searchTextView.setTextAlignment(2);
                return;
            }
        }
        if (StringExtKt.isRtlText(text)) {
            if (z) {
                fragmentSpeakBinding.headerSearchContainer.searchTextView.setTextAlignment(5);
                return;
            } else {
                fragmentSpeakBinding.headerSearchContainer.searchTextView.setTextAlignment(2);
                return;
            }
        }
        View textGradientView3 = fragmentSpeakBinding.headerSearchContainer.textGradientView;
        Intrinsics.checkNotNullExpressionValue(textGradientView3, "textGradientView");
        textGradientView3.setVisibility(str.length() > 0 ? 0 : 8);
        fragmentSpeakBinding.headerSearchContainer.searchTextView.setTextAlignment(5);
    }

    @Override // com.lolaspeak.lolaspeak.modules.speak.fragment.SpeakFragmentInput
    public void displayLanguagesForStudyBuddy() {
        SpeakRouterInput speakRouterInput = this.router;
        if (speakRouterInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("router");
            speakRouterInput = null;
        }
        speakRouterInput.openLanguagesScreen(this.studyBuddyLanguagesLauncher);
    }

    @Override // com.lolaspeak.lolaspeak.modules.speak.fragment.SpeakFragmentInput
    public void displayStudyBuddy() {
        SpeakRouterInput speakRouterInput = this.router;
        if (speakRouterInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("router");
            speakRouterInput = null;
        }
        speakRouterInput.openStudyBuddy();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.lolaspeak.lolaspeak.modules.speak.fragment.SpeakFragmentInput
    public void displayLimitExceededMessage() {
        if (!getLifecycle().getState().isAtLeast(Lifecycle.State.RESUMED) || getActivity() == null) {
            return;
        }
        FragmentActivity requireActivity = requireActivity();
        Intrinsics.checkNotNullExpressionValue(requireActivity, "requireActivity(...)");
        InnerNotificationBanner.Builder duration = new InnerNotificationBanner.Builder(requireActivity, null, 2, 0 == true ? 1 : 0).type(InnerNotificationBanner.NotificationType.INFORMATION).duration(5000L);
        String string = getString(R.string.screen_speak_search_daily_limit_reached);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        duration.title(string).show();
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        SpeakInteractorInput speakInteractorInput = this.interactor;
        if (speakInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            speakInteractorInput = null;
        }
        speakInteractorInput.onResume();
    }

    @Override // com.lolaspeak.lolaspeak.modules.speak.fragment.SpeakFragmentInput
    public void displayPaywall(Source source) {
        Intrinsics.checkNotNullParameter(source, "source");
        SpeakRouterInput speakRouterInput = this.router;
        if (speakRouterInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("router");
            speakRouterInput = null;
        }
        speakRouterInput.openPaywall(source);
    }

    @Override // com.lolaspeak.lolaspeak.modules.speak.fragment.SpeakFragmentInput
    public void displayPhrasePack(int packId, boolean isAiContent) {
        SpeakRouterInput speakRouterInput = this.router;
        if (speakRouterInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("router");
            speakRouterInput = null;
        }
        speakRouterInput.openPhrasePack(packId, isAiContent);
    }

    @Override // com.lolaspeak.lolaspeak.modules.speak.fragment.SpeakFragmentInput
    public void displayAiContentTypeIcon(AiTabLayoutItemType aiTabLayoutItemType) {
        SpeakHeaderSearchContainerBinding speakHeaderSearchContainerBinding;
        ImageView imageView;
        Intrinsics.checkNotNullParameter(aiTabLayoutItemType, "aiTabLayoutItemType");
        FragmentSpeakBinding fragmentSpeakBinding = this.binding;
        if (fragmentSpeakBinding == null || (speakHeaderSearchContainerBinding = fragmentSpeakBinding.headerSearchContainer) == null || (imageView = speakHeaderSearchContainerBinding.searchTypeIcon) == null) {
            return;
        }
        imageView.setImageResource(aiTabLayoutItemType.getAiContentType().getActiveIcon());
    }

    @Override // com.lolaspeak.lolaspeak.modules.speak.fragment.SpeakFragmentInput
    public void displayWordsToLearn(int aiContentId) {
        SpeakRouterInput speakRouterInput = this.router;
        if (speakRouterInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("router");
            speakRouterInput = null;
        }
        speakRouterInput.openWordsToLearn(this.wordsToLearnResultLauncher, aiContentId);
    }

    @Override // com.lolaspeak.lolaspeak.modules.speak.fragment.SpeakFragmentInput
    public void displayWordsPractice(List<Integer> selectedWords) {
        Intrinsics.checkNotNullParameter(selectedWords, "selectedWords");
        SpeakRouterInput speakRouterInput = this.router;
        if (speakRouterInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("router");
            speakRouterInput = null;
        }
        speakRouterInput.openWordsPractice(selectedWords);
    }

    @Override // com.lolaspeak.lolaspeak.modules.speak.fragment.SpeakFragmentInput
    public void displayGenerateCustomPracticeTooltip() {
        FragmentSpeakBinding fragmentSpeakBinding;
        SpeakHeaderSearchContainerBinding speakHeaderSearchContainerBinding;
        if (getContext() == null || (fragmentSpeakBinding = this.binding) == null || (speakHeaderSearchContainerBinding = fragmentSpeakBinding.headerSearchContainer) == null) {
            return;
        }
        Context requireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(requireContext, "requireContext(...)");
        SpeakFragment speakFragment = this;
        GradientBorderView searchBorder = speakHeaderSearchContainerBinding.searchBorder;
        Intrinsics.checkNotNullExpressionValue(searchBorder, "searchBorder");
        ModalTextTooltip modalTextTooltip = new ModalTextTooltip(requireContext, speakFragment, searchBorder, BalloonAlign.BOTTOM, -2, ModalTextTooltip.HighlightShape.ROUND_RECT, ModalTextTooltip.AnchorActionType.CLICK, R.string.screen_speak_tooltip_generate_custom_practice);
        ImageView searchTypeIcon = speakHeaderSearchContainerBinding.searchTypeIcon;
        Intrinsics.checkNotNullExpressionValue(searchTypeIcon, "searchTypeIcon");
        TextView searchTextView = speakHeaderSearchContainerBinding.searchTextView;
        Intrinsics.checkNotNullExpressionValue(searchTextView, "searchTextView");
        ImageView clearTextButton = speakHeaderSearchContainerBinding.clearTextButton;
        Intrinsics.checkNotNullExpressionValue(clearTextButton, "clearTextButton");
        modalTextTooltip.setClickableViews(CollectionsKt.listOf((Object[]) new View[]{searchTypeIcon, searchTextView, clearTextButton})).show();
    }

    @Override // com.lolaspeak.lolaspeak.modules.speak.fragment.SpeakFragmentInput
    public void displayGrammarExercise(int aiContentId) {
        SpeakRouterInput speakRouterInput = this.router;
        if (speakRouterInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("router");
            speakRouterInput = null;
        }
        speakRouterInput.openGrammarExercise(this.grammarExerciseResultLauncher, aiContentId);
    }

    @Override // com.lolaspeak.lolaspeak.modules.speak.fragment.SpeakFragmentInput
    public void displayGrammarSpeaking(int aiContentId) {
        SpeakRouterInput speakRouterInput = this.router;
        if (speakRouterInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("router");
            speakRouterInput = null;
        }
        speakRouterInput.openGrammarSpeaking(aiContentId);
    }

    @Override // com.lolaspeak.lolaspeak.modules.speak.fragment.SpeakFragmentInput
    public void displaySearchHistory(String searchText, int selectedTab) {
        Intrinsics.checkNotNullParameter(searchText, "searchText");
        SpeakRouterInput speakRouterInput = this.router;
        if (speakRouterInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("router");
            speakRouterInput = null;
        }
        speakRouterInput.openSearchHistory(searchText, selectedTab);
    }

    @Override // com.lolaspeak.lolaspeak.modules.speak.fragment.SpeakFragmentInput
    public void displayGiftPurchaseScreen() {
        SpeakRouterInput speakRouterInput = this.router;
        if (speakRouterInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("router");
            speakRouterInput = null;
        }
        speakRouterInput.openGiftPurchaseScreen();
    }

    @Override // com.lolaspeak.lolaspeak.modules.main.components.BadgesAwareComponent
    public void showPaywallBadge(PaywallType currentPaywallType, boolean trialAvailable, long expirationMillis, int discount) {
        Intrinsics.checkNotNullParameter(currentPaywallType, "currentPaywallType");
        FragmentSpeakBinding fragmentSpeakBinding = this.binding;
        if (fragmentSpeakBinding != null) {
            fragmentSpeakBinding.paywallBadge.setVisibility(0);
            fragmentSpeakBinding.paywallBadge.setData(currentPaywallType, trialAvailable, expirationMillis, discount);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.main.components.BadgesAwareComponent
    public void updatePaywallBadgeTimer(String hours, String minutes, String seconds, boolean warning) {
        Intrinsics.checkNotNullParameter(hours, "hours");
        Intrinsics.checkNotNullParameter(minutes, "minutes");
        Intrinsics.checkNotNullParameter(seconds, "seconds");
        FragmentSpeakBinding fragmentSpeakBinding = this.binding;
        if (fragmentSpeakBinding != null) {
            fragmentSpeakBinding.paywallBadge.updateTimer(hours, minutes, seconds, warning);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.main.components.BadgesAwareComponent
    public void hidePaywallBadge() {
        FragmentSpeakBinding fragmentSpeakBinding = this.binding;
        if (fragmentSpeakBinding != null) {
            fragmentSpeakBinding.paywallBadge.setVisibility(8);
            PaywallBadge paywallBadge = fragmentSpeakBinding.paywallBadge;
            Intrinsics.checkNotNullExpressionValue(paywallBadge, "paywallBadge");
            PaywallBadge.setData$default(paywallBadge, PaywallType.NONE, false, 0L, 0, 14, null);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.main.components.BadgesAwareComponent
    public void showGiftBadge(String image, String text) {
        Intrinsics.checkNotNullParameter(image, "image");
        Intrinsics.checkNotNullParameter(text, "text");
        FragmentSpeakBinding fragmentSpeakBinding = this.binding;
        if (fragmentSpeakBinding != null) {
            fragmentSpeakBinding.giftBadge.setVisibility(0);
            fragmentSpeakBinding.giftBadge.setData(image, text);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.main.components.BadgesAwareComponent
    public void hideGiftBadge() {
        FragmentSpeakBinding fragmentSpeakBinding = this.binding;
        if (fragmentSpeakBinding != null) {
            fragmentSpeakBinding.giftBadge.setVisibility(8);
        }
    }

    private final void setContainerHeight(View container, int heightPx) {
        ViewGroup.LayoutParams layoutParams = container.getLayoutParams();
        if (layoutParams != null) {
            layoutParams.height = heightPx;
            container.setLayoutParams(layoutParams);
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
    }
}
