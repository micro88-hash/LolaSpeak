package com.lolaspeak.lolaspeak.modules.pronunciation.adapters;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.ImageView;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.lolaspeak.lolaspeak.R;
import com.lolaspeak.lolaspeak.components.NativeSpeakerPlayer;
import com.lolaspeak.lolaspeak.components.PronunciationTranscriptionView;
import com.lolaspeak.lolaspeak.components.WordClickableTextView;
import com.lolaspeak.lolaspeak.databinding.PronunciationPhraseCardBinding;
import com.lolaspeak.lolaspeak.extensions.StringExtKt;
import com.lolaspeak.lolaspeak.extensions.TextViewExtKt;
import com.lolaspeak.lolaspeak.extensions.ViewExtKt;
import com.lolaspeak.lolaspeak.helpers.BackgroundFactory;
import com.lolaspeak.lolaspeak.modules.pronunciation.adapters.PronunciationPhrasesAdapter;
import com.lolaspeak.lolaspeak.modules.pronunciation.model.PronunciationPhraseItem;
import com.lolaspeak.lolaspeak.networking.DownloadImageTask;
import com.lolaspeak.lolaspeak.networking.model.practice.WordIndex;
import com.lolaspeak.lolaspeak.networking.model.pronunciation.PronunciationPhrase;
import com.lolaspeak.lolaspeak.services.pronunciation.model.ProcessedPronunciationResult;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;

