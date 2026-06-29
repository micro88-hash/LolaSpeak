package com.lolaspeak.lolaspeak.modules.pronunciation.activity;

import android.animation.Animator;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.media.MediaPlayer;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.speech.tts.TextToSpeech;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import androidx.activity.result.ActivityResult;
import androidx.activity.result.ActivityResultCallback;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.ViewGroupKt;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.media3.common.MediaItem;
import androidx.media3.exoplayer.ExoPlayer;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.MarginPageTransformer;
import androidx.viewpager2.widget.ViewPager2;
import com.airbnb.lottie.LottieAnimationView;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.lolaspeak.lolaspeak.R;
import com.lolaspeak.lolaspeak.components.EdgeToEdgeConstraintLayout;
import com.lolaspeak.lolaspeak.components.LocalizedActivity;
import com.lolaspeak.lolaspeak.components.ModalTextTooltip;
import com.lolaspeak.lolaspeak.components.SegmentedProgressBar;
import com.lolaspeak.lolaspeak.databinding.ActivityPronunciationBinding;
import com.lolaspeak.lolaspeak.extensions.ViewExtKt;
import com.lolaspeak.lolaspeak.extensions.ViewGroupExtKt;
import com.lolaspeak.lolaspeak.helpers.BackgroundFactory;
import com.lolaspeak.lolaspeak.helpers.UIHelper;
import com.lolaspeak.lolaspeak.listeners.LongTapAndReleaseListener;
import com.lolaspeak.lolaspeak.modules.favoritesadd.model.FavoritesWordsAddedSource;
import com.lolaspeak.lolaspeak.modules.pronunciation.PronunciationConfigurator;
import com.lolaspeak.lolaspeak.modules.pronunciation.adapters.PronunciationPhrasesAdapter;
import com.lolaspeak.lolaspeak.modules.pronunciation.interactor.PronunciationInteractorInput;
import com.lolaspeak.lolaspeak.modules.pronunciation.model.PronunciationPhraseItem;
import com.lolaspeak.lolaspeak.modules.pronunciation.router.PronunciationRouterInput;
import com.lolaspeak.lolaspeak.modules.words.model.WordsCollectionKind;
import com.lolaspeak.lolaspeak.networking.model.practice.WordIndex;
import com.lolaspeak.lolaspeak.networking.model.pronunciation.TranscriptionElement;
import com.lolaspeak.lolaspeak.services.pronunciation.model.ProcessedPronunciationResult;
import com.skydoves.balloon.BalloonAlign;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;
import kotlinx.coroutines.BuildersKt;

