package com.lolaspeak.lolaspeak.modules.pronunciationdetails.interactor

import androidx.constraintlayout.core.motion.utils.TypedValues
import com.lolaspeak.lolaspeak.extensions.StringExtKt
import com.lolaspeak.lolaspeak.modules.favoritesadd.networking.FavoritesAddNetworkingInput
import com.lolaspeak.lolaspeak.modules.pronunciationdetails.model.PronunciationDetailsItem
import com.lolaspeak.lolaspeak.modules.pronunciationdetails.model.TranscriptionElementItem
import com.lolaspeak.lolaspeak.modules.pronunciationdetails.presenter.PronunciationDetailsPresenterInput
import com.lolaspeak.lolaspeak.modules.words.model.WordsCollectionKind
import com.lolaspeak.lolaspeak.networking.model.pronunciation.TranscriptionElement
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.MixpanelAnalyticsInput
import com.lolaspeak.lolaspeak.services.pronunciation.PronunciationServiceType
import com.lolaspeak.lolaspeak.services.pronunciation.model.ProcessedPronunciationResult
import java.util.ArrayList
import java.util.Iterator
import java.util.List
import kotlin.collections.CollectionsKt
import kotlin.coroutines.CoroutineContext
import kotlin.text.Regex
import kotlin.text.StringsKt
import kotlinx.coroutines.BuildersKt
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.CoroutineScopeKt
import kotlinx.coroutines.Dispatchers
class PronunciationDetailsInteractor : PronunciationDetailsInteractorInput, CoroutineScope {
    private var k: ,
    private var currentSymbolIndex: Int
    private var currentWordIndex: Int
    private val mixpanelAnalytics: MixpanelAnalyticsInput
    private val networking: FavoritesAddNetworkingInput
    private val phraseId: Int
    private val phraseText: String
    private val phraseTranscription: String
    private val presenter: PronunciationDetailsPresenterInput
    private val pronunciationDetailsData: List<PronunciationDetailsItem>
    private val pronunciationResults: List<Float>
    private val sensitivity: Int
    private val transcriptionElements: List<TranscriptionElement>
    fun getCoroutineContext(): CoroutineContext {
        return $$delegate_0.getCoroutineContext()
    }
    fun PronunciationDetailsInteractor(presenter: PronunciationDetailsPresenterInput, networking: FavoritesAddNetworkingInput, mixpanelAnalytics: MixpanelAnalyticsInput, phraseText: String, i: Int, phraseTranscription: String, pronunciationResults: List<Float>, i2: Int, transcriptionElements: List<TranscriptionElement>): public {
        $$delegate_0 = CoroutineScopeKt.MainScope()
        presenter = presenter
        networking = networking
        mixpanelAnalytics = mixpanelAnalytics
        phraseText = phraseText
        phraseId = i
        phraseTranscription = phraseTranscription
        pronunciationResults = pronunciationResults
        sensitivity = i2
        transcriptionElements = transcriptionElements
        currentWordIndex = -1
        currentSymbolIndex = -1
        pronunciationDetailsData = ArrayList()
    }
    fun getCurrentWord(): PronunciationDetailsItem {
        return (PronunciationDetailsItem) getOrNull(pronunciationDetailsData, currentWordIndex)
    }
    fun getCurrentSymbol(): TranscriptionElementItem {
        List<TranscriptionElementItem> transcriptionElements
        val currentWord: PronunciationDetailsItem = getCurrentWord()
        if (currentWord == null || (transcriptionElements = currentWord.getTranscriptionElements()) == null) {
        return null
        return (TranscriptionElementItem) getOrNull(transcriptionElements, currentSymbolIndex)
    }
    fun initialize(): Unit {
        Object obj
        mixpanelAnalytics.PRONUNCIATION_DETAILS_VIEW(phraseText)
        List split$default = split$default((CharSequence) Regex("[.,:?!]").replace(trim((CharSequence) phraseText).toString(), ""), String[]{" "}, false, 0, 6, (Object) null)
        List split$default2 = split$default((CharSequence) trim((CharSequence) phraseTranscription).toString(), String[]{" "}, false, 0, 6, (Object) null)
        if (split$default.size() != split$default2.size()) {
        close()
        return
        val i: Int = 0
        for (Object obj2 : split$default2) {
        val i2: Int = i + 1
        if (i < 0) {
        throwIndexOverflow()
        val str: String = (String) obj2
        String replace$default = replace$default(str, ".", "", false, 4, (Object) null)
        val arrayList: ArrayList = ArrayList()
        while (replace$default.length() > 0) {
        val it: Iterator<T> = transcriptionElements.iterator()
        while (true) {
        if (it.hasNext()) {
        obj = it.next()
        if (startsWith(replace$default, ((TranscriptionElement) obj).getSymb(), true)) {
        break
        } else {
        obj = null
        break
        val transcriptionElement: TranscriptionElement = (TranscriptionElement) obj
        if (transcriptionElement != null) {
        arrayList.add(TranscriptionElementItem.INSTANCE.createFromModel(transcriptionElement))
        replace$default = replace$default.substring(transcriptionElement.getSymb().length())
        Intrinsics.checkNotNullExpressionValue(replace$default, "substring(...)")
        pronunciationDetailsData.add(PronunciationDetailsItem((String) split$default.get(i), str, arrayList, 0, 0, 0, 0, false, null, TypedValues.PositionType.TYPE_PERCENT_HEIGHT, null))
        i = i2
        if (pronunciationDetailsData.isEmpty()) {
        close()
        return
        val i3: Int = 0
        for (PronunciationDetailsItem pronunciationDetailsItem : pronunciationDetailsData) {
        int indexOf$default = indexOf$default((CharSequence) phraseText, pronunciationDetailsItem.getWord(), i3, false, 4, (Object) null)
        if (indexOf$default != -1) {
        pronunciationDetailsItem.setWordStartIndex(indexOf$default)
        pronunciationDetailsItem.setWordEndIndex(indexOf$default + pronunciationDetailsItem.getWord().length())
        i3 = pronunciationDetailsItem.getWordEndIndex()
        val i4: Int = 0
        for (PronunciationDetailsItem pronunciationDetailsItem2 : pronunciationDetailsData) {
        int indexOf$default2 = indexOf$default((CharSequence) phraseTranscription, pronunciationDetailsItem2.getTranscription(), i4, false, 4, (Object) null)
        if (indexOf$default2 != -1) {
        pronunciationDetailsItem2.setTranscriptionStartIndex(indexOf$default2)
        pronunciationDetailsItem2.setTranscriptionEndIndex(indexOf$default2 + pronunciationDetailsItem2.getTranscription().length())
        i4 = pronunciationDetailsItem2.getTranscriptionEndIndex()
        val i5: Int = 0
        for (TranscriptionElementItem transcriptionElementItem : pronunciationDetailsItem2.getTranscriptionElements()) {
        int indexOf$default3 = indexOf$default((CharSequence) pronunciationDetailsItem2.getTranscription(), transcriptionElementItem.getSymb(), i5, false, 4, (Object) null)
        if (indexOf$default3 != -1) {
        transcriptionElementItem.setStartIndex(pronunciationDetailsItem2.getTranscriptionStartIndex() + indexOf$default3)
        transcriptionElementItem.setEndIndex(pronunciationDetailsItem2.getTranscriptionStartIndex() + indexOf$default3 + transcriptionElementItem.getSymb().length())
        i5 = indexOf$default3 + transcriptionElementItem.getSymb().length()
        ProcessedPronunciationResult processRecognitionResult$default = PronunciationServiceType.Companion.processRecognitionResult$default(PronunciationServiceType.INSTANCE, StringExtKt.getCleaned(phraseTranscription), sensitivity, pronunciationResults, null, 8, null)
        val it2: Iterator<T> = pronunciationDetailsData.iterator()
        while (it2.hasNext()) {
        for (TranscriptionElementItem transcriptionElementItem2 : ((PronunciationDetailsItem) it2.next()).getTranscriptionElements()) {
        if (transcriptionElementItem2.isIn(processRecognitionResult$default.getIncorrectIndices())) {
        transcriptionElementItem2.setRecognitionState(TranscriptionElementItem.RecognitionState.INCORRECT)
        if (transcriptionElementItem2.isIn(processRecognitionResult$default.getErrorIndices())) {
        transcriptionElementItem2.setRecognitionState(TranscriptionElementItem.RecognitionState.ERROR)
        if (transcriptionElementItem2.isIn(processRecognitionResult$default.getCorrectIndices())) {
        transcriptionElementItem2.setRecognitionState(TranscriptionElementItem.RecognitionState.CORRECT)
        launch(this, Dispatchers.getIO(), null, PronunciationDetailsInteractor$initialize$5(this, null), 2, null)
    }
    fun setCurrentWordIndex(index: Int): Unit {
        String str
        val currentWord: PronunciationDetailsItem = getCurrentWord()
        val word: String = currentWord != null ? currentWord.getWord() : null
        currentWordIndex = index
        if (getCurrentWord() != null) {
        val pronunciationDetailsPresenterInput: PronunciationDetailsPresenterInput = presenter
        val currentWord2: PronunciationDetailsItem = getCurrentWord()
        Intrinsics.checkNotNull(currentWord2)
        val wordStartIndex: Int = currentWord2.getWordStartIndex()
        val currentWord3: PronunciationDetailsItem = getCurrentWord()
        Intrinsics.checkNotNull(currentWord3)
        pronunciationDetailsPresenterInput.presentPhraseTextSelectedWord(wordStartIndex, currentWord3.getWordEndIndex())
        val pronunciationDetailsPresenterInput2: PronunciationDetailsPresenterInput = presenter
        val currentWord4: PronunciationDetailsItem = getCurrentWord()
        Intrinsics.checkNotNull(currentWord4)
        pronunciationDetailsPresenterInput2.presentSymbols(currentWord4.getTranscriptionElements())
        presenter.presentScrollProgress(currentWordIndex + 1)
        val currentWord5: PronunciationDetailsItem = getCurrentWord()
        val word2: String = currentWord5 != null ? currentWord5.getWord() : null
        val str2: String = word
        if (str2 == null || str2.length() == 0 || (str = word2) == null || str.length() == 0) {
        return
        mixpanelAnalytics.PRONUNCIATION_DETAILS_SCROLL_WORD(phraseText, word, word2)
    }
    fun setCurrentWordByTextClick(index: Int): Unit {
        if (index != -1) {
        presenter.presentWordByIndex(index)
    }
    fun requestNextWord(): Unit {
        if (currentWordIndex == pronunciationDetailsData.size() - 1) {
        close()
        } else {
        presenter.presentNextWord()
    }
    fun playCurrentWordSound(): Unit {
        if (getCurrentWord() != null) {
        val pronunciationDetailsPresenterInput: PronunciationDetailsPresenterInput = presenter
        val currentWord: PronunciationDetailsItem = getCurrentWord()
        Intrinsics.checkNotNull(currentWord)
        pronunciationDetailsPresenterInput.presentTextToSpeech(currentWord.getWord())
        val mixpanelAnalyticsInput: MixpanelAnalyticsInput = mixpanelAnalytics
        val str: String = phraseText
        val currentWord2: PronunciationDetailsItem = getCurrentWord()
        Intrinsics.checkNotNull(currentWord2)
        mixpanelAnalyticsInput.PRONUNCIATION_DETAILS_NATIVE_LISTENED_WORD(str, currentWord2.getWord())
    }
    fun stopCurrentWordSound(): Unit {
        presenter.presentTextToSpeechStop()
    }
    fun setCurrentSymbolIndex(position: Int): Unit {
        String str
        String word
        val str2: String = ""
        if (currentSymbolIndex != position) {
        val currentSymbol: TranscriptionElementItem = getCurrentSymbol()
        str = currentSymbol != null ? currentSymbol.getSymb() : null
        } else {
        str = ""
        currentSymbolIndex = position
        val currentSymbol2: TranscriptionElementItem = getCurrentSymbol()
        if (currentSymbol2 == null) {
        return
        if (currentSymbol2.getWatchVideoId() != 0 && (currentSymbol2.getWatchImageCover().length() > 0 || currentSymbol2.getWatchVideoCover().length() > 0)) {
        presenter.presentSymbolWatchButton(currentSymbol2.getWatchImageCover(), currentSymbol2.getWatchVideoCover())
        } else {
        presenter.hideSymbolWatchButton()
        val symb: String = currentSymbol2.getSymb()
        val str3: String = str
        if (str3 == null || str3.length() == 0 || symb.length() <= 0) {
        return
        val mixpanelAnalyticsInput: MixpanelAnalyticsInput = mixpanelAnalytics
        val str4: String = phraseText
        val currentWord: PronunciationDetailsItem = getCurrentWord()
        if (currentWord != null && (word = currentWord.getWord()) != null) {
        str2 = word
        mixpanelAnalyticsInput.PRONUNCIATION_DETAILS_SCROLL_SYMBOL(str4, str2, str, symb)
    }
    fun playSymbolAudio(): Unit {
        String str
        val currentSymbol: TranscriptionElementItem = getCurrentSymbol()
        if (currentSymbol != null && currentSymbol.getAudio().length() > 0) {
        presenter.presentSymbolSoundButtonStop()
        presenter.presentSymbolAudioPlay(currentSymbol.getAudio())
        val mixpanelAnalyticsInput: MixpanelAnalyticsInput = mixpanelAnalytics
        val str2: String = phraseText
        val currentWord: PronunciationDetailsItem = getCurrentWord()
        if (currentWord == null || (str = currentWord.getWord()) == null) {
        str = ""
        mixpanelAnalyticsInput.PRONUNCIATION_DETAILS_NATIVE_LISTENED_SYMBOL(str2, str, currentSymbol.getSymb())
    }
    fun stopSymbolAudio(): Unit {
        presenter.presentSymbolAudioStop()
        presenter.presentSymbolSoundButtonPlay()
    }
    fun openSymbolWatchVideo(): Unit {
        val currentSymbol: TranscriptionElementItem = getCurrentSymbol()
        if (currentSymbol == null || currentSymbol.getWatchVideoId() == 0) {
        return
        presenter.presentSymbolWatchVideo(currentSymbol.getWatchVideoId())
    }
    fun addToFavorites(wordsCollectionKind: WordsCollectionKind, wordsUserPackId: Int): Unit {
        launch(this, Dispatchers.getIO(), null, PronunciationDetailsInteractor$addToFavorites$1(this, wordsCollectionKind, wordsUserPackId, null), 2, null)
    }
    fun requestWordsCollectionSelector(): Unit {
        presenter.presentWordsCollectionSelector()
    }
    fun close(): Unit {
        presenter.close()
    }
}
