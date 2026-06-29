package com.lolaspeak.lolaspeak.modules.journey.fragment;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.activity.result.ActivityResult;
import androidx.activity.result.ActivityResultCallback;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.graphics.Insets;
import androidx.core.view.OnApplyWindowInsetsListener;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentResultListener;
import androidx.lifecycle.Lifecycle;
import androidx.localbroadcastmanager.content.LocalBroadcastManager;
import androidx.media3.common.C;
import androidx.media3.exoplayer.ExoPlayer;
import androidx.recyclerview.widget.ConcatAdapter;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.LinearSmoothScroller;
import androidx.recyclerview.widget.RecyclerView;
import com.facebook.appevents.internal.ViewHierarchyConstants;
import com.facebook.login.widget.ToolTipPopup;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.lolaspeak.lolaspeak.R;
import com.lolaspeak.lolaspeak.components.DailyWordsWidgetModal;
import com.lolaspeak.lolaspeak.components.EdgeToEdgeConstraintLayout;
import com.lolaspeak.lolaspeak.components.FiveStarRateModal;
import com.lolaspeak.lolaspeak.components.InnerNotificationBanner;
import com.lolaspeak.lolaspeak.databinding.FragmentJourneyBinding;
import com.lolaspeak.lolaspeak.extensions.ContextExtKt;
import com.lolaspeak.lolaspeak.extensions.ViewExtKt;
import com.lolaspeak.lolaspeak.helpers.UIHelper;
import com.lolaspeak.lolaspeak.modules.achievement.model.AchievementItem;
import com.lolaspeak.lolaspeak.modules.dailywords.widget.DailyWordsWidget;
import com.lolaspeak.lolaspeak.modules.englishlevel.activity.EnglishLevelActivity;
import com.lolaspeak.lolaspeak.modules.feedback.model.FeedbackDialogKind;
import com.lolaspeak.lolaspeak.modules.journey.JourneyConfigurator;
import com.lolaspeak.lolaspeak.modules.journey.adapters.JourneyItemsAdapter;
import com.lolaspeak.lolaspeak.modules.journey.adapters.JourneyNextSectionAdapter;
import com.lolaspeak.lolaspeak.modules.journey.components.JourneyLockedItemHint;
import com.lolaspeak.lolaspeak.modules.journey.interactor.JourneyInteractorInput;
import com.lolaspeak.lolaspeak.modules.journey.model.JourneyItem;
import com.lolaspeak.lolaspeak.modules.journey.model.JourneyItemType;
import com.lolaspeak.lolaspeak.modules.journey.model.JourneyNextSectionItem;
import com.lolaspeak.lolaspeak.modules.journey.model.JourneySectionResourcesHelper;
import com.lolaspeak.lolaspeak.modules.journey.model.NewJourneyItemFeedback;
import com.lolaspeak.lolaspeak.modules.journey.router.JourneyRouterInput;
import com.lolaspeak.lolaspeak.modules.journeysectionslist.activity.JourneySectionsListActivity;
import com.lolaspeak.lolaspeak.modules.leaderboard.model.LeaderboardZone;
import com.lolaspeak.lolaspeak.modules.leaderboardresult.model.LeaderboardResultData;
import com.lolaspeak.lolaspeak.modules.main.components.BadgesAwareComponent;
import com.lolaspeak.lolaspeak.modules.main.components.GiftBadge;
import com.lolaspeak.lolaspeak.modules.main.components.PaywallBadge;
import com.lolaspeak.lolaspeak.modules.paywall.activity.PaywallActivity;
import com.lolaspeak.lolaspeak.modules.paywall.model.PaywallType;
import com.lolaspeak.lolaspeak.modules.profile.model.LeaderboardButtonsData;
import com.lolaspeak.lolaspeak.networking.DownloadImageTask;
import com.lolaspeak.lolaspeak.networking.model.streak.StreakProgress;
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.LeaderboardSource;
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.Source;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: JourneyFragment.kt */
@Metadata(d1 = {"\u0000í\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\f*\u0001\u001f\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0012\u0010!\u001a\u00020\"2\b\u0010#\u001a\u0004\u0018\u00010$H\u0016J\b\u0010%\u001a\u00020\"H\u0002J$\u0010&\u001a\u00020'2\u0006\u0010(\u001a\u00020)2\b\u0010*\u001a\u0004\u0018\u00010+2\b\u0010#\u001a\u0004\u0018\u00010$H\u0016J\u001a\u0010,\u001a\u00020\"2\u0006\u0010-\u001a\u00020'2\b\u0010#\u001a\u0004\u0018\u00010$H\u0016J\b\u0010.\u001a\u00020\"H\u0002J\b\u0010/\u001a\u00020\"H\u0016J\u0010\u00100\u001a\u00020\"2\u0006\u00101\u001a\u000202H\u0016J\b\u00103\u001a\u00020\"H\u0016J\b\u00104\u001a\u00020\"H\u0016J\u0010\u00105\u001a\u00020\"2\u0006\u00106\u001a\u000207H\u0016J\b\u00108\u001a\u00020\"H\u0016J\u0010\u00109\u001a\u00020\"2\u0006\u0010:\u001a\u00020;H\u0016J\b\u0010<\u001a\u00020\"H\u0016J\b\u0010=\u001a\u00020\"H\u0016J\u001f\u0010>\u001a\u00020\"2\u0006\u0010?\u001a\u00020@2\b\u0010A\u001a\u0004\u0018\u00010\u0013H\u0016¢\u0006\u0002\u0010BJ\b\u0010C\u001a\u00020\"H\u0016J\b\u0010D\u001a\u00020\"H\u0016J\u0010\u0010E\u001a\u00020\"2\u0006\u0010?\u001a\u00020FH\u0016J\b\u0010G\u001a\u00020\"H\u0016J\u0016\u0010H\u001a\u00020\"2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tJ\u0016\u0010I\u001a\u00020\"2\f\u0010J\u001a\b\u0012\u0004\u0012\u00020L0KH\u0016J\u0016\u0010M\u001a\u00020\"2\f\u0010J\u001a\b\u0012\u0004\u0012\u00020N0KH\u0016J\u001f\u0010O\u001a\u00020\"2\u0006\u0010P\u001a\u00020\u00132\b\u0010Q\u001a\u0004\u0018\u00010\u0013H\u0016¢\u0006\u0002\u0010RJ7\u0010S\u001a\u00020\"2\u0006\u0010T\u001a\u00020\u00132\b\u0010Q\u001a\u0004\u0018\u00010\u00132\u0006\u0010U\u001a\u0002072\u0006\u0010V\u001a\u0002072\u0006\u0010W\u001a\u000207H\u0016¢\u0006\u0002\u0010XJ\u001f\u0010Y\u001a\u00020\"2\u0006\u0010T\u001a\u00020\u00132\b\u0010Q\u001a\u0004\u0018\u00010\u0013H\u0016¢\u0006\u0002\u0010RJ\u001f\u0010Z\u001a\u00020\"2\u0006\u0010[\u001a\u00020\u00132\b\u0010Q\u001a\u0004\u0018\u00010\u0013H\u0016¢\u0006\u0002\u0010RJ \u0010\\\u001a\u00020\"2\u0006\u0010]\u001a\u00020\u00132\u0006\u0010^\u001a\u00020;2\u0006\u0010_\u001a\u000207H\u0016J\u0010\u0010`\u001a\u00020\"2\u0006\u0010a\u001a\u00020\u0013H\u0016J\u0018\u0010b\u001a\u00020\"2\u0006\u0010a\u001a\u00020\u00132\u0006\u0010c\u001a\u00020;H\u0016J\u0010\u0010d\u001a\u00020\"2\u0006\u0010e\u001a\u000207H\u0016J\u0016\u0010f\u001a\u00020\"2\f\u0010g\u001a\b\u0012\u0004\u0012\u00020;0KH\u0016J\b\u0010h\u001a\u00020\"H\u0016J\u001a\u0010i\u001a\u00020\"2\u0006\u0010j\u001a\u00020k2\b\u0010l\u001a\u0004\u0018\u00010mH\u0016J \u0010n\u001a\u00020\"2\u0006\u0010o\u001a\u00020p2\u0006\u0010T\u001a\u00020\u00132\u0006\u0010q\u001a\u00020\u0013H\u0016J\u0010\u0010r\u001a\u00020\"2\u0006\u0010s\u001a\u00020tH\u0016J\u0010\u0010u\u001a\u00020\"2\u0006\u0010v\u001a\u00020mH\u0016J\u0018\u0010w\u001a\u00020\"2\u0006\u0010x\u001a\u00020\u00132\u0006\u0010y\u001a\u000207H\u0016J\u0010\u0010z\u001a\u00020\"2\u0006\u0010{\u001a\u000207H\u0016J \u0010|\u001a\u00020\"2\u0006\u0010}\u001a\u00020\u00132\u0006\u0010~\u001a\u00020;2\u0006\u0010\u007f\u001a\u000207H\u0017J\u001b\u0010\u0080\u0001\u001a\u00020\"2\u0007\u0010\u0081\u0001\u001a\u00020\u00132\u0007\u0010\u0082\u0001\u001a\u000207H\u0016J\u001b\u0010\u0083\u0001\u001a\u00020\"2\u0007\u0010\u0081\u0001\u001a\u00020\u00132\u0007\u0010\u0082\u0001\u001a\u000207H\u0016J=\u0010\u0084\u0001\u001a\u00020\"2\u0007\u0010\u0085\u0001\u001a\u00020\u00132\u0007\u0010\u0086\u0001\u001a\u0002072\u0006\u0010}\u001a\u00020\u00132\u0006\u0010~\u001a\u00020;2\u0007\u0010\u0087\u0001\u001a\u00020;2\u0007\u0010\u0088\u0001\u001a\u00020\u0013H\u0016J\u0013\u0010\u0089\u0001\u001a\u00020\"2\b\u0010\u008a\u0001\u001a\u00030\u008b\u0001H\u0016J\t\u0010\u008c\u0001\u001a\u00020\"H\u0016J\t\u0010\u008d\u0001\u001a\u00020\"H\u0016J\t\u0010\u008e\u0001\u001a\u00020\"H\u0016J\t\u0010\u008f\u0001\u001a\u00020\"H\u0016J\t\u0010\u0090\u0001\u001a\u00020\"H\u0016J\u0013\u0010\u0091\u0001\u001a\u00020\"2\b\u0010\u0092\u0001\u001a\u00030\u0093\u0001H\u0016J/\u0010\u0094\u0001\u001a\u00020\"2\b\u0010\u0095\u0001\u001a\u00030\u0096\u00012\u0007\u0010\u0097\u0001\u001a\u0002072\b\u0010\u0098\u0001\u001a\u00030\u0099\u00012\u0007\u0010\u009a\u0001\u001a\u00020\u0013H\u0016J-\u0010\u009b\u0001\u001a\u00020\"2\u0007\u0010\u009c\u0001\u001a\u00020;2\u0007\u0010\u009d\u0001\u001a\u00020;2\u0007\u0010\u009e\u0001\u001a\u00020;2\u0007\u0010\u009f\u0001\u001a\u000207H\u0016J\t\u0010 \u0001\u001a\u00020\"H\u0016J\u001b\u0010¡\u0001\u001a\u00020\"2\u0007\u0010¢\u0001\u001a\u00020;2\u0007\u0010£\u0001\u001a\u00020;H\u0016J\t\u0010¤\u0001\u001a\u00020\"H\u0016R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\f\u001a\u0004\u0018\u00010\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\u0017\u001a\u0010\u0012\f\u0012\n \u001a*\u0004\u0018\u00010\u00190\u00190\u0018X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\u001b\u001a\u0010\u0012\f\u0012\n \u001a*\u0004\u0018\u00010\u00190\u00190\u0018X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\u001c\u001a\u0010\u0012\f\u0012\n \u001a*\u0004\u0018\u00010\u00190\u00190\u0018X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\u001d\u001a\u0010\u0012\f\u0012\n \u001a*\u0004\u0018\u00010\u00190\u00190\u0018X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u001e\u001a\u00020\u001fX\u0082\u0004¢\u0006\u0004\n\u0002\u0010 ¨\u0006¥\u0001"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/journey/fragment/JourneyFragment;", "Landroidx/fragment/app/Fragment;", "Lcom/lolaspeak/lolaspeak/modules/journey/fragment/JourneyFragmentInput;", "Lcom/lolaspeak/lolaspeak/modules/main/components/BadgesAwareComponent;", "<init>", "()V", "interactor", "Lcom/lolaspeak/lolaspeak/modules/journey/interactor/JourneyInteractorInput;", "router", "Lcom/lolaspeak/lolaspeak/modules/journey/router/JourneyRouterInput;", "binding", "Lcom/lolaspeak/lolaspeak/databinding/FragmentJourneyBinding;", "journeyItemsAdapter", "Lcom/lolaspeak/lolaspeak/modules/journey/adapters/JourneyItemsAdapter;", "journeyNextSectionAdapter", "Lcom/lolaspeak/lolaspeak/modules/journey/adapters/JourneyNextSectionAdapter;", "player", "Landroidx/media3/exoplayer/ExoPlayer;", "unitScrollTopOffsetNormal", "", "unitScrollTopOffsetWithBadge", "itemScrollTopOffsetNormal", "itemScrollTopOffsetWithBadge", "wordsToLearnResultLauncher", "Landroidx/activity/result/ActivityResultLauncher;", "Landroid/content/Intent;", "kotlin.jvm.PlatformType", "practiceResultLauncher", "sectionsListResultLauncher", "journeySettingsResultLauncher", "localBroadcastReceiver", "com/lolaspeak/lolaspeak/modules/journey/fragment/JourneyFragment$localBroadcastReceiver$1", "Lcom/lolaspeak/lolaspeak/modules/journey/fragment/JourneyFragment$localBroadcastReceiver$1;", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "registerLocalBroadcastReceiver", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "onViewCreated", "view", "configureView", "displayCurrentPosition", "displayStreakDayCompleted", "streakProgress", "Lcom/lolaspeak/lolaspeak/networking/model/streak/StreakProgress;", "notifyFirstLoadStarted", "notifyFirstLoadCompleted", "displayProfile", "scrollToStreak", "", "displayDailyWordsWidgetModal", "displayCurrentSectionName", "currentSectionName", "", "displaySectionsList", "displayJourneySettingsActivity", "displayLeaderboardButton", "data", "Lcom/lolaspeak/lolaspeak/modules/profile/model/LeaderboardButtonsData;", "xpDelta", "(Lcom/lolaspeak/lolaspeak/modules/profile/model/LeaderboardButtonsData;Ljava/lang/Integer;)V", "displayLeaderboard", "displayCompetitionStart", "displayLeaderboardResult", "Lcom/lolaspeak/lolaspeak/modules/leaderboardresult/model/LeaderboardResultData;", "displayGiftPurchaseScreen", "configure", "displayJourneyItems", "items", "", "Lcom/lolaspeak/lolaspeak/modules/journey/model/JourneyItem;", "displayNextSections", "Lcom/lolaspeak/lolaspeak/modules/journey/model/JourneyNextSectionItem;", "displayPronunciation", "packId", "unitId", "(ILjava/lang/Integer;)V", "displayEpisode", "episodeId", "nonPauseMode", "useReadAndSpeakMode", "improveEpisodesPronunciation", "(ILjava/lang/Integer;ZZZ)V", "displayEpisodeTips", "displayWatchVideo", "videoId", "displayChatPractice", "chatId", "chatDifficulty", "isFreeSpeaking", "displayWordsToLearn", "journeyItemId", "displayWordsPractice", "journeyWordsType", "displayLoaderState", "visible", "preloadPreviewImages", "imageUrls", "hideParentLoader", "displayFiveStarRateModal", "journeyItemTypeSettingsMode", "Lcom/lolaspeak/lolaspeak/components/FiveStarRateModal$JourneyItemTypeSettingsMode;", "journeyItemType", "Lcom/lolaspeak/lolaspeak/modules/journey/model/JourneyItemType;", "displayFeedbackModal", "dialogKind", "Lcom/lolaspeak/lolaspeak/modules/feedback/model/FeedbackDialogKind;", "courseId", "displayNewJourneyItemTextFeedback", "feedbackData", "Lcom/lolaspeak/lolaspeak/modules/journey/model/NewJourneyItemFeedback;", "displayJourneyFlowNotification", "type", "displayStreakButton", "currentStreak", "streakActivated", "displayHeader", "isNewFlow", "displaySectionDataOld", "sectionNumber", "sectionName", "withHapticFeedback", "displaySmoothScrollToPosition", "index", "isUnitItem", "displayInstantScrollToPosition", "displayUnitCompleted", "unitNumber", "showSectionCompleted", "sectionImage", "sectionLessons", "displayAchievement", "achievement", "Lcom/lolaspeak/lolaspeak/modules/achievement/model/AchievementItem;", "displayFutureJourneyContentHint", "displayLockedJourneyContentHint", "onPause", "onResume", "onDestroy", "displayPaywall", "source", "Lcom/lolaspeak/lolaspeak/services/analytics/mixpanel/model/Source;", "showPaywallBadge", "currentPaywallType", "Lcom/lolaspeak/lolaspeak/modules/paywall/model/PaywallType;", "trialAvailable", "expirationMillis", "", "discount", "updatePaywallBadgeTimer", "hours", "minutes", "seconds", "warning", "hidePaywallBadge", "showGiftBadge", "image", "text", "hideGiftBadge", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class JourneyFragment extends Fragment implements JourneyFragmentInput, BadgesAwareComponent {
    private FragmentJourneyBinding binding;
    private JourneyInteractorInput interactor;
    private int itemScrollTopOffsetNormal;
    private int itemScrollTopOffsetWithBadge;
    private JourneyItemsAdapter journeyItemsAdapter;
    private JourneyNextSectionAdapter journeyNextSectionAdapter;
    private final ActivityResultLauncher<Intent> journeySettingsResultLauncher;
    private final JourneyFragment$localBroadcastReceiver$1 localBroadcastReceiver;
    private ExoPlayer player;
    private final ActivityResultLauncher<Intent> practiceResultLauncher;
    private JourneyRouterInput router;
    private final ActivityResultLauncher<Intent> sectionsListResultLauncher;
    private int unitScrollTopOffsetNormal;
    private int unitScrollTopOffsetWithBadge;
    private final ActivityResultLauncher<Intent> wordsToLearnResultLauncher;

    /* compiled from: JourneyFragment.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[LeaderboardZone.values().length];
            try {
                iArr[LeaderboardZone.PROMOTION.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[LeaderboardZone.MIDDLE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[LeaderboardZone.DEMOTION.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[JourneyItemType.values().length];
            try {
                iArr2[JourneyItemType.EPISODES.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[JourneyItemType.TIPS.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[JourneyItemType.PHRASES.ordinal()] = 3;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr2[JourneyItemType.WATCH_VIDEO.ordinal()] = 4;
            } catch (NoSuchFieldError unused7) {
            }
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    /* JADX WARN: Type inference failed for: r0v12, types: [com.lolaspeak.lolaspeak.modules.journey.fragment.JourneyFragment$localBroadcastReceiver$1] */
    public JourneyFragment() {
        ActivityResultLauncher<Intent> registerForActivityResult = registerForActivityResult(new ActivityResultContracts.StartActivityForResult(), new ActivityResultCallback() { // from class: com.lolaspeak.lolaspeak.modules.journey.fragment.JourneyFragment$$ExternalSyntheticLambda24
            @Override // androidx.activity.result.ActivityResultCallback
            public final void onActivityResult(Object obj) {
                JourneyFragment.wordsToLearnResultLauncher$lambda$0(JourneyFragment.this, (ActivityResult) obj);
            }
        });
        Intrinsics.checkNotNullExpressionValue(registerForActivityResult, "registerForActivityResult(...)");
        this.wordsToLearnResultLauncher = registerForActivityResult;
        ActivityResultLauncher<Intent> registerForActivityResult2 = registerForActivityResult(new ActivityResultContracts.StartActivityForResult(), new ActivityResultCallback() { // from class: com.lolaspeak.lolaspeak.modules.journey.fragment.JourneyFragment$$ExternalSyntheticLambda25
            @Override // androidx.activity.result.ActivityResultCallback
            public final void onActivityResult(Object obj) {
                JourneyFragment.practiceResultLauncher$lambda$0(JourneyFragment.this, (ActivityResult) obj);
            }
        });
        Intrinsics.checkNotNullExpressionValue(registerForActivityResult2, "registerForActivityResult(...)");
        this.practiceResultLauncher = registerForActivityResult2;
        ActivityResultLauncher<Intent> registerForActivityResult3 = registerForActivityResult(new ActivityResultContracts.StartActivityForResult(), new ActivityResultCallback() { // from class: com.lolaspeak.lolaspeak.modules.journey.fragment.JourneyFragment$$ExternalSyntheticLambda26
            @Override // androidx.activity.result.ActivityResultCallback
            public final void onActivityResult(Object obj) {
                JourneyFragment.sectionsListResultLauncher$lambda$0(JourneyFragment.this, (ActivityResult) obj);
            }
        });
        Intrinsics.checkNotNullExpressionValue(registerForActivityResult3, "registerForActivityResult(...)");
        this.sectionsListResultLauncher = registerForActivityResult3;
        ActivityResultLauncher<Intent> registerForActivityResult4 = registerForActivityResult(new ActivityResultContracts.StartActivityForResult(), new ActivityResultCallback() { // from class: com.lolaspeak.lolaspeak.modules.journey.fragment.JourneyFragment$$ExternalSyntheticLambda27
            @Override // androidx.activity.result.ActivityResultCallback
            public final void onActivityResult(Object obj) {
                JourneyFragment.journeySettingsResultLauncher$lambda$0(JourneyFragment.this, (ActivityResult) obj);
            }
        });
        Intrinsics.checkNotNullExpressionValue(registerForActivityResult4, "registerForActivityResult(...)");
        this.journeySettingsResultLauncher = registerForActivityResult4;
        this.localBroadcastReceiver = new BroadcastReceiver() { // from class: com.lolaspeak.lolaspeak.modules.journey.fragment.JourneyFragment$localBroadcastReceiver$1
            @Override // android.content.BroadcastReceiver
            public void onReceive(Context context, Intent intent) {
                JourneyInteractorInput journeyInteractorInput;
                JourneyInteractorInput journeyInteractorInput2;
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(intent, "intent");
                String action = intent.getAction();
                if (action != null) {
                    int hashCode = action.hashCode();
                    JourneyInteractorInput journeyInteractorInput3 = null;
                    if (hashCode == -1605057137) {
                        if (action.equals(EnglishLevelActivity.ACTION_SELECTED_ENGLISH_LEVEL_CHANGED)) {
                            journeyInteractorInput = JourneyFragment.this.interactor;
                            if (journeyInteractorInput == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("interactor");
                            } else {
                                journeyInteractorInput3 = journeyInteractorInput;
                            }
                            journeyInteractorInput3.selectedEnglishLevelChanged();
                            return;
                        }
                        return;
                    }
                    if (hashCode == -8958771 && action.equals(PaywallActivity.FIRST_PAYWALL_CLOSED_ACTION)) {
                        journeyInteractorInput2 = JourneyFragment.this.interactor;
                        if (journeyInteractorInput2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("interactor");
                        } else {
                            journeyInteractorInput3 = journeyInteractorInput2;
                        }
                        journeyInteractorInput3.onFirstPaywallClosed();
                    }
                }
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void wordsToLearnResultLauncher$lambda$0(JourneyFragment journeyFragment, ActivityResult activityResult) {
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
            JourneyInteractorInput journeyInteractorInput = journeyFragment.interactor;
            if (journeyInteractorInput == null) {
                Intrinsics.throwUninitializedPropertyAccessException("interactor");
                journeyInteractorInput = null;
            }
            journeyInteractorInput.requestSelectedWordsPractice(list);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void practiceResultLauncher$lambda$0(JourneyFragment journeyFragment, ActivityResult activityResult) {
        JourneyInteractorInput journeyInteractorInput = journeyFragment.interactor;
        if (journeyInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            journeyInteractorInput = null;
        }
        journeyInteractorInput.setReturnedFromPractice();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void sectionsListResultLauncher$lambda$0(JourneyFragment journeyFragment, ActivityResult activityResult) {
        if (activityResult.getResultCode() != -1 || activityResult.getData() == null) {
            return;
        }
        Intent data = activityResult.getData();
        Intrinsics.checkNotNull(data);
        int intExtra = data.getIntExtra(JourneySectionsListActivity.SELECTED_SECTION_ID_EXTRA, -1);
        JourneyInteractorInput journeyInteractorInput = journeyFragment.interactor;
        if (journeyInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            journeyInteractorInput = null;
        }
        journeyInteractorInput.setCurrentSectionId(intExtra);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void journeySettingsResultLauncher$lambda$0(JourneyFragment journeyFragment, ActivityResult activityResult) {
        if (activityResult.getResultCode() != -1 || journeyFragment.getActivity() == null) {
            return;
        }
        FragmentActivity requireActivity = journeyFragment.requireActivity();
        Intrinsics.checkNotNullExpressionValue(requireActivity, "requireActivity(...)");
        InnerNotificationBanner.Builder duration = new InnerNotificationBanner.Builder(requireActivity, null, 2, 0 == true ? 1 : 0).type(InnerNotificationBanner.NotificationType.SUCCESS).duration(C.DEFAULT_MAX_SEEK_TO_PREVIOUS_POSITION_MS);
        String string = journeyFragment.getString(R.string.screen_journey_settings_changes_saved);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        duration.title(string).show();
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        registerLocalBroadcastReceiver();
    }

    private final void registerLocalBroadcastReceiver() {
        if (getContext() != null) {
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction(EnglishLevelActivity.ACTION_SELECTED_ENGLISH_LEVEL_CHANGED);
            intentFilter.addAction(PaywallActivity.FIRST_PAYWALL_CLOSED_ACTION);
            LocalBroadcastManager.getInstance(requireContext()).registerReceiver(this.localBroadcastReceiver, intentFilter);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        FragmentJourneyBinding inflate = FragmentJourneyBinding.inflate(inflater, container, false);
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
        JourneyConfigurator.INSTANCE.configure(this);
        configureView();
        JourneyInteractorInput journeyInteractorInput = this.interactor;
        if (journeyInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            journeyInteractorInput = null;
        }
        journeyInteractorInput.onViewCreated();
    }

    private final void configureView() {
        final Context context = getContext();
        if (context == null) {
            return;
        }
        ExoPlayer build = new ExoPlayer.Builder(context).build();
        this.player = build;
        if (build != null) {
            build.setRepeatMode(1);
        }
        ExoPlayer exoPlayer = this.player;
        if (exoPlayer != null) {
            exoPlayer.setVolume(0.0f);
        }
        this.unitScrollTopOffsetNormal = -UIHelper.dip2px(context, 32.0f);
        this.unitScrollTopOffsetWithBadge = -UIHelper.dip2px(context, 96.0f);
        this.itemScrollTopOffsetNormal = UIHelper.dip2px(context, 48.0f);
        this.itemScrollTopOffsetWithBadge = UIHelper.dip2px(context, 16.0f);
        final FragmentJourneyBinding fragmentJourneyBinding = this.binding;
        if (fragmentJourneyBinding != null) {
            ViewCompat.setOnApplyWindowInsetsListener(fragmentJourneyBinding.getRoot(), new OnApplyWindowInsetsListener() { // from class: com.lolaspeak.lolaspeak.modules.journey.fragment.JourneyFragment$$ExternalSyntheticLambda2
                @Override // androidx.core.view.OnApplyWindowInsetsListener
                public final WindowInsetsCompat onApplyWindowInsets(View view, WindowInsetsCompat windowInsetsCompat) {
                    WindowInsetsCompat configureView$lambda$0$0;
                    configureView$lambda$0$0 = JourneyFragment.configureView$lambda$0$0(FragmentJourneyBinding.this, context, view, windowInsetsCompat);
                    return configureView$lambda$0$0;
                }
            });
            fragmentJourneyBinding.paywallBadge.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.journey.fragment.JourneyFragment$$ExternalSyntheticLambda8
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    JourneyFragment.configureView$lambda$0$1(JourneyFragment.this, view);
                }
            });
            fragmentJourneyBinding.giftBadge.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.journey.fragment.JourneyFragment$$ExternalSyntheticLambda9
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    JourneyFragment.configureView$lambda$0$2(JourneyFragment.this, view);
                }
            });
            fragmentJourneyBinding.streakButton.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.journey.fragment.JourneyFragment$$ExternalSyntheticLambda10
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    JourneyFragment.configureView$lambda$0$3(JourneyFragment.this, view);
                }
            });
            fragmentJourneyBinding.profileButton.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.journey.fragment.JourneyFragment$$ExternalSyntheticLambda12
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    JourneyFragment.configureView$lambda$0$4(JourneyFragment.this, view);
                }
            });
            fragmentJourneyBinding.sectionsButton.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.journey.fragment.JourneyFragment$$ExternalSyntheticLambda13
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    JourneyFragment.configureView$lambda$0$5(JourneyFragment.this, view);
                }
            });
            this.journeyItemsAdapter = new JourneyItemsAdapter(this.player, new Function1() { // from class: com.lolaspeak.lolaspeak.modules.journey.fragment.JourneyFragment$$ExternalSyntheticLambda14
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    Unit configureView$lambda$0$6;
                    configureView$lambda$0$6 = JourneyFragment.configureView$lambda$0$6(FragmentJourneyBinding.this, this, (JourneyItem) obj);
                    return configureView$lambda$0$6;
                }
            }, new Function0() { // from class: com.lolaspeak.lolaspeak.modules.journey.fragment.JourneyFragment$$ExternalSyntheticLambda15
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    Unit configureView$lambda$0$7;
                    configureView$lambda$0$7 = JourneyFragment.configureView$lambda$0$7(FragmentJourneyBinding.this, this);
                    return configureView$lambda$0$7;
                }
            });
            this.journeyNextSectionAdapter = new JourneyNextSectionAdapter(new Function1() { // from class: com.lolaspeak.lolaspeak.modules.journey.fragment.JourneyFragment$$ExternalSyntheticLambda16
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    Unit configureView$lambda$0$8;
                    configureView$lambda$0$8 = JourneyFragment.configureView$lambda$0$8(FragmentJourneyBinding.this, this, (JourneyNextSectionItem) obj);
                    return configureView$lambda$0$8;
                }
            }, new Function0() { // from class: com.lolaspeak.lolaspeak.modules.journey.fragment.JourneyFragment$$ExternalSyntheticLambda17
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    Unit configureView$lambda$0$9;
                    configureView$lambda$0$9 = JourneyFragment.configureView$lambda$0$9(FragmentJourneyBinding.this, this);
                    return configureView$lambda$0$9;
                }
            });
            fragmentJourneyBinding.journeyItemsRecyclerView.setAdapter(new ConcatAdapter((RecyclerView.Adapter<? extends RecyclerView.ViewHolder>[]) new RecyclerView.Adapter[]{this.journeyItemsAdapter, this.journeyNextSectionAdapter}));
            fragmentJourneyBinding.journeyItemsRecyclerView.setLayoutManager(new LinearLayoutManager(context));
            fragmentJourneyBinding.journeyItemsRecyclerView.addOnScrollListener(new RecyclerView.OnScrollListener() { // from class: com.lolaspeak.lolaspeak.modules.journey.fragment.JourneyFragment$configureView$1$11
                @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
                public void onScrolled(RecyclerView recyclerView, int dx, int dy) {
                    JourneyInteractorInput journeyInteractorInput;
                    Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
                    super.onScrolled(recyclerView, dx, dy);
                    RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
                    Intrinsics.checkNotNull(layoutManager, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
                    int findFirstVisibleItemPosition = ((LinearLayoutManager) layoutManager).findFirstVisibleItemPosition();
                    journeyInteractorInput = JourneyFragment.this.interactor;
                    if (journeyInteractorInput == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("interactor");
                        journeyInteractorInput = null;
                    }
                    journeyInteractorInput.requestSectionDataOld(findFirstVisibleItemPosition);
                }
            });
        }
        JourneyFragment journeyFragment = this;
        getChildFragmentManager().setFragmentResultListener(FiveStarRateModal.FIVE_STAR_RATE_MODAL_RESULT_KEY, journeyFragment, new FragmentResultListener() { // from class: com.lolaspeak.lolaspeak.modules.journey.fragment.JourneyFragment$$ExternalSyntheticLambda3
            @Override // androidx.fragment.app.FragmentResultListener
            public final void onFragmentResult(String str, Bundle bundle) {
                JourneyFragment.configureView$lambda$1(JourneyFragment.this, str, bundle);
            }
        });
        getChildFragmentManager().setFragmentResultListener(FiveStarRateModal.FIVE_STAR_RATE_MODAL_SKIP_KEY, journeyFragment, new FragmentResultListener() { // from class: com.lolaspeak.lolaspeak.modules.journey.fragment.JourneyFragment$$ExternalSyntheticLambda4
            @Override // androidx.fragment.app.FragmentResultListener
            public final void onFragmentResult(String str, Bundle bundle) {
                JourneyFragment.configureView$lambda$2(JourneyFragment.this, str, bundle);
            }
        });
        getChildFragmentManager().setFragmentResultListener(FiveStarRateModal.FIVE_STAR_RATE_MODAL_EXTENDED_UI_KEY, journeyFragment, new FragmentResultListener() { // from class: com.lolaspeak.lolaspeak.modules.journey.fragment.JourneyFragment$$ExternalSyntheticLambda5
            @Override // androidx.fragment.app.FragmentResultListener
            public final void onFragmentResult(String str, Bundle bundle) {
                JourneyFragment.configureView$lambda$3(JourneyFragment.this, str, bundle);
            }
        });
        getChildFragmentManager().setFragmentResultListener(JourneyLockedItemHint.JOURNEY_LOCKED_ITEM_HINT_REQUEST_KEY, journeyFragment, new FragmentResultListener() { // from class: com.lolaspeak.lolaspeak.modules.journey.fragment.JourneyFragment$$ExternalSyntheticLambda6
            @Override // androidx.fragment.app.FragmentResultListener
            public final void onFragmentResult(String str, Bundle bundle) {
                JourneyFragment.configureView$lambda$4(JourneyFragment.this, str, bundle);
            }
        });
        getChildFragmentManager().setFragmentResultListener(DailyWordsWidgetModal.DAILY_WORDS_WIDGET_MODAL_REQUEST_KEY, journeyFragment, new FragmentResultListener() { // from class: com.lolaspeak.lolaspeak.modules.journey.fragment.JourneyFragment$$ExternalSyntheticLambda7
            @Override // androidx.fragment.app.FragmentResultListener
            public final void onFragmentResult(String str, Bundle bundle) {
                JourneyFragment.configureView$lambda$5(JourneyFragment.this, str, bundle);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final WindowInsetsCompat configureView$lambda$0$0(FragmentJourneyBinding fragmentJourneyBinding, Context context, View view, WindowInsetsCompat insets) {
        Intrinsics.checkNotNullParameter(view, "<unused var>");
        Intrinsics.checkNotNullParameter(insets, "insets");
        Insets insets2 = insets.getInsets(WindowInsetsCompat.Type.systemBars() | WindowInsetsCompat.Type.displayCutout());
        Intrinsics.checkNotNullExpressionValue(insets2, "getInsets(...)");
        LinearLayout headerContainer = fragmentJourneyBinding.headerContainer;
        Intrinsics.checkNotNullExpressionValue(headerContainer, "headerContainer");
        LinearLayout linearLayout = headerContainer;
        linearLayout.setPadding(linearLayout.getPaddingLeft(), insets2.top, linearLayout.getPaddingRight(), linearLayout.getPaddingBottom());
        int dip2px = UIHelper.dip2px(context, 92.0f);
        RecyclerView journeyItemsRecyclerView = fragmentJourneyBinding.journeyItemsRecyclerView;
        Intrinsics.checkNotNullExpressionValue(journeyItemsRecyclerView, "journeyItemsRecyclerView");
        RecyclerView recyclerView = journeyItemsRecyclerView;
        recyclerView.setPadding(recyclerView.getPaddingLeft(), recyclerView.getPaddingTop(), recyclerView.getPaddingRight(), insets2.bottom + dip2px);
        return insets;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void configureView$lambda$0$1(JourneyFragment journeyFragment, View view) {
        Intrinsics.checkNotNull(view);
        ViewExtKt.performHapticFeedback(view);
        JourneyInteractorInput journeyInteractorInput = journeyFragment.interactor;
        if (journeyInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            journeyInteractorInput = null;
        }
        journeyInteractorInput.requestPaywall(Source.PAYWALL_BADGE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void configureView$lambda$0$2(JourneyFragment journeyFragment, View view) {
        Intrinsics.checkNotNull(view);
        ViewExtKt.performHapticFeedback(view);
        JourneyInteractorInput journeyInteractorInput = journeyFragment.interactor;
        if (journeyInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            journeyInteractorInput = null;
        }
        journeyInteractorInput.requestGiftPurchaseScreen();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void configureView$lambda$0$3(JourneyFragment journeyFragment, View view) {
        Intrinsics.checkNotNull(view);
        ViewExtKt.performHapticFeedback(view);
        JourneyInteractorInput journeyInteractorInput = journeyFragment.interactor;
        if (journeyInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            journeyInteractorInput = null;
        }
        journeyInteractorInput.requestProfile(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void configureView$lambda$0$4(JourneyFragment journeyFragment, View view) {
        Intrinsics.checkNotNull(view);
        ViewExtKt.performHapticFeedback(view);
        JourneyInteractorInput journeyInteractorInput = journeyFragment.interactor;
        if (journeyInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            journeyInteractorInput = null;
        }
        journeyInteractorInput.requestProfile(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void configureView$lambda$0$5(JourneyFragment journeyFragment, View view) {
        Intrinsics.checkNotNull(view);
        ViewExtKt.performHapticFeedback(view);
        JourneyInteractorInput journeyInteractorInput = journeyFragment.interactor;
        if (journeyInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            journeyInteractorInput = null;
        }
        journeyInteractorInput.requestSectionsList();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit configureView$lambda$0$6(FragmentJourneyBinding fragmentJourneyBinding, JourneyFragment journeyFragment, JourneyItem it) {
        Intrinsics.checkNotNullParameter(it, "it");
        RecyclerView journeyItemsRecyclerView = fragmentJourneyBinding.journeyItemsRecyclerView;
        Intrinsics.checkNotNullExpressionValue(journeyItemsRecyclerView, "journeyItemsRecyclerView");
        ViewExtKt.performHapticFeedback(journeyItemsRecyclerView);
        JourneyInteractorInput journeyInteractorInput = journeyFragment.interactor;
        if (journeyInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            journeyInteractorInput = null;
        }
        journeyInteractorInput.openJourneyItem(it);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit configureView$lambda$0$7(FragmentJourneyBinding fragmentJourneyBinding, JourneyFragment journeyFragment) {
        RecyclerView journeyItemsRecyclerView = fragmentJourneyBinding.journeyItemsRecyclerView;
        Intrinsics.checkNotNullExpressionValue(journeyItemsRecyclerView, "journeyItemsRecyclerView");
        ViewExtKt.performHapticFeedback(journeyItemsRecyclerView);
        JourneyInteractorInput journeyInteractorInput = journeyFragment.interactor;
        if (journeyInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            journeyInteractorInput = null;
        }
        journeyInteractorInput.requestJourneySettingsActivity();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit configureView$lambda$0$8(FragmentJourneyBinding fragmentJourneyBinding, JourneyFragment journeyFragment, JourneyNextSectionItem it) {
        Intrinsics.checkNotNullParameter(it, "it");
        RecyclerView journeyItemsRecyclerView = fragmentJourneyBinding.journeyItemsRecyclerView;
        Intrinsics.checkNotNullExpressionValue(journeyItemsRecyclerView, "journeyItemsRecyclerView");
        ViewExtKt.performHapticFeedback(journeyItemsRecyclerView);
        JourneyInteractorInput journeyInteractorInput = journeyFragment.interactor;
        if (journeyInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            journeyInteractorInput = null;
        }
        journeyInteractorInput.requestNextSection(it);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit configureView$lambda$0$9(FragmentJourneyBinding fragmentJourneyBinding, JourneyFragment journeyFragment) {
        RecyclerView journeyItemsRecyclerView = fragmentJourneyBinding.journeyItemsRecyclerView;
        Intrinsics.checkNotNullExpressionValue(journeyItemsRecyclerView, "journeyItemsRecyclerView");
        ViewExtKt.performHapticFeedback(journeyItemsRecyclerView);
        JourneyInteractorInput journeyInteractorInput = journeyFragment.interactor;
        if (journeyInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            journeyInteractorInput = null;
        }
        journeyInteractorInput.requestSectionsList();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void configureView$lambda$1(JourneyFragment journeyFragment, String str, Bundle bundle) {
        Intrinsics.checkNotNullParameter(str, "<unused var>");
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        int i = bundle.getInt(FiveStarRateModal.RATE_RESULT_PARAM, 1);
        boolean z = bundle.getBoolean(FiveStarRateModal.REQUEST_JOURNEY_SETTINGS_RESULT_PARAM, false);
        boolean z2 = bundle.getBoolean(FiveStarRateModal.REQUEST_TO_DISABLE_ITEM_TYPE_RESULT_PARAM, false);
        JourneyInteractorInput journeyInteractorInput = journeyFragment.interactor;
        if (journeyInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            journeyInteractorInput = null;
        }
        journeyInteractorInput.sendFiveStarRateResult(i, z, z2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void configureView$lambda$2(JourneyFragment journeyFragment, String str, Bundle bundle) {
        Intrinsics.checkNotNullParameter(str, "<unused var>");
        Intrinsics.checkNotNullParameter(bundle, "<unused var>");
        JourneyInteractorInput journeyInteractorInput = journeyFragment.interactor;
        if (journeyInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            journeyInteractorInput = null;
        }
        journeyInteractorInput.sendFiveStarRateSkip();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void configureView$lambda$3(JourneyFragment journeyFragment, String str, Bundle bundle) {
        Intrinsics.checkNotNullParameter(str, "<unused var>");
        Intrinsics.checkNotNullParameter(bundle, "<unused var>");
        JourneyInteractorInput journeyInteractorInput = journeyFragment.interactor;
        if (journeyInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            journeyInteractorInput = null;
        }
        journeyInteractorInput.trackFiveStarRateExtendedUIEvent();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void configureView$lambda$4(JourneyFragment journeyFragment, String str, Bundle bundle) {
        Intrinsics.checkNotNullParameter(str, "<unused var>");
        Intrinsics.checkNotNullParameter(bundle, "<unused var>");
        JourneyInteractorInput journeyInteractorInput = journeyFragment.interactor;
        if (journeyInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            journeyInteractorInput = null;
        }
        journeyInteractorInput.requestPaywall(Source.JOURNEY);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void configureView$lambda$5(JourneyFragment journeyFragment, String str, Bundle bundle) {
        Intrinsics.checkNotNullParameter(str, "<unused var>");
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        boolean z = bundle.getBoolean(DailyWordsWidgetModal.DAILY_WORDS_WIDGET_MODAL_RESULT_PARAM, false);
        JourneyInteractorInput journeyInteractorInput = journeyFragment.interactor;
        JourneyInteractorInput journeyInteractorInput2 = null;
        if (journeyInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            journeyInteractorInput = null;
        }
        journeyInteractorInput.trackDailyWordsWidgetModalResult(z);
        JourneyInteractorInput journeyInteractorInput3 = journeyFragment.interactor;
        if (journeyInteractorInput3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
        } else {
            journeyInteractorInput2 = journeyInteractorInput3;
        }
        journeyInteractorInput2.showFiveStarRateFeedback();
    }

    @Override // com.lolaspeak.lolaspeak.modules.journey.fragment.JourneyFragmentInput
    public void displayCurrentPosition() {
        new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: com.lolaspeak.lolaspeak.modules.journey.fragment.JourneyFragment$$ExternalSyntheticLambda33
            @Override // java.lang.Runnable
            public final void run() {
                JourneyFragment.displayCurrentPosition$lambda$0(JourneyFragment.this);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void displayCurrentPosition$lambda$0(JourneyFragment journeyFragment) {
        FragmentJourneyBinding fragmentJourneyBinding = journeyFragment.binding;
        if (fragmentJourneyBinding != null) {
            RecyclerView.LayoutManager layoutManager = fragmentJourneyBinding.journeyItemsRecyclerView.getLayoutManager();
            Intrinsics.checkNotNull(layoutManager, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
            LinearLayoutManager linearLayoutManager = (LinearLayoutManager) layoutManager;
            int findFirstVisibleItemPosition = (linearLayoutManager.findFirstVisibleItemPosition() + linearLayoutManager.findLastVisibleItemPosition()) / 2;
            JourneyInteractorInput journeyInteractorInput = journeyFragment.interactor;
            if (journeyInteractorInput == null) {
                Intrinsics.throwUninitializedPropertyAccessException("interactor");
                journeyInteractorInput = null;
            }
            journeyInteractorInput.requestScrollToCurrentItem(findFirstVisibleItemPosition);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.journey.fragment.JourneyFragmentInput
    public void displayStreakDayCompleted(StreakProgress streakProgress) {
        Intrinsics.checkNotNullParameter(streakProgress, "streakProgress");
        JourneyRouterInput journeyRouterInput = this.router;
        if (journeyRouterInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("router");
            journeyRouterInput = null;
        }
        journeyRouterInput.openStreakDayCompleted(streakProgress);
    }

    @Override // com.lolaspeak.lolaspeak.modules.journey.fragment.JourneyFragmentInput
    public void notifyFirstLoadStarted() {
        JourneyRouterInput journeyRouterInput = this.router;
        if (journeyRouterInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("router");
            journeyRouterInput = null;
        }
        journeyRouterInput.notifyFirstLoadStarted();
    }

    @Override // com.lolaspeak.lolaspeak.modules.journey.fragment.JourneyFragmentInput
    public void notifyFirstLoadCompleted() {
        JourneyRouterInput journeyRouterInput = this.router;
        if (journeyRouterInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("router");
            journeyRouterInput = null;
        }
        journeyRouterInput.notifyFirstLoadCompleted();
    }

    @Override // com.lolaspeak.lolaspeak.modules.journey.fragment.JourneyFragmentInput
    public void displayProfile(boolean scrollToStreak) {
        JourneyRouterInput journeyRouterInput = this.router;
        if (journeyRouterInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("router");
            journeyRouterInput = null;
        }
        journeyRouterInput.openProfile(scrollToStreak);
    }

    @Override // com.lolaspeak.lolaspeak.modules.journey.fragment.JourneyFragmentInput
    public void displayDailyWordsWidgetModal() {
        if (getLifecycle().getState().isAtLeast(Lifecycle.State.RESUMED)) {
            JourneyRouterInput journeyRouterInput = this.router;
            if (journeyRouterInput == null) {
                Intrinsics.throwUninitializedPropertyAccessException("router");
                journeyRouterInput = null;
            }
            journeyRouterInput.openDailyWordsWidgetModal();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.journey.fragment.JourneyFragmentInput
    public void displayCurrentSectionName(String currentSectionName) {
        TextView textView;
        Intrinsics.checkNotNullParameter(currentSectionName, "currentSectionName");
        FragmentJourneyBinding fragmentJourneyBinding = this.binding;
        if (fragmentJourneyBinding == null || (textView = fragmentJourneyBinding.sectionNameTextNew) == null) {
            return;
        }
        textView.setText(currentSectionName);
    }

    @Override // com.lolaspeak.lolaspeak.modules.journey.fragment.JourneyFragmentInput
    public void displaySectionsList() {
        JourneyRouterInput journeyRouterInput = this.router;
        if (journeyRouterInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("router");
            journeyRouterInput = null;
        }
        journeyRouterInput.openSectionsList(this.sectionsListResultLauncher);
    }

    @Override // com.lolaspeak.lolaspeak.modules.journey.fragment.JourneyFragmentInput
    public void displayJourneySettingsActivity() {
        JourneyRouterInput journeyRouterInput = this.router;
        if (journeyRouterInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("router");
            journeyRouterInput = null;
        }
        journeyRouterInput.openJourneySettingsActivity(this.journeySettingsResultLauncher);
    }

    @Override // com.lolaspeak.lolaspeak.modules.journey.fragment.JourneyFragmentInput
    public void displayLeaderboardButton(final LeaderboardButtonsData data, Integer xpDelta) {
        final FragmentJourneyBinding fragmentJourneyBinding;
        Intrinsics.checkNotNullParameter(data, "data");
        final FragmentActivity activity = getActivity();
        if (activity == null || (fragmentJourneyBinding = this.binding) == null) {
            return;
        }
        if (data.getAssigned()) {
            fragmentJourneyBinding.leaderboardButton.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.journey.fragment.JourneyFragment$$ExternalSyntheticLambda0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    JourneyFragment.displayLeaderboardButton$lambda$0$0(FragmentJourneyBinding.this, this, view);
                }
            });
            final Function0 function0 = new Function0() { // from class: com.lolaspeak.lolaspeak.modules.journey.fragment.JourneyFragment$$ExternalSyntheticLambda11
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    Unit displayLeaderboardButton$lambda$0$1;
                    displayLeaderboardButton$lambda$0$1 = JourneyFragment.displayLeaderboardButton$lambda$0$1(LeaderboardButtonsData.this, fragmentJourneyBinding, activity);
                    return displayLeaderboardButton$lambda$0$1;
                }
            };
            if (xpDelta != null) {
                fragmentJourneyBinding.leaderboardButtonXpLabel.setText(activity.getString(R.string.screen_leaderboard_plus_xp, new Object[]{xpDelta}));
                fragmentJourneyBinding.leaderboardButtonXpLabel.setTranslationY(0.0f);
                fragmentJourneyBinding.leaderboardButtonTitle.animate().translationY(-fragmentJourneyBinding.leaderboardButtonTitle.getHeight()).setStartDelay(500L).setDuration(500L).withEndAction(new Runnable() { // from class: com.lolaspeak.lolaspeak.modules.journey.fragment.JourneyFragment$$ExternalSyntheticLambda22
                    @Override // java.lang.Runnable
                    public final void run() {
                        JourneyFragment.displayLeaderboardButton$lambda$0$2(Function0.this, fragmentJourneyBinding);
                    }
                }).withLayer().start();
                fragmentJourneyBinding.leaderboardButtonXpLabel.animate().translationY(-fragmentJourneyBinding.leaderboardButtonTitle.getHeight()).setStartDelay(500L).setDuration(500L).withEndAction(new Runnable() { // from class: com.lolaspeak.lolaspeak.modules.journey.fragment.JourneyFragment$$ExternalSyntheticLambda28
                    @Override // java.lang.Runnable
                    public final void run() {
                        JourneyFragment.displayLeaderboardButton$lambda$0$3(FragmentJourneyBinding.this);
                    }
                }).withLayer().start();
            } else {
                function0.invoke();
                fragmentJourneyBinding.leaderboardButtonTitle.post(new Runnable() { // from class: com.lolaspeak.lolaspeak.modules.journey.fragment.JourneyFragment$$ExternalSyntheticLambda29
                    @Override // java.lang.Runnable
                    public final void run() {
                        JourneyFragment.displayLeaderboardButton$lambda$0$4(FragmentJourneyBinding.this);
                    }
                });
            }
            ImageView leaderboardButtonIcon = fragmentJourneyBinding.leaderboardButtonIcon;
            Intrinsics.checkNotNullExpressionValue(leaderboardButtonIcon, "leaderboardButtonIcon");
            DownloadImageTask.execute$default(new DownloadImageTask(leaderboardButtonIcon), data.getLeagueImage(), false, null, 4, null);
            ContextExtKt.getDrawableFromUrl(activity, data.getLeagueBackground(), (Function1<? super Drawable, Unit>) new Function1() { // from class: com.lolaspeak.lolaspeak.modules.journey.fragment.JourneyFragment$$ExternalSyntheticLambda30
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    Unit displayLeaderboardButton$lambda$0$5;
                    displayLeaderboardButton$lambda$0$5 = JourneyFragment.displayLeaderboardButton$lambda$0$5(FragmentJourneyBinding.this, (Drawable) obj);
                    return displayLeaderboardButton$lambda$0$5;
                }
            });
            return;
        }
        fragmentJourneyBinding.leaderboardButton.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.journey.fragment.JourneyFragment$$ExternalSyntheticLambda31
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                JourneyFragment.displayLeaderboardButton$lambda$0$6(FragmentJourneyBinding.this, this, view);
            }
        });
        fragmentJourneyBinding.leaderboardButtonIndicator.setVisibility(8);
        fragmentJourneyBinding.leaderboardButtonTitle.setText(R.string.screen_leaderboard_start_competition);
        fragmentJourneyBinding.leaderboardButtonIcon.setImageResource(R.drawable.leaderboard_cup_40);
        Drawable drawable = AppCompatResources.getDrawable(activity, R.drawable.gradient_border_yellow_blue_pink);
        if (drawable != null) {
            fragmentJourneyBinding.leaderboardButtonBorder.setBorderDrawable(drawable);
        }
        fragmentJourneyBinding.leaderboardButtonTitle.post(new Runnable() { // from class: com.lolaspeak.lolaspeak.modules.journey.fragment.JourneyFragment$$ExternalSyntheticLambda32
            @Override // java.lang.Runnable
            public final void run() {
                JourneyFragment.displayLeaderboardButton$lambda$0$7(FragmentJourneyBinding.this);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void displayLeaderboardButton$lambda$0$0(FragmentJourneyBinding fragmentJourneyBinding, JourneyFragment journeyFragment, View view) {
        LinearLayout leaderboardButton = fragmentJourneyBinding.leaderboardButton;
        Intrinsics.checkNotNullExpressionValue(leaderboardButton, "leaderboardButton");
        ViewExtKt.performHapticFeedback(leaderboardButton);
        JourneyInteractorInput journeyInteractorInput = journeyFragment.interactor;
        if (journeyInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            journeyInteractorInput = null;
        }
        journeyInteractorInput.requestLeaderboard();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit displayLeaderboardButton$lambda$0$1(LeaderboardButtonsData leaderboardButtonsData, FragmentJourneyBinding fragmentJourneyBinding, FragmentActivity fragmentActivity) {
        int i;
        if (leaderboardButtonsData.getXp() > 0) {
            fragmentJourneyBinding.leaderboardButtonIndicator.setVisibility(0);
            View view = fragmentJourneyBinding.leaderboardButtonIndicator;
            int i2 = WhenMappings.$EnumSwitchMapping$0[leaderboardButtonsData.getZone().ordinal()];
            if (i2 == 1) {
                i = R.drawable.ic_green_dot_8;
            } else if (i2 == 2) {
                i = R.drawable.ic_grey_dot_8;
            } else {
                if (i2 != 3) {
                    throw new NoWhenBranchMatchedException();
                }
                i = R.drawable.ic_red_dot_8;
            }
            view.setBackgroundResource(i);
            fragmentJourneyBinding.leaderboardButtonTitle.setText(fragmentActivity.getString(R.string.screen_leaderboard_position, new Object[]{Integer.valueOf(leaderboardButtonsData.getPosition())}));
        } else {
            fragmentJourneyBinding.leaderboardButtonIndicator.setVisibility(8);
            fragmentJourneyBinding.leaderboardButtonTitle.setText(R.string.screen_leaderboard_league);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void displayLeaderboardButton$lambda$0$2(Function0 function0, final FragmentJourneyBinding fragmentJourneyBinding) {
        function0.invoke();
        fragmentJourneyBinding.leaderboardButtonTitle.post(new Runnable() { // from class: com.lolaspeak.lolaspeak.modules.journey.fragment.JourneyFragment$$ExternalSyntheticLambda19
            @Override // java.lang.Runnable
            public final void run() {
                JourneyFragment.displayLeaderboardButton$lambda$0$2$0(FragmentJourneyBinding.this);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void displayLeaderboardButton$lambda$0$2$0(FragmentJourneyBinding fragmentJourneyBinding) {
        fragmentJourneyBinding.leaderboardButtonTitle.requestLayout();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void displayLeaderboardButton$lambda$0$3(final FragmentJourneyBinding fragmentJourneyBinding) {
        fragmentJourneyBinding.leaderboardButtonXpLabel.animate().scaleX(1.2f).scaleY(1.2f).setStartDelay(0L).setDuration(300L).withEndAction(new Runnable() { // from class: com.lolaspeak.lolaspeak.modules.journey.fragment.JourneyFragment$$ExternalSyntheticLambda18
            @Override // java.lang.Runnable
            public final void run() {
                JourneyFragment.displayLeaderboardButton$lambda$0$3$0(FragmentJourneyBinding.this);
            }
        }).withLayer().start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void displayLeaderboardButton$lambda$0$3$0(final FragmentJourneyBinding fragmentJourneyBinding) {
        fragmentJourneyBinding.leaderboardButtonXpLabel.animate().scaleX(1.0f).scaleY(1.0f).setStartDelay(0L).setDuration(300L).withEndAction(new Runnable() { // from class: com.lolaspeak.lolaspeak.modules.journey.fragment.JourneyFragment$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                JourneyFragment.displayLeaderboardButton$lambda$0$3$0$0(FragmentJourneyBinding.this);
            }
        }).withLayer().start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void displayLeaderboardButton$lambda$0$3$0$0(FragmentJourneyBinding fragmentJourneyBinding) {
        fragmentJourneyBinding.leaderboardButtonTitle.animate().translationY(0.0f).setStartDelay(1000L).setDuration(500L).withLayer().start();
        fragmentJourneyBinding.leaderboardButtonXpLabel.animate().translationY(0.0f).setStartDelay(1000L).setDuration(500L).withLayer().start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void displayLeaderboardButton$lambda$0$4(FragmentJourneyBinding fragmentJourneyBinding) {
        fragmentJourneyBinding.leaderboardButtonTitle.requestLayout();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit displayLeaderboardButton$lambda$0$5(FragmentJourneyBinding fragmentJourneyBinding, Drawable drawable) {
        fragmentJourneyBinding.leaderboardButtonBorder.setBorderDrawable(drawable);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void displayLeaderboardButton$lambda$0$6(FragmentJourneyBinding fragmentJourneyBinding, JourneyFragment journeyFragment, View view) {
        LinearLayout leaderboardButton = fragmentJourneyBinding.leaderboardButton;
        Intrinsics.checkNotNullExpressionValue(leaderboardButton, "leaderboardButton");
        ViewExtKt.performHapticFeedback(leaderboardButton);
        JourneyInteractorInput journeyInteractorInput = journeyFragment.interactor;
        if (journeyInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            journeyInteractorInput = null;
        }
        journeyInteractorInput.requestCompetitionStart(LeaderboardSource.JOURNEY_HEADER);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void displayLeaderboardButton$lambda$0$7(FragmentJourneyBinding fragmentJourneyBinding) {
        fragmentJourneyBinding.leaderboardButtonTitle.requestLayout();
    }

    @Override // com.lolaspeak.lolaspeak.modules.journey.fragment.JourneyFragmentInput
    public void displayLeaderboard() {
        JourneyRouterInput journeyRouterInput = this.router;
        if (journeyRouterInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("router");
            journeyRouterInput = null;
        }
        journeyRouterInput.openLeaderboard();
    }

    @Override // com.lolaspeak.lolaspeak.modules.journey.fragment.JourneyFragmentInput
    public void displayCompetitionStart() {
        JourneyRouterInput journeyRouterInput = this.router;
        if (journeyRouterInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("router");
            journeyRouterInput = null;
        }
        journeyRouterInput.openCompetitionStart();
    }

    @Override // com.lolaspeak.lolaspeak.modules.journey.fragment.JourneyFragmentInput
    public void displayLeaderboardResult(LeaderboardResultData data) {
        Intrinsics.checkNotNullParameter(data, "data");
        JourneyRouterInput journeyRouterInput = this.router;
        if (journeyRouterInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("router");
            journeyRouterInput = null;
        }
        journeyRouterInput.openLeaderboardResult(data);
    }

    @Override // com.lolaspeak.lolaspeak.modules.journey.fragment.JourneyFragmentInput
    public void displayGiftPurchaseScreen() {
        JourneyRouterInput journeyRouterInput = this.router;
        if (journeyRouterInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("router");
            journeyRouterInput = null;
        }
        journeyRouterInput.openGiftPurchaseScreen();
    }

    public final void configure(JourneyInteractorInput interactor, JourneyRouterInput router) {
        Intrinsics.checkNotNullParameter(interactor, "interactor");
        Intrinsics.checkNotNullParameter(router, "router");
        this.interactor = interactor;
        this.router = router;
    }

    @Override // com.lolaspeak.lolaspeak.modules.journey.fragment.JourneyFragmentInput
    public void displayJourneyItems(List<JourneyItem> items) {
        Intrinsics.checkNotNullParameter(items, "items");
        JourneyItemsAdapter journeyItemsAdapter = this.journeyItemsAdapter;
        if (journeyItemsAdapter != null) {
            journeyItemsAdapter.submitList(items);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.journey.fragment.JourneyFragmentInput
    public void displayNextSections(List<JourneyNextSectionItem> items) {
        Intrinsics.checkNotNullParameter(items, "items");
        JourneyNextSectionAdapter journeyNextSectionAdapter = this.journeyNextSectionAdapter;
        if (journeyNextSectionAdapter != null) {
            journeyNextSectionAdapter.submitList(items);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.journey.fragment.JourneyFragmentInput
    public void displayPronunciation(int packId, Integer unitId) {
        JourneyRouterInput journeyRouterInput = this.router;
        if (journeyRouterInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("router");
            journeyRouterInput = null;
        }
        journeyRouterInput.openPronunciation(this.practiceResultLauncher, packId, unitId);
    }

    @Override // com.lolaspeak.lolaspeak.modules.journey.fragment.JourneyFragmentInput
    public void displayEpisode(int episodeId, Integer unitId, boolean nonPauseMode, boolean useReadAndSpeakMode, boolean improveEpisodesPronunciation) {
        JourneyRouterInput journeyRouterInput = this.router;
        if (journeyRouterInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("router");
            journeyRouterInput = null;
        }
        journeyRouterInput.openEpisode(this.practiceResultLauncher, episodeId, unitId, nonPauseMode, useReadAndSpeakMode, improveEpisodesPronunciation);
    }

    @Override // com.lolaspeak.lolaspeak.modules.journey.fragment.JourneyFragmentInput
    public void displayEpisodeTips(int episodeId, Integer unitId) {
        JourneyRouterInput journeyRouterInput = this.router;
        if (journeyRouterInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("router");
            journeyRouterInput = null;
        }
        journeyRouterInput.openEpisodeTips(this.practiceResultLauncher, episodeId, unitId);
    }

    @Override // com.lolaspeak.lolaspeak.modules.journey.fragment.JourneyFragmentInput
    public void displayWatchVideo(int videoId, Integer unitId) {
        JourneyRouterInput journeyRouterInput = this.router;
        if (journeyRouterInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("router");
            journeyRouterInput = null;
        }
        journeyRouterInput.openWatchVideo(this.practiceResultLauncher, videoId, unitId);
    }

    @Override // com.lolaspeak.lolaspeak.modules.journey.fragment.JourneyFragmentInput
    public void displayChatPractice(int chatId, String chatDifficulty, boolean isFreeSpeaking) {
        Intrinsics.checkNotNullParameter(chatDifficulty, "chatDifficulty");
        JourneyRouterInput journeyRouterInput = this.router;
        if (journeyRouterInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("router");
            journeyRouterInput = null;
        }
        journeyRouterInput.openChatPractice(this.practiceResultLauncher, chatId, chatDifficulty, isFreeSpeaking);
    }

    @Override // com.lolaspeak.lolaspeak.modules.journey.fragment.JourneyFragmentInput
    public void displayWordsToLearn(int journeyItemId) {
        JourneyRouterInput journeyRouterInput = this.router;
        if (journeyRouterInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("router");
            journeyRouterInput = null;
        }
        journeyRouterInput.openWordsToLearn(this.wordsToLearnResultLauncher, journeyItemId);
    }

    @Override // com.lolaspeak.lolaspeak.modules.journey.fragment.JourneyFragmentInput
    public void displayWordsPractice(int journeyItemId, String journeyWordsType) {
        Intrinsics.checkNotNullParameter(journeyWordsType, "journeyWordsType");
        JourneyRouterInput journeyRouterInput = this.router;
        if (journeyRouterInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("router");
            journeyRouterInput = null;
        }
        journeyRouterInput.openWordsPractice(this.practiceResultLauncher, journeyItemId, journeyWordsType);
    }

    @Override // com.lolaspeak.lolaspeak.modules.journey.fragment.JourneyFragmentInput
    public void displayLoaderState(boolean visible) {
        EdgeToEdgeConstraintLayout edgeToEdgeConstraintLayout;
        FragmentJourneyBinding fragmentJourneyBinding = this.binding;
        if (fragmentJourneyBinding == null || (edgeToEdgeConstraintLayout = fragmentJourneyBinding.loader) == null) {
            return;
        }
        edgeToEdgeConstraintLayout.setVisibility(visible ? 0 : 8);
    }

    @Override // com.lolaspeak.lolaspeak.modules.journey.fragment.JourneyFragmentInput
    public void preloadPreviewImages(List<String> imageUrls) {
        Intrinsics.checkNotNullParameter(imageUrls, "imageUrls");
        Context context = getContext();
        if (context == null) {
            return;
        }
        Iterator<T> it = imageUrls.iterator();
        while (it.hasNext()) {
            DownloadImageTask.INSTANCE.preload(context, (String) it.next());
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.journey.fragment.JourneyFragmentInput
    public void hideParentLoader() {
        JourneyRouterInput journeyRouterInput = this.router;
        if (journeyRouterInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("router");
            journeyRouterInput = null;
        }
        journeyRouterInput.hideParentLoader();
    }

    @Override // com.lolaspeak.lolaspeak.modules.journey.fragment.JourneyFragmentInput
    public void displayFiveStarRateModal(FiveStarRateModal.JourneyItemTypeSettingsMode journeyItemTypeSettingsMode, JourneyItemType journeyItemType) {
        Intrinsics.checkNotNullParameter(journeyItemTypeSettingsMode, "journeyItemTypeSettingsMode");
        if (getLifecycle().getState().isAtLeast(Lifecycle.State.RESUMED)) {
            JourneyRouterInput journeyRouterInput = this.router;
            if (journeyRouterInput == null) {
                Intrinsics.throwUninitializedPropertyAccessException("router");
                journeyRouterInput = null;
            }
            journeyRouterInput.openFiveStarRateModal(journeyItemTypeSettingsMode, journeyItemType);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.journey.fragment.JourneyFragmentInput
    public void displayFeedbackModal(FeedbackDialogKind dialogKind, int episodeId, int courseId) {
        Intrinsics.checkNotNullParameter(dialogKind, "dialogKind");
        if (getLifecycle().getState().isAtLeast(Lifecycle.State.RESUMED)) {
            JourneyRouterInput journeyRouterInput = this.router;
            if (journeyRouterInput == null) {
                Intrinsics.throwUninitializedPropertyAccessException("router");
                journeyRouterInput = null;
            }
            journeyRouterInput.openFeedbackModal(dialogKind, episodeId, courseId);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.journey.fragment.JourneyFragmentInput
    public void displayNewJourneyItemTextFeedback(NewJourneyItemFeedback feedbackData) {
        Intrinsics.checkNotNullParameter(feedbackData, "feedbackData");
        if (getLifecycle().getState().isAtLeast(Lifecycle.State.RESUMED)) {
            JourneyRouterInput journeyRouterInput = this.router;
            if (journeyRouterInput == null) {
                Intrinsics.throwUninitializedPropertyAccessException("router");
                journeyRouterInput = null;
            }
            journeyRouterInput.openNewJourneyItemTextFeedback(feedbackData);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.journey.fragment.JourneyFragmentInput
    public void displayJourneyFlowNotification(final JourneyItemType type) {
        Intrinsics.checkNotNullParameter(type, "type");
        new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: com.lolaspeak.lolaspeak.modules.journey.fragment.JourneyFragment$$ExternalSyntheticLambda34
            @Override // java.lang.Runnable
            public final void run() {
                JourneyFragment.displayJourneyFlowNotification$lambda$0(JourneyFragment.this, type);
            }
        }, 300L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void displayJourneyFlowNotification$lambda$0(JourneyFragment journeyFragment, JourneyItemType journeyItemType) {
        int i;
        FragmentActivity activity = journeyFragment.getActivity();
        if (activity != null) {
            int i2 = WhenMappings.$EnumSwitchMapping$1[journeyItemType.ordinal()];
            int i3 = 2;
            if (i2 == 1) {
                i = R.string.screen_today_start_first_episode;
            } else if (i2 == 2) {
                i = R.string.screen_today_check_out_helpful_tips;
            } else if (i2 == 3) {
                i = R.string.screen_today_improve_your_accent;
            } else {
                i = i2 != 4 ? 0 : R.string.screen_today_learn_from_natives;
            }
            if (i == 0 || !activity.getLifecycle().getState().isAtLeast(Lifecycle.State.RESUMED)) {
                return;
            }
            InnerNotificationBanner.Builder duration = new InnerNotificationBanner.Builder(activity, null, i3, 0 == true ? 1 : 0).type(InnerNotificationBanner.NotificationType.POINTER).duration(ToolTipPopup.DEFAULT_POPUP_DISPLAY_TIME);
            String string = journeyFragment.getString(i);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            duration.title(string).show();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.journey.fragment.JourneyFragmentInput
    public void displayStreakButton(int currentStreak, boolean streakActivated) {
        int i;
        FragmentJourneyBinding fragmentJourneyBinding = this.binding;
        if (fragmentJourneyBinding != null) {
            fragmentJourneyBinding.streakButtonText.setText(String.valueOf(currentStreak));
            ImageView imageView = fragmentJourneyBinding.streakButtonIcon;
            if (streakActivated) {
                i = R.drawable.ic_flame_40;
            } else {
                i = R.drawable.ic_flame_gray_40;
            }
            imageView.setImageResource(i);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.journey.fragment.JourneyFragmentInput
    public void displayHeader(boolean isNewFlow) {
        FragmentJourneyBinding fragmentJourneyBinding = this.binding;
        if (fragmentJourneyBinding != null) {
            if (isNewFlow) {
                fragmentJourneyBinding.sectionNumberTextOld.setVisibility(8);
                fragmentJourneyBinding.sectionNameTextOld.setVisibility(8);
                fragmentJourneyBinding.sectionNameTextNew.setVisibility(0);
                fragmentJourneyBinding.sectionsButton.setVisibility(0);
                return;
            }
            fragmentJourneyBinding.sectionNumberTextOld.setVisibility(0);
            fragmentJourneyBinding.sectionNameTextOld.setVisibility(0);
            fragmentJourneyBinding.sectionNameTextNew.setVisibility(8);
            fragmentJourneyBinding.sectionsButton.setVisibility(8);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.journey.fragment.JourneyFragmentInput
    public void displaySectionDataOld(final int sectionNumber, final String sectionName, boolean withHapticFeedback) {
        Intrinsics.checkNotNullParameter(sectionName, "sectionName");
        final FragmentJourneyBinding fragmentJourneyBinding = this.binding;
        if (fragmentJourneyBinding != null) {
            fragmentJourneyBinding.sectionNumberTextOld.setText("Section " + sectionNumber);
            fragmentJourneyBinding.sectionNameTextOld.animate().alpha(0.0f).setDuration(200L).withLayer().withEndAction(new Runnable() { // from class: com.lolaspeak.lolaspeak.modules.journey.fragment.JourneyFragment$$ExternalSyntheticLambda20
                @Override // java.lang.Runnable
                public final void run() {
                    JourneyFragment.displaySectionDataOld$lambda$0$0(FragmentJourneyBinding.this, sectionName, this, sectionNumber);
                }
            }).start();
            fragmentJourneyBinding.sectionGlowViewBack.setImageResource(JourneySectionResourcesHelper.INSTANCE.getSectionGlowResource(sectionNumber));
            fragmentJourneyBinding.sectionGlowViewBack.animate().alpha(1.0f).setDuration(300L).withLayer().withEndAction(new Runnable() { // from class: com.lolaspeak.lolaspeak.modules.journey.fragment.JourneyFragment$$ExternalSyntheticLambda21
                @Override // java.lang.Runnable
                public final void run() {
                    JourneyFragment.displaySectionDataOld$lambda$0$1(FragmentJourneyBinding.this, sectionNumber);
                }
            }).start();
            fragmentJourneyBinding.sectionGlowViewFront.animate().alpha(0.0f).setDuration(300L).withLayer().withEndAction(new Runnable() { // from class: com.lolaspeak.lolaspeak.modules.journey.fragment.JourneyFragment$$ExternalSyntheticLambda23
                @Override // java.lang.Runnable
                public final void run() {
                    JourneyFragment.displaySectionDataOld$lambda$0$2(FragmentJourneyBinding.this);
                }
            }).start();
            if (withHapticFeedback) {
                TextView sectionNumberTextOld = fragmentJourneyBinding.sectionNumberTextOld;
                Intrinsics.checkNotNullExpressionValue(sectionNumberTextOld, "sectionNumberTextOld");
                ViewExtKt.performHapticFeedback(sectionNumberTextOld);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void displaySectionDataOld$lambda$0$0(FragmentJourneyBinding fragmentJourneyBinding, String str, JourneyFragment journeyFragment, int i) {
        fragmentJourneyBinding.sectionNameTextOld.setText(str);
        if (journeyFragment.getContext() != null) {
            fragmentJourneyBinding.sectionNameTextOld.setTextColor(journeyFragment.requireContext().getColor(JourneySectionResourcesHelper.INSTANCE.getColorResource(i)));
        }
        fragmentJourneyBinding.sectionNameTextOld.animate().alpha(1.0f).setDuration(200L).withLayer().start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void displaySectionDataOld$lambda$0$1(FragmentJourneyBinding fragmentJourneyBinding, int i) {
        fragmentJourneyBinding.sectionGlowViewFront.setImageResource(JourneySectionResourcesHelper.INSTANCE.getSectionGlowResource(i));
        fragmentJourneyBinding.sectionGlowViewBack.setAlpha(0.0f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void displaySectionDataOld$lambda$0$2(FragmentJourneyBinding fragmentJourneyBinding) {
        fragmentJourneyBinding.sectionGlowViewFront.setAlpha(1.0f);
    }

    @Override // com.lolaspeak.lolaspeak.modules.journey.fragment.JourneyFragmentInput
    public void displaySmoothScrollToPosition(int index, final boolean isUnitItem) {
        RecyclerView recyclerView;
        try {
            FragmentJourneyBinding fragmentJourneyBinding = this.binding;
            Object layoutManager = (fragmentJourneyBinding == null || (recyclerView = fragmentJourneyBinding.journeyItemsRecyclerView) == null) ? null : recyclerView.getLayoutManager();
            LinearLayoutManager linearLayoutManager = layoutManager instanceof LinearLayoutManager ? (LinearLayoutManager) layoutManager : null;
            if (linearLayoutManager == null) {
                return;
            }
            final Context context = getContext();
            LinearSmoothScroller linearSmoothScroller = new LinearSmoothScroller(context) { // from class: com.lolaspeak.lolaspeak.modules.journey.fragment.JourneyFragment$displaySmoothScrollToPosition$scroller$1
                @Override // androidx.recyclerview.widget.LinearSmoothScroller
                protected int getVerticalSnapPreference() {
                    return -1;
                }

                @Override // androidx.recyclerview.widget.LinearSmoothScroller
                public int calculateDyToMakeVisible(View view, int snapPreference) {
                    FragmentJourneyBinding fragmentJourneyBinding2;
                    FragmentJourneyBinding fragmentJourneyBinding3;
                    int i;
                    GiftBadge giftBadge;
                    PaywallBadge paywallBadge;
                    Intrinsics.checkNotNullParameter(view, "view");
                    fragmentJourneyBinding2 = JourneyFragment.this.binding;
                    boolean z = false;
                    boolean z2 = (fragmentJourneyBinding2 == null || (paywallBadge = fragmentJourneyBinding2.paywallBadge) == null || paywallBadge.getVisibility() != 0) ? false : true;
                    fragmentJourneyBinding3 = JourneyFragment.this.binding;
                    if (fragmentJourneyBinding3 != null && (giftBadge = fragmentJourneyBinding3.giftBadge) != null) {
                        z = giftBadge.getVisibility() == 0;
                    }
                    if (z2 || z) {
                        i = isUnitItem ? JourneyFragment.this.unitScrollTopOffsetWithBadge : JourneyFragment.this.itemScrollTopOffsetWithBadge;
                    } else {
                        i = isUnitItem ? JourneyFragment.this.unitScrollTopOffsetNormal : JourneyFragment.this.itemScrollTopOffsetNormal;
                    }
                    return super.calculateDyToMakeVisible(view, snapPreference) + i;
                }
            };
            linearSmoothScroller.setTargetPosition(index);
            linearLayoutManager.startSmoothScroll(linearSmoothScroller);
        } catch (Exception unused) {
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:41:0x0037, code lost:
    
        r6 = r4.unitScrollTopOffsetWithBadge;
     */
    /* JADX WARN: Removed duplicated region for block: B:30:0x004f A[Catch: Exception -> 0x0058, TryCatch #0 {Exception -> 0x0058, blocks: (B:2:0x0000, B:4:0x0006, B:6:0x000a, B:9:0x0015, B:11:0x0019, B:13:0x001d, B:22:0x002f, B:23:0x003c, B:25:0x0041, B:27:0x0045, B:28:0x004b, B:30:0x004f, B:35:0x0055, B:39:0x0032, B:41:0x0037, B:42:0x003a), top: B:1:0x0000 }] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0055 A[Catch: Exception -> 0x0058, TRY_LEAVE, TryCatch #0 {Exception -> 0x0058, blocks: (B:2:0x0000, B:4:0x0006, B:6:0x000a, B:9:0x0015, B:11:0x0019, B:13:0x001d, B:22:0x002f, B:23:0x003c, B:25:0x0041, B:27:0x0045, B:28:0x004b, B:30:0x004f, B:35:0x0055, B:39:0x0032, B:41:0x0037, B:42:0x003a), top: B:1:0x0000 }] */
    @Override // com.lolaspeak.lolaspeak.modules.journey.fragment.JourneyFragmentInput
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void displayInstantScrollToPosition(int r5, boolean r6) {
        /*
            r4 = this;
            com.lolaspeak.lolaspeak.databinding.FragmentJourneyBinding r0 = r4.binding     // Catch: java.lang.Exception -> L58
            r1 = 1
            r2 = 0
            if (r0 == 0) goto L14
            com.lolaspeak.lolaspeak.modules.main.components.PaywallBadge r0 = r0.paywallBadge     // Catch: java.lang.Exception -> L58
            if (r0 == 0) goto L14
            android.view.View r0 = (android.view.View) r0     // Catch: java.lang.Exception -> L58
            int r0 = r0.getVisibility()     // Catch: java.lang.Exception -> L58
            if (r0 != 0) goto L14
            r0 = r1
            goto L15
        L14:
            r0 = r2
        L15:
            com.lolaspeak.lolaspeak.databinding.FragmentJourneyBinding r3 = r4.binding     // Catch: java.lang.Exception -> L58
            if (r3 == 0) goto L28
            com.lolaspeak.lolaspeak.modules.main.components.GiftBadge r3 = r3.giftBadge     // Catch: java.lang.Exception -> L58
            if (r3 == 0) goto L28
            android.view.View r3 = (android.view.View) r3     // Catch: java.lang.Exception -> L58
            int r3 = r3.getVisibility()     // Catch: java.lang.Exception -> L58
            if (r3 != 0) goto L26
            goto L27
        L26:
            r1 = r2
        L27:
            r2 = r1
        L28:
            if (r0 != 0) goto L35
            if (r2 == 0) goto L2d
            goto L35
        L2d:
            if (r6 == 0) goto L32
            int r6 = r4.unitScrollTopOffsetNormal     // Catch: java.lang.Exception -> L58
            goto L3c
        L32:
            int r6 = r4.itemScrollTopOffsetNormal     // Catch: java.lang.Exception -> L58
            goto L3c
        L35:
            if (r6 == 0) goto L3a
            int r6 = r4.unitScrollTopOffsetWithBadge     // Catch: java.lang.Exception -> L58
            goto L3c
        L3a:
            int r6 = r4.itemScrollTopOffsetWithBadge     // Catch: java.lang.Exception -> L58
        L3c:
            com.lolaspeak.lolaspeak.databinding.FragmentJourneyBinding r4 = r4.binding     // Catch: java.lang.Exception -> L58
            r0 = 0
            if (r4 == 0) goto L4a
            androidx.recyclerview.widget.RecyclerView r4 = r4.journeyItemsRecyclerView     // Catch: java.lang.Exception -> L58
            if (r4 == 0) goto L4a
            androidx.recyclerview.widget.RecyclerView$LayoutManager r4 = r4.getLayoutManager()     // Catch: java.lang.Exception -> L58
            goto L4b
        L4a:
            r4 = r0
        L4b:
            boolean r1 = r4 instanceof androidx.recyclerview.widget.LinearLayoutManager     // Catch: java.lang.Exception -> L58
            if (r1 == 0) goto L52
            r0 = r4
            androidx.recyclerview.widget.LinearLayoutManager r0 = (androidx.recyclerview.widget.LinearLayoutManager) r0     // Catch: java.lang.Exception -> L58
        L52:
            if (r0 != 0) goto L55
            goto L58
        L55:
            r0.scrollToPositionWithOffset(r5, r6)     // Catch: java.lang.Exception -> L58
        L58:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.journey.fragment.JourneyFragment.displayInstantScrollToPosition(int, boolean):void");
    }

    @Override // com.lolaspeak.lolaspeak.modules.journey.fragment.JourneyFragmentInput
    public void displayUnitCompleted(int unitNumber, boolean showSectionCompleted, int sectionNumber, String sectionName, String sectionImage, int sectionLessons) {
        Intrinsics.checkNotNullParameter(sectionName, "sectionName");
        Intrinsics.checkNotNullParameter(sectionImage, "sectionImage");
        JourneyRouterInput journeyRouterInput = this.router;
        if (journeyRouterInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("router");
            journeyRouterInput = null;
        }
        journeyRouterInput.openUnitCompleted(unitNumber, showSectionCompleted, sectionNumber, sectionName, sectionImage, sectionLessons);
    }

    @Override // com.lolaspeak.lolaspeak.modules.journey.fragment.JourneyFragmentInput
    public void displayAchievement(AchievementItem achievement) {
        Intrinsics.checkNotNullParameter(achievement, "achievement");
        JourneyRouterInput journeyRouterInput = this.router;
        if (journeyRouterInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("router");
            journeyRouterInput = null;
        }
        journeyRouterInput.openAchievement(achievement);
    }

    @Override // com.lolaspeak.lolaspeak.modules.journey.fragment.JourneyFragmentInput
    public void displayFutureJourneyContentHint() {
        JourneyRouterInput journeyRouterInput = this.router;
        if (journeyRouterInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("router");
            journeyRouterInput = null;
        }
        journeyRouterInput.openFutureJourneyContentHint();
    }

    @Override // com.lolaspeak.lolaspeak.modules.journey.fragment.JourneyFragmentInput
    public void displayLockedJourneyContentHint() {
        JourneyRouterInput journeyRouterInput = this.router;
        if (journeyRouterInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("router");
            journeyRouterInput = null;
        }
        journeyRouterInput.openLockedJourneyContentHint();
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() {
        super.onPause();
        JourneyInteractorInput journeyInteractorInput = this.interactor;
        if (journeyInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            journeyInteractorInput = null;
        }
        journeyInteractorInput.onPause();
        ExoPlayer exoPlayer = this.player;
        if (exoPlayer != null) {
            exoPlayer.pause();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        JourneyInteractorInput journeyInteractorInput = null;
        if (getContext() != null) {
            JourneyInteractorInput journeyInteractorInput2 = this.interactor;
            if (journeyInteractorInput2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("interactor");
                journeyInteractorInput2 = null;
            }
            DailyWordsWidget.Companion companion = DailyWordsWidget.INSTANCE;
            Context requireContext = requireContext();
            Intrinsics.checkNotNullExpressionValue(requireContext, "requireContext(...)");
            journeyInteractorInput2.setCanShowWidgetPicker(companion.canShowWidgetPicker(requireContext));
        }
        JourneyInteractorInput journeyInteractorInput3 = this.interactor;
        if (journeyInteractorInput3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
        } else {
            journeyInteractorInput = journeyInteractorInput3;
        }
        journeyInteractorInput.onResume();
        ExoPlayer exoPlayer = this.player;
        if (exoPlayer != null) {
            exoPlayer.play();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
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
        if (getContext() != null) {
            LocalBroadcastManager.getInstance(requireContext()).unregisterReceiver(this.localBroadcastReceiver);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.journey.fragment.JourneyFragmentInput
    public void displayPaywall(Source source) {
        Intrinsics.checkNotNullParameter(source, "source");
        JourneyRouterInput journeyRouterInput = this.router;
        if (journeyRouterInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("router");
            journeyRouterInput = null;
        }
        journeyRouterInput.openPaywall(source);
    }

    @Override // com.lolaspeak.lolaspeak.modules.main.components.BadgesAwareComponent
    public void showPaywallBadge(PaywallType currentPaywallType, boolean trialAvailable, long expirationMillis, int discount) {
        Intrinsics.checkNotNullParameter(currentPaywallType, "currentPaywallType");
        FragmentJourneyBinding fragmentJourneyBinding = this.binding;
        if (fragmentJourneyBinding != null) {
            fragmentJourneyBinding.paywallBadge.setVisibility(0);
            fragmentJourneyBinding.paywallBadge.setData(currentPaywallType, trialAvailable, expirationMillis, discount);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.main.components.BadgesAwareComponent
    public void updatePaywallBadgeTimer(String hours, String minutes, String seconds, boolean warning) {
        Intrinsics.checkNotNullParameter(hours, "hours");
        Intrinsics.checkNotNullParameter(minutes, "minutes");
        Intrinsics.checkNotNullParameter(seconds, "seconds");
        FragmentJourneyBinding fragmentJourneyBinding = this.binding;
        if (fragmentJourneyBinding != null) {
            fragmentJourneyBinding.paywallBadge.updateTimer(hours, minutes, seconds, warning);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.main.components.BadgesAwareComponent
    public void hidePaywallBadge() {
        FragmentJourneyBinding fragmentJourneyBinding = this.binding;
        if (fragmentJourneyBinding != null) {
            fragmentJourneyBinding.paywallBadge.setVisibility(8);
            PaywallBadge paywallBadge = fragmentJourneyBinding.paywallBadge;
            Intrinsics.checkNotNullExpressionValue(paywallBadge, "paywallBadge");
            PaywallBadge.setData$default(paywallBadge, PaywallType.NONE, false, 0L, 0, 14, null);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.main.components.BadgesAwareComponent
    public void showGiftBadge(String image, String text) {
        Intrinsics.checkNotNullParameter(image, "image");
        Intrinsics.checkNotNullParameter(text, "text");
        FragmentJourneyBinding fragmentJourneyBinding = this.binding;
        if (fragmentJourneyBinding != null) {
            fragmentJourneyBinding.giftBadge.setVisibility(0);
            fragmentJourneyBinding.giftBadge.setData(image, text);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.main.components.BadgesAwareComponent
    public void hideGiftBadge() {
        FragmentJourneyBinding fragmentJourneyBinding = this.binding;
        if (fragmentJourneyBinding != null) {
            fragmentJourneyBinding.giftBadge.setVisibility(8);
        }
    }
}
