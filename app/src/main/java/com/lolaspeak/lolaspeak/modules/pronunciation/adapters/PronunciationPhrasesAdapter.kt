package com.lolaspeak.lolaspeak.modules.pronunciation.adapters

import android.content.Context
import android.view.LayoutInflater
import android.view.MotionEvent
import android.view.TextureView
import android.view.View
import android.view.ViewGroup
import android.widget.ImageButton
import android.widget.ImageView
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.RecyclerView
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs
import com.lolaspeak.lolaspeak.R
import com.lolaspeak.lolaspeak.components.NativeSpeakerPlayer
import com.lolaspeak.lolaspeak.components.PronunciationTranscriptionView
import com.lolaspeak.lolaspeak.components.WordClickableTextView
import com.lolaspeak.lolaspeak.databinding.PronunciationPhraseCardBinding
import com.lolaspeak.lolaspeak.extensions.StringExtKt
import com.lolaspeak.lolaspeak.extensions.TextViewExtKt
import com.lolaspeak.lolaspeak.extensions.ViewExtKt
import com.lolaspeak.lolaspeak.helpers.BackgroundFactory
import com.lolaspeak.lolaspeak.modules.pronunciation.adapters.PronunciationPhrasesAdapter
import com.lolaspeak.lolaspeak.modules.pronunciation.model.PronunciationPhraseItem
import com.lolaspeak.lolaspeak.networking.DownloadImageTask
import com.lolaspeak.lolaspeak.networking.model.practice.WordIndex
import com.lolaspeak.lolaspeak.networking.model.pronunciation.PronunciationPhrase
import com.lolaspeak.lolaspeak.services.pronunciation.model.ProcessedPronunciationResult
import java.util.List
import kotlin.Unit
import kotlin.jvm.functions.Function0
import kotlin.jvm.functions.Function1
import kotlin.jvm.functions.Function2
import kotlin.math.MathKt
class PronunciationPhrasesAdapter {
    private var xi: ,
    private var onNativeSpeakerNormal: Function0<Unit>
    private var onNativeSpeakerSlow: Function0<Unit>
    private var onTranslationViewed: Function0<Unit>
    private var onWordClicked: Unit>
    private val phrases: List<PronunciationPhraseItem>
    private val translationsEnabled: Boolean
    fun PronunciationPhrasesAdapter(phrases: List<PronunciationPhraseItem>, z: Boolean): public {
        phrases = phrases
        translationsEnabled = z
    }
    fun setOnFavoritesClicked(listener: Function0<Unit>): Unit {
        onFavoritesClicked = listener
    }
    fun setOnNativeSpeakerNormal(listener: Function0<Unit>): Unit {
        onNativeSpeakerNormal = listener
    }
    fun setOnNativeSpeakerSlow(listener: Function0<Unit>): Unit {
        onNativeSpeakerSlow = listener
    }
    fun setOnTranslationViewed(listener: Function0<Unit>): Unit {
        onTranslationViewed = listener
    }
    fun setOnWordClicked(listener: Function1<String, Unit>): Unit {
        onWordClicked = listener
    }
    fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val inflate: PronunciationPhraseCardBinding = PronunciationPhraseCardBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false)
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)")
        return ViewHolder(this, inflate)
    }
    fun onBindViewHolder(holder: ViewHolder, position: Int): Unit {
        holder.bind(phrases.get(position))
    }
    fun getItemCount(): Int {
        return phrases.size()
    }
    fun onViewRecycled(holder: ViewHolder): Unit {
        super.onViewRecycled((PronunciationPhrasesAdapter) holder)
        holder.releaseResources()
    }
    fun ViewHolder(pronunciationPhrasesAdapter: PronunciationPhrasesAdapter, binding: PronunciationPhraseCardBinding): public {
        super(binding.getRoot())
        this$0 = pronunciationPhrasesAdapter
        binding = binding
        val context: Context = itemView.getContext()
        if (context != null) {
        itemView.setBackground(BackgroundFactory.cardViewNormal$default(BackgroundFactory.INSTANCE, context, 0.0f, 0.0f, 6, null))
        binding.favoritesButton.setOnClickListener(View.OnClickListener() {                 override // android.view.View.OnClickListener
        void onClick(View view) {
        PronunciationPhrasesAdapter.ViewHolder._init_$lambda$0(PronunciationPhrasesAdapter.this, view)
        })
        binding.phraseText.setWordClickListener(Function2() {                 override // kotlin.jvm.functions.Function2
        Object invoke(Object obj, Object obj2) {
        Unit _init_$lambda$1
        _init_$lambda$1 = PronunciationPhrasesAdapter.ViewHolder._init_$lambda$1(PronunciationPhrasesAdapter.this, (String) obj, ((Integer) obj2).intValue())
        return _init_$lambda$1
        })
        binding.pronunciationPlayer.setNormalPlaybackButtonIcons(R.drawable.ic_sound_glassy, R.drawable.ic_stop_glassy, 1.0f)
        binding.pronunciationPlayer.setSlowPlaybackButtonIcons(R.drawable.ic_snail_glassy, R.drawable.ic_stop_glassy, 1.0f)
        binding.pronunciationPlayer.setOnPlayerStateChanged(Function1() {                 override // kotlin.jvm.functions.Function1
        Object invoke(Object obj) {
        Unit _init_$lambda$2
        _init_$lambda$2 = PronunciationPhrasesAdapter.ViewHolder._init_$lambda$2(PronunciationPhrasesAdapter.this, (NativeSpeakerPlayer.PlayerState) obj)
        return _init_$lambda$2
        })
    }
    private var function0: Function0
    private var function1: Function1
    private var function0: Function0
    private var function02: Function0
    fun releaseResources(): Unit {
        binding.pronunciationPlayer.releaseResources()
    }
    fun bind(phrase: PronunciationPhraseItem): Unit {
        val pronunciationPhraseCardBinding: PronunciationPhraseCardBinding = binding
        val pronunciationPhrasesAdapter: PronunciationPhrasesAdapter = this$0
        if (phrase.getProcessedResult() == null) {
        pronunciationPhraseCardBinding.pronunciationProgress.setDuration(0)
        pronunciationPhraseCardBinding.pronunciationProgress.setProgress(0)
        pronunciationPhraseCardBinding.pronunciationProgress.setVisibility(4)
        pronunciationPhraseCardBinding.phraseTranscription.setText(StringExtKt.getCleaned(phrase.getModel().getTranscription()))
        showStaticImage(phrase.getModel())
        } else {
        val processedResult: ProcessedPronunciationResult = phrase.getProcessedResult()
        Intrinsics.checkNotNull(processedResult)
        showPronunciationProgress(MathKt.roundToInt(processedResult.getScore()), 0)
        val pronunciationTranscriptionView: PronunciationTranscriptionView = pronunciationPhraseCardBinding.phraseTranscription
        val processedResult2: ProcessedPronunciationResult = phrase.getProcessedResult()
        Intrinsics.checkNotNull(processedResult2)
        pronunciationTranscriptionView.setPronunciationResult(processedResult2)
        val audio: String = phrase.getModel().getAudio()
        if (audio == null || audio.length() == 0) {
        pronunciationPhraseCardBinding.pronunciationPlayer.setTtsData(phrase.getModel().getText(), "MALE")
        } else {
        pronunciationPhraseCardBinding.pronunciationPlayer.setAudioUrl(phrase.getModel().getAudio())
        pronunciationPhraseCardBinding.phraseText.setText(phrase.getModel().getText())
        pronunciationPhraseCardBinding.translateButton.setVisibility(pronunciationPhrasesAdapter.translationsEnabled ? 0 : 8)
        pronunciationPhraseCardBinding.translateButton.setOnTouchListener(View.OnTouchListener() {                 override // android.view.View.OnTouchListener
        boolean onTouch(View view, MotionEvent motionEvent) {
        boolean bind$lambda$0$0
        bind$lambda$0$0 = PronunciationPhrasesAdapter.ViewHolder.bind$lambda$0$0(PronunciationPhrasesAdapter.this, pronunciationPhraseCardBinding, phrase, view, motionEvent)
        return bind$lambda$0$0
        })
    }
    private var function0: Function0
    fun getVideoTexture(): TextureView {
        val videoTexture: TextureView = binding.videoTexture
        Intrinsics.checkNotNullExpressionValue(videoTexture, "videoTexture")
        return videoTexture
    }
    fun getTranscriptionView(): PronunciationTranscriptionView {
        val phraseTranscription: PronunciationTranscriptionView = binding.phraseTranscription
        Intrinsics.checkNotNullExpressionValue(phraseTranscription, "phraseTranscription")
        return phraseTranscription
    }
    fun getFavoritesButton(): ImageButton {
        val favoritesButton: ImageButton = binding.favoritesButton
        Intrinsics.checkNotNullExpressionValue(favoritesButton, "favoritesButton")
        return favoritesButton
    }
    fun getTranslateButton(): ImageButton {
        val translateButton: ImageButton = binding.translateButton
        Intrinsics.checkNotNullExpressionValue(translateButton, "translateButton")
        return translateButton
    }
    fun showPronunciationProgress(progress: Int, duration: Int): Unit {
        val pronunciationPhraseCardBinding: PronunciationPhraseCardBinding = binding
        pronunciationPhraseCardBinding.imageView.setVisibility(4)
        pronunciationPhraseCardBinding.videoTexture.setVisibility(4)
        pronunciationPhraseCardBinding.pronunciationProgress.setVisibility(0)
        pronunciationPhraseCardBinding.pronunciationProgress.setDuration(duration)
        pronunciationPhraseCardBinding.pronunciationProgress.setProgress(progress)
    }
    fun showStaticImage(phrase: PronunciationPhrase): Unit {
        String coverVideo
        binding.imageView.setVisibility(0)
        val coverImage: String = phrase.getCoverImage()
        if ((coverImage == null || coverImage.length() == 0) && ((coverVideo = phrase.getCoverVideo()) == null || coverVideo.length() == 0)) {
        binding.imageView.setImageResource(getBindingAdapterPosition() % 2 == 0 ? R.drawable.video_mouth_even : R.drawable.video_mouth_odd)
        return
        val imageView: ImageView = binding.imageView
        Intrinsics.checkNotNullExpressionValue(imageView, "imageView")
        DownloadImageTask.execute$default(DownloadImageTask(imageView), phrase.getCoverImage(), null, 2, null)
    }
    fun stopAudioPlayer(): Unit {
        binding.pronunciationPlayer.stop()
    }
    fun setTranscriptionResult(recognitionResult: ProcessedPronunciationResult): Unit {
        binding.phraseTranscription.setPronunciationResult(recognitionResult)
    }
    fun setRecognitionPhrase(phrase: String, indices: List<WordIndex>): Unit {
        val phraseText: WordClickableTextView = binding.phraseText
        Intrinsics.checkNotNullExpressionValue(phraseText, "phraseText")
        TextViewExtKt.setText(phraseText, phrase, indices, R.color.text_label01)
    }
    fun clearRecognitionPhraseFormatting(): Unit {
        binding.phraseText.setText(binding.phraseText.getText().toString())
        binding.phraseText.setTextColor(ContextCompat.getColor(itemView.getContext(), R.color.text_label01))
    }
    fun clearTranscriptionFormatting(): Unit {
        binding.phraseTranscription.clearFormatting()
    }
    fun setPronunciationCardSoundsEnabled(value: Boolean): Unit {
        binding.pronunciationPlayer.setEnabled(value)
        binding.phraseText.setEnabled(value)
    }
}
