package com.lolaspeak.lolaspeak.modules.wordslist.activity

import android.content.DialogInterface
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.LinearLayout
import androidx.activity.result.ActivityResult
import androidx.activity.result.ActivityResultCallback
import androidx.activity.result.ActivityResultLauncher
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AlertDialog
import androidx.constraintlayout.widget.ConstraintLayout
import androidx.core.graphics.Insets
import androidx.core.view.OnApplyWindowInsetsListener
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.fragment.app.FragmentResultListener
import androidx.media3.common.MediaItem
import androidx.media3.common.Player
import androidx.media3.exoplayer.ExoPlayer
import androidx.recyclerview.widget.ConcatAdapter
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.aitsuki.swipe.SwipeMenuRecyclerView
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.components.DailyWordsWidgetModal
import com.lolaspeak.lolaspeak.components.FiveStarRateModal
import com.lolaspeak.lolaspeak.components.LocalizedActivity
import com.lolaspeak.lolaspeak.components.ModalTextTooltip
import com.lolaspeak.lolaspeak.databinding.ActivityWordsListBinding
import com.lolaspeak.lolaspeak.extensions.ViewExtKt
import com.lolaspeak.lolaspeak.helpers.BackgroundFactory
import com.lolaspeak.lolaspeak.helpers.CountDownTimerHelper
import com.lolaspeak.lolaspeak.modules.dailywords.widget.DailyWordsWidget
import com.lolaspeak.lolaspeak.modules.sortkindselector.fragment.SortKindSelectorFragment
import com.lolaspeak.lolaspeak.modules.sortkindselector.model.SortKind
import com.lolaspeak.lolaspeak.modules.sortkindselector.model.SortKindItem
import com.lolaspeak.lolaspeak.modules.words.model.WordsCollectionKind
import com.lolaspeak.lolaspeak.modules.wordslist.WordsListConfigurator
import com.lolaspeak.lolaspeak.modules.wordslist.adapters.WordsListHeaderAdapter
import com.lolaspeak.lolaspeak.modules.wordslist.adapters.WordsListItemAdapter
import com.lolaspeak.lolaspeak.modules.wordslist.components.WordsUserPackMenuModal
import com.lolaspeak.lolaspeak.modules.wordslist.interactor.WordsListInteractorInput
import com.lolaspeak.lolaspeak.modules.wordslist.model.WordListItem
import com.lolaspeak.lolaspeak.modules.wordslist.router.WordsListRouterInput
import com.revenuecat.purchases.common.Constants
import com.skydoves.balloon.BalloonAlign
import java.io.Serializable
import java.util.List
import kotlin.Unit
import kotlin.collections.ArraysKt
import kotlin.jvm.functions.Function0
import kotlin.jvm.functions.Function1
import kotlin.jvm.functions.Function4
class WordsListActivity : LocalizedActivity implements WordsListActivityInput {
    private var k: ,
    private val DIFFICULTY_EXTRA: String
    private val PACK_EMOJI_EXTRA: String
    private val PACK_ICON_EXTRA: String
    private val PACK_ID_EXTRA: String
    private val PACK_TITLE_EXTRA: String
    private val WORDS_COLLECTION_KIND_EXTRA: String
    private val WORDS_COUNT_EXTRA: String
    private var binding: ActivityWordsListBinding
    private var interactor: WordsListInteractorInput
    private var router: WordsListRouterInput
    private var wordAudioPlayer: ExoPlayer
    private val wordsCollectionDataLauncher: ActivityResultLauncher<Intent>
    private var wordsListHeaderAdapter: WordsListHeaderAdapter
    private var wordsListItemAdapter: WordsListItemAdapter
    private val wordsPracticeResultLauncher: ActivityResultLauncher<Intent>
    private val wordsTimer: CountDownTimerHelper
    private var mv: 3,
    private var iArr: Array<Int>
    fun WordsListActivity(): public {
        val registerForActivityResult: ActivityResultLauncher<Intent> = registerForActivityResult(ActivityResultContracts.StartActivityForResult(), ActivityResultCallback() {             override // androidx.activity.result.ActivityResultCallback
        void onActivityResult(Object obj) {
        WordsListActivity.wordsPracticeResultLauncher$lambda$0(WordsListActivity.this, (ActivityResult) obj)
        })
        Intrinsics.checkNotNullExpressionValue(registerForActivityResult, "registerForActivityResult(...)")
        wordsPracticeResultLauncher = registerForActivityResult
        val registerForActivityResult2: ActivityResultLauncher<Intent> = registerForActivityResult(ActivityResultContracts.StartActivityForResult(), ActivityResultCallback() {             override // androidx.activity.result.ActivityResultCallback
        void onActivityResult(Object obj) {
        WordsListActivity.wordsCollectionDataLauncher$lambda$0(WordsListActivity.this, (ActivityResult) obj)
        })
        Intrinsics.checkNotNullExpressionValue(registerForActivityResult2, "registerForActivityResult(...)")
        wordsCollectionDataLauncher = registerForActivityResult2
    }
    private var data: Intent
    private var intExtra: Int
    private var data2: Intent
    private var intArrayExtra: Array<Int>
    private var list: List<Integer>
    private var wordsListInteractorInput: WordsListInteractorInput
    private var data: Intent
    private var data2: Intent
    private var stringExtra: String
    private var data3: Intent
    private var stringExtra2: String
    private var str: String
    private var wordsListInteractorInput: WordsListInteractorInput
    fun onCreate(savedInstanceState: Bundle): Unit {
        super.onCreate(savedInstanceState)
        val inflate: ActivityWordsListBinding = ActivityWordsListBinding.inflate(getLayoutInflater())
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)")
        binding = inflate
        if (inflate == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        inflate = null
        setContentView(inflate.getRoot())
        WordsListConfigurator.INSTANCE.configure(this)
        configureView()
    }
    fun onResume(): Unit {
        super.onResume()
        val wordsListInteractorInput: WordsListInteractorInput = interactor
        val wordsListInteractorInput2: WordsListInteractorInput = null
        if (wordsListInteractorInput == null) {
        Intrinsics.throwUninitializedPropertyAccessException("interactor")
        wordsListInteractorInput = null
        wordsListInteractorInput.setCanShowWidgetPicker(DailyWordsWidget.INSTANCE.canShowWidgetPicker(this))
        val wordsListInteractorInput3: WordsListInteractorInput = interactor
        if (wordsListInteractorInput3 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("interactor")
        } else {
        wordsListInteractorInput2 = wordsListInteractorInput3
        wordsListInteractorInput2.initialize()
    }
    fun configure(interactor: WordsListInteractorInput, router: WordsListRouterInput): Unit {
        interactor = interactor
        router = router
    }
    fun configureView(): Unit {
        val wordsListActivity: WordsListActivity = this
        val build: ExoPlayer = ExoPlayer.Builder(wordsListActivity).build()
        wordAudioPlayer = build
        Intrinsics.checkNotNull(build)
        build.addListener(Player.Listener() {             override // androidx.media3.common.Player.Listener
        void onPlaybackStateChanged(int playbackState) {
        WordsListInteractorInput wordsListInteractorInput
        if (playbackState == 4) {
        wordsListInteractorInput = WordsListActivity.interactor
        if (wordsListInteractorInput == null) {
        Intrinsics.throwUninitializedPropertyAccessException("interactor")
        wordsListInteractorInput = null
        wordsListInteractorInput.requestAudioFinished()
        })
        val activityWordsListBinding: ActivityWordsListBinding = binding
        val activityWordsListBinding2: ActivityWordsListBinding = null
        if (activityWordsListBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityWordsListBinding = null
        val activityWordsListBinding3: ActivityWordsListBinding = binding
        if (activityWordsListBinding3 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        } else {
        activityWordsListBinding2 = activityWordsListBinding3
        ViewCompat.setOnApplyWindowInsetsListener(activityWordsListBinding2.getRoot(), OnApplyWindowInsetsListener() {             override // androidx.core.view.OnApplyWindowInsetsListener
        WindowInsetsCompat onApplyWindowInsets(View view, WindowInsetsCompat windowInsetsCompat) {
        WindowInsetsCompat configureView$lambda$0$0
        configureView$lambda$0$0 = WordsListActivity.configureView$lambda$0$0(ActivityWordsListBinding.this, view, windowInsetsCompat)
        return configureView$lambda$0$0
        })
        activityWordsListBinding.startButton.setBackground(BackgroundFactory.primaryButton$default(BackgroundFactory.INSTANCE, wordsListActivity, 0.0f, 0.0f, 6, null))
        activityWordsListBinding.startButton.setOnClickListener(View.OnClickListener() {             override // android.view.View.OnClickListener
        void onClick(View view) {
        WordsListActivity.configureView$lambda$0$1(WordsListActivity.this, view)
        })
        activityWordsListBinding.wordsRecyclerView.setLayoutManager(LinearLayoutManager(wordsListActivity))
        wordsListHeaderAdapter = WordsListHeaderAdapter(Function0() {             override // kotlin.jvm.functions.Function0
        Object invoke() {
        Unit configureView$lambda$0$2
        configureView$lambda$0$2 = WordsListActivity.configureView$lambda$0$2(ActivityWordsListBinding.this, this)
        return configureView$lambda$0$2
        }, Function0() {             override // kotlin.jvm.functions.Function0
        Object invoke() {
        Unit configureView$lambda$0$3
        configureView$lambda$0$3 = WordsListActivity.configureView$lambda$0$3(ActivityWordsListBinding.this, this)
        return configureView$lambda$0$3
        }, Function0() {             override // kotlin.jvm.functions.Function0
        Object invoke() {
        Unit configureView$lambda$0$4
        configureView$lambda$0$4 = WordsListActivity.configureView$lambda$0$4(ActivityWordsListBinding.this, this)
        return configureView$lambda$0$4
        })
        wordsListItemAdapter = WordsListItemAdapter(Function1() {             override // kotlin.jvm.functions.Function1
        Object invoke(Object obj) {
        Unit configureView$lambda$0$5
        configureView$lambda$0$5 = WordsListActivity.configureView$lambda$0$5(ActivityWordsListBinding.this, this, ((Integer) obj).intValue())
        return configureView$lambda$0$5
        }, Function0() {             override // kotlin.jvm.functions.Function0
        Object invoke() {
        Unit configureView$lambda$0$6
        configureView$lambda$0$6 = WordsListActivity.configureView$lambda$0$6(ActivityWordsListBinding.this, this)
        return configureView$lambda$0$6
        }, Function1() {             override // kotlin.jvm.functions.Function1
        Object invoke(Object obj) {
        Unit configureView$lambda$0$7
        configureView$lambda$0$7 = WordsListActivity.configureView$lambda$0$7(ActivityWordsListBinding.this, this, ((Integer) obj).intValue())
        return configureView$lambda$0$7
        }, Function1() {             override // kotlin.jvm.functions.Function1
        Object invoke(Object obj) {
        Unit configureView$lambda$0$8
        configureView$lambda$0$8 = WordsListActivity.configureView$lambda$0$8(ActivityWordsListBinding.this, this, (WordListItem) obj)
        return configureView$lambda$0$8
        })
        activityWordsListBinding.wordsRecyclerView.setAdapter(ConcatAdapter((RecyclerView.Adapter<? extends RecyclerView.ViewHolder>[]) RecyclerView.Adapter[]{wordsListHeaderAdapter, wordsListItemAdapter}))
        val wordsListActivity2: WordsListActivity = this
        getSupportFragmentManager().setFragmentResultListener(SortKindSelectorFragment.SORT_RESULT_KEY, wordsListActivity2, FragmentResultListener() {             override // androidx.fragment.app.FragmentResultListener
        void onFragmentResult(String str, Bundle bundle) {
        WordsListActivity.configureView$lambda$1(WordsListActivity.this, str, bundle)
        })
        getSupportFragmentManager().setFragmentResultListener(FiveStarRateModal.FIVE_STAR_RATE_MODAL_RESULT_KEY, wordsListActivity2, FragmentResultListener() {             override // androidx.fragment.app.FragmentResultListener
        void onFragmentResult(String str, Bundle bundle) {
        WordsListActivity.configureView$lambda$2(WordsListActivity.this, str, bundle)
        })
        getSupportFragmentManager().setFragmentResultListener(DailyWordsWidgetModal.DAILY_WORDS_WIDGET_MODAL_REQUEST_KEY, wordsListActivity2, FragmentResultListener() {             override // androidx.fragment.app.FragmentResultListener
        void onFragmentResult(String str, Bundle bundle) {
        WordsListActivity.configureView$lambda$3(WordsListActivity.this, str, bundle)
        })
        getSupportFragmentManager().setFragmentResultListener(WordsUserPackMenuModal.RENAME_RESULT_KEY, wordsListActivity2, FragmentResultListener() {             override // androidx.fragment.app.FragmentResultListener
        void onFragmentResult(String str, Bundle bundle) {
        WordsListActivity.configureView$lambda$4(WordsListActivity.this, str, bundle)
        })
        getSupportFragmentManager().setFragmentResultListener(WordsUserPackMenuModal.DELETE_RESULT_KEY, wordsListActivity2, FragmentResultListener() {             override // androidx.fragment.app.FragmentResultListener
        void onFragmentResult(String str, Bundle bundle) {
        WordsListActivity.configureView$lambda$5(WordsListActivity.this, str, bundle)
        })
    }
    private var insets2: Insets
    private var wordsRecyclerView: SwipeMenuRecyclerView
    private var swipeMenuRecyclerView: SwipeMenuRecyclerView
    private var contentContainer: ConstraintLayout
    private var constraintLayout: ConstraintLayout
    private var insets: return
    private var wordsListInteractorInput: WordsListInteractorInput
    private var wordsRecyclerView: SwipeMenuRecyclerView
    private var wordsListInteractorInput: WordsListInteractorInput
    private var wordsRecyclerView: SwipeMenuRecyclerView
    private var wordsListInteractorInput: WordsListInteractorInput
    private var wordsRecyclerView: SwipeMenuRecyclerView
    private var wordsListInteractorInput: WordsListInteractorInput
    private var wordsRecyclerView: SwipeMenuRecyclerView
    private var wordsListInteractorInput: WordsListInteractorInput
    private var wordsRecyclerView: SwipeMenuRecyclerView
    private var wordsListInteractorInput: WordsListInteractorInput
    private var wordsRecyclerView: SwipeMenuRecyclerView
    private var wordsListInteractorInput: WordsListInteractorInput
    private var wordsRecyclerView: SwipeMenuRecyclerView
    private var wordsListInteractorInput: WordsListInteractorInput
    private var serializable: Serializable
    private var wordsListInteractorInput: WordsListInteractorInput
    private var sortKind: SortKind
    private var wordsListInteractorInput2: WordsListInteractorInput
    private var i: Int
    private var wordsListInteractorInput: WordsListInteractorInput
    private var z: Boolean
    private var wordsListInteractorInput: WordsListInteractorInput
    private var wordsListInteractorInput2: WordsListInteractorInput
    private var wordsListInteractorInput3: WordsListInteractorInput
    private var wordsListInteractorInput: WordsListInteractorInput
    private var wordsListInteractorInput: WordsListInteractorInput
    fun close(): Unit {
        val wordsListRouterInput: WordsListRouterInput = router
        if (wordsListRouterInput == null) {
        Intrinsics.throwUninitializedPropertyAccessException("router")
        wordsListRouterInput = null
        wordsListRouterInput.close()
    }
    fun displayLoaderState(visible: Boolean): Unit {
        val activityWordsListBinding: ActivityWordsListBinding = binding
        if (activityWordsListBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityWordsListBinding = null
        val loader: LinearLayout = activityWordsListBinding.loader
        Intrinsics.checkNotNullExpressionValue(loader, "loader")
        loader.setVisibility(visible ? 0 : 8)
    }
    fun displayWordItems(wordsCollectionKind: WordsCollectionKind, packTitle: String, packIcon: String, packEmoji: String, items: List<WordListItem>, practiceAvailable: Boolean, expiresInMillis: Long, hasWordsAvailableForPractice: Boolean): Unit {
        val activityWordsListBinding: ActivityWordsListBinding = binding
        if (activityWordsListBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityWordsListBinding = null
        if (items.isEmpty()) {
        val i: Int = WhenMappings.$EnumSwitchMapping$0[wordsCollectionKind.ordinal()]
        if (i == 1) {
        activityWordsListBinding.noItemsMessageText.setVisibility(0)
        activityWordsListBinding.noItemsMessageText.setText(R.string.screen_unspeakable_list_learned_empty_title)
        activityWordsListBinding.noItemsMessageText.setCompoundDrawablesRelativeWithIntrinsicBounds(0, R.drawable.ic_words_70, 0, 0)
        } else if (i == 2) {
        activityWordsListBinding.noItemsMessageText.setVisibility(0)
        activityWordsListBinding.noItemsMessageText.setText(R.string.screen_unspeakable_list_inProgress_empty_title)
        activityWordsListBinding.noItemsMessageText.setCompoundDrawablesRelativeWithIntrinsicBounds(0, R.drawable.ic_words_70, 0, 0)
        } else if (i == 3) {
        activityWordsListBinding.noItemsMessageText.setVisibility(0)
        activityWordsListBinding.noItemsMessageText.setText(R.string.screen_favorites_empty_clarification)
        activityWordsListBinding.noItemsMessageText.setCompoundDrawablesRelativeWithIntrinsicBounds(0, R.drawable.ic_favorites_add_white_70, 0, 0)
        } else if (i == 4) {
        activityWordsListBinding.noItemsMessageText.setVisibility(0)
        activityWordsListBinding.noItemsMessageText.setText(R.string.words_collections_empty_clarification)
        activityWordsListBinding.noItemsMessageText.setCompoundDrawablesRelativeWithIntrinsicBounds(0, R.drawable.ic_collection_add_white_70, 0, 0)
        } else {
        activityWordsListBinding.noItemsMessageText.setVisibility(8)
        activityWordsListBinding.noItemsMessageText.setText("")
        } else {
        activityWordsListBinding.noItemsMessageText.setVisibility(8)
        if (hasWordsAvailableForPractice) {
        activityWordsListBinding.startButton.setVisibility(0)
        updateStartButtonAppearance(practiceAvailable, expiresInMillis)
        } else {
        activityWordsListBinding.startButton.setVisibility(8)
        activityWordsListBinding.wordsTimerTextView.setVisibility(8)
        wordsTimer.stop()
        val wordsListHeaderAdapter: WordsListHeaderAdapter = wordsListHeaderAdapter
        if (wordsListHeaderAdapter != null) {
        wordsListHeaderAdapter.updateData(wordsCollectionKind, packTitle, packIcon, packEmoji, items.size())
        val wordsListItemAdapter: WordsListItemAdapter = wordsListItemAdapter
        if (wordsListItemAdapter != null) {
        wordsListItemAdapter.submitList(items)
    }
    fun updateStartButtonAppearance(practiceAvailable: Boolean, expiresInMillis: Long): Unit {
        val activityWordsListBinding: ActivityWordsListBinding = binding
        if (activityWordsListBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityWordsListBinding = null
        if (practiceAvailable) {
        activityWordsListBinding.startButtonText.setText(R.string.personalizing_button_start)
        activityWordsListBinding.startButtonLockIcon.setVisibility(8)
        activityWordsListBinding.wordsTimerTextView.setVisibility(8)
        wordsTimer.stop()
        return
        activityWordsListBinding.startButtonLockIcon.setVisibility(0)
        activityWordsListBinding.startButtonText.setText(R.string.screen_journey_unlock)
        activityWordsListBinding.wordsTimerTextView.setVisibility(0)
        wordsTimer.setOnFinishListener(Function0() {             override // kotlin.jvm.functions.Function0
        Object invoke() {
        Unit updateStartButtonAppearance$lambda$0$0
        updateStartButtonAppearance$lambda$0$0 = WordsListActivity.updateStartButtonAppearance$lambda$0$0(WordsListActivity.this)
        return updateStartButtonAppearance$lambda$0$0
        })
        wordsTimer.setOnTickListener(Function4() {             override // kotlin.jvm.functions.Function4
        Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        Unit updateStartButtonAppearance$lambda$0$1
        updateStartButtonAppearance$lambda$0$1 = WordsListActivity.updateStartButtonAppearance$lambda$0$1(WordsListActivity.this, activityWordsListBinding, (String) obj, (String) obj2, (String) obj3, ((Boolean) obj4).booleanValue())
        return updateStartButtonAppearance$lambda$0$1
        })
        wordsTimer.start(expiresInMillis, 0L)
    }
    private var wordsListInteractorInput: WordsListInteractorInput
    private var string: String
    fun displayItemUpdate(items: List<WordListItem>): Unit {
        val activityWordsListBinding: ActivityWordsListBinding = null
        if (items.isEmpty()) {
        val activityWordsListBinding2: ActivityWordsListBinding = binding
        if (activityWordsListBinding2 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        } else {
        activityWordsListBinding = activityWordsListBinding2
        activityWordsListBinding.noItemsMessageText.setVisibility(0)
        } else {
        val activityWordsListBinding3: ActivityWordsListBinding = binding
        if (activityWordsListBinding3 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        } else {
        activityWordsListBinding = activityWordsListBinding3
        activityWordsListBinding.noItemsMessageText.setVisibility(8)
        val wordsListItemAdapter: WordsListItemAdapter = wordsListItemAdapter
        if (wordsListItemAdapter != null) {
        wordsListItemAdapter.submitList(items)
    }
    fun displayStop(): Unit {
        val exoPlayer: ExoPlayer = wordAudioPlayer
        if (exoPlayer != null) {
        exoPlayer.stop()
    }
    fun displaySortModal(sortOptions: List<SortKindItem>): Unit {
        val wordsListRouterInput: WordsListRouterInput = router
        if (wordsListRouterInput == null) {
        Intrinsics.throwUninitializedPropertyAccessException("router")
        wordsListRouterInput = null
        wordsListRouterInput.openSortModal(sortOptions)
    }
    fun displayWordsPractice(wordsCollectionKind: WordsCollectionKind, selectedWords: List<Integer>, packId: Int, difficulty: String, wordsCount: Int): Unit {
        val wordsListRouterInput: WordsListRouterInput = router
        if (wordsListRouterInput == null) {
        Intrinsics.throwUninitializedPropertyAccessException("router")
        wordsListRouterInput = null
        wordsListRouterInput.openWordsPractice(wordsPracticeResultLauncher, wordsCollectionKind, selectedWords, packId, difficulty, wordsCount)
    }
    fun displayFiveStarRateModal(): Unit {
        val wordsListRouterInput: WordsListRouterInput = router
        if (wordsListRouterInput == null) {
        Intrinsics.throwUninitializedPropertyAccessException("router")
        wordsListRouterInput = null
        wordsListRouterInput.openFiveStarRateModal()
    }
    fun displayFirstWordsFeedbackModal(packId: Int): Unit {
        val wordsListRouterInput: WordsListRouterInput = router
        if (wordsListRouterInput == null) {
        Intrinsics.throwUninitializedPropertyAccessException("router")
        wordsListRouterInput = null
        wordsListRouterInput.openFirstWordsFeedbackModal(packId)
    }
    fun displayDailyWordsWidgetModal(): Unit {
        val wordsListRouterInput: WordsListRouterInput = router
        if (wordsListRouterInput == null) {
        Intrinsics.throwUninitializedPropertyAccessException("router")
        wordsListRouterInput = null
        wordsListRouterInput.openDailyWordsWidgetModal()
    }
    fun displayWordsListReviewButtonTooltip(): Unit {
        val wordsListActivity: WordsListActivity = this
        val wordsListActivity2: WordsListActivity = this
        val activityWordsListBinding: ActivityWordsListBinding = binding
        if (activityWordsListBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityWordsListBinding = null
        val startButton: LinearLayout = activityWordsListBinding.startButton
        Intrinsics.checkNotNullExpressionValue(startButton, "startButton")
        ModalTextTooltip(wordsListActivity, wordsListActivity2, startButton, BalloonAlign.TOP, -2, ModalTextTooltip.HighlightShape.ROUND_RECT, ModalTextTooltip.AnchorActionType.CLICK, R.string.words_tooltip_in_progress_review).show()
    }
    fun displayWordInReviewHint(): Unit {
        val wordsListRouterInput: WordsListRouterInput = router
        if (wordsListRouterInput == null) {
        Intrinsics.throwUninitializedPropertyAccessException("router")
        wordsListRouterInput = null
        wordsListRouterInput.openWordInReviewHint()
    }
    fun displayWordsUserPackMenuModal(): Unit {
        val wordsListRouterInput: WordsListRouterInput = router
        if (wordsListRouterInput == null) {
        Intrinsics.throwUninitializedPropertyAccessException("router")
        wordsListRouterInput = null
        wordsListRouterInput.openWordsUserPackMenuModal()
    }
    fun displayDeleteCollectionAlert(packTitle: String): Unit {
        val string: String = getString(R.string.words_collections_adding_collection_remove_with_name_title, Object[]{packTitle})
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)")
        val string2: String = getString(R.string.words_collections_adding_collection_remove_with_name_description, Object[]{packTitle})
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)")
        val create: AlertDialog = AlertDialog.Builder(this, R.style.Dialog).setTitle(string).setMessage(string2).setCancelable(false).setPositiveButton(R.string.common_delete, DialogInterface.OnClickListener() {             override // android.content.DialogInterface.OnClickListener
        void onClick(DialogInterface dialogInterface, int i) {
        WordsListActivity.displayDeleteCollectionAlert$lambda$0(WordsListActivity.this, dialogInterface, i)
        }).setNegativeButton(R.string.common_cancel, DialogInterface.OnClickListener() {             override // android.content.DialogInterface.OnClickListener
        void onClick(DialogInterface dialogInterface, int i) {
        WordsListActivity.displayDeleteCollectionAlert$lambda$1(dialogInterface, i)
        }).create()
        Intrinsics.checkNotNullExpressionValue(create, "create(...)")
        create.show()
        val button: Button = create.getButton(-2)
        button.setTextColor(getColor(R.color.warnings_blue))
        Intrinsics.checkNotNull(button)
        val button2: Button = button
        val layoutParams: LayoutParams = button2.getLayoutParams()
        if (layoutParams != null) {
        val layoutParams2: LayoutParams = (LinearLayout.LayoutParams) layoutParams
        layoutParams2.gravity = 17
        button2.setLayoutParams(layoutParams2)
        val button3: Button = create.getButton(-1)
        button3.setTextColor(getColor(R.color.warnings_red))
        Intrinsics.checkNotNull(button3)
        val button4: Button = button3
        val layoutParams3: LayoutParams = button4.getLayoutParams()
        if (layoutParams3 != null) {
        val layoutParams4: LayoutParams = (LinearLayout.LayoutParams) layoutParams3
        layoutParams4.gravity = 17
        button4.setLayoutParams(layoutParams4)
        return
        throw NullPointerException("null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams")
        throw NullPointerException("null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams")
    }
    private var wordsListInteractorInput: WordsListInteractorInput
    fun displayRenameCollection(packId: Int, packTitle: String, packEmoji: String): Unit {
        val wordsListRouterInput: WordsListRouterInput = router
        if (wordsListRouterInput == null) {
        Intrinsics.throwUninitializedPropertyAccessException("router")
        wordsListRouterInput = null
        wordsListRouterInput.openRenameCollection(wordsCollectionDataLauncher, packId, packTitle, packEmoji)
    }
    fun displayPaywall(): Unit {
        val wordsListRouterInput: WordsListRouterInput = router
        if (wordsListRouterInput == null) {
        Intrinsics.throwUninitializedPropertyAccessException("router")
        wordsListRouterInput = null
        wordsListRouterInput.openPaywall()
    }
    fun displayWinbackOffer(): Unit {
        val wordsListRouterInput: WordsListRouterInput = router
        if (wordsListRouterInput == null) {
        Intrinsics.throwUninitializedPropertyAccessException("router")
        wordsListRouterInput = null
        wordsListRouterInput.openWinbackOffer()
    }
    fun onDestroy(): Unit {
        super.onDestroy()
        val exoPlayer: ExoPlayer = wordAudioPlayer
        if (exoPlayer != null) {
        exoPlayer.stop()
        val exoPlayer2: ExoPlayer = wordAudioPlayer
        if (exoPlayer2 != null) {
        exoPlayer2.release()
        wordAudioPlayer = null
        wordsTimer.stop()
    }
    fun displayPlay(text: String): Unit {
        val fromUri: MediaItem = MediaItem.fromUri(Uri.parse(text))
        Intrinsics.checkNotNullExpressionValue(fromUri, "fromUri(...)")
        val exoPlayer: ExoPlayer = wordAudioPlayer
        if (exoPlayer != null) {
        exoPlayer.setMediaItem(fromUri)
        val exoPlayer2: ExoPlayer = wordAudioPlayer
        if (exoPlayer2 != null) {
        exoPlayer2.prepare()
        val exoPlayer3: ExoPlayer = wordAudioPlayer
        if (exoPlayer3 != null) {
        exoPlayer3.play()
    }
}