/* compiled from: PronunciationPhrasesAdapter.kt */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\u0018\u00002\f\u0012\b\u0012\u00060\u0002R\u00020\u00000\u0001:\u0001#B\u001d\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0014\u0010\u0013\u001a\u00020\f2\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\f0\u000bJ\u0014\u0010\u0015\u001a\u00020\f2\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\f0\u000bJ\u0014\u0010\u0016\u001a\u00020\f2\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\f0\u000bJ\u0014\u0010\u0017\u001a\u00020\f2\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\f0\u000bJ\u001a\u0010\u0018\u001a\u00020\f2\u0012\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\f0\u0011J\u001c\u0010\u0019\u001a\u00060\u0002R\u00020\u00002\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001dH\u0016J\u001c\u0010\u001e\u001a\u00020\f2\n\u0010\u001f\u001a\u00060\u0002R\u00020\u00002\u0006\u0010 \u001a\u00020\u001dH\u0016J\b\u0010!\u001a\u00020\u001dH\u0016J\u0014\u0010\"\u001a\u00020\f2\n\u0010\u001f\u001a\u00060\u0002R\u00020\u0000H\u0016R\u0014\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\n\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\r\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\u0010\u001a\u0010\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\f\u0018\u00010\u0011X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006$"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/pronunciation/adapters/PronunciationPhrasesAdapter;", "Landroidx/recyclerview/widget/RecyclerView$Adapter;", "Lcom/lolaspeak/lolaspeak/modules/pronunciation/adapters/PronunciationPhrasesAdapter$ViewHolder;", "phrases", "", "Lcom/lolaspeak/lolaspeak/modules/pronunciation/model/PronunciationPhraseItem;", "translationsEnabled", "", "<init>", "(Ljava/util/List;Z)V", "onFavoritesClicked", "Lkotlin/Function0;", "", "onNativeSpeakerNormal", "onNativeSpeakerSlow", "onTranslationViewed", "onWordClicked", "Lkotlin/Function1;", "", "setOnFavoritesClicked", "listener", "setOnNativeSpeakerNormal", "setOnNativeSpeakerSlow", "setOnTranslationViewed", "setOnWordClicked", "onCreateViewHolder", "parent", "Landroid/view/ViewGroup;", "viewType", "", "onBindViewHolder", "holder", "position", "getItemCount", "onViewRecycled", "ViewHolder", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class PronunciationPhrasesAdapter extends RecyclerView.Adapter<ViewHolder> {
    private Function0<Unit> onFavoritesClicked;
    private Function0<Unit> onNativeSpeakerNormal;
    private Function0<Unit> onNativeSpeakerSlow;
    private Function0<Unit> onTranslationViewed;
    private Function1<? super String, Unit> onWordClicked;
    private final List<PronunciationPhraseItem> phrases;
    private final boolean translationsEnabled;

    public PronunciationPhrasesAdapter(List<PronunciationPhraseItem> phrases, boolean z) {
        Intrinsics.checkNotNullParameter(phrases, "phrases");
        this.phrases = phrases;
        this.translationsEnabled = z;
    }

    public final void setOnFavoritesClicked(Function0<Unit> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.onFavoritesClicked = listener;
    }

    public final void setOnNativeSpeakerNormal(Function0<Unit> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.onNativeSpeakerNormal = listener;
    }

    public final void setOnNativeSpeakerSlow(Function0<Unit> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.onNativeSpeakerSlow = listener;
    }

    public final void setOnTranslationViewed(Function0<Unit> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.onTranslationViewed = listener;
    }

    public final void setOnWordClicked(Function1<? super String, Unit> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.onWordClicked = listener;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        PronunciationPhraseCardBinding inflate = PronunciationPhraseCardBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        return new ViewHolder(this, inflate);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(ViewHolder holder, int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        holder.bind(this.phrases.get(position));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.phrases.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onViewRecycled(ViewHolder holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewRecycled((PronunciationPhrasesAdapter) holder);
        holder.releaseResources();
    }

    /* compiled from: PronunciationPhrasesAdapter.kt */
    @Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\b\u0086\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0006\u0010\u0006\u001a\u00020\u0007J\u0010\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\nH\u0007J\u0006\u0010\u000b\u001a\u00020\fJ\u0006\u0010\r\u001a\u00020\u000eJ\u0006\u0010\u000f\u001a\u00020\u0010J\u0006\u0010\u0011\u001a\u00020\u0010J\u0016\u0010\u0012\u001a\u00020\u00072\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0014J\u0010\u0010\u0016\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0017H\u0002J\u0006\u0010\u0018\u001a\u00020\u0007J\u000e\u0010\u0019\u001a\u00020\u00072\u0006\u0010\u001a\u001a\u00020\u001bJ\u001c\u0010\u001c\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u001d2\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020 0\u001fJ\u0006\u0010!\u001a\u00020\u0007J\u0006\u0010\"\u001a\u00020\u0007J\u000e\u0010#\u001a\u00020\u00072\u0006\u0010$\u001a\u00020%R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006&"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/pronunciation/adapters/PronunciationPhrasesAdapter$ViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$ViewHolder;", "binding", "Lcom/lolaspeak/lolaspeak/databinding/PronunciationPhraseCardBinding;", "<init>", "(Lcom/lolaspeak/lolaspeak/modules/pronunciation/adapters/PronunciationPhrasesAdapter;Lcom/lolaspeak/lolaspeak/databinding/PronunciationPhraseCardBinding;)V", "releaseResources", "", "bind", "phrase", "Lcom/lolaspeak/lolaspeak/modules/pronunciation/model/PronunciationPhraseItem;", "getVideoTexture", "Landroid/view/TextureView;", "getTranscriptionView", "Lcom/lolaspeak/lolaspeak/components/PronunciationTranscriptionView;", "getFavoritesButton", "Landroid/widget/ImageButton;", "getTranslateButton", "showPronunciationProgress", "progress", "", "duration", "showStaticImage", "Lcom/lolaspeak/lolaspeak/networking/model/pronunciation/PronunciationPhrase;", "stopAudioPlayer", "setTranscriptionResult", "recognitionResult", "Lcom/lolaspeak/lolaspeak/services/pronunciation/model/ProcessedPronunciationResult;", "setRecognitionPhrase", "", "indices", "", "Lcom/lolaspeak/lolaspeak/networking/model/practice/WordIndex;", "clearRecognitionPhraseFormatting", "clearTranscriptionFormatting", "setPronunciationCardSoundsEnabled", "value", "", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public final class ViewHolder extends RecyclerView.ViewHolder {
        private final PronunciationPhraseCardBinding binding;
        final /* synthetic */ PronunciationPhrasesAdapter this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ViewHolder(final PronunciationPhrasesAdapter pronunciationPhrasesAdapter, PronunciationPhraseCardBinding binding) {
            super(binding.getRoot());
            Intrinsics.checkNotNullParameter(binding, "binding");
            this.this$0 = pronunciationPhrasesAdapter;
            this.binding = binding;
            Context context = this.itemView.getContext();
            if (context != null) {
                this.itemView.setBackground(BackgroundFactory.cardViewNormal$default(BackgroundFactory.INSTANCE, context, 0.0f, 0.0f, 6, null));
            }
            binding.favoritesButton.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.pronunciation.adapters.PronunciationPhrasesAdapter$ViewHolder$$ExternalSyntheticLambda0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    PronunciationPhrasesAdapter.ViewHolder._init_$lambda$0(PronunciationPhrasesAdapter.this, view);
                }
            });
            binding.phraseText.setWordClickListener(new Function2() { // from class: com.lolaspeak.lolaspeak.modules.pronunciation.adapters.PronunciationPhrasesAdapter$ViewHolder$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    Unit _init_$lambda$1;
                    _init_$lambda$1 = PronunciationPhrasesAdapter.ViewHolder._init_$lambda$1(PronunciationPhrasesAdapter.this, (String) obj, ((Integer) obj2).intValue());
                    return _init_$lambda$1;
                }
            });
            binding.pronunciationPlayer.setNormalPlaybackButtonIcons(R.drawable.ic_sound_glassy, R.drawable.ic_stop_glassy, 1.0f);
            binding.pronunciationPlayer.setSlowPlaybackButtonIcons(R.drawable.ic_snail_glassy, R.drawable.ic_stop_glassy, 1.0f);
            binding.pronunciationPlayer.setOnPlayerStateChanged(new Function1() { // from class: com.lolaspeak.lolaspeak.modules.pronunciation.adapters.PronunciationPhrasesAdapter$ViewHolder$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    Unit _init_$lambda$2;
                    _init_$lambda$2 = PronunciationPhrasesAdapter.ViewHolder._init_$lambda$2(PronunciationPhrasesAdapter.this, (NativeSpeakerPlayer.PlayerState) obj);
                    return _init_$lambda$2;
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void _init_$lambda$0(PronunciationPhrasesAdapter pronunciationPhrasesAdapter, View view) {
            Function0 function0 = pronunciationPhrasesAdapter.onFavoritesClicked;
            if (function0 != null) {
                function0.invoke();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit _init_$lambda$1(PronunciationPhrasesAdapter pronunciationPhrasesAdapter, String word, int i) {
            Intrinsics.checkNotNullParameter(word, "word");
            Function1 function1 = pronunciationPhrasesAdapter.onWordClicked;
            if (function1 != null) {
                function1.invoke(word);
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit _init_$lambda$2(PronunciationPhrasesAdapter pronunciationPhrasesAdapter, NativeSpeakerPlayer.PlayerState state) {
            Function0 function0;
            Intrinsics.checkNotNullParameter(state, "state");
            if (state == NativeSpeakerPlayer.PlayerState.PLAYING_NORMALLY) {
                Function0 function02 = pronunciationPhrasesAdapter.onNativeSpeakerNormal;
                if (function02 != null) {
                    function02.invoke();
                }
            } else if (state == NativeSpeakerPlayer.PlayerState.PLAYING_SLOWLY && (function0 = pronunciationPhrasesAdapter.onNativeSpeakerSlow) != null) {
                function0.invoke();
            }
            return Unit.INSTANCE;
        }

        public final void releaseResources() {
            this.binding.pronunciationPlayer.releaseResources();
        }

        public final void bind(final PronunciationPhraseItem phrase) {
            Intrinsics.checkNotNullParameter(phrase, "phrase");
            final PronunciationPhraseCardBinding pronunciationPhraseCardBinding = this.binding;
            final PronunciationPhrasesAdapter pronunciationPhrasesAdapter = this.this$0;
            if (phrase.getProcessedResult() == null) {
                pronunciationPhraseCardBinding.pronunciationProgress.setDuration(0);
                pronunciationPhraseCardBinding.pronunciationProgress.setProgress(0);
                pronunciationPhraseCardBinding.pronunciationProgress.setVisibility(4);
                pronunciationPhraseCardBinding.phraseTranscription.setText(StringExtKt.getCleaned(phrase.getModel().getTranscription()));
                showStaticImage(phrase.getModel());
            } else {
                ProcessedPronunciationResult processedResult = phrase.getProcessedResult();
                Intrinsics.checkNotNull(processedResult);
                showPronunciationProgress(MathKt.roundToInt(processedResult.getScore()), 0);
                PronunciationTranscriptionView pronunciationTranscriptionView = pronunciationPhraseCardBinding.phraseTranscription;
                ProcessedPronunciationResult processedResult2 = phrase.getProcessedResult();
                Intrinsics.checkNotNull(processedResult2);
                pronunciationTranscriptionView.setPronunciationResult(processedResult2);
            }
            String audio = phrase.getModel().getAudio();
            if (audio == null || audio.length() == 0) {
                pronunciationPhraseCardBinding.pronunciationPlayer.setTtsData(phrase.getModel().getText(), "MALE");
            } else {
                pronunciationPhraseCardBinding.pronunciationPlayer.setAudioUrl(phrase.getModel().getAudio());
            }
            pronunciationPhraseCardBinding.phraseText.setText(phrase.getModel().getText());
            pronunciationPhraseCardBinding.translateButton.setVisibility(pronunciationPhrasesAdapter.translationsEnabled ? 0 : 8);
            pronunciationPhraseCardBinding.translateButton.setOnTouchListener(new View.OnTouchListener() { // from class: com.lolaspeak.lolaspeak.modules.pronunciation.adapters.PronunciationPhrasesAdapter$ViewHolder$$ExternalSyntheticLambda3
                @Override // android.view.View.OnTouchListener
                public final boolean onTouch(View view, MotionEvent motionEvent) {
                    boolean bind$lambda$0$0;
                    bind$lambda$0$0 = PronunciationPhrasesAdapter.ViewHolder.bind$lambda$0$0(PronunciationPhrasesAdapter.this, pronunciationPhraseCardBinding, phrase, view, motionEvent);
                    return bind$lambda$0$0;
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final boolean bind$lambda$0$0(PronunciationPhrasesAdapter pronunciationPhrasesAdapter, PronunciationPhraseCardBinding pronunciationPhraseCardBinding, PronunciationPhraseItem pronunciationPhraseItem, View view, MotionEvent motionEvent) {
            if (motionEvent.getAction() == 0) {
                Intrinsics.checkNotNull(view);
                ViewExtKt.performHapticFeedback(view);
                Function0 function0 = pronunciationPhrasesAdapter.onTranslationViewed;
                if (function0 != null) {
                    function0.invoke();
                }
                pronunciationPhraseCardBinding.phraseText.setText(pronunciationPhraseItem.getModel().getTranslation());
                pronunciationPhraseCardBinding.phraseText.setEnabled(false);
            } else if (motionEvent.getAction() == 1) {
                Intrinsics.checkNotNull(view);
                ViewExtKt.performHapticFeedback(view);
                pronunciationPhraseCardBinding.phraseText.setText(pronunciationPhraseItem.getModel().getText());
                pronunciationPhraseCardBinding.phraseText.setEnabled(true);
            }
            return view.onTouchEvent(motionEvent);
        }

        public final TextureView getVideoTexture() {
            TextureView videoTexture = this.binding.videoTexture;
            Intrinsics.checkNotNullExpressionValue(videoTexture, "videoTexture");
            return videoTexture;
        }

        public final PronunciationTranscriptionView getTranscriptionView() {
            PronunciationTranscriptionView phraseTranscription = this.binding.phraseTranscription;
            Intrinsics.checkNotNullExpressionValue(phraseTranscription, "phraseTranscription");
            return phraseTranscription;
        }

        public final ImageButton getFavoritesButton() {
            ImageButton favoritesButton = this.binding.favoritesButton;
            Intrinsics.checkNotNullExpressionValue(favoritesButton, "favoritesButton");
            return favoritesButton;
        }

        public final ImageButton getTranslateButton() {
            ImageButton translateButton = this.binding.translateButton;
            Intrinsics.checkNotNullExpressionValue(translateButton, "translateButton");
            return translateButton;
        }

        public final void showPronunciationProgress(int progress, int duration) {
            PronunciationPhraseCardBinding pronunciationPhraseCardBinding = this.binding;
            pronunciationPhraseCardBinding.imageView.setVisibility(4);
            pronunciationPhraseCardBinding.videoTexture.setVisibility(4);
            pronunciationPhraseCardBinding.pronunciationProgress.setVisibility(0);
            pronunciationPhraseCardBinding.pronunciationProgress.setDuration(duration);
            pronunciationPhraseCardBinding.pronunciationProgress.setProgress(progress);
        }

        private final void showStaticImage(PronunciationPhrase phrase) {
            String coverVideo;
            this.binding.imageView.setVisibility(0);
            String coverImage = phrase.getCoverImage();
            if ((coverImage == null || coverImage.length() == 0) && ((coverVideo = phrase.getCoverVideo()) == null || coverVideo.length() == 0)) {
                this.binding.imageView.setImageResource(getBindingAdapterPosition() % 2 == 0 ? R.drawable.video_mouth_even : R.drawable.video_mouth_odd);
                return;
            }
            ImageView imageView = this.binding.imageView;
            Intrinsics.checkNotNullExpressionValue(imageView, "imageView");
            DownloadImageTask.execute$default(new DownloadImageTask(imageView), phrase.getCoverImage(), null, 2, null);
        }

        public final void stopAudioPlayer() {
            this.binding.pronunciationPlayer.stop();
        }

        public final void setTranscriptionResult(ProcessedPronunciationResult recognitionResult) {
            Intrinsics.checkNotNullParameter(recognitionResult, "recognitionResult");
            this.binding.phraseTranscription.setPronunciationResult(recognitionResult);
        }

        public final void setRecognitionPhrase(String phrase, List<WordIndex> indices) {
            Intrinsics.checkNotNullParameter(phrase, "phrase");
            Intrinsics.checkNotNullParameter(indices, "indices");
            WordClickableTextView phraseText = this.binding.phraseText;
            Intrinsics.checkNotNullExpressionValue(phraseText, "phraseText");
            TextViewExtKt.setText(phraseText, phrase, indices, R.color.text_label01);
        }

        public final void clearRecognitionPhraseFormatting() {
            this.binding.phraseText.setText(this.binding.phraseText.getText().toString());
            this.binding.phraseText.setTextColor(ContextCompat.getColor(this.itemView.getContext(), R.color.text_label01));
        }

        public final void clearTranscriptionFormatting() {
            this.binding.phraseTranscription.clearFormatting();
        }

        public final void setPronunciationCardSoundsEnabled(boolean value) {
            this.binding.pronunciationPlayer.setEnabled(value);
            this.binding.phraseText.setEnabled(value);
        }
    }
}
