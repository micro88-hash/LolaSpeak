package com.lolaspeak.lolaspeak.modules.words.fragment

import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.util.DisplayMetrics
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.FrameLayout
import android.widget.LinearLayout
import android.widget.TextView
import androidx.activity.result.ActivityResult
import androidx.activity.result.ActivityResultCallback
import androidx.activity.result.ActivityResultLauncher
import androidx.activity.result.contract.ActivityResultContracts
import androidx.core.graphics.Insets
import androidx.core.view.OnApplyWindowInsetsListener
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.fragment.app.Fragment
import androidx.fragment.app.FragmentActivity
import androidx.fragment.app.FragmentResultListener
import androidx.recyclerview.widget.ConcatAdapter
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.LinearSmoothScroller
import androidx.recyclerview.widget.RecyclerView
import com.facebook.appevents.internal.ViewHierarchyConstants
import com.google.android.material.progressindicator.CircularProgressIndicator
import com.google.firebase.analytics.FirebaseAnalytics
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.components.DailyWordsWidgetModal
import com.lolaspeak.lolaspeak.components.EdgeToEdgeConstraintLayout
import com.lolaspeak.lolaspeak.components.FiveStarRateModal
import com.lolaspeak.lolaspeak.components.InnerNotificationBanner
import com.lolaspeak.lolaspeak.components.ModalTextTooltip
import com.lolaspeak.lolaspeak.components.RecyclerViewSpacerItemDecoration
import com.lolaspeak.lolaspeak.components.ViewBindingAdapter
import com.lolaspeak.lolaspeak.databinding.FragmentWordsBinding
import com.lolaspeak.lolaspeak.databinding.WordsHeaderViewBinding
import com.lolaspeak.lolaspeak.databinding.WordsStartPracticeUiContainerBinding
import com.lolaspeak.lolaspeak.databinding.WordsUserCollectionsViewBinding
import com.lolaspeak.lolaspeak.extensions.ContextExtKt
import com.lolaspeak.lolaspeak.extensions.ViewExtKt
import com.lolaspeak.lolaspeak.helpers.BackgroundFactory
import com.lolaspeak.lolaspeak.helpers.CountDownTimerHelper
import com.lolaspeak.lolaspeak.helpers.UIHelper
import com.lolaspeak.lolaspeak.modules.achievement.model.AchievementItem
import com.lolaspeak.lolaspeak.modules.dailywords.widget.DailyWordsWidget
import com.lolaspeak.lolaspeak.modules.languagetest.activity.LanguageTestActivity
import com.lolaspeak.lolaspeak.modules.leaderboardresult.model.LeaderboardResultData
import com.lolaspeak.lolaspeak.modules.main.components.BadgesAwareComponent
import com.lolaspeak.lolaspeak.modules.main.components.PaywallBadge
import com.lolaspeak.lolaspeak.modules.paywall.model.PaywallType
import com.lolaspeak.lolaspeak.modules.words.WordsConfigurator
import com.lolaspeak.lolaspeak.modules.words.adapters.WordsAchievementAdapter
import com.lolaspeak.lolaspeak.modules.words.adapters.WordsCategoryAdapter
import com.lolaspeak.lolaspeak.modules.words.adapters.WordsPackAdapter
import com.lolaspeak.lolaspeak.modules.words.components.WordsCountModal
import com.lolaspeak.lolaspeak.modules.words.interactor.WordsInteractorInput
import com.lolaspeak.lolaspeak.modules.words.model.WordsCategory
import com.lolaspeak.lolaspeak.modules.words.model.WordsCollectionKind
import com.lolaspeak.lolaspeak.modules.words.model.WordsCountItem
import com.lolaspeak.lolaspeak.modules.words.model.WordsPack
import com.lolaspeak.lolaspeak.modules.words.router.WordsRouterInput
import com.lolaspeak.lolaspeak.modules.wordstolearn.activity.WordsToLearnActivity
import com.lolaspeak.lolaspeak.networking.model.streak.StreakProgress
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.Source
import com.revenuecat.purchases.common.Constants
import com.skydoves.balloon.BalloonAlign
import java.util.List
import kotlin.Unit
import kotlin.collections.ArraysKt
import kotlin.coroutines.Continuation
import kotlin.jvm.functions.Function0
import kotlin.jvm.functions.Function1
import kotlin.jvm.functions.Function4
class WordsFragment : Fragment implements WordsFragmentInput, BadgesAwareComponent {
    private var d2: ,
    private var k: ,
    private var binding: FragmentWordsBinding
    private var interactor: WordsInteractorInput
    private val languageTestResultLauncher: ActivityResultLauncher<Intent>
    private var preloadingEnabled: Boolean
    private var router: WordsRouterInput
    private var userPacksAdapter: WordsPackAdapter
    private var wordsCategoryAdapter: WordsCategoryAdapter
    private var wordsHeaderAdapter: ViewBindingAdapter<WordsHeaderViewBinding>
    private val wordsPracticeResultLauncher: ActivityResultLauncher<Intent>
    private val wordsTimer: CountDownTimerHelper
    private val wordsToLearnResultLauncher: ActivityResultLauncher<Intent>
    private var wordsUserCollectionsAdapter: ViewBindingAdapter<WordsUserCollectionsViewBinding>
    fun WordsFragment(): public {
        val registerForActivityResult: ActivityResultLauncher<Intent> = registerForActivityResult(ActivityResultContracts.StartActivityForResult(), ActivityResultCallback() {             override // androidx.activity.result.ActivityResultCallback
        void onActivityResult(Object obj) {
        WordsFragment.wordsToLearnResultLauncher$lambda$0(WordsFragment.this, (ActivityResult) obj)
        })
        Intrinsics.checkNotNullExpressionValue(registerForActivityResult, "registerForActivityResult(...)")
        wordsToLearnResultLauncher = registerForActivityResult
        val registerForActivityResult2: ActivityResultLauncher<Intent> = registerForActivityResult(ActivityResultContracts.StartActivityForResult(), ActivityResultCallback() {             override // androidx.activity.result.ActivityResultCallback
        void onActivityResult(Object obj) {
        WordsFragment.wordsPracticeResultLauncher$lambda$0(WordsFragment.this, (ActivityResult) obj)
        })
        Intrinsics.checkNotNullExpressionValue(registerForActivityResult2, "registerForActivityResult(...)")
        wordsPracticeResultLauncher = registerForActivityResult2
        val registerForActivityResult3: ActivityResultLauncher<Intent> = registerForActivityResult(ActivityResultContracts.StartActivityForResult(), ActivityResultCallback() {             override // androidx.activity.result.ActivityResultCallback
        void onActivityResult(Object obj) {
        WordsFragment.languageTestResultLauncher$lambda$0(WordsFragment.this, (ActivityResult) obj)
        })
        Intrinsics.checkNotNullExpressionValue(registerForActivityResult3, "registerForActivityResult(...)")
        languageTestResultLauncher = registerForActivityResult3
    }
    override suspend fun displayInProgressTooltips(): Any {
        /*
        Method dump skipped, instructions count: 231
        To view this dump add '--comments-level debug' option
        */
        throw UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.words.fragment.WordsFragment.displayInProgressTooltips(kotlin.coroutines.Continuation):java.lang.Object")
    }
    override suspend fun displayLearnedTooltip(): Any {
        if (getContext() != null) {
        val viewBindingAdapter: ViewBindingAdapter<WordsHeaderViewBinding> = wordsHeaderAdapter
        if ((viewBindingAdapter != null ? viewBindingAdapter.getBinding() : null) != null) {
        val requireContext: Context = requireContext()
        Intrinsics.checkNotNullExpressionValue(requireContext, "requireContext(...)")
        val wordsFragment: WordsFragment = this
        val viewBindingAdapter2: ViewBindingAdapter<WordsHeaderViewBinding> = wordsHeaderAdapter
        Intrinsics.checkNotNull(viewBindingAdapter2)
        val binding: WordsHeaderViewBinding = viewBindingAdapter2.getBinding()
        Intrinsics.checkNotNull(binding)
        val learnedButton: LinearLayout = binding.wordsStartPracticeUiContainer.learnedButton
        Intrinsics.checkNotNullExpressionValue(learnedButton, "learnedButton")
        val await: Any = ModalTextTooltip(requireContext, wordsFragment, learnedButton, BalloonAlign.TOP, -2, ModalTextTooltip.HighlightShape.ROUND_RECT, ModalTextTooltip.AnchorActionType.CLICK, R.string.words_tooltip_learned_check).await(continuation)
        val await: return == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? await : Unit
        return Unit
    }
    fun displayWordsCollectionList(): Unit {
        val wordsRouterInput: WordsRouterInput = router
        if (wordsRouterInput == null) {
        Intrinsics.throwUninitializedPropertyAccessException("router")
        wordsRouterInput = null
        wordsRouterInput.openWordsCollectionList()
    }
    fun displayWordsCollectionAdd(): Unit {
        val wordsRouterInput: WordsRouterInput = router
        if (wordsRouterInput == null) {
        Intrinsics.throwUninitializedPropertyAccessException("router")
        wordsRouterInput = null
        wordsRouterInput.openWordsCollectionAdd()
    }
    fun displayLeaderboardResult(data: LeaderboardResultData): Unit {
        val wordsRouterInput: WordsRouterInput = router
        if (wordsRouterInput == null) {
        Intrinsics.throwUninitializedPropertyAccessException("router")
        wordsRouterInput = null
        wordsRouterInput.openLeaderboardResult(data)
    }
    fun displayGiftPurchaseScreen(): Unit {
        val wordsRouterInput: WordsRouterInput = router
        if (wordsRouterInput == null) {
        Intrinsics.throwUninitializedPropertyAccessException("router")
        wordsRouterInput = null
        wordsRouterInput.openGiftPurchaseScreen()
    }
    fun showPaywallBadge(currentPaywallType: PaywallType, trialAvailable: Boolean, expirationMillis: Long, discount: Int): Unit {
        WordsHeaderViewBinding binding
        val viewBindingAdapter: ViewBindingAdapter<WordsHeaderViewBinding> = wordsHeaderAdapter
        if (viewBindingAdapter == null || (binding = viewBindingAdapter.getBinding()) == null) {
        return
        binding.paywallBadge.setVisibility(0)
        binding.paywallBadge.setData(currentPaywallType, trialAvailable, expirationMillis, discount)
    }
    fun updatePaywallBadgeTimer(hours: String, minutes: String, seconds: String, warning: Boolean): Unit {
        WordsHeaderViewBinding binding
        val viewBindingAdapter: ViewBindingAdapter<WordsHeaderViewBinding> = wordsHeaderAdapter
        if (viewBindingAdapter == null || (binding = viewBindingAdapter.getBinding()) == null) {
        return
        binding.paywallBadge.updateTimer(hours, minutes, seconds, warning)
    }
    fun hidePaywallBadge(): Unit {
        WordsHeaderViewBinding binding
        val viewBindingAdapter: ViewBindingAdapter<WordsHeaderViewBinding> = wordsHeaderAdapter
        if (viewBindingAdapter == null || (binding = viewBindingAdapter.getBinding()) == null) {
        return
        binding.paywallBadge.setVisibility(8)
        val paywallBadge: PaywallBadge = binding.paywallBadge
        Intrinsics.checkNotNullExpressionValue(paywallBadge, "paywallBadge")
        PaywallBadge.setData$default(paywallBadge, PaywallType.NONE, false, 0L, 0, 14, null)
    }
    fun showGiftBadge(image: String, text: String): Unit {
        WordsHeaderViewBinding binding
        val viewBindingAdapter: ViewBindingAdapter<WordsHeaderViewBinding> = wordsHeaderAdapter
        if (viewBindingAdapter == null || (binding = viewBindingAdapter.getBinding()) == null) {
        return
        binding.giftBadge.setVisibility(0)
        binding.giftBadge.setData(image, text)
    }
    fun hideGiftBadge(): Unit {
        WordsHeaderViewBinding binding
        val viewBindingAdapter: ViewBindingAdapter<WordsHeaderViewBinding> = wordsHeaderAdapter
        if (viewBindingAdapter == null || (binding = viewBindingAdapter.getBinding()) == null) {
        return
        binding.giftBadge.setVisibility(8)
    }
}
