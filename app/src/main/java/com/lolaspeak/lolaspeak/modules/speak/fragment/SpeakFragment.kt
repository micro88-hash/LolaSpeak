package com.lolaspeak.lolaspeak.modules.speak.fragment

import android.animation.ValueAnimator
import android.content.Context
import android.content.Intent
import android.content.res.Resources
import android.os.Bundle
import android.os.Parcelable
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.activity.result.ActivityResult
import androidx.activity.result.ActivityResultCallback
import androidx.activity.result.ActivityResultLauncher
import androidx.activity.result.contract.ActivityResultContracts
import androidx.cardview.widget.CardView
import androidx.constraintlayout.widget.ConstraintLayout
import androidx.core.graphics.Insets
import androidx.core.view.OnApplyWindowInsetsListener
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.fragment.app.Fragment
import androidx.fragment.app.FragmentActivity
import androidx.lifecycle.Lifecycle
import androidx.recyclerview.widget.DefaultItemAnimator
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.facebook.appevents.internal.ViewHierarchyConstants
import com.google.android.material.progressindicator.CircularProgressIndicator
import com.google.firebase.analytics.FirebaseAnalytics
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.components.DashedCircularProgressView
import com.lolaspeak.lolaspeak.components.EdgeToEdgeConstraintLayout
import com.lolaspeak.lolaspeak.components.GradientBorderView
import com.lolaspeak.lolaspeak.components.InnerNotificationBanner
import com.lolaspeak.lolaspeak.components.ModalTextTooltip
import com.lolaspeak.lolaspeak.components.NestedScrollableHost
import com.lolaspeak.lolaspeak.components.RecyclerViewSpacerItemDecoration
import com.lolaspeak.lolaspeak.components.ShimmerLayout
import com.lolaspeak.lolaspeak.databinding.FragmentSpeakBinding
import com.lolaspeak.lolaspeak.databinding.SpeakHeaderAiContentSkeletonBinding
import com.lolaspeak.lolaspeak.databinding.SpeakHeaderSearchContainerBinding
import com.lolaspeak.lolaspeak.extensions.ResourcesExtKt
import com.lolaspeak.lolaspeak.extensions.StringExtKt
import com.lolaspeak.lolaspeak.extensions.ViewExtKt
import com.lolaspeak.lolaspeak.helpers.BackgroundFactory
import com.lolaspeak.lolaspeak.helpers.UIHelper
import com.lolaspeak.lolaspeak.modules.achievement.model.AchievementItem
import com.lolaspeak.lolaspeak.modules.custompractice.adapters.SearchPromptItemAdapter
import com.lolaspeak.lolaspeak.modules.custompractice.model.AiContentDisplayData
import com.lolaspeak.lolaspeak.modules.custompractice.model.AiContentType
import com.lolaspeak.lolaspeak.modules.custompractice.model.AiTabLayoutItemType
import com.lolaspeak.lolaspeak.modules.custompractice.model.SearchPromptItem
import com.lolaspeak.lolaspeak.modules.leaderboardresult.model.LeaderboardResultData
import com.lolaspeak.lolaspeak.modules.main.components.BadgesAwareComponent
import com.lolaspeak.lolaspeak.modules.main.components.PaywallBadge
import com.lolaspeak.lolaspeak.modules.paywall.model.PaywallType
import com.lolaspeak.lolaspeak.modules.speak.SpeakConfigurator
import com.lolaspeak.lolaspeak.modules.speak.components.SpeakSectionComponent
import com.lolaspeak.lolaspeak.modules.speak.interactor.SpeakInteractorInput
import com.lolaspeak.lolaspeak.modules.speak.model.SpeakListItem
import com.lolaspeak.lolaspeak.modules.speak.model.SpeakPracticeType
import com.lolaspeak.lolaspeak.modules.speak.router.SpeakRouterInput
import com.lolaspeak.lolaspeak.networking.DownloadImageTask
import com.lolaspeak.lolaspeak.networking.model.grammar.GrammarNextPractice
import com.lolaspeak.lolaspeak.networking.model.streak.StreakProgress
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.Source
import com.skydoves.balloon.BalloonAlign
import io.sentry.SentryReplayEvent
import java.util.Iterator
import java.util.List
import kotlin.NoWhenBranchMatchedException
import kotlin.Unit
import kotlin.collections.ArraysKt
import kotlin.collections.CollectionsKt
import kotlin.jvm.functions.Function0
import kotlin.jvm.functions.Function1
class SpeakFragment : Fragment implements SpeakFragmentInput, BadgesAwareComponent {
    private var d2: ,
    private var k: ,
    private val grammarExerciseResultLauncher: ActivityResultLauncher<Intent>
    private var headerPromptsItemAdapter: SearchPromptItemAdapter
    private var interactor: SpeakInteractorInput
    private var router: SpeakRouterInput
    private val studyBuddyLanguagesLauncher: ActivityResultLauncher<Intent>
    private val wordsToLearnResultLauncher: ActivityResultLauncher<Intent>
    private var mv: 3,
    private var iArr: Array<Int>
    fun displaySearchHistoryButton(visible: Boolean): Unit {

    }
    fun SpeakFragment(): public {
        val registerForActivityResult: ActivityResultLauncher<Intent> = registerForActivityResult(ActivityResultContracts.StartActivityForResult(), ActivityResultCallback() {             override // androidx.activity.result.ActivityResultCallback
        void onActivityResult(Object obj) {
        SpeakFragment.studyBuddyLanguagesLauncher$lambda$0(SpeakFragment.this, (ActivityResult) obj)
        })
        Intrinsics.checkNotNullExpressionValue(registerForActivityResult, "registerForActivityResult(...)")
        studyBuddyLanguagesLauncher = registerForActivityResult
        val registerForActivityResult2: ActivityResultLauncher<Intent> = registerForActivityResult(ActivityResultContracts.StartActivityForResult(), ActivityResultCallback() {             override // androidx.activity.result.ActivityResultCallback
        void onActivityResult(Object obj) {
        SpeakFragment.wordsToLearnResultLauncher$lambda$0(SpeakFragment.this, (ActivityResult) obj)
        })
        Intrinsics.checkNotNullExpressionValue(registerForActivityResult2, "registerForActivityResult(...)")
        wordsToLearnResultLauncher = registerForActivityResult2
        val registerForActivityResult3: ActivityResultLauncher<Intent> = registerForActivityResult(ActivityResultContracts.StartActivityForResult(), ActivityResultCallback() {             override // androidx.activity.result.ActivityResultCallback
        void onActivityResult(Object obj) {
        SpeakFragment.grammarExerciseResultLauncher$lambda$0(SpeakFragment.this, (ActivityResult) obj)
        })
        Intrinsics.checkNotNullExpressionValue(registerForActivityResult3, "registerForActivityResult(...)")
        grammarExerciseResultLauncher = registerForActivityResult3
    }
    private var speakInteractorInput: SpeakInteractorInput
    private var data: Intent
    private var intArrayExtra: Array<Int>
    private var list: List<Integer>
    private var speakInteractorInput: SpeakInteractorInput
    private var data: Intent
    private var parcelableExtra: Parcelable
    private var speakInteractorInput: SpeakInteractorInput
    private var grammarNextPractice: GrammarNextPractice
    private var speakInteractorInput2: SpeakInteractorInput
    fun onCreateView(inflater: LayoutInflater, container: ViewGroup, savedInstanceState: Bundle): View {
        val inflate: FragmentSpeakBinding = FragmentSpeakBinding.inflate(inflater, container, false)
        binding = inflate
        Intrinsics.checkNotNull(inflate)
        val root: ConstraintLayout = inflate.getRoot()
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)")
        return root
    }
    fun onViewCreated(view: View, savedInstanceState: Bundle): Unit {
        super.onViewCreated(view, savedInstanceState)
        SpeakConfigurator.INSTANCE.configure(this)
        configureView()
        val speakInteractorInput: SpeakInteractorInput = interactor
        if (speakInteractorInput == null) {
        Intrinsics.throwUninitializedPropertyAccessException("interactor")
        speakInteractorInput = null
        speakInteractorInput.requestPreviewImages()
    }
    fun configureView(): Unit {
        val FragmentSpeakBinding fragmentSpeakBinding
        val context: Context = getContext()
        if (context == null || (fragmentSpeakBinding = binding) == null) {
        return
        ViewCompat.setOnApplyWindowInsetsListener(fragmentSpeakBinding.getRoot(), OnApplyWindowInsetsListener() {             override // androidx.core.view.OnApplyWindowInsetsListener
        WindowInsetsCompat onApplyWindowInsets(View view, WindowInsetsCompat windowInsetsCompat) {
        WindowInsetsCompat configureView$lambda$0$0
        configureView$lambda$0$0 = SpeakFragment.configureView$lambda$0$0(FragmentSpeakBinding.this, context, view, windowInsetsCompat)
        return configureView$lambda$0$0
        })
        fragmentSpeakBinding.paywallBadge.setOnClickListener(View.OnClickListener() {             override // android.view.View.OnClickListener
        void onClick(View view) {
        SpeakFragment.configureView$lambda$0$1(SpeakFragment.this, view)
        })
        fragmentSpeakBinding.giftBadge.setOnClickListener(View.OnClickListener() {             override // android.view.View.OnClickListener
        void onClick(View view) {
        SpeakFragment.configureView$lambda$0$2(SpeakFragment.this, view)
        })
        fragmentSpeakBinding.profileButton.setOnClickListener(View.OnClickListener() {             override // android.view.View.OnClickListener
        void onClick(View view) {
        SpeakFragment.configureView$lambda$0$3(SpeakFragment.this, view)
        })
        fragmentSpeakBinding.freeSpeakingSection.setOnAllClickListener(Function0() {             override // kotlin.jvm.functions.Function0
        Object invoke() {
        Unit configureView$lambda$0$4
        configureView$lambda$0$4 = SpeakFragment.configureView$lambda$0$4(SpeakFragment.this)
        return configureView$lambda$0$4
        })
        fragmentSpeakBinding.freeSpeakingSection.setOnItemClickListener(Function1() {             override // kotlin.jvm.functions.Function1
        Object invoke(Object obj) {
        Unit configureView$lambda$0$5
        configureView$lambda$0$5 = SpeakFragment.configureView$lambda$0$5(SpeakFragment.this, (SpeakListItem) obj)
        return configureView$lambda$0$5
        })
        fragmentSpeakBinding.readingChatsSection.setOnAllClickListener(Function0() {             override // kotlin.jvm.functions.Function0
        Object invoke() {
        Unit configureView$lambda$0$6
        configureView$lambda$0$6 = SpeakFragment.configureView$lambda$0$6(SpeakFragment.this)
        return configureView$lambda$0$6
        })
        fragmentSpeakBinding.readingChatsSection.setOnItemClickListener(Function1() {             override // kotlin.jvm.functions.Function1
        Object invoke(Object obj) {
        Unit configureView$lambda$0$7
        configureView$lambda$0$7 = SpeakFragment.configureView$lambda$0$7(SpeakFragment.this, (SpeakListItem) obj)
        return configureView$lambda$0$7
        })
        fragmentSpeakBinding.experiencesSection.setOnAllClickListener(Function0() {             override // kotlin.jvm.functions.Function0
        Object invoke() {
        Unit configureView$lambda$0$8
        configureView$lambda$0$8 = SpeakFragment.configureView$lambda$0$8(SpeakFragment.this)
        return configureView$lambda$0$8
        })
        fragmentSpeakBinding.experiencesSection.setOnItemClickListener(Function1() {             override // kotlin.jvm.functions.Function1
        Object invoke(Object obj) {
        Unit configureView$lambda$0$9
        configureView$lambda$0$9 = SpeakFragment.configureView$lambda$0$9(SpeakFragment.this, (SpeakListItem) obj)
        return configureView$lambda$0$9
        })
        fragmentSpeakBinding.pronunciationSection.setOnAllClickListener(Function0() {             override // kotlin.jvm.functions.Function0
        Object invoke() {
        Unit configureView$lambda$0$10
        configureView$lambda$0$10 = SpeakFragment.configureView$lambda$0$10(SpeakFragment.this)
        return configureView$lambda$0$10
        })
        fragmentSpeakBinding.pronunciationSection.setOnItemClickListener(Function1() {             override // kotlin.jvm.functions.Function1
        Object invoke(Object obj) {
        Unit configureView$lambda$0$11
        configureView$lambda$0$11 = SpeakFragment.configureView$lambda$0$11(SpeakFragment.this, (SpeakListItem) obj)
        return configureView$lambda$0$11
        })
        fragmentSpeakBinding.headerSearchContainer.startGeneratedAiContentButton.setBackground(BackgroundFactory.primaryButton$default(BackgroundFactory.INSTANCE, context, 0.0f, 0.0f, 6, null))
        fragmentSpeakBinding.headerSearchContainer.generatedAiContentClickableArea.setOnClickListener(View.OnClickListener() {             override // android.view.View.OnClickListener
        void onClick(View view) {
        SpeakFragment.configureView$lambda$0$12(SpeakFragment.this, view)
        })
        headerPromptsItemAdapter = SearchPromptItemAdapter(Function1() {             override // kotlin.jvm.functions.Function1
        Object invoke(Object obj) {
        Unit configureView$lambda$0$13
        configureView$lambda$0$13 = SpeakFragment.configureView$lambda$0$13(FragmentSpeakBinding.this, this, (SearchPromptItem) obj)
        return configureView$lambda$0$13
        })
        val recyclerView: RecyclerView = fragmentSpeakBinding.headerSearchContainer.promptsRecyclerView
        val defaultItemAnimator: DefaultItemAnimator = DefaultItemAnimator()
        defaultItemAnimator.setAddDuration(250L)
        defaultItemAnimator.setRemoveDuration(250L)
        recyclerView.setItemAnimator(defaultItemAnimator)
        fragmentSpeakBinding.headerSearchContainer.promptsRecyclerView.setLayoutManager(LinearLayoutManager(context, 0, false))
        fragmentSpeakBinding.headerSearchContainer.promptsRecyclerView.addItemDecoration(RecyclerViewSpacerItemDecoration(0, UIHelper.dip2px(context, 12.0f), false, 5, null))
        val recyclerView2: RecyclerView = fragmentSpeakBinding.headerSearchContainer.promptsRecyclerView
        val searchPromptItemAdapter: SearchPromptItemAdapter = headerPromptsItemAdapter
        if (searchPromptItemAdapter == null) {
        Intrinsics.throwUninitializedPropertyAccessException("headerPromptsItemAdapter")
        searchPromptItemAdapter = null
        recyclerView2.setAdapter(searchPromptItemAdapter)
        fragmentSpeakBinding.headerSearchContainer.searchTypeIcon.setOnClickListener(View.OnClickListener() {             override // android.view.View.OnClickListener
        void onClick(View view) {
        SpeakFragment.configureView$lambda$0$15(SpeakFragment.this, view)
        })
        fragmentSpeakBinding.headerSearchContainer.searchTextView.setOnClickListener(View.OnClickListener() {             override // android.view.View.OnClickListener
        void onClick(View view) {
        SpeakFragment.configureView$lambda$0$16(SpeakFragment.this, view)
        })
        fragmentSpeakBinding.headerSearchContainer.clearTextButton.setOnClickListener(View.OnClickListener() {             override // android.view.View.OnClickListener
        void onClick(View view) {
        SpeakFragment.configureView$lambda$0$17(SpeakFragment.this, view)
        })
        fragmentSpeakBinding.studyBuddyButton.getRoot().setOnClickListener(View.OnClickListener() {             override // android.view.View.OnClickListener
        void onClick(View view) {
        SpeakFragment.configureView$lambda$0$18(SpeakFragment.this, view)
        })
    }
    private var i: Int
    private var insets2: Insets
    private var headerContainer: CardView
    private var cardView: CardView
    private var layoutParams: LayoutParams
    private var marginLayoutParams: MarginLayoutParams
    private var dip2px: Int
    private var root: CardView
    private var cardView2: CardView
    private var layoutParams2: LayoutParams
    private var marginLayoutParams2: MarginLayoutParams
    private var insets: return
    private var speakInteractorInput: SpeakInteractorInput
    private var speakInteractorInput: SpeakInteractorInput
    private var speakInteractorInput: SpeakInteractorInput
    private var speakInteractorInput: SpeakInteractorInput
    private var speakInteractorInput: SpeakInteractorInput
    private var speakInteractorInput: SpeakInteractorInput
    private var speakInteractorInput: SpeakInteractorInput
    private var speakInteractorInput: SpeakInteractorInput
    private var speakInteractorInput: SpeakInteractorInput
    private var speakInteractorInput: SpeakInteractorInput
    private var speakInteractorInput: SpeakInteractorInput
    private var speakInteractorInput: SpeakInteractorInput
    private var promptsRecyclerView: RecyclerView
    private var speakInteractorInput: SpeakInteractorInput
    private var speakInteractorInput: SpeakInteractorInput
    private var speakInteractorInput: SpeakInteractorInput
    private var speakInteractorInput: SpeakInteractorInput
    private var speakInteractorInput: SpeakInteractorInput
    fun configure(interactor: SpeakInteractorInput, router: SpeakRouterInput): Unit {
        interactor = interactor
        router = router
    }
    fun preloadPreviewImages(urls: List<String>): Unit {
        for (String str : urls) {
        if (getContext() != null) {
        val companion: Companion = DownloadImageTask.INSTANCE
        val requireContext: Context = requireContext()
        Intrinsics.checkNotNullExpressionValue(requireContext, "requireContext(...)")
        companion.preload(requireContext, str)
    }
    fun displayLoaderState(visible: Boolean): Unit {
        CircularProgressIndicator circularProgressIndicator
        EdgeToEdgeConstraintLayout edgeToEdgeConstraintLayout
        val fragmentSpeakBinding: FragmentSpeakBinding = binding
        if (fragmentSpeakBinding != null && (edgeToEdgeConstraintLayout = fragmentSpeakBinding.loader) != null) {
        edgeToEdgeConstraintLayout.setVisibility(visible ? 0 : 8)
        val fragmentSpeakBinding2: FragmentSpeakBinding = binding
        if (fragmentSpeakBinding2 == null || (circularProgressIndicator = fragmentSpeakBinding2.loaderProgress) == null) {
        return
        circularProgressIndicator.setIndeterminate(visible)
    }
    fun displayCourse(id: Int): Unit {
        val speakRouterInput: SpeakRouterInput = router
        if (speakRouterInput == null) {
        Intrinsics.throwUninitializedPropertyAccessException("router")
        speakRouterInput = null
        speakRouterInput.openCourse(id)
    }
    fun displayAchievement(achievement: AchievementItem): Unit {
        val speakRouterInput: SpeakRouterInput = router
        if (speakRouterInput == null) {
        Intrinsics.throwUninitializedPropertyAccessException("router")
        speakRouterInput = null
        speakRouterInput.openAchievement(achievement)
    }
    fun displayStreakDayCompleted(streakProgress: StreakProgress): Unit {
        val speakRouterInput: SpeakRouterInput = router
        if (speakRouterInput == null) {
        Intrinsics.throwUninitializedPropertyAccessException("router")
        speakRouterInput = null
        speakRouterInput.openStreakDayCompleted(streakProgress)
    }
    fun displayProfile(): Unit {
        val speakRouterInput: SpeakRouterInput = router
        if (speakRouterInput == null) {
        Intrinsics.throwUninitializedPropertyAccessException("router")
        speakRouterInput = null
        speakRouterInput.openProfile()
    }
    fun displayCourseList(): Unit {
        val speakRouterInput: SpeakRouterInput = router
        if (speakRouterInput == null) {
        Intrinsics.throwUninitializedPropertyAccessException("router")
        speakRouterInput = null
        speakRouterInput.openCourseList()
    }
    fun displayPhrasePackList(): Unit {
        val speakRouterInput: SpeakRouterInput = router
        if (speakRouterInput == null) {
        Intrinsics.throwUninitializedPropertyAccessException("router")
        speakRouterInput = null
        speakRouterInput.openPhrasePackList()
    }
    fun displayFreeSpeakingList(): Unit {
        val speakRouterInput: SpeakRouterInput = router
        if (speakRouterInput == null) {
        Intrinsics.throwUninitializedPropertyAccessException("router")
        speakRouterInput = null
        speakRouterInput.openFreeSpeakingList()
    }
    fun displayReadingChats(): Unit {
        val speakRouterInput: SpeakRouterInput = router
        if (speakRouterInput == null) {
        Intrinsics.throwUninitializedPropertyAccessException("router")
        speakRouterInput = null
        speakRouterInput.openReadingChats()
    }
    fun displaySectionsOrder(sectionPositions: List<SpeakPracticeType>): Unit {
        val fragmentSpeakBinding: FragmentSpeakBinding = binding
        if (fragmentSpeakBinding != null) {
        List<? extends SpeakPracticeType> list = sectionPositions
        val it: Iterator<T> = list.iterator()
        while (it.hasNext()) {
        val i: Int = WhenMappings.$EnumSwitchMapping$0[((SpeakPracticeType) it.next()).ordinal()]
        if (i == 1) {
        fragmentSpeakBinding.sectionsContainer.removeView(fragmentSpeakBinding.freeSpeakingSection)
        } else if (i == 2) {
        fragmentSpeakBinding.sectionsContainer.removeView(fragmentSpeakBinding.readingChatsSection)
        } else if (i == 3) {
        fragmentSpeakBinding.sectionsContainer.removeView(fragmentSpeakBinding.experiencesSection)
        } else {
        if (i != 4) {
        throw NoWhenBranchMatchedException()
        fragmentSpeakBinding.sectionsContainer.removeView(fragmentSpeakBinding.pronunciationSection)
        val it2: Iterator<T> = list.iterator()
        while (it2.hasNext()) {
        val i2: Int = WhenMappings.$EnumSwitchMapping$0[((SpeakPracticeType) it2.next()).ordinal()]
        if (i2 == 1) {
        fragmentSpeakBinding.sectionsContainer.addView(fragmentSpeakBinding.freeSpeakingSection)
        } else if (i2 == 2) {
        fragmentSpeakBinding.sectionsContainer.addView(fragmentSpeakBinding.readingChatsSection)
        } else if (i2 == 3) {
        fragmentSpeakBinding.sectionsContainer.addView(fragmentSpeakBinding.experiencesSection)
        } else {
        if (i2 != 4) {
        throw NoWhenBranchMatchedException()
        fragmentSpeakBinding.sectionsContainer.addView(fragmentSpeakBinding.pronunciationSection)
    }
    fun displayFreeSpeakingItems(items: List<SpeakListItem>): Unit {
        SpeakSectionComponent speakSectionComponent
        val fragmentSpeakBinding: FragmentSpeakBinding = binding
        if (fragmentSpeakBinding == null || (speakSectionComponent = fragmentSpeakBinding.freeSpeakingSection) == null) {
        return
        speakSectionComponent.setItems(items)
    }
    fun displayReadingChatItems(items: List<SpeakListItem>): Unit {
        SpeakSectionComponent speakSectionComponent
        val fragmentSpeakBinding: FragmentSpeakBinding = binding
        if (fragmentSpeakBinding == null || (speakSectionComponent = fragmentSpeakBinding.readingChatsSection) == null) {
        return
        speakSectionComponent.setItems(items)
    }
    fun displayCourseItems(items: List<SpeakListItem>): Unit {
        SpeakSectionComponent speakSectionComponent
        val fragmentSpeakBinding: FragmentSpeakBinding = binding
        if (fragmentSpeakBinding == null || (speakSectionComponent = fragmentSpeakBinding.experiencesSection) == null) {
        return
        speakSectionComponent.setItems(items)
    }
    fun displayPronunciationItems(items: List<SpeakListItem>): Unit {
        SpeakSectionComponent speakSectionComponent
        val fragmentSpeakBinding: FragmentSpeakBinding = binding
        if (fragmentSpeakBinding == null || (speakSectionComponent = fragmentSpeakBinding.pronunciationSection) == null) {
        return
        speakSectionComponent.setItems(items)
    }
    fun displayChatPractice(chatId: Int, chatDifficulty: String, isFreeSpeaking: Boolean, isUserGenerated: Boolean): Unit {
        val speakRouterInput: SpeakRouterInput = router
        if (speakRouterInput == null) {
        Intrinsics.throwUninitializedPropertyAccessException("router")
        speakRouterInput = null
        speakRouterInput.openChatPractice(chatId, chatDifficulty, isFreeSpeaking, isUserGenerated)
    }
    fun displayLeaderboardResult(data: LeaderboardResultData): Unit {
        val speakRouterInput: SpeakRouterInput = router
        if (speakRouterInput == null) {
        Intrinsics.throwUninitializedPropertyAccessException("router")
        speakRouterInput = null
        speakRouterInput.openLeaderboardResult(data)
    }
    fun displayGeneratedAiContentData(aiContent: AiContentDisplayData, available: Boolean): Unit {
        val context: Context = getContext()
        if (context == null) {
        return
        val dip2px: Int = UIHelper.dip2px(context, 132.0f)
        val dip2px2: Int = UIHelper.dip2px(context, 200.0f)
        val fragmentSpeakBinding: FragmentSpeakBinding = binding
        if (fragmentSpeakBinding != null) {
        if (aiContent.getType() == AiContentType.AI_CHAT) {
        val generatedAiContentLogo: ImageView = fragmentSpeakBinding.headerSearchContainer.generatedAiContentLogo
        Intrinsics.checkNotNullExpressionValue(generatedAiContentLogo, "generatedAiContentLogo")
        val imageView: ImageView = generatedAiContentLogo
        val layoutParams: LayoutParams = imageView.getLayoutParams()
        if (layoutParams != null) {
        layoutParams.height = dip2px2
        layoutParams.width = dip2px2
        imageView.setLayoutParams(layoutParams)
        val generatedAiContentLogo2: ImageView = fragmentSpeakBinding.headerSearchContainer.generatedAiContentLogo
        Intrinsics.checkNotNullExpressionValue(generatedAiContentLogo2, "generatedAiContentLogo")
        DownloadImageTask.execute$default(DownloadImageTask(generatedAiContentLogo2), aiContent.getImage(), null, 2, null)
        } else {
        throw NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams")
        } else {
        val generatedAiContentLogo3: ImageView = fragmentSpeakBinding.headerSearchContainer.generatedAiContentLogo
        Intrinsics.checkNotNullExpressionValue(generatedAiContentLogo3, "generatedAiContentLogo")
        val imageView2: ImageView = generatedAiContentLogo3
        val layoutParams2: LayoutParams = imageView2.getLayoutParams()
        if (layoutParams2 != null) {
        layoutParams2.height = dip2px
        layoutParams2.width = dip2px
        imageView2.setLayoutParams(layoutParams2)
        fragmentSpeakBinding.headerSearchContainer.generatedAiContentLogo.setImageResource(aiContent.getType().getCoverImage())
        } else {
        throw NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams")
        fragmentSpeakBinding.headerSearchContainer.generatedAiContentTypeIcon.setImageResource(aiContent.getType().getInactiveIcon())
        fragmentSpeakBinding.headerSearchContainer.generatedAiContentTypeText.setText(aiContent.getType().getTitleRes())
        fragmentSpeakBinding.headerSearchContainer.generatedAiContentTitle.setText(aiContent.getTitle())
        fragmentSpeakBinding.headerSearchContainer.generatedAiContentProgress.setDashCount(aiContent.getTotal())
        if (aiContent.getStarted()) {
        val generatedAiContentProgress: DashedCircularProgressView = fragmentSpeakBinding.headerSearchContainer.generatedAiContentProgress
        Intrinsics.checkNotNullExpressionValue(generatedAiContentProgress, "generatedAiContentProgress")
        generatedAiContentProgress.setVisibility(0)
        val generatedAiContentGoalsStar: ImageView = fragmentSpeakBinding.headerSearchContainer.generatedAiContentGoalsStar
        Intrinsics.checkNotNullExpressionValue(generatedAiContentGoalsStar, "generatedAiContentGoalsStar")
        generatedAiContentGoalsStar.setVisibility(0)
        fragmentSpeakBinding.headerSearchContainer.generatedAiContentProgress.setProgress(aiContent.getCompleted())
        fragmentSpeakBinding.headerSearchContainer.generatedAiContentGoalsStar.setImageResource(aiContent.getCompleted() > 0 ? R.drawable.ic_star_24_yellow : R.drawable.ic_star_24_label03_70)
        } else {
        val generatedAiContentProgress2: DashedCircularProgressView = fragmentSpeakBinding.headerSearchContainer.generatedAiContentProgress
        Intrinsics.checkNotNullExpressionValue(generatedAiContentProgress2, "generatedAiContentProgress")
        generatedAiContentProgress2.setVisibility(8)
        val generatedAiContentGoalsStar2: ImageView = fragmentSpeakBinding.headerSearchContainer.generatedAiContentGoalsStar
        Intrinsics.checkNotNullExpressionValue(generatedAiContentGoalsStar2, "generatedAiContentGoalsStar")
        generatedAiContentGoalsStar2.setVisibility(8)
        if (available) {
        val startGeneratedAiContentButtonLockIcon: ImageView = fragmentSpeakBinding.headerSearchContainer.startGeneratedAiContentButtonLockIcon
        Intrinsics.checkNotNullExpressionValue(startGeneratedAiContentButtonLockIcon, "startGeneratedAiContentButtonLockIcon")
        startGeneratedAiContentButtonLockIcon.setVisibility(8)
        if (aiContent.getStarted()) {
        fragmentSpeakBinding.headerSearchContainer.startGeneratedAiContentButtonText.setText(R.string.common_continue)
        return
        } else {
        fragmentSpeakBinding.headerSearchContainer.startGeneratedAiContentButtonText.setText(R.string.personalizing_button_start)
        return
        val startGeneratedAiContentButtonLockIcon2: ImageView = fragmentSpeakBinding.headerSearchContainer.startGeneratedAiContentButtonLockIcon
        Intrinsics.checkNotNullExpressionValue(startGeneratedAiContentButtonLockIcon2, "startGeneratedAiContentButtonLockIcon")
        startGeneratedAiContentButtonLockIcon2.setVisibility(0)
        fragmentSpeakBinding.headerSearchContainer.startGeneratedAiContentButtonText.setText(R.string.screen_journey_unlock)
    }
    fun displayHeaderPromptItems(items: List<SearchPromptItem>): Unit {
        val searchPromptItemAdapter: SearchPromptItemAdapter = headerPromptsItemAdapter
        if (searchPromptItemAdapter == null) {
        Intrinsics.throwUninitializedPropertyAccessException("headerPromptsItemAdapter")
        searchPromptItemAdapter = null
        searchPromptItemAdapter.submitList(items, Runnable() {             override // java.lang.Runnable
        void run() {
        SpeakFragment.displayHeaderPromptItems$lambda$0(SpeakFragment.this)
        })
    }
    private var speakHeaderSearchContainerBinding: SpeakHeaderSearchContainerBinding
    private var recyclerView: RecyclerView
    private var fragmentSpeakBinding: FragmentSpeakBinding
    fun Runnable(): new {
        override // java.lang.Runnable
        void run() {
        SpeakFragment.displayHeaderPromptItems$lambda$0$0(SpeakFragment.this)
    }
    private var speakHeaderSearchContainerBinding: SpeakHeaderSearchContainerBinding
    private var recyclerView: RecyclerView
    private var fragmentSpeakBinding: FragmentSpeakBinding
    fun displayGeneratedAiContentVisibility(visible: Boolean, animate: Boolean): Unit {
        SpeakHeaderSearchContainerBinding speakHeaderSearchContainerBinding
        ConstraintLayout constraintLayout
        Context context
        val fragmentSpeakBinding: FragmentSpeakBinding = binding
        if (fragmentSpeakBinding == null || (speakHeaderSearchContainerBinding = fragmentSpeakBinding.headerSearchContainer) == null || (constraintLayout = speakHeaderSearchContainerBinding.generatedAiContentContainer) == null || (context = getContext()) == null) {
        return
        val dip2px: Int = visible ? UIHelper.dip2px(context, 246.0f) : 0
        if (animate) {
        animateContainerHeight(constraintLayout, dip2px)
        } else {
        setContainerHeight(constraintLayout, dip2px)
    }
    fun animateContainerHeight(container: View, toHeightPx: Int): Unit {
        val ofInt: ValueAnimator = ValueAnimator.ofInt(container.getHeight(), toHeightPx)
        ofInt.addUpdateListener(ValueAnimator.AnimatorUpdateListener() {             override // android.animation.ValueAnimator.AnimatorUpdateListener
        void onAnimationUpdate(ValueAnimator valueAnimator) {
        SpeakFragment.animateContainerHeight$lambda$0(container, valueAnimator)
        })
        ofInt.setDuration(250L)
        ofInt.start()
    }
    private var animatedValue: Any
    private var intValue: Int
    private var layoutParams: LayoutParams
    fun displayHeaderPromptsVisibility(visible: Boolean): Unit {
        SpeakHeaderSearchContainerBinding speakHeaderSearchContainerBinding
        NestedScrollableHost nestedScrollableHost
        val fragmentSpeakBinding: FragmentSpeakBinding = binding
        if (fragmentSpeakBinding == null || (speakHeaderSearchContainerBinding = fragmentSpeakBinding.headerSearchContainer) == null || (nestedScrollableHost = speakHeaderSearchContainerBinding.promptsContainer) == null) {
        return
        nestedScrollableHost.setVisibility(visible ? 0 : 8)
    }
    fun displaySkeletonVisibility(visible: Boolean): Unit {
        SpeakHeaderSearchContainerBinding speakHeaderSearchContainerBinding
        SpeakHeaderAiContentSkeletonBinding speakHeaderAiContentSkeletonBinding
        ShimmerLayout root
        val fragmentSpeakBinding: FragmentSpeakBinding = binding
        if (fragmentSpeakBinding == null || (speakHeaderSearchContainerBinding = fragmentSpeakBinding.headerSearchContainer) == null || (speakHeaderAiContentSkeletonBinding = speakHeaderSearchContainerBinding.skeletonView) == null || (root = speakHeaderAiContentSkeletonBinding.getRoot()) == null) {
        return
        root.setVisibility(visible ? 0 : 8)
    }
    fun displayHeaderSearchText(text: String): Unit {
        FragmentSpeakBinding fragmentSpeakBinding
        if (getContext() == null || (fragmentSpeakBinding = binding) == null) {
        return
        val str: String = text
        if (str.length() == 0) {
        fragmentSpeakBinding.headerSearchContainer.searchTextView.setText(R.string.screen_speak_search_placeholder)
        } else {
        fragmentSpeakBinding.headerSearchContainer.searchTextView.setText(str)
        val clearTextButton: ImageView = fragmentSpeakBinding.headerSearchContainer.clearTextButton
        Intrinsics.checkNotNullExpressionValue(clearTextButton, "clearTextButton")
        clearTextButton.setVisibility(str.length() > 0 ? 0 : 8)
        val textGradientView: View = fragmentSpeakBinding.headerSearchContainer.textGradientView
        Intrinsics.checkNotNullExpressionValue(textGradientView, "textGradientView")
        textGradientView.setVisibility(8)
        val z: Boolean = fragmentSpeakBinding.headerSearchContainer.searchTextView.getPaint().measureText(text) < ((float) fragmentSpeakBinding.headerSearchContainer.searchTextView.getWidth())
        val resources: Resources = getResources()
        Intrinsics.checkNotNullExpressionValue(resources, "getResources(...)")
        if (ResourcesExtKt.isRtl(resources)) {
        if (StringExtKt.isRtlText(text)) {
        val textGradientView2: View = fragmentSpeakBinding.headerSearchContainer.textGradientView
        Intrinsics.checkNotNullExpressionValue(textGradientView2, "textGradientView")
        textGradientView2.setVisibility(str.length() > 0 ? 0 : 8)
        fragmentSpeakBinding.headerSearchContainer.searchTextView.setTextAlignment(5)
        return
        if (z) {
        fragmentSpeakBinding.headerSearchContainer.searchTextView.setTextAlignment(5)
        return
        } else {
        fragmentSpeakBinding.headerSearchContainer.searchTextView.setTextAlignment(2)
        return
        if (StringExtKt.isRtlText(text)) {
        if (z) {
        fragmentSpeakBinding.headerSearchContainer.searchTextView.setTextAlignment(5)
        return
        } else {
        fragmentSpeakBinding.headerSearchContainer.searchTextView.setTextAlignment(2)
        return
        val textGradientView3: View = fragmentSpeakBinding.headerSearchContainer.textGradientView
        Intrinsics.checkNotNullExpressionValue(textGradientView3, "textGradientView")
        textGradientView3.setVisibility(str.length() > 0 ? 0 : 8)
        fragmentSpeakBinding.headerSearchContainer.searchTextView.setTextAlignment(5)
    }
    fun displayLanguagesForStudyBuddy(): Unit {
        val speakRouterInput: SpeakRouterInput = router
        if (speakRouterInput == null) {
        Intrinsics.throwUninitializedPropertyAccessException("router")
        speakRouterInput = null
        speakRouterInput.openLanguagesScreen(studyBuddyLanguagesLauncher)
    }
    fun displayStudyBuddy(): Unit {
        val speakRouterInput: SpeakRouterInput = router
        if (speakRouterInput == null) {
        Intrinsics.throwUninitializedPropertyAccessException("router")
        speakRouterInput = null
        speakRouterInput.openStudyBuddy()
    }
    fun displayLimitExceededMessage(): Unit {
        if (!getLifecycle().getState().isAtLeast(Lifecycle.State.RESUMED) || getActivity() == null) {
        return
        val requireActivity: FragmentActivity = requireActivity()
        Intrinsics.checkNotNullExpressionValue(requireActivity, "requireActivity(...)")
        val duration: Builder = InnerNotificationBanner.Builder(requireActivity, null, 2, 0 == true ? 1 : 0).type(InnerNotificationBanner.NotificationType.INFORMATION).duration(5000L)
        val string: String = getString(R.string.screen_speak_search_daily_limit_reached)
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)")
        duration.title(string).show()
    }
    fun onResume(): Unit {
        super.onResume()
        val speakInteractorInput: SpeakInteractorInput = interactor
        if (speakInteractorInput == null) {
        Intrinsics.throwUninitializedPropertyAccessException("interactor")
        speakInteractorInput = null
        speakInteractorInput.onResume()
    }
    fun displayPaywall(source: Source): Unit {
        val speakRouterInput: SpeakRouterInput = router
        if (speakRouterInput == null) {
        Intrinsics.throwUninitializedPropertyAccessException("router")
        speakRouterInput = null
        speakRouterInput.openPaywall(source)
    }
    fun displayPhrasePack(packId: Int, isAiContent: Boolean): Unit {
        val speakRouterInput: SpeakRouterInput = router
        if (speakRouterInput == null) {
        Intrinsics.throwUninitializedPropertyAccessException("router")
        speakRouterInput = null
        speakRouterInput.openPhrasePack(packId, isAiContent)
    }
    fun displayAiContentTypeIcon(aiTabLayoutItemType: AiTabLayoutItemType): Unit {
        SpeakHeaderSearchContainerBinding speakHeaderSearchContainerBinding
        ImageView imageView
        val fragmentSpeakBinding: FragmentSpeakBinding = binding
        if (fragmentSpeakBinding == null || (speakHeaderSearchContainerBinding = fragmentSpeakBinding.headerSearchContainer) == null || (imageView = speakHeaderSearchContainerBinding.searchTypeIcon) == null) {
        return
        imageView.setImageResource(aiTabLayoutItemType.getAiContentType().getActiveIcon())
    }
    fun displayWordsToLearn(aiContentId: Int): Unit {
        val speakRouterInput: SpeakRouterInput = router
        if (speakRouterInput == null) {
        Intrinsics.throwUninitializedPropertyAccessException("router")
        speakRouterInput = null
        speakRouterInput.openWordsToLearn(wordsToLearnResultLauncher, aiContentId)
    }
    fun displayWordsPractice(selectedWords: List<Integer>): Unit {
        val speakRouterInput: SpeakRouterInput = router
        if (speakRouterInput == null) {
        Intrinsics.throwUninitializedPropertyAccessException("router")
        speakRouterInput = null
        speakRouterInput.openWordsPractice(selectedWords)
    }
    fun displayGenerateCustomPracticeTooltip(): Unit {
        FragmentSpeakBinding fragmentSpeakBinding
        SpeakHeaderSearchContainerBinding speakHeaderSearchContainerBinding
        if (getContext() == null || (fragmentSpeakBinding = binding) == null || (speakHeaderSearchContainerBinding = fragmentSpeakBinding.headerSearchContainer) == null) {
        return
        val requireContext: Context = requireContext()
        Intrinsics.checkNotNullExpressionValue(requireContext, "requireContext(...)")
        val speakFragment: SpeakFragment = this
        val searchBorder: GradientBorderView = speakHeaderSearchContainerBinding.searchBorder
        Intrinsics.checkNotNullExpressionValue(searchBorder, "searchBorder")
        val modalTextTooltip: ModalTextTooltip = ModalTextTooltip(requireContext, speakFragment, searchBorder, BalloonAlign.BOTTOM, -2, ModalTextTooltip.HighlightShape.ROUND_RECT, ModalTextTooltip.AnchorActionType.CLICK, R.string.screen_speak_tooltip_generate_custom_practice)
        val searchTypeIcon: ImageView = speakHeaderSearchContainerBinding.searchTypeIcon
        Intrinsics.checkNotNullExpressionValue(searchTypeIcon, "searchTypeIcon")
        val searchTextView: TextView = speakHeaderSearchContainerBinding.searchTextView
        Intrinsics.checkNotNullExpressionValue(searchTextView, "searchTextView")
        val clearTextButton: ImageView = speakHeaderSearchContainerBinding.clearTextButton
        Intrinsics.checkNotNullExpressionValue(clearTextButton, "clearTextButton")
        modalTextTooltip.setClickableViews(listOf((Object[]) View[]{searchTypeIcon, searchTextView, clearTextButton})).show()
    }
    fun displayGrammarExercise(aiContentId: Int): Unit {
        val speakRouterInput: SpeakRouterInput = router
        if (speakRouterInput == null) {
        Intrinsics.throwUninitializedPropertyAccessException("router")
        speakRouterInput = null
        speakRouterInput.openGrammarExercise(grammarExerciseResultLauncher, aiContentId)
    }
    fun displayGrammarSpeaking(aiContentId: Int): Unit {
        val speakRouterInput: SpeakRouterInput = router
        if (speakRouterInput == null) {
        Intrinsics.throwUninitializedPropertyAccessException("router")
        speakRouterInput = null
        speakRouterInput.openGrammarSpeaking(aiContentId)
    }
    fun displaySearchHistory(searchText: String, selectedTab: Int): Unit {
        val speakRouterInput: SpeakRouterInput = router
        if (speakRouterInput == null) {
        Intrinsics.throwUninitializedPropertyAccessException("router")
        speakRouterInput = null
        speakRouterInput.openSearchHistory(searchText, selectedTab)
    }
    fun displayGiftPurchaseScreen(): Unit {
        val speakRouterInput: SpeakRouterInput = router
        if (speakRouterInput == null) {
        Intrinsics.throwUninitializedPropertyAccessException("router")
        speakRouterInput = null
        speakRouterInput.openGiftPurchaseScreen()
    }
    fun showPaywallBadge(currentPaywallType: PaywallType, trialAvailable: Boolean, expirationMillis: Long, discount: Int): Unit {
        val fragmentSpeakBinding: FragmentSpeakBinding = binding
        if (fragmentSpeakBinding != null) {
        fragmentSpeakBinding.paywallBadge.setVisibility(0)
        fragmentSpeakBinding.paywallBadge.setData(currentPaywallType, trialAvailable, expirationMillis, discount)
    }
    fun updatePaywallBadgeTimer(hours: String, minutes: String, seconds: String, warning: Boolean): Unit {
        val fragmentSpeakBinding: FragmentSpeakBinding = binding
        if (fragmentSpeakBinding != null) {
        fragmentSpeakBinding.paywallBadge.updateTimer(hours, minutes, seconds, warning)
    }
    fun hidePaywallBadge(): Unit {
        val fragmentSpeakBinding: FragmentSpeakBinding = binding
        if (fragmentSpeakBinding != null) {
        fragmentSpeakBinding.paywallBadge.setVisibility(8)
        val paywallBadge: PaywallBadge = fragmentSpeakBinding.paywallBadge
        Intrinsics.checkNotNullExpressionValue(paywallBadge, "paywallBadge")
        PaywallBadge.setData$default(paywallBadge, PaywallType.NONE, false, 0L, 0, 14, null)
    }
    fun showGiftBadge(image: String, text: String): Unit {
        val fragmentSpeakBinding: FragmentSpeakBinding = binding
        if (fragmentSpeakBinding != null) {
        fragmentSpeakBinding.giftBadge.setVisibility(0)
        fragmentSpeakBinding.giftBadge.setData(image, text)
    }
    fun hideGiftBadge(): Unit {
        val fragmentSpeakBinding: FragmentSpeakBinding = binding
        if (fragmentSpeakBinding != null) {
        fragmentSpeakBinding.giftBadge.setVisibility(8)
    }
    fun setContainerHeight(container: View, heightPx: Int): Unit {
        val layoutParams: LayoutParams = container.getLayoutParams()
        if (layoutParams != null) {
        layoutParams.height = heightPx
        container.setLayoutParams(layoutParams)
        return
        throw NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams")
    }
}
