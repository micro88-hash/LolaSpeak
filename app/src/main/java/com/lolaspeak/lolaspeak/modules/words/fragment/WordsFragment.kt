package com.lolaspeak.lolaspeak.modules.words.fragment;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.util.DisplayMetrics;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.activity.result.ActivityResult;
import androidx.activity.result.ActivityResultCallback;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.core.graphics.Insets;
import androidx.core.view.OnApplyWindowInsetsListener;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentResultListener;
import androidx.recyclerview.widget.ConcatAdapter;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.LinearSmoothScroller;
import androidx.recyclerview.widget.RecyclerView;
import com.facebook.appevents.internal.ViewHierarchyConstants;
import com.google.android.material.progressindicator.CircularProgressIndicator;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.lolaspeak.lolaspeak.R;
import com.lolaspeak.lolaspeak.components.DailyWordsWidgetModal;
import com.lolaspeak.lolaspeak.components.EdgeToEdgeConstraintLayout;
import com.lolaspeak.lolaspeak.components.FiveStarRateModal;
import com.lolaspeak.lolaspeak.components.InnerNotificationBanner;
import com.lolaspeak.lolaspeak.components.ModalTextTooltip;
import com.lolaspeak.lolaspeak.components.RecyclerViewSpacerItemDecoration;
import com.lolaspeak.lolaspeak.components.ViewBindingAdapter;
import com.lolaspeak.lolaspeak.databinding.FragmentWordsBinding;
import com.lolaspeak.lolaspeak.databinding.WordsHeaderViewBinding;
import com.lolaspeak.lolaspeak.databinding.WordsStartPracticeUiContainerBinding;
import com.lolaspeak.lolaspeak.databinding.WordsUserCollectionsViewBinding;
import com.lolaspeak.lolaspeak.extensions.ContextExtKt;
import com.lolaspeak.lolaspeak.extensions.ViewExtKt;
import com.lolaspeak.lolaspeak.helpers.BackgroundFactory;
import com.lolaspeak.lolaspeak.helpers.CountDownTimerHelper;
import com.lolaspeak.lolaspeak.helpers.UIHelper;
import com.lolaspeak.lolaspeak.modules.achievement.model.AchievementItem;
import com.lolaspeak.lolaspeak.modules.dailywords.widget.DailyWordsWidget;
import com.lolaspeak.lolaspeak.modules.languagetest.activity.LanguageTestActivity;
import com.lolaspeak.lolaspeak.modules.leaderboardresult.model.LeaderboardResultData;
import com.lolaspeak.lolaspeak.modules.main.components.BadgesAwareComponent;
import com.lolaspeak.lolaspeak.modules.main.components.PaywallBadge;
import com.lolaspeak.lolaspeak.modules.paywall.model.PaywallType;
import com.lolaspeak.lolaspeak.modules.words.WordsConfigurator;
import com.lolaspeak.lolaspeak.modules.words.adapters.WordsAchievementAdapter;
import com.lolaspeak.lolaspeak.modules.words.adapters.WordsCategoryAdapter;
import com.lolaspeak.lolaspeak.modules.words.adapters.WordsPackAdapter;
import com.lolaspeak.lolaspeak.modules.words.components.WordsCountModal;
import com.lolaspeak.lolaspeak.modules.words.interactor.WordsInteractorInput;
import com.lolaspeak.lolaspeak.modules.words.model.WordsCategory;
import com.lolaspeak.lolaspeak.modules.words.model.WordsCollectionKind;
import com.lolaspeak.lolaspeak.modules.words.model.WordsCountItem;
import com.lolaspeak.lolaspeak.modules.words.model.WordsPack;
import com.lolaspeak.lolaspeak.modules.words.router.WordsRouterInput;
import com.lolaspeak.lolaspeak.modules.wordstolearn.activity.WordsToLearnActivity;
import com.lolaspeak.lolaspeak.networking.model.streak.StreakProgress;
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.Source;
import com.revenuecat.purchases.common.Constants;
import com.skydoves.balloon.BalloonAlign;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: WordsFragment.kt */
@Metadata(d1 = {"\u0000î\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000e\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J$\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020$2\b\u0010%\u001a\u0004\u0018\u00010&2\b\u0010'\u001a\u0004\u0018\u00010(H\u0016J\u001a\u0010)\u001a\u00020*2\u0006\u0010+\u001a\u00020\"2\b\u0010'\u001a\u0004\u0018\u00010(H\u0016J\b\u0010,\u001a\u00020*H\u0002J\u0016\u0010-\u001a\u00020*2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tJ\u0010\u0010.\u001a\u00020*2\u0006\u0010/\u001a\u00020\u001aH\u0016J\b\u00100\u001a\u00020*H\u0016J\u0018\u00101\u001a\u00020*2\u0006\u00102\u001a\u0002032\u0006\u00104\u001a\u00020\u001aH\u0016J\u0010\u00105\u001a\u00020*2\u0006\u00106\u001a\u000207H\u0016J\u0016\u00108\u001a\u00020*2\f\u00109\u001a\b\u0012\u0004\u0012\u0002030:H\u0016J\u0018\u0010;\u001a\u00020*2\u0006\u0010<\u001a\u00020=2\u0006\u0010>\u001a\u00020?H\u0002J\b\u0010@\u001a\u00020*H\u0016J\b\u0010A\u001a\u00020*H\u0016J\u0018\u0010B\u001a\u00020*2\u0006\u0010C\u001a\u00020?2\u0006\u0010D\u001a\u00020?H\u0017J\u0018\u0010E\u001a\u00020*2\u0006\u0010F\u001a\u00020?2\u0006\u0010G\u001a\u00020?H\u0017J\u0018\u0010H\u001a\u00020*2\u0006\u0010I\u001a\u00020\u001a2\u0006\u0010J\u001a\u00020KH\u0016J\u0016\u0010L\u001a\u00020*2\f\u0010M\u001a\b\u0012\u0004\u0012\u00020N0:H\u0016J\u0010\u0010O\u001a\u00020*2\u0006\u0010P\u001a\u00020QH\u0016J\u0016\u0010R\u001a\u00020*2\f\u0010S\u001a\b\u0012\u0004\u0012\u00020T0:H\u0016J\u0016\u0010U\u001a\u00020*2\f\u0010V\u001a\b\u0012\u0004\u0012\u00020W0:H\u0016J@\u0010X\u001a\u00020*2\u0006\u0010Y\u001a\u00020Z2\u0006\u0010[\u001a\u00020?2\u0006\u0010\\\u001a\u00020]2\u0006\u0010^\u001a\u00020]2\u0006\u0010_\u001a\u00020]2\u0006\u0010`\u001a\u00020]2\u0006\u0010a\u001a\u00020?H\u0016J\u0010\u0010b\u001a\u00020*2\u0006\u0010c\u001a\u00020\u001aH\u0016J.\u0010d\u001a\u00020*2\u0006\u0010Y\u001a\u00020Z2\f\u0010e\u001a\b\u0012\u0004\u0012\u00020?0:2\u0006\u0010`\u001a\u00020]2\u0006\u0010a\u001a\u00020?H\u0016J\b\u0010f\u001a\u00020*H\u0016J\b\u0010g\u001a\u00020*H\u0016J\u0010\u0010h\u001a\u00020*2\u0006\u0010/\u001a\u00020\u001aH\u0016J\u0010\u0010i\u001a\u00020*2\u0006\u0010j\u001a\u00020\u001aH\u0016J\b\u0010k\u001a\u00020*H\u0016J\b\u0010l\u001a\u00020*H\u0016J\u000e\u0010m\u001a\u00020*H\u0096@¢\u0006\u0002\u0010nJ\u000e\u0010o\u001a\u00020*H\u0096@¢\u0006\u0002\u0010nJ\u000e\u0010p\u001a\u00020*H\u0096@¢\u0006\u0002\u0010nJ\b\u0010q\u001a\u00020*H\u0016J\b\u0010r\u001a\u00020*H\u0016J\u0010\u0010s\u001a\u00020*2\u0006\u0010t\u001a\u00020uH\u0016J\b\u0010v\u001a\u00020*H\u0016J(\u0010w\u001a\u00020*2\u0006\u0010x\u001a\u00020y2\u0006\u0010z\u001a\u00020\u001a2\u0006\u0010{\u001a\u00020K2\u0006\u0010|\u001a\u00020?H\u0016J*\u0010}\u001a\u00020*2\u0006\u0010~\u001a\u00020]2\u0006\u0010\u007f\u001a\u00020]2\u0007\u0010\u0080\u0001\u001a\u00020]2\u0007\u0010\u0081\u0001\u001a\u00020\u001aH\u0016J\t\u0010\u0082\u0001\u001a\u00020*H\u0016J\u001b\u0010\u0083\u0001\u001a\u00020*2\u0007\u0010\u0084\u0001\u001a\u00020]2\u0007\u0010\u0085\u0001\u001a\u00020]H\u0016J\t\u0010\u0086\u0001\u001a\u00020*H\u0016R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\u0013\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0018X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u001aX\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\u001b\u001a\u0010\u0012\f\u0012\n \u001e*\u0004\u0018\u00010\u001d0\u001d0\u001cX\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\u001f\u001a\u0010\u0012\f\u0012\n \u001e*\u0004\u0018\u00010\u001d0\u001d0\u001cX\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010 \u001a\u0010\u0012\f\u0012\n \u001e*\u0004\u0018\u00010\u001d0\u001d0\u001cX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0087\u0001"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/words/fragment/WordsFragment;", "Landroidx/fragment/app/Fragment;", "Lcom/lolaspeak/lolaspeak/modules/words/fragment/WordsFragmentInput;", "Lcom/lolaspeak/lolaspeak/modules/main/components/BadgesAwareComponent;", "<init>", "()V", "interactor", "Lcom/lolaspeak/lolaspeak/modules/words/interactor/WordsInteractorInput;", "router", "Lcom/lolaspeak/lolaspeak/modules/words/router/WordsRouterInput;", "binding", "Lcom/lolaspeak/lolaspeak/databinding/FragmentWordsBinding;", "achievementAdapter", "Lcom/lolaspeak/lolaspeak/modules/words/adapters/WordsAchievementAdapter;", "userPacksAdapter", "Lcom/lolaspeak/lolaspeak/modules/words/adapters/WordsPackAdapter;", "wordsHeaderAdapter", "Lcom/lolaspeak/lolaspeak/components/ViewBindingAdapter;", "Lcom/lolaspeak/lolaspeak/databinding/WordsHeaderViewBinding;", "wordsUserCollectionsAdapter", "Lcom/lolaspeak/lolaspeak/databinding/WordsUserCollectionsViewBinding;", "wordsCategoryAdapter", "Lcom/lolaspeak/lolaspeak/modules/words/adapters/WordsCategoryAdapter;", "wordsTimer", "Lcom/lolaspeak/lolaspeak/helpers/CountDownTimerHelper;", "preloadingEnabled", "", "wordsToLearnResultLauncher", "Landroidx/activity/result/ActivityResultLauncher;", "Landroid/content/Intent;", "kotlin.jvm.PlatformType", "wordsPracticeResultLauncher", "languageTestResultLauncher", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onViewCreated", "", "view", "configureView", "configure", "displayLoaderState", "visible", "displayProfile", "displayAchievement", "achievement", "Lcom/lolaspeak/lolaspeak/modules/achievement/model/AchievementItem;", "isNew", "displayStreakDayCompleted", "streakProgress", "Lcom/lolaspeak/lolaspeak/networking/model/streak/StreakProgress;", "displayAchievements", "achievements", "", "smoothScrollToPosition", "recyclerView", "Landroidx/recyclerview/widget/RecyclerView;", "position", "", "onResume", "onDestroy", "displayLearnedCount", "totalCompleted", "totalTodayCompleted", "displayInProgressCount", "totalInProgress", "totalTodayInProgress", "displayStartButton", "practiceAvailable", "expiresInMillis", "", "displayWordsCountModal", "wordsCountItems", "Lcom/lolaspeak/lolaspeak/modules/words/model/WordsCountItem;", "displayPaywall", "source", "Lcom/lolaspeak/lolaspeak/services/analytics/mixpanel/model/Source;", "displayUserPacks", "userPacks", "Lcom/lolaspeak/lolaspeak/modules/words/model/WordsPack;", "displayWordsCategories", "categories", "Lcom/lolaspeak/lolaspeak/modules/words/model/WordsCategory;", "displayWordsList", "wordsCollectionKind", "Lcom/lolaspeak/lolaspeak/modules/words/model/WordsCollectionKind;", "packId", "packTitle", "", "packCover", "packEmoji", "difficulty", "wordsCount", "displayWordsToLearn", "useWordFromWidget", "displayWordsPractice", "selectedWords", "displayFiveStarRateModal", "displayFirstWordsFeedbackModal", "displayVocabularyTestInvitation", "displayLanguageTest", "startPracticeAfter", "displayDailyWordsWidgetModal", "displayWordsAddedNotification", "displayStartButtonTooltip", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "displayInProgressTooltips", "displayLearnedTooltip", "displayWordsCollectionList", "displayWordsCollectionAdd", "displayLeaderboardResult", "data", "Lcom/lolaspeak/lolaspeak/modules/leaderboardresult/model/LeaderboardResultData;", "displayGiftPurchaseScreen", "showPaywallBadge", "currentPaywallType", "Lcom/lolaspeak/lolaspeak/modules/paywall/model/PaywallType;", "trialAvailable", "expirationMillis", "discount", "updatePaywallBadgeTimer", "hours", "minutes", "seconds", "warning", "hidePaywallBadge", "showGiftBadge", "image", "text", "hideGiftBadge", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class WordsFragment extends Fragment implements WordsFragmentInput, BadgesAwareComponent {
    private WordsAchievementAdapter achievementAdapter;
    private FragmentWordsBinding binding;
    private WordsInteractorInput interactor;
    private final ActivityResultLauncher<Intent> languageTestResultLauncher;
    private boolean preloadingEnabled;
    private WordsRouterInput router;
    private WordsPackAdapter userPacksAdapter;
    private WordsCategoryAdapter wordsCategoryAdapter;
    private ViewBindingAdapter<WordsHeaderViewBinding> wordsHeaderAdapter;
    private final ActivityResultLauncher<Intent> wordsPracticeResultLauncher;
    private final CountDownTimerHelper wordsTimer = new CountDownTimerHelper();
    private final ActivityResultLauncher<Intent> wordsToLearnResultLauncher;
    private ViewBindingAdapter<WordsUserCollectionsViewBinding> wordsUserCollectionsAdapter;

    public WordsFragment() {
        ActivityResultLauncher<Intent> registerForActivityResult = registerForActivityResult(new ActivityResultContracts.StartActivityForResult(), new ActivityResultCallback() { // from class: com.lolaspeak.lolaspeak.modules.words.fragment.WordsFragment$$ExternalSyntheticLambda0
            @Override // androidx.activity.result.ActivityResultCallback
            public final void onActivityResult(Object obj) {
                WordsFragment.wordsToLearnResultLauncher$lambda$0(WordsFragment.this, (ActivityResult) obj);
            }
        });
        Intrinsics.checkNotNullExpressionValue(registerForActivityResult, "registerForActivityResult(...)");
        this.wordsToLearnResultLauncher = registerForActivityResult;
        ActivityResultLauncher<Intent> registerForActivityResult2 = registerForActivityResult(new ActivityResultContracts.StartActivityForResult(), new ActivityResultCallback() { // from class: com.lolaspeak.lolaspeak.modules.words.fragment.WordsFragment$$ExternalSyntheticLambda11
            @Override // androidx.activity.result.ActivityResultCallback
            public final void onActivityResult(Object obj) {
                WordsFragment.wordsPracticeResultLauncher$lambda$0(WordsFragment.this, (ActivityResult) obj);
            }
        });
        Intrinsics.checkNotNullExpressionValue(registerForActivityResult2, "registerForActivityResult(...)");
        this.wordsPracticeResultLauncher = registerForActivityResult2;
        ActivityResultLauncher<Intent> registerForActivityResult3 = registerForActivityResult(new ActivityResultContracts.StartActivityForResult(), new ActivityResultCallback() { // from class: com.lolaspeak.lolaspeak.modules.words.fragment.WordsFragment$$ExternalSyntheticLambda20
            @Override // androidx.activity.result.ActivityResultCallback
            public final void onActivityResult(Object obj) {
                WordsFragment.languageTestResultLauncher$lambda$0(WordsFragment.this, (ActivityResult) obj);
            }
        });
        Intrinsics.checkNotNullExpressionValue(registerForActivityResult3, "registerForActivityResult(...)");
        this.languageTestResultLauncher = registerForActivityResult3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void wordsToLearnResultLauncher$lambda$0(WordsFragment wordsFragment, ActivityResult activityResult) {
        if (activityResult.getResultCode() != -1 || activityResult.getData() == null) {
            return;
        }
        Intent data = activityResult.getData();
        Intrinsics.checkNotNull(data);
        boolean booleanExtra = data.getBooleanExtra(WordsToLearnActivity.PRACTICE_ALREADY_LEARNED_WORDS_EXTRA, false);
        Intent data2 = activityResult.getData();
        Intrinsics.checkNotNull(data2);
        int[] intArrayExtra = data2.getIntArrayExtra("WORDS_TO_LEARN_EXTRA");
        Intent data3 = activityResult.getData();
        Intrinsics.checkNotNull(data3);
        boolean booleanExtra2 = data3.getBooleanExtra(WordsToLearnActivity.LAUNCHED_FROM_WIDGET_EXTRA, false);
        WordsInteractorInput wordsInteractorInput = null;
        if (booleanExtra) {
            WordsInteractorInput wordsInteractorInput2 = wordsFragment.interactor;
            if (wordsInteractorInput2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("interactor");
            } else {
                wordsInteractorInput = wordsInteractorInput2;
            }
            wordsInteractorInput.requestAlreadyLearnedWordsPractice();
            return;
        }
        if (intArrayExtra != null) {
            if (intArrayExtra.length == 0) {
                return;
            }
            List<Integer> list = ArraysKt.toList(intArrayExtra);
            WordsInteractorInput wordsInteractorInput3 = wordsFragment.interactor;
            if (wordsInteractorInput3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("interactor");
            } else {
                wordsInteractorInput = wordsInteractorInput3;
            }
            wordsInteractorInput.requestSelectedWordsPractice(list, booleanExtra2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void wordsPracticeResultLauncher$lambda$0(WordsFragment wordsFragment, ActivityResult activityResult) {
        if (activityResult.getResultCode() != -1 || activityResult.getData() == null) {
            return;
        }
        Intent data = activityResult.getData();
        Intrinsics.checkNotNull(data);
        int[] intArrayExtra = data.getIntArrayExtra("WORDS_TO_LEARN_EXTRA");
        WordsInteractorInput wordsInteractorInput = null;
        List<Integer> list = intArrayExtra != null ? ArraysKt.toList(intArrayExtra) : null;
        WordsInteractorInput wordsInteractorInput2 = wordsFragment.interactor;
        if (wordsInteractorInput2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
        } else {
            wordsInteractorInput = wordsInteractorInput2;
        }
        wordsInteractorInput.requestFeedback(list);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void languageTestResultLauncher$lambda$0(WordsFragment wordsFragment, ActivityResult activityResult) {
        WordsInteractorInput wordsInteractorInput = null;
        if (activityResult.getResultCode() == -1 && activityResult.getData() != null) {
            Intent data = activityResult.getData();
            Intrinsics.checkNotNull(data);
            if (data.getBooleanExtra(LanguageTestActivity.START_PRACTICE_AFTER_EXTRA, false)) {
                WordsInteractorInput wordsInteractorInput2 = wordsFragment.interactor;
                if (wordsInteractorInput2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("interactor");
                    wordsInteractorInput2 = null;
                }
                wordsInteractorInput2.requestWordsToLearnAfterTest();
            }
        }
        WordsInteractorInput wordsInteractorInput3 = wordsFragment.interactor;
        if (wordsInteractorInput3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
        } else {
            wordsInteractorInput = wordsInteractorInput3;
        }
        wordsInteractorInput.closeVocabularyTestInvitation();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        FragmentWordsBinding inflate = FragmentWordsBinding.inflate(inflater, container, false);
        this.binding = inflate;
        Intrinsics.checkNotNull(inflate);
        FrameLayout root = inflate.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        return root;
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        WordsConfigurator.INSTANCE.configure(this);
        configureView();
    }

    private final void configureView() {
        final Context context = getContext();
        if (context == null) {
            return;
        }
        final FragmentWordsBinding fragmentWordsBinding = this.binding;
        if (fragmentWordsBinding != null) {
            ViewCompat.setOnApplyWindowInsetsListener(fragmentWordsBinding.getRoot(), new OnApplyWindowInsetsListener() { // from class: com.lolaspeak.lolaspeak.modules.words.fragment.WordsFragment$$ExternalSyntheticLambda22
                @Override // androidx.core.view.OnApplyWindowInsetsListener
                public final WindowInsetsCompat onApplyWindowInsets(View view, WindowInsetsCompat windowInsetsCompat) {
                    WindowInsetsCompat configureView$lambda$0$0;
                    configureView$lambda$0$0 = WordsFragment.configureView$lambda$0$0(context, fragmentWordsBinding, view, windowInsetsCompat);
                    return configureView$lambda$0$0;
                }
            });
            this.wordsHeaderAdapter = new ViewBindingAdapter<>(WordsFragment$configureView$1$2.INSTANCE, new Function1() { // from class: com.lolaspeak.lolaspeak.modules.words.fragment.WordsFragment$$ExternalSyntheticLambda23
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    Unit configureView$lambda$0$1;
                    configureView$lambda$0$1 = WordsFragment.configureView$lambda$0$1(context, this, (WordsHeaderViewBinding) obj);
                    return configureView$lambda$0$1;
                }
            });
            this.wordsUserCollectionsAdapter = new ViewBindingAdapter<>(WordsFragment$configureView$1$4.INSTANCE, new Function1() { // from class: com.lolaspeak.lolaspeak.modules.words.fragment.WordsFragment$$ExternalSyntheticLambda24
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    Unit configureView$lambda$0$2;
                    configureView$lambda$0$2 = WordsFragment.configureView$lambda$0$2(context, this, (WordsUserCollectionsViewBinding) obj);
                    return configureView$lambda$0$2;
                }
            });
            this.wordsCategoryAdapter = new WordsCategoryAdapter(new Function1() { // from class: com.lolaspeak.lolaspeak.modules.words.fragment.WordsFragment$$ExternalSyntheticLambda25
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    WordsInteractorInput wordsInteractorInput = WordsFragment.this.interactor;
                    if (wordsInteractorInput == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("interactor");
                        wordsInteractorInput = null;
                    }
                    wordsInteractorInput.requestWordsBuiltInPack((WordsPack) obj);
                    return Unit.INSTANCE;
                }
            });
            fragmentWordsBinding.wordsRecyclerView.setItemAnimator(null);
            fragmentWordsBinding.wordsRecyclerView.setLayoutManager(new LinearLayoutManager(context, this) { // from class: com.lolaspeak.lolaspeak.modules.words.fragment.WordsFragment$configureView$1$7
                final /* synthetic */ Context $context;
                private Long firstLayoutTime;
                final /* synthetic */ WordsFragment this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(context);
                    this.$context = context;
                    this.this$0 = this;
                }

                @Override // androidx.recyclerview.widget.LinearLayoutManager
                protected void calculateExtraLayoutSpace(RecyclerView.State state, int[] extraLayoutSpace) {
                    boolean z;
                    Intrinsics.checkNotNullParameter(state, "state");
                    Intrinsics.checkNotNullParameter(extraLayoutSpace, "extraLayoutSpace");
                    z = this.this$0.preloadingEnabled;
                    if (z && this.firstLayoutTime == null) {
                        this.firstLayoutTime = Long.valueOf(System.currentTimeMillis());
                        extraLayoutSpace[0] = 0;
                        extraLayoutSpace[1] = ContextExtKt.getFullScreenSize(this.$context).getHeight() * 4;
                        return;
                    }
                    super.calculateExtraLayoutSpace(state, extraLayoutSpace);
                }
            });
            fragmentWordsBinding.wordsRecyclerView.setAdapter(new ConcatAdapter((RecyclerView.Adapter<? extends RecyclerView.ViewHolder>[]) new RecyclerView.Adapter[]{this.wordsHeaderAdapter, this.wordsUserCollectionsAdapter, this.wordsCategoryAdapter}));
            fragmentWordsBinding.startVocabularyTestButton.setBackground(BackgroundFactory.primaryButton$default(BackgroundFactory.INSTANCE, context, 0.0f, 0.0f, 6, null));
            fragmentWordsBinding.startVocabularyTestButton.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.words.fragment.WordsFragment$$ExternalSyntheticLambda26
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    WordsFragment.configureView$lambda$0$4(WordsFragment.this, view);
                }
            });
        }
        WordsFragment wordsFragment = this;
        getChildFragmentManager().setFragmentResultListener(WordsCountModal.WORDS_COUNT_RESULT_KEY, wordsFragment, new FragmentResultListener() { // from class: com.lolaspeak.lolaspeak.modules.words.fragment.WordsFragment$$ExternalSyntheticLambda27
            @Override // androidx.fragment.app.FragmentResultListener
            public final void onFragmentResult(String str, Bundle bundle) {
                WordsFragment.configureView$lambda$1(WordsFragment.this, str, bundle);
            }
        });
        getChildFragmentManager().setFragmentResultListener(FiveStarRateModal.FIVE_STAR_RATE_MODAL_RESULT_KEY, wordsFragment, new FragmentResultListener() { // from class: com.lolaspeak.lolaspeak.modules.words.fragment.WordsFragment$$ExternalSyntheticLambda1
            @Override // androidx.fragment.app.FragmentResultListener
            public final void onFragmentResult(String str, Bundle bundle) {
                WordsFragment.configureView$lambda$2(WordsFragment.this, str, bundle);
            }
        });
        getChildFragmentManager().setFragmentResultListener(FiveStarRateModal.FIVE_STAR_RATE_MODAL_SKIP_KEY, wordsFragment, new FragmentResultListener() { // from class: com.lolaspeak.lolaspeak.modules.words.fragment.WordsFragment$$ExternalSyntheticLambda2
            @Override // androidx.fragment.app.FragmentResultListener
            public final void onFragmentResult(String str, Bundle bundle) {
                WordsFragment.configureView$lambda$3(WordsFragment.this, str, bundle);
            }
        });
        getChildFragmentManager().setFragmentResultListener(DailyWordsWidgetModal.DAILY_WORDS_WIDGET_MODAL_REQUEST_KEY, wordsFragment, new FragmentResultListener() { // from class: com.lolaspeak.lolaspeak.modules.words.fragment.WordsFragment$$ExternalSyntheticLambda3
            @Override // androidx.fragment.app.FragmentResultListener
            public final void onFragmentResult(String str, Bundle bundle) {
                WordsFragment.configureView$lambda$4(WordsFragment.this, str, bundle);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final WindowInsetsCompat configureView$lambda$0$0(Context context, FragmentWordsBinding fragmentWordsBinding, View view, WindowInsetsCompat insets) {
        Intrinsics.checkNotNullParameter(view, "<unused var>");
        Intrinsics.checkNotNullParameter(insets, "insets");
        Insets insets2 = insets.getInsets(WindowInsetsCompat.Type.systemBars() | WindowInsetsCompat.Type.displayCutout());
        Intrinsics.checkNotNullExpressionValue(insets2, "getInsets(...)");
        int dip2px = UIHelper.dip2px(context, 60.0f);
        RecyclerView wordsRecyclerView = fragmentWordsBinding.wordsRecyclerView;
        Intrinsics.checkNotNullExpressionValue(wordsRecyclerView, "wordsRecyclerView");
        RecyclerView recyclerView = wordsRecyclerView;
        recyclerView.setPadding(recyclerView.getPaddingLeft(), recyclerView.getPaddingTop(), recyclerView.getPaddingRight(), insets2.bottom + dip2px);
        return insets;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit configureView$lambda$0$1(Context context, final WordsFragment wordsFragment, WordsHeaderViewBinding ViewBindingAdapter) {
        Intrinsics.checkNotNullParameter(ViewBindingAdapter, "$this$ViewBindingAdapter");
        ViewBindingAdapter.paywallBadge.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.words.fragment.WordsFragment$$ExternalSyntheticLambda4
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ViewExtKt.performHapticFeedback(view);
                if (wordsFragment.interactor == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("interactor");
                }
                wordsFragment.interactor.requestPaywallFromBadge();
            }
        });
        ViewBindingAdapter.giftBadge.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.words.fragment.WordsFragment$$ExternalSyntheticLambda5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ViewExtKt.performHapticFeedback(view);
                if (wordsFragment.interactor == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("interactor");
                }
                wordsFragment.interactor.requestGiftPurchaseScreen();
            }
        });
        ViewBindingAdapter.profileButton.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.words.fragment.WordsFragment$$ExternalSyntheticLambda6
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ViewExtKt.performHapticFeedback(view);
                if (wordsFragment.interactor == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("interactor");
                }
                wordsFragment.interactor.requestProfile();
            }
        });
        ViewBindingAdapter.achievementRecyclerView.setLayoutManager(new LinearLayoutManager(context, 0, false));
        wordsFragment.achievementAdapter = new WordsAchievementAdapter(new Function1() { // from class: com.lolaspeak.lolaspeak.modules.words.fragment.WordsFragment$$ExternalSyntheticLambda7
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                if (wordsFragment.interactor == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("interactor");
                }
                wordsFragment.interactor.openAchievement((AchievementItem) obj);
                return Unit.INSTANCE;
            }
        });
        ViewBindingAdapter.achievementRecyclerView.setAdapter(wordsFragment.achievementAdapter);
        ViewBindingAdapter.wordsStartPracticeUiContainer.learnedButton.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.words.fragment.WordsFragment$$ExternalSyntheticLambda8
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ViewExtKt.performHapticFeedback(view);
                if (wordsFragment.interactor == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("interactor");
                }
                wordsFragment.interactor.requestLearnedWordsList();
            }
        });
        ViewBindingAdapter.wordsStartPracticeUiContainer.inProgressButton.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.words.fragment.WordsFragment$$ExternalSyntheticLambda9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ViewExtKt.performHapticFeedback(view);
                WordsInteractorInput wordsInteractorInput = wordsFragment.interactor;
                if (wordsInteractorInput == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("interactor");
                    wordsInteractorInput = null;
                }
                wordsInteractorInput.requestInProgressWordsList();
            }
        });
        ViewBindingAdapter.wordsStartPracticeUiContainer.wordsCountButton.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.words.fragment.WordsFragment$$ExternalSyntheticLambda10
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ViewExtKt.performHapticFeedback(view);
                WordsInteractorInput wordsInteractorInput = wordsFragment.interactor;
                if (wordsInteractorInput == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("interactor");
                    wordsInteractorInput = null;
                }
                wordsInteractorInput.requestWordsCountModal();
            }
        });
        ViewBindingAdapter.wordsStartPracticeUiContainer.startButton.setBackground(BackgroundFactory.primaryButton$default(BackgroundFactory.INSTANCE, context, 0.0f, 0.0f, 6, null));
        ViewBindingAdapter.wordsStartPracticeUiContainer.wordsCountButton.setBackground(BackgroundFactory.secondaryButton$default(BackgroundFactory.INSTANCE, context, 0.0f, 0.0f, 6, null));
        ViewBindingAdapter.wordsStartPracticeUiContainer.learnedButton.setBackground(BackgroundFactory.secondaryButton$default(BackgroundFactory.INSTANCE, context, 0.0f, 0.0f, 6, null));
        ViewBindingAdapter.wordsStartPracticeUiContainer.inProgressButton.setBackground(BackgroundFactory.secondaryButton$default(BackgroundFactory.INSTANCE, context, 0.0f, 0.0f, 6, null));
        ViewBindingAdapter.wordsStartPracticeUiContainer.startButton.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.words.fragment.WordsFragment$$ExternalSyntheticLambda12
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ViewExtKt.performHapticFeedback(view);
                WordsInteractorInput wordsInteractorInput = wordsFragment.interactor;
                if (wordsInteractorInput == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("interactor");
                    wordsInteractorInput = null;
                }
                wordsInteractorInput.requestWordsToLearn();
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit configureView$lambda$0$2(Context context, final WordsFragment wordsFragment, final WordsUserCollectionsViewBinding ViewBindingAdapter) {
        Intrinsics.checkNotNullParameter(ViewBindingAdapter, "$this$ViewBindingAdapter");
        ViewBindingAdapter.seeAllButton.setBackground(BackgroundFactory.INSTANCE.secondaryButton(context, 16.0f, 1.0f));
        ViewBindingAdapter.seeAllButton.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.words.fragment.WordsFragment$$ExternalSyntheticLambda14
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ViewExtKt.performHapticFeedback(view);
                WordsInteractorInput wordsInteractorInput = wordsFragment.interactor;
                if (wordsInteractorInput == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("interactor");
                    wordsInteractorInput = null;
                }
                wordsInteractorInput.requestWordsCollectionList();
            }
        });
        ViewBindingAdapter.addCollectionButtonSmall.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.words.fragment.WordsFragment$$ExternalSyntheticLambda15
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ViewExtKt.performHapticFeedback(view);
                WordsInteractorInput wordsInteractorInput = wordsFragment.interactor;
                if (wordsInteractorInput == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("interactor");
                    wordsInteractorInput = null;
                }
                wordsInteractorInput.requestWordsCollectionAdd();
            }
        });
        ViewBindingAdapter.addCollectionButtonBig.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.words.fragment.WordsFragment$$ExternalSyntheticLambda16
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ViewExtKt.performHapticFeedback(view);
                WordsInteractorInput wordsInteractorInput = wordsFragment.interactor;
                if (wordsInteractorInput == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("interactor");
                    wordsInteractorInput = null;
                }
                wordsInteractorInput.requestWordsCollectionAdd();
            }
        });
        ViewBindingAdapter.userPacksRecyclerView.setItemAnimator(null);
        ViewBindingAdapter.userPacksRecyclerView.setLayoutManager(new LinearLayoutManager(context, 0, false));
        ViewBindingAdapter.userPacksRecyclerView.addItemDecoration(new RecyclerViewSpacerItemDecoration(0, UIHelper.dip2px(context, 12.0f), false, 5, null));
        wordsFragment.userPacksAdapter = new WordsPackAdapter(new Function1() { // from class: com.lolaspeak.lolaspeak.modules.words.fragment.WordsFragment$$ExternalSyntheticLambda17
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                RecyclerView userPacksRecyclerView = ViewBindingAdapter.userPacksRecyclerView;
                Intrinsics.checkNotNullExpressionValue(userPacksRecyclerView, "userPacksRecyclerView");
                ViewExtKt.performHapticFeedback(userPacksRecyclerView);
                WordsInteractorInput wordsInteractorInput = wordsFragment.interactor;
                if (wordsInteractorInput == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("interactor");
                    wordsInteractorInput = null;
                }
                wordsInteractorInput.requestWordsUserPack((WordsPack) obj);
                return Unit.INSTANCE;
            }
        });
        ViewBindingAdapter.userPacksRecyclerView.setAdapter(wordsFragment.userPacksAdapter);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void configureView$lambda$0$4(WordsFragment wordsFragment, View view) {
        Intrinsics.checkNotNull(view);
        ViewExtKt.performHapticFeedback(view);
        WordsInteractorInput wordsInteractorInput = wordsFragment.interactor;
        if (wordsInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            wordsInteractorInput = null;
        }
        wordsInteractorInput.requestVocabularyTest(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void configureView$lambda$1(WordsFragment wordsFragment, String str, Bundle bundle) {
        Intrinsics.checkNotNullParameter(str, "<unused var>");
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        WordsCountItem wordsCountItem = (WordsCountItem) bundle.getParcelable(WordsCountModal.SELECTED_WORDS_COUNT_ITEM_PARAM);
        if (wordsCountItem == null) {
            wordsCountItem = new WordsCountItem(2, true, true);
        }
        WordsInteractorInput wordsInteractorInput = wordsFragment.interactor;
        if (wordsInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            wordsInteractorInput = null;
        }
        wordsInteractorInput.requestWordsCount(wordsCountItem);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void configureView$lambda$2(WordsFragment wordsFragment, String str, Bundle bundle) {
        Intrinsics.checkNotNullParameter(str, "<unused var>");
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        int i = bundle.getInt(FiveStarRateModal.RATE_RESULT_PARAM, 1);
        WordsInteractorInput wordsInteractorInput = wordsFragment.interactor;
        if (wordsInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            wordsInteractorInput = null;
        }
        wordsInteractorInput.sendFiveStarRateResult(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void configureView$lambda$3(WordsFragment wordsFragment, String str, Bundle bundle) {
        Intrinsics.checkNotNullParameter(str, "<unused var>");
        Intrinsics.checkNotNullParameter(bundle, "<unused var>");
        WordsInteractorInput wordsInteractorInput = wordsFragment.interactor;
        if (wordsInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            wordsInteractorInput = null;
        }
        wordsInteractorInput.sendFiveStarRateSkip();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void configureView$lambda$4(WordsFragment wordsFragment, String str, Bundle bundle) {
        Intrinsics.checkNotNullParameter(str, "<unused var>");
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        boolean z = bundle.getBoolean(DailyWordsWidgetModal.DAILY_WORDS_WIDGET_MODAL_RESULT_PARAM, false);
        WordsInteractorInput wordsInteractorInput = wordsFragment.interactor;
        WordsInteractorInput wordsInteractorInput2 = null;
        if (wordsInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            wordsInteractorInput = null;
        }
        wordsInteractorInput.trackDailyWordsWidgetModalResult(z);
        WordsInteractorInput wordsInteractorInput3 = wordsFragment.interactor;
        if (wordsInteractorInput3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
        } else {
            wordsInteractorInput2 = wordsInteractorInput3;
        }
        wordsInteractorInput2.showFeedback();
    }

    public final void configure(WordsInteractorInput interactor, WordsRouterInput router) {
        Intrinsics.checkNotNullParameter(interactor, "interactor");
        Intrinsics.checkNotNullParameter(router, "router");
        this.interactor = interactor;
        this.router = router;
    }

    @Override // com.lolaspeak.lolaspeak.modules.words.fragment.WordsFragmentInput
    public void displayLoaderState(boolean visible) {
        CircularProgressIndicator circularProgressIndicator;
        EdgeToEdgeConstraintLayout edgeToEdgeConstraintLayout;
        FragmentWordsBinding fragmentWordsBinding = this.binding;
        if (fragmentWordsBinding != null && (edgeToEdgeConstraintLayout = fragmentWordsBinding.loader) != null) {
            edgeToEdgeConstraintLayout.setVisibility(visible ? 0 : 8);
        }
        FragmentWordsBinding fragmentWordsBinding2 = this.binding;
        if (fragmentWordsBinding2 == null || (circularProgressIndicator = fragmentWordsBinding2.loaderProgress) == null) {
            return;
        }
        circularProgressIndicator.setIndeterminate(visible);
    }

    @Override // com.lolaspeak.lolaspeak.modules.words.fragment.WordsFragmentInput
    public void displayProfile() {
        WordsRouterInput wordsRouterInput = this.router;
        if (wordsRouterInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("router");
            wordsRouterInput = null;
        }
        wordsRouterInput.openProfile();
    }

    @Override // com.lolaspeak.lolaspeak.modules.words.fragment.WordsFragmentInput
    public void displayAchievement(AchievementItem achievement, boolean isNew) {
        Intrinsics.checkNotNullParameter(achievement, "achievement");
        WordsRouterInput wordsRouterInput = this.router;
        if (wordsRouterInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("router");
            wordsRouterInput = null;
        }
        wordsRouterInput.openAchievement(achievement, isNew);
    }

    @Override // com.lolaspeak.lolaspeak.modules.words.fragment.WordsFragmentInput
    public void displayStreakDayCompleted(StreakProgress streakProgress) {
        Intrinsics.checkNotNullParameter(streakProgress, "streakProgress");
        WordsRouterInput wordsRouterInput = this.router;
        if (wordsRouterInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("router");
            wordsRouterInput = null;
        }
        wordsRouterInput.openStreakDayCompleted(streakProgress);
    }

    @Override // com.lolaspeak.lolaspeak.modules.words.fragment.WordsFragmentInput
    public void displayAchievements(List<AchievementItem> achievements) {
        WordsHeaderViewBinding binding;
        WordsAchievementAdapter wordsAchievementAdapter;
        Intrinsics.checkNotNullParameter(achievements, "achievements");
        WordsAchievementAdapter wordsAchievementAdapter2 = this.achievementAdapter;
        if (wordsAchievementAdapter2 != null) {
            wordsAchievementAdapter2.submitList(achievements);
        }
        ViewBindingAdapter<WordsHeaderViewBinding> viewBindingAdapter = this.wordsHeaderAdapter;
        if (viewBindingAdapter == null || (binding = viewBindingAdapter.getBinding()) == null || (wordsAchievementAdapter = this.achievementAdapter) == null) {
            return;
        }
        int inProgressItemPosition = wordsAchievementAdapter.getInProgressItemPosition();
        RecyclerView achievementRecyclerView = binding.achievementRecyclerView;
        Intrinsics.checkNotNullExpressionValue(achievementRecyclerView, "achievementRecyclerView");
        smoothScrollToPosition(achievementRecyclerView, inProgressItemPosition);
    }

    private final void smoothScrollToPosition(final RecyclerView recyclerView, final int position) {
        if (getContext() == null) {
            return;
        }
        final Context context = getContext();
        final LinearSmoothScroller linearSmoothScroller = new LinearSmoothScroller(context) { // from class: com.lolaspeak.lolaspeak.modules.words.fragment.WordsFragment$smoothScrollToPosition$smoothScroller$1
            @Override // androidx.recyclerview.widget.LinearSmoothScroller
            protected int getHorizontalSnapPreference() {
                return -1;
            }

            @Override // androidx.recyclerview.widget.LinearSmoothScroller
            protected float calculateSpeedPerPixel(DisplayMetrics displayMetrics) {
                Intrinsics.checkNotNullParameter(displayMetrics, "displayMetrics");
                return 100.0f / displayMetrics.densityDpi;
            }
        };
        recyclerView.postDelayed(new Runnable() { // from class: com.lolaspeak.lolaspeak.modules.words.fragment.WordsFragment$$ExternalSyntheticLambda13
            @Override // java.lang.Runnable
            public final void run() {
                WordsFragment.smoothScrollToPosition$lambda$0(RecyclerView.SmoothScroller.this, position, recyclerView);
            }
        }, 300L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void smoothScrollToPosition$lambda$0(RecyclerView.SmoothScroller smoothScroller, int i, RecyclerView recyclerView) {
        smoothScroller.setTargetPosition(i);
        RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
        LinearLayoutManager linearLayoutManager = layoutManager instanceof LinearLayoutManager ? (LinearLayoutManager) layoutManager : null;
        if (linearLayoutManager != null) {
            linearLayoutManager.startSmoothScroll(smoothScroller);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        WordsInteractorInput wordsInteractorInput = null;
        if (getContext() != null) {
            WordsInteractorInput wordsInteractorInput2 = this.interactor;
            if (wordsInteractorInput2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("interactor");
                wordsInteractorInput2 = null;
            }
            DailyWordsWidget.Companion companion = DailyWordsWidget.INSTANCE;
            Context requireContext = requireContext();
            Intrinsics.checkNotNullExpressionValue(requireContext, "requireContext(...)");
            wordsInteractorInput2.setCanShowWidgetPicker(companion.canShowWidgetPicker(requireContext));
        }
        WordsInteractorInput wordsInteractorInput3 = this.interactor;
        if (wordsInteractorInput3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
        } else {
            wordsInteractorInput = wordsInteractorInput3;
        }
        wordsInteractorInput.onResume();
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        this.wordsTimer.stop();
    }

    @Override // com.lolaspeak.lolaspeak.modules.words.fragment.WordsFragmentInput
    public void displayLearnedCount(int totalCompleted, int totalTodayCompleted) {
        WordsHeaderViewBinding binding;
        ViewBindingAdapter<WordsHeaderViewBinding> viewBindingAdapter = this.wordsHeaderAdapter;
        if (viewBindingAdapter == null || (binding = viewBindingAdapter.getBinding()) == null) {
            return;
        }
        binding.wordsStartPracticeUiContainer.learnedTextView.setText(String.valueOf(totalCompleted));
        binding.wordsStartPracticeUiContainer.learnedTodayTextView.setText("+" + totalTodayCompleted);
    }

    @Override // com.lolaspeak.lolaspeak.modules.words.fragment.WordsFragmentInput
    public void displayInProgressCount(int totalInProgress, int totalTodayInProgress) {
        WordsHeaderViewBinding binding;
        ViewBindingAdapter<WordsHeaderViewBinding> viewBindingAdapter = this.wordsHeaderAdapter;
        if (viewBindingAdapter == null || (binding = viewBindingAdapter.getBinding()) == null) {
            return;
        }
        binding.wordsStartPracticeUiContainer.inProgressTextView.setText(String.valueOf(totalInProgress));
        binding.wordsStartPracticeUiContainer.inProgressTodayTextView.setText("+" + totalTodayInProgress);
    }

    @Override // com.lolaspeak.lolaspeak.modules.words.fragment.WordsFragmentInput
    public void displayStartButton(boolean practiceAvailable, long expiresInMillis) {
        final WordsHeaderViewBinding binding;
        ViewBindingAdapter<WordsHeaderViewBinding> viewBindingAdapter = this.wordsHeaderAdapter;
        if (viewBindingAdapter == null || (binding = viewBindingAdapter.getBinding()) == null) {
            return;
        }
        if (practiceAvailable) {
            binding.wordsStartPracticeUiContainer.startButtonLockIcon.setVisibility(8);
            binding.wordsStartPracticeUiContainer.startButtonText.setText(R.string.personalizing_button_start);
            binding.wordsStartPracticeUiContainer.wordsTimerTextView.setVisibility(8);
            this.wordsTimer.stop();
            return;
        }
        binding.wordsStartPracticeUiContainer.startButtonLockIcon.setVisibility(0);
        binding.wordsStartPracticeUiContainer.startButtonText.setText(R.string.screen_journey_unlock);
        binding.wordsStartPracticeUiContainer.wordsTimerTextView.setVisibility(0);
        this.wordsTimer.setOnFinishListener(new Function0() { // from class: com.lolaspeak.lolaspeak.modules.words.fragment.WordsFragment$$ExternalSyntheticLambda18
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Unit displayStartButton$lambda$0$0;
                displayStartButton$lambda$0$0 = WordsFragment.displayStartButton$lambda$0$0(WordsFragment.this);
                return displayStartButton$lambda$0$0;
            }
        });
        this.wordsTimer.setOnTickListener(new Function4() { // from class: com.lolaspeak.lolaspeak.modules.words.fragment.WordsFragment$$ExternalSyntheticLambda19
            @Override // kotlin.jvm.functions.Function4
            public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                Unit displayStartButton$lambda$0$1;
                displayStartButton$lambda$0$1 = WordsFragment.displayStartButton$lambda$0$1(WordsFragment.this, binding, (String) obj, (String) obj2, (String) obj3, ((Boolean) obj4).booleanValue());
                return displayStartButton$lambda$0$1;
            }
        });
        this.wordsTimer.start(expiresInMillis, 0L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit displayStartButton$lambda$0$0(WordsFragment wordsFragment) {
        WordsInteractorInput wordsInteractorInput = wordsFragment.interactor;
        if (wordsInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            wordsInteractorInput = null;
        }
        wordsInteractorInput.wordsTimerFinished();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit displayStartButton$lambda$0$1(WordsFragment wordsFragment, WordsHeaderViewBinding wordsHeaderViewBinding, String hours, String minutes, String seconds, boolean z) {
        String str;
        Intrinsics.checkNotNullParameter(hours, "hours");
        Intrinsics.checkNotNullParameter(minutes, "minutes");
        Intrinsics.checkNotNullParameter(seconds, "seconds");
        String str2 = hours + Constants.SUBS_ID_BASE_PLAN_ID_SEPARATOR + minutes + Constants.SUBS_ID_BASE_PLAN_ID_SEPARATOR + seconds;
        if (wordsFragment.getContext() != null) {
            str = wordsFragment.getString(R.string.screen_words_widget_my_words_timer_label, str2);
        } else {
            str = "";
        }
        Intrinsics.checkNotNull(str);
        wordsHeaderViewBinding.wordsStartPracticeUiContainer.wordsTimerTextView.setText(str);
        return Unit.INSTANCE;
    }

    @Override // com.lolaspeak.lolaspeak.modules.words.fragment.WordsFragmentInput
    public void displayWordsCountModal(List<WordsCountItem> wordsCountItems) {
        Intrinsics.checkNotNullParameter(wordsCountItems, "wordsCountItems");
        WordsCountModal.INSTANCE.newInstance(wordsCountItems).show(getChildFragmentManager(), WordsCountModal.TAG);
    }

    @Override // com.lolaspeak.lolaspeak.modules.words.fragment.WordsFragmentInput
    public void displayPaywall(Source source) {
        Intrinsics.checkNotNullParameter(source, "source");
        WordsRouterInput wordsRouterInput = this.router;
        if (wordsRouterInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("router");
            wordsRouterInput = null;
        }
        wordsRouterInput.openPaywall(source);
    }

    @Override // com.lolaspeak.lolaspeak.modules.words.fragment.WordsFragmentInput
    public void displayUserPacks(List<WordsPack> userPacks) {
        WordsUserCollectionsViewBinding binding;
        Intrinsics.checkNotNullParameter(userPacks, "userPacks");
        ViewBindingAdapter<WordsUserCollectionsViewBinding> viewBindingAdapter = this.wordsUserCollectionsAdapter;
        if (viewBindingAdapter != null && (binding = viewBindingAdapter.getBinding()) != null) {
            if (userPacks.size() > 1) {
                binding.seeAllButton.setVisibility(0);
                binding.addCollectionButtonSmall.setVisibility(0);
                binding.addCollectionButtonBig.setVisibility(8);
            } else {
                binding.seeAllButton.setVisibility(8);
                binding.addCollectionButtonSmall.setVisibility(8);
                binding.addCollectionButtonBig.setVisibility(0);
            }
        }
        WordsPackAdapter wordsPackAdapter = this.userPacksAdapter;
        if (wordsPackAdapter != null) {
            wordsPackAdapter.submitList(userPacks);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.words.fragment.WordsFragmentInput
    public void displayWordsCategories(List<WordsCategory> categories) {
        Intrinsics.checkNotNullParameter(categories, "categories");
        WordsCategoryAdapter wordsCategoryAdapter = this.wordsCategoryAdapter;
        if (wordsCategoryAdapter != null) {
            wordsCategoryAdapter.submitList(categories);
        }
        this.preloadingEnabled = true;
    }

    @Override // com.lolaspeak.lolaspeak.modules.words.fragment.WordsFragmentInput
    public void displayWordsList(WordsCollectionKind wordsCollectionKind, int packId, String packTitle, String packCover, String packEmoji, String difficulty, int wordsCount) {
        Intrinsics.checkNotNullParameter(wordsCollectionKind, "wordsCollectionKind");
        Intrinsics.checkNotNullParameter(packTitle, "packTitle");
        Intrinsics.checkNotNullParameter(packCover, "packCover");
        Intrinsics.checkNotNullParameter(packEmoji, "packEmoji");
        Intrinsics.checkNotNullParameter(difficulty, "difficulty");
        WordsRouterInput wordsRouterInput = this.router;
        if (wordsRouterInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("router");
            wordsRouterInput = null;
        }
        wordsRouterInput.openWordsList(wordsCollectionKind, packId, packTitle, packCover, packEmoji, difficulty, wordsCount);
    }

    @Override // com.lolaspeak.lolaspeak.modules.words.fragment.WordsFragmentInput
    public void displayWordsToLearn(boolean useWordFromWidget) {
        WordsRouterInput wordsRouterInput = this.router;
        if (wordsRouterInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("router");
            wordsRouterInput = null;
        }
        wordsRouterInput.openWordsToLearn(this.wordsToLearnResultLauncher, useWordFromWidget);
    }

    @Override // com.lolaspeak.lolaspeak.modules.words.fragment.WordsFragmentInput
    public void displayWordsPractice(WordsCollectionKind wordsCollectionKind, List<Integer> selectedWords, String difficulty, int wordsCount) {
        Intrinsics.checkNotNullParameter(wordsCollectionKind, "wordsCollectionKind");
        Intrinsics.checkNotNullParameter(selectedWords, "selectedWords");
        Intrinsics.checkNotNullParameter(difficulty, "difficulty");
        WordsRouterInput wordsRouterInput = this.router;
        if (wordsRouterInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("router");
            wordsRouterInput = null;
        }
        wordsRouterInput.openWordsPractice(this.wordsPracticeResultLauncher, wordsCollectionKind, selectedWords, difficulty, wordsCount);
    }

    @Override // com.lolaspeak.lolaspeak.modules.words.fragment.WordsFragmentInput
    public void displayFiveStarRateModal() {
        WordsRouterInput wordsRouterInput = this.router;
        if (wordsRouterInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("router");
            wordsRouterInput = null;
        }
        wordsRouterInput.openFiveStarRateModal();
    }

    @Override // com.lolaspeak.lolaspeak.modules.words.fragment.WordsFragmentInput
    public void displayFirstWordsFeedbackModal() {
        WordsRouterInput wordsRouterInput = this.router;
        if (wordsRouterInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("router");
            wordsRouterInput = null;
        }
        wordsRouterInput.openFirstWordsFeedbackModal();
    }

    @Override // com.lolaspeak.lolaspeak.modules.words.fragment.WordsFragmentInput
    public void displayVocabularyTestInvitation(boolean visible) {
        EdgeToEdgeConstraintLayout edgeToEdgeConstraintLayout;
        FragmentWordsBinding fragmentWordsBinding = this.binding;
        if (fragmentWordsBinding == null || (edgeToEdgeConstraintLayout = fragmentWordsBinding.vocabularyTestInvitation) == null) {
            return;
        }
        edgeToEdgeConstraintLayout.setVisibility(visible ? 0 : 8);
    }

    @Override // com.lolaspeak.lolaspeak.modules.words.fragment.WordsFragmentInput
    public void displayLanguageTest(boolean startPracticeAfter) {
        WordsRouterInput wordsRouterInput = this.router;
        if (wordsRouterInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("router");
            wordsRouterInput = null;
        }
        wordsRouterInput.openLanguageTest(this.languageTestResultLauncher, startPracticeAfter);
    }

    @Override // com.lolaspeak.lolaspeak.modules.words.fragment.WordsFragmentInput
    public void displayDailyWordsWidgetModal() {
        WordsRouterInput wordsRouterInput = this.router;
        if (wordsRouterInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("router");
            wordsRouterInput = null;
        }
        wordsRouterInput.openDailyWordsWidgetModal();
    }

    @Override // com.lolaspeak.lolaspeak.modules.words.fragment.WordsFragmentInput
    public void displayWordsAddedNotification() {
        new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: com.lolaspeak.lolaspeak.modules.words.fragment.WordsFragment$$ExternalSyntheticLambda21
            @Override // java.lang.Runnable
            public final void run() {
                WordsFragment.displayWordsAddedNotification$lambda$0(WordsFragment.this);
            }
        }, 300L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void displayWordsAddedNotification$lambda$0(WordsFragment wordsFragment) {
        WordsHeaderViewBinding binding;
        WordsStartPracticeUiContainerBinding wordsStartPracticeUiContainerBinding;
        TextView textView;
        FragmentActivity activity = wordsFragment.getActivity();
        if (activity != null) {
            ViewBindingAdapter<WordsHeaderViewBinding> viewBindingAdapter = wordsFragment.wordsHeaderAdapter;
            if (viewBindingAdapter != null && (binding = viewBindingAdapter.getBinding()) != null && (wordsStartPracticeUiContainerBinding = binding.wordsStartPracticeUiContainer) != null && (textView = wordsStartPracticeUiContainerBinding.inProgressTextView) != null) {
                ViewExtKt.performHapticFeedback(textView);
            }
            InnerNotificationBanner.Builder duration = new InnerNotificationBanner.Builder(activity, null, 2, 0 == true ? 1 : 0).type(InnerNotificationBanner.NotificationType.SUCCESS).duration(5000L);
            String string = wordsFragment.getString(R.string.banner_words_added_for_learning);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            duration.title(string).show();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.words.fragment.WordsFragmentInput
    public Object displayStartButtonTooltip(Continuation<? super Unit> continuation) {
        if (getContext() != null) {
            ViewBindingAdapter<WordsHeaderViewBinding> viewBindingAdapter = this.wordsHeaderAdapter;
            if ((viewBindingAdapter != null ? viewBindingAdapter.getBinding() : null) != null) {
                Context requireContext = requireContext();
                Intrinsics.checkNotNullExpressionValue(requireContext, "requireContext(...)");
                WordsFragment wordsFragment = this;
                ViewBindingAdapter<WordsHeaderViewBinding> viewBindingAdapter2 = this.wordsHeaderAdapter;
                Intrinsics.checkNotNull(viewBindingAdapter2);
                WordsHeaderViewBinding binding = viewBindingAdapter2.getBinding();
                Intrinsics.checkNotNull(binding);
                LinearLayout startButton = binding.wordsStartPracticeUiContainer.startButton;
                Intrinsics.checkNotNullExpressionValue(startButton, "startButton");
                Object await = new ModalTextTooltip(requireContext, wordsFragment, startButton, BalloonAlign.TOP, -2, ModalTextTooltip.HighlightShape.ROUND_RECT, ModalTextTooltip.AnchorActionType.CLICK, R.string.words_tooltip_first_entrance).await(continuation);
                return await == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? await : Unit.INSTANCE;
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x00de, code lost:
    
        if (r8.await(r2) == r3) goto L34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x00e0, code lost:
    
        return r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0090, code lost:
    
        if (r9.await(r2) == r3) goto L34;
     */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0041  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x002c  */
    @Override // com.lolaspeak.lolaspeak.modules.words.fragment.WordsFragmentInput
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object displayInProgressTooltips(kotlin.coroutines.Continuation<? super kotlin.Unit> r19) {
        /*
            Method dump skipped, instructions count: 231
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.words.fragment.WordsFragment.displayInProgressTooltips(kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // com.lolaspeak.lolaspeak.modules.words.fragment.WordsFragmentInput
    public Object displayLearnedTooltip(Continuation<? super Unit> continuation) {
        if (getContext() != null) {
            ViewBindingAdapter<WordsHeaderViewBinding> viewBindingAdapter = this.wordsHeaderAdapter;
            if ((viewBindingAdapter != null ? viewBindingAdapter.getBinding() : null) != null) {
                Context requireContext = requireContext();
                Intrinsics.checkNotNullExpressionValue(requireContext, "requireContext(...)");
                WordsFragment wordsFragment = this;
                ViewBindingAdapter<WordsHeaderViewBinding> viewBindingAdapter2 = this.wordsHeaderAdapter;
                Intrinsics.checkNotNull(viewBindingAdapter2);
                WordsHeaderViewBinding binding = viewBindingAdapter2.getBinding();
                Intrinsics.checkNotNull(binding);
                LinearLayout learnedButton = binding.wordsStartPracticeUiContainer.learnedButton;
                Intrinsics.checkNotNullExpressionValue(learnedButton, "learnedButton");
                Object await = new ModalTextTooltip(requireContext, wordsFragment, learnedButton, BalloonAlign.TOP, -2, ModalTextTooltip.HighlightShape.ROUND_RECT, ModalTextTooltip.AnchorActionType.CLICK, R.string.words_tooltip_learned_check).await(continuation);
                return await == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? await : Unit.INSTANCE;
            }
        }
        return Unit.INSTANCE;
    }

    @Override // com.lolaspeak.lolaspeak.modules.words.fragment.WordsFragmentInput
    public void displayWordsCollectionList() {
        WordsRouterInput wordsRouterInput = this.router;
        if (wordsRouterInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("router");
            wordsRouterInput = null;
        }
        wordsRouterInput.openWordsCollectionList();
    }

    @Override // com.lolaspeak.lolaspeak.modules.words.fragment.WordsFragmentInput
    public void displayWordsCollectionAdd() {
        WordsRouterInput wordsRouterInput = this.router;
        if (wordsRouterInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("router");
            wordsRouterInput = null;
        }
        wordsRouterInput.openWordsCollectionAdd();
    }

    @Override // com.lolaspeak.lolaspeak.modules.words.fragment.WordsFragmentInput
    public void displayLeaderboardResult(LeaderboardResultData data) {
        Intrinsics.checkNotNullParameter(data, "data");
        WordsRouterInput wordsRouterInput = this.router;
        if (wordsRouterInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("router");
            wordsRouterInput = null;
        }
        wordsRouterInput.openLeaderboardResult(data);
    }

    @Override // com.lolaspeak.lolaspeak.modules.words.fragment.WordsFragmentInput
    public void displayGiftPurchaseScreen() {
        WordsRouterInput wordsRouterInput = this.router;
        if (wordsRouterInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("router");
            wordsRouterInput = null;
        }
        wordsRouterInput.openGiftPurchaseScreen();
    }

    @Override // com.lolaspeak.lolaspeak.modules.main.components.BadgesAwareComponent
    public void showPaywallBadge(PaywallType currentPaywallType, boolean trialAvailable, long expirationMillis, int discount) {
        WordsHeaderViewBinding binding;
        Intrinsics.checkNotNullParameter(currentPaywallType, "currentPaywallType");
        ViewBindingAdapter<WordsHeaderViewBinding> viewBindingAdapter = this.wordsHeaderAdapter;
        if (viewBindingAdapter == null || (binding = viewBindingAdapter.getBinding()) == null) {
            return;
        }
        binding.paywallBadge.setVisibility(0);
        binding.paywallBadge.setData(currentPaywallType, trialAvailable, expirationMillis, discount);
    }

    @Override // com.lolaspeak.lolaspeak.modules.main.components.BadgesAwareComponent
    public void updatePaywallBadgeTimer(String hours, String minutes, String seconds, boolean warning) {
        WordsHeaderViewBinding binding;
        Intrinsics.checkNotNullParameter(hours, "hours");
        Intrinsics.checkNotNullParameter(minutes, "minutes");
        Intrinsics.checkNotNullParameter(seconds, "seconds");
        ViewBindingAdapter<WordsHeaderViewBinding> viewBindingAdapter = this.wordsHeaderAdapter;
        if (viewBindingAdapter == null || (binding = viewBindingAdapter.getBinding()) == null) {
            return;
        }
        binding.paywallBadge.updateTimer(hours, minutes, seconds, warning);
    }

    @Override // com.lolaspeak.lolaspeak.modules.main.components.BadgesAwareComponent
    public void hidePaywallBadge() {
        WordsHeaderViewBinding binding;
        ViewBindingAdapter<WordsHeaderViewBinding> viewBindingAdapter = this.wordsHeaderAdapter;
        if (viewBindingAdapter == null || (binding = viewBindingAdapter.getBinding()) == null) {
            return;
        }
        binding.paywallBadge.setVisibility(8);
        PaywallBadge paywallBadge = binding.paywallBadge;
        Intrinsics.checkNotNullExpressionValue(paywallBadge, "paywallBadge");
        PaywallBadge.setData$default(paywallBadge, PaywallType.NONE, false, 0L, 0, 14, null);
    }

    @Override // com.lolaspeak.lolaspeak.modules.main.components.BadgesAwareComponent
    public void showGiftBadge(String image, String text) {
        WordsHeaderViewBinding binding;
        Intrinsics.checkNotNullParameter(image, "image");
        Intrinsics.checkNotNullParameter(text, "text");
        ViewBindingAdapter<WordsHeaderViewBinding> viewBindingAdapter = this.wordsHeaderAdapter;
        if (viewBindingAdapter == null || (binding = viewBindingAdapter.getBinding()) == null) {
            return;
        }
        binding.giftBadge.setVisibility(0);
        binding.giftBadge.setData(image, text);
    }

    @Override // com.lolaspeak.lolaspeak.modules.main.components.BadgesAwareComponent
    public void hideGiftBadge() {
        WordsHeaderViewBinding binding;
        ViewBindingAdapter<WordsHeaderViewBinding> viewBindingAdapter = this.wordsHeaderAdapter;
        if (viewBindingAdapter == null || (binding = viewBindingAdapter.getBinding()) == null) {
            return;
        }
        binding.giftBadge.setVisibility(8);
    }
}
