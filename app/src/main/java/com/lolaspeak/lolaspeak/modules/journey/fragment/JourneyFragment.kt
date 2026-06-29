package com.lolaspeak.lolaspeak.modules.journey.fragment

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.content.IntentFilter
import android.graphics.drawable.Drawable
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.TextView
import androidx.activity.result.ActivityResult
import androidx.activity.result.ActivityResultCallback
import androidx.activity.result.ActivityResultLauncher
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.content.res.AppCompatResources
import androidx.constraintlayout.widget.ConstraintLayout
import androidx.core.graphics.Insets
import androidx.core.view.OnApplyWindowInsetsListener
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.fragment.app.Fragment
import androidx.fragment.app.FragmentActivity
import androidx.fragment.app.FragmentResultListener
import androidx.lifecycle.Lifecycle
import androidx.localbroadcastmanager.content.LocalBroadcastManager
import androidx.media3.common.C
import androidx.media3.exoplayer.ExoPlayer
import androidx.recyclerview.widget.ConcatAdapter
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.LinearSmoothScroller
import androidx.recyclerview.widget.RecyclerView
import com.facebook.appevents.internal.ViewHierarchyConstants
import com.facebook.login.widget.ToolTipPopup
import com.google.firebase.analytics.FirebaseAnalytics
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.components.DailyWordsWidgetModal
import com.lolaspeak.lolaspeak.components.EdgeToEdgeConstraintLayout
import com.lolaspeak.lolaspeak.components.FiveStarRateModal
import com.lolaspeak.lolaspeak.components.InnerNotificationBanner
import com.lolaspeak.lolaspeak.databinding.FragmentJourneyBinding
import com.lolaspeak.lolaspeak.extensions.ContextExtKt
import com.lolaspeak.lolaspeak.extensions.ViewExtKt
import com.lolaspeak.lolaspeak.helpers.UIHelper
import com.lolaspeak.lolaspeak.modules.achievement.model.AchievementItem
import com.lolaspeak.lolaspeak.modules.dailywords.widget.DailyWordsWidget
import com.lolaspeak.lolaspeak.modules.englishlevel.activity.EnglishLevelActivity
import com.lolaspeak.lolaspeak.modules.feedback.model.FeedbackDialogKind
import com.lolaspeak.lolaspeak.modules.journey.JourneyConfigurator
import com.lolaspeak.lolaspeak.modules.journey.adapters.JourneyItemsAdapter
import com.lolaspeak.lolaspeak.modules.journey.adapters.JourneyNextSectionAdapter
import com.lolaspeak.lolaspeak.modules.journey.components.JourneyLockedItemHint
import com.lolaspeak.lolaspeak.modules.journey.interactor.JourneyInteractorInput
import com.lolaspeak.lolaspeak.modules.journey.model.JourneyItem
import com.lolaspeak.lolaspeak.modules.journey.model.JourneyItemType
import com.lolaspeak.lolaspeak.modules.journey.model.JourneyNextSectionItem
import com.lolaspeak.lolaspeak.modules.journey.model.JourneySectionResourcesHelper
import com.lolaspeak.lolaspeak.modules.journey.model.NewJourneyItemFeedback
import com.lolaspeak.lolaspeak.modules.journey.router.JourneyRouterInput
import com.lolaspeak.lolaspeak.modules.journeysectionslist.activity.JourneySectionsListActivity
import com.lolaspeak.lolaspeak.modules.leaderboard.model.LeaderboardZone
import com.lolaspeak.lolaspeak.modules.leaderboardresult.model.LeaderboardResultData
import com.lolaspeak.lolaspeak.modules.main.components.BadgesAwareComponent
import com.lolaspeak.lolaspeak.modules.main.components.GiftBadge
import com.lolaspeak.lolaspeak.modules.main.components.PaywallBadge
import com.lolaspeak.lolaspeak.modules.paywall.activity.PaywallActivity
import com.lolaspeak.lolaspeak.modules.paywall.model.PaywallType
import com.lolaspeak.lolaspeak.modules.profile.model.LeaderboardButtonsData
import com.lolaspeak.lolaspeak.networking.DownloadImageTask
import com.lolaspeak.lolaspeak.networking.model.streak.StreakProgress
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.LeaderboardSource
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.Source
import java.util.Iterator
import java.util.List
import kotlin.NoWhenBranchMatchedException
import kotlin.Unit
import kotlin.collections.ArraysKt
import kotlin.jvm.functions.Function0
import kotlin.jvm.functions.Function1
class JourneyFragment : Fragment implements JourneyFragmentInput, BadgesAwareComponent {
    private var d2: ,
    private var k: ,
    private var interactor: JourneyInteractorInput
    private var itemScrollTopOffsetNormal: Int
    private var itemScrollTopOffsetWithBadge: Int
    private var journeyItemsAdapter: JourneyItemsAdapter
    private var journeyNextSectionAdapter: JourneyNextSectionAdapter
    private val journeySettingsResultLauncher: ActivityResultLauncher<Intent>
    private val localBroadcastReceiver: JourneyFragment$localBroadcastReceiver$1
    private var player: ExoPlayer
    private val practiceResultLauncher: ActivityResultLauncher<Intent>
    private var router: JourneyRouterInput
    private val sectionsListResultLauncher: ActivityResultLauncher<Intent>
    private var unitScrollTopOffsetNormal: Int
    private var unitScrollTopOffsetWithBadge: Int
    private val wordsToLearnResultLauncher: ActivityResultLauncher<Intent>
    fun JourneyFragment(): public {
        val registerForActivityResult: ActivityResultLauncher<Intent> = registerForActivityResult(ActivityResultContracts.StartActivityForResult(), ActivityResultCallback() {             override // androidx.activity.result.ActivityResultCallback
        void onActivityResult(Object obj) {
        JourneyFragment.wordsToLearnResultLauncher$lambda$0(JourneyFragment.this, (ActivityResult) obj)
        })
        Intrinsics.checkNotNullExpressionValue(registerForActivityResult, "registerForActivityResult(...)")
        wordsToLearnResultLauncher = registerForActivityResult
        val registerForActivityResult2: ActivityResultLauncher<Intent> = registerForActivityResult(ActivityResultContracts.StartActivityForResult(), ActivityResultCallback() {             override // androidx.activity.result.ActivityResultCallback
        void onActivityResult(Object obj) {
        JourneyFragment.practiceResultLauncher$lambda$0(JourneyFragment.this, (ActivityResult) obj)
        })
        Intrinsics.checkNotNullExpressionValue(registerForActivityResult2, "registerForActivityResult(...)")
        practiceResultLauncher = registerForActivityResult2
        val registerForActivityResult3: ActivityResultLauncher<Intent> = registerForActivityResult(ActivityResultContracts.StartActivityForResult(), ActivityResultCallback() {             override // androidx.activity.result.ActivityResultCallback
        void onActivityResult(Object obj) {
        JourneyFragment.sectionsListResultLauncher$lambda$0(JourneyFragment.this, (ActivityResult) obj)
        })
        Intrinsics.checkNotNullExpressionValue(registerForActivityResult3, "registerForActivityResult(...)")
        sectionsListResultLauncher = registerForActivityResult3
        val registerForActivityResult4: ActivityResultLauncher<Intent> = registerForActivityResult(ActivityResultContracts.StartActivityForResult(), ActivityResultCallback() {             override // androidx.activity.result.ActivityResultCallback
        void onActivityResult(Object obj) {
        JourneyFragment.journeySettingsResultLauncher$lambda$0(JourneyFragment.this, (ActivityResult) obj)
        })
        Intrinsics.checkNotNullExpressionValue(registerForActivityResult4, "registerForActivityResult(...)")
        journeySettingsResultLauncher = registerForActivityResult4
        localBroadcastReceiver = BroadcastReceiver() {             override // android.content.BroadcastReceiver
        void onReceive(Context context, Intent intent) {
        JourneyInteractorInput journeyInteractorInput
        JourneyInteractorInput journeyInteractorInput2
        val action: String = intent.getAction()
        if (action != null) {
        val hashCode: Int = action.hashCode()
        val journeyInteractorInput3: JourneyInteractorInput = null
        if (hashCode == -1605057137) {
        if (action.equals(EnglishLevelActivity.ACTION_SELECTED_ENGLISH_LEVEL_CHANGED)) {
        journeyInteractorInput = JourneyFragment.interactor
        if (journeyInteractorInput == null) {
        Intrinsics.throwUninitializedPropertyAccessException("interactor")
        } else {
        journeyInteractorInput3 = journeyInteractorInput
        journeyInteractorInput3.selectedEnglishLevelChanged()
        return
        return
        if (hashCode == -8958771 && action.equals(PaywallActivity.FIRST_PAYWALL_CLOSED_ACTION)) {
        journeyInteractorInput2 = JourneyFragment.interactor
        if (journeyInteractorInput2 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("interactor")
        } else {
        journeyInteractorInput3 = journeyInteractorInput2
        journeyInteractorInput3.onFirstPaywallClosed()
        }
    }
    fun displayInstantScrollToPosition(r5: Int, r6: Boolean): Unit {
        /*
        r4 = this
        val r0: FragmentJourneyBinding = r4.binding     // Catch: java.lang.Exception -> L58
        r1 = 1
        r2 = 0
        if (r0 == 0) goto L14
        val r0: PaywallBadge = r0.paywallBadge     // Catch: java.lang.Exception -> L58
        if (r0 == 0) goto L14
        val r0: View = (android.view.View) r0     // Catch: java.lang.Exception -> L58
        val r0: Int = r0.getVisibility()     // Catch: java.lang.Exception -> L58
        if (r0 != 0) goto L14
        r0 = r1
        goto L15
        L14:
        r0 = r2
        L15:
        val r3: FragmentJourneyBinding = r4.binding     // Catch: java.lang.Exception -> L58
        if (r3 == 0) goto L28
        val r3: GiftBadge = r3.giftBadge     // Catch: java.lang.Exception -> L58
        if (r3 == 0) goto L28
        val r3: View = (android.view.View) r3     // Catch: java.lang.Exception -> L58
        val r3: Int = r3.getVisibility()     // Catch: java.lang.Exception -> L58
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
        val r6: Int = r4.unitScrollTopOffsetNormal     // Catch: java.lang.Exception -> L58
        goto L3c
        L32:
        val r6: Int = r4.itemScrollTopOffsetNormal     // Catch: java.lang.Exception -> L58
        goto L3c
        L35:
        if (r6 == 0) goto L3a
        val r6: Int = r4.unitScrollTopOffsetWithBadge     // Catch: java.lang.Exception -> L58
        goto L3c
        L3a:
        val r6: Int = r4.itemScrollTopOffsetWithBadge     // Catch: java.lang.Exception -> L58
        L3c:
        val r4: FragmentJourneyBinding = r4.binding     // Catch: java.lang.Exception -> L58
        r0 = 0
        if (r4 == 0) goto L4a
        val r4: RecyclerView = r4.journeyItemsRecyclerView     // Catch: java.lang.Exception -> L58
        if (r4 == 0) goto L4a
        val r4: RecyclerView$LayoutManager = r4.getLayoutManager()     // Catch: java.lang.Exception -> L58
        goto L4b
        L4a:
        r4 = r0
        L4b:
        val r1: Boolean = r4 instanceof androidx.recyclerview.widget.LinearLayoutManager     // Catch: java.lang.Exception -> L58
        if (r1 == 0) goto L52
        r0 = r4
        val r0: LinearLayoutManager = (androidx.recyclerview.widget.LinearLayoutManager) r0     // Catch: java.lang.Exception -> L58
        L52:
        if (r0 != 0) goto L55
        goto L58
        L55:
        r0.scrollToPositionWithOffset(r5, r6)     // Catch: java.lang.Exception -> L58
        L58:
        return
        */
        throw UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.journey.fragment.JourneyFragment.displayInstantScrollToPosition(int, boolean):void")
    }
    fun displayUnitCompleted(unitNumber: Int, showSectionCompleted: Boolean, sectionNumber: Int, sectionName: String, sectionImage: String, sectionLessons: Int): Unit {
        val journeyRouterInput: JourneyRouterInput = router
        if (journeyRouterInput == null) {
        Intrinsics.throwUninitializedPropertyAccessException("router")
        journeyRouterInput = null
        journeyRouterInput.openUnitCompleted(unitNumber, showSectionCompleted, sectionNumber, sectionName, sectionImage, sectionLessons)
    }
    fun displayAchievement(achievement: AchievementItem): Unit {
        val journeyRouterInput: JourneyRouterInput = router
        if (journeyRouterInput == null) {
        Intrinsics.throwUninitializedPropertyAccessException("router")
        journeyRouterInput = null
        journeyRouterInput.openAchievement(achievement)
    }
    fun displayFutureJourneyContentHint(): Unit {
        val journeyRouterInput: JourneyRouterInput = router
        if (journeyRouterInput == null) {
        Intrinsics.throwUninitializedPropertyAccessException("router")
        journeyRouterInput = null
        journeyRouterInput.openFutureJourneyContentHint()
    }
    fun displayLockedJourneyContentHint(): Unit {
        val journeyRouterInput: JourneyRouterInput = router
        if (journeyRouterInput == null) {
        Intrinsics.throwUninitializedPropertyAccessException("router")
        journeyRouterInput = null
        journeyRouterInput.openLockedJourneyContentHint()
    }
    fun onPause(): Unit {
        super.onPause()
        val journeyInteractorInput: JourneyInteractorInput = interactor
        if (journeyInteractorInput == null) {
        Intrinsics.throwUninitializedPropertyAccessException("interactor")
        journeyInteractorInput = null
        journeyInteractorInput.onPause()
        val exoPlayer: ExoPlayer = player
        if (exoPlayer != null) {
        exoPlayer.pause()
    }
    fun onResume(): Unit {
        super.onResume()
        val journeyInteractorInput: JourneyInteractorInput = null
        if (getContext() != null) {
        val journeyInteractorInput2: JourneyInteractorInput = interactor
        if (journeyInteractorInput2 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("interactor")
        journeyInteractorInput2 = null
        val companion: Companion = DailyWordsWidget.INSTANCE
        val requireContext: Context = requireContext()
        Intrinsics.checkNotNullExpressionValue(requireContext, "requireContext(...)")
        journeyInteractorInput2.setCanShowWidgetPicker(companion.canShowWidgetPicker(requireContext))
        val journeyInteractorInput3: JourneyInteractorInput = interactor
        if (journeyInteractorInput3 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("interactor")
        } else {
        journeyInteractorInput = journeyInteractorInput3
        journeyInteractorInput.onResume()
        val exoPlayer: ExoPlayer = player
        if (exoPlayer != null) {
        exoPlayer.play()
    }
    fun onDestroy(): Unit {
        super.onDestroy()
        val exoPlayer: ExoPlayer = player
        if (exoPlayer != null) {
        exoPlayer.stop()
        val exoPlayer2: ExoPlayer = player
        if (exoPlayer2 != null) {
        exoPlayer2.release()
        player = null
        if (getContext() != null) {
        LocalBroadcastManager.getInstance(requireContext()).unregisterReceiver(localBroadcastReceiver)
    }
    fun displayPaywall(source: Source): Unit {
        val journeyRouterInput: JourneyRouterInput = router
        if (journeyRouterInput == null) {
        Intrinsics.throwUninitializedPropertyAccessException("router")
        journeyRouterInput = null
        journeyRouterInput.openPaywall(source)
    }
    fun showPaywallBadge(currentPaywallType: PaywallType, trialAvailable: Boolean, expirationMillis: Long, discount: Int): Unit {
        val fragmentJourneyBinding: FragmentJourneyBinding = binding
        if (fragmentJourneyBinding != null) {
        fragmentJourneyBinding.paywallBadge.setVisibility(0)
        fragmentJourneyBinding.paywallBadge.setData(currentPaywallType, trialAvailable, expirationMillis, discount)
    }
    fun updatePaywallBadgeTimer(hours: String, minutes: String, seconds: String, warning: Boolean): Unit {
        val fragmentJourneyBinding: FragmentJourneyBinding = binding
        if (fragmentJourneyBinding != null) {
        fragmentJourneyBinding.paywallBadge.updateTimer(hours, minutes, seconds, warning)
    }
    fun hidePaywallBadge(): Unit {
        val fragmentJourneyBinding: FragmentJourneyBinding = binding
        if (fragmentJourneyBinding != null) {
        fragmentJourneyBinding.paywallBadge.setVisibility(8)
        val paywallBadge: PaywallBadge = fragmentJourneyBinding.paywallBadge
        Intrinsics.checkNotNullExpressionValue(paywallBadge, "paywallBadge")
        PaywallBadge.setData$default(paywallBadge, PaywallType.NONE, false, 0L, 0, 14, null)
    }
    fun showGiftBadge(image: String, text: String): Unit {
        val fragmentJourneyBinding: FragmentJourneyBinding = binding
        if (fragmentJourneyBinding != null) {
        fragmentJourneyBinding.giftBadge.setVisibility(0)
        fragmentJourneyBinding.giftBadge.setData(image, text)
    }
    fun hideGiftBadge(): Unit {
        val fragmentJourneyBinding: FragmentJourneyBinding = binding
        if (fragmentJourneyBinding != null) {
        fragmentJourneyBinding.giftBadge.setVisibility(8)
    }
}
