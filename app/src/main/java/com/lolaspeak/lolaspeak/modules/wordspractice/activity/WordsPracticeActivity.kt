package com.lolaspeak.lolaspeak.modules.wordspractice.activity;

import android.content.Intent;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.media.MediaPlayer;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.speech.tts.TextToSpeech;
import android.speech.tts.UtteranceProgressListener;
import android.speech.tts.Voice;
import android.view.View;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.activity.OnBackPressedCallback;
import androidx.activity.result.ActivityResult;
import androidx.activity.result.ActivityResultCallback;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.ViewGroupKt;
import androidx.credentials.exceptions.publickeycredential.DomExceptionUtils;
import androidx.fragment.app.FragmentResultListener;
import androidx.media3.common.MediaItem;
import androidx.media3.common.MimeTypes;
import androidx.media3.common.Player;
import androidx.media3.exoplayer.ExoPlayer;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.MarginPageTransformer;
import androidx.viewpager2.widget.ViewPager2;
import com.lolaspeak.lolaspeak.R;
import com.lolaspeak.lolaspeak.components.BitmapShaderTextView;
import com.lolaspeak.lolaspeak.components.EdgeToEdgeConstraintLayout;
import com.lolaspeak.lolaspeak.components.LocalizedActivity;
import com.lolaspeak.lolaspeak.components.LockedContentHint;
import com.lolaspeak.lolaspeak.components.PracticeCounterComponent;
import com.lolaspeak.lolaspeak.components.SegmentedProgressBar;
import com.lolaspeak.lolaspeak.databinding.ActivityWordsPracticeBinding;
import com.lolaspeak.lolaspeak.extensions.ViewExtKt;
import com.lolaspeak.lolaspeak.helpers.BackgroundFactory;
import com.lolaspeak.lolaspeak.helpers.UIHelper;
import com.lolaspeak.lolaspeak.modules.wordspractice.WordsPracticeConfigurator;
import com.lolaspeak.lolaspeak.modules.wordspractice.adapters.WordsPracticeItemsAdapter;
import com.lolaspeak.lolaspeak.modules.wordspractice.adapters.viewholders.SpeakItemViewHolder;
import com.lolaspeak.lolaspeak.modules.wordspractice.interactor.WordsPracticeInteractorInput;
import com.lolaspeak.lolaspeak.modules.wordspractice.model.WordAudioItem;
import com.lolaspeak.lolaspeak.modules.wordspractice.model.WordsPracticeItem;
import com.lolaspeak.lolaspeak.modules.wordspractice.model.WordsPracticeItemResult;
import com.lolaspeak.lolaspeak.modules.wordspractice.router.WordsPracticeRouterInput;
import com.lolaspeak.lolaspeak.modules.wordsreward.activity.WordsRewardActivity;
import com.lolaspeak.lolaspeak.networking.model.grammar.GrammarNextPractice;
import com.lolaspeak.lolaspeak.networking.model.practice.WordIndex;
import com.permissionx.guolindev.PermissionX;
import com.permissionx.guolindev.callback.ExplainReasonCallback;
import com.permissionx.guolindev.callback.RequestCallback;
import com.permissionx.guolindev.request.ExplainScope;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;

