package com.lolaspeak.lolaspeak.modules.wordstolearn.activity

import android.content.Intent
import android.content.res.Resources
import android.graphics.drawable.Drawable
import android.net.Uri
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.LinearLayout
import androidx.core.view.ViewGroupKt
import androidx.lifecycle.LifecycleOwnerKt
import androidx.media3.common.MediaItem
import androidx.media3.common.MimeTypes
import androidx.media3.common.Player
import androidx.media3.exoplayer.ExoPlayer
import androidx.recyclerview.widget.RecyclerView
import androidx.viewpager2.widget.MarginPageTransformer
import androidx.viewpager2.widget.ViewPager2
import com.lolaspeak.lolaspeak.components.LocalizedActivity
import com.lolaspeak.lolaspeak.components.SegmentedProgressBar
import com.lolaspeak.lolaspeak.databinding.ActivityWordsToLearnBinding
import com.lolaspeak.lolaspeak.extensions.ViewExtKt
import com.lolaspeak.lolaspeak.helpers.BackgroundFactory
import com.lolaspeak.lolaspeak.modules.wordstolearn.WordsToLearnConfigurator
import com.lolaspeak.lolaspeak.modules.wordstolearn.adapters.WordsToLearnItemAdapter
import com.lolaspeak.lolaspeak.modules.wordstolearn.interactor.WordsToLearnInteractorInput
import com.lolaspeak.lolaspeak.modules.wordstolearn.model.WordsToLearnItem
import com.lolaspeak.lolaspeak.modules.wordstolearn.router.WordsToLearnRouterInput
import java.util.List
import java.util.Set
import kotlin.Unit
import kotlin.collections.CollectionsKt
import kotlin.jvm.functions.Function0
import kotlinx.coroutines.BuildersKt
class WordsToLearnActivity : LocalizedActivity implements WordsToLearnActivityInput {
    private var k: ,
    private val JOURNEY_ITEM_ID_EXTRA: String
    private val LAUNCHED_FROM_WIDGET_EXTRA: String
    private val PRACTICE_ALREADY_LEARNED_WORDS_EXTRA: String
    private val USE_WORD_FROM_WIDGET_EXTRA: String
    private val WORDS_TO_LEARN_EXTRA: String
    private var binding: ActivityWordsToLearnBinding
    private var interactor: WordsToLearnInteractorInput
    private var router: WordsToLearnRouterInput
    private var wordAudioPlayer: ExoPlayer
    private var wordsAdapter: WordsToLearnItemAdapter
    fun onCreate(savedInstanceState: Bundle): Unit {
        super.onCreate(savedInstanceState)
        val inflate: ActivityWordsToLearnBinding = ActivityWordsToLearnBinding.inflate(getLayoutInflater())
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)")
        binding = inflate
        val wordsToLearnInteractorInput: WordsToLearnInteractorInput = null
        if (inflate == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        inflate = null
        setContentView(inflate.getRoot())
        WordsToLearnConfigurator.INSTANCE.configure(this)
        configureView()
        val wordsToLearnInteractorInput2: WordsToLearnInteractorInput = interactor
        if (wordsToLearnInteractorInput2 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("interactor")
        } else {
        wordsToLearnInteractorInput = wordsToLearnInteractorInput2
        wordsToLearnInteractorInput.initialize()
    }
    fun configure(interactor: WordsToLearnInteractorInput, router: WordsToLearnRouterInput): Unit {
        interactor = interactor
        router = router
    }
    fun configureView(): Unit {
        val wordsToLearnActivity: WordsToLearnActivity = this
        val build: ExoPlayer = ExoPlayer.Builder(wordsToLearnActivity).build()
        wordAudioPlayer = build
        Intrinsics.checkNotNull(build)
        build.addListener(Player.Listener() {             override // androidx.media3.common.Player.Listener
        void onPlaybackStateChanged(int playbackState) {
        if (playbackState == 4) {
        WordsToLearnActivity.showPlayButton()
        })
        val activityWordsToLearnBinding: ActivityWordsToLearnBinding = binding
        val wordsToLearnItemAdapter: WordsToLearnItemAdapter = null
        if (activityWordsToLearnBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityWordsToLearnBinding = null
        Drawable segmentedProgressNormal$default = BackgroundFactory.segmentedProgressNormal$default(BackgroundFactory.INSTANCE, wordsToLearnActivity, 0.0f, 0.0f, 6, null)
        Drawable segmentedProgressCurrent$default = BackgroundFactory.segmentedProgressCurrent$default(BackgroundFactory.INSTANCE, wordsToLearnActivity, 0.0f, 0.0f, 6, null)
        activityWordsToLearnBinding.segmentedProgressBar.setNormalBackground(segmentedProgressNormal$default)
        activityWordsToLearnBinding.segmentedProgressBar.setCurrentBackground(segmentedProgressCurrent$default)
        activityWordsToLearnBinding.segmentedProgressBar.setPassedBackground(segmentedProgressCurrent$default)
        activityWordsToLearnBinding.closeButton.setOnClickListener(View.OnClickListener() {             override // android.view.View.OnClickListener
        void onClick(View view) {
        WordsToLearnActivity.configureView$lambda$0$0(WordsToLearnActivity.this, view)
        })
        activityWordsToLearnBinding.issueButton.setOnClickListener(View.OnClickListener() {             override // android.view.View.OnClickListener
        void onClick(View view) {
        WordsToLearnActivity.configureView$lambda$0$1(WordsToLearnActivity.this, view)
        })
        activityWordsToLearnBinding.skipButton.setBackground(BackgroundFactory.secondaryButton$default(BackgroundFactory.INSTANCE, wordsToLearnActivity, 0.0f, 0.0f, 6, null))
        activityWordsToLearnBinding.skipButton.setOnClickListener(View.OnClickListener() {             override // android.view.View.OnClickListener
        void onClick(View view) {
        WordsToLearnActivity.configureView$lambda$0$2(ActivityWordsToLearnBinding.this, this, view)
        })
        activityWordsToLearnBinding.learnButton.setBackground(BackgroundFactory.primaryButton$default(BackgroundFactory.INSTANCE, wordsToLearnActivity, 0.0f, 0.0f, 6, null))
        activityWordsToLearnBinding.learnButton.setOnClickListener(View.OnClickListener() {             override // android.view.View.OnClickListener
        void onClick(View view) {
        WordsToLearnActivity.configureView$lambda$0$3(ActivityWordsToLearnBinding.this, this, view)
        })
        activityWordsToLearnBinding.wordsPager.setOffscreenPageLimit(1)
        activityWordsToLearnBinding.wordsPager.setUserInputEnabled(false)
        activityWordsToLearnBinding.wordsPager.setPageTransformer(MarginPageTransformer((int) (16 * Resources.getSystem().getDisplayMetrics().density)))
        wordsAdapter = WordsToLearnItemAdapter(Function0() {             override // kotlin.jvm.functions.Function0
        Object invoke() {
        Unit configureView$lambda$0$4
        configureView$lambda$0$4 = WordsToLearnActivity.configureView$lambda$0$4(WordsToLearnActivity.this)
        return configureView$lambda$0$4
        }, Function0() {             override // kotlin.jvm.functions.Function0
        Object invoke() {
        Unit configureView$lambda$0$5
        configureView$lambda$0$5 = WordsToLearnActivity.configureView$lambda$0$5(WordsToLearnActivity.this)
        return configureView$lambda$0$5
        })
        val viewPager2: ViewPager2 = activityWordsToLearnBinding.wordsPager
        val wordsToLearnItemAdapter2: WordsToLearnItemAdapter = wordsAdapter
        if (wordsToLearnItemAdapter2 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("wordsAdapter")
        } else {
        wordsToLearnItemAdapter = wordsToLearnItemAdapter2
        viewPager2.setAdapter(wordsToLearnItemAdapter)
        activityWordsToLearnBinding.noMoreWordsModal.continueButton.setBackground(BackgroundFactory.primaryButton$default(BackgroundFactory.INSTANCE, wordsToLearnActivity, 0.0f, 0.0f, 6, null))
        activityWordsToLearnBinding.noMoreWordsModal.continueButton.setOnClickListener(View.OnClickListener() {             override // android.view.View.OnClickListener
        void onClick(View view) {
        WordsToLearnActivity.configureView$lambda$0$6(WordsToLearnActivity.this, view)
        })
    }
    fun getWordViewHolder(position: Int): WordsToLearnItemViewHolder {
        val activityWordsToLearnBinding: ActivityWordsToLearnBinding = binding
        if (activityWordsToLearnBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityWordsToLearnBinding = null
        val wordsPager: ViewPager2 = activityWordsToLearnBinding.wordsPager
        Intrinsics.checkNotNullExpressionValue(wordsPager, "wordsPager")
        val view: View = ViewGroupKt.get(wordsPager, 0)
        Intrinsics.checkNotNull(view, "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView")
        val findViewHolderForAdapterPosition: ViewHolder = ((RecyclerView) view).findViewHolderForAdapterPosition(position)
        if (findViewHolderForAdapterPosition instanceof WordsToLearnItemAdapter.WordsToLearnItemViewHolder) {
        return (WordsToLearnItemAdapter.WordsToLearnItemViewHolder) findViewHolderForAdapterPosition
        return null
    }
    fun close(): Unit {
        val wordsToLearnRouterInput: WordsToLearnRouterInput = router
        if (wordsToLearnRouterInput == null) {
        Intrinsics.throwUninitializedPropertyAccessException("router")
        wordsToLearnRouterInput = null
        wordsToLearnRouterInput.close()
    }
    fun displaySelectedWordsResult(words: Set<Integer>, launchedFromWidget: Boolean): Unit {
        val intent: Intent = Intent()
        intent.putExtra("WORDS_TO_LEARN_EXTRA", toIntArray(words))
        intent.putExtra(LAUNCHED_FROM_WIDGET_EXTRA, launchedFromWidget)
        setResult(-1, intent)
    }
    fun displayAlreadyLearnedWordsResult(): Unit {
        val intent: Intent = Intent()
        intent.putExtra(PRACTICE_ALREADY_LEARNED_WORDS_EXTRA, true)
        setResult(-1, intent)
    }
    fun displayLoaderState(visible: Boolean): Unit {
        val activityWordsToLearnBinding: ActivityWordsToLearnBinding = binding
        if (activityWordsToLearnBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityWordsToLearnBinding = null
        val loader: LinearLayout = activityWordsToLearnBinding.loader
        Intrinsics.checkNotNullExpressionValue(loader, "loader")
        loader.setVisibility(visible ? 0 : 8)
    }
    fun displaySelectedWordsCount(selectedCount: Int): Unit {
        val activityWordsToLearnBinding: ActivityWordsToLearnBinding = binding
        val activityWordsToLearnBinding2: ActivityWordsToLearnBinding = null
        if (activityWordsToLearnBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityWordsToLearnBinding = null
        activityWordsToLearnBinding.selectedWordsCount.setText(String.valueOf(selectedCount))
        val activityWordsToLearnBinding3: ActivityWordsToLearnBinding = binding
        if (activityWordsToLearnBinding3 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        } else {
        activityWordsToLearnBinding2 = activityWordsToLearnBinding3
        activityWordsToLearnBinding2.segmentedProgressBar.setProgress(selectedCount + 1)
    }
    fun displayTotalWordsCount(totalCount: Int): Unit {
        val activityWordsToLearnBinding: ActivityWordsToLearnBinding = binding
        if (activityWordsToLearnBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityWordsToLearnBinding = null
        activityWordsToLearnBinding.totalWordsCount.setText(String.valueOf(totalCount))
        val activityWordsToLearnBinding2: ActivityWordsToLearnBinding = binding
        if (activityWordsToLearnBinding2 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityWordsToLearnBinding2 = null
        val segmentedProgressBar: SegmentedProgressBar = activityWordsToLearnBinding2.segmentedProgressBar
        Intrinsics.checkNotNullExpressionValue(segmentedProgressBar, "segmentedProgressBar")
        SegmentedProgressBar.initialize$default(segmentedProgressBar, totalCount, 0, 2, null)
    }
    fun displayWordsToLearn(wordsToLearn: List<WordsToLearnItem>): Unit {
        val wordsToLearnItemAdapter: WordsToLearnItemAdapter = wordsAdapter
        if (wordsToLearnItemAdapter == null) {
        Intrinsics.throwUninitializedPropertyAccessException("wordsAdapter")
        wordsToLearnItemAdapter = null
        wordsToLearnItemAdapter.submitList(wordsToLearn, Runnable() {             override // java.lang.Runnable
        void run() {
        WordsToLearnActivity.displayWordsToLearn$lambda$0(WordsToLearnActivity.this)
        })
    }
    fun showPlayButton(): Unit {
        val wordsToLearnItemAdapter: WordsToLearnItemAdapter = wordsAdapter
        if (wordsToLearnItemAdapter == null) {
        Intrinsics.throwUninitializedPropertyAccessException("wordsAdapter")
        wordsToLearnItemAdapter = null
        val itemCount: Int = wordsToLearnItemAdapter.getItemCount()
        for (int i = 0 i < itemCount i++) {
        val wordViewHolder: WordsToLearnItemViewHolder = getWordViewHolder(i)
        if (wordViewHolder != null) {
        wordViewHolder.showPlayButton()
    }
    fun showStopButton(): Unit {
        val activityWordsToLearnBinding: ActivityWordsToLearnBinding = binding
        if (activityWordsToLearnBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityWordsToLearnBinding = null
        val wordViewHolder: WordsToLearnItemViewHolder = getWordViewHolder(activityWordsToLearnBinding.wordsPager.getCurrentItem())
        if (wordViewHolder != null) {
        wordViewHolder.showStopButton()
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
    }
}
