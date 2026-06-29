package com.lolaspeak.lolaspeak.modules.pronunciationdetails.activity;

import android.content.Intent;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.speech.tts.TextToSpeech;
import android.speech.tts.UtteranceProgressListener;
import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.activity.result.ActivityResult;
import androidx.activity.result.ActivityResultCallback;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.core.content.ContextCompat;
import androidx.core.view.ViewGroupKt;
import androidx.media3.common.C;
import androidx.media3.common.MediaItem;
import androidx.media3.common.MimeTypes;
import androidx.media3.common.Player;
import androidx.media3.exoplayer.ExoPlayer;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.CompositePageTransformer;
import androidx.viewpager2.widget.MarginPageTransformer;
import androidx.viewpager2.widget.ViewPager2;
import com.lolaspeak.lolaspeak.R;
import com.lolaspeak.lolaspeak.components.InnerNotificationBanner;
import com.lolaspeak.lolaspeak.components.LocalizedActivity;
import com.lolaspeak.lolaspeak.components.SegmentedProgressBar;
import com.lolaspeak.lolaspeak.components.SliderLayoutManager;
import com.lolaspeak.lolaspeak.databinding.ActivityPronunciationDetailsBinding;
import com.lolaspeak.lolaspeak.extensions.ContextExtKt;
import com.lolaspeak.lolaspeak.extensions.ViewExtKt;
import com.lolaspeak.lolaspeak.helpers.BackgroundFactory;
import com.lolaspeak.lolaspeak.helpers.UIHelper;
import com.lolaspeak.lolaspeak.modules.pronunciationdetails.PronunciationDetailsConfigurator;
import com.lolaspeak.lolaspeak.modules.pronunciationdetails.adapters.PronunciationSymbolsAdapter;
import com.lolaspeak.lolaspeak.modules.pronunciationdetails.adapters.PronunciationWordsAdapter;
import com.lolaspeak.lolaspeak.modules.pronunciationdetails.interactor.PronunciationDetailsInteractorInput;
import com.lolaspeak.lolaspeak.modules.pronunciationdetails.model.PronunciationDetailsItem;
import com.lolaspeak.lolaspeak.modules.pronunciationdetails.model.TranscriptionElementItem;
import com.lolaspeak.lolaspeak.modules.pronunciationdetails.router.PronunciationDetailsRouterInput;
import com.lolaspeak.lolaspeak.modules.words.model.WordsCollectionKind;
import com.lolaspeak.lolaspeak.networking.DownloadImageTask;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PronunciationDetailsActivity.kt */
@Metadata(d1 = {"\u0000\u0092\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0004\u0018\u0000 M2\u00020\u00012\u00020\u0002:\u0001MB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0012\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001dH\u0014J\u0016\u0010\u001e\u001a\u00020\u001b2\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bJ\b\u0010\u001f\u001a\u00020\u001bH\u0002J\b\u0010 \u001a\u00020\u001bH\u0002J\b\u0010!\u001a\u00020\u001bH\u0002J\u0016\u0010\"\u001a\b\u0018\u00010#R\u00020\f2\u0006\u0010$\u001a\u00020%H\u0002J\b\u0010&\u001a\u00020\u001bH\u0014J\b\u0010'\u001a\u00020\u001bH\u0016J\u0010\u0010(\u001a\u00020\u001b2\u0006\u0010)\u001a\u00020%H\u0016J\b\u0010*\u001a\u00020\u001bH\u0016J\u0010\u0010+\u001a\u00020\u001b2\u0006\u0010,\u001a\u00020%H\u0016J\u0010\u0010\u000f\u001a\u00020\u001b2\u0006\u0010-\u001a\u00020.H\u0016J\b\u0010/\u001a\u00020\u001bH\u0016J\u0010\u00100\u001a\u00020\u001b2\u0006\u00101\u001a\u00020.H\u0016J\u0016\u00102\u001a\u00020\u001b2\f\u00103\u001a\b\u0012\u0004\u0012\u00020504H\u0016J\u0018\u00106\u001a\u00020\u001b2\u0006\u00107\u001a\u00020%2\u0006\u00108\u001a\u00020%H\u0016J\u0016\u00109\u001a\u00020\u001b2\f\u0010:\u001a\b\u0012\u0004\u0012\u00020<0;H\u0016J\b\u0010=\u001a\u00020\u001bH\u0016J\b\u0010>\u001a\u00020\u001bH\u0016J\u0010\u0010?\u001a\u00020\u001b2\u0006\u0010@\u001a\u00020.H\u0016J\b\u0010A\u001a\u00020\u001bH\u0016J\u0018\u0010B\u001a\u00020\u001b2\u0006\u0010C\u001a\u00020.2\u0006\u0010D\u001a\u00020.H\u0016J\b\u0010E\u001a\u00020\u001bH\u0016J\u0010\u0010F\u001a\u00020\u001b2\u0006\u0010G\u001a\u00020%H\u0016J\u0010\u0010H\u001a\u00020\u001b2\u0006\u0010I\u001a\u00020JH\u0016J\b\u0010K\u001a\u00020\u001bH\u0016J\u0010\u0010L\u001a\u00020\u001b2\u0006\u0010-\u001a\u00020.H\u0016R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\u0016\u001a\u0010\u0012\f\u0012\n \u0019*\u0004\u0018\u00010\u00180\u00180\u0017X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006N"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/pronunciationdetails/activity/PronunciationDetailsActivity;", "Lcom/lolaspeak/lolaspeak/components/LocalizedActivity;", "Lcom/lolaspeak/lolaspeak/modules/pronunciationdetails/activity/PronunciationDetailsActivityInput;", "<init>", "()V", "interactor", "Lcom/lolaspeak/lolaspeak/modules/pronunciationdetails/interactor/PronunciationDetailsInteractorInput;", "router", "Lcom/lolaspeak/lolaspeak/modules/pronunciationdetails/router/PronunciationDetailsRouterInput;", "binding", "Lcom/lolaspeak/lolaspeak/databinding/ActivityPronunciationDetailsBinding;", "wordsAdapter", "Lcom/lolaspeak/lolaspeak/modules/pronunciationdetails/adapters/PronunciationWordsAdapter;", "symbolsAdapter", "Lcom/lolaspeak/lolaspeak/modules/pronunciationdetails/adapters/PronunciationSymbolsAdapter;", "textToSpeech", "Landroid/speech/tts/TextToSpeech;", "mainHandler", "Landroid/os/Handler;", "symbolAudioPlayer", "Landroidx/media3/exoplayer/ExoPlayer;", "symbolWatchCoverPlayer", "wordsCollectionSelectorLauncher", "Landroidx/activity/result/ActivityResultLauncher;", "Landroid/content/Intent;", "kotlin.jvm.PlatformType", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "configure", "configureView", "showPlayButton", "showStopButton", "getWordViewHolder", "Lcom/lolaspeak/lolaspeak/modules/pronunciationdetails/adapters/PronunciationWordsAdapter$ViewHolder;", "position", "", "onDestroy", "close", "displayScrollProgress", "progress", "displayNextWord", "displayWordByIndex", "index", "word", "", "stopTextToSpeech", "displayPhraseText", "phraseText", "displayWords", "words", "", "Lcom/lolaspeak/lolaspeak/modules/pronunciationdetails/model/PronunciationDetailsItem;", "displayPhraseTextSelectedWord", "startIndex", "endIndex", "displaySymbols", "symbols", "", "Lcom/lolaspeak/lolaspeak/modules/pronunciationdetails/model/TranscriptionElementItem;", "displaySymbolSoundButtonPlay", "displaySymbolSoundButtonStop", "displaySymbolAudioPlay", "audio", "displaySymbolAudioStop", "displaySymbolWatchButton", "imageCover", "videoCover", "hideSymbolWatchButton", "displaySymbolWatchVideo", "watchVideoId", "displayLoaderState", "visible", "", "displayWordsCollectionSelector", "displayWordAddedNotification", "Companion", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class PronunciationDetailsActivity extends LocalizedActivity implements PronunciationDetailsActivityInput {
    public static final String PHRASE_ID_EXTRA = "PHRASE_ID_EXTRA";
    public static final String PHRASE_TEXT_EXTRA = "PHRASE_TEXT_EXTRA";
    public static final String PRONUNCIATION_RESULTS_EXTRA = "PRONUNCIATION_RESULTS_EXTRA";
    public static final String SENSITIVITY_EXTRA = "SENSITIVITY_EXTRA";
    public static final String TRANSCRIPTION_ELEMENTS_EXTRA = "TRANSCRIPTION_ELEMENTS_EXTRA";
    public static final String TRANSCRIPTION_EXTRA = "TRANSCRIPTION_EXTRA";
    private ActivityPronunciationDetailsBinding binding;
    private PronunciationDetailsInteractorInput interactor;
    private Handler mainHandler = new Handler(Looper.getMainLooper());
    private PronunciationDetailsRouterInput router;
    private ExoPlayer symbolAudioPlayer;
    private ExoPlayer symbolWatchCoverPlayer;
    private PronunciationSymbolsAdapter symbolsAdapter;
    private TextToSpeech textToSpeech;
    private PronunciationWordsAdapter wordsAdapter;
    private final ActivityResultLauncher<Intent> wordsCollectionSelectorLauncher;

    public PronunciationDetailsActivity() {
        ActivityResultLauncher<Intent> registerForActivityResult = registerForActivityResult(new ActivityResultContracts.StartActivityForResult(), new ActivityResultCallback() { // from class: com.lolaspeak.lolaspeak.modules.pronunciationdetails.activity.PronunciationDetailsActivity$$ExternalSyntheticLambda5
            @Override // androidx.activity.result.ActivityResultCallback
            public final void onActivityResult(Object obj) {
                PronunciationDetailsActivity.wordsCollectionSelectorLauncher$lambda$0(PronunciationDetailsActivity.this, (ActivityResult) obj);
            }
        });
        Intrinsics.checkNotNullExpressionValue(registerForActivityResult, "registerForActivityResult(...)");
        this.wordsCollectionSelectorLauncher = registerForActivityResult;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void wordsCollectionSelectorLauncher$lambda$0(PronunciationDetailsActivity pronunciationDetailsActivity, ActivityResult activityResult) {
        if (activityResult.getResultCode() != -1 || activityResult.getData() == null) {
            return;
        }
        Intent data = activityResult.getData();
        Intrinsics.checkNotNull(data);
        int intExtra = data.getIntExtra("WORDS_USER_PACK_ID_EXTRA", 0);
        Intent data2 = activityResult.getData();
        Intrinsics.checkNotNull(data2);
        Serializable serializableExtra = data2.getSerializableExtra("WORDS_COLLECTION_KIND_EXTRA");
        PronunciationDetailsInteractorInput pronunciationDetailsInteractorInput = null;
        WordsCollectionKind wordsCollectionKind = serializableExtra instanceof WordsCollectionKind ? (WordsCollectionKind) serializableExtra : null;
        if (wordsCollectionKind != null) {
            PronunciationDetailsInteractorInput pronunciationDetailsInteractorInput2 = pronunciationDetailsActivity.interactor;
            if (pronunciationDetailsInteractorInput2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("interactor");
            } else {
                pronunciationDetailsInteractorInput = pronunciationDetailsInteractorInput2;
            }
            pronunciationDetailsInteractorInput.addToFavorites(wordsCollectionKind, intExtra);
        }
    }

    @Override // com.lolaspeak.lolaspeak.components.LocalizedActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ActivityPronunciationDetailsBinding inflate = ActivityPronunciationDetailsBinding.inflate(getLayoutInflater());
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        this.binding = inflate;
        PronunciationDetailsInteractorInput pronunciationDetailsInteractorInput = null;
        if (inflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            inflate = null;
        }
        setContentView(inflate.getRoot());
        PronunciationDetailsConfigurator.INSTANCE.configure(this);
        configureView();
        PronunciationDetailsInteractorInput pronunciationDetailsInteractorInput2 = this.interactor;
        if (pronunciationDetailsInteractorInput2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
        } else {
            pronunciationDetailsInteractorInput = pronunciationDetailsInteractorInput2;
        }
        pronunciationDetailsInteractorInput.initialize();
    }

    public final void configure(PronunciationDetailsInteractorInput interactor, PronunciationDetailsRouterInput router) {
        Intrinsics.checkNotNullParameter(interactor, "interactor");
        Intrinsics.checkNotNullParameter(router, "router");
        this.interactor = interactor;
        this.router = router;
    }

    private final void configureView() {
        PronunciationDetailsActivity pronunciationDetailsActivity = this;
        TextToSpeech textToSpeech = new TextToSpeech(pronunciationDetailsActivity, new TextToSpeech.OnInitListener() { // from class: com.lolaspeak.lolaspeak.modules.pronunciationdetails.activity.PronunciationDetailsActivity$$ExternalSyntheticLambda12
            @Override // android.speech.tts.TextToSpeech.OnInitListener
            public final void onInit(int i) {
                PronunciationDetailsActivity.configureView$lambda$0(PronunciationDetailsActivity.this, i);
            }
        });
        this.textToSpeech = textToSpeech;
        textToSpeech.setOnUtteranceProgressListener(new UtteranceProgressListener() { // from class: com.lolaspeak.lolaspeak.modules.pronunciationdetails.activity.PronunciationDetailsActivity$configureView$2
            @Override // android.speech.tts.UtteranceProgressListener
            public void onStart(String utteranceId) {
                PronunciationDetailsActivity.this.showStopButton();
            }

            @Override // android.speech.tts.UtteranceProgressListener
            public void onDone(String utteranceId) {
                PronunciationDetailsActivity.this.showPlayButton();
            }

            @Override // android.speech.tts.UtteranceProgressListener
            public void onError(String utteranceId) {
                PronunciationDetailsActivity.this.showPlayButton();
            }

            @Override // android.speech.tts.UtteranceProgressListener
            public void onStop(String utteranceId, boolean interrupted) {
                super.onStop(utteranceId, interrupted);
                PronunciationDetailsActivity.this.showPlayButton();
            }
        });
        final ActivityPronunciationDetailsBinding activityPronunciationDetailsBinding = this.binding;
        PronunciationSymbolsAdapter pronunciationSymbolsAdapter = null;
        if (activityPronunciationDetailsBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityPronunciationDetailsBinding = null;
        }
        Drawable segmentedProgressNormal$default = BackgroundFactory.segmentedProgressNormal$default(BackgroundFactory.INSTANCE, pronunciationDetailsActivity, 0.0f, 0.0f, 6, null);
        Drawable segmentedProgressCurrent$default = BackgroundFactory.segmentedProgressCurrent$default(BackgroundFactory.INSTANCE, pronunciationDetailsActivity, 0.0f, 0.0f, 6, null);
        ActivityPronunciationDetailsBinding activityPronunciationDetailsBinding2 = this.binding;
        if (activityPronunciationDetailsBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityPronunciationDetailsBinding2 = null;
        }
        activityPronunciationDetailsBinding2.segmentedProgressBar.setNormalBackground(segmentedProgressNormal$default);
        ActivityPronunciationDetailsBinding activityPronunciationDetailsBinding3 = this.binding;
        if (activityPronunciationDetailsBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityPronunciationDetailsBinding3 = null;
        }
        activityPronunciationDetailsBinding3.segmentedProgressBar.setCurrentBackground(segmentedProgressCurrent$default);
        ActivityPronunciationDetailsBinding activityPronunciationDetailsBinding4 = this.binding;
        if (activityPronunciationDetailsBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityPronunciationDetailsBinding4 = null;
        }
        activityPronunciationDetailsBinding4.segmentedProgressBar.setPassedBackground(segmentedProgressCurrent$default);
        activityPronunciationDetailsBinding.closeButton.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.pronunciationdetails.activity.PronunciationDetailsActivity$$ExternalSyntheticLambda15
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                PronunciationDetailsActivity.configureView$lambda$1$0(PronunciationDetailsActivity.this, view);
            }
        });
        activityPronunciationDetailsBinding.phraseTextView.setWordClickListener(new Function2() { // from class: com.lolaspeak.lolaspeak.modules.pronunciationdetails.activity.PronunciationDetailsActivity$$ExternalSyntheticLambda16
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                Unit configureView$lambda$1$1;
                configureView$lambda$1$1 = PronunciationDetailsActivity.configureView$lambda$1$1(PronunciationDetailsActivity.this, (String) obj, ((Integer) obj2).intValue());
                return configureView$lambda$1$1;
            }
        });
        View childAt = activityPronunciationDetailsBinding.wordsPager.getChildAt(0);
        Intrinsics.checkNotNull(childAt, "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView");
        ((RecyclerView) childAt).setOverScrollMode(2);
        CompositePageTransformer compositePageTransformer = new CompositePageTransformer();
        compositePageTransformer.addTransformer(new MarginPageTransformer((int) (16 * Resources.getSystem().getDisplayMetrics().density)));
        compositePageTransformer.addTransformer(new ViewPager2.PageTransformer() { // from class: com.lolaspeak.lolaspeak.modules.pronunciationdetails.activity.PronunciationDetailsActivity$$ExternalSyntheticLambda17
            @Override // androidx.viewpager2.widget.ViewPager2.PageTransformer
            public final void transformPage(View view, float f) {
                PronunciationDetailsActivity.configureView$lambda$1$2(view, f);
            }
        });
        activityPronunciationDetailsBinding.wordsPager.setPageTransformer(compositePageTransformer);
        activityPronunciationDetailsBinding.wordsPager.registerOnPageChangeCallback(new ViewPager2.OnPageChangeCallback() { // from class: com.lolaspeak.lolaspeak.modules.pronunciationdetails.activity.PronunciationDetailsActivity$configureView$3$4
            @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
            public void onPageSelected(int position) {
                PronunciationDetailsInteractorInput pronunciationDetailsInteractorInput;
                PronunciationDetailsInteractorInput pronunciationDetailsInteractorInput2;
                PronunciationDetailsInteractorInput pronunciationDetailsInteractorInput3;
                super.onPageSelected(position);
                pronunciationDetailsInteractorInput = PronunciationDetailsActivity.this.interactor;
                PronunciationDetailsInteractorInput pronunciationDetailsInteractorInput4 = null;
                if (pronunciationDetailsInteractorInput == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("interactor");
                    pronunciationDetailsInteractorInput = null;
                }
                pronunciationDetailsInteractorInput.stopSymbolAudio();
                pronunciationDetailsInteractorInput2 = PronunciationDetailsActivity.this.interactor;
                if (pronunciationDetailsInteractorInput2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("interactor");
                    pronunciationDetailsInteractorInput2 = null;
                }
                pronunciationDetailsInteractorInput2.stopCurrentWordSound();
                pronunciationDetailsInteractorInput3 = PronunciationDetailsActivity.this.interactor;
                if (pronunciationDetailsInteractorInput3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("interactor");
                } else {
                    pronunciationDetailsInteractorInput4 = pronunciationDetailsInteractorInput3;
                }
                pronunciationDetailsInteractorInput4.setCurrentWordIndex(position);
            }
        });
        activityPronunciationDetailsBinding.prevWordButton.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.pronunciationdetails.activity.PronunciationDetailsActivity$$ExternalSyntheticLambda18
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                PronunciationDetailsActivity.configureView$lambda$1$3(ActivityPronunciationDetailsBinding.this, view);
            }
        });
        activityPronunciationDetailsBinding.nextWordButton.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.pronunciationdetails.activity.PronunciationDetailsActivity$$ExternalSyntheticLambda19
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                PronunciationDetailsActivity.configureView$lambda$1$4(ActivityPronunciationDetailsBinding.this, view);
            }
        });
        int width = (ContextExtKt.getFullScreenSize(pronunciationDetailsActivity).getWidth() / 2) - UIHelper.dip2px(pronunciationDetailsActivity, 36.0f);
        activityPronunciationDetailsBinding.symbolsRecyclerView.setPadding(width, 0, width, 0);
        activityPronunciationDetailsBinding.symbolsRecyclerView.setLayoutManager(new SliderLayoutManager(pronunciationDetailsActivity, new Function1() { // from class: com.lolaspeak.lolaspeak.modules.pronunciationdetails.activity.PronunciationDetailsActivity$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit configureView$lambda$1$5;
                configureView$lambda$1$5 = PronunciationDetailsActivity.configureView$lambda$1$5(ActivityPronunciationDetailsBinding.this, this, ((Integer) obj).intValue());
                return configureView$lambda$1$5;
            }
        }));
        this.symbolsAdapter = new PronunciationSymbolsAdapter(new Function1() { // from class: com.lolaspeak.lolaspeak.modules.pronunciationdetails.activity.PronunciationDetailsActivity$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit configureView$lambda$1$6;
                configureView$lambda$1$6 = PronunciationDetailsActivity.configureView$lambda$1$6(ActivityPronunciationDetailsBinding.this, ((Integer) obj).intValue());
                return configureView$lambda$1$6;
            }
        });
        RecyclerView recyclerView = activityPronunciationDetailsBinding.symbolsRecyclerView;
        PronunciationSymbolsAdapter pronunciationSymbolsAdapter2 = this.symbolsAdapter;
        if (pronunciationSymbolsAdapter2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("symbolsAdapter");
            pronunciationSymbolsAdapter2 = null;
        }
        recyclerView.setAdapter(pronunciationSymbolsAdapter2);
        PronunciationSymbolsAdapter pronunciationSymbolsAdapter3 = this.symbolsAdapter;
        if (pronunciationSymbolsAdapter3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("symbolsAdapter");
        } else {
            pronunciationSymbolsAdapter = pronunciationSymbolsAdapter3;
        }
        pronunciationSymbolsAdapter.setData(new ArrayList<>());
        activityPronunciationDetailsBinding.nextButton.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.pronunciationdetails.activity.PronunciationDetailsActivity$$ExternalSyntheticLambda3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                PronunciationDetailsActivity.configureView$lambda$1$7(PronunciationDetailsActivity.this, view);
            }
        });
        activityPronunciationDetailsBinding.symbolSoundButtonPlay.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.pronunciationdetails.activity.PronunciationDetailsActivity$$ExternalSyntheticLambda4
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                PronunciationDetailsActivity.configureView$lambda$1$8(PronunciationDetailsActivity.this, view);
            }
        });
        activityPronunciationDetailsBinding.symbolSoundButtonStop.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.pronunciationdetails.activity.PronunciationDetailsActivity$$ExternalSyntheticLambda13
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                PronunciationDetailsActivity.configureView$lambda$1$9(PronunciationDetailsActivity.this, view);
            }
        });
        ExoPlayer build = new ExoPlayer.Builder(pronunciationDetailsActivity).build();
        this.symbolAudioPlayer = build;
        Intrinsics.checkNotNull(build);
        build.addListener(new Player.Listener() { // from class: com.lolaspeak.lolaspeak.modules.pronunciationdetails.activity.PronunciationDetailsActivity$configureView$3$12
            @Override // androidx.media3.common.Player.Listener
            public void onPlaybackStateChanged(int playbackState) {
                if (playbackState == 4) {
                    PronunciationDetailsActivity.this.displaySymbolSoundButtonPlay();
                }
            }
        });
        activityPronunciationDetailsBinding.symbolWatchButtonContainer.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.pronunciationdetails.activity.PronunciationDetailsActivity$$ExternalSyntheticLambda14
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                PronunciationDetailsActivity.configureView$lambda$1$10(PronunciationDetailsActivity.this, view);
            }
        });
        ExoPlayer build2 = new ExoPlayer.Builder(pronunciationDetailsActivity).build();
        this.symbolWatchCoverPlayer = build2;
        if (build2 != null) {
            build2.setVideoTextureView(activityPronunciationDetailsBinding.symbolWatchTextureView);
        }
        ExoPlayer exoPlayer = this.symbolWatchCoverPlayer;
        if (exoPlayer != null) {
            exoPlayer.setRepeatMode(1);
        }
        ExoPlayer exoPlayer2 = this.symbolWatchCoverPlayer;
        if (exoPlayer2 != null) {
            exoPlayer2.setVolume(0.0f);
        }
        ExoPlayer exoPlayer3 = this.symbolWatchCoverPlayer;
        if (exoPlayer3 != null) {
            exoPlayer3.addListener(new Player.Listener() { // from class: com.lolaspeak.lolaspeak.modules.pronunciationdetails.activity.PronunciationDetailsActivity$configureView$3$14
                @Override // androidx.media3.common.Player.Listener
                public void onIsPlayingChanged(boolean isPlaying) {
                    if (isPlaying) {
                        ActivityPronunciationDetailsBinding.this.symbolWatchButtonCover.setVisibility(8);
                    }
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void configureView$lambda$0(PronunciationDetailsActivity pronunciationDetailsActivity, int i) {
        TextToSpeech textToSpeech;
        if (i == -1 || (textToSpeech = pronunciationDetailsActivity.textToSpeech) == null) {
            return;
        }
        textToSpeech.setLanguage(Locale.US);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void configureView$lambda$1$0(PronunciationDetailsActivity pronunciationDetailsActivity, View view) {
        PronunciationDetailsInteractorInput pronunciationDetailsInteractorInput = pronunciationDetailsActivity.interactor;
        if (pronunciationDetailsInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            pronunciationDetailsInteractorInput = null;
        }
        pronunciationDetailsInteractorInput.close();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit configureView$lambda$1$1(PronunciationDetailsActivity pronunciationDetailsActivity, String str, int i) {
        Intrinsics.checkNotNullParameter(str, "<unused var>");
        PronunciationDetailsInteractorInput pronunciationDetailsInteractorInput = pronunciationDetailsActivity.interactor;
        if (pronunciationDetailsInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            pronunciationDetailsInteractorInput = null;
        }
        pronunciationDetailsInteractorInput.setCurrentWordByTextClick(i);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void configureView$lambda$1$2(View page, float f) {
        Intrinsics.checkNotNullParameter(page, "page");
        page.setAlpha(1.0f - (Math.min(1.0f, Math.abs(f)) * 0.7f));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void configureView$lambda$1$3(ActivityPronunciationDetailsBinding activityPronunciationDetailsBinding, View view) {
        activityPronunciationDetailsBinding.wordsPager.setCurrentItem(r0.getCurrentItem() - 1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void configureView$lambda$1$4(ActivityPronunciationDetailsBinding activityPronunciationDetailsBinding, View view) {
        ViewPager2 viewPager2 = activityPronunciationDetailsBinding.wordsPager;
        viewPager2.setCurrentItem(viewPager2.getCurrentItem() + 1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit configureView$lambda$1$5(ActivityPronunciationDetailsBinding activityPronunciationDetailsBinding, PronunciationDetailsActivity pronunciationDetailsActivity, int i) {
        RecyclerView symbolsRecyclerView = activityPronunciationDetailsBinding.symbolsRecyclerView;
        Intrinsics.checkNotNullExpressionValue(symbolsRecyclerView, "symbolsRecyclerView");
        ViewExtKt.performHapticFeedback(symbolsRecyclerView);
        PronunciationDetailsInteractorInput pronunciationDetailsInteractorInput = pronunciationDetailsActivity.interactor;
        PronunciationDetailsInteractorInput pronunciationDetailsInteractorInput2 = null;
        if (pronunciationDetailsInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            pronunciationDetailsInteractorInput = null;
        }
        pronunciationDetailsInteractorInput.stopSymbolAudio();
        PronunciationDetailsInteractorInput pronunciationDetailsInteractorInput3 = pronunciationDetailsActivity.interactor;
        if (pronunciationDetailsInteractorInput3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
        } else {
            pronunciationDetailsInteractorInput2 = pronunciationDetailsInteractorInput3;
        }
        pronunciationDetailsInteractorInput2.setCurrentSymbolIndex(i);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit configureView$lambda$1$6(ActivityPronunciationDetailsBinding activityPronunciationDetailsBinding, int i) {
        activityPronunciationDetailsBinding.symbolsRecyclerView.smoothScrollToPosition(i);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void configureView$lambda$1$7(PronunciationDetailsActivity pronunciationDetailsActivity, View view) {
        PronunciationDetailsInteractorInput pronunciationDetailsInteractorInput = pronunciationDetailsActivity.interactor;
        if (pronunciationDetailsInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            pronunciationDetailsInteractorInput = null;
        }
        pronunciationDetailsInteractorInput.requestNextWord();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void configureView$lambda$1$8(PronunciationDetailsActivity pronunciationDetailsActivity, View view) {
        PronunciationDetailsInteractorInput pronunciationDetailsInteractorInput = pronunciationDetailsActivity.interactor;
        if (pronunciationDetailsInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            pronunciationDetailsInteractorInput = null;
        }
        pronunciationDetailsInteractorInput.playSymbolAudio();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void configureView$lambda$1$9(PronunciationDetailsActivity pronunciationDetailsActivity, View view) {
        PronunciationDetailsInteractorInput pronunciationDetailsInteractorInput = pronunciationDetailsActivity.interactor;
        if (pronunciationDetailsInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            pronunciationDetailsInteractorInput = null;
        }
        pronunciationDetailsInteractorInput.stopSymbolAudio();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void configureView$lambda$1$10(PronunciationDetailsActivity pronunciationDetailsActivity, View view) {
        PronunciationDetailsInteractorInput pronunciationDetailsInteractorInput = pronunciationDetailsActivity.interactor;
        if (pronunciationDetailsInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            pronunciationDetailsInteractorInput = null;
        }
        pronunciationDetailsInteractorInput.openSymbolWatchVideo();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showPlayButton() {
        this.mainHandler.post(new Runnable() { // from class: com.lolaspeak.lolaspeak.modules.pronunciationdetails.activity.PronunciationDetailsActivity$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                PronunciationDetailsActivity.showPlayButton$lambda$0(PronunciationDetailsActivity.this);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showPlayButton$lambda$0(PronunciationDetailsActivity pronunciationDetailsActivity) {
        PronunciationWordsAdapter pronunciationWordsAdapter = pronunciationDetailsActivity.wordsAdapter;
        if (pronunciationWordsAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("wordsAdapter");
            pronunciationWordsAdapter = null;
        }
        int itemCount = pronunciationWordsAdapter.getItemCount();
        for (int i = 0; i < itemCount; i++) {
            PronunciationWordsAdapter.ViewHolder wordViewHolder = pronunciationDetailsActivity.getWordViewHolder(i);
            if (wordViewHolder != null) {
                wordViewHolder.showPlayButton();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showStopButton() {
        this.mainHandler.post(new Runnable() { // from class: com.lolaspeak.lolaspeak.modules.pronunciationdetails.activity.PronunciationDetailsActivity$$ExternalSyntheticLambda11
            @Override // java.lang.Runnable
            public final void run() {
                PronunciationDetailsActivity.showStopButton$lambda$0(PronunciationDetailsActivity.this);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showStopButton$lambda$0(PronunciationDetailsActivity pronunciationDetailsActivity) {
        ActivityPronunciationDetailsBinding activityPronunciationDetailsBinding = pronunciationDetailsActivity.binding;
        if (activityPronunciationDetailsBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityPronunciationDetailsBinding = null;
        }
        PronunciationWordsAdapter.ViewHolder wordViewHolder = pronunciationDetailsActivity.getWordViewHolder(activityPronunciationDetailsBinding.wordsPager.getCurrentItem());
        if (wordViewHolder != null) {
            wordViewHolder.showStopButton();
        }
    }

    private final PronunciationWordsAdapter.ViewHolder getWordViewHolder(int position) {
        ActivityPronunciationDetailsBinding activityPronunciationDetailsBinding = this.binding;
        if (activityPronunciationDetailsBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityPronunciationDetailsBinding = null;
        }
        ViewPager2 wordsPager = activityPronunciationDetailsBinding.wordsPager;
        Intrinsics.checkNotNullExpressionValue(wordsPager, "wordsPager");
        View view = ViewGroupKt.get(wordsPager, 0);
        Intrinsics.checkNotNull(view, "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView");
        RecyclerView.ViewHolder findViewHolderForAdapterPosition = ((RecyclerView) view).findViewHolderForAdapterPosition(position);
        if (findViewHolderForAdapterPosition instanceof PronunciationWordsAdapter.ViewHolder) {
            return (PronunciationWordsAdapter.ViewHolder) findViewHolderForAdapterPosition;
        }
        return null;
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        PronunciationDetailsInteractorInput pronunciationDetailsInteractorInput = this.interactor;
        if (pronunciationDetailsInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            pronunciationDetailsInteractorInput = null;
        }
        pronunciationDetailsInteractorInput.stopSymbolAudio();
        TextToSpeech textToSpeech = this.textToSpeech;
        if (textToSpeech != null) {
            textToSpeech.stop();
        }
        TextToSpeech textToSpeech2 = this.textToSpeech;
        if (textToSpeech2 != null) {
            textToSpeech2.shutdown();
        }
        this.textToSpeech = null;
        ExoPlayer exoPlayer = this.symbolAudioPlayer;
        if (exoPlayer != null) {
            exoPlayer.stop();
        }
        ExoPlayer exoPlayer2 = this.symbolAudioPlayer;
        if (exoPlayer2 != null) {
            exoPlayer2.release();
        }
        this.symbolAudioPlayer = null;
        ExoPlayer exoPlayer3 = this.symbolWatchCoverPlayer;
        if (exoPlayer3 != null) {
            exoPlayer3.stop();
        }
        ExoPlayer exoPlayer4 = this.symbolWatchCoverPlayer;
        if (exoPlayer4 != null) {
            exoPlayer4.release();
        }
        this.symbolWatchCoverPlayer = null;
    }

    @Override // com.lolaspeak.lolaspeak.modules.pronunciationdetails.activity.PronunciationDetailsActivityInput
    public void close() {
        PronunciationDetailsRouterInput pronunciationDetailsRouterInput = this.router;
        if (pronunciationDetailsRouterInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("router");
            pronunciationDetailsRouterInput = null;
        }
        pronunciationDetailsRouterInput.close();
    }

    @Override // com.lolaspeak.lolaspeak.modules.pronunciationdetails.activity.PronunciationDetailsActivityInput
    public void displayScrollProgress(int progress) {
        ActivityPronunciationDetailsBinding activityPronunciationDetailsBinding = this.binding;
        ActivityPronunciationDetailsBinding activityPronunciationDetailsBinding2 = null;
        if (activityPronunciationDetailsBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityPronunciationDetailsBinding = null;
        }
        SegmentedProgressBar segmentedProgressBar = activityPronunciationDetailsBinding.segmentedProgressBar;
        Intrinsics.checkNotNullExpressionValue(segmentedProgressBar, "segmentedProgressBar");
        ViewExtKt.performHapticFeedback(segmentedProgressBar);
        ActivityPronunciationDetailsBinding activityPronunciationDetailsBinding3 = this.binding;
        if (activityPronunciationDetailsBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            activityPronunciationDetailsBinding2 = activityPronunciationDetailsBinding3;
        }
        activityPronunciationDetailsBinding2.segmentedProgressBar.setProgress(progress);
    }

    @Override // com.lolaspeak.lolaspeak.modules.pronunciationdetails.activity.PronunciationDetailsActivityInput
    public void displayNextWord() {
        ActivityPronunciationDetailsBinding activityPronunciationDetailsBinding = this.binding;
        if (activityPronunciationDetailsBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityPronunciationDetailsBinding = null;
        }
        ViewPager2 viewPager2 = activityPronunciationDetailsBinding.wordsPager;
        viewPager2.setCurrentItem(viewPager2.getCurrentItem() + 1);
    }

    @Override // com.lolaspeak.lolaspeak.modules.pronunciationdetails.activity.PronunciationDetailsActivityInput
    public void displayWordByIndex(int index) {
        ActivityPronunciationDetailsBinding activityPronunciationDetailsBinding = this.binding;
        if (activityPronunciationDetailsBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityPronunciationDetailsBinding = null;
        }
        activityPronunciationDetailsBinding.wordsPager.setCurrentItem(index);
    }

    @Override // com.lolaspeak.lolaspeak.modules.pronunciationdetails.activity.PronunciationDetailsActivityInput
    public void textToSpeech(String word) {
        Intrinsics.checkNotNullParameter(word, "word");
        TextToSpeech textToSpeech = this.textToSpeech;
        if (textToSpeech != null) {
            textToSpeech.speak(word, 0, null, UUID.randomUUID().toString());
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.pronunciationdetails.activity.PronunciationDetailsActivityInput
    public void stopTextToSpeech() {
        TextToSpeech textToSpeech = this.textToSpeech;
        if (textToSpeech != null) {
            textToSpeech.stop();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.pronunciationdetails.activity.PronunciationDetailsActivityInput
    public void displayPhraseText(String phraseText) {
        Intrinsics.checkNotNullParameter(phraseText, "phraseText");
        ActivityPronunciationDetailsBinding activityPronunciationDetailsBinding = this.binding;
        if (activityPronunciationDetailsBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityPronunciationDetailsBinding = null;
        }
        activityPronunciationDetailsBinding.phraseTextView.setText(phraseText);
    }

    @Override // com.lolaspeak.lolaspeak.modules.pronunciationdetails.activity.PronunciationDetailsActivityInput
    public void displayWords(List<PronunciationDetailsItem> words) {
        Intrinsics.checkNotNullParameter(words, "words");
        ActivityPronunciationDetailsBinding activityPronunciationDetailsBinding = this.binding;
        if (activityPronunciationDetailsBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityPronunciationDetailsBinding = null;
        }
        activityPronunciationDetailsBinding.wordsPager.setOffscreenPageLimit(words.size());
        this.wordsAdapter = new PronunciationWordsAdapter(words, new Function0() { // from class: com.lolaspeak.lolaspeak.modules.pronunciationdetails.activity.PronunciationDetailsActivity$$ExternalSyntheticLambda7
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Unit displayWords$lambda$0;
                displayWords$lambda$0 = PronunciationDetailsActivity.displayWords$lambda$0(PronunciationDetailsActivity.this);
                return displayWords$lambda$0;
            }
        }, new Function0() { // from class: com.lolaspeak.lolaspeak.modules.pronunciationdetails.activity.PronunciationDetailsActivity$$ExternalSyntheticLambda8
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Unit displayWords$lambda$1;
                displayWords$lambda$1 = PronunciationDetailsActivity.displayWords$lambda$1(PronunciationDetailsActivity.this);
                return displayWords$lambda$1;
            }
        }, new Function0() { // from class: com.lolaspeak.lolaspeak.modules.pronunciationdetails.activity.PronunciationDetailsActivity$$ExternalSyntheticLambda9
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Unit displayWords$lambda$2;
                displayWords$lambda$2 = PronunciationDetailsActivity.displayWords$lambda$2(PronunciationDetailsActivity.this);
                return displayWords$lambda$2;
            }
        });
        ActivityPronunciationDetailsBinding activityPronunciationDetailsBinding2 = this.binding;
        if (activityPronunciationDetailsBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityPronunciationDetailsBinding2 = null;
        }
        ViewPager2 viewPager2 = activityPronunciationDetailsBinding2.wordsPager;
        PronunciationWordsAdapter pronunciationWordsAdapter = this.wordsAdapter;
        if (pronunciationWordsAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("wordsAdapter");
            pronunciationWordsAdapter = null;
        }
        viewPager2.setAdapter(pronunciationWordsAdapter);
        ActivityPronunciationDetailsBinding activityPronunciationDetailsBinding3 = this.binding;
        if (activityPronunciationDetailsBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityPronunciationDetailsBinding3 = null;
        }
        SegmentedProgressBar segmentedProgressBar = activityPronunciationDetailsBinding3.segmentedProgressBar;
        Intrinsics.checkNotNullExpressionValue(segmentedProgressBar, "segmentedProgressBar");
        SegmentedProgressBar.initialize$default(segmentedProgressBar, words.size(), 0, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit displayWords$lambda$0(PronunciationDetailsActivity pronunciationDetailsActivity) {
        PronunciationDetailsInteractorInput pronunciationDetailsInteractorInput = pronunciationDetailsActivity.interactor;
        if (pronunciationDetailsInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            pronunciationDetailsInteractorInput = null;
        }
        pronunciationDetailsInteractorInput.playCurrentWordSound();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit displayWords$lambda$1(PronunciationDetailsActivity pronunciationDetailsActivity) {
        PronunciationDetailsInteractorInput pronunciationDetailsInteractorInput = pronunciationDetailsActivity.interactor;
        if (pronunciationDetailsInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            pronunciationDetailsInteractorInput = null;
        }
        pronunciationDetailsInteractorInput.stopCurrentWordSound();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit displayWords$lambda$2(PronunciationDetailsActivity pronunciationDetailsActivity) {
        PronunciationDetailsInteractorInput pronunciationDetailsInteractorInput = pronunciationDetailsActivity.interactor;
        if (pronunciationDetailsInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            pronunciationDetailsInteractorInput = null;
        }
        pronunciationDetailsInteractorInput.requestWordsCollectionSelector();
        return Unit.INSTANCE;
    }

    @Override // com.lolaspeak.lolaspeak.modules.pronunciationdetails.activity.PronunciationDetailsActivityInput
    public void displayPhraseTextSelectedWord(int startIndex, int endIndex) {
        ActivityPronunciationDetailsBinding activityPronunciationDetailsBinding = this.binding;
        ActivityPronunciationDetailsBinding activityPronunciationDetailsBinding2 = null;
        if (activityPronunciationDetailsBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityPronunciationDetailsBinding = null;
        }
        SpannableString spannableString = new SpannableString(activityPronunciationDetailsBinding.phraseTextView.getText().toString());
        spannableString.setSpan(new ForegroundColorSpan(ContextCompat.getColor(this, R.color.text_label01)), startIndex, endIndex, 33);
        ActivityPronunciationDetailsBinding activityPronunciationDetailsBinding3 = this.binding;
        if (activityPronunciationDetailsBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            activityPronunciationDetailsBinding2 = activityPronunciationDetailsBinding3;
        }
        activityPronunciationDetailsBinding2.phraseTextView.setText(spannableString, TextView.BufferType.SPANNABLE);
    }

    @Override // com.lolaspeak.lolaspeak.modules.pronunciationdetails.activity.PronunciationDetailsActivityInput
    public void displaySymbols(List<TranscriptionElementItem> symbols) {
        Intrinsics.checkNotNullParameter(symbols, "symbols");
        PronunciationSymbolsAdapter pronunciationSymbolsAdapter = this.symbolsAdapter;
        ActivityPronunciationDetailsBinding activityPronunciationDetailsBinding = null;
        if (pronunciationSymbolsAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("symbolsAdapter");
            pronunciationSymbolsAdapter = null;
        }
        pronunciationSymbolsAdapter.setData(new ArrayList<>(symbols));
        PronunciationDetailsInteractorInput pronunciationDetailsInteractorInput = this.interactor;
        if (pronunciationDetailsInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            pronunciationDetailsInteractorInput = null;
        }
        pronunciationDetailsInteractorInput.stopSymbolAudio();
        PronunciationDetailsInteractorInput pronunciationDetailsInteractorInput2 = this.interactor;
        if (pronunciationDetailsInteractorInput2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            pronunciationDetailsInteractorInput2 = null;
        }
        pronunciationDetailsInteractorInput2.setCurrentSymbolIndex(0);
        ActivityPronunciationDetailsBinding activityPronunciationDetailsBinding2 = this.binding;
        if (activityPronunciationDetailsBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            activityPronunciationDetailsBinding = activityPronunciationDetailsBinding2;
        }
        activityPronunciationDetailsBinding.symbolsRecyclerView.post(new Runnable() { // from class: com.lolaspeak.lolaspeak.modules.pronunciationdetails.activity.PronunciationDetailsActivity$$ExternalSyntheticLambda6
            @Override // java.lang.Runnable
            public final void run() {
                PronunciationDetailsActivity.displaySymbols$lambda$0(PronunciationDetailsActivity.this);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void displaySymbols$lambda$0(PronunciationDetailsActivity pronunciationDetailsActivity) {
        ActivityPronunciationDetailsBinding activityPronunciationDetailsBinding = pronunciationDetailsActivity.binding;
        if (activityPronunciationDetailsBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityPronunciationDetailsBinding = null;
        }
        activityPronunciationDetailsBinding.symbolsRecyclerView.smoothScrollToPosition(0);
    }

    @Override // com.lolaspeak.lolaspeak.modules.pronunciationdetails.activity.PronunciationDetailsActivityInput
    public void displaySymbolSoundButtonPlay() {
        ActivityPronunciationDetailsBinding activityPronunciationDetailsBinding = this.binding;
        ActivityPronunciationDetailsBinding activityPronunciationDetailsBinding2 = null;
        if (activityPronunciationDetailsBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityPronunciationDetailsBinding = null;
        }
        activityPronunciationDetailsBinding.symbolSoundButtonPlay.setVisibility(0);
        ActivityPronunciationDetailsBinding activityPronunciationDetailsBinding3 = this.binding;
        if (activityPronunciationDetailsBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            activityPronunciationDetailsBinding2 = activityPronunciationDetailsBinding3;
        }
        activityPronunciationDetailsBinding2.symbolSoundButtonStop.setVisibility(8);
    }

    @Override // com.lolaspeak.lolaspeak.modules.pronunciationdetails.activity.PronunciationDetailsActivityInput
    public void displaySymbolSoundButtonStop() {
        ActivityPronunciationDetailsBinding activityPronunciationDetailsBinding = this.binding;
        ActivityPronunciationDetailsBinding activityPronunciationDetailsBinding2 = null;
        if (activityPronunciationDetailsBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityPronunciationDetailsBinding = null;
        }
        activityPronunciationDetailsBinding.symbolSoundButtonStop.setVisibility(0);
        ActivityPronunciationDetailsBinding activityPronunciationDetailsBinding3 = this.binding;
        if (activityPronunciationDetailsBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            activityPronunciationDetailsBinding2 = activityPronunciationDetailsBinding3;
        }
        activityPronunciationDetailsBinding2.symbolSoundButtonPlay.setVisibility(8);
    }

    @Override // com.lolaspeak.lolaspeak.modules.pronunciationdetails.activity.PronunciationDetailsActivityInput
    public void displaySymbolAudioPlay(String audio) {
        Intrinsics.checkNotNullParameter(audio, "audio");
        MediaItem fromUri = MediaItem.fromUri(Uri.parse(audio));
        Intrinsics.checkNotNullExpressionValue(fromUri, "fromUri(...)");
        ExoPlayer exoPlayer = this.symbolAudioPlayer;
        if (exoPlayer != null) {
            exoPlayer.setMediaItem(fromUri);
        }
        ExoPlayer exoPlayer2 = this.symbolAudioPlayer;
        if (exoPlayer2 != null) {
            exoPlayer2.prepare();
        }
        ExoPlayer exoPlayer3 = this.symbolAudioPlayer;
        if (exoPlayer3 != null) {
            exoPlayer3.play();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.pronunciationdetails.activity.PronunciationDetailsActivityInput
    public void displaySymbolAudioStop() {
        ExoPlayer exoPlayer = this.symbolAudioPlayer;
        if (exoPlayer != null) {
            exoPlayer.stop();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.pronunciationdetails.activity.PronunciationDetailsActivityInput
    public void displaySymbolWatchButton(String imageCover, String videoCover) {
        Intrinsics.checkNotNullParameter(imageCover, "imageCover");
        Intrinsics.checkNotNullParameter(videoCover, "videoCover");
        ActivityPronunciationDetailsBinding activityPronunciationDetailsBinding = this.binding;
        ActivityPronunciationDetailsBinding activityPronunciationDetailsBinding2 = null;
        if (activityPronunciationDetailsBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityPronunciationDetailsBinding = null;
        }
        activityPronunciationDetailsBinding.symbolWatchButtonCover.setVisibility(0);
        ActivityPronunciationDetailsBinding activityPronunciationDetailsBinding3 = this.binding;
        if (activityPronunciationDetailsBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            activityPronunciationDetailsBinding2 = activityPronunciationDetailsBinding3;
        }
        ImageView symbolWatchButtonCover = activityPronunciationDetailsBinding2.symbolWatchButtonCover;
        Intrinsics.checkNotNullExpressionValue(symbolWatchButtonCover, "symbolWatchButtonCover");
        new DownloadImageTask(symbolWatchButtonCover).execute(imageCover, false, new Function0() { // from class: com.lolaspeak.lolaspeak.modules.pronunciationdetails.activity.PronunciationDetailsActivity$$ExternalSyntheticLambda10
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Unit displaySymbolWatchButton$lambda$0;
                displaySymbolWatchButton$lambda$0 = PronunciationDetailsActivity.displaySymbolWatchButton$lambda$0(PronunciationDetailsActivity.this);
                return displaySymbolWatchButton$lambda$0;
            }
        });
        if (videoCover.length() > 0) {
            MediaItem fromUri = MediaItem.fromUri(Uri.parse(videoCover));
            Intrinsics.checkNotNullExpressionValue(fromUri, "fromUri(...)");
            ExoPlayer exoPlayer = this.symbolWatchCoverPlayer;
            if (exoPlayer != null) {
                exoPlayer.setMediaItem(fromUri);
            }
            ExoPlayer exoPlayer2 = this.symbolWatchCoverPlayer;
            if (exoPlayer2 != null) {
                exoPlayer2.prepare();
            }
            ExoPlayer exoPlayer3 = this.symbolWatchCoverPlayer;
            if (exoPlayer3 != null) {
                exoPlayer3.play();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit displaySymbolWatchButton$lambda$0(PronunciationDetailsActivity pronunciationDetailsActivity) {
        ActivityPronunciationDetailsBinding activityPronunciationDetailsBinding = pronunciationDetailsActivity.binding;
        if (activityPronunciationDetailsBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityPronunciationDetailsBinding = null;
        }
        activityPronunciationDetailsBinding.symbolWatchButtonContainer.setVisibility(0);
        return Unit.INSTANCE;
    }

    @Override // com.lolaspeak.lolaspeak.modules.pronunciationdetails.activity.PronunciationDetailsActivityInput
    public void hideSymbolWatchButton() {
        ActivityPronunciationDetailsBinding activityPronunciationDetailsBinding = this.binding;
        ActivityPronunciationDetailsBinding activityPronunciationDetailsBinding2 = null;
        if (activityPronunciationDetailsBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityPronunciationDetailsBinding = null;
        }
        activityPronunciationDetailsBinding.symbolWatchButtonContainer.setVisibility(4);
        ActivityPronunciationDetailsBinding activityPronunciationDetailsBinding3 = this.binding;
        if (activityPronunciationDetailsBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            activityPronunciationDetailsBinding2 = activityPronunciationDetailsBinding3;
        }
        activityPronunciationDetailsBinding2.symbolWatchButtonCover.setImageResource(R.color.transparent);
        ExoPlayer exoPlayer = this.symbolWatchCoverPlayer;
        if (exoPlayer != null) {
            exoPlayer.stop();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.pronunciationdetails.activity.PronunciationDetailsActivityInput
    public void displaySymbolWatchVideo(int watchVideoId) {
        PronunciationDetailsRouterInput pronunciationDetailsRouterInput = this.router;
        if (pronunciationDetailsRouterInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("router");
            pronunciationDetailsRouterInput = null;
        }
        pronunciationDetailsRouterInput.openSymbolWatchVideo(watchVideoId);
    }

    @Override // com.lolaspeak.lolaspeak.modules.pronunciationdetails.activity.PronunciationDetailsActivityInput
    public void displayLoaderState(boolean visible) {
        ActivityPronunciationDetailsBinding activityPronunciationDetailsBinding = this.binding;
        if (activityPronunciationDetailsBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityPronunciationDetailsBinding = null;
        }
        activityPronunciationDetailsBinding.loader.setVisibility(visible ? 0 : 8);
    }

    @Override // com.lolaspeak.lolaspeak.modules.pronunciationdetails.activity.PronunciationDetailsActivityInput
    public void displayWordsCollectionSelector() {
        PronunciationDetailsRouterInput pronunciationDetailsRouterInput = this.router;
        if (pronunciationDetailsRouterInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("router");
            pronunciationDetailsRouterInput = null;
        }
        pronunciationDetailsRouterInput.openWordsCollectionSelector(this.wordsCollectionSelectorLauncher);
    }

    @Override // com.lolaspeak.lolaspeak.modules.pronunciationdetails.activity.PronunciationDetailsActivityInput
    public void displayWordAddedNotification(String word) {
        Intrinsics.checkNotNullParameter(word, "word");
        InnerNotificationBanner.Builder duration = new InnerNotificationBanner.Builder(this, null, 2, null).type(InnerNotificationBanner.NotificationType.SUCCESS).duration(C.DEFAULT_MAX_SEEK_TO_PREVIOUS_POSITION_MS);
        String string = getString(R.string.words_collections_adding_word_success, new Object[]{word});
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        duration.title(string).show();
    }
}