/* compiled from: WordsPracticeActivity.kt */
@Metadata(d1 = {"\u0000\u009c\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b!\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 r2\u00020\u00012\u00020\u0002:\u0001rB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0012\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001eH\u0014J\u0016\u0010\u001f\u001a\u00020\u001c2\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bJ\b\u0010 \u001a\u00020\u001cH\u0003J\b\u0010!\u001a\u00020\u001cH\u0002J$\u0010\"\u001a\u00020\u001c2\u0006\u0010#\u001a\u00020$2\u0012\u0010%\u001a\u000e\u0012\u0004\u0012\u00020'\u0012\u0004\u0012\u00020\u001c0&H\u0002J\b\u0010(\u001a\u00020\u001cH\u0016J\b\u0010)\u001a\u00020\u001cH\u0014J\b\u0010*\u001a\u00020\u001cH\u0016J\b\u0010+\u001a\u00020\u001cH\u0016J\b\u0010,\u001a\u00020\u001cH\u0016J\u0016\u0010-\u001a\u00020\u001c2\f\u0010.\u001a\b\u0012\u0004\u0012\u0002000/H\u0016J\b\u00101\u001a\u00020\u001cH\u0016J\b\u00102\u001a\u00020\u001cH\u0016J\u0012\u00103\u001a\u0004\u0018\u0001042\u0006\u00105\u001a\u000206H\u0002J\u0012\u00107\u001a\u0004\u0018\u0001082\u0006\u00105\u001a\u000206H\u0002J\u0010\u00109\u001a\u00020\u001c2\u0006\u0010:\u001a\u000206H\u0016J\u0010\u0010;\u001a\u00020\u001c2\u0006\u0010:\u001a\u000206H\u0016J \u0010<\u001a\u00020\u001c2\u0006\u0010=\u001a\u0002062\u0006\u0010>\u001a\u00020$2\u0006\u0010?\u001a\u00020$H\u0016J\u0010\u0010@\u001a\u00020\u001c2\u0006\u0010=\u001a\u000206H\u0016J\u0010\u0010A\u001a\u00020\u001c2\u0006\u0010B\u001a\u00020'H\u0016J\u0018\u0010C\u001a\u00020\u001c2\u0006\u0010B\u001a\u00020'2\u0006\u0010D\u001a\u00020'H\u0016J\u0010\u0010E\u001a\u00020\u001c2\u0006\u0010F\u001a\u00020$H\u0016J\u0010\u0010G\u001a\u00020\u001c2\u0006\u0010H\u001a\u00020$H\u0016J\b\u0010I\u001a\u00020\u001cH\u0016J\u0010\u0010J\u001a\u00020\u001c2\u0006\u0010B\u001a\u00020'H\u0016J6\u0010K\u001a\u00020\u001c2\f\u0010L\u001a\b\u0012\u0004\u0012\u0002060/2\u0006\u0010M\u001a\u0002062\u0006\u0010N\u001a\u0002062\u0006\u0010O\u001a\u0002062\u0006\u0010P\u001a\u000206H\u0016J\u0018\u0010Q\u001a\u00020\u001c2\u0006\u0010R\u001a\u0002062\u0006\u0010S\u001a\u00020'H\u0016J\u001e\u0010T\u001a\u00020\u001c2\u0006\u0010U\u001a\u0002062\f\u0010L\u001a\b\u0012\u0004\u0012\u0002060/H\u0016J.\u0010V\u001a\u00020\u001c2\u0006\u0010:\u001a\u0002062\u0006\u0010W\u001a\u00020$2\u0006\u0010X\u001a\u00020$2\f\u0010Y\u001a\b\u0012\u0004\u0012\u00020Z0/H\u0016J\u0010\u0010[\u001a\u00020\u001c2\u0006\u0010:\u001a\u000206H\u0016J\u0018\u0010\\\u001a\u00020\u001c2\u0006\u0010:\u001a\u0002062\u0006\u0010]\u001a\u00020$H\u0016J\u0010\u0010^\u001a\u00020\u001c2\u0006\u0010:\u001a\u000206H\u0016J\u0010\u0010_\u001a\u00020\u001c2\u0006\u0010:\u001a\u000206H\u0016J\u0018\u0010`\u001a\u00020\u001c2\u0006\u0010:\u001a\u0002062\u0006\u0010a\u001a\u00020'H\u0016J\u0018\u0010b\u001a\u00020\u001c2\u0006\u0010:\u001a\u0002062\u0006\u0010c\u001a\u000206H\u0016J\u0018\u0010d\u001a\u00020\u001c2\u0006\u0010:\u001a\u0002062\u0006\u0010e\u001a\u00020$H\u0016J\b\u0010f\u001a\u00020\u001cH\u0016J\b\u0010g\u001a\u00020\u001cH\u0016J\u0010\u0010h\u001a\u00020\u001c2\u0006\u0010i\u001a\u00020jH\u0016J\u0010\u0010k\u001a\u00020\u001c2\u0006\u0010B\u001a\u00020'H\u0016J\u0010\u0010l\u001a\u00020\u001c2\u0006\u0010m\u001a\u000206H\u0016J\b\u0010n\u001a\u00020\u001cH\u0016J\b\u0010o\u001a\u00020\u001cH\u0016J\b\u0010p\u001a\u00020\u001cH\u0016J\b\u0010q\u001a\u00020\u001cH\u0016R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0014X\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\u0015\u001a\u0010\u0012\f\u0012\n \u0018*\u0004\u0018\u00010\u00170\u00170\u0016X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\u0019\u001a\u0010\u0012\f\u0012\n \u0018*\u0004\u0018\u00010\u00170\u00170\u0016X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\u001a\u001a\u0010\u0012\f\u0012\n \u0018*\u0004\u0018\u00010\u00170\u00170\u0016X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006s"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/wordspractice/activity/WordsPracticeActivity;", "Lcom/lolaspeak/lolaspeak/components/LocalizedActivity;", "Lcom/lolaspeak/lolaspeak/modules/wordspractice/activity/WordsPracticeActivityInput;", "<init>", "()V", "interactor", "Lcom/lolaspeak/lolaspeak/modules/wordspractice/interactor/WordsPracticeInteractorInput;", "router", "Lcom/lolaspeak/lolaspeak/modules/wordspractice/router/WordsPracticeRouterInput;", "binding", "Lcom/lolaspeak/lolaspeak/databinding/ActivityWordsPracticeBinding;", "adapter", "Lcom/lolaspeak/lolaspeak/modules/wordspractice/adapters/WordsPracticeItemsAdapter;", "congratulationAudioPlayer", "Landroid/media/MediaPlayer;", "mainHandler", "Landroid/os/Handler;", "textToSpeech", "Landroid/speech/tts/TextToSpeech;", "wordAudioPlayer", "Landroidx/media3/exoplayer/ExoPlayer;", "wordsRewardResultLauncher", "Landroidx/activity/result/ActivityResultLauncher;", "Landroid/content/Intent;", "kotlin.jvm.PlatformType", "languagesLauncher", "grammarRewardResultLauncher", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "configure", "configureView", "setupBackPressedHandler", "checkPermission", "permission", "", "result", "Lkotlin/Function1;", "", "releaseResources", "onDestroy", "displayCounter", "displayPermissionRequest", "close", "displayWordsPracticeItems", "items", "", "Lcom/lolaspeak/lolaspeak/modules/wordspractice/model/WordsPracticeItem;", "displayEmptyPracticeItems", "stopAudio", "getViewHolder", "Lcom/lolaspeak/lolaspeak/modules/wordspractice/adapters/WordsPracticeItemsAdapter$WordsPracticeItemsViewHolder;", "position", "", "getViewSpeakItemViewHolder", "Lcom/lolaspeak/lolaspeak/modules/wordspractice/adapters/viewholders/SpeakItemViewHolder;", "displayPracticeItem", "index", "displayPracticeItemCheck", "displayWordsIssueReportModal", "contentId", "extendedType", "extendedContent", "displayGrammarIssueReportModal", "displayNextButtonState", "visible", "displayBottomGradient", "correct", "displayTextToSpeech", "word", "displayVoiceOver", "audio", "displayWordAudioDone", "displaySpacedRepetitionModal", "displayRewardScreen", "words", "correctAmount", "exercisesAmount", "wordsLearnedBeforePractice", "wordsInProgressBeforePractice", "displayGrammarRewardScreen", "quality", "nextPracticeAvailable", "displayActivityPackIdAndWordsResult", "packId", "displayRecognitionResult", "textSource", "hypothesis", "indices", "Lcom/lolaspeak/lolaspeak/networking/model/practice/WordIndex;", "displayRecognitionProcessing", "displayRecordingFinished", "filepath", "displayFinalRecognitionResult", "displayRecognitionError", "displayUserIsSpeaking", "speaking", "displayUserSpeechAmplitude", "amplitude", "displayExtraRecognitionText", "recognizedText", "displayCantSpeakHint", "displayLanguagesScreen", "displayActivityNextPracticeResult", "nextPractice", "Lcom/lolaspeak/lolaspeak/networking/model/grammar/GrammarNextPractice;", "displayTheoryButtonState", "displayTheory", "theoryId", "playCongratulationAudio", "stopCongratulationAudio", "showLoader", "hideLoader", "Companion", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class WordsPracticeActivity extends LocalizedActivity implements WordsPracticeActivityInput {
    public static final String ACTIVITY_SOURCE_EXTRA = "ACTIVITY_SOURCE_EXTRA";
    public static final String DIFFICULTY_EXTRA = "DIFFICULTY_EXTRA";
    public static final String GRAMMAR_PROGRAM_ID_EXTRA = "GRAMMAR_PROGRAM_ID_EXTRA";
    public static final String GRAMMAR_TOPIC_ID_EXTRA = "GRAMMAR_TOPIC_ID_EXTRA";
    public static final String JOURNEY_ITEM_ID_EXTRA = "JOURNEY_ITEM_ID_EXTRA";
    public static final String JOURNEY_WORDS_TYPE_EXTRA = "JOURNEY_WORDS_TYPE_EXTRA";
    public static final String NEXT_PRACTICE_EXTRA = "NEXT_PRACTICE_EXTRA";
    public static final String PACK_ID_EXTRA = "PACK_ID_EXTRA";
    public static final String WORDS_COLLECTION_KIND_EXTRA = "WORDS_COLLECTION_KIND_EXTRA";
    public static final String WORDS_COUNT_EXTRA = "WORDS_COUNT_EXTRA";
    public static final String WORDS_TO_LEARN_EXTRA = "WORDS_TO_LEARN_EXTRA";
    private WordsPracticeItemsAdapter adapter;
    private ActivityWordsPracticeBinding binding;
    private MediaPlayer congratulationAudioPlayer;
    private final ActivityResultLauncher<Intent> grammarRewardResultLauncher;
    private WordsPracticeInteractorInput interactor;
    private final ActivityResultLauncher<Intent> languagesLauncher;
    private final Handler mainHandler = new Handler(Looper.getMainLooper());
    private WordsPracticeRouterInput router;
    private TextToSpeech textToSpeech;
    private ExoPlayer wordAudioPlayer;
    private final ActivityResultLauncher<Intent> wordsRewardResultLauncher;

    public WordsPracticeActivity() {
        ActivityResultLauncher<Intent> registerForActivityResult = registerForActivityResult(new ActivityResultContracts.StartActivityForResult(), new ActivityResultCallback() { // from class: com.lolaspeak.lolaspeak.modules.wordspractice.activity.WordsPracticeActivity$$ExternalSyntheticLambda8
            @Override // androidx.activity.result.ActivityResultCallback
            public final void onActivityResult(Object obj) {
                WordsPracticeActivity.wordsRewardResultLauncher$lambda$0(WordsPracticeActivity.this, (ActivityResult) obj);
            }
        });
        Intrinsics.checkNotNullExpressionValue(registerForActivityResult, "registerForActivityResult(...)");
        this.wordsRewardResultLauncher = registerForActivityResult;
        ActivityResultLauncher<Intent> registerForActivityResult2 = registerForActivityResult(new ActivityResultContracts.StartActivityForResult(), new ActivityResultCallback() { // from class: com.lolaspeak.lolaspeak.modules.wordspractice.activity.WordsPracticeActivity$$ExternalSyntheticLambda9
            @Override // androidx.activity.result.ActivityResultCallback
            public final void onActivityResult(Object obj) {
                WordsPracticeActivity.languagesLauncher$lambda$0(WordsPracticeActivity.this, (ActivityResult) obj);
            }
        });
        Intrinsics.checkNotNullExpressionValue(registerForActivityResult2, "registerForActivityResult(...)");
        this.languagesLauncher = registerForActivityResult2;
        ActivityResultLauncher<Intent> registerForActivityResult3 = registerForActivityResult(new ActivityResultContracts.StartActivityForResult(), new ActivityResultCallback() { // from class: com.lolaspeak.lolaspeak.modules.wordspractice.activity.WordsPracticeActivity$$ExternalSyntheticLambda10
            @Override // androidx.activity.result.ActivityResultCallback
            public final void onActivityResult(Object obj) {
                WordsPracticeActivity.grammarRewardResultLauncher$lambda$0(WordsPracticeActivity.this, (ActivityResult) obj);
            }
        });
        Intrinsics.checkNotNullExpressionValue(registerForActivityResult3, "registerForActivityResult(...)");
        this.grammarRewardResultLauncher = registerForActivityResult3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void wordsRewardResultLauncher$lambda$0(WordsPracticeActivity wordsPracticeActivity, ActivityResult activityResult) {
        List<Integer> emptyList;
        if (activityResult.getResultCode() == -1 && activityResult.getData() != null) {
            Intent data = activityResult.getData();
            Intrinsics.checkNotNull(data);
            int[] intArrayExtra = data.getIntArrayExtra(WordsRewardActivity.COMPLETED_IDS_EXTRA);
            if (intArrayExtra == null || (emptyList = ArraysKt.toList(intArrayExtra)) == null) {
                emptyList = CollectionsKt.emptyList();
            }
        } else {
            emptyList = CollectionsKt.emptyList();
        }
        WordsPracticeInteractorInput wordsPracticeInteractorInput = wordsPracticeActivity.interactor;
        if (wordsPracticeInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            wordsPracticeInteractorInput = null;
        }
        wordsPracticeInteractorInput.closeAfterReward(emptyList);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void languagesLauncher$lambda$0(WordsPracticeActivity wordsPracticeActivity, ActivityResult activityResult) {
        WordsPracticeInteractorInput wordsPracticeInteractorInput = wordsPracticeActivity.interactor;
        if (wordsPracticeInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            wordsPracticeInteractorInput = null;
        }
        wordsPracticeInteractorInput.initialize();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void grammarRewardResultLauncher$lambda$0(WordsPracticeActivity wordsPracticeActivity, ActivityResult activityResult) {
        WordsPracticeInteractorInput wordsPracticeInteractorInput = null;
        if (activityResult.getResultCode() == -1 && activityResult.getData() != null) {
            Intent data = activityResult.getData();
            Intrinsics.checkNotNull(data);
            boolean booleanExtra = data.getBooleanExtra("TRY_AGAIN_EXTRA", false);
            Intent data2 = activityResult.getData();
            Intrinsics.checkNotNull(data2);
            boolean booleanExtra2 = data2.getBooleanExtra("NEXT_PRACTICE_EXTRA", false);
            if (booleanExtra) {
                WordsPracticeInteractorInput wordsPracticeInteractorInput2 = wordsPracticeActivity.interactor;
                if (wordsPracticeInteractorInput2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("interactor");
                } else {
                    wordsPracticeInteractorInput = wordsPracticeInteractorInput2;
                }
                wordsPracticeInteractorInput.tryAgainFromReward();
                return;
            }
            if (booleanExtra2) {
                WordsPracticeInteractorInput wordsPracticeInteractorInput3 = wordsPracticeActivity.interactor;
                if (wordsPracticeInteractorInput3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("interactor");
                } else {
                    wordsPracticeInteractorInput = wordsPracticeInteractorInput3;
                }
                wordsPracticeInteractorInput.requestNextPractice();
                return;
            }
            WordsPracticeInteractorInput wordsPracticeInteractorInput4 = wordsPracticeActivity.interactor;
            if (wordsPracticeInteractorInput4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("interactor");
            } else {
                wordsPracticeInteractorInput = wordsPracticeInteractorInput4;
            }
            wordsPracticeInteractorInput.closeAfterReward(CollectionsKt.emptyList());
            return;
        }
        WordsPracticeInteractorInput wordsPracticeInteractorInput5 = wordsPracticeActivity.interactor;
        if (wordsPracticeInteractorInput5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
        } else {
            wordsPracticeInteractorInput = wordsPracticeInteractorInput5;
        }
        wordsPracticeInteractorInput.closeAfterReward(CollectionsKt.emptyList());
    }

    @Override // com.lolaspeak.lolaspeak.components.LocalizedActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ActivityWordsPracticeBinding inflate = ActivityWordsPracticeBinding.inflate(getLayoutInflater());
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        this.binding = inflate;
        WordsPracticeInteractorInput wordsPracticeInteractorInput = null;
        if (inflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            inflate = null;
        }
        setContentView(inflate.getRoot());
        WordsPracticeConfigurator.INSTANCE.configure(this);
        configureView();
        WordsPracticeInteractorInput wordsPracticeInteractorInput2 = this.interactor;
        if (wordsPracticeInteractorInput2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
        } else {
            wordsPracticeInteractorInput = wordsPracticeInteractorInput2;
        }
        wordsPracticeInteractorInput.checkSecondLanguage();
    }

    public final void configure(WordsPracticeInteractorInput interactor, WordsPracticeRouterInput router) {
        Intrinsics.checkNotNullParameter(interactor, "interactor");
        Intrinsics.checkNotNullParameter(router, "router");
        this.interactor = interactor;
        this.router = router;
    }

    private final void configureView() {
        WordsPracticeActivity wordsPracticeActivity = this;
        TextToSpeech textToSpeech = new TextToSpeech(wordsPracticeActivity, new TextToSpeech.OnInitListener() { // from class: com.lolaspeak.lolaspeak.modules.wordspractice.activity.WordsPracticeActivity$$ExternalSyntheticLambda15
            @Override // android.speech.tts.TextToSpeech.OnInitListener
            public final void onInit(int i) {
                WordsPracticeActivity.configureView$lambda$0(WordsPracticeActivity.this, i);
            }
        }, "com.google.android.tts");
        this.textToSpeech = textToSpeech;
        textToSpeech.setOnUtteranceProgressListener(new UtteranceProgressListener() { // from class: com.lolaspeak.lolaspeak.modules.wordspractice.activity.WordsPracticeActivity$configureView$2
            @Override // android.speech.tts.UtteranceProgressListener
            public void onError(String utteranceId) {
            }

            @Override // android.speech.tts.UtteranceProgressListener
            public void onStart(String utteranceId) {
            }

            @Override // android.speech.tts.UtteranceProgressListener
            public void onDone(String utteranceId) {
                WordsPracticeInteractorInput wordsPracticeInteractorInput;
                wordsPracticeInteractorInput = WordsPracticeActivity.this.interactor;
                if (wordsPracticeInteractorInput == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("interactor");
                    wordsPracticeInteractorInput = null;
                }
                wordsPracticeInteractorInput.requestWordAudioDone();
            }
        });
        ExoPlayer build = new ExoPlayer.Builder(wordsPracticeActivity).build();
        this.wordAudioPlayer = build;
        Intrinsics.checkNotNull(build);
        build.addListener(new Player.Listener() { // from class: com.lolaspeak.lolaspeak.modules.wordspractice.activity.WordsPracticeActivity$configureView$3
            @Override // androidx.media3.common.Player.Listener
            public void onPlaybackStateChanged(int playbackState) {
                WordsPracticeInteractorInput wordsPracticeInteractorInput;
                if (playbackState == 4) {
                    wordsPracticeInteractorInput = WordsPracticeActivity.this.interactor;
                    if (wordsPracticeInteractorInput == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("interactor");
                        wordsPracticeInteractorInput = null;
                    }
                    wordsPracticeInteractorInput.requestWordAudioDone();
                }
            }
        });
        Drawable segmentedProgressNormal$default = BackgroundFactory.segmentedProgressNormal$default(BackgroundFactory.INSTANCE, wordsPracticeActivity, 0.0f, 0.0f, 6, null);
        Drawable segmentedProgressCurrent$default = BackgroundFactory.segmentedProgressCurrent$default(BackgroundFactory.INSTANCE, wordsPracticeActivity, 0.0f, 0.0f, 6, null);
        ActivityWordsPracticeBinding activityWordsPracticeBinding = this.binding;
        ActivityWordsPracticeBinding activityWordsPracticeBinding2 = null;
        if (activityWordsPracticeBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityWordsPracticeBinding = null;
        }
        activityWordsPracticeBinding.segmentedProgressBar.setNormalBackground(segmentedProgressNormal$default);
        ActivityWordsPracticeBinding activityWordsPracticeBinding3 = this.binding;
        if (activityWordsPracticeBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityWordsPracticeBinding3 = null;
        }
        activityWordsPracticeBinding3.segmentedProgressBar.setCurrentBackground(segmentedProgressCurrent$default);
        ActivityWordsPracticeBinding activityWordsPracticeBinding4 = this.binding;
        if (activityWordsPracticeBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityWordsPracticeBinding4 = null;
        }
        activityWordsPracticeBinding4.segmentedProgressBar.setPassedBackground(segmentedProgressCurrent$default);
        ActivityWordsPracticeBinding activityWordsPracticeBinding5 = this.binding;
        if (activityWordsPracticeBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityWordsPracticeBinding5 = null;
        }
        activityWordsPracticeBinding5.closeButton.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.wordspractice.activity.WordsPracticeActivity$$ExternalSyntheticLambda18
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                WordsPracticeActivity.configureView$lambda$1(WordsPracticeActivity.this, view);
            }
        });
        ActivityWordsPracticeBinding activityWordsPracticeBinding6 = this.binding;
        if (activityWordsPracticeBinding6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityWordsPracticeBinding6 = null;
        }
        activityWordsPracticeBinding6.issueButton.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.wordspractice.activity.WordsPracticeActivity$$ExternalSyntheticLambda19
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                WordsPracticeActivity.configureView$lambda$2(WordsPracticeActivity.this, view);
            }
        });
        ActivityWordsPracticeBinding activityWordsPracticeBinding7 = this.binding;
        if (activityWordsPracticeBinding7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityWordsPracticeBinding7 = null;
        }
        activityWordsPracticeBinding7.wordsTaskPager.setOffscreenPageLimit(1);
        ActivityWordsPracticeBinding activityWordsPracticeBinding8 = this.binding;
        if (activityWordsPracticeBinding8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityWordsPracticeBinding8 = null;
        }
        activityWordsPracticeBinding8.wordsTaskPager.setUserInputEnabled(false);
        ActivityWordsPracticeBinding activityWordsPracticeBinding9 = this.binding;
        if (activityWordsPracticeBinding9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityWordsPracticeBinding9 = null;
        }
        View childAt = activityWordsPracticeBinding9.wordsTaskPager.getChildAt(0);
        RecyclerView recyclerView = childAt instanceof RecyclerView ? (RecyclerView) childAt : null;
        if (recyclerView != null) {
            recyclerView.setClipToPadding(false);
        }
        if (recyclerView != null) {
            recyclerView.setClipChildren(false);
        }
        this.adapter = new WordsPracticeItemsAdapter(new Function0() { // from class: com.lolaspeak.lolaspeak.modules.wordspractice.activity.WordsPracticeActivity$$ExternalSyntheticLambda20
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Unit configureView$lambda$3;
                configureView$lambda$3 = WordsPracticeActivity.configureView$lambda$3(WordsPracticeActivity.this);
                return configureView$lambda$3;
            }
        }, new Function1() { // from class: com.lolaspeak.lolaspeak.modules.wordspractice.activity.WordsPracticeActivity$$ExternalSyntheticLambda21
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit configureView$lambda$4;
                configureView$lambda$4 = WordsPracticeActivity.configureView$lambda$4(WordsPracticeActivity.this, (WordAudioItem) obj);
                return configureView$lambda$4;
            }
        }, new Function0() { // from class: com.lolaspeak.lolaspeak.modules.wordspractice.activity.WordsPracticeActivity$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Unit configureView$lambda$5;
                configureView$lambda$5 = WordsPracticeActivity.configureView$lambda$5(WordsPracticeActivity.this);
                return configureView$lambda$5;
            }
        }, new Function0() { // from class: com.lolaspeak.lolaspeak.modules.wordspractice.activity.WordsPracticeActivity$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Unit configureView$lambda$6;
                configureView$lambda$6 = WordsPracticeActivity.configureView$lambda$6(WordsPracticeActivity.this);
                return configureView$lambda$6;
            }
        }, new Function1() { // from class: com.lolaspeak.lolaspeak.modules.wordspractice.activity.WordsPracticeActivity$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit configureView$lambda$7;
                configureView$lambda$7 = WordsPracticeActivity.configureView$lambda$7(WordsPracticeActivity.this, (String) obj);
                return configureView$lambda$7;
            }
        }, new Function0() { // from class: com.lolaspeak.lolaspeak.modules.wordspractice.activity.WordsPracticeActivity$$ExternalSyntheticLambda4
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Unit configureView$lambda$8;
                configureView$lambda$8 = WordsPracticeActivity.configureView$lambda$8(WordsPracticeActivity.this);
                return configureView$lambda$8;
            }
        });
        ActivityWordsPracticeBinding activityWordsPracticeBinding10 = this.binding;
        if (activityWordsPracticeBinding10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityWordsPracticeBinding10 = null;
        }
        ViewPager2 viewPager2 = activityWordsPracticeBinding10.wordsTaskPager;
        WordsPracticeItemsAdapter wordsPracticeItemsAdapter = this.adapter;
        if (wordsPracticeItemsAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
            wordsPracticeItemsAdapter = null;
        }
        viewPager2.setAdapter(wordsPracticeItemsAdapter);
        MarginPageTransformer marginPageTransformer = new MarginPageTransformer(MathKt.roundToInt(24 * Resources.getSystem().getDisplayMetrics().density));
        ActivityWordsPracticeBinding activityWordsPracticeBinding11 = this.binding;
        if (activityWordsPracticeBinding11 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityWordsPracticeBinding11 = null;
        }
        activityWordsPracticeBinding11.wordsTaskPager.setPageTransformer(marginPageTransformer);
        ActivityWordsPracticeBinding activityWordsPracticeBinding12 = this.binding;
        if (activityWordsPracticeBinding12 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityWordsPracticeBinding12 = null;
        }
        activityWordsPracticeBinding12.nextButton.setBackground(BackgroundFactory.primaryButton$default(BackgroundFactory.INSTANCE, wordsPracticeActivity, 0.0f, 0.0f, 6, null));
        ActivityWordsPracticeBinding activityWordsPracticeBinding13 = this.binding;
        if (activityWordsPracticeBinding13 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityWordsPracticeBinding13 = null;
        }
        activityWordsPracticeBinding13.nextButton.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.wordspractice.activity.WordsPracticeActivity$$ExternalSyntheticLambda5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                WordsPracticeActivity.configureView$lambda$9(WordsPracticeActivity.this, view);
            }
        });
        ActivityWordsPracticeBinding activityWordsPracticeBinding14 = this.binding;
        if (activityWordsPracticeBinding14 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityWordsPracticeBinding14 = null;
        }
        activityWordsPracticeBinding14.theoryButton.setBackground(BackgroundFactory.INSTANCE.secondaryButton(wordsPracticeActivity, 20.0f, 1.0f));
        ActivityWordsPracticeBinding activityWordsPracticeBinding15 = this.binding;
        if (activityWordsPracticeBinding15 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityWordsPracticeBinding15 = null;
        }
        activityWordsPracticeBinding15.theoryButton.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.wordspractice.activity.WordsPracticeActivity$$ExternalSyntheticLambda16
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                WordsPracticeActivity.configureView$lambda$10(WordsPracticeActivity.this, view);
            }
        });
        getSupportFragmentManager().setFragmentResultListener(LockedContentHint.LOCKED_CONTENT_HINT_REQUEST_KEY, this, new FragmentResultListener() { // from class: com.lolaspeak.lolaspeak.modules.wordspractice.activity.WordsPracticeActivity$$ExternalSyntheticLambda17
            @Override // androidx.fragment.app.FragmentResultListener
            public final void onFragmentResult(String str, Bundle bundle) {
                WordsPracticeActivity.configureView$lambda$11(WordsPracticeActivity.this, str, bundle);
            }
        });
        ActivityWordsPracticeBinding activityWordsPracticeBinding16 = this.binding;
        if (activityWordsPracticeBinding16 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            activityWordsPracticeBinding2 = activityWordsPracticeBinding16;
        }
        activityWordsPracticeBinding2.spacedRepetitionModal.startButton.setBackground(BackgroundFactory.primaryButton$default(BackgroundFactory.INSTANCE, wordsPracticeActivity, 0.0f, 0.0f, 6, null));
        setupBackPressedHandler();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static final void configureView$lambda$0(WordsPracticeActivity wordsPracticeActivity, int i) {
        TextToSpeech textToSpeech;
        Set<Voice> voices;
        if (i != -1) {
            TextToSpeech textToSpeech2 = wordsPracticeActivity.textToSpeech;
            if (textToSpeech2 != null) {
                textToSpeech2.setLanguage(Locale.US);
            }
            TextToSpeech textToSpeech3 = wordsPracticeActivity.textToSpeech;
            Voice voice = null;
            if (textToSpeech3 != null && (voices = textToSpeech3.getVoices()) != null) {
                Iterator<T> it = voices.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    Object next = it.next();
                    if (Intrinsics.areEqual(((Voice) next).getName(), "en-us-x-tpc-local")) {
                        voice = next;
                        break;
                    }
                }
                voice = voice;
            }
            if (voice == null || (textToSpeech = wordsPracticeActivity.textToSpeech) == null) {
                return;
            }
            textToSpeech.setVoice(voice);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void configureView$lambda$1(WordsPracticeActivity wordsPracticeActivity, View view) {
        WordsPracticeInteractorInput wordsPracticeInteractorInput = wordsPracticeActivity.interactor;
        if (wordsPracticeInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            wordsPracticeInteractorInput = null;
        }
        wordsPracticeInteractorInput.requestClose();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void configureView$lambda$2(WordsPracticeActivity wordsPracticeActivity, View view) {
        WordsPracticeInteractorInput wordsPracticeInteractorInput = wordsPracticeActivity.interactor;
        if (wordsPracticeInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            wordsPracticeInteractorInput = null;
        }
        wordsPracticeInteractorInput.reportIssue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit configureView$lambda$3(WordsPracticeActivity wordsPracticeActivity) {
        WordsPracticeInteractorInput wordsPracticeInteractorInput = wordsPracticeActivity.interactor;
        if (wordsPracticeInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            wordsPracticeInteractorInput = null;
        }
        wordsPracticeInteractorInput.checkCurrentItem();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit configureView$lambda$4(WordsPracticeActivity wordsPracticeActivity, WordAudioItem it) {
        Intrinsics.checkNotNullParameter(it, "it");
        WordsPracticeInteractorInput wordsPracticeInteractorInput = wordsPracticeActivity.interactor;
        if (wordsPracticeInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            wordsPracticeInteractorInput = null;
        }
        wordsPracticeInteractorInput.requestWordAudio(it);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit configureView$lambda$5(WordsPracticeActivity wordsPracticeActivity) {
        WordsPracticeInteractorInput wordsPracticeInteractorInput = wordsPracticeActivity.interactor;
        if (wordsPracticeInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            wordsPracticeInteractorInput = null;
        }
        wordsPracticeInteractorInput.startRecognition();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit configureView$lambda$6(WordsPracticeActivity wordsPracticeActivity) {
        WordsPracticeInteractorInput wordsPracticeInteractorInput = wordsPracticeActivity.interactor;
        if (wordsPracticeInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            wordsPracticeInteractorInput = null;
        }
        wordsPracticeInteractorInput.stopRecognition();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit configureView$lambda$7(WordsPracticeActivity wordsPracticeActivity, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        WordsPracticeInteractorInput wordsPracticeInteractorInput = wordsPracticeActivity.interactor;
        if (wordsPracticeInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            wordsPracticeInteractorInput = null;
        }
        wordsPracticeInteractorInput.preformExtraRecognition(it);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit configureView$lambda$8(WordsPracticeActivity wordsPracticeActivity) {
        WordsPracticeInteractorInput wordsPracticeInteractorInput = wordsPracticeActivity.interactor;
        if (wordsPracticeInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            wordsPracticeInteractorInput = null;
        }
        wordsPracticeInteractorInput.requestCantSpeakHint();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void configureView$lambda$9(WordsPracticeActivity wordsPracticeActivity, View view) {
        Intrinsics.checkNotNull(view);
        ViewExtKt.performHapticFeedback(view);
        WordsPracticeInteractorInput wordsPracticeInteractorInput = wordsPracticeActivity.interactor;
        if (wordsPracticeInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            wordsPracticeInteractorInput = null;
        }
        wordsPracticeInteractorInput.requestNextItem();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void configureView$lambda$10(WordsPracticeActivity wordsPracticeActivity, View view) {
        Intrinsics.checkNotNull(view);
        ViewExtKt.performHapticFeedback(view);
        WordsPracticeInteractorInput wordsPracticeInteractorInput = wordsPracticeActivity.interactor;
        if (wordsPracticeInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            wordsPracticeInteractorInput = null;
        }
        wordsPracticeInteractorInput.requestTheory();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void configureView$lambda$11(WordsPracticeActivity wordsPracticeActivity, String str, Bundle bundle) {
        Intrinsics.checkNotNullParameter(str, "<unused var>");
        Intrinsics.checkNotNullParameter(bundle, "<unused var>");
        WordsPracticeInteractorInput wordsPracticeInteractorInput = wordsPracticeActivity.interactor;
        if (wordsPracticeInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            wordsPracticeInteractorInput = null;
        }
        wordsPracticeInteractorInput.doNotShowSpeakItems();
    }

    private final void setupBackPressedHandler() {
        getOnBackPressedDispatcher().addCallback(this, new OnBackPressedCallback() { // from class: com.lolaspeak.lolaspeak.modules.wordspractice.activity.WordsPracticeActivity$setupBackPressedHandler$1
            {
                super(true);
            }

            @Override // androidx.activity.OnBackPressedCallback
            public void handleOnBackPressed() {
                ActivityWordsPracticeBinding activityWordsPracticeBinding;
                WordsPracticeInteractorInput wordsPracticeInteractorInput;
                WordsPracticeInteractorInput wordsPracticeInteractorInput2;
                activityWordsPracticeBinding = WordsPracticeActivity.this.binding;
                WordsPracticeInteractorInput wordsPracticeInteractorInput3 = null;
                if (activityWordsPracticeBinding == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    activityWordsPracticeBinding = null;
                }
                EdgeToEdgeConstraintLayout root = activityWordsPracticeBinding.spacedRepetitionModal.getRoot();
                Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
                if (root.getVisibility() == 0) {
                    wordsPracticeInteractorInput2 = WordsPracticeActivity.this.interactor;
                    if (wordsPracticeInteractorInput2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("interactor");
                    } else {
                        wordsPracticeInteractorInput3 = wordsPracticeInteractorInput2;
                    }
                    wordsPracticeInteractorInput3.requestSpacedRepetition();
                    return;
                }
                wordsPracticeInteractorInput = WordsPracticeActivity.this.interactor;
                if (wordsPracticeInteractorInput == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("interactor");
                } else {
                    wordsPracticeInteractorInput3 = wordsPracticeInteractorInput;
                }
                wordsPracticeInteractorInput3.requestClose();
            }
        });
    }

    private final void checkPermission(String permission, final Function1<? super Boolean, Unit> result) {
        try {
            PermissionX.init(this).permissions(permission).onExplainRequestReason(new ExplainReasonCallback() { // from class: com.lolaspeak.lolaspeak.modules.wordspractice.activity.WordsPracticeActivity$$ExternalSyntheticLambda11
                @Override // com.permissionx.guolindev.callback.ExplainReasonCallback
                public final void onExplainReason(ExplainScope explainScope, List list) {
                    WordsPracticeActivity.checkPermission$lambda$0(WordsPracticeActivity.this, explainScope, list);
                }
            }).request(new RequestCallback() { // from class: com.lolaspeak.lolaspeak.modules.wordspractice.activity.WordsPracticeActivity$$ExternalSyntheticLambda14
                @Override // com.permissionx.guolindev.callback.RequestCallback
                public final void onResult(boolean z, List list, List list2) {
                    WordsPracticeActivity.checkPermission$lambda$1(Function1.this, z, list, list2);
                }
            });
        } catch (Exception unused) {
            result.invoke(false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void checkPermission$lambda$0(WordsPracticeActivity wordsPracticeActivity, ExplainScope scope, List deniedList) {
        Intrinsics.checkNotNullParameter(scope, "scope");
        Intrinsics.checkNotNullParameter(deniedList, "deniedList");
        String string = wordsPracticeActivity.getString(R.string.screen_chats_enable_permissions);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        String string2 = wordsPracticeActivity.getString(R.string.common_ok);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        scope.showRequestReasonDialog(deniedList, string, string2, wordsPracticeActivity.getString(R.string.common_cancel));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void checkPermission$lambda$1(Function1 function1, boolean z, List list, List list2) {
        Intrinsics.checkNotNullParameter(list, "<unused var>");
        Intrinsics.checkNotNullParameter(list2, "<unused var>");
        function1.invoke(Boolean.valueOf(z));
    }

    @Override // com.lolaspeak.lolaspeak.modules.wordspractice.activity.WordsPracticeActivityInput
    public void releaseResources() {
        ActivityWordsPracticeBinding activityWordsPracticeBinding = this.binding;
        if (activityWordsPracticeBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityWordsPracticeBinding = null;
        }
        ViewPager2 wordsTaskPager = activityWordsPracticeBinding.wordsTaskPager;
        Intrinsics.checkNotNullExpressionValue(wordsTaskPager, "wordsTaskPager");
        View view = ViewGroupKt.get(wordsTaskPager, 0);
        Intrinsics.checkNotNull(view, "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView");
        RecyclerView recyclerView = (RecyclerView) view;
        WordsPracticeItemsAdapter wordsPracticeItemsAdapter = this.adapter;
        if (wordsPracticeItemsAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
            wordsPracticeItemsAdapter = null;
        }
        int itemCount = wordsPracticeItemsAdapter.getItemCount();
        for (int i = 0; i < itemCount; i++) {
            RecyclerView.ViewHolder findViewHolderForAdapterPosition = recyclerView.findViewHolderForAdapterPosition(i);
            WordsPracticeItemsAdapter.WordsPracticeItemsViewHolder wordsPracticeItemsViewHolder = findViewHolderForAdapterPosition instanceof WordsPracticeItemsAdapter.WordsPracticeItemsViewHolder ? (WordsPracticeItemsAdapter.WordsPracticeItemsViewHolder) findViewHolderForAdapterPosition : null;
            if (wordsPracticeItemsViewHolder != null) {
                wordsPracticeItemsViewHolder.releaseResources();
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
        WordsPracticeInteractorInput wordsPracticeInteractorInput = null;
        this.textToSpeech = null;
        ExoPlayer exoPlayer = this.wordAudioPlayer;
        if (exoPlayer != null) {
            exoPlayer.stop();
        }
        ExoPlayer exoPlayer2 = this.wordAudioPlayer;
        if (exoPlayer2 != null) {
            exoPlayer2.release();
        }
        this.wordAudioPlayer = null;
        WordsPracticeInteractorInput wordsPracticeInteractorInput2 = this.interactor;
        if (wordsPracticeInteractorInput2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
        } else {
            wordsPracticeInteractorInput = wordsPracticeInteractorInput2;
        }
        wordsPracticeInteractorInput.onDestroy();
    }

    @Override // com.lolaspeak.lolaspeak.modules.wordspractice.activity.WordsPracticeActivityInput
    public void displayCounter() {
        ActivityWordsPracticeBinding activityWordsPracticeBinding = this.binding;
        if (activityWordsPracticeBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityWordsPracticeBinding = null;
        }
        PracticeCounterComponent practiceCounterComponent = activityWordsPracticeBinding.counter;
        String string = getString(R.string.common_practice_begins);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        practiceCounterComponent.start(string, "", "android.resource://" + getPackageName() + DomExceptionUtils.SEPARATOR + R.raw.start_counter, new PracticeCounterComponent.Callback() { // from class: com.lolaspeak.lolaspeak.modules.wordspractice.activity.WordsPracticeActivity$displayCounter$1
            @Override // com.lolaspeak.lolaspeak.components.PracticeCounterComponent.Callback
            public void onSkipClicked() {
                ActivityWordsPracticeBinding activityWordsPracticeBinding2;
                WordsPracticeInteractorInput wordsPracticeInteractorInput;
                activityWordsPracticeBinding2 = WordsPracticeActivity.this.binding;
                WordsPracticeInteractorInput wordsPracticeInteractorInput2 = null;
                if (activityWordsPracticeBinding2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    activityWordsPracticeBinding2 = null;
                }
                activityWordsPracticeBinding2.counter.setVisibility(8);
                wordsPracticeInteractorInput = WordsPracticeActivity.this.interactor;
                if (wordsPracticeInteractorInput == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("interactor");
                } else {
                    wordsPracticeInteractorInput2 = wordsPracticeInteractorInput;
                }
                wordsPracticeInteractorInput2.notifyCounterClosed();
            }

            @Override // com.lolaspeak.lolaspeak.components.PracticeCounterComponent.Callback
            public void onCloseClicked() {
                WordsPracticeInteractorInput wordsPracticeInteractorInput;
                wordsPracticeInteractorInput = WordsPracticeActivity.this.interactor;
                if (wordsPracticeInteractorInput == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("interactor");
                    wordsPracticeInteractorInput = null;
                }
                wordsPracticeInteractorInput.close();
            }

            @Override // com.lolaspeak.lolaspeak.components.PracticeCounterComponent.Callback
            public void onCompleted() {
                ActivityWordsPracticeBinding activityWordsPracticeBinding2;
                WordsPracticeInteractorInput wordsPracticeInteractorInput;
                activityWordsPracticeBinding2 = WordsPracticeActivity.this.binding;
                WordsPracticeInteractorInput wordsPracticeInteractorInput2 = null;
                if (activityWordsPracticeBinding2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                    activityWordsPracticeBinding2 = null;
                }
                activityWordsPracticeBinding2.counter.setVisibility(8);
                wordsPracticeInteractorInput = WordsPracticeActivity.this.interactor;
                if (wordsPracticeInteractorInput == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("interactor");
                } else {
                    wordsPracticeInteractorInput2 = wordsPracticeInteractorInput;
                }
                wordsPracticeInteractorInput2.notifyCounterClosed();
            }
        });
    }

    @Override // com.lolaspeak.lolaspeak.modules.wordspractice.activity.WordsPracticeActivityInput
    public void displayPermissionRequest() {
        checkPermission("android.permission.RECORD_AUDIO", new Function1() { // from class: com.lolaspeak.lolaspeak.modules.wordspractice.activity.WordsPracticeActivity$$ExternalSyntheticLambda12
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit displayPermissionRequest$lambda$0;
                displayPermissionRequest$lambda$0 = WordsPracticeActivity.displayPermissionRequest$lambda$0(WordsPracticeActivity.this, ((Boolean) obj).booleanValue());
                return displayPermissionRequest$lambda$0;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit displayPermissionRequest$lambda$0(WordsPracticeActivity wordsPracticeActivity, boolean z) {
        WordsPracticeInteractorInput wordsPracticeInteractorInput = wordsPracticeActivity.interactor;
        if (wordsPracticeInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            wordsPracticeInteractorInput = null;
        }
        wordsPracticeInteractorInput.onPermissionResult(z);
        return Unit.INSTANCE;
    }

    @Override // com.lolaspeak.lolaspeak.modules.wordspractice.activity.WordsPracticeActivityInput
    public void close() {
        WordsPracticeRouterInput wordsPracticeRouterInput = this.router;
        if (wordsPracticeRouterInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("router");
            wordsPracticeRouterInput = null;
        }
        wordsPracticeRouterInput.close();
    }

    @Override // com.lolaspeak.lolaspeak.modules.wordspractice.activity.WordsPracticeActivityInput
    public void displayWordsPracticeItems(List<WordsPracticeItem> items) {
        Intrinsics.checkNotNullParameter(items, "items");
        ActivityWordsPracticeBinding activityWordsPracticeBinding = this.binding;
        WordsPracticeItemsAdapter wordsPracticeItemsAdapter = null;
        if (activityWordsPracticeBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityWordsPracticeBinding = null;
        }
        SegmentedProgressBar segmentedProgressBar = activityWordsPracticeBinding.segmentedProgressBar;
        Intrinsics.checkNotNullExpressionValue(segmentedProgressBar, "segmentedProgressBar");
        SegmentedProgressBar.initialize$default(segmentedProgressBar, items.size(), 0, 2, null);
        WordsPracticeItemsAdapter wordsPracticeItemsAdapter2 = this.adapter;
        if (wordsPracticeItemsAdapter2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
        } else {
            wordsPracticeItemsAdapter = wordsPracticeItemsAdapter2;
        }
        wordsPracticeItemsAdapter.submitList(items, new Runnable() { // from class: com.lolaspeak.lolaspeak.modules.wordspractice.activity.WordsPracticeActivity$$ExternalSyntheticLambda7
            @Override // java.lang.Runnable
            public final void run() {
                WordsPracticeActivity.displayWordsPracticeItems$lambda$0(WordsPracticeActivity.this);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void displayWordsPracticeItems$lambda$0(WordsPracticeActivity wordsPracticeActivity) {
        WordsPracticeInteractorInput wordsPracticeInteractorInput = wordsPracticeActivity.interactor;
        if (wordsPracticeInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            wordsPracticeInteractorInput = null;
        }
        wordsPracticeInteractorInput.notifyItemsReady();
    }

    @Override // com.lolaspeak.lolaspeak.modules.wordspractice.activity.WordsPracticeActivityInput
    public void displayEmptyPracticeItems() {
        WordsPracticeItemsAdapter wordsPracticeItemsAdapter = this.adapter;
        ActivityWordsPracticeBinding activityWordsPracticeBinding = null;
        if (wordsPracticeItemsAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
            wordsPracticeItemsAdapter = null;
        }
        wordsPracticeItemsAdapter.submitList(null);
        ActivityWordsPracticeBinding activityWordsPracticeBinding2 = this.binding;
        if (activityWordsPracticeBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityWordsPracticeBinding2 = null;
        }
        activityWordsPracticeBinding2.wordsTaskPager.setCurrentItem(0);
        ActivityWordsPracticeBinding activityWordsPracticeBinding3 = this.binding;
        if (activityWordsPracticeBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            activityWordsPracticeBinding = activityWordsPracticeBinding3;
        }
        activityWordsPracticeBinding.segmentedProgressBar.setProgress(0);
    }

    @Override // com.lolaspeak.lolaspeak.modules.wordspractice.activity.WordsPracticeActivityInput
    public void stopAudio() {
        WordsPracticeItemsAdapter wordsPracticeItemsAdapter = this.adapter;
        if (wordsPracticeItemsAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
            wordsPracticeItemsAdapter = null;
        }
        int itemCount = wordsPracticeItemsAdapter.getItemCount();
        for (int i = 0; i < itemCount; i++) {
            WordsPracticeItemsAdapter.WordsPracticeItemsViewHolder viewHolder = getViewHolder(i);
            if (viewHolder != null) {
                viewHolder.stopAudio();
            }
        }
    }

    private final WordsPracticeItemsAdapter.WordsPracticeItemsViewHolder getViewHolder(int position) {
        ActivityWordsPracticeBinding activityWordsPracticeBinding = this.binding;
        if (activityWordsPracticeBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityWordsPracticeBinding = null;
        }
        ViewPager2 wordsTaskPager = activityWordsPracticeBinding.wordsTaskPager;
        Intrinsics.checkNotNullExpressionValue(wordsTaskPager, "wordsTaskPager");
        View view = ViewGroupKt.get(wordsTaskPager, 0);
        Intrinsics.checkNotNull(view, "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView");
        RecyclerView.ViewHolder findViewHolderForAdapterPosition = ((RecyclerView) view).findViewHolderForAdapterPosition(position);
        if (findViewHolderForAdapterPosition instanceof WordsPracticeItemsAdapter.WordsPracticeItemsViewHolder) {
            return (WordsPracticeItemsAdapter.WordsPracticeItemsViewHolder) findViewHolderForAdapterPosition;
        }
        return null;
    }

    private final SpeakItemViewHolder getViewSpeakItemViewHolder(int position) {
        WordsPracticeItemsAdapter.WordsPracticeItemsViewHolder viewHolder = getViewHolder(position);
        if (viewHolder instanceof SpeakItemViewHolder) {
            return (SpeakItemViewHolder) viewHolder;
        }
        return null;
    }

    @Override // com.lolaspeak.lolaspeak.modules.wordspractice.activity.WordsPracticeActivityInput
    public void displayPracticeItem(final int index) {
        ActivityWordsPracticeBinding activityWordsPracticeBinding = this.binding;
        if (activityWordsPracticeBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityWordsPracticeBinding = null;
        }
        activityWordsPracticeBinding.segmentedProgressBar.setProgress(index + 1);
        this.mainHandler.post(new Runnable() { // from class: com.lolaspeak.lolaspeak.modules.wordspractice.activity.WordsPracticeActivity$$ExternalSyntheticLambda6
            @Override // java.lang.Runnable
            public final void run() {
                WordsPracticeActivity.displayPracticeItem$lambda$0(WordsPracticeActivity.this, index);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void displayPracticeItem$lambda$0(final WordsPracticeActivity wordsPracticeActivity, final int i) {
        ActivityWordsPracticeBinding activityWordsPracticeBinding = wordsPracticeActivity.binding;
        if (activityWordsPracticeBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityWordsPracticeBinding = null;
        }
        activityWordsPracticeBinding.wordsTaskPager.setCurrentItem(i);
        wordsPracticeActivity.mainHandler.postDelayed(new Runnable() { // from class: com.lolaspeak.lolaspeak.modules.wordspractice.activity.WordsPracticeActivity$$ExternalSyntheticLambda13
            @Override // java.lang.Runnable
            public final void run() {
                WordsPracticeActivity.displayPracticeItem$lambda$0$0(WordsPracticeActivity.this, i);
            }
        }, 300L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void displayPracticeItem$lambda$0$0(WordsPracticeActivity wordsPracticeActivity, int i) {
        WordsPracticeItemsAdapter.WordsPracticeItemsViewHolder viewHolder = wordsPracticeActivity.getViewHolder(i);
        if (viewHolder != null) {
            viewHolder.playAudio();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.wordspractice.activity.WordsPracticeActivityInput
    public void displayPracticeItemCheck(int index) {
        WordsPracticeItemsAdapter.WordsPracticeItemsViewHolder viewHolder = getViewHolder(index);
        WordsPracticeInteractorInput wordsPracticeInteractorInput = null;
        WordsPracticeItemResult check = viewHolder != null ? viewHolder.check() : null;
        if (check != null) {
            WordsPracticeInteractorInput wordsPracticeInteractorInput2 = this.interactor;
            if (wordsPracticeInteractorInput2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("interactor");
            } else {
                wordsPracticeInteractorInput = wordsPracticeInteractorInput2;
            }
            wordsPracticeInteractorInput.processWordsPracticeResult(check);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.wordspractice.activity.WordsPracticeActivityInput
    public void displayWordsIssueReportModal(int contentId, String extendedType, String extendedContent) {
        Intrinsics.checkNotNullParameter(extendedType, "extendedType");
        Intrinsics.checkNotNullParameter(extendedContent, "extendedContent");
        WordsPracticeRouterInput wordsPracticeRouterInput = this.router;
        if (wordsPracticeRouterInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("router");
            wordsPracticeRouterInput = null;
        }
        wordsPracticeRouterInput.openWordsIssueReportModal(contentId, extendedType, extendedContent);
    }

    @Override // com.lolaspeak.lolaspeak.modules.wordspractice.activity.WordsPracticeActivityInput
    public void displayGrammarIssueReportModal(int contentId) {
        WordsPracticeRouterInput wordsPracticeRouterInput = this.router;
        if (wordsPracticeRouterInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("router");
            wordsPracticeRouterInput = null;
        }
        wordsPracticeRouterInput.openGrammarIssueReportModal(contentId);
    }

    @Override // com.lolaspeak.lolaspeak.modules.wordspractice.activity.WordsPracticeActivityInput
    public void displayNextButtonState(boolean visible) {
        ActivityWordsPracticeBinding activityWordsPracticeBinding = this.binding;
        if (activityWordsPracticeBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityWordsPracticeBinding = null;
        }
        FrameLayout nextButton = activityWordsPracticeBinding.nextButton;
        Intrinsics.checkNotNullExpressionValue(nextButton, "nextButton");
        nextButton.setVisibility(visible ? 0 : 8);
    }

    @Override // com.lolaspeak.lolaspeak.modules.wordspractice.activity.WordsPracticeActivityInput
    public void displayBottomGradient(boolean visible, boolean correct) {
        int i;
        ActivityWordsPracticeBinding activityWordsPracticeBinding = this.binding;
        ActivityWordsPracticeBinding activityWordsPracticeBinding2 = null;
        if (activityWordsPracticeBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityWordsPracticeBinding = null;
        }
        activityWordsPracticeBinding.bottomGradient.animate().cancel();
        if (visible) {
            ActivityWordsPracticeBinding activityWordsPracticeBinding3 = this.binding;
            if (activityWordsPracticeBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityWordsPracticeBinding3 = null;
            }
            ImageView imageView = activityWordsPracticeBinding3.bottomGradient;
            if (correct) {
                i = R.drawable.words_correct_bottom_gradient;
            } else {
                i = R.drawable.words_incorrect_bottom_gradient;
            }
            imageView.setImageResource(i);
            float f = 1;
            ActivityWordsPracticeBinding activityWordsPracticeBinding4 = this.binding;
            if (activityWordsPracticeBinding4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityWordsPracticeBinding4 = null;
            }
            long alpha = (long) ((f - activityWordsPracticeBinding4.bottomGradient.getAlpha()) * 250.0f);
            ActivityWordsPracticeBinding activityWordsPracticeBinding5 = this.binding;
            if (activityWordsPracticeBinding5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                activityWordsPracticeBinding2 = activityWordsPracticeBinding5;
            }
            activityWordsPracticeBinding2.bottomGradient.animate().alpha(1.0f).setDuration(alpha).withLayer().start();
            return;
        }
        ActivityWordsPracticeBinding activityWordsPracticeBinding6 = this.binding;
        if (activityWordsPracticeBinding6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityWordsPracticeBinding6 = null;
        }
        long alpha2 = (long) (activityWordsPracticeBinding6.bottomGradient.getAlpha() * 250.0f);
        ActivityWordsPracticeBinding activityWordsPracticeBinding7 = this.binding;
        if (activityWordsPracticeBinding7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            activityWordsPracticeBinding2 = activityWordsPracticeBinding7;
        }
        activityWordsPracticeBinding2.bottomGradient.animate().alpha(0.0f).setDuration(alpha2).withLayer().start();
    }

    @Override // com.lolaspeak.lolaspeak.modules.wordspractice.activity.WordsPracticeActivityInput
    public void displayTextToSpeech(String word) {
        Intrinsics.checkNotNullParameter(word, "word");
        TextToSpeech textToSpeech = this.textToSpeech;
        if (textToSpeech != null) {
            textToSpeech.speak(word, 0, null, UUID.randomUUID().toString());
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.wordspractice.activity.WordsPracticeActivityInput
    public void displayWordAudioDone() {
        WordsPracticeItemsAdapter wordsPracticeItemsAdapter = this.adapter;
        if (wordsPracticeItemsAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
            wordsPracticeItemsAdapter = null;
        }
        int itemCount = wordsPracticeItemsAdapter.getItemCount();
        for (int i = 0; i < itemCount; i++) {
            WordsPracticeItemsAdapter.WordsPracticeItemsViewHolder viewHolder = getViewHolder(i);
            if (viewHolder != null) {
                viewHolder.onWordAudioDone();
            }
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.wordspractice.activity.WordsPracticeActivityInput
    public void displaySpacedRepetitionModal(boolean visible) {
        ActivityWordsPracticeBinding activityWordsPracticeBinding = null;
        if (visible) {
            ActivityWordsPracticeBinding activityWordsPracticeBinding2 = this.binding;
            if (activityWordsPracticeBinding2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityWordsPracticeBinding2 = null;
            }
            BitmapShaderTextView titleView = activityWordsPracticeBinding2.spacedRepetitionModal.titleView;
            Intrinsics.checkNotNullExpressionValue(titleView, "titleView");
            titleView.animate().cancel();
            titleView.setAlpha(0.0f);
            WordsPracticeActivity wordsPracticeActivity = this;
            titleView.setTranslationY(UIHelper.dip2px(wordsPracticeActivity, 16.0f));
            ActivityWordsPracticeBinding activityWordsPracticeBinding3 = this.binding;
            if (activityWordsPracticeBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityWordsPracticeBinding3 = null;
            }
            TextView subtitleView = activityWordsPracticeBinding3.spacedRepetitionModal.subtitleView;
            Intrinsics.checkNotNullExpressionValue(subtitleView, "subtitleView");
            subtitleView.animate().cancel();
            subtitleView.setAlpha(0.0f);
            subtitleView.setTranslationY(UIHelper.dip2px(wordsPracticeActivity, 16.0f));
            ActivityWordsPracticeBinding activityWordsPracticeBinding4 = this.binding;
            if (activityWordsPracticeBinding4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityWordsPracticeBinding4 = null;
            }
            ConstraintLayout graphContainer = activityWordsPracticeBinding4.spacedRepetitionModal.graphContainer;
            Intrinsics.checkNotNullExpressionValue(graphContainer, "graphContainer");
            graphContainer.animate().cancel();
            graphContainer.setAlpha(0.0f);
            graphContainer.setScaleX(0.9f);
            graphContainer.setScaleY(0.9f);
            ActivityWordsPracticeBinding activityWordsPracticeBinding5 = this.binding;
            if (activityWordsPracticeBinding5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityWordsPracticeBinding5 = null;
            }
            TextView clarificationView = activityWordsPracticeBinding5.spacedRepetitionModal.clarificationView;
            Intrinsics.checkNotNullExpressionValue(clarificationView, "clarificationView");
            clarificationView.animate().cancel();
            clarificationView.setAlpha(0.0f);
            clarificationView.setScaleX(0.9f);
            clarificationView.setScaleY(0.9f);
            ActivityWordsPracticeBinding activityWordsPracticeBinding6 = this.binding;
            if (activityWordsPracticeBinding6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityWordsPracticeBinding6 = null;
            }
            Button startButton = activityWordsPracticeBinding6.spacedRepetitionModal.startButton;
            Intrinsics.checkNotNullExpressionValue(startButton, "startButton");
            startButton.animate().cancel();
            startButton.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.wordspractice.activity.WordsPracticeActivity$$ExternalSyntheticLambda0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    WordsPracticeActivity.displaySpacedRepetitionModal$lambda$0(WordsPracticeActivity.this, view);
                }
            });
            startButton.setAlpha(0.0f);
            ActivityWordsPracticeBinding activityWordsPracticeBinding7 = this.binding;
            if (activityWordsPracticeBinding7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                activityWordsPracticeBinding = activityWordsPracticeBinding7;
            }
            EdgeToEdgeConstraintLayout root = activityWordsPracticeBinding.spacedRepetitionModal.getRoot();
            Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
            ViewExtKt.visible$default(root, false, 0L, 3, null);
            titleView.animate().alpha(1.0f).translationY(0.0f).setDuration(400L).setStartDelay(300L).withLayer().start();
            subtitleView.animate().alpha(1.0f).translationY(0.0f).setDuration(400L).setStartDelay(500L).withLayer().start();
            graphContainer.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(400L).setStartDelay(700L).withLayer().start();
            clarificationView.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(300L).setStartDelay(800L).withLayer().start();
            startButton.animate().alpha(1.0f).setDuration(400L).setStartDelay(1000L).withLayer().start();
            return;
        }
        ActivityWordsPracticeBinding activityWordsPracticeBinding8 = this.binding;
        if (activityWordsPracticeBinding8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            activityWordsPracticeBinding = activityWordsPracticeBinding8;
        }
        EdgeToEdgeConstraintLayout root2 = activityWordsPracticeBinding.spacedRepetitionModal.getRoot();
        Intrinsics.checkNotNullExpressionValue(root2, "getRoot(...)");
        ViewExtKt.gone$default(root2, false, 0L, 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void displaySpacedRepetitionModal$lambda$0(WordsPracticeActivity wordsPracticeActivity, View view) {
        WordsPracticeInteractorInput wordsPracticeInteractorInput = wordsPracticeActivity.interactor;
        if (wordsPracticeInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            wordsPracticeInteractorInput = null;
        }
        wordsPracticeInteractorInput.requestSpacedRepetition();
    }

    @Override // com.lolaspeak.lolaspeak.modules.wordspractice.activity.WordsPracticeActivityInput
    public void displayRewardScreen(List<Integer> words, int correctAmount, int exercisesAmount, int wordsLearnedBeforePractice, int wordsInProgressBeforePractice) {
        Intrinsics.checkNotNullParameter(words, "words");
        WordsPracticeRouterInput wordsPracticeRouterInput = this.router;
        if (wordsPracticeRouterInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("router");
            wordsPracticeRouterInput = null;
        }
        wordsPracticeRouterInput.openRewardScreen(this.wordsRewardResultLauncher, words, correctAmount, exercisesAmount, wordsLearnedBeforePractice, wordsInProgressBeforePractice);
    }

    @Override // com.lolaspeak.lolaspeak.modules.wordspractice.activity.WordsPracticeActivityInput
    public void displayGrammarRewardScreen(int quality, boolean nextPracticeAvailable) {
        WordsPracticeRouterInput wordsPracticeRouterInput = this.router;
        if (wordsPracticeRouterInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("router");
            wordsPracticeRouterInput = null;
        }
        wordsPracticeRouterInput.openGrammarRewardScreen(this.grammarRewardResultLauncher, quality, nextPracticeAvailable);
    }

    @Override // com.lolaspeak.lolaspeak.modules.wordspractice.activity.WordsPracticeActivityInput
    public void displayActivityPackIdAndWordsResult(int packId, List<Integer> words) {
        Intrinsics.checkNotNullParameter(words, "words");
        Intent intent = new Intent();
        intent.putExtra("PACK_ID_EXTRA", packId);
        intent.putExtra("WORDS_TO_LEARN_EXTRA", CollectionsKt.toIntArray(words));
        setResult(-1, intent);
    }

    @Override // com.lolaspeak.lolaspeak.modules.wordspractice.activity.WordsPracticeActivityInput
    public void displayRecognitionResult(int index, String textSource, String hypothesis, List<WordIndex> indices) {
        Intrinsics.checkNotNullParameter(textSource, "textSource");
        Intrinsics.checkNotNullParameter(hypothesis, "hypothesis");
        Intrinsics.checkNotNullParameter(indices, "indices");
        SpeakItemViewHolder viewSpeakItemViewHolder = getViewSpeakItemViewHolder(index);
        if (viewSpeakItemViewHolder != null) {
            viewSpeakItemViewHolder.onRecognitionResult(textSource, hypothesis, indices);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.wordspractice.activity.WordsPracticeActivityInput
    public void displayRecognitionProcessing(int index) {
        SpeakItemViewHolder viewSpeakItemViewHolder = getViewSpeakItemViewHolder(index);
        if (viewSpeakItemViewHolder != null) {
            viewSpeakItemViewHolder.showProcessingState();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.wordspractice.activity.WordsPracticeActivityInput
    public void displayRecordingFinished(int index, String filepath) {
        Intrinsics.checkNotNullParameter(filepath, "filepath");
        SpeakItemViewHolder viewSpeakItemViewHolder = getViewSpeakItemViewHolder(index);
        if (viewSpeakItemViewHolder != null) {
            viewSpeakItemViewHolder.onRecordingFinished(filepath);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.wordspractice.activity.WordsPracticeActivityInput
    public void displayFinalRecognitionResult(int index) {
        SpeakItemViewHolder viewSpeakItemViewHolder = getViewSpeakItemViewHolder(index);
        if (viewSpeakItemViewHolder != null) {
            viewSpeakItemViewHolder.onFinalResult();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.wordspractice.activity.WordsPracticeActivityInput
    public void displayRecognitionError(int index) {
        SpeakItemViewHolder viewSpeakItemViewHolder = getViewSpeakItemViewHolder(index);
        if (viewSpeakItemViewHolder != null) {
            viewSpeakItemViewHolder.onRecognitionError();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.wordspractice.activity.WordsPracticeActivityInput
    public void displayUserIsSpeaking(int index, boolean speaking) {
        SpeakItemViewHolder viewSpeakItemViewHolder = getViewSpeakItemViewHolder(index);
        if (viewSpeakItemViewHolder != null) {
            viewSpeakItemViewHolder.onUserIsSpeaking(speaking);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.wordspractice.activity.WordsPracticeActivityInput
    public void displayUserSpeechAmplitude(int index, int amplitude) {
        SpeakItemViewHolder viewSpeakItemViewHolder = getViewSpeakItemViewHolder(index);
        if (viewSpeakItemViewHolder != null) {
            viewSpeakItemViewHolder.onUserSpeechAmplitude(amplitude);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.wordspractice.activity.WordsPracticeActivityInput
    public void displayExtraRecognitionText(int index, String recognizedText) {
        Intrinsics.checkNotNullParameter(recognizedText, "recognizedText");
        SpeakItemViewHolder viewSpeakItemViewHolder = getViewSpeakItemViewHolder(index);
        if (viewSpeakItemViewHolder != null) {
            viewSpeakItemViewHolder.onExtraRecognitionComplete(recognizedText);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.wordspractice.activity.WordsPracticeActivityInput
    public void displayCantSpeakHint() {
        WordsPracticeRouterInput wordsPracticeRouterInput = this.router;
        if (wordsPracticeRouterInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("router");
            wordsPracticeRouterInput = null;
        }
        wordsPracticeRouterInput.openCantSpeakHint();
    }

    @Override // com.lolaspeak.lolaspeak.modules.wordspractice.activity.WordsPracticeActivityInput
    public void displayLanguagesScreen() {
        WordsPracticeRouterInput wordsPracticeRouterInput = this.router;
        if (wordsPracticeRouterInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("router");
            wordsPracticeRouterInput = null;
        }
        wordsPracticeRouterInput.openLanguagesScreen(this.languagesLauncher);
    }

    @Override // com.lolaspeak.lolaspeak.modules.wordspractice.activity.WordsPracticeActivityInput
    public void displayActivityNextPracticeResult(GrammarNextPractice nextPractice) {
        Intrinsics.checkNotNullParameter(nextPractice, "nextPractice");
        Intent intent = new Intent();
        intent.putExtra("NEXT_PRACTICE_EXTRA", nextPractice);
        setResult(-1, intent);
    }

    @Override // com.lolaspeak.lolaspeak.modules.wordspractice.activity.WordsPracticeActivityInput
    public void displayTheoryButtonState(boolean visible) {
        ActivityWordsPracticeBinding activityWordsPracticeBinding = this.binding;
        if (activityWordsPracticeBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityWordsPracticeBinding = null;
        }
        TextView theoryButton = activityWordsPracticeBinding.theoryButton;
        Intrinsics.checkNotNullExpressionValue(theoryButton, "theoryButton");
        theoryButton.setVisibility(visible ? 0 : 8);
    }

    @Override // com.lolaspeak.lolaspeak.modules.wordspractice.activity.WordsPracticeActivityInput
    public void displayTheory(int theoryId) {
        WordsPracticeRouterInput wordsPracticeRouterInput = this.router;
        if (wordsPracticeRouterInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("router");
            wordsPracticeRouterInput = null;
        }
        wordsPracticeRouterInput.openTheory(theoryId);
    }

    @Override // com.lolaspeak.lolaspeak.modules.wordspractice.activity.WordsPracticeActivityInput
    public void playCongratulationAudio() {
        MediaPlayer create = MediaPlayer.create(this, R.raw.pronunciation_success);
        this.congratulationAudioPlayer = create;
        Intrinsics.checkNotNull(create);
        create.setVolume(0.1f, 0.1f);
        MediaPlayer mediaPlayer = this.congratulationAudioPlayer;
        Intrinsics.checkNotNull(mediaPlayer);
        mediaPlayer.start();
    }

    @Override // com.lolaspeak.lolaspeak.modules.wordspractice.activity.WordsPracticeActivityInput
    public void stopCongratulationAudio() {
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

    @Override // com.lolaspeak.lolaspeak.modules.wordspractice.activity.WordsPracticeActivityInput
    public void showLoader() {
        ActivityWordsPracticeBinding activityWordsPracticeBinding = this.binding;
        if (activityWordsPracticeBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityWordsPracticeBinding = null;
        }
        activityWordsPracticeBinding.loader.setVisibility(0);
    }

    @Override // com.lolaspeak.lolaspeak.modules.wordspractice.activity.WordsPracticeActivityInput
    public void hideLoader() {
        ActivityWordsPracticeBinding activityWordsPracticeBinding = this.binding;
        if (activityWordsPracticeBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityWordsPracticeBinding = null;
        }
        activityWordsPracticeBinding.loader.setVisibility(8);
    }

    @Override // com.lolaspeak.lolaspeak.modules.wordspractice.activity.WordsPracticeActivityInput
    public void displayVoiceOver(String audio) {
        Intrinsics.checkNotNullParameter(audio, "audio");
        MediaItem fromUri = MediaItem.fromUri(Uri.parse(audio));
        Intrinsics.checkNotNullExpressionValue(fromUri, "fromUri(...)");
        ExoPlayer exoPlayer = this.wordAudioPlayer;
        if (exoPlayer != null) {
            exoPlayer.setMediaItem(fromUri);
        }
        ExoPlayer exoPlayer2 = this.wordAudioPlayer;
        if (exoPlayer2 != null) {
            exoPlayer2.prepare();
        }
        ExoPlayer exoPlayer3 = this.wordAudioPlayer;
        if (exoPlayer3 != null) {
            exoPlayer3.play();
        }
    }
}
