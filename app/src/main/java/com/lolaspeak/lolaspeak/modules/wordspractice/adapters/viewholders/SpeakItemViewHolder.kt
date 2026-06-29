package com.lolaspeak.lolaspeak.modules.wordspractice.adapters.viewholders;

import android.graphics.drawable.Drawable;
import android.media.AudioAttributes;
import android.media.MediaPlayer;
import android.view.MotionEvent;
import android.view.View;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.TextView;
import com.lolaspeak.lolaspeak.R;
import com.lolaspeak.lolaspeak.components.NativeSpeakerPlayer;
import com.lolaspeak.lolaspeak.databinding.WordsSpeakPracticeItemBinding;
import com.lolaspeak.lolaspeak.extensions.TextViewExtKt;
import com.lolaspeak.lolaspeak.extensions.ViewExtKt;
import com.lolaspeak.lolaspeak.modules.wordspractice.adapters.WordsPracticeItemsAdapter;
import com.lolaspeak.lolaspeak.modules.wordspractice.model.WordsPracticeItem;
import com.lolaspeak.lolaspeak.modules.wordspractice.model.WordsPracticeItemKind;
import com.lolaspeak.lolaspeak.modules.wordspractice.model.WordsPracticeItemResult;
import com.lolaspeak.lolaspeak.networking.model.practice.WordIndex;
import com.lolaspeak.lolaspeak.networking.model.words.practice.WordsPracticeItemData;
import java.io.IOException;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* compiled from: SpeakItemViewHolder.kt */
@Metadata(d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\b\u0007\u0018\u00002\u00020\u0001:\u0001@B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001eH\u0016J\b\u0010\u001f\u001a\u00020\u001cH\u0002J\b\u0010 \u001a\u00020\u001cH\u0002J\u0012\u0010!\u001a\u00020\u001c2\b\b\u0002\u0010\"\u001a\u00020\tH\u0002J\b\u0010#\u001a\u00020\u001cH\u0002J$\u0010$\u001a\u00020\u001c2\u0006\u0010%\u001a\u00020\u000e2\u0006\u0010&\u001a\u00020\u000e2\f\u0010'\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011J\u000e\u0010(\u001a\u00020\u001c2\u0006\u0010)\u001a\u00020\u000eJ\u0006\u0010*\u001a\u00020\u001cJ\u000e\u0010+\u001a\u00020\u001c2\u0006\u0010,\u001a\u00020\u000eJ\u0006\u0010-\u001a\u00020\u001cJ\u000e\u0010.\u001a\u00020\u001c2\u0006\u0010/\u001a\u00020\tJ\u000e\u00100\u001a\u00020\u001c2\u0006\u0010/\u001a\u000201J\u0006\u00102\u001a\u00020\u001cJ\b\u00103\u001a\u000204H\u0016J\b\u00105\u001a\u00020\u001cH\u0002J\b\u00106\u001a\u00020\u001cH\u0002J\b\u00107\u001a\u00020\u001cH\u0016J\b\u00108\u001a\u00020\u001cH\u0016J\b\u00109\u001a\u00020\u001cH\u0002J\b\u0010:\u001a\u00020\u001cH\u0002J\b\u0010;\u001a\u00020\u001cH\u0002J\b\u0010<\u001a\u00020\u001cH\u0002J\u0018\u0010=\u001a\u00020\u001c2\u0006\u0010>\u001a\u00020\t2\u0006\u0010?\u001a\u00020\tH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0018\u001a\u0004\u0018\u00010\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0019\u001a\u00020\t8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u001a¨\u0006A"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/wordspractice/adapters/viewholders/SpeakItemViewHolder;", "Lcom/lolaspeak/lolaspeak/modules/wordspractice/adapters/WordsPracticeItemsAdapter$WordsPracticeItemsViewHolder;", "binding", "Lcom/lolaspeak/lolaspeak/databinding/WordsSpeakPracticeItemBinding;", "parentAdapter", "Lcom/lolaspeak/lolaspeak/modules/wordspractice/adapters/WordsPracticeItemsAdapter;", "<init>", "(Lcom/lolaspeak/lolaspeak/databinding/WordsSpeakPracticeItemBinding;Lcom/lolaspeak/lolaspeak/modules/wordspractice/adapters/WordsPracticeItemsAdapter;)V", "speechAnimationActive", "", "micAnimationAmplitude", "currentState", "Lcom/lolaspeak/lolaspeak/modules/wordspractice/adapters/viewholders/SpeakItemViewHolder$State;", "recordedAudioPath", "", "recognizedText", "recognizedIndices", "", "Lcom/lolaspeak/lolaspeak/networking/model/practice/WordIndex;", "userMediaPlayer", "Landroid/media/MediaPlayer;", "isUserAudioPlaying", "yellowButtonBackground", "Landroid/graphics/drawable/Drawable;", "gradientButtonBackground", "isCorrect", "()Z", "bind", "", "item", "Lcom/lolaspeak/lolaspeak/modules/wordspractice/model/WordsPracticeItem;", "applyInitialState", "applyRecognitionState", "applyProcessingState", "userInvoked", "applyReadyState", "onRecognitionResult", "textSource", "hypothesis", "indices", "onRecordingFinished", "filepath", "onFinalResult", "onExtraRecognitionComplete", "text", "onRecognitionError", "onUserIsSpeaking", "value", "onUserSpeechAmplitude", "", "showProcessingState", "check", "Lcom/lolaspeak/lolaspeak/modules/wordspractice/model/WordsPracticeItemResult;", "showTranslation", "hideTranslation", "releaseResources", "stopAudio", "stopNativeAudio", "toggleUserAudio", "playUserAudio", "stopUserAudio", "setUserAudioButtonState", "visible", "isPlaying", "State", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class SpeakItemViewHolder extends WordsPracticeItemsAdapter.WordsPracticeItemsViewHolder {
    private final WordsSpeakPracticeItemBinding binding;
    private State currentState;
    private Drawable gradientButtonBackground;
    private boolean isUserAudioPlaying;
    private boolean micAnimationAmplitude;
    private final WordsPracticeItemsAdapter parentAdapter;
    private List<WordIndex> recognizedIndices;
    private String recognizedText;
    private String recordedAudioPath;
    private boolean speechAnimationActive;
    private MediaPlayer userMediaPlayer;
    private Drawable yellowButtonBackground;

    /* compiled from: SpeakItemViewHolder.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[State.values().length];
            try {
                iArr[State.INITIAL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[State.RECOGNITION.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[State.PROCESSING.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[State.READY.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public SpeakItemViewHolder(final com.lolaspeak.lolaspeak.databinding.WordsSpeakPracticeItemBinding r9, com.lolaspeak.lolaspeak.modules.wordspractice.adapters.WordsPracticeItemsAdapter r10) {
        /*
            r8 = this;
            java.lang.String r0 = "binding"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            java.lang.String r0 = "parentAdapter"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
            androidx.constraintlayout.widget.ConstraintLayout r0 = r9.getRoot()
            java.lang.String r1 = "getRoot(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r1)
            android.view.View r0 = (android.view.View) r0
            r8.<init>(r0)
            r8.binding = r9
            r8.parentAdapter = r10
            com.lolaspeak.lolaspeak.modules.wordspractice.adapters.viewholders.SpeakItemViewHolder$State r10 = com.lolaspeak.lolaspeak.modules.wordspractice.adapters.viewholders.SpeakItemViewHolder.State.INITIAL
            r8.currentState = r10
            java.lang.String r10 = ""
            r8.recordedAudioPath = r10
            r8.recognizedText = r10
            java.util.List r10 = kotlin.collections.CollectionsKt.emptyList()
            r8.recognizedIndices = r10
            android.widget.ImageButton r10 = r9.recordButton
            com.lolaspeak.lolaspeak.modules.wordspractice.adapters.viewholders.SpeakItemViewHolder$$ExternalSyntheticLambda0 r0 = new com.lolaspeak.lolaspeak.modules.wordspractice.adapters.viewholders.SpeakItemViewHolder$$ExternalSyntheticLambda0
            r0.<init>()
            r10.setOnClickListener(r0)
            android.widget.ImageButton r10 = r9.recordButton
            com.lolaspeak.lolaspeak.modules.wordspractice.adapters.viewholders.SpeakItemViewHolder$1$2 r0 = new com.lolaspeak.lolaspeak.modules.wordspractice.adapters.viewholders.SpeakItemViewHolder$1$2
            r0.<init>()
            android.view.View$OnTouchListener r0 = (android.view.View.OnTouchListener) r0
            r10.setOnTouchListener(r0)
            com.airbnb.lottie.LottieAnimationView r10 = r9.micAnimation
            java.lang.String r0 = "DancingDots_Black.json"
            r10.setAnimation(r0)
            com.airbnb.lottie.LottieAnimationView r10 = r9.micAnimation
            r0 = 1
            r10.setRepeatMode(r0)
            com.airbnb.lottie.LottieAnimationView r10 = r9.micAnimation
            r0 = -1
            r10.setRepeatCount(r0)
            com.airbnb.lottie.LottieAnimationView r10 = r9.micAnimation
            com.lolaspeak.lolaspeak.modules.wordspractice.adapters.viewholders.SpeakItemViewHolder$1$3 r0 = new com.lolaspeak.lolaspeak.modules.wordspractice.adapters.viewholders.SpeakItemViewHolder$1$3
            r0.<init>()
            android.animation.Animator$AnimatorListener r0 = (android.animation.Animator.AnimatorListener) r0
            r10.addAnimatorListener(r0)
            android.widget.ImageButton r10 = r9.userAudioButton
            com.lolaspeak.lolaspeak.modules.wordspractice.adapters.viewholders.SpeakItemViewHolder$$ExternalSyntheticLambda1 r0 = new com.lolaspeak.lolaspeak.modules.wordspractice.adapters.viewholders.SpeakItemViewHolder$$ExternalSyntheticLambda1
            r0.<init>()
            r10.setOnClickListener(r0)
            android.widget.ImageButton r10 = r9.translateButton
            com.lolaspeak.lolaspeak.modules.wordspractice.adapters.viewholders.SpeakItemViewHolder$$ExternalSyntheticLambda2 r0 = new com.lolaspeak.lolaspeak.modules.wordspractice.adapters.viewholders.SpeakItemViewHolder$$ExternalSyntheticLambda2
            r0.<init>()
            r10.setOnTouchListener(r0)
            android.view.View r10 = r8.itemView
            android.content.Context r10 = r10.getContext()
            r0 = 1065353216(0x3f800000, float:1.0)
            if (r10 == 0) goto Lbf
            android.widget.Button r10 = r9.cantSpeakButton
            com.lolaspeak.lolaspeak.helpers.BackgroundFactory r1 = com.lolaspeak.lolaspeak.helpers.BackgroundFactory.INSTANCE
            android.view.View r2 = r8.itemView
            android.content.Context r2 = r2.getContext()
            java.lang.String r7 = "getContext(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r7)
            r5 = 6
            r6 = 0
            r3 = 0
            r4 = 0
            android.graphics.drawable.Drawable r1 = com.lolaspeak.lolaspeak.helpers.BackgroundFactory.secondaryButton$default(r1, r2, r3, r4, r5, r6)
            r10.setBackground(r1)
            com.lolaspeak.lolaspeak.helpers.BackgroundFactory r10 = com.lolaspeak.lolaspeak.helpers.BackgroundFactory.INSTANCE
            android.view.View r1 = r8.itemView
            android.content.Context r1 = r1.getContext()
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r7)
            r2 = 1073741824(0x40000000, float:2.0)
            r3 = 1108344832(0x42100000, float:36.0)
            android.graphics.drawable.Drawable r10 = r10.primaryButton(r1, r3, r2)
            r8.yellowButtonBackground = r10
            com.lolaspeak.lolaspeak.helpers.BackgroundFactory r10 = com.lolaspeak.lolaspeak.helpers.BackgroundFactory.INSTANCE
            android.view.View r1 = r8.itemView
            android.content.Context r1 = r1.getContext()
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r7)
            android.graphics.drawable.Drawable r10 = r10.gradientButton(r1, r3, r0)
            r8.gradientButtonBackground = r10
        Lbf:
            android.widget.Button r10 = r9.cantSpeakButton
            com.lolaspeak.lolaspeak.modules.wordspractice.adapters.viewholders.SpeakItemViewHolder$$ExternalSyntheticLambda3 r1 = new com.lolaspeak.lolaspeak.modules.wordspractice.adapters.viewholders.SpeakItemViewHolder$$ExternalSyntheticLambda3
            r1.<init>()
            r10.setOnClickListener(r1)
            com.lolaspeak.lolaspeak.components.NativeSpeakerPlayer r8 = r9.nativeSpeakerPlayer
            int r10 = com.lolaspeak.lolaspeak.R.drawable.ic_sound_glassy
            int r1 = com.lolaspeak.lolaspeak.R.drawable.ic_stop_glassy
            r8.setNormalPlaybackButtonIcons(r10, r1, r0)
            com.lolaspeak.lolaspeak.components.NativeSpeakerPlayer r8 = r9.nativeSpeakerPlayer
            int r9 = com.lolaspeak.lolaspeak.R.drawable.ic_snail_glassy
            int r10 = com.lolaspeak.lolaspeak.R.drawable.ic_stop_glassy
            r8.setSlowPlaybackButtonIcons(r9, r10, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lolaspeak.lolaspeak.modules.wordspractice.adapters.viewholders.SpeakItemViewHolder.<init>(com.lolaspeak.lolaspeak.databinding.WordsSpeakPracticeItemBinding, com.lolaspeak.lolaspeak.modules.wordspractice.adapters.WordsPracticeItemsAdapter):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean isCorrect() {
        WordsPracticeItem item;
        WordsPracticeItemData data;
        String sentence;
        WordsPracticeItem item2;
        WordsPracticeItemData data2;
        WordsPracticeItem item3 = getItem();
        String str = "";
        if ((item3 != null ? item3.getKind() : null) != WordsPracticeItemKind.TRANSLATE_SPEAK ? !((item = getItem()) == null || (data = item.getData()) == null || (sentence = data.getSentence()) == null) : !((item2 = getItem()) == null || (data2 = item2.getData()) == null || (sentence = data2.getWord()) == null)) {
            str = sentence;
        }
        return this.recognizedIndices.size() == StringsKt.split$default((CharSequence) StringsKt.trim((CharSequence) str).toString(), new String[]{" "}, false, 0, 6, (Object) null).toArray(new String[0]).length;
    }

    static final void lambda$0$0(SpeakItemViewHolder speakItemViewHolder, View view) {
        int i = WhenMappings.$EnumSwitchMapping$0[speakItemViewHolder.currentState.ordinal()];
        if (i == 1) {
            speakItemViewHolder.applyRecognitionState();
            speakItemViewHolder.parentAdapter.getOnRecognitionStart().invoke();
            return;
        }
        if (i == 2) {
            applyProcessingState$default(speakItemViewHolder, false, 1, null);
            speakItemViewHolder.parentAdapter.getOnRecognitionStop().invoke();
        } else if (i != 3) {
            if (i != 4) {
                throw new NoWhenBranchMatchedException();
            }
            if (speakItemViewHolder.isCorrect()) {
                return;
            }
            speakItemViewHolder.applyRecognitionState();
            speakItemViewHolder.parentAdapter.getOnRecognitionStart().invoke();
        }
    }

    static final boolean lambda$0$2(WordsSpeakPracticeItemBinding wordsSpeakPracticeItemBinding, SpeakItemViewHolder speakItemViewHolder, View view, MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            ImageButton translateButton = wordsSpeakPracticeItemBinding.translateButton;
            Intrinsics.checkNotNullExpressionValue(translateButton, "translateButton");
            ViewExtKt.performHapticFeedback(translateButton);
            speakItemViewHolder.showTranslation();
        } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
            ImageButton translateButton2 = wordsSpeakPracticeItemBinding.translateButton;
            Intrinsics.checkNotNullExpressionValue(translateButton2, "translateButton");
            ViewExtKt.performHapticFeedback(translateButton2);
            speakItemViewHolder.hideTranslation();
        }
        return view.onTouchEvent(motionEvent);
    }

    static final void lambda$0$3(WordsSpeakPracticeItemBinding wordsSpeakPracticeItemBinding, SpeakItemViewHolder speakItemViewHolder, View view) {
        Button cantSpeakButton = wordsSpeakPracticeItemBinding.cantSpeakButton;
        Intrinsics.checkNotNullExpressionValue(cantSpeakButton, "cantSpeakButton");
        ViewExtKt.performHapticFeedback(cantSpeakButton);
        speakItemViewHolder.parentAdapter.getOnCantSpeak().invoke();
    }

    @Override // com.lolaspeak.lolaspeak.modules.wordspractice.adapters.WordsPracticeItemsAdapter.WordsPracticeItemsViewHolder
    public void bind(WordsPracticeItem item) {
        Intrinsics.checkNotNullParameter(item, "item");
        setItem(item);
        this.recordedAudioPath = "";
        this.recognizedText = "";
        WordsSpeakPracticeItemBinding wordsSpeakPracticeItemBinding = this.binding;
        String task = item.getData().getTask();
        if (task == null || task.length() == 0) {
            wordsSpeakPracticeItemBinding.taskDescriptionTextView.setText(item.getKind().getDescriptionRes());
        } else {
            wordsSpeakPracticeItemBinding.taskDescriptionTextView.setText(item.getData().getTask());
        }
        String audio = item.getData().getAudio();
        if (audio != null) {
            wordsSpeakPracticeItemBinding.nativeSpeakerPlayer.setAudioUrl(audio);
        }
        wordsSpeakPracticeItemBinding.nativeSpeakerPlayer.setOnPlayerStateChanged(new Function1() { // from class: com.lolaspeak.lolaspeak.modules.wordspractice.adapters.viewholders.SpeakItemViewHolder$$ExternalSyntheticLambda7
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit bind$lambda$0$1;
                bind$lambda$0$1 = SpeakItemViewHolder.bind$lambda$0$1(SpeakItemViewHolder.this, (NativeSpeakerPlayer.PlayerState) obj);
                return bind$lambda$0$1;
            }
        });
        if (item.getKind() == WordsPracticeItemKind.READ_SPEAK) {
            wordsSpeakPracticeItemBinding.nativeSpeakerPlayer.setVisibility(0);
            wordsSpeakPracticeItemBinding.answerTextView.setVisibility(0);
            wordsSpeakPracticeItemBinding.wordTextView.setVisibility(8);
            wordsSpeakPracticeItemBinding.wordBottomLine.setVisibility(8);
            wordsSpeakPracticeItemBinding.answerTextView.setText(item.getData().getSentence());
            wordsSpeakPracticeItemBinding.answerTextView.setTextAlignment(2);
            wordsSpeakPracticeItemBinding.translationTextView.setText(item.getData().getTranslation());
        } else {
            wordsSpeakPracticeItemBinding.nativeSpeakerPlayer.setVisibility(4);
            wordsSpeakPracticeItemBinding.answerTextView.setVisibility(8);
            wordsSpeakPracticeItemBinding.wordTextView.setVisibility(0);
            wordsSpeakPracticeItemBinding.wordBottomLine.setVisibility(0);
            wordsSpeakPracticeItemBinding.wordTextView.setText(item.getData().getTranslation());
            wordsSpeakPracticeItemBinding.answerTextView.setText("");
            wordsSpeakPracticeItemBinding.answerTextView.setTextAlignment(4);
            wordsSpeakPracticeItemBinding.translationTextView.setText("");
        }
        if (item.getTranslationsEnabled()) {
            wordsSpeakPracticeItemBinding.translateButton.setVisibility(0);
        }
        wordsSpeakPracticeItemBinding.translationTextView.setVisibility(8);
        wordsSpeakPracticeItemBinding.recordButton.setBackground(this.yellowButtonBackground);
        applyInitialState();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit bind$lambda$0$1(SpeakItemViewHolder speakItemViewHolder, NativeSpeakerPlayer.PlayerState state) {
        Intrinsics.checkNotNullParameter(state, "state");
        if (state == NativeSpeakerPlayer.PlayerState.PLAYING_NORMALLY || state == NativeSpeakerPlayer.PlayerState.PLAYING_SLOWLY) {
            speakItemViewHolder.stopUserAudio();
        }
        return Unit.INSTANCE;
    }

    private final void applyInitialState() {
        if (this.currentState == State.INITIAL) {
            return;
        }
        this.currentState = State.INITIAL;
        this.recordedAudioPath = "";
        this.recognizedText = "";
        WordsSpeakPracticeItemBinding wordsSpeakPracticeItemBinding = this.binding;
        ImageButton recordButton = wordsSpeakPracticeItemBinding.recordButton;
        Intrinsics.checkNotNullExpressionValue(recordButton, "recordButton");
        ViewExtKt.performHapticFeedback(recordButton);
        wordsSpeakPracticeItemBinding.scalingAmplitudeCirclesView.setVisibility(0);
        wordsSpeakPracticeItemBinding.scalingAmplitudeCirclesView.stopAnimation();
        wordsSpeakPracticeItemBinding.micAnimation.pauseAnimation();
        wordsSpeakPracticeItemBinding.micAnimation.setProgress(0.0f);
        wordsSpeakPracticeItemBinding.micAnimation.setVisibility(4);
        wordsSpeakPracticeItemBinding.recordButtonProgress.setVisibility(8);
        wordsSpeakPracticeItemBinding.recordButton.setVisibility(0);
        wordsSpeakPracticeItemBinding.recordButton.setImageResource(R.drawable.ic_mic);
        wordsSpeakPracticeItemBinding.recordButton.setBackground(this.yellowButtonBackground);
        wordsSpeakPracticeItemBinding.tapToSpeakText.setVisibility(0);
        TextView answerTextView = wordsSpeakPracticeItemBinding.answerTextView;
        Intrinsics.checkNotNullExpressionValue(answerTextView, "answerTextView");
        TextViewExtKt.clearFormatting(answerTextView, R.color.text_label01);
        wordsSpeakPracticeItemBinding.resultTextView.setVisibility(8);
        wordsSpeakPracticeItemBinding.nativeSpeakerPlayer.setEnabled(true);
        stopAudio();
        setUserAudioButtonState(false, false);
        wordsSpeakPracticeItemBinding.cantSpeakButton.setVisibility(0);
        WordsPracticeItem item = getItem();
        if ((item != null ? item.getKind() : null) == WordsPracticeItemKind.TRANSLATE_SPEAK) {
            wordsSpeakPracticeItemBinding.nativeSpeakerPlayer.setVisibility(4);
            wordsSpeakPracticeItemBinding.answerTextView.setVisibility(8);
        }
        WordsPracticeItem item2 = getItem();
        if (item2 == null || !item2.getTranslationsEnabled()) {
            return;
        }
        wordsSpeakPracticeItemBinding.translateButton.setVisibility(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void applyRecognitionState() {
        if (this.currentState == State.RECOGNITION) {
            return;
        }
        this.currentState = State.RECOGNITION;
        WordsSpeakPracticeItemBinding wordsSpeakPracticeItemBinding = this.binding;
        ImageButton recordButton = wordsSpeakPracticeItemBinding.recordButton;
        Intrinsics.checkNotNullExpressionValue(recordButton, "recordButton");
        ViewExtKt.performHapticFeedback(recordButton);
        wordsSpeakPracticeItemBinding.scalingAmplitudeCirclesView.setVisibility(0);
        wordsSpeakPracticeItemBinding.scalingAmplitudeCirclesView.startAnimation();
        wordsSpeakPracticeItemBinding.micAnimation.playAnimation();
        wordsSpeakPracticeItemBinding.micAnimation.setVisibility(0);
        wordsSpeakPracticeItemBinding.recordButtonProgress.setVisibility(8);
        wordsSpeakPracticeItemBinding.recordButton.setVisibility(0);
        wordsSpeakPracticeItemBinding.recordButton.setImageResource(R.color.transparent);
        wordsSpeakPracticeItemBinding.recordButton.setBackground(this.gradientButtonBackground);
        wordsSpeakPracticeItemBinding.tapToSpeakText.setVisibility(8);
        TextView answerTextView = wordsSpeakPracticeItemBinding.answerTextView;
        Intrinsics.checkNotNullExpressionValue(answerTextView, "answerTextView");
        TextViewExtKt.clearFormatting(answerTextView, R.color.text_label04);
        wordsSpeakPracticeItemBinding.nativeSpeakerPlayer.setEnabled(false);
        wordsSpeakPracticeItemBinding.translateButton.setVisibility(8);
        stopAudio();
        setUserAudioButtonState(false, false);
        wordsSpeakPracticeItemBinding.cantSpeakButton.setVisibility(8);
        WordsPracticeItem item = getItem();
        if ((item != null ? item.getKind() : null) == WordsPracticeItemKind.TRANSLATE_SPEAK) {
            wordsSpeakPracticeItemBinding.nativeSpeakerPlayer.setVisibility(4);
            wordsSpeakPracticeItemBinding.answerTextView.setVisibility(8);
        }
    }

    static /* synthetic */ void applyProcessingState$default(SpeakItemViewHolder speakItemViewHolder, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = true;
        }
        speakItemViewHolder.applyProcessingState(z);
    }

    private final void applyProcessingState(boolean userInvoked) {
        if (this.currentState == State.PROCESSING) {
            return;
        }
        this.currentState = State.PROCESSING;
        WordsSpeakPracticeItemBinding wordsSpeakPracticeItemBinding = this.binding;
        if (userInvoked) {
            ImageButton recordButton = wordsSpeakPracticeItemBinding.recordButton;
            Intrinsics.checkNotNullExpressionValue(recordButton, "recordButton");
            ViewExtKt.performHapticFeedback(recordButton);
        }
        wordsSpeakPracticeItemBinding.scalingAmplitudeCirclesView.setVisibility(0);
        wordsSpeakPracticeItemBinding.scalingAmplitudeCirclesView.stopAnimation();
        wordsSpeakPracticeItemBinding.micAnimation.pauseAnimation();
        wordsSpeakPracticeItemBinding.micAnimation.setProgress(0.0f);
        wordsSpeakPracticeItemBinding.micAnimation.setVisibility(4);
        wordsSpeakPracticeItemBinding.recordButtonProgress.setVisibility(0);
        wordsSpeakPracticeItemBinding.recordButton.setVisibility(0);
        wordsSpeakPracticeItemBinding.recordButton.setImageResource(R.color.transparent);
        wordsSpeakPracticeItemBinding.recordButton.setBackground(this.gradientButtonBackground);
        wordsSpeakPracticeItemBinding.tapToSpeakText.setVisibility(8);
        wordsSpeakPracticeItemBinding.nativeSpeakerPlayer.setEnabled(false);
        wordsSpeakPracticeItemBinding.translateButton.setVisibility(8);
        setUserAudioButtonState(false, false);
        wordsSpeakPracticeItemBinding.cantSpeakButton.setVisibility(8);
    }

    private final void applyReadyState() {
        if (this.currentState == State.READY) {
            return;
        }
        this.currentState = State.READY;
        WordsSpeakPracticeItemBinding wordsSpeakPracticeItemBinding = this.binding;
        ImageButton recordButton = wordsSpeakPracticeItemBinding.recordButton;
        Intrinsics.checkNotNullExpressionValue(recordButton, "recordButton");
        ViewExtKt.performHapticFeedback(recordButton);
        wordsSpeakPracticeItemBinding.scalingAmplitudeCirclesView.setVisibility(0);
        wordsSpeakPracticeItemBinding.scalingAmplitudeCirclesView.stopAnimation();
        wordsSpeakPracticeItemBinding.micAnimation.pauseAnimation();
        wordsSpeakPracticeItemBinding.micAnimation.setProgress(0.0f);
        wordsSpeakPracticeItemBinding.micAnimation.setVisibility(4);
        wordsSpeakPracticeItemBinding.recordButtonProgress.setVisibility(8);
        wordsSpeakPracticeItemBinding.recordButton.setVisibility(0);
        wordsSpeakPracticeItemBinding.recordButton.setImageResource(R.drawable.ic_arrow_undo_black);
        wordsSpeakPracticeItemBinding.recordButton.setBackground(this.gradientButtonBackground);
        wordsSpeakPracticeItemBinding.tapToSpeakText.setVisibility(8);
        wordsSpeakPracticeItemBinding.nativeSpeakerPlayer.setEnabled(true);
        setUserAudioButtonState(true, false);
        wordsSpeakPracticeItemBinding.cantSpeakButton.setVisibility(8);
        WordsPracticeItem item = getItem();
        if (item != null && item.getTranslationsEnabled()) {
            WordsPracticeItem item2 = getItem();
            if ((item2 != null ? item2.getKind() : null) == WordsPracticeItemKind.READ_SPEAK || !isCorrect()) {
                wordsSpeakPracticeItemBinding.translateButton.setVisibility(0);
                return;
            }
        }
        wordsSpeakPracticeItemBinding.translateButton.setVisibility(8);
    }

    public final void onRecognitionResult(String textSource, String hypothesis, List<WordIndex> indices) {
        Intrinsics.checkNotNullParameter(textSource, "textSource");
        Intrinsics.checkNotNullParameter(hypothesis, "hypothesis");
        Intrinsics.checkNotNullParameter(indices, "indices");
        this.recognizedText = hypothesis;
        this.recognizedIndices = indices;
        WordsPracticeItem item = getItem();
        if ((item != null ? item.getKind() : null) == WordsPracticeItemKind.READ_SPEAK && this.currentState == State.RECOGNITION) {
            TextView answerTextView = this.binding.answerTextView;
            Intrinsics.checkNotNullExpressionValue(answerTextView, "answerTextView");
            TextViewExtKt.setText(answerTextView, textSource, indices, R.color.text_label01);
        }
    }

    public final void onRecordingFinished(String filepath) {
        Intrinsics.checkNotNullParameter(filepath, "filepath");
        this.recordedAudioPath = filepath;
    }

    public final void onFinalResult() {
        WordsPracticeItemData data;
        String word;
        WordsPracticeItemData data2;
        String sentence;
        WordsPracticeItem item = getItem();
        String str = "";
        if ((item != null ? item.getKind() : null) == WordsPracticeItemKind.READ_SPEAK) {
            TextView answerTextView = this.binding.answerTextView;
            Intrinsics.checkNotNullExpressionValue(answerTextView, "answerTextView");
            WordsPracticeItem item2 = getItem();
            if (item2 != null && (data2 = item2.getData()) != null && (sentence = data2.getSentence()) != null) {
                str = sentence;
            }
            TextViewExtKt.setText(answerTextView, str, this.recognizedIndices, R.color.warnings_green);
            applyReadyState();
            this.parentAdapter.getOnCheck().invoke();
            return;
        }
        WordsPracticeItem item3 = getItem();
        if ((item3 != null ? item3.getKind() : null) == WordsPracticeItemKind.TRANSLATE_SPEAK) {
            if (this.recognizedText.length() > 0) {
                this.binding.nativeSpeakerPlayer.setVisibility(0);
                this.binding.answerTextView.setVisibility(0);
                TextView answerTextView2 = this.binding.answerTextView;
                Intrinsics.checkNotNullExpressionValue(answerTextView2, "answerTextView");
                WordsPracticeItem item4 = getItem();
                if (item4 != null && (data = item4.getData()) != null && (word = data.getWord()) != null) {
                    str = word;
                }
                TextViewExtKt.setText(answerTextView2, str, this.recognizedIndices, R.color.warnings_green);
                applyReadyState();
                this.parentAdapter.getOnCheck().invoke();
                return;
            }
            applyProcessingState$default(this, false, 1, null);
            this.parentAdapter.getOnExtraRecognitionNeeded().invoke(this.recordedAudioPath);
        }
    }

    public final void onExtraRecognitionComplete(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        this.recognizedText = text;
        this.binding.nativeSpeakerPlayer.setVisibility(0);
        this.binding.answerTextView.setVisibility(0);
        TextView answerTextView = this.binding.answerTextView;
        Intrinsics.checkNotNullExpressionValue(answerTextView, "answerTextView");
        TextViewExtKt.clearFormatting(answerTextView, R.color.warnings_red);
        this.binding.answerTextView.setText(this.recognizedText);
        applyReadyState();
        this.parentAdapter.getOnCheck().invoke();
    }

    public final void onRecognitionError() {
        applyInitialState();
    }

    public final void onUserIsSpeaking(boolean value) {
        this.speechAnimationActive = value;
        if (!value || this.micAnimationAmplitude) {
            return;
        }
        this.micAnimationAmplitude = true;
        this.binding.micAnimation.setAnimation("Amplitude_Black.json");
        this.binding.micAnimation.playAnimation();
    }

    public final void onUserSpeechAmplitude(int value) {
        this.binding.scalingAmplitudeCirclesView.setAmplitude(value);
    }

    public final void showProcessingState() {
        applyProcessingState(false);
    }

    @Override // com.lolaspeak.lolaspeak.modules.wordspractice.adapters.WordsPracticeItemsAdapter.WordsPracticeItemsViewHolder
    public WordsPracticeItemResult check() {
        WordsPracticeItemData data;
        int i = 0;
        if (this.itemView.getContext() != null) {
            WordsSpeakPracticeItemBinding wordsSpeakPracticeItemBinding = this.binding;
            if (isCorrect()) {
                wordsSpeakPracticeItemBinding.resultTextView.setVisibility(0);
                wordsSpeakPracticeItemBinding.recordButton.setVisibility(8);
                wordsSpeakPracticeItemBinding.recordButtonProgress.setVisibility(8);
                wordsSpeakPracticeItemBinding.translateButton.setVisibility(8);
                wordsSpeakPracticeItemBinding.micAnimation.setVisibility(4);
                wordsSpeakPracticeItemBinding.scalingAmplitudeCirclesView.setVisibility(4);
                setUserAudioButtonState(false, false);
            } else {
                wordsSpeakPracticeItemBinding.resultTextView.setVisibility(8);
            }
        }
        WordsPracticeItem item = getItem();
        int id = item != null ? item.getId() : 0;
        WordsPracticeItem item2 = getItem();
        if (item2 != null && (data = item2.getData()) != null) {
            i = data.getCorrectId();
        }
        return new WordsPracticeItemResult(id, i, isCorrect());
    }

    private final void showTranslation() {
        WordsPracticeItemData data;
        WordsPracticeItem item = getItem();
        String str = null;
        if ((item != null ? item.getKind() : null) == WordsPracticeItemKind.READ_SPEAK) {
            this.binding.answerTextView.setVisibility(8);
            this.binding.translationTextView.setVisibility(0);
            return;
        }
        TextView textView = this.binding.wordTextView;
        WordsPracticeItem item2 = getItem();
        if (item2 != null && (data = item2.getData()) != null) {
            str = data.getWord();
        }
        textView.setText(str);
    }

    private final void hideTranslation() {
        WordsPracticeItemData data;
        WordsPracticeItem item = getItem();
        String str = null;
        if ((item != null ? item.getKind() : null) == WordsPracticeItemKind.READ_SPEAK) {
            this.binding.answerTextView.setVisibility(0);
            this.binding.translationTextView.setVisibility(8);
            return;
        }
        TextView textView = this.binding.wordTextView;
        WordsPracticeItem item2 = getItem();
        if (item2 != null && (data = item2.getData()) != null) {
            str = data.getTranslation();
        }
        textView.setText(str);
    }

    @Override // com.lolaspeak.lolaspeak.modules.wordspractice.adapters.WordsPracticeItemsAdapter.WordsPracticeItemsViewHolder
    public void releaseResources() {
        this.binding.nativeSpeakerPlayer.releaseResources();
    }

    @Override // com.lolaspeak.lolaspeak.modules.wordspractice.adapters.WordsPracticeItemsAdapter.WordsPracticeItemsViewHolder
    public void stopAudio() {
        stopNativeAudio();
        stopUserAudio();
    }

    private final void stopNativeAudio() {
        this.binding.nativeSpeakerPlayer.stop();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void toggleUserAudio() {
        if (this.isUserAudioPlaying) {
            stopUserAudio();
        } else {
            stopNativeAudio();
            playUserAudio();
        }
    }

    private final void playUserAudio() {
        if (this.recordedAudioPath.length() > 0) {
            this.isUserAudioPlaying = true;
            setUserAudioButtonState(true, true);
            MediaPlayer mediaPlayer = new MediaPlayer();
            this.userMediaPlayer = mediaPlayer;
            Intrinsics.checkNotNull(mediaPlayer);
            mediaPlayer.setOnCompletionListener(new MediaPlayer.OnCompletionListener() { // from class: com.lolaspeak.lolaspeak.modules.wordspractice.adapters.viewholders.SpeakItemViewHolder$$ExternalSyntheticLambda4
                @Override // android.media.MediaPlayer.OnCompletionListener
                public final void onCompletion(MediaPlayer mediaPlayer2) {
                    SpeakItemViewHolder.playUserAudio$lambda$0(SpeakItemViewHolder.this, mediaPlayer2);
                }
            });
            MediaPlayer mediaPlayer2 = this.userMediaPlayer;
            Intrinsics.checkNotNull(mediaPlayer2);
            mediaPlayer2.setOnErrorListener(new MediaPlayer.OnErrorListener() { // from class: com.lolaspeak.lolaspeak.modules.wordspractice.adapters.viewholders.SpeakItemViewHolder$$ExternalSyntheticLambda5
                @Override // android.media.MediaPlayer.OnErrorListener
                public final boolean onError(MediaPlayer mediaPlayer3, int i, int i2) {
                    boolean playUserAudio$lambda$1;
                    playUserAudio$lambda$1 = SpeakItemViewHolder.playUserAudio$lambda$1(SpeakItemViewHolder.this, mediaPlayer3, i, i2);
                    return playUserAudio$lambda$1;
                }
            });
            MediaPlayer mediaPlayer3 = this.userMediaPlayer;
            Intrinsics.checkNotNull(mediaPlayer3);
            mediaPlayer3.setAudioAttributes(new AudioAttributes.Builder().setContentType(2).setUsage(1).build());
            try {
                MediaPlayer mediaPlayer4 = this.userMediaPlayer;
                Intrinsics.checkNotNull(mediaPlayer4);
                mediaPlayer4.setDataSource(this.recordedAudioPath);
                MediaPlayer mediaPlayer5 = this.userMediaPlayer;
                Intrinsics.checkNotNull(mediaPlayer5);
                mediaPlayer5.setOnPreparedListener(new MediaPlayer.OnPreparedListener() { // from class: com.lolaspeak.lolaspeak.modules.wordspractice.adapters.viewholders.SpeakItemViewHolder$$ExternalSyntheticLambda6
                    @Override // android.media.MediaPlayer.OnPreparedListener
                    public final void onPrepared(MediaPlayer mediaPlayer6) {
                        mediaPlayer6.start();
                    }
                });
                MediaPlayer mediaPlayer6 = this.userMediaPlayer;
                Intrinsics.checkNotNull(mediaPlayer6);
                mediaPlayer6.prepareAsync();
            } catch (IOException unused) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void playUserAudio$lambda$0(SpeakItemViewHolder speakItemViewHolder, MediaPlayer mediaPlayer) {
        speakItemViewHolder.isUserAudioPlaying = false;
        speakItemViewHolder.setUserAudioButtonState(true, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean playUserAudio$lambda$1(SpeakItemViewHolder speakItemViewHolder, MediaPlayer mediaPlayer, int i, int i2) {
        speakItemViewHolder.isUserAudioPlaying = false;
        speakItemViewHolder.setUserAudioButtonState(true, false);
        return false;
    }

    private final void stopUserAudio() {
        MediaPlayer mediaPlayer;
        this.isUserAudioPlaying = false;
        setUserAudioButtonState(this.currentState == State.READY && !isCorrect(), false);
        try {
            MediaPlayer mediaPlayer2 = this.userMediaPlayer;
            if (mediaPlayer2 != null && mediaPlayer2.isPlaying() && (mediaPlayer = this.userMediaPlayer) != null) {
                mediaPlayer.stop();
            }
            MediaPlayer mediaPlayer3 = this.userMediaPlayer;
            if (mediaPlayer3 != null) {
                mediaPlayer3.reset();
            }
            MediaPlayer mediaPlayer4 = this.userMediaPlayer;
            if (mediaPlayer4 != null) {
                mediaPlayer4.release();
            }
            this.userMediaPlayer = null;
        } catch (Exception unused) {
            MediaPlayer mediaPlayer5 = this.userMediaPlayer;
            if (mediaPlayer5 != null) {
                mediaPlayer5.release();
            }
            this.userMediaPlayer = null;
        } catch (Throwable th) {
            MediaPlayer mediaPlayer6 = this.userMediaPlayer;
            if (mediaPlayer6 != null) {
                mediaPlayer6.release();
            }
            this.userMediaPlayer = null;
            throw th;
        }
    }

    private final void setUserAudioButtonState(boolean visible, boolean isPlaying) {
        int i;
        this.binding.userAudioButton.setVisibility(visible ? 0 : 8);
        ImageButton imageButton = this.binding.userAudioButton;
        if (isPlaying) {
            i = R.drawable.ic_stop_glassy;
        } else {
            i = R.drawable.ic_record_voice_over_glassy;
        }
        imageButton.setImageResource(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: SpeakItemViewHolder.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0082\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/wordspractice/adapters/viewholders/SpeakItemViewHolder$State;", "", "<init>", "(Ljava/lang/String;I)V", "INITIAL", "RECOGNITION", "PROCESSING", "READY", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
    static final class State {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ State[] $VALUES;
        public static final State INITIAL = new State("INITIAL", 0);
        public static final State RECOGNITION = new State("RECOGNITION", 1);
        public static final State PROCESSING = new State("PROCESSING", 2);
        public static final State READY = new State("READY", 3);

        private static final /* synthetic */ State[] $values() {
            return new State[]{INITIAL, RECOGNITION, PROCESSING, READY};
        }

        public static EnumEntries<State> getEntries() {
            return $ENTRIES;
        }

        public static State valueOf(String str) {
            return (State) Enum.valueOf(State.class, str);
        }

        public static State[] values() {
            return (State[]) $VALUES.clone();
        }

        private State(String str, int i) {
        }

        static {
            State[] $values = $values();
            $VALUES = $values;
            $ENTRIES = EnumEntriesKt.enumEntries($values);
        }
    }
}
