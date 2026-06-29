package com.lolaspeak.lolaspeak.modules.phrasepacklist.activity

import android.content.Context
import android.content.res.Resources
import android.os.Bundle
import android.view.View
import androidx.activity.result.ActivityResultCallback
import androidx.activity.result.ActivityResultLauncher
import androidx.core.graphics.Insets
import androidx.core.view.OnApplyWindowInsetsListener
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.ConcatAdapter
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.lolaspeak.lolaspeak.components.LocalizedActivity
import com.lolaspeak.lolaspeak.components.SpeakListHeaderAdapter
import com.lolaspeak.lolaspeak.databinding.ActivityPhrasePackListBinding
import com.lolaspeak.lolaspeak.extensions.ResourcesExtKt
import com.lolaspeak.lolaspeak.extensions.ViewExtKt
import com.lolaspeak.lolaspeak.modules.achievement.model.AchievementItem
import com.lolaspeak.lolaspeak.modules.contentfilter.activity.ContentFilterResultContract
import com.lolaspeak.lolaspeak.modules.contentfilter.model.ContentFilter
import com.lolaspeak.lolaspeak.modules.contentfilter.model.ContentFilterKind
import com.lolaspeak.lolaspeak.modules.contentfilter.model.ContentFilterRequest
import com.lolaspeak.lolaspeak.modules.phrasepacklist.PhrasePackListConfigurator
import com.lolaspeak.lolaspeak.modules.phrasepacklist.adapters.PhrasePackListItemAdapter
import com.lolaspeak.lolaspeak.modules.phrasepacklist.interactor.PhrasePackListInteractorInput
import com.lolaspeak.lolaspeak.modules.phrasepacklist.model.PhrasePackListItem
import com.lolaspeak.lolaspeak.modules.phrasepacklist.router.PhrasePackListRouterInput
import com.lolaspeak.lolaspeak.modules.speak.model.SpeakPracticeType
import com.lolaspeak.lolaspeak.networking.model.streak.StreakProgress
import com.r0adkll.slidr.Slidr
import java.util.List
import kotlin.Unit
import kotlin.jvm.functions.Function0
import kotlin.jvm.functions.Function1
class PhrasePackListActivity : LocalizedActivity implements PhrasePackListActivityInput {
    private var k: ,
    private val contentFilterPickerLauncher: ActivityResultLauncher<ContentFilterRequest>
    private var interactor: PhrasePackListInteractorInput
    private var phrasePackListHeaderAdapter: SpeakListHeaderAdapter
    private var phrasePackListItemAdapter: PhrasePackListItemAdapter
    private var router: PhrasePackListRouterInput
    fun PhrasePackListActivity(): public {
        val registerForActivityResult: ActivityResultLauncher<ContentFilterRequest> = registerForActivityResult(ContentFilterResultContract(), ActivityResultCallback() {             override // androidx.activity.result.ActivityResultCallback
        void onActivityResult(Object obj) {
        PhrasePackListActivity.contentFilterPickerLauncher$lambda$0(PhrasePackListActivity.this, (ContentFilter) obj)
        })
        Intrinsics.checkNotNullExpressionValue(registerForActivityResult, "registerForActivityResult(...)")
        contentFilterPickerLauncher = registerForActivityResult
    }
    private var phrasePackListInteractorInput: PhrasePackListInteractorInput
    fun onCreate(savedInstanceState: Bundle): Unit {
        super.onCreate(savedInstanceState)
        val inflate: ActivityPhrasePackListBinding = ActivityPhrasePackListBinding.inflate(getLayoutInflater())
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)")
        binding = inflate
        if (inflate == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        inflate = null
        setContentView(inflate.getRoot())
        val resources: Resources = getResources()
        Intrinsics.checkNotNullExpressionValue(resources, "getResources(...)")
        if (!ResourcesExtKt.isRtl(resources)) {
        Slidr.attach(this)
        PhrasePackListConfigurator.INSTANCE.configure(this)
        configureView()
    }
    fun configure(interactor: PhrasePackListInteractorInput, router: PhrasePackListRouterInput): Unit {
        interactor = interactor
        router = router
    }
    fun configureView(): Unit {
        val activityPhrasePackListBinding: ActivityPhrasePackListBinding = binding
        val phrasePackListItemAdapter: PhrasePackListItemAdapter = null
        if (activityPhrasePackListBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityPhrasePackListBinding = null
        ViewCompat.setOnApplyWindowInsetsListener(activityPhrasePackListBinding.phrasePackListRecyclerView, OnApplyWindowInsetsListener() {             override // androidx.core.view.OnApplyWindowInsetsListener
        WindowInsetsCompat onApplyWindowInsets(View view, WindowInsetsCompat windowInsetsCompat) {
        WindowInsetsCompat configureView$lambda$0
        configureView$lambda$0 = PhrasePackListActivity.configureView$lambda$0(view, windowInsetsCompat)
        return configureView$lambda$0
        })
        val gridLayoutManager: GridLayoutManager = GridLayoutManager((Context) this, 2, 1, false)
        gridLayoutManager.setSpanSizeLookup(GridLayoutManager.SpanSizeLookup() {             override // androidx.recyclerview.widget.GridLayoutManager.SpanSizeLookup
        int getSpanSize(int position) {
        val position: return == 0 ? 2 : 1
        })
        val activityPhrasePackListBinding2: ActivityPhrasePackListBinding = binding
        if (activityPhrasePackListBinding2 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityPhrasePackListBinding2 = null
        activityPhrasePackListBinding2.phrasePackListRecyclerView.setLayoutManager(gridLayoutManager)
        val activityPhrasePackListBinding3: ActivityPhrasePackListBinding = binding
        if (activityPhrasePackListBinding3 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityPhrasePackListBinding3 = null
        activityPhrasePackListBinding3.phrasePackListRecyclerView.setItemAnimator(null)
        val speakListHeaderAdapter: SpeakListHeaderAdapter = SpeakListHeaderAdapter(Function0() {             override // kotlin.jvm.functions.Function0
        Object invoke() {
        Unit configureView$lambda$1
        configureView$lambda$1 = PhrasePackListActivity.configureView$lambda$1(PhrasePackListActivity.this)
        return configureView$lambda$1
        }, Function0() {             override // kotlin.jvm.functions.Function0
        Object invoke() {
        Unit configureView$lambda$2
        configureView$lambda$2 = PhrasePackListActivity.configureView$lambda$2(PhrasePackListActivity.this)
        return configureView$lambda$2
        }, Function1() {             override // kotlin.jvm.functions.Function1
        Object invoke(Object obj) {
        Unit configureView$lambda$3
        configureView$lambda$3 = PhrasePackListActivity.configureView$lambda$3(PhrasePackListActivity.this, (ContentFilterKind) obj)
        return configureView$lambda$3
        })
        phrasePackListHeaderAdapter = speakListHeaderAdapter
        speakListHeaderAdapter.setData(SpeakPracticeType.PRONUNCIATION, true)
        phrasePackListItemAdapter = PhrasePackListItemAdapter(Function1() {             override // kotlin.jvm.functions.Function1
        Object invoke(Object obj) {
        Unit configureView$lambda$4
        configureView$lambda$4 = PhrasePackListActivity.configureView$lambda$4(PhrasePackListActivity.this, (PhrasePackListItem) obj)
        return configureView$lambda$4
        })
        val activityPhrasePackListBinding4: ActivityPhrasePackListBinding = binding
        if (activityPhrasePackListBinding4 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityPhrasePackListBinding4 = null
        val recyclerView: RecyclerView = activityPhrasePackListBinding4.phrasePackListRecyclerView
        val adapterArr: Array<Adapter> = RecyclerView.Adapter[2]
        val speakListHeaderAdapter2: SpeakListHeaderAdapter = phrasePackListHeaderAdapter
        if (speakListHeaderAdapter2 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("phrasePackListHeaderAdapter")
        speakListHeaderAdapter2 = null
        adapterArr[0] = speakListHeaderAdapter2
        val phrasePackListItemAdapter2: PhrasePackListItemAdapter = phrasePackListItemAdapter
        if (phrasePackListItemAdapter2 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("phrasePackListItemAdapter")
        } else {
        phrasePackListItemAdapter = phrasePackListItemAdapter2
        adapterArr[1] = phrasePackListItemAdapter
        recyclerView.setAdapter(ConcatAdapter((RecyclerView.Adapter<? extends RecyclerView.ViewHolder>[]) adapterArr))
    }
    private var insets2: Insets
    private var insets: return
    private var phrasePackListInteractorInput: PhrasePackListInteractorInput
    private var phrasePackListInteractorInput: PhrasePackListInteractorInput
    private var phrasePackListInteractorInput: PhrasePackListInteractorInput
    private var activityPhrasePackListBinding: ActivityPhrasePackListBinding
    private var phrasePackListInteractorInput: PhrasePackListInteractorInput
    private var phrasePackListRecyclerView: RecyclerView
    private var phrasePackListInteractorInput2: PhrasePackListInteractorInput
    fun onResume(): Unit {
        super.onResume()
        val phrasePackListInteractorInput: PhrasePackListInteractorInput = interactor
        if (phrasePackListInteractorInput == null) {
        Intrinsics.throwUninitializedPropertyAccessException("interactor")
        phrasePackListInteractorInput = null
        phrasePackListInteractorInput.onResume()
    }
    fun close(): Unit {
        val phrasePackListRouterInput: PhrasePackListRouterInput = router
        if (phrasePackListRouterInput == null) {
        Intrinsics.throwUninitializedPropertyAccessException("router")
        phrasePackListRouterInput = null
        phrasePackListRouterInput.close()
    }
    fun displayPhrasePack(packId: Int): Unit {
        val phrasePackListRouterInput: PhrasePackListRouterInput = router
        if (phrasePackListRouterInput == null) {
        Intrinsics.throwUninitializedPropertyAccessException("router")
        phrasePackListRouterInput = null
        phrasePackListRouterInput.openPhrasePack(packId)
    }
    fun displayPhrasePacks(packs: List<PhrasePackListItem>): Unit {
        val phrasePackListItemAdapter: PhrasePackListItemAdapter = phrasePackListItemAdapter
        val activityPhrasePackListBinding: ActivityPhrasePackListBinding = null
        if (phrasePackListItemAdapter == null) {
        Intrinsics.throwUninitializedPropertyAccessException("phrasePackListItemAdapter")
        phrasePackListItemAdapter = null
        phrasePackListItemAdapter.submitList(packs)
        val activityPhrasePackListBinding2: ActivityPhrasePackListBinding = binding
        if (activityPhrasePackListBinding2 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        } else {
        activityPhrasePackListBinding = activityPhrasePackListBinding2
        activityPhrasePackListBinding.loader.setVisibility(8)
    }
    fun displayAchievement(achievement: AchievementItem): Unit {
        val phrasePackListRouterInput: PhrasePackListRouterInput = router
        if (phrasePackListRouterInput == null) {
        Intrinsics.throwUninitializedPropertyAccessException("router")
        phrasePackListRouterInput = null
        phrasePackListRouterInput.openAchievement(achievement)
    }
    fun displayStreakDayCompleted(streakProgress: StreakProgress): Unit {
        val phrasePackListRouterInput: PhrasePackListRouterInput = router
        if (phrasePackListRouterInput == null) {
        Intrinsics.throwUninitializedPropertyAccessException("router")
        phrasePackListRouterInput = null
        phrasePackListRouterInput.openStreakDayCompleted(streakProgress)
    }
    fun displayPaywall(): Unit {
        val phrasePackListRouterInput: PhrasePackListRouterInput = router
        if (phrasePackListRouterInput == null) {
        Intrinsics.throwUninitializedPropertyAccessException("router")
        phrasePackListRouterInput = null
        phrasePackListRouterInput.openPaywall()
    }
    fun displayWinbackOffer(): Unit {
        val phrasePackListRouterInput: PhrasePackListRouterInput = router
        if (phrasePackListRouterInput == null) {
        Intrinsics.throwUninitializedPropertyAccessException("router")
        phrasePackListRouterInput = null
        phrasePackListRouterInput.openWinbackOffer()
    }
    fun displayContentFilterPicker(contentFilterRequest: ContentFilterRequest): Unit {
        val phrasePackListRouterInput: PhrasePackListRouterInput = router
        if (phrasePackListRouterInput == null) {
        Intrinsics.throwUninitializedPropertyAccessException("router")
        phrasePackListRouterInput = null
        phrasePackListRouterInput.openContentFilterPicker(contentFilterPickerLauncher, contentFilterRequest)
    }
    fun displayContentFilter(contentFilter: ContentFilter): Unit {
        val speakListHeaderAdapter: SpeakListHeaderAdapter = phrasePackListHeaderAdapter
        if (speakListHeaderAdapter == null) {
        Intrinsics.throwUninitializedPropertyAccessException("phrasePackListHeaderAdapter")
        speakListHeaderAdapter = null
        speakListHeaderAdapter.setFilter(contentFilter)
    }
}