/* compiled from: PronunciationActivity.kt */
@Metadata(d1 = {"\u0000Ê\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b&\u0018\u0000 \u0085\u00012\u00020\u00012\u00020\u0002:\u0002\u0085\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0012\u0010#\u001a\u00020$2\b\u0010%\u001a\u0004\u0018\u00010&H\u0014J\u0016\u0010'\u001a\u00020$2\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bJ\b\u0010(\u001a\u00020$H\u0002J\b\u0010)\u001a\u00020$H\u0003J\u0010\u0010*\u001a\u00020$2\u0006\u0010+\u001a\u00020\u0012H\u0016J\u0018\u0010,\u001a\u00020$2\u0006\u0010+\u001a\u00020\u00122\u0006\u0010-\u001a\u00020\u0012H\u0016JN\u0010.\u001a\u00020$2\u0006\u0010/\u001a\u00020\u001b2\u0006\u00100\u001a\u0002012\u0006\u00102\u001a\u00020\u001b2\f\u00103\u001a\b\u0012\u0004\u0012\u000205042\u0006\u00106\u001a\u0002012\u0016\u00107\u001a\u0012\u0012\u0004\u0012\u00020908j\b\u0012\u0004\u0012\u000209`:H\u0016J\b\u0010;\u001a\u00020$H\u0016J\u0016\u0010<\u001a\b\u0018\u00010=R\u00020\u00152\u0006\u0010>\u001a\u000201H\u0002J\u001e\u0010?\u001a\u00020$2\u0006\u0010@\u001a\u00020\u001b2\f\u0010A\u001a\b\u0012\u0004\u0012\u00020B04H\u0016JH\u0010C\u001a\u00020$2\u0006\u00100\u001a\u0002012\u0006\u0010/\u001a\u00020\u001b2\u0006\u0010D\u001a\u00020\u001b2\u0006\u0010E\u001a\u00020F2\u0006\u0010G\u001a\u0002012\u0006\u0010H\u001a\u0002012\u0006\u0010I\u001a\u00020J2\u0006\u0010K\u001a\u000201H\u0016J\b\u0010L\u001a\u00020$H\u0016J\b\u0010M\u001a\u00020$H\u0016J\u0010\u0010N\u001a\u00020$2\u0006\u0010O\u001a\u00020\u001bH\u0016J\u0010\u0010P\u001a\u00020$2\u0006\u0010Q\u001a\u000201H\u0016J\b\u0010R\u001a\u00020$H\u0016J\b\u0010S\u001a\u00020$H\u0016J\u0010\u0010T\u001a\u00020$2\u0006\u0010U\u001a\u00020\u0012H\u0016J\b\u0010V\u001a\u00020$H\u0016J\b\u0010W\u001a\u00020$H\u0016J\b\u0010X\u001a\u00020$H\u0014J\b\u0010Y\u001a\u00020$H\u0016J\u001e\u0010Z\u001a\u00020$2\f\u0010[\u001a\b\u0012\u0004\u0012\u00020\\042\u0006\u0010U\u001a\u00020\u0012H\u0016J\b\u0010]\u001a\u00020$H\u0016J\u0010\u0010^\u001a\u00020$2\u0006\u0010_\u001a\u00020`H\u0016J\b\u0010a\u001a\u00020$H\u0016J\b\u0010b\u001a\u00020$H\u0016J\u0010\u0010c\u001a\u00020$2\u0006\u0010d\u001a\u00020\u0012H\u0016J\u0018\u0010e\u001a\u00020$2\u0006\u0010f\u001a\u0002012\u0006\u0010g\u001a\u000201H\u0016J\u0010\u0010h\u001a\u00020$2\u0006\u0010i\u001a\u000201H\u0016J\b\u0010j\u001a\u00020$H\u0016J\b\u0010k\u001a\u00020$H\u0016J\u0010\u0010l\u001a\u00020$2\u0006\u0010m\u001a\u00020\u0012H\u0016J\u0010\u0010n\u001a\u00020$2\u0006\u0010o\u001a\u00020\u0012H\u0016J\u0010\u0010\r\u001a\u00020$2\u0006\u0010p\u001a\u00020\u001bH\u0016J\u0010\u0010q\u001a\u00020$2\u0006\u0010r\u001a\u000201H\u0016J\u0010\u0010s\u001a\u00020$2\u0006\u00100\u001a\u000201H\u0016J\u0010\u0010t\u001a\u00020$2\u0006\u0010u\u001a\u00020\u0012H\u0016J\b\u0010v\u001a\u00020$H\u0016J\b\u0010w\u001a\u00020$H\u0002J\b\u0010x\u001a\u00020$H\u0016J\b\u0010y\u001a\u00020$H\u0002J\u0018\u0010z\u001a\u00020$2\u0006\u0010{\u001a\u0002012\u0006\u0010|\u001a\u000201H\u0017J\u0010\u0010}\u001a\u00020$2\u0006\u0010d\u001a\u00020\u0012H\u0016J\u0010\u0010~\u001a\u00020$2\u0006\u0010d\u001a\u000201H\u0016J\b\u0010\u007f\u001a\u00020$H\u0016J\t\u0010\u0080\u0001\u001a\u00020$H\u0016J\t\u0010\u0081\u0001\u001a\u00020$H\u0016J\t\u0010\u0082\u0001\u001a\u00020$H\u0016J\t\u0010\u0083\u0001\u001a\u00020$H\u0016J\t\u0010\u0084\u0001\u001a\u00020$H\u0016R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0018\u001a\u0004\u0018\u00010\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\u0019\u001a\u0010\u0012\f\u0012\n \u001c*\u0004\u0018\u00010\u001b0\u001b0\u001aX\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\u001d\u001a\u0010\u0012\f\u0012\n \u001c*\u0004\u0018\u00010\u001e0\u001e0\u001aX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u001f\u001a\u0004\u0018\u00010 X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\"X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0086\u0001"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/pronunciation/activity/PronunciationActivity;", "Lcom/lolaspeak/lolaspeak/components/LocalizedActivity;", "Lcom/lolaspeak/lolaspeak/modules/pronunciation/activity/PronunciationActivityInput;", "<init>", "()V", "interactor", "Lcom/lolaspeak/lolaspeak/modules/pronunciation/interactor/PronunciationInteractorInput;", "router", "Lcom/lolaspeak/lolaspeak/modules/pronunciation/router/PronunciationRouterInput;", "scale", "Landroid/view/animation/Animation;", "binding", "Lcom/lolaspeak/lolaspeak/databinding/ActivityPronunciationBinding;", "textToSpeech", "Landroid/speech/tts/TextToSpeech;", "player", "Landroidx/media3/exoplayer/ExoPlayer;", "speechAnimationActive", "", "micAnimationAmplitude", "adapter", "Lcom/lolaspeak/lolaspeak/modules/pronunciation/adapters/PronunciationPhrasesAdapter;", "yellowButtonBackground", "Landroid/graphics/drawable/Drawable;", "gradientButtonBackground", "requestPermissionLauncher", "Landroidx/activity/result/ActivityResultLauncher;", "", "kotlin.jvm.PlatformType", "wordsCollectionSelectorLauncher", "Landroid/content/Intent;", "congratulationAudioPlayer", "Landroid/media/MediaPlayer;", "congratulationHandler", "Landroid/os/Handler;", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "configure", "checkPermission", "configureView", "displayTooDifficultWizard", "visible", "displayDetailsButton", "active", "displayPronunciationDetails", "phraseText", "phraseId", "", "phraseTranscription", "pronunciationResults", "", "", "sensitivity", "transcriptionElements", "Ljava/util/ArrayList;", "Lcom/lolaspeak/lolaspeak/networking/model/pronunciation/TranscriptionElement;", "Lkotlin/collections/ArrayList;", "stopCongratulation", "getViewHolder", "Lcom/lolaspeak/lolaspeak/modules/pronunciation/adapters/PronunciationPhrasesAdapter$ViewHolder;", "position", "displayRecognitionPhrase", "phrase", "indices", "Lcom/lolaspeak/lolaspeak/networking/model/practice/WordIndex;", "displayFavoritesAdd", "translation", "wordsAddedSource", "Lcom/lolaspeak/lolaspeak/modules/favoritesadd/model/FavoritesWordsAddedSource;", "packId", "episodeId", "wordsCollectionKind", "Lcom/lolaspeak/lolaspeak/modules/words/model/WordsCollectionKind;", "wordsUserPackId", "displayWordsCollectionSelector", "stopVideo", "playVideo", "coverVideo", "playLocalVideo", "index", "displayTapAndSpeakTooltip", "displayFirstResultTooltips", "displaySecondPhraseTooltips", "translationsEnabled", "displayReplayButtonTooltip", "releaseResources", "onDestroy", "close", "displayPhases", "phrases", "Lcom/lolaspeak/lolaspeak/modules/pronunciation/model/PronunciationPhraseItem;", "stopNativeSpeakerPlayer", "displayRecognitionResult", "recognitionResult", "Lcom/lolaspeak/lolaspeak/services/pronunciation/model/ProcessedPronunciationResult;", "displayInitialState", "displayStoppedState", "setPronunciationCardSoundsEnabled", "value", "setActivityResult", "pronunciationScore", "completedCount", "displayScrollProgress", "progress", "displayNextPhrase", "displayPrevPhrase", "displayNextButtonText", "isLast", "displayBottomButtons", "isFirst", "word", "displayCongratulation", "progressDelta", "displayIssueReportModal", "displayDifficulty", "isBeginnerModel", "displayRecordingState", "hideResults", "displayRecognitionState", "clearRecognitionPhraseFormatting", "displayScoreResult", "score", "previousScore", "displayUserIsSpeaking", "displayUserSpeechAmplitude", "displayReplayButtonPlay", "hideReplayButtonPlay", "displayReplayButtonStop", "hideReplayButtonStop", "showLoader", "hideLoader", "Companion", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class PronunciationActivity extends LocalizedActivity implements PronunciationActivityInput {
    public static final String ACTIVITY_SOURCE_EXTRA = "ACTIVITY_SOURCE_EXTRA";
    public static final String COMPLETED_PHRASES_COUNT_EXTRA = "COMPLETED_PHRASES_COUNT_EXTRA";
    public static final String EPISODE_ID_EXTRA = "EPISODE_ID_EXTRA";
    public static final String IS_AI_CONTENT_EXTRA = "IS_AI_CONTENT_EXTRA";
    public static final String PACK_ID_EXTRA = "PACK_ID_EXTRA";
    private static final int PROGRESS_ANIMATION_DURATION = 1500;
    public static final String PRONUNCIATION_SCORE_EXTRA = "PRONUNCIATION_SCORE_EXTRA";
    public static final String UNIT_ID_EXTRA = "UNIT_ID_EXTRA";
    private PronunciationPhrasesAdapter adapter = new PronunciationPhrasesAdapter(CollectionsKt.emptyList(), true);
    private ActivityPronunciationBinding binding;
    private MediaPlayer congratulationAudioPlayer;
    private final Handler congratulationHandler;
    private Drawable gradientButtonBackground;
    private PronunciationInteractorInput interactor;
    private boolean micAnimationAmplitude;
    private ExoPlayer player;
    private final ActivityResultLauncher<String> requestPermissionLauncher;
    private PronunciationRouterInput router;
    private Animation scale;
    private boolean speechAnimationActive;
    private TextToSpeech textToSpeech;
    private final ActivityResultLauncher<Intent> wordsCollectionSelectorLauncher;
    private Drawable yellowButtonBackground;

    public PronunciationActivity() {
        ActivityResultLauncher<String> registerForActivityResult = registerForActivityResult(new ActivityResultContracts.RequestPermission(), new ActivityResultCallback() { // from class: com.lolaspeak.lolaspeak.modules.pronunciation.activity.PronunciationActivity$$ExternalSyntheticLambda9
            @Override // androidx.activity.result.ActivityResultCallback
            public final void onActivityResult(Object obj) {
                PronunciationActivity.requestPermissionLauncher$lambda$0(PronunciationActivity.this, ((Boolean) obj).booleanValue());
            }
        });
        Intrinsics.checkNotNullExpressionValue(registerForActivityResult, "registerForActivityResult(...)");
        this.requestPermissionLauncher = registerForActivityResult;
        ActivityResultLauncher<Intent> registerForActivityResult2 = registerForActivityResult(new ActivityResultContracts.StartActivityForResult(), new ActivityResultCallback() { // from class: com.lolaspeak.lolaspeak.modules.pronunciation.activity.PronunciationActivity$$ExternalSyntheticLambda10
            @Override // androidx.activity.result.ActivityResultCallback
            public final void onActivityResult(Object obj) {
                PronunciationActivity.wordsCollectionSelectorLauncher$lambda$0(PronunciationActivity.this, (ActivityResult) obj);
            }
        });
        Intrinsics.checkNotNullExpressionValue(registerForActivityResult2, "registerForActivityResult(...)");
        this.wordsCollectionSelectorLauncher = registerForActivityResult2;
        this.congratulationHandler = new Handler(Looper.getMainLooper());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void requestPermissionLauncher$lambda$0(PronunciationActivity pronunciationActivity, boolean z) {
        PronunciationInteractorInput pronunciationInteractorInput = null;
        if (z) {
            PronunciationInteractorInput pronunciationInteractorInput2 = pronunciationActivity.interactor;
            if (pronunciationInteractorInput2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("interactor");
            } else {
                pronunciationInteractorInput = pronunciationInteractorInput2;
            }
            pronunciationInteractorInput.initialize();
            return;
        }
        PronunciationInteractorInput pronunciationInteractorInput3 = pronunciationActivity.interactor;
        if (pronunciationInteractorInput3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
        } else {
            pronunciationInteractorInput = pronunciationInteractorInput3;
        }
        pronunciationInteractorInput.close();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void wordsCollectionSelectorLauncher$lambda$0(PronunciationActivity pronunciationActivity, ActivityResult activityResult) {
        if (activityResult.getResultCode() != -1 || activityResult.getData() == null) {
            return;
        }
        Intent data = activityResult.getData();
        Intrinsics.checkNotNull(data);
        int intExtra = data.getIntExtra("WORDS_USER_PACK_ID_EXTRA", 0);
        Intent data2 = activityResult.getData();
        Intrinsics.checkNotNull(data2);
        Serializable serializableExtra = data2.getSerializableExtra("WORDS_COLLECTION_KIND_EXTRA");
        PronunciationInteractorInput pronunciationInteractorInput = null;
        WordsCollectionKind wordsCollectionKind = serializableExtra instanceof WordsCollectionKind ? (WordsCollectionKind) serializableExtra : null;
        if (wordsCollectionKind != null) {
            PronunciationInteractorInput pronunciationInteractorInput2 = pronunciationActivity.interactor;
            if (pronunciationInteractorInput2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("interactor");
            } else {
                pronunciationInteractorInput = pronunciationInteractorInput2;
            }
            pronunciationInteractorInput.requestFavoritesAdd(wordsCollectionKind, intExtra);
        }
    }

    @Override // com.lolaspeak.lolaspeak.components.LocalizedActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ActivityPronunciationBinding inflate = ActivityPronunciationBinding.inflate(getLayoutInflater());
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        this.binding = inflate;
        if (inflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            inflate = null;
        }
        setContentView(inflate.getRoot());
        PronunciationConfigurator.INSTANCE.configure(this);
        configureView();
        checkPermission();
    }

    public final void configure(PronunciationInteractorInput interactor, PronunciationRouterInput router) {
        Intrinsics.checkNotNullParameter(interactor, "interactor");
        Intrinsics.checkNotNullParameter(router, "router");
        this.interactor = interactor;
        this.router = router;
    }

    private final void checkPermission() {
        this.requestPermissionLauncher.launch("android.permission.RECORD_AUDIO");
    }

    private final void configureView() {
        PronunciationActivity pronunciationActivity = this;
        this.yellowButtonBackground = BackgroundFactory.INSTANCE.primaryButton(pronunciationActivity, 36.0f, 2.0f);
        this.gradientButtonBackground = BackgroundFactory.INSTANCE.gradientButton(pronunciationActivity, 36.0f, 1.0f);
        ExoPlayer build = new ExoPlayer.Builder(pronunciationActivity).build();
        this.player = build;
        if (build != null) {
            build.setRepeatMode(1);
        }
        ExoPlayer exoPlayer = this.player;
        if (exoPlayer != null) {
            exoPlayer.setVolume(0.0f);
        }
        this.textToSpeech = new TextToSpeech(pronunciationActivity, new TextToSpeech.OnInitListener() { // from class: com.lolaspeak.lolaspeak.modules.pronunciation.activity.PronunciationActivity$$ExternalSyntheticLambda0
            @Override // android.speech.tts.TextToSpeech.OnInitListener
            public final void onInit(int i) {
                PronunciationActivity.configureView$lambda$0(PronunciationActivity.this, i);
            }
        });
        Animation loadAnimation = AnimationUtils.loadAnimation(pronunciationActivity, R.anim.pulse_animation);
        Intrinsics.checkNotNullExpressionValue(loadAnimation, "loadAnimation(...)");
        this.scale = loadAnimation;
        final ActivityPronunciationBinding activityPronunciationBinding = this.binding;
        if (activityPronunciationBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityPronunciationBinding = null;
        }
        Drawable segmentedProgressNormal$default = BackgroundFactory.segmentedProgressNormal$default(BackgroundFactory.INSTANCE, pronunciationActivity, 0.0f, 0.0f, 6, null);
        Drawable segmentedProgressCurrent$default = BackgroundFactory.segmentedProgressCurrent$default(BackgroundFactory.INSTANCE, pronunciationActivity, 0.0f, 0.0f, 6, null);
        activityPronunciationBinding.segmentedProgressBar.setNormalBackground(segmentedProgressNormal$default);
        activityPronunciationBinding.segmentedProgressBar.setCurrentBackground(segmentedProgressCurrent$default);
        activityPronunciationBinding.segmentedProgressBar.setPassedBackground(segmentedProgressCurrent$default);
        activityPronunciationBinding.closeButton.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.pronunciation.activity.PronunciationActivity$$ExternalSyntheticLambda17
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                PronunciationActivity.configureView$lambda$1$0(PronunciationActivity.this, view);
            }
        });
        activityPronunciationBinding.issueButton.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.pronunciation.activity.PronunciationActivity$$ExternalSyntheticLambda18
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                PronunciationActivity.configureView$lambda$1$1(PronunciationActivity.this, view);
            }
        });
        activityPronunciationBinding.phrasePager.setOffscreenPageLimit(1);
        activityPronunciationBinding.phrasePager.setUserInputEnabled(false);
        activityPronunciationBinding.phrasePager.setPageTransformer(new MarginPageTransformer((int) (16 * Resources.getSystem().getDisplayMetrics().density)));
        activityPronunciationBinding.phrasePager.registerOnPageChangeCallback(new ViewPager2.OnPageChangeCallback() { // from class: com.lolaspeak.lolaspeak.modules.pronunciation.activity.PronunciationActivity$configureView$2$3
            @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
            public void onPageSelected(int position) {
                PronunciationInteractorInput pronunciationInteractorInput;
                pronunciationInteractorInput = PronunciationActivity.this.interactor;
                if (pronunciationInteractorInput == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("interactor");
                    pronunciationInteractorInput = null;
                }
                pronunciationInteractorInput.setCurrentPhraseIndex(position);
            }
        });
        activityPronunciationBinding.bottomButtonsContainer.getLayoutTransition().enableTransitionType(4);
        activityPronunciationBinding.nextButton.setBackground(BackgroundFactory.primaryButton$default(BackgroundFactory.INSTANCE, pronunciationActivity, 0.0f, 0.0f, 6, null));
        activityPronunciationBinding.nextButton.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.pronunciation.activity.PronunciationActivity$$ExternalSyntheticLambda19
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                PronunciationActivity.configureView$lambda$1$2(PronunciationActivity.this, view);
            }
        });
        activityPronunciationBinding.prevButton.setBackground(BackgroundFactory.secondaryButton$default(BackgroundFactory.INSTANCE, pronunciationActivity, 0.0f, 0.0f, 6, null));
        activityPronunciationBinding.prevButton.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.pronunciation.activity.PronunciationActivity$$ExternalSyntheticLambda20
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                PronunciationActivity.configureView$lambda$1$3(PronunciationActivity.this, view);
            }
        });
        activityPronunciationBinding.recordButton.setBackground(this.yellowButtonBackground);
        activityPronunciationBinding.recordButton.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.pronunciation.activity.PronunciationActivity$$ExternalSyntheticLambda21
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                PronunciationActivity.configureView$lambda$1$4(PronunciationActivity.this, view);
            }
        });
        activityPronunciationBinding.recordButton.setOnTouchListener(new LongTapAndReleaseListener() { // from class: com.lolaspeak.lolaspeak.modules.pronunciation.activity.PronunciationActivity$configureView$2$7
            @Override // com.lolaspeak.lolaspeak.listeners.LongTapAndReleaseListener
            public void onActionStart() {
                PronunciationInteractorInput pronunciationInteractorInput;
                pronunciationInteractorInput = PronunciationActivity.this.interactor;
                if (pronunciationInteractorInput == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("interactor");
                    pronunciationInteractorInput = null;
                }
                pronunciationInteractorInput.startRecording();
            }

            @Override // com.lolaspeak.lolaspeak.listeners.LongTapAndReleaseListener
            public void onActionEnd() {
                PronunciationInteractorInput pronunciationInteractorInput;
                pronunciationInteractorInput = PronunciationActivity.this.interactor;
                if (pronunciationInteractorInput == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("interactor");
                    pronunciationInteractorInput = null;
                }
                pronunciationInteractorInput.stopCurrentRecording();
            }
        });
        activityPronunciationBinding.replayButtonPlay.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.pronunciation.activity.PronunciationActivity$$ExternalSyntheticLambda22
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                PronunciationActivity.configureView$lambda$1$5(PronunciationActivity.this, view);
            }
        });
        activityPronunciationBinding.replayButtonStop.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.pronunciation.activity.PronunciationActivity$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                PronunciationActivity.configureView$lambda$1$6(PronunciationActivity.this, view);
            }
        });
        activityPronunciationBinding.micAnimation.setAnimation("DancingDots_Black.json");
        activityPronunciationBinding.micAnimation.setRepeatMode(1);
        activityPronunciationBinding.micAnimation.setRepeatCount(-1);
        activityPronunciationBinding.micAnimation.addAnimatorListener(new Animator.AnimatorListener() { // from class: com.lolaspeak.lolaspeak.modules.pronunciation.activity.PronunciationActivity$configureView$2$10
            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationCancel(Animator animator) {
                Intrinsics.checkNotNullParameter(animator, "animator");
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                Intrinsics.checkNotNullParameter(animator, "animator");
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animator) {
                Intrinsics.checkNotNullParameter(animator, "animator");
            }

            @Override // android.animation.Animator.AnimatorListener
            public void onAnimationRepeat(Animator animator) {
                boolean z;
                boolean z2;
                Intrinsics.checkNotNullParameter(animator, "animator");
                z = PronunciationActivity.this.speechAnimationActive;
                if (z) {
                    activityPronunciationBinding.micAnimation.setAnimation("Amplitude_Black.json");
                } else {
                    activityPronunciationBinding.micAnimation.setAnimation("DancingDots_Black.json");
                }
                PronunciationActivity pronunciationActivity2 = PronunciationActivity.this;
                z2 = pronunciationActivity2.speechAnimationActive;
                pronunciationActivity2.micAnimationAmplitude = z2;
                activityPronunciationBinding.micAnimation.playAnimation();
            }
        });
        activityPronunciationBinding.micAnimation.playAnimation();
        activityPronunciationBinding.congratulationAnimation.setAnimation("Pronunciation_Congratulations.json");
        LottieAnimationView congratulationAnimation = activityPronunciationBinding.congratulationAnimation;
        Intrinsics.checkNotNullExpressionValue(congratulationAnimation, "congratulationAnimation");
        LottieAnimationView lottieAnimationView = congratulationAnimation;
        if (lottieAnimationView.isLaidOut() && !lottieAnimationView.isLayoutRequested()) {
            ViewGroup.LayoutParams layoutParams = lottieAnimationView.getLayoutParams();
            if (layoutParams != null) {
                ConstraintLayout.LayoutParams layoutParams2 = (ConstraintLayout.LayoutParams) layoutParams;
                layoutParams2.topMargin = MathKt.roundToInt((lottieAnimationView.getMeasuredHeight() * (-0.58d)) + UIHelper.dip2px(pronunciationActivity, 118.0f));
                lottieAnimationView.setLayoutParams(layoutParams2);
            } else {
                throw new NullPointerException("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
            }
        } else {
            lottieAnimationView.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: com.lolaspeak.lolaspeak.modules.pronunciation.activity.PronunciationActivity$configureView$lambda$1$$inlined$doOnLayout$1
                @Override // android.view.View.OnLayoutChangeListener
                public void onLayoutChange(View view, int left, int top, int right, int bottom, int oldLeft, int oldTop, int oldRight, int oldBottom) {
                    view.removeOnLayoutChangeListener(this);
                    ViewGroup.LayoutParams layoutParams3 = view.getLayoutParams();
                    if (layoutParams3 == null) {
                        throw new NullPointerException("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
                    }
                    ConstraintLayout.LayoutParams layoutParams4 = (ConstraintLayout.LayoutParams) layoutParams3;
                    layoutParams4.topMargin = MathKt.roundToInt((view.getMeasuredHeight() * (-0.58d)) + UIHelper.dip2px(PronunciationActivity.this, 118.0f));
                    view.setLayoutParams(layoutParams4);
                }
            });
        }
        activityPronunciationBinding.regularDifficultyView.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.pronunciation.activity.PronunciationActivity$$ExternalSyntheticLambda2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                PronunciationActivity.configureView$lambda$1$8(PronunciationActivity.this, view);
            }
        });
        activityPronunciationBinding.advancedDifficultyView.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.pronunciation.activity.PronunciationActivity$$ExternalSyntheticLambda3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                PronunciationActivity.configureView$lambda$1$9(PronunciationActivity.this, view);
            }
        });
        activityPronunciationBinding.wizardClose.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.pronunciation.activity.PronunciationActivity$$ExternalSyntheticLambda11
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                PronunciationActivity.configureView$lambda$1$10(PronunciationActivity.this, view);
            }
        });
        activityPronunciationBinding.wizardButton.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.pronunciation.activity.PronunciationActivity$$ExternalSyntheticLambda15
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                PronunciationActivity.configureView$lambda$1$11(PronunciationActivity.this, view);
            }
        });
        activityPronunciationBinding.wizardButton.setBackground(BackgroundFactory.INSTANCE.listItemNormal(pronunciationActivity, 16.0f, 1.0f));
        activityPronunciationBinding.detailsButton.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.pronunciation.activity.PronunciationActivity$$ExternalSyntheticLambda16
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                PronunciationActivity.configureView$lambda$1$12(ActivityPronunciationBinding.this, this, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void configureView$lambda$0(PronunciationActivity pronunciationActivity, int i) {
        TextToSpeech textToSpeech;
        if (i == -1 || (textToSpeech = pronunciationActivity.textToSpeech) == null) {
            return;
        }
        textToSpeech.setLanguage(Locale.US);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void configureView$lambda$1$0(PronunciationActivity pronunciationActivity, View view) {
        PronunciationInteractorInput pronunciationInteractorInput = pronunciationActivity.interactor;
        if (pronunciationInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            pronunciationInteractorInput = null;
        }
        pronunciationInteractorInput.requestClose();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void configureView$lambda$1$1(PronunciationActivity pronunciationActivity, View view) {
        PronunciationInteractorInput pronunciationInteractorInput = pronunciationActivity.interactor;
        if (pronunciationInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            pronunciationInteractorInput = null;
        }
        pronunciationInteractorInput.reportIssue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void configureView$lambda$1$2(PronunciationActivity pronunciationActivity, View view) {
        PronunciationInteractorInput pronunciationInteractorInput = pronunciationActivity.interactor;
        if (pronunciationInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            pronunciationInteractorInput = null;
        }
        pronunciationInteractorInput.requestNextPhrase();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void configureView$lambda$1$3(PronunciationActivity pronunciationActivity, View view) {
        PronunciationInteractorInput pronunciationInteractorInput = pronunciationActivity.interactor;
        if (pronunciationInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            pronunciationInteractorInput = null;
        }
        pronunciationInteractorInput.requestPrevPhrase();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void configureView$lambda$1$4(PronunciationActivity pronunciationActivity, View view) {
        PronunciationInteractorInput pronunciationInteractorInput = pronunciationActivity.interactor;
        if (pronunciationInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            pronunciationInteractorInput = null;
        }
        pronunciationInteractorInput.toggleRecording();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void configureView$lambda$1$5(PronunciationActivity pronunciationActivity, View view) {
        Intrinsics.checkNotNull(view);
        ViewExtKt.performHapticFeedback(view);
        PronunciationInteractorInput pronunciationInteractorInput = pronunciationActivity.interactor;
        if (pronunciationInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            pronunciationInteractorInput = null;
        }
        pronunciationInteractorInput.playRecordedAudio();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void configureView$lambda$1$6(PronunciationActivity pronunciationActivity, View view) {
        Intrinsics.checkNotNull(view);
        ViewExtKt.performHapticFeedback(view);
        PronunciationInteractorInput pronunciationInteractorInput = pronunciationActivity.interactor;
        if (pronunciationInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            pronunciationInteractorInput = null;
        }
        pronunciationInteractorInput.stopRecordedAudio();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void configureView$lambda$1$8(PronunciationActivity pronunciationActivity, View view) {
        Intrinsics.checkNotNull(view);
        ViewExtKt.performHapticFeedback(view);
        PronunciationInteractorInput pronunciationInteractorInput = pronunciationActivity.interactor;
        if (pronunciationInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            pronunciationInteractorInput = null;
        }
        pronunciationInteractorInput.requestDifficulty(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void configureView$lambda$1$9(PronunciationActivity pronunciationActivity, View view) {
        Intrinsics.checkNotNull(view);
        ViewExtKt.performHapticFeedback(view);
        PronunciationInteractorInput pronunciationInteractorInput = pronunciationActivity.interactor;
        if (pronunciationInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            pronunciationInteractorInput = null;
        }
        pronunciationInteractorInput.requestDifficulty(false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void configureView$lambda$1$10(PronunciationActivity pronunciationActivity, View view) {
        PronunciationInteractorInput pronunciationInteractorInput = pronunciationActivity.interactor;
        if (pronunciationInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            pronunciationInteractorInput = null;
        }
        pronunciationInteractorInput.requestDifficultyWizardClose();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void configureView$lambda$1$11(PronunciationActivity pronunciationActivity, View view) {
        PronunciationInteractorInput pronunciationInteractorInput = pronunciationActivity.interactor;
        if (pronunciationInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            pronunciationInteractorInput = null;
        }
        pronunciationInteractorInput.requestNormalDifficultyWizard();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void configureView$lambda$1$12(ActivityPronunciationBinding activityPronunciationBinding, PronunciationActivity pronunciationActivity, View view) {
        activityPronunciationBinding.detailsButton.clearAnimation();
        PronunciationInteractorInput pronunciationInteractorInput = pronunciationActivity.interactor;
        if (pronunciationInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            pronunciationInteractorInput = null;
        }
        pronunciationInteractorInput.requestPronunciationDetails();
    }

    @Override // com.lolaspeak.lolaspeak.modules.pronunciation.activity.PronunciationActivityInput
    public void displayTooDifficultWizard(boolean visible) {
        ActivityPronunciationBinding activityPronunciationBinding = this.binding;
        if (activityPronunciationBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityPronunciationBinding = null;
        }
        EdgeToEdgeConstraintLayout tooDifficultWizard = activityPronunciationBinding.tooDifficultWizard;
        Intrinsics.checkNotNullExpressionValue(tooDifficultWizard, "tooDifficultWizard");
        tooDifficultWizard.setVisibility(visible ? 0 : 8);
    }

    @Override // com.lolaspeak.lolaspeak.modules.pronunciation.activity.PronunciationActivityInput
    public void displayDetailsButton(boolean visible, boolean active) {
        ActivityPronunciationBinding activityPronunciationBinding = this.binding;
        ActivityPronunciationBinding activityPronunciationBinding2 = null;
        Animation animation = null;
        if (activityPronunciationBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityPronunciationBinding = null;
        }
        ImageButton detailsButton = activityPronunciationBinding.detailsButton;
        Intrinsics.checkNotNullExpressionValue(detailsButton, "detailsButton");
        detailsButton.setVisibility(visible ? 0 : 8);
        if (active) {
            ActivityPronunciationBinding activityPronunciationBinding3 = this.binding;
            if (activityPronunciationBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityPronunciationBinding3 = null;
            }
            ImageButton imageButton = activityPronunciationBinding3.detailsButton;
            Animation animation2 = this.scale;
            if (animation2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("scale");
            } else {
                animation = animation2;
            }
            imageButton.startAnimation(animation);
            return;
        }
        ActivityPronunciationBinding activityPronunciationBinding4 = this.binding;
        if (activityPronunciationBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            activityPronunciationBinding2 = activityPronunciationBinding4;
        }
        activityPronunciationBinding2.detailsButton.clearAnimation();
    }

    @Override // com.lolaspeak.lolaspeak.modules.pronunciation.activity.PronunciationActivityInput
    public void displayPronunciationDetails(String phraseText, int phraseId, String phraseTranscription, List<Float> pronunciationResults, int sensitivity, ArrayList<TranscriptionElement> transcriptionElements) {
        Intrinsics.checkNotNullParameter(phraseText, "phraseText");
        Intrinsics.checkNotNullParameter(phraseTranscription, "phraseTranscription");
        Intrinsics.checkNotNullParameter(pronunciationResults, "pronunciationResults");
        Intrinsics.checkNotNullParameter(transcriptionElements, "transcriptionElements");
        PronunciationRouterInput pronunciationRouterInput = this.router;
        if (pronunciationRouterInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("router");
            pronunciationRouterInput = null;
        }
        pronunciationRouterInput.openPronunciationDetails(phraseText, phraseId, phraseTranscription, pronunciationResults, sensitivity, transcriptionElements);
    }

    @Override // com.lolaspeak.lolaspeak.modules.pronunciation.activity.PronunciationActivityInput
    public void stopCongratulation() {
        this.congratulationHandler.removeCallbacksAndMessages(null);
        this.congratulationHandler.post(new Runnable() { // from class: com.lolaspeak.lolaspeak.modules.pronunciation.activity.PronunciationActivity$$ExternalSyntheticLambda14
            @Override // java.lang.Runnable
            public final void run() {
                PronunciationActivity.stopCongratulation$lambda$0(PronunciationActivity.this);
            }
        });
        try {
            MediaPlayer mediaPlayer = this.congratulationAudioPlayer;
            if (mediaPlayer != null) {
                mediaPlayer.stop();
            }
            MediaPlayer mediaPlayer2 = this.congratulationAudioPlayer;
            if (mediaPlayer2 != null) {
                mediaPlayer2.release();
            }
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void stopCongratulation$lambda$0(PronunciationActivity pronunciationActivity) {
        ActivityPronunciationBinding activityPronunciationBinding = pronunciationActivity.binding;
        ActivityPronunciationBinding activityPronunciationBinding2 = null;
        if (activityPronunciationBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityPronunciationBinding = null;
        }
        activityPronunciationBinding.congratulationAnimation.setVisibility(4);
        ActivityPronunciationBinding activityPronunciationBinding3 = pronunciationActivity.binding;
        if (activityPronunciationBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            activityPronunciationBinding2 = activityPronunciationBinding3;
        }
        activityPronunciationBinding2.congratulationAnimation.cancelAnimation();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final PronunciationPhrasesAdapter.ViewHolder getViewHolder(int position) {
        ActivityPronunciationBinding activityPronunciationBinding = this.binding;
        if (activityPronunciationBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityPronunciationBinding = null;
        }
        ViewPager2 phrasePager = activityPronunciationBinding.phrasePager;
        Intrinsics.checkNotNullExpressionValue(phrasePager, "phrasePager");
        View view = ViewGroupKt.get(phrasePager, 0);
        Intrinsics.checkNotNull(view, "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView");
        RecyclerView.ViewHolder findViewHolderForAdapterPosition = ((RecyclerView) view).findViewHolderForAdapterPosition(position);
        if (findViewHolderForAdapterPosition instanceof PronunciationPhrasesAdapter.ViewHolder) {
            return (PronunciationPhrasesAdapter.ViewHolder) findViewHolderForAdapterPosition;
        }
        return null;
    }

    @Override // com.lolaspeak.lolaspeak.modules.pronunciation.activity.PronunciationActivityInput
    public void displayRecognitionPhrase(String phrase, List<WordIndex> indices) {
        Intrinsics.checkNotNullParameter(phrase, "phrase");
        Intrinsics.checkNotNullParameter(indices, "indices");
        ActivityPronunciationBinding activityPronunciationBinding = this.binding;
        if (activityPronunciationBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityPronunciationBinding = null;
        }
        PronunciationPhrasesAdapter.ViewHolder viewHolder = getViewHolder(activityPronunciationBinding.phrasePager.getCurrentItem());
        if (viewHolder != null) {
            viewHolder.setRecognitionPhrase(phrase, indices);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.pronunciation.activity.PronunciationActivityInput
    public void displayFavoritesAdd(int phraseId, String phraseText, String translation, FavoritesWordsAddedSource wordsAddedSource, int packId, int episodeId, WordsCollectionKind wordsCollectionKind, int wordsUserPackId) {
        Intrinsics.checkNotNullParameter(phraseText, "phraseText");
        Intrinsics.checkNotNullParameter(translation, "translation");
        Intrinsics.checkNotNullParameter(wordsAddedSource, "wordsAddedSource");
        Intrinsics.checkNotNullParameter(wordsCollectionKind, "wordsCollectionKind");
        PronunciationRouterInput pronunciationRouterInput = this.router;
        if (pronunciationRouterInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("router");
            pronunciationRouterInput = null;
        }
        pronunciationRouterInput.openFavoritesAdd(phraseId, phraseText, translation, wordsAddedSource, packId, episodeId, wordsCollectionKind, wordsUserPackId);
    }

    @Override // com.lolaspeak.lolaspeak.modules.pronunciation.activity.PronunciationActivityInput
    public void displayWordsCollectionSelector() {
        PronunciationRouterInput pronunciationRouterInput = this.router;
        if (pronunciationRouterInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("router");
            pronunciationRouterInput = null;
        }
        pronunciationRouterInput.openWordsCollectionSelector(this.wordsCollectionSelectorLauncher);
    }

    @Override // com.lolaspeak.lolaspeak.modules.pronunciation.activity.PronunciationActivityInput
    public void stopVideo() {
        ExoPlayer exoPlayer = this.player;
        if (exoPlayer != null) {
            exoPlayer.clearVideoSurface();
        }
        ExoPlayer exoPlayer2 = this.player;
        if (exoPlayer2 != null) {
            exoPlayer2.stop();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.pronunciation.activity.PronunciationActivityInput
    public void playVideo(String coverVideo) {
        Intrinsics.checkNotNullParameter(coverVideo, "coverVideo");
        ActivityPronunciationBinding activityPronunciationBinding = this.binding;
        if (activityPronunciationBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityPronunciationBinding = null;
        }
        PronunciationPhrasesAdapter.ViewHolder viewHolder = getViewHolder(activityPronunciationBinding.phrasePager.getCurrentItem());
        TextureView videoTexture = viewHolder != null ? viewHolder.getVideoTexture() : null;
        if (videoTexture != null) {
            videoTexture.setVisibility(0);
            ExoPlayer exoPlayer = this.player;
            if (exoPlayer != null) {
                exoPlayer.setVideoTextureView(videoTexture);
            }
            ExoPlayer exoPlayer2 = this.player;
            if (exoPlayer2 != null) {
                exoPlayer2.setMediaItem(MediaItem.fromUri(Uri.parse(coverVideo)));
            }
            ExoPlayer exoPlayer3 = this.player;
            if (exoPlayer3 != null) {
                exoPlayer3.prepare();
            }
            ExoPlayer exoPlayer4 = this.player;
            if (exoPlayer4 != null) {
                exoPlayer4.play();
            }
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.pronunciation.activity.PronunciationActivityInput
    public void playLocalVideo(int index) {
        String uri = new Uri.Builder().scheme("android.resource").path(String.valueOf(index % 2 == 0 ? R.raw.video_mouth_even : R.raw.video_mouth_odd)).build().toString();
        Intrinsics.checkNotNullExpressionValue(uri, "toString(...)");
        playVideo(uri);
    }

    @Override // com.lolaspeak.lolaspeak.modules.pronunciation.activity.PronunciationActivityInput
    public void displayTapAndSpeakTooltip() {
        PronunciationActivity pronunciationActivity = this;
        PronunciationActivity pronunciationActivity2 = this;
        ActivityPronunciationBinding activityPronunciationBinding = this.binding;
        if (activityPronunciationBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityPronunciationBinding = null;
        }
        ImageButton recordButton = activityPronunciationBinding.recordButton;
        Intrinsics.checkNotNullExpressionValue(recordButton, "recordButton");
        new ModalTextTooltip(pronunciationActivity, pronunciationActivity2, recordButton, BalloonAlign.TOP, -2, ModalTextTooltip.HighlightShape.OVAL, ModalTextTooltip.AnchorActionType.CLICK, R.string.screen_pronunciation_tooltips_mic_tooltip).show();
    }

    @Override // com.lolaspeak.lolaspeak.modules.pronunciation.activity.PronunciationActivityInput
    public void displayFirstResultTooltips() {
        BuildersKt.launch(LifecycleOwnerKt.getLifecycleScope(this), null, null, new PronunciationActivity$displayFirstResultTooltips$1(this, null), 3, null);
    }

    @Override // com.lolaspeak.lolaspeak.modules.pronunciation.activity.PronunciationActivityInput
    public void displaySecondPhraseTooltips(boolean translationsEnabled) {
        BuildersKt.launch(LifecycleOwnerKt.getLifecycleScope(this), null, null, new PronunciationActivity$displaySecondPhraseTooltips$1(this, translationsEnabled, null), 3, null);
    }

    @Override // com.lolaspeak.lolaspeak.modules.pronunciation.activity.PronunciationActivityInput
    public void displayReplayButtonTooltip() {
        PronunciationActivity pronunciationActivity = this;
        PronunciationActivity pronunciationActivity2 = this;
        ActivityPronunciationBinding activityPronunciationBinding = this.binding;
        if (activityPronunciationBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityPronunciationBinding = null;
        }
        ImageButton replayButtonPlay = activityPronunciationBinding.replayButtonPlay;
        Intrinsics.checkNotNullExpressionValue(replayButtonPlay, "replayButtonPlay");
        new ModalTextTooltip(pronunciationActivity, pronunciationActivity2, replayButtonPlay, BalloonAlign.END, 200, ModalTextTooltip.HighlightShape.OVAL, ModalTextTooltip.AnchorActionType.CLICK, R.string.screen_pronunciation_tooltips_listen_record_tooltip).show();
    }

    @Override // com.lolaspeak.lolaspeak.modules.pronunciation.activity.PronunciationActivityInput
    public void releaseResources() {
        int itemCount = this.adapter.getItemCount();
        for (int i = 0; i < itemCount; i++) {
            PronunciationPhrasesAdapter.ViewHolder viewHolder = getViewHolder(i);
            if (viewHolder != null) {
                viewHolder.releaseResources();
            }
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        TextToSpeech textToSpeech = this.textToSpeech;
        if (textToSpeech != null) {
            textToSpeech.stop();
        }
        TextToSpeech textToSpeech2 = this.textToSpeech;
        if (textToSpeech2 != null) {
            textToSpeech2.shutdown();
        }
        this.textToSpeech = null;
        ExoPlayer exoPlayer = this.player;
        if (exoPlayer != null) {
            exoPlayer.stop();
        }
        ExoPlayer exoPlayer2 = this.player;
        if (exoPlayer2 != null) {
            exoPlayer2.release();
        }
        this.player = null;
        stopCongratulation();
    }

    @Override // com.lolaspeak.lolaspeak.modules.pronunciation.activity.PronunciationActivityInput
    public void close() {
        PronunciationRouterInput pronunciationRouterInput = this.router;
        if (pronunciationRouterInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("router");
            pronunciationRouterInput = null;
        }
        pronunciationRouterInput.close();
    }

    @Override // com.lolaspeak.lolaspeak.modules.pronunciation.activity.PronunciationActivityInput
    public void displayPhases(List<PronunciationPhraseItem> phrases, boolean translationsEnabled) {
        Intrinsics.checkNotNullParameter(phrases, "phrases");
        PronunciationPhrasesAdapter pronunciationPhrasesAdapter = new PronunciationPhrasesAdapter(phrases, translationsEnabled);
        this.adapter = pronunciationPhrasesAdapter;
        pronunciationPhrasesAdapter.setOnFavoritesClicked(new Function0() { // from class: com.lolaspeak.lolaspeak.modules.pronunciation.activity.PronunciationActivity$$ExternalSyntheticLambda4
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Unit displayPhases$lambda$0;
                displayPhases$lambda$0 = PronunciationActivity.displayPhases$lambda$0(PronunciationActivity.this);
                return displayPhases$lambda$0;
            }
        });
        this.adapter.setOnNativeSpeakerNormal(new Function0() { // from class: com.lolaspeak.lolaspeak.modules.pronunciation.activity.PronunciationActivity$$ExternalSyntheticLambda5
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Unit displayPhases$lambda$1;
                displayPhases$lambda$1 = PronunciationActivity.displayPhases$lambda$1(PronunciationActivity.this);
                return displayPhases$lambda$1;
            }
        });
        this.adapter.setOnNativeSpeakerSlow(new Function0() { // from class: com.lolaspeak.lolaspeak.modules.pronunciation.activity.PronunciationActivity$$ExternalSyntheticLambda6
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Unit displayPhases$lambda$2;
                displayPhases$lambda$2 = PronunciationActivity.displayPhases$lambda$2(PronunciationActivity.this);
                return displayPhases$lambda$2;
            }
        });
        this.adapter.setOnTranslationViewed(new Function0() { // from class: com.lolaspeak.lolaspeak.modules.pronunciation.activity.PronunciationActivity$$ExternalSyntheticLambda7
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Unit displayPhases$lambda$3;
                displayPhases$lambda$3 = PronunciationActivity.displayPhases$lambda$3(PronunciationActivity.this);
                return displayPhases$lambda$3;
            }
        });
        this.adapter.setOnWordClicked(new Function1() { // from class: com.lolaspeak.lolaspeak.modules.pronunciation.activity.PronunciationActivity$$ExternalSyntheticLambda8
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit displayPhases$lambda$4;
                displayPhases$lambda$4 = PronunciationActivity.displayPhases$lambda$4(PronunciationActivity.this, (String) obj);
                return displayPhases$lambda$4;
            }
        });
        ActivityPronunciationBinding activityPronunciationBinding = this.binding;
        if (activityPronunciationBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityPronunciationBinding = null;
        }
        activityPronunciationBinding.phrasePager.setAdapter(this.adapter);
        ActivityPronunciationBinding activityPronunciationBinding2 = this.binding;
        if (activityPronunciationBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityPronunciationBinding2 = null;
        }
        SegmentedProgressBar segmentedProgressBar = activityPronunciationBinding2.segmentedProgressBar;
        Intrinsics.checkNotNullExpressionValue(segmentedProgressBar, "segmentedProgressBar");
        SegmentedProgressBar.initialize$default(segmentedProgressBar, phrases.size(), 0, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit displayPhases$lambda$0(PronunciationActivity pronunciationActivity) {
        PronunciationInteractorInput pronunciationInteractorInput = pronunciationActivity.interactor;
        if (pronunciationInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            pronunciationInteractorInput = null;
        }
        pronunciationInteractorInput.requestWordsCollectionSelector();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit displayPhases$lambda$1(PronunciationActivity pronunciationActivity) {
        PronunciationInteractorInput pronunciationInteractorInput = pronunciationActivity.interactor;
        if (pronunciationInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            pronunciationInteractorInput = null;
        }
        pronunciationInteractorInput.onNativeSpeakerNormal();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit displayPhases$lambda$2(PronunciationActivity pronunciationActivity) {
        PronunciationInteractorInput pronunciationInteractorInput = pronunciationActivity.interactor;
        if (pronunciationInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            pronunciationInteractorInput = null;
        }
        pronunciationInteractorInput.onNativeSpeakerSlow();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit displayPhases$lambda$3(PronunciationActivity pronunciationActivity) {
        PronunciationInteractorInput pronunciationInteractorInput = pronunciationActivity.interactor;
        if (pronunciationInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            pronunciationInteractorInput = null;
        }
        pronunciationInteractorInput.onTranslationViewed();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit displayPhases$lambda$4(PronunciationActivity pronunciationActivity, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        PronunciationInteractorInput pronunciationInteractorInput = pronunciationActivity.interactor;
        if (pronunciationInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            pronunciationInteractorInput = null;
        }
        pronunciationInteractorInput.onWordClicked(it);
        return Unit.INSTANCE;
    }

    @Override // com.lolaspeak.lolaspeak.modules.pronunciation.activity.PronunciationActivityInput
    public void stopNativeSpeakerPlayer() {
        int itemCount = this.adapter.getItemCount();
        for (int i = 0; i < itemCount; i++) {
            PronunciationPhrasesAdapter.ViewHolder viewHolder = getViewHolder(i);
            if (viewHolder != null) {
                viewHolder.stopAudioPlayer();
            }
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.pronunciation.activity.PronunciationActivityInput
    public void displayRecognitionResult(ProcessedPronunciationResult recognitionResult) {
        Intrinsics.checkNotNullParameter(recognitionResult, "recognitionResult");
        ActivityPronunciationBinding activityPronunciationBinding = this.binding;
        if (activityPronunciationBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityPronunciationBinding = null;
        }
        PronunciationPhrasesAdapter.ViewHolder viewHolder = getViewHolder(activityPronunciationBinding.phrasePager.getCurrentItem());
        if (viewHolder != null) {
            viewHolder.setTranscriptionResult(recognitionResult);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.pronunciation.activity.PronunciationActivityInput
    public void displayInitialState() {
        ActivityPronunciationBinding activityPronunciationBinding = this.binding;
        if (activityPronunciationBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityPronunciationBinding = null;
        }
        ImageButton recordButton = activityPronunciationBinding.recordButton;
        Intrinsics.checkNotNullExpressionValue(recordButton, "recordButton");
        ViewExtKt.performHapticFeedback(recordButton);
        activityPronunciationBinding.scalingAmplitudeCirclesView.stopAnimation();
        activityPronunciationBinding.micAnimation.setVisibility(4);
        activityPronunciationBinding.recordButton.setImageResource(R.drawable.ic_mic);
        activityPronunciationBinding.recordButton.setBackground(this.yellowButtonBackground);
        activityPronunciationBinding.recordButtonProgress.setVisibility(4);
        setPronunciationCardSoundsEnabled(true);
        FrameLayout nextButton = activityPronunciationBinding.nextButton;
        Intrinsics.checkNotNullExpressionValue(nextButton, "nextButton");
        ViewGroupExtKt.setGroupEnabled(nextButton, false);
        activityPronunciationBinding.prevButton.setEnabled(true);
    }

    @Override // com.lolaspeak.lolaspeak.modules.pronunciation.activity.PronunciationActivityInput
    public void displayStoppedState() {
        ActivityPronunciationBinding activityPronunciationBinding = this.binding;
        if (activityPronunciationBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityPronunciationBinding = null;
        }
        ImageButton recordButton = activityPronunciationBinding.recordButton;
        Intrinsics.checkNotNullExpressionValue(recordButton, "recordButton");
        ViewExtKt.performHapticFeedback(recordButton);
        activityPronunciationBinding.scalingAmplitudeCirclesView.stopAnimation();
        activityPronunciationBinding.micAnimation.setVisibility(4);
        activityPronunciationBinding.recordButton.setImageResource(R.drawable.ic_arrow_undo_black);
        activityPronunciationBinding.recordButton.setBackground(this.gradientButtonBackground);
        activityPronunciationBinding.recordButtonProgress.setVisibility(4);
        setPronunciationCardSoundsEnabled(true);
        FrameLayout nextButton = activityPronunciationBinding.nextButton;
        Intrinsics.checkNotNullExpressionValue(nextButton, "nextButton");
        ViewGroupExtKt.setGroupEnabled(nextButton, true);
        activityPronunciationBinding.prevButton.setEnabled(true);
    }

    @Override // com.lolaspeak.lolaspeak.modules.pronunciation.activity.PronunciationActivityInput
    public void setPronunciationCardSoundsEnabled(boolean value) {
        TextToSpeech textToSpeech;
        int itemCount = this.adapter.getItemCount();
        for (int i = 0; i < itemCount; i++) {
            PronunciationPhrasesAdapter.ViewHolder viewHolder = getViewHolder(i);
            if (viewHolder != null) {
                viewHolder.setPronunciationCardSoundsEnabled(value);
            }
        }
        if (value || (textToSpeech = this.textToSpeech) == null) {
            return;
        }
        textToSpeech.stop();
    }

    @Override // com.lolaspeak.lolaspeak.modules.pronunciation.activity.PronunciationActivityInput
    public void setActivityResult(int pronunciationScore, int completedCount) {
        Intent intent = new Intent();
        intent.putExtra("PRONUNCIATION_SCORE_EXTRA", pronunciationScore);
        intent.putExtra(COMPLETED_PHRASES_COUNT_EXTRA, completedCount);
        setResult(-1, intent);
    }

    @Override // com.lolaspeak.lolaspeak.modules.pronunciation.activity.PronunciationActivityInput
    public void displayScrollProgress(int progress) {
        ActivityPronunciationBinding activityPronunciationBinding = this.binding;
        if (activityPronunciationBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityPronunciationBinding = null;
        }
        activityPronunciationBinding.segmentedProgressBar.setProgress(progress);
    }

    @Override // com.lolaspeak.lolaspeak.modules.pronunciation.activity.PronunciationActivityInput
    public void displayNextPhrase() {
        ActivityPronunciationBinding activityPronunciationBinding = this.binding;
        if (activityPronunciationBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityPronunciationBinding = null;
        }
        ViewPager2 viewPager2 = activityPronunciationBinding.phrasePager;
        viewPager2.setCurrentItem(viewPager2.getCurrentItem() + 1);
    }

    @Override // com.lolaspeak.lolaspeak.modules.pronunciation.activity.PronunciationActivityInput
    public void displayPrevPhrase() {
        ActivityPronunciationBinding activityPronunciationBinding = this.binding;
        if (activityPronunciationBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityPronunciationBinding = null;
        }
        activityPronunciationBinding.phrasePager.setCurrentItem(r1.getCurrentItem() - 1);
    }

    @Override // com.lolaspeak.lolaspeak.modules.pronunciation.activity.PronunciationActivityInput
    public void displayNextButtonText(boolean isLast) {
        ActivityPronunciationBinding activityPronunciationBinding = null;
        if (isLast) {
            ActivityPronunciationBinding activityPronunciationBinding2 = this.binding;
            if (activityPronunciationBinding2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                activityPronunciationBinding = activityPronunciationBinding2;
            }
            activityPronunciationBinding.nextButtonText.setText(R.string.screen_practice_modal_exit_button_close);
            return;
        }
        ActivityPronunciationBinding activityPronunciationBinding3 = this.binding;
        if (activityPronunciationBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            activityPronunciationBinding = activityPronunciationBinding3;
        }
        activityPronunciationBinding.nextButtonText.setText(R.string.screen_practice_guide_control_next);
    }

    @Override // com.lolaspeak.lolaspeak.modules.pronunciation.activity.PronunciationActivityInput
    public void displayBottomButtons(boolean isFirst) {
        int dip2px = UIHelper.dip2px(this, 10.0f);
        ActivityPronunciationBinding activityPronunciationBinding = this.binding;
        if (activityPronunciationBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityPronunciationBinding = null;
        }
        if (isFirst) {
            FrameLayout nextButton = activityPronunciationBinding.nextButton;
            Intrinsics.checkNotNullExpressionValue(nextButton, "nextButton");
            FrameLayout frameLayout = nextButton;
            ViewGroup.LayoutParams layoutParams = frameLayout.getLayoutParams();
            if (layoutParams == null) {
                throw new NullPointerException("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
            }
            ConstraintLayout.LayoutParams layoutParams2 = (ConstraintLayout.LayoutParams) layoutParams;
            ConstraintLayout.LayoutParams layoutParams3 = layoutParams2;
            layoutParams3.startToStart = activityPronunciationBinding.bottomButtonsContainer.getId();
            layoutParams3.setMarginStart(0);
            frameLayout.setLayoutParams(layoutParams2);
            activityPronunciationBinding.prevButton.setAlpha(0.0f);
            FrameLayout prevButton = activityPronunciationBinding.prevButton;
            Intrinsics.checkNotNullExpressionValue(prevButton, "prevButton");
            FrameLayout frameLayout2 = prevButton;
            ViewGroup.LayoutParams layoutParams4 = frameLayout2.getLayoutParams();
            if (layoutParams4 == null) {
                throw new NullPointerException("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
            }
            ConstraintLayout.LayoutParams layoutParams5 = (ConstraintLayout.LayoutParams) layoutParams4;
            ConstraintLayout.LayoutParams layoutParams6 = layoutParams5;
            layoutParams6.endToEnd = activityPronunciationBinding.bottomButtonsContainer.getId();
            layoutParams6.setMarginEnd(0);
            frameLayout2.setLayoutParams(layoutParams5);
            return;
        }
        FrameLayout nextButton2 = activityPronunciationBinding.nextButton;
        Intrinsics.checkNotNullExpressionValue(nextButton2, "nextButton");
        FrameLayout frameLayout3 = nextButton2;
        ViewGroup.LayoutParams layoutParams7 = frameLayout3.getLayoutParams();
        if (layoutParams7 == null) {
            throw new NullPointerException("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        }
        ConstraintLayout.LayoutParams layoutParams8 = (ConstraintLayout.LayoutParams) layoutParams7;
        ConstraintLayout.LayoutParams layoutParams9 = layoutParams8;
        layoutParams9.startToStart = activityPronunciationBinding.bottomButtonsGuideLine.getId();
        layoutParams9.setMarginStart(dip2px);
        frameLayout3.setLayoutParams(layoutParams8);
        activityPronunciationBinding.prevButton.setAlpha(1.0f);
        FrameLayout prevButton2 = activityPronunciationBinding.prevButton;
        Intrinsics.checkNotNullExpressionValue(prevButton2, "prevButton");
        FrameLayout frameLayout4 = prevButton2;
        ViewGroup.LayoutParams layoutParams10 = frameLayout4.getLayoutParams();
        if (layoutParams10 == null) {
            throw new NullPointerException("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        }
        ConstraintLayout.LayoutParams layoutParams11 = (ConstraintLayout.LayoutParams) layoutParams10;
        ConstraintLayout.LayoutParams layoutParams12 = layoutParams11;
        layoutParams12.endToEnd = activityPronunciationBinding.bottomButtonsGuideLine.getId();
        layoutParams12.setMarginEnd(dip2px);
        frameLayout4.setLayoutParams(layoutParams11);
    }

    @Override // com.lolaspeak.lolaspeak.modules.pronunciation.activity.PronunciationActivityInput
    public void textToSpeech(String word) {
        Intrinsics.checkNotNullParameter(word, "word");
        TextToSpeech textToSpeech = this.textToSpeech;
        if (textToSpeech != null) {
            textToSpeech.speak(word, 0, null, UUID.randomUUID().toString());
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.pronunciation.activity.PronunciationActivityInput
    public void displayCongratulation(int progressDelta) {
        long j = (progressDelta * 1500) / 100;
        this.congratulationHandler.postDelayed(new Runnable() { // from class: com.lolaspeak.lolaspeak.modules.pronunciation.activity.PronunciationActivity$$ExternalSyntheticLambda12
            @Override // java.lang.Runnable
            public final void run() {
                PronunciationActivity.displayCongratulation$lambda$0(PronunciationActivity.this);
            }
        }, j);
        this.congratulationHandler.postDelayed(new Runnable() { // from class: com.lolaspeak.lolaspeak.modules.pronunciation.activity.PronunciationActivity$$ExternalSyntheticLambda13
            @Override // java.lang.Runnable
            public final void run() {
                PronunciationActivity.displayCongratulation$lambda$1(PronunciationActivity.this);
            }
        }, j + 200);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void displayCongratulation$lambda$0(PronunciationActivity pronunciationActivity) {
        MediaPlayer create = MediaPlayer.create(pronunciationActivity, R.raw.pronunciation_success);
        pronunciationActivity.congratulationAudioPlayer = create;
        Intrinsics.checkNotNull(create);
        create.setVolume(0.1f, 0.1f);
        MediaPlayer mediaPlayer = pronunciationActivity.congratulationAudioPlayer;
        Intrinsics.checkNotNull(mediaPlayer);
        mediaPlayer.start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void displayCongratulation$lambda$1(PronunciationActivity pronunciationActivity) {
        ActivityPronunciationBinding activityPronunciationBinding = pronunciationActivity.binding;
        ActivityPronunciationBinding activityPronunciationBinding2 = null;
        if (activityPronunciationBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityPronunciationBinding = null;
        }
        activityPronunciationBinding.congratulationAnimation.setVisibility(0);
        ActivityPronunciationBinding activityPronunciationBinding3 = pronunciationActivity.binding;
        if (activityPronunciationBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            activityPronunciationBinding2 = activityPronunciationBinding3;
        }
        activityPronunciationBinding2.congratulationAnimation.playAnimation();
    }

    @Override // com.lolaspeak.lolaspeak.modules.pronunciation.activity.PronunciationActivityInput
    public void displayIssueReportModal(int phraseId) {
        PronunciationRouterInput pronunciationRouterInput = this.router;
        if (pronunciationRouterInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("router");
            pronunciationRouterInput = null;
        }
        pronunciationRouterInput.openIssueReportModal(phraseId);
    }

    @Override // com.lolaspeak.lolaspeak.modules.pronunciation.activity.PronunciationActivityInput
    public void displayDifficulty(boolean isBeginnerModel) {
        ActivityPronunciationBinding activityPronunciationBinding = this.binding;
        if (activityPronunciationBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityPronunciationBinding = null;
        }
        if (isBeginnerModel) {
            activityPronunciationBinding.regularDifficultyView.setTextColor(getColor(R.color.interface_int02));
            PronunciationActivity pronunciationActivity = this;
            activityPronunciationBinding.regularDifficultyView.setBackground(BackgroundFactory.INSTANCE.listItemSelected(pronunciationActivity, 16.0f, 1.0f));
            activityPronunciationBinding.advancedDifficultyView.setTextColor(getColor(R.color.interface_int03));
            activityPronunciationBinding.advancedDifficultyView.setBackground(BackgroundFactory.INSTANCE.listItemNormal(pronunciationActivity, 16.0f, 1.0f));
            return;
        }
        activityPronunciationBinding.regularDifficultyView.setTextColor(getColor(R.color.interface_int03));
        PronunciationActivity pronunciationActivity2 = this;
        activityPronunciationBinding.regularDifficultyView.setBackground(BackgroundFactory.INSTANCE.listItemNormal(pronunciationActivity2, 16.0f, 1.0f));
        activityPronunciationBinding.advancedDifficultyView.setTextColor(getColor(R.color.interface_int02));
        activityPronunciationBinding.advancedDifficultyView.setBackground(BackgroundFactory.INSTANCE.listItemSelected(pronunciationActivity2, 16.0f, 1.0f));
    }

    @Override // com.lolaspeak.lolaspeak.modules.pronunciation.activity.PronunciationActivityInput
    public void displayRecordingState() {
        ActivityPronunciationBinding activityPronunciationBinding = this.binding;
        if (activityPronunciationBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityPronunciationBinding = null;
        }
        ImageButton recordButton = activityPronunciationBinding.recordButton;
        Intrinsics.checkNotNullExpressionValue(recordButton, "recordButton");
        ViewExtKt.performHapticFeedback(recordButton);
        activityPronunciationBinding.scalingAmplitudeCirclesView.startAnimation();
        activityPronunciationBinding.micAnimation.setVisibility(0);
        activityPronunciationBinding.recordButton.setImageResource(R.color.transparent);
        activityPronunciationBinding.recordButton.setBackground(this.gradientButtonBackground);
        activityPronunciationBinding.recordButtonProgress.setVisibility(4);
        setPronunciationCardSoundsEnabled(false);
        hideResults();
        FrameLayout nextButton = activityPronunciationBinding.nextButton;
        Intrinsics.checkNotNullExpressionValue(nextButton, "nextButton");
        ViewGroupExtKt.setGroupEnabled(nextButton, false);
        activityPronunciationBinding.prevButton.setEnabled(false);
    }

    private final void hideResults() {
        hideReplayButtonPlay();
        hideReplayButtonStop();
        ActivityPronunciationBinding activityPronunciationBinding = this.binding;
        if (activityPronunciationBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityPronunciationBinding = null;
        }
        PronunciationPhrasesAdapter.ViewHolder viewHolder = getViewHolder(activityPronunciationBinding.phrasePager.getCurrentItem());
        if (viewHolder != null) {
            viewHolder.clearTranscriptionFormatting();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.pronunciation.activity.PronunciationActivityInput
    public void displayRecognitionState() {
        ActivityPronunciationBinding activityPronunciationBinding = this.binding;
        if (activityPronunciationBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityPronunciationBinding = null;
        }
        ImageButton recordButton = activityPronunciationBinding.recordButton;
        Intrinsics.checkNotNullExpressionValue(recordButton, "recordButton");
        ViewExtKt.performHapticFeedback(recordButton);
        activityPronunciationBinding.scalingAmplitudeCirclesView.stopAnimation();
        activityPronunciationBinding.micAnimation.setVisibility(4);
        activityPronunciationBinding.recordButton.setImageResource(R.color.transparent);
        activityPronunciationBinding.recordButton.setBackground(this.gradientButtonBackground);
        activityPronunciationBinding.recordButtonProgress.setVisibility(0);
        clearRecognitionPhraseFormatting();
        FrameLayout nextButton = activityPronunciationBinding.nextButton;
        Intrinsics.checkNotNullExpressionValue(nextButton, "nextButton");
        ViewGroupExtKt.setGroupEnabled(nextButton, false);
        activityPronunciationBinding.prevButton.setEnabled(false);
    }

    private final void clearRecognitionPhraseFormatting() {
        int itemCount = this.adapter.getItemCount();
        for (int i = 0; i < itemCount; i++) {
            PronunciationPhrasesAdapter.ViewHolder viewHolder = getViewHolder(i);
            if (viewHolder != null) {
                viewHolder.clearRecognitionPhraseFormatting();
            }
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.pronunciation.activity.PronunciationActivityInput
    public void displayScoreResult(int score, int previousScore) {
        int abs = (Math.abs(score - previousScore) * 1500) / 100;
        ActivityPronunciationBinding activityPronunciationBinding = this.binding;
        if (activityPronunciationBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityPronunciationBinding = null;
        }
        PronunciationPhrasesAdapter.ViewHolder viewHolder = getViewHolder(activityPronunciationBinding.phrasePager.getCurrentItem());
        if (viewHolder != null) {
            viewHolder.showPronunciationProgress(score, abs);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.pronunciation.activity.PronunciationActivityInput
    public void displayUserIsSpeaking(boolean value) {
        this.speechAnimationActive = value;
        if (!value || this.micAnimationAmplitude) {
            return;
        }
        this.micAnimationAmplitude = true;
        ActivityPronunciationBinding activityPronunciationBinding = this.binding;
        ActivityPronunciationBinding activityPronunciationBinding2 = null;
        if (activityPronunciationBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityPronunciationBinding = null;
        }
        activityPronunciationBinding.micAnimation.setAnimation("Amplitude_Black.json");
        ActivityPronunciationBinding activityPronunciationBinding3 = this.binding;
        if (activityPronunciationBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            activityPronunciationBinding2 = activityPronunciationBinding3;
        }
        activityPronunciationBinding2.micAnimation.playAnimation();
    }

    @Override // com.lolaspeak.lolaspeak.modules.pronunciation.activity.PronunciationActivityInput
    public void displayUserSpeechAmplitude(int value) {
        ActivityPronunciationBinding activityPronunciationBinding = this.binding;
        if (activityPronunciationBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityPronunciationBinding = null;
        }
        activityPronunciationBinding.scalingAmplitudeCirclesView.setAmplitude(value);
    }

    @Override // com.lolaspeak.lolaspeak.modules.pronunciation.activity.PronunciationActivityInput
    public void displayReplayButtonPlay() {
        ActivityPronunciationBinding activityPronunciationBinding = this.binding;
        if (activityPronunciationBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityPronunciationBinding = null;
        }
        activityPronunciationBinding.replayButtonPlay.setVisibility(0);
    }

    @Override // com.lolaspeak.lolaspeak.modules.pronunciation.activity.PronunciationActivityInput
    public void hideReplayButtonPlay() {
        ActivityPronunciationBinding activityPronunciationBinding = this.binding;
        if (activityPronunciationBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityPronunciationBinding = null;
        }
        activityPronunciationBinding.replayButtonPlay.setVisibility(8);
    }

    @Override // com.lolaspeak.lolaspeak.modules.pronunciation.activity.PronunciationActivityInput
    public void displayReplayButtonStop() {
        ActivityPronunciationBinding activityPronunciationBinding = this.binding;
        if (activityPronunciationBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityPronunciationBinding = null;
        }
        activityPronunciationBinding.replayButtonStop.setVisibility(0);
    }

    @Override // com.lolaspeak.lolaspeak.modules.pronunciation.activity.PronunciationActivityInput
    public void hideReplayButtonStop() {
        ActivityPronunciationBinding activityPronunciationBinding = this.binding;
        if (activityPronunciationBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityPronunciationBinding = null;
        }
        activityPronunciationBinding.replayButtonStop.setVisibility(8);
    }

    @Override // com.lolaspeak.lolaspeak.modules.pronunciation.activity.PronunciationActivityInput
    public void showLoader() {
        ActivityPronunciationBinding activityPronunciationBinding = this.binding;
        if (activityPronunciationBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityPronunciationBinding = null;
        }
        activityPronunciationBinding.loader.setVisibility(0);
    }

    @Override // com.lolaspeak.lolaspeak.modules.pronunciation.activity.PronunciationActivityInput
    public void hideLoader() {
        ActivityPronunciationBinding activityPronunciationBinding = this.binding;
        if (activityPronunciationBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityPronunciationBinding = null;
        }
        activityPronunciationBinding.loader.setVisibility(8);
    }
}
