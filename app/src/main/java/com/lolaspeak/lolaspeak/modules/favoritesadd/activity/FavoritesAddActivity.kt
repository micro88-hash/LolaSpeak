package com.lolaspeak.lolaspeak.modules.favoritesadd.activity

import android.content.res.Resources
import android.os.Bundle
import android.speech.tts.TextToSpeech
import android.speech.tts.UtteranceProgressListener
import android.text.SpannableString
import android.text.style.ForegroundColorSpan
import android.view.MotionEvent
import android.view.View
import android.widget.LinearLayout
import android.widget.TextView
import androidx.core.content.ContextCompat
import androidx.core.view.ViewGroupKt
import androidx.recyclerview.widget.RecyclerView
import androidx.viewpager2.widget.CompositePageTransformer
import androidx.viewpager2.widget.MarginPageTransformer
import androidx.viewpager2.widget.ViewPager2
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.components.LocalizedActivity
import com.lolaspeak.lolaspeak.databinding.ActivityFavoritesAddBinding
import com.lolaspeak.lolaspeak.extensions.ViewExtKt
import com.lolaspeak.lolaspeak.extensions.ViewGroupExtKt
import com.lolaspeak.lolaspeak.helpers.BackgroundFactory
import com.lolaspeak.lolaspeak.listeners.TouchClickListener
import com.lolaspeak.lolaspeak.modules.favoritesadd.FavoritesAddConfigurator
import com.lolaspeak.lolaspeak.modules.favoritesadd.adapters.FavoritesAddWordsAdapter
import com.lolaspeak.lolaspeak.modules.favoritesadd.interactor.FavoritesAddInteractorInput
import com.lolaspeak.lolaspeak.modules.favoritesadd.model.SelectableWordItem
import com.lolaspeak.lolaspeak.modules.favoritesadd.model.SentenceToWordsItem
import com.lolaspeak.lolaspeak.modules.favoritesadd.router.FavoritesAddRouterInput
import java.util.List
import java.util.Locale
import java.util.UUID
import kotlin.NoWhenBranchMatchedException
import kotlin.Unit
import kotlin.jvm.functions.Function0
import kotlin.jvm.functions.Function1
import kotlin.jvm.functions.Function2
class FavoritesAddActivity : LocalizedActivity implements FavoritesAddActivityInput {
    private var k: ,
    private val ENGLISH_LEVEL_EXTRA: String
    private val EPISODE_ID_EXTRA: String
    private val PHRASE_ID_EXTRA: String
    private val PHRASE_TEXT_EXTRA: String
    private val PHRASE_TRANSLATION_EXTRA: String
    private val PRONUNCIATION_PACK_ID_EXTRA: String
    private val SPEAKER_NAME_EXTRA: String
    private val TIP_ID_EXTRA: String
    private val TOPIC_ID_EXTRA: String
    private val WORDS_ADDED_SOURCE_EXTRA: String
    private val WORDS_COLLECTION_KIND_EXTRA: String
    private val WORDS_USER_PACK_ID_EXTRA: String
    private var binding: ActivityFavoritesAddBinding
    private var interactor: FavoritesAddInteractorInput
    private var router: FavoritesAddRouterInput
    private var textToSpeech: TextToSpeech
    private var wordsAdapter: FavoritesAddWordsAdapter
    fun textToSpeechFinished(): Unit {
        val favoritesAddInteractorInput: FavoritesAddInteractorInput = interactor
        if (favoritesAddInteractorInput == null) {
        Intrinsics.throwUninitializedPropertyAccessException("interactor")
        favoritesAddInteractorInput = null
        favoritesAddInteractorInput.requestSpeechFinished()
    }
    fun close(): Unit {
        val favoritesAddRouterInput: FavoritesAddRouterInput = router
        if (favoritesAddRouterInput == null) {
        Intrinsics.throwUninitializedPropertyAccessException("router")
        favoritesAddRouterInput = null
        favoritesAddRouterInput.close()
    }
    fun displayLoaderState(visible: Boolean): Unit {
        val activityFavoritesAddBinding: ActivityFavoritesAddBinding = binding
        if (activityFavoritesAddBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityFavoritesAddBinding = null
        val loader: LinearLayout = activityFavoritesAddBinding.loader
        Intrinsics.checkNotNullExpressionValue(loader, "loader")
        loader.setVisibility(visible ? 0 : 8)
    }
    fun displayPlay(text: String): Unit {
        val textToSpeech: TextToSpeech = textToSpeech
        if (textToSpeech != null) {
        textToSpeech.speak(text, 0, null, UUID.randomUUID().toString())
    }
    fun displayStop(): Unit {
        val textToSpeech: TextToSpeech = textToSpeech
        if (textToSpeech != null) {
        textToSpeech.stop()
    }
    fun displayAddRemoveButtons(isAdded: Boolean): Unit {
        val activityFavoritesAddBinding: ActivityFavoritesAddBinding = binding
        if (activityFavoritesAddBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityFavoritesAddBinding = null
        if (isAdded) {
        activityFavoritesAddBinding.addButton.setVisibility(8)
        activityFavoritesAddBinding.removeButton.setVisibility(0)
        activityFavoritesAddBinding.removeButton.setEnabled(true)
        } else {
        activityFavoritesAddBinding.removeButton.setVisibility(8)
        activityFavoritesAddBinding.addButton.setVisibility(0)
        val addButton: LinearLayout = activityFavoritesAddBinding.addButton
        Intrinsics.checkNotNullExpressionValue(addButton, "addButton")
        ViewGroupExtKt.setGroupEnabled(addButton, true)
    }
    fun displayWords(words: List<SentenceToWordsItem>, showTranslation: Boolean): Unit {
        val activityFavoritesAddBinding: ActivityFavoritesAddBinding = null
        if (!words.isEmpty()) {
        val activityFavoritesAddBinding2: ActivityFavoritesAddBinding = binding
        if (activityFavoritesAddBinding2 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityFavoritesAddBinding2 = null
        activityFavoritesAddBinding2.wordsPager.setOffscreenPageLimit(words.size())
        wordsAdapter = FavoritesAddWordsAdapter(words, showTranslation, Function0() {             override // kotlin.jvm.functions.Function0
        Object invoke() {
        Unit displayWords$lambda$0
        displayWords$lambda$0 = FavoritesAddActivity.displayWords$lambda$0(FavoritesAddActivity.this)
        return displayWords$lambda$0
        }, Function0() {             override // kotlin.jvm.functions.Function0
        Object invoke() {
        Unit displayWords$lambda$1
        displayWords$lambda$1 = FavoritesAddActivity.displayWords$lambda$1(FavoritesAddActivity.this)
        return displayWords$lambda$1
        })
        val activityFavoritesAddBinding3: ActivityFavoritesAddBinding = binding
        if (activityFavoritesAddBinding3 == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        } else {
        activityFavoritesAddBinding = activityFavoritesAddBinding3
        activityFavoritesAddBinding.wordsPager.setAdapter(wordsAdapter)
    }
    private var favoritesAddInteractorInput: FavoritesAddInteractorInput
    private var favoritesAddInteractorInput: FavoritesAddInteractorInput
    fun displayPhraseText(phraseText: String, selectableWordItems: List<SelectableWordItem>): Unit {
        int i
        val spannableString: SpannableString = SpannableString(phraseText)
        for (SelectableWordItem selectableWordItem : selectableWordItems) {
        val i2: Int = WhenMappings.$EnumSwitchMapping$0[selectableWordItem.getState().ordinal()]
        if (i2 == 1) {
        i = R.color.interface_int04
        } else if (i2 == 2) {
        i = R.color.text_label03
        } else {
        if (i2 != 3) {
        throw NoWhenBranchMatchedException()
        i = R.color.text_label01
        if (selectableWordItem.getStartIndex() >= 0 && selectableWordItem.getEndIndex() <= phraseText.length()) {
        try {
        spannableString.setSpan(ForegroundColorSpan(ContextCompat.getColor(this, i)), selectableWordItem.getStartIndex(), selectableWordItem.getEndIndex(), 33)
        } catch (Exception unused) {
        val activityFavoritesAddBinding: ActivityFavoritesAddBinding = binding
        if (activityFavoritesAddBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityFavoritesAddBinding = null
        activityFavoritesAddBinding.phraseTextView.setText(spannableString, TextView.BufferType.SPANNABLE)
    }
    fun displayWordCard(position: Int, isAdded: Boolean): Unit {
        val wordViewHolder: ViewHolder = getWordViewHolder(position)
        if (wordViewHolder != null) {
        wordViewHolder.setViewState(isAdded)
    }
    fun displayPlayButtons(): Unit {
        val favoritesAddWordsAdapter: FavoritesAddWordsAdapter = wordsAdapter
        if (favoritesAddWordsAdapter != null) {
        Intrinsics.checkNotNull(favoritesAddWordsAdapter)
        val itemCount: Int = favoritesAddWordsAdapter.getItemCount()
        for (int i = 0 i < itemCount i++) {
        val wordViewHolder: ViewHolder = getWordViewHolder(i)
        if (wordViewHolder != null) {
        wordViewHolder.showPlayButton()
    }
    fun displayWordStopButton(position: Int): Unit {
        val wordViewHolder: ViewHolder = getWordViewHolder(position)
        if (wordViewHolder != null) {
        wordViewHolder.showStopButton()
    }
    fun displayWordByIndex(position: Int): Unit {
        val activityFavoritesAddBinding: ActivityFavoritesAddBinding = binding
        if (activityFavoritesAddBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityFavoritesAddBinding = null
        activityFavoritesAddBinding.wordsPager.setCurrentItem(position)
    }
    fun getWordViewHolder(position: Int): ViewHolder {
        val activityFavoritesAddBinding: ActivityFavoritesAddBinding = binding
        if (activityFavoritesAddBinding == null) {
        Intrinsics.throwUninitializedPropertyAccessException("binding")
        activityFavoritesAddBinding = null
        val wordsPager: ViewPager2 = activityFavoritesAddBinding.wordsPager
        Intrinsics.checkNotNullExpressionValue(wordsPager, "wordsPager")
        val view: View = ViewGroupKt.get(wordsPager, 0)
        Intrinsics.checkNotNull(view, "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView")
        val findViewHolderForAdapterPosition: ViewHolder = ((RecyclerView) view).findViewHolderForAdapterPosition(position)
        if (findViewHolderForAdapterPosition instanceof FavoritesAddWordsAdapter.ViewHolder) {
        return (FavoritesAddWordsAdapter.ViewHolder) findViewHolderForAdapterPosition
        return null
    }
    fun onDestroy(): Unit {
        super.onDestroy()
        val textToSpeech: TextToSpeech = textToSpeech
        if (textToSpeech != null) {
        textToSpeech.stop()
        val textToSpeech2: TextToSpeech = textToSpeech
        if (textToSpeech2 != null) {
        textToSpeech2.shutdown()
        textToSpeech = null
    }
}
