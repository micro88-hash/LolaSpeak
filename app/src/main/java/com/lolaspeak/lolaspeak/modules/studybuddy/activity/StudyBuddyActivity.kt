package com.lolaspeak.lolaspeak.modules.studybuddy.activity;

import android.animation.ObjectAnimator;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.util.Property;
import android.view.View;
import android.view.animation.LinearInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.activity.result.ActivityResult;
import androidx.activity.result.ActivityResultCallback;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AlertDialog;
import androidx.core.content.ContextCompat;
import androidx.media3.common.C;
import androidx.media3.common.MediaItem;
import androidx.media3.common.MimeTypes;
import androidx.media3.common.Player;
import androidx.media3.common.audio.AudioProcessor;
import androidx.media3.exoplayer.ExoPlayer;
import com.lolaspeak.lolaspeak.R;
import com.lolaspeak.lolaspeak.components.AmplitudeAudioProcessor;
import com.lolaspeak.lolaspeak.components.CustomAudioRenderersFactory;
import com.lolaspeak.lolaspeak.components.InnerNotificationBanner;
import com.lolaspeak.lolaspeak.components.LocalizedActivity;
import com.lolaspeak.lolaspeak.components.ScalingAmplitudeCirclesView;
import com.lolaspeak.lolaspeak.components.SegmentedProgressBar;
import com.lolaspeak.lolaspeak.databinding.ActivityStudyBuddyBinding;
import com.lolaspeak.lolaspeak.extensions.ContextExtKt;
import com.lolaspeak.lolaspeak.extensions.StringExtKt;
import com.lolaspeak.lolaspeak.extensions.ViewExtKt;
import com.lolaspeak.lolaspeak.helpers.BackgroundFactory;
import com.lolaspeak.lolaspeak.modules.studybuddy.StudyBuddyConfigurator;
import com.lolaspeak.lolaspeak.modules.studybuddy.interactor.StudyBuddyInteractorInput;
import com.lolaspeak.lolaspeak.modules.studybuddy.model.StudyBuddyMessageStep;
import com.lolaspeak.lolaspeak.modules.studybuddy.model.StudyBuddyPhraseStep;
import com.lolaspeak.lolaspeak.modules.studybuddy.model.StudyBuddyWordStep;
import com.lolaspeak.lolaspeak.modules.studybuddy.router.StudyBuddyRouterInput;
import com.lolaspeak.lolaspeak.modules.studybuddyreward.model.StudyBuddyResultItem;
import com.lolaspeak.lolaspeak.modules.words.model.WordsCollectionKind;
import com.lolaspeak.lolaspeak.networking.model.practice.WordIndex;
import com.permissionx.guolindev.PermissionX;
import com.permissionx.guolindev.callback.ExplainReasonCallback;
import com.permissionx.guolindev.callback.RequestCallback;
import com.permissionx.guolindev.request.ExplainScope;
import java.io.Serializable;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: StudyBuddyActivity.kt */
@Metadata(d1 = {"\u0000Á\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u001a\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0000*\u0001\u0017\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0012\u0010\u001e\u001a\u00020\u001f2\b\u0010 \u001a\u0004\u0018\u00010!H\u0014J\u0016\u0010\"\u001a\u00020\u001f2\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bJ\b\u0010#\u001a\u00020\u001fH\u0002J\b\u0010$\u001a\u00020\u001fH\u0003J\"\u0010%\u001a\u00020\u001f2\u0006\u0010&\u001a\u00020'2\u0010\b\u0002\u0010(\u001a\n\u0012\u0004\u0012\u00020\u001f\u0018\u00010)H\u0002J\b\u0010*\u001a\u00020\u001fH\u0002J$\u0010+\u001a\u00020\u001f2\b\b\u0001\u0010,\u001a\u00020-2\u0010\b\u0002\u0010(\u001a\n\u0012\u0004\u0012\u00020\u001f\u0018\u00010)H\u0002J\b\u0010.\u001a\u00020\u001fH\u0014J\b\u0010/\u001a\u00020\u001fH\u0014J\b\u00100\u001a\u00020\u001fH\u0014J\b\u00101\u001a\u00020\u001fH\u0014J\b\u00102\u001a\u00020\u001fH\u0014J\b\u00103\u001a\u00020\u001fH\u0016J\u0010\u00104\u001a\u00020\u001f2\u0006\u00105\u001a\u000206H\u0016J\b\u00107\u001a\u00020\u001fH\u0016J\b\u00108\u001a\u00020\u001fH\u0016J\b\u00109\u001a\u00020\u001fH\u0016J\u0010\u0010:\u001a\u00020\u001f2\u0006\u0010;\u001a\u00020<H\u0016J\u0018\u0010=\u001a\u00020\u001f2\u0006\u0010;\u001a\u00020>2\u0006\u0010?\u001a\u000206H\u0016J\u0018\u0010@\u001a\u00020\u001f2\u0006\u0010;\u001a\u00020A2\u0006\u0010?\u001a\u000206H\u0016J0\u0010B\u001a\u00020\u001f2\u0006\u0010C\u001a\u00020D2\u0006\u0010E\u001a\u00020'2\u0006\u0010F\u001a\u00020'2\u0006\u0010G\u001a\u00020-2\u0006\u0010?\u001a\u000206H\u0002J\u0010\u0010H\u001a\u00020\u001f2\u0006\u0010I\u001a\u00020-H\u0016J\u0010\u0010J\u001a\u00020\u001f2\u0006\u0010K\u001a\u00020-H\u0016J\b\u0010L\u001a\u00020\u001fH\u0016J\u0010\u0010M\u001a\u00020\u001f2\u0006\u0010N\u001a\u000206H\u0016J\b\u0010O\u001a\u00020\u001fH\u0002J\b\u0010P\u001a\u00020\u001fH\u0002J\b\u0010Q\u001a\u00020\u001fH\u0016J\b\u0010R\u001a\u00020\u001fH\u0016J\u0010\u0010S\u001a\u00020\u001f2\u0006\u0010T\u001a\u00020'H\u0016J\u0018\u0010U\u001a\u00020\u001f2\u0006\u0010T\u001a\u00020'2\u0006\u0010V\u001a\u000206H\u0016J,\u0010W\u001a\u00020\u001f2\u0006\u0010T\u001a\u00020'2\b\b\u0001\u0010X\u001a\u00020-2\b\b\u0001\u0010Y\u001a\u00020-2\u0006\u0010V\u001a\u000206H\u0002J\u0010\u0010Z\u001a\u00020\u001f2\u0006\u0010;\u001a\u00020>H\u0016J\u0010\u0010[\u001a\u00020\u001f2\u0006\u0010;\u001a\u00020AH\u0016J\b\u0010\\\u001a\u00020\u001fH\u0016J\u0016\u0010]\u001a\u00020\u001f2\f\u0010^\u001a\b\u0012\u0004\u0012\u00020`0_H\u0016J\b\u0010a\u001a\u00020\u001fH\u0016J\u0010\u0010b\u001a\u00020\u001f2\u0006\u0010;\u001a\u00020>H\u0016J\u0010\u0010c\u001a\u00020\u001f2\u0006\u0010;\u001a\u00020AH\u0016J\u0018\u0010d\u001a\u00020\u001f2\u0006\u0010e\u001a\u00020'2\u0006\u0010f\u001a\u000206H\u0016J\u0010\u0010g\u001a\u00020\u001f2\u0006\u0010h\u001a\u00020'H\u0016J\b\u0010i\u001a\u00020\u001fH\u0016J \u0010j\u001a\u00020\u001f2\u0006\u0010k\u001a\u00020'2\u0006\u0010l\u001a\u00020m2\u0006\u0010n\u001a\u00020-H\u0016JL\u0010o\u001a\u00020\u001f2\u0006\u0010p\u001a\u00020'2\u0006\u0010q\u001a\u00020'2\u0006\u0010T\u001a\u00020'2\u0006\u0010r\u001a\u00020'2\f\u0010s\u001a\b\u0012\u0004\u0012\u00020t0_2\f\u0010u\u001a\b\u0012\u0004\u0012\u00020t0_2\u0006\u0010v\u001a\u000206H\u0016J!\u0010w\u001a\u00020\u001f2\b\u0010x\u001a\u0004\u0018\u00010-2\b\u0010y\u001a\u0004\u0018\u00010-H\u0016¢\u0006\u0002\u0010zJ\u0010\u0010{\u001a\u00020\u001f2\u0006\u0010|\u001a\u00020'H\u0016J\b\u0010}\u001a\u00020\u001fH\u0002J&\u0010~\u001a\u00020\u001f2\u0006\u0010\u007f\u001a\u00020'2\u0014\u0010\u0080\u0001\u001a\u000f\u0012\u0004\u0012\u000206\u0012\u0004\u0012\u00020\u001f0\u0081\u0001H\u0002R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\fX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0016\u001a\u00020\u0017X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0018R\u001c\u0010\u0019\u001a\u0010\u0012\f\u0012\n \u001c*\u0004\u0018\u00010\u001b0\u001b0\u001aX\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\u001d\u001a\u0010\u0012\f\u0012\n \u001c*\u0004\u0018\u00010\u001b0\u001b0\u001aX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0082\u0001"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/studybuddy/activity/StudyBuddyActivity;", "Lcom/lolaspeak/lolaspeak/components/LocalizedActivity;", "Lcom/lolaspeak/lolaspeak/modules/studybuddy/activity/StudyBuddyActivityInput;", "<init>", "()V", "interactor", "Lcom/lolaspeak/lolaspeak/modules/studybuddy/interactor/StudyBuddyInteractorInput;", "router", "Lcom/lolaspeak/lolaspeak/modules/studybuddy/router/StudyBuddyRouterInput;", "binding", "Lcom/lolaspeak/lolaspeak/databinding/ActivityStudyBuddyBinding;", "tasksPlayer", "Landroidx/media3/exoplayer/ExoPlayer;", "shortSoundsPlayer", "amplitudeProcessor", "Lcom/lolaspeak/lolaspeak/components/AmplitudeAudioProcessor;", "uiHandler", "Landroid/os/Handler;", "tasksPlayerCompletionCallback", "Landroidx/media3/common/Player$Listener;", "starImageAnimator", "Landroid/animation/ObjectAnimator;", "updateAmplitudeRunnable", "com/lolaspeak/lolaspeak/modules/studybuddy/activity/StudyBuddyActivity$updateAmplitudeRunnable$1", "Lcom/lolaspeak/lolaspeak/modules/studybuddy/activity/StudyBuddyActivity$updateAmplitudeRunnable$1;", "rewardResultLauncher", "Landroidx/activity/result/ActivityResultLauncher;", "Landroid/content/Intent;", "kotlin.jvm.PlatformType", "wordsCollectionSelectorLauncher", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "configure", "configureView", "initializeTasksPlayer", "playTaskSound", "mediaUri", "", "onComplete", "Lkotlin/Function0;", "initializeShortSoundsPlayer", "playShortSound", "soundRes", "", "onStart", "onResume", "onPause", "onStop", "onDestroy", "close", "displayLoaderState", "visible", "", "displayPermissionRequest", "displayPermissionCheckSuccess", "displayMediaVolumeMutedAlert", "displayMessageStep", "step", "Lcom/lolaspeak/lolaspeak/modules/studybuddy/model/StudyBuddyMessageStep;", "displayWordStep", "Lcom/lolaspeak/lolaspeak/modules/studybuddy/model/StudyBuddyWordStep;", "isRepeatAfterMistake", "displayPhraseStep", "Lcom/lolaspeak/lolaspeak/modules/studybuddy/model/StudyBuddyPhraseStep;", "displayStep", "targetTextView", "Landroid/widget/TextView;", "text", "audio", "progress", "displayInitialUIState", "stepsCount", "displayUserSpeechAmplitude", "amplitude", "displayStartRecording", "displayUserIsSpeaking", "speaking", "startWaitingAnimation", "stopWaitingAnimation", "displayRecordingAnimation", "displayRecordingFinished", "displayAnswerIsCorrect", "recognizedText", "displayAnswerIsIncorrect", "showMistakeButton", "displayUserAnswer", "colorRes", "imageRes", "displayCorrectedWordAnswer", "displayCorrectedPhraseAnswer", "displayTaskAudioStop", "displayRewardScreen", "resultItems", "", "Lcom/lolaspeak/lolaspeak/modules/studybuddyreward/model/StudyBuddyResultItem;", "displayMessageStepPause", "displayWordStepPause", "displayPhraseStepPause", "displayHint", "hintText", "favoritesAvailable", "displayHintAudio", "hintAudio", "displayWordsCollectionSelector", "displayFavoritesScreen", "phraseText", "wordsCollectionKind", "Lcom/lolaspeak/lolaspeak/modules/words/model/WordsCollectionKind;", "wordsUserPackId", "displayMistakeDetails", "originalText", "originalTextEnglish", "correctedText", "mistakeIndices", "Lcom/lolaspeak/lolaspeak/networking/model/practice/WordIndex;", "improvedIndices", "incorrectMeaning", "displayIssueReportModal", "wordId", "phraseId", "(Ljava/lang/Integer;Ljava/lang/Integer;)V", "displayWordAddedNotification", "word", "resetUiVisibility", "checkPermission", "permission", "result", "Lkotlin/Function1;", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class StudyBuddyActivity extends LocalizedActivity implements StudyBuddyActivityInput {
    private ActivityStudyBuddyBinding binding;
    private StudyBuddyInteractorInput interactor;
    private final ActivityResultLauncher<Intent> rewardResultLauncher;
    private StudyBuddyRouterInput router;
    private ExoPlayer shortSoundsPlayer;
    private ObjectAnimator starImageAnimator;
    private ExoPlayer tasksPlayer;
    private Player.Listener tasksPlayerCompletionCallback;
    private final ActivityResultLauncher<Intent> wordsCollectionSelectorLauncher;
    private AmplitudeAudioProcessor amplitudeProcessor = new AmplitudeAudioProcessor();
    private final Handler uiHandler = new Handler(Looper.getMainLooper());
    private final StudyBuddyActivity$updateAmplitudeRunnable$1 updateAmplitudeRunnable = new StudyBuddyActivity$updateAmplitudeRunnable$1(this);

    public StudyBuddyActivity() {
        ActivityResultLauncher<Intent> registerForActivityResult = registerForActivityResult(new ActivityResultContracts.StartActivityForResult(), new ActivityResultCallback() { // from class: com.lolaspeak.lolaspeak.modules.studybuddy.activity.StudyBuddyActivity$$ExternalSyntheticLambda7
            @Override // androidx.activity.result.ActivityResultCallback
            public final void onActivityResult(Object obj) {
                StudyBuddyActivity.rewardResultLauncher$lambda$0(StudyBuddyActivity.this, (ActivityResult) obj);
            }
        });
        Intrinsics.checkNotNullExpressionValue(registerForActivityResult, "registerForActivityResult(...)");
        this.rewardResultLauncher = registerForActivityResult;
        ActivityResultLauncher<Intent> registerForActivityResult2 = registerForActivityResult(new ActivityResultContracts.StartActivityForResult(), new ActivityResultCallback() { // from class: com.lolaspeak.lolaspeak.modules.studybuddy.activity.StudyBuddyActivity$$ExternalSyntheticLambda8
            @Override // androidx.activity.result.ActivityResultCallback
            public final void onActivityResult(Object obj) {
                StudyBuddyActivity.wordsCollectionSelectorLauncher$lambda$0(StudyBuddyActivity.this, (ActivityResult) obj);
            }
        });
        Intrinsics.checkNotNullExpressionValue(registerForActivityResult2, "registerForActivityResult(...)");
        this.wordsCollectionSelectorLauncher = registerForActivityResult2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void rewardResultLauncher$lambda$0(StudyBuddyActivity studyBuddyActivity, ActivityResult activityResult) {
        StudyBuddyInteractorInput studyBuddyInteractorInput = null;
        if (activityResult.getResultCode() == -1 && activityResult.getData() != null) {
            Intent data = activityResult.getData();
            Intrinsics.checkNotNull(data);
            boolean booleanExtra = data.getBooleanExtra("TRY_AGAIN_EXTRA", false);
            Intent data2 = activityResult.getData();
            Intrinsics.checkNotNull(data2);
            boolean booleanExtra2 = data2.getBooleanExtra("NEXT_PRACTICE_EXTRA", false);
            if (booleanExtra) {
                StudyBuddyInteractorInput studyBuddyInteractorInput2 = studyBuddyActivity.interactor;
                if (studyBuddyInteractorInput2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("interactor");
                } else {
                    studyBuddyInteractorInput = studyBuddyInteractorInput2;
                }
                studyBuddyInteractorInput.tryAgainFromReward();
                return;
            }
            if (booleanExtra2) {
                StudyBuddyInteractorInput studyBuddyInteractorInput3 = studyBuddyActivity.interactor;
                if (studyBuddyInteractorInput3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("interactor");
                } else {
                    studyBuddyInteractorInput = studyBuddyInteractorInput3;
                }
                studyBuddyInteractorInput.newPracticeFromReward();
                return;
            }
            StudyBuddyInteractorInput studyBuddyInteractorInput4 = studyBuddyActivity.interactor;
            if (studyBuddyInteractorInput4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("interactor");
            } else {
                studyBuddyInteractorInput = studyBuddyInteractorInput4;
            }
            studyBuddyInteractorInput.requestClose();
            return;
        }
        StudyBuddyInteractorInput studyBuddyInteractorInput5 = studyBuddyActivity.interactor;
        if (studyBuddyInteractorInput5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
        } else {
            studyBuddyInteractorInput = studyBuddyInteractorInput5;
        }
        studyBuddyInteractorInput.requestClose();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void wordsCollectionSelectorLauncher$lambda$0(StudyBuddyActivity studyBuddyActivity, ActivityResult activityResult) {
        if (activityResult.getResultCode() != -1 || activityResult.getData() == null) {
            return;
        }
        Intent data = activityResult.getData();
        Intrinsics.checkNotNull(data);
        int intExtra = data.getIntExtra("WORDS_USER_PACK_ID_EXTRA", 0);
        Intent data2 = activityResult.getData();
        Intrinsics.checkNotNull(data2);
        Serializable serializableExtra = data2.getSerializableExtra("WORDS_COLLECTION_KIND_EXTRA");
        StudyBuddyInteractorInput studyBuddyInteractorInput = null;
        WordsCollectionKind wordsCollectionKind = serializableExtra instanceof WordsCollectionKind ? (WordsCollectionKind) serializableExtra : null;
        if (wordsCollectionKind != null) {
            StudyBuddyInteractorInput studyBuddyInteractorInput2 = studyBuddyActivity.interactor;
            if (studyBuddyInteractorInput2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("interactor");
            } else {
                studyBuddyInteractorInput = studyBuddyInteractorInput2;
            }
            studyBuddyInteractorInput.requestFavoritesAdd(wordsCollectionKind, intExtra);
        }
    }

    @Override // com.lolaspeak.lolaspeak.components.LocalizedActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ActivityStudyBuddyBinding inflate = ActivityStudyBuddyBinding.inflate(getLayoutInflater());
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        this.binding = inflate;
        StudyBuddyInteractorInput studyBuddyInteractorInput = null;
        if (inflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            inflate = null;
        }
        setContentView(inflate.getRoot());
        getWindow().addFlags(128);
        StudyBuddyConfigurator.INSTANCE.configure(this);
        configureView();
        StudyBuddyInteractorInput studyBuddyInteractorInput2 = this.interactor;
        if (studyBuddyInteractorInput2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
        } else {
            studyBuddyInteractorInput = studyBuddyInteractorInput2;
        }
        studyBuddyInteractorInput.requestPermissions();
    }

    public final void configure(StudyBuddyInteractorInput interactor, StudyBuddyRouterInput router) {
        Intrinsics.checkNotNullParameter(interactor, "interactor");
        Intrinsics.checkNotNullParameter(router, "router");
        this.interactor = interactor;
        this.router = router;
    }

    private final void configureView() {
        ActivityStudyBuddyBinding activityStudyBuddyBinding = this.binding;
        ActivityStudyBuddyBinding activityStudyBuddyBinding2 = null;
        if (activityStudyBuddyBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityStudyBuddyBinding = null;
        }
        StudyBuddyActivity studyBuddyActivity = this;
        Drawable segmentedProgressNormal$default = BackgroundFactory.segmentedProgressNormal$default(BackgroundFactory.INSTANCE, studyBuddyActivity, 0.0f, 0.0f, 6, null);
        Drawable segmentedProgressCurrent$default = BackgroundFactory.segmentedProgressCurrent$default(BackgroundFactory.INSTANCE, studyBuddyActivity, 0.0f, 0.0f, 6, null);
        ActivityStudyBuddyBinding activityStudyBuddyBinding3 = this.binding;
        if (activityStudyBuddyBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityStudyBuddyBinding3 = null;
        }
        activityStudyBuddyBinding3.segmentedProgressBar.setNormalBackground(segmentedProgressNormal$default);
        ActivityStudyBuddyBinding activityStudyBuddyBinding4 = this.binding;
        if (activityStudyBuddyBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityStudyBuddyBinding4 = null;
        }
        activityStudyBuddyBinding4.segmentedProgressBar.setCurrentBackground(segmentedProgressCurrent$default);
        ActivityStudyBuddyBinding activityStudyBuddyBinding5 = this.binding;
        if (activityStudyBuddyBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            activityStudyBuddyBinding2 = activityStudyBuddyBinding5;
        }
        activityStudyBuddyBinding2.segmentedProgressBar.setPassedBackground(segmentedProgressCurrent$default);
        activityStudyBuddyBinding.closeButton.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.studybuddy.activity.StudyBuddyActivity$$ExternalSyntheticLambda12
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                StudyBuddyActivity.configureView$lambda$0$0(StudyBuddyActivity.this, view);
            }
        });
        activityStudyBuddyBinding.issueButton.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.studybuddy.activity.StudyBuddyActivity$$ExternalSyntheticLambda13
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                StudyBuddyActivity.configureView$lambda$0$1(StudyBuddyActivity.this, view);
            }
        });
        activityStudyBuddyBinding.pauseButton.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.studybuddy.activity.StudyBuddyActivity$$ExternalSyntheticLambda14
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                StudyBuddyActivity.configureView$lambda$0$2(StudyBuddyActivity.this, view);
            }
        });
        activityStudyBuddyBinding.resumeButton.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.studybuddy.activity.StudyBuddyActivity$$ExternalSyntheticLambda15
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                StudyBuddyActivity.configureView$lambda$0$3(StudyBuddyActivity.this, view);
            }
        });
        activityStudyBuddyBinding.showHintButton.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.studybuddy.activity.StudyBuddyActivity$$ExternalSyntheticLambda16
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                StudyBuddyActivity.configureView$lambda$0$4(StudyBuddyActivity.this, view);
            }
        });
        activityStudyBuddyBinding.playHintButton.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.studybuddy.activity.StudyBuddyActivity$$ExternalSyntheticLambda17
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                StudyBuddyActivity.configureView$lambda$0$5(StudyBuddyActivity.this, view);
            }
        });
        activityStudyBuddyBinding.favoritesButton.setBackground(BackgroundFactory.secondaryButton$default(BackgroundFactory.INSTANCE, studyBuddyActivity, 0.0f, 0.0f, 6, null));
        activityStudyBuddyBinding.favoritesButton.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.studybuddy.activity.StudyBuddyActivity$$ExternalSyntheticLambda18
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                StudyBuddyActivity.configureView$lambda$0$6(StudyBuddyActivity.this, view);
            }
        });
        activityStudyBuddyBinding.mistakeButton.setBackground(BackgroundFactory.secondaryButton$default(BackgroundFactory.INSTANCE, studyBuddyActivity, 0.0f, 0.0f, 6, null));
        activityStudyBuddyBinding.mistakeButton.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.studybuddy.activity.StudyBuddyActivity$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                StudyBuddyActivity.configureView$lambda$0$7(StudyBuddyActivity.this, view);
            }
        });
        activityStudyBuddyBinding.skipButton.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.studybuddy.activity.StudyBuddyActivity$$ExternalSyntheticLambda2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                StudyBuddyActivity.configureView$lambda$0$8(StudyBuddyActivity.this, view);
            }
        });
        initializeTasksPlayer();
        initializeShortSoundsPlayer();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void configureView$lambda$0$0(StudyBuddyActivity studyBuddyActivity, View view) {
        StudyBuddyInteractorInput studyBuddyInteractorInput = studyBuddyActivity.interactor;
        StudyBuddyInteractorInput studyBuddyInteractorInput2 = null;
        if (studyBuddyInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            studyBuddyInteractorInput = null;
        }
        studyBuddyInteractorInput.trackCloseEvent();
        StudyBuddyInteractorInput studyBuddyInteractorInput3 = studyBuddyActivity.interactor;
        if (studyBuddyInteractorInput3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
        } else {
            studyBuddyInteractorInput2 = studyBuddyInteractorInput3;
        }
        studyBuddyInteractorInput2.requestClose();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void configureView$lambda$0$1(StudyBuddyActivity studyBuddyActivity, View view) {
        Intrinsics.checkNotNull(view);
        ViewExtKt.performHapticFeedback(view);
        StudyBuddyInteractorInput studyBuddyInteractorInput = studyBuddyActivity.interactor;
        if (studyBuddyInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            studyBuddyInteractorInput = null;
        }
        studyBuddyInteractorInput.reportIssue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void configureView$lambda$0$2(StudyBuddyActivity studyBuddyActivity, View view) {
        Intrinsics.checkNotNull(view);
        ViewExtKt.performHapticFeedback(view);
        StudyBuddyInteractorInput studyBuddyInteractorInput = studyBuddyActivity.interactor;
        StudyBuddyInteractorInput studyBuddyInteractorInput2 = null;
        if (studyBuddyInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            studyBuddyInteractorInput = null;
        }
        studyBuddyInteractorInput.trackPauseEvent();
        StudyBuddyInteractorInput studyBuddyInteractorInput3 = studyBuddyActivity.interactor;
        if (studyBuddyInteractorInput3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
        } else {
            studyBuddyInteractorInput2 = studyBuddyInteractorInput3;
        }
        studyBuddyInteractorInput2.requestPause();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void configureView$lambda$0$3(StudyBuddyActivity studyBuddyActivity, View view) {
        Intrinsics.checkNotNull(view);
        ViewExtKt.performHapticFeedback(view);
        StudyBuddyInteractorInput studyBuddyInteractorInput = studyBuddyActivity.interactor;
        if (studyBuddyInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            studyBuddyInteractorInput = null;
        }
        studyBuddyInteractorInput.requestResume();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void configureView$lambda$0$4(StudyBuddyActivity studyBuddyActivity, View view) {
        Intrinsics.checkNotNull(view);
        ViewExtKt.performHapticFeedback(view);
        StudyBuddyInteractorInput studyBuddyInteractorInput = studyBuddyActivity.interactor;
        if (studyBuddyInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            studyBuddyInteractorInput = null;
        }
        studyBuddyInteractorInput.requestHint();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void configureView$lambda$0$5(StudyBuddyActivity studyBuddyActivity, View view) {
        Intrinsics.checkNotNull(view);
        ViewExtKt.performHapticFeedback(view);
        StudyBuddyInteractorInput studyBuddyInteractorInput = studyBuddyActivity.interactor;
        if (studyBuddyInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            studyBuddyInteractorInput = null;
        }
        studyBuddyInteractorInput.requestHintAudio();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void configureView$lambda$0$6(StudyBuddyActivity studyBuddyActivity, View view) {
        Intrinsics.checkNotNull(view);
        ViewExtKt.performHapticFeedback(view);
        StudyBuddyInteractorInput studyBuddyInteractorInput = studyBuddyActivity.interactor;
        if (studyBuddyInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            studyBuddyInteractorInput = null;
        }
        studyBuddyInteractorInput.requestWordsCollectionSelector();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void configureView$lambda$0$7(StudyBuddyActivity studyBuddyActivity, View view) {
        Intrinsics.checkNotNull(view);
        ViewExtKt.performHapticFeedback(view);
        StudyBuddyInteractorInput studyBuddyInteractorInput = studyBuddyActivity.interactor;
        if (studyBuddyInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            studyBuddyInteractorInput = null;
        }
        studyBuddyInteractorInput.requestMistakeDetails();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void configureView$lambda$0$8(StudyBuddyActivity studyBuddyActivity, View view) {
        Intrinsics.checkNotNull(view);
        ViewExtKt.performHapticFeedback(view);
        StudyBuddyInteractorInput studyBuddyInteractorInput = studyBuddyActivity.interactor;
        if (studyBuddyInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            studyBuddyInteractorInput = null;
        }
        studyBuddyInteractorInput.requestSkip();
    }

    private final void initializeTasksPlayer() {
        StudyBuddyActivity studyBuddyActivity = this;
        ExoPlayer build = new ExoPlayer.Builder(studyBuddyActivity).setRenderersFactory(new CustomAudioRenderersFactory(studyBuddyActivity, new AudioProcessor[]{this.amplitudeProcessor})).build();
        Intrinsics.checkNotNullExpressionValue(build, "build(...)");
        this.tasksPlayer = build;
        if (build == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tasksPlayer");
            build = null;
        }
        build.addListener(new Player.Listener() { // from class: com.lolaspeak.lolaspeak.modules.studybuddy.activity.StudyBuddyActivity$initializeTasksPlayer$1
            @Override // androidx.media3.common.Player.Listener
            public void onIsPlayingChanged(boolean isPlaying) {
                Handler handler;
                StudyBuddyActivity$updateAmplitudeRunnable$1 studyBuddyActivity$updateAmplitudeRunnable$1;
                ActivityStudyBuddyBinding activityStudyBuddyBinding;
                Handler handler2;
                StudyBuddyActivity$updateAmplitudeRunnable$1 studyBuddyActivity$updateAmplitudeRunnable$12;
                StudyBuddyActivity$updateAmplitudeRunnable$1 studyBuddyActivity$updateAmplitudeRunnable$13;
                ActivityStudyBuddyBinding activityStudyBuddyBinding2;
                ActivityStudyBuddyBinding activityStudyBuddyBinding3 = null;
                if (isPlaying) {
                    handler2 = StudyBuddyActivity.this.uiHandler;
                    studyBuddyActivity$updateAmplitudeRunnable$12 = StudyBuddyActivity.this.updateAmplitudeRunnable;
                    handler2.removeCallbacks(studyBuddyActivity$updateAmplitudeRunnable$12);
                    studyBuddyActivity$updateAmplitudeRunnable$13 = StudyBuddyActivity.this.updateAmplitudeRunnable;
                    studyBuddyActivity$updateAmplitudeRunnable$13.run();
                    activityStudyBuddyBinding2 = StudyBuddyActivity.this.binding;
                    if (activityStudyBuddyBinding2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                    } else {
                        activityStudyBuddyBinding3 = activityStudyBuddyBinding2;
                    }
                    activityStudyBuddyBinding3.taskAmplitudeView.startAnimation();
                    return;
                }
                handler = StudyBuddyActivity.this.uiHandler;
                studyBuddyActivity$updateAmplitudeRunnable$1 = StudyBuddyActivity.this.updateAmplitudeRunnable;
                handler.removeCallbacks(studyBuddyActivity$updateAmplitudeRunnable$1);
                activityStudyBuddyBinding = StudyBuddyActivity.this.binding;
                if (activityStudyBuddyBinding == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("binding");
                } else {
                    activityStudyBuddyBinding3 = activityStudyBuddyBinding;
                }
                activityStudyBuddyBinding3.taskAmplitudeView.stopAnimation();
            }

            @Override // androidx.media3.common.Player.Listener
            public void onPlaybackStateChanged(int playbackState) {
                Handler handler;
                StudyBuddyActivity$updateAmplitudeRunnable$1 studyBuddyActivity$updateAmplitudeRunnable$1;
                ActivityStudyBuddyBinding activityStudyBuddyBinding;
                if (playbackState == 1 || playbackState == 4) {
                    handler = StudyBuddyActivity.this.uiHandler;
                    studyBuddyActivity$updateAmplitudeRunnable$1 = StudyBuddyActivity.this.updateAmplitudeRunnable;
                    handler.removeCallbacks(studyBuddyActivity$updateAmplitudeRunnable$1);
                    activityStudyBuddyBinding = StudyBuddyActivity.this.binding;
                    if (activityStudyBuddyBinding == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("binding");
                        activityStudyBuddyBinding = null;
                    }
                    activityStudyBuddyBinding.taskAmplitudeView.stopAnimation();
                }
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ void playTaskSound$default(StudyBuddyActivity studyBuddyActivity, String str, Function0 function0, int i, Object obj) {
        if ((i & 2) != 0) {
            function0 = null;
        }
        studyBuddyActivity.playTaskSound(str, function0);
    }

    private final void playTaskSound(String mediaUri, final Function0<Unit> onComplete) {
        if (this.tasksPlayer == null) {
            initializeTasksPlayer();
        }
        MediaItem fromUri = MediaItem.fromUri(mediaUri);
        Intrinsics.checkNotNullExpressionValue(fromUri, "fromUri(...)");
        Player.Listener listener = this.tasksPlayerCompletionCallback;
        ExoPlayer exoPlayer = null;
        if (listener != null) {
            ExoPlayer exoPlayer2 = this.tasksPlayer;
            if (exoPlayer2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tasksPlayer");
                exoPlayer2 = null;
            }
            exoPlayer2.removeListener(listener);
        }
        Player.Listener listener2 = new Player.Listener() { // from class: com.lolaspeak.lolaspeak.modules.studybuddy.activity.StudyBuddyActivity$playTaskSound$2
            @Override // androidx.media3.common.Player.Listener
            public void onPlaybackStateChanged(int playbackState) {
                ExoPlayer exoPlayer3;
                if (playbackState == 4) {
                    exoPlayer3 = StudyBuddyActivity.this.tasksPlayer;
                    if (exoPlayer3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("tasksPlayer");
                        exoPlayer3 = null;
                    }
                    exoPlayer3.removeListener(this);
                    Function0<Unit> function0 = onComplete;
                    if (function0 != null) {
                        function0.invoke();
                    }
                }
            }
        };
        ExoPlayer exoPlayer3 = this.tasksPlayer;
        if (exoPlayer3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tasksPlayer");
            exoPlayer3 = null;
        }
        Player.Listener listener3 = listener2;
        exoPlayer3.addListener(listener3);
        this.tasksPlayerCompletionCallback = listener3;
        ExoPlayer exoPlayer4 = this.tasksPlayer;
        if (exoPlayer4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tasksPlayer");
            exoPlayer4 = null;
        }
        exoPlayer4.setMediaItem(fromUri);
        ExoPlayer exoPlayer5 = this.tasksPlayer;
        if (exoPlayer5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tasksPlayer");
            exoPlayer5 = null;
        }
        exoPlayer5.prepare();
        ExoPlayer exoPlayer6 = this.tasksPlayer;
        if (exoPlayer6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tasksPlayer");
        } else {
            exoPlayer = exoPlayer6;
        }
        exoPlayer.setPlayWhenReady(true);
    }

    private final void initializeShortSoundsPlayer() {
        ExoPlayer build = new ExoPlayer.Builder(this).build();
        Intrinsics.checkNotNullExpressionValue(build, "build(...)");
        this.shortSoundsPlayer = build;
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ void playShortSound$default(StudyBuddyActivity studyBuddyActivity, int i, Function0 function0, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            function0 = null;
        }
        studyBuddyActivity.playShortSound(i, function0);
    }

    private final void playShortSound(int soundRes, final Function0<Unit> onComplete) {
        if (this.shortSoundsPlayer == null) {
            initializeShortSoundsPlayer();
        }
        MediaItem fromUri = MediaItem.fromUri(new Uri.Builder().scheme("android.resource").path(String.valueOf(soundRes)).build());
        Intrinsics.checkNotNullExpressionValue(fromUri, "fromUri(...)");
        ExoPlayer exoPlayer = this.shortSoundsPlayer;
        ExoPlayer exoPlayer2 = null;
        if (exoPlayer == null) {
            Intrinsics.throwUninitializedPropertyAccessException("shortSoundsPlayer");
            exoPlayer = null;
        }
        exoPlayer.addListener(new Player.Listener() { // from class: com.lolaspeak.lolaspeak.modules.studybuddy.activity.StudyBuddyActivity$playShortSound$1
            @Override // androidx.media3.common.Player.Listener
            public void onPlaybackStateChanged(int playbackState) {
                ExoPlayer exoPlayer3;
                if (playbackState == 4) {
                    exoPlayer3 = StudyBuddyActivity.this.shortSoundsPlayer;
                    if (exoPlayer3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("shortSoundsPlayer");
                        exoPlayer3 = null;
                    }
                    exoPlayer3.removeListener(this);
                    Function0<Unit> function0 = onComplete;
                    if (function0 != null) {
                        function0.invoke();
                    }
                }
            }
        });
        ExoPlayer exoPlayer3 = this.shortSoundsPlayer;
        if (exoPlayer3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("shortSoundsPlayer");
            exoPlayer3 = null;
        }
        exoPlayer3.setMediaItem(fromUri);
        ExoPlayer exoPlayer4 = this.shortSoundsPlayer;
        if (exoPlayer4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("shortSoundsPlayer");
            exoPlayer4 = null;
        }
        exoPlayer4.prepare();
        ExoPlayer exoPlayer5 = this.shortSoundsPlayer;
        if (exoPlayer5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("shortSoundsPlayer");
        } else {
            exoPlayer2 = exoPlayer5;
        }
        exoPlayer2.play();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onStart() {
        super.onStart();
        ExoPlayer exoPlayer = this.tasksPlayer;
        if (exoPlayer != null) {
            if (exoPlayer == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tasksPlayer");
                exoPlayer = null;
            }
            if (exoPlayer.isPlaying()) {
                this.uiHandler.removeCallbacks(this.updateAmplitudeRunnable);
                this.uiHandler.post(this.updateAmplitudeRunnable);
            }
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onResume() {
        super.onResume();
        if (ContextCompat.checkSelfPermission(this, "android.permission.RECORD_AUDIO") == 0) {
            StudyBuddyInteractorInput studyBuddyInteractorInput = this.interactor;
            if (studyBuddyInteractorInput == null) {
                Intrinsics.throwUninitializedPropertyAccessException("interactor");
                studyBuddyInteractorInput = null;
            }
            studyBuddyInteractorInput.initializeAudioRecorder();
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onPause() {
        super.onPause();
        if (isFinishing()) {
            return;
        }
        StudyBuddyInteractorInput studyBuddyInteractorInput = this.interactor;
        StudyBuddyInteractorInput studyBuddyInteractorInput2 = null;
        if (studyBuddyInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            studyBuddyInteractorInput = null;
        }
        studyBuddyInteractorInput.requestPause();
        StudyBuddyInteractorInput studyBuddyInteractorInput3 = this.interactor;
        if (studyBuddyInteractorInput3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
        } else {
            studyBuddyInteractorInput2 = studyBuddyInteractorInput3;
        }
        studyBuddyInteractorInput2.releaseAudioRecorder();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onStop() {
        super.onStop();
        this.uiHandler.removeCallbacks(this.updateAmplitudeRunnable);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        stopWaitingAnimation();
        this.uiHandler.removeCallbacks(this.updateAmplitudeRunnable);
        ExoPlayer exoPlayer = this.tasksPlayer;
        StudyBuddyInteractorInput studyBuddyInteractorInput = null;
        if (exoPlayer != null) {
            if (exoPlayer == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tasksPlayer");
                exoPlayer = null;
            }
            exoPlayer.release();
        }
        ExoPlayer exoPlayer2 = this.shortSoundsPlayer;
        if (exoPlayer2 != null) {
            if (exoPlayer2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("shortSoundsPlayer");
                exoPlayer2 = null;
            }
            exoPlayer2.release();
        }
        StudyBuddyInteractorInput studyBuddyInteractorInput2 = this.interactor;
        if (studyBuddyInteractorInput2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            studyBuddyInteractorInput2 = null;
        }
        studyBuddyInteractorInput2.releaseAudioRecorder();
        StudyBuddyInteractorInput studyBuddyInteractorInput3 = this.interactor;
        if (studyBuddyInteractorInput3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
        } else {
            studyBuddyInteractorInput = studyBuddyInteractorInput3;
        }
        studyBuddyInteractorInput.releaseSimpleRecognizer();
    }

    @Override // com.lolaspeak.lolaspeak.modules.studybuddy.activity.StudyBuddyActivityInput
    public void close() {
        StudyBuddyRouterInput studyBuddyRouterInput = this.router;
        if (studyBuddyRouterInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("router");
            studyBuddyRouterInput = null;
        }
        studyBuddyRouterInput.close();
    }

    @Override // com.lolaspeak.lolaspeak.modules.studybuddy.activity.StudyBuddyActivityInput
    public void displayLoaderState(boolean visible) {
        ActivityStudyBuddyBinding activityStudyBuddyBinding = this.binding;
        if (activityStudyBuddyBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityStudyBuddyBinding = null;
        }
        FrameLayout loader = activityStudyBuddyBinding.loader;
        Intrinsics.checkNotNullExpressionValue(loader, "loader");
        loader.setVisibility(visible ? 0 : 8);
    }

    @Override // com.lolaspeak.lolaspeak.modules.studybuddy.activity.StudyBuddyActivityInput
    public void displayPermissionRequest() {
        checkPermission("android.permission.RECORD_AUDIO", new Function1() { // from class: com.lolaspeak.lolaspeak.modules.studybuddy.activity.StudyBuddyActivity$$ExternalSyntheticLambda5
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit displayPermissionRequest$lambda$0;
                displayPermissionRequest$lambda$0 = StudyBuddyActivity.displayPermissionRequest$lambda$0(StudyBuddyActivity.this, ((Boolean) obj).booleanValue());
                return displayPermissionRequest$lambda$0;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit displayPermissionRequest$lambda$0(StudyBuddyActivity studyBuddyActivity, boolean z) {
        StudyBuddyInteractorInput studyBuddyInteractorInput = studyBuddyActivity.interactor;
        if (studyBuddyInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            studyBuddyInteractorInput = null;
        }
        studyBuddyInteractorInput.onPermissionResult(z);
        return Unit.INSTANCE;
    }

    @Override // com.lolaspeak.lolaspeak.modules.studybuddy.activity.StudyBuddyActivityInput
    public void displayPermissionCheckSuccess() {
        StudyBuddyInteractorInput studyBuddyInteractorInput = this.interactor;
        if (studyBuddyInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            studyBuddyInteractorInput = null;
        }
        studyBuddyInteractorInput.checkMediaVolume(ContextExtKt.isMediaVolumeMuted(this));
    }

    @Override // com.lolaspeak.lolaspeak.modules.studybuddy.activity.StudyBuddyActivityInput
    public void displayMediaVolumeMutedAlert() {
        new AlertDialog.Builder(this, R.style.Dialog).setTitle(R.string.screen_study_buddy_sound_off_title).setMessage(R.string.screen_study_buddy_sound_off_message).setCancelable(true).setPositiveButton(R.string.common_ok, new DialogInterface.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.studybuddy.activity.StudyBuddyActivity$$ExternalSyntheticLambda3
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                StudyBuddyActivity.displayMediaVolumeMutedAlert$lambda$0(StudyBuddyActivity.this, dialogInterface, i);
            }
        }).setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: com.lolaspeak.lolaspeak.modules.studybuddy.activity.StudyBuddyActivity$$ExternalSyntheticLambda4
            @Override // android.content.DialogInterface.OnCancelListener
            public final void onCancel(DialogInterface dialogInterface) {
                StudyBuddyActivity.displayMediaVolumeMutedAlert$lambda$1(StudyBuddyActivity.this, dialogInterface);
            }
        }).create().show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void displayMediaVolumeMutedAlert$lambda$0(StudyBuddyActivity studyBuddyActivity, DialogInterface dialogInterface, int i) {
        StudyBuddyInteractorInput studyBuddyInteractorInput = studyBuddyActivity.interactor;
        if (studyBuddyInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            studyBuddyInteractorInput = null;
        }
        studyBuddyInteractorInput.initialize();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void displayMediaVolumeMutedAlert$lambda$1(StudyBuddyActivity studyBuddyActivity, DialogInterface dialogInterface) {
        StudyBuddyInteractorInput studyBuddyInteractorInput = studyBuddyActivity.interactor;
        if (studyBuddyInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            studyBuddyInteractorInput = null;
        }
        studyBuddyInteractorInput.initialize();
    }

    @Override // com.lolaspeak.lolaspeak.modules.studybuddy.activity.StudyBuddyActivityInput
    public void displayMessageStep(StudyBuddyMessageStep step) {
        Intrinsics.checkNotNullParameter(step, "step");
        resetUiVisibility();
        ActivityStudyBuddyBinding activityStudyBuddyBinding = this.binding;
        ActivityStudyBuddyBinding activityStudyBuddyBinding2 = null;
        if (activityStudyBuddyBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityStudyBuddyBinding = null;
        }
        TextView messageTextView = activityStudyBuddyBinding.messageTextView;
        Intrinsics.checkNotNullExpressionValue(messageTextView, "messageTextView");
        messageTextView.setVisibility(0);
        ActivityStudyBuddyBinding activityStudyBuddyBinding3 = this.binding;
        if (activityStudyBuddyBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityStudyBuddyBinding3 = null;
        }
        SegmentedProgressBar segmentedProgressBar = activityStudyBuddyBinding3.segmentedProgressBar;
        Intrinsics.checkNotNullExpressionValue(segmentedProgressBar, "segmentedProgressBar");
        segmentedProgressBar.setVisibility(8);
        ActivityStudyBuddyBinding activityStudyBuddyBinding4 = this.binding;
        if (activityStudyBuddyBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            activityStudyBuddyBinding2 = activityStudyBuddyBinding4;
        }
        TextView messageTextView2 = activityStudyBuddyBinding2.messageTextView;
        Intrinsics.checkNotNullExpressionValue(messageTextView2, "messageTextView");
        displayStep(messageTextView2, step.getText(), step.getAudio(), step.getProgress(), false);
    }

    @Override // com.lolaspeak.lolaspeak.modules.studybuddy.activity.StudyBuddyActivityInput
    public void displayWordStep(StudyBuddyWordStep step, boolean isRepeatAfterMistake) {
        Intrinsics.checkNotNullParameter(step, "step");
        resetUiVisibility();
        ActivityStudyBuddyBinding activityStudyBuddyBinding = this.binding;
        ActivityStudyBuddyBinding activityStudyBuddyBinding2 = null;
        if (activityStudyBuddyBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityStudyBuddyBinding = null;
        }
        ImageButton showHintButton = activityStudyBuddyBinding.showHintButton;
        Intrinsics.checkNotNullExpressionValue(showHintButton, "showHintButton");
        showHintButton.setVisibility(0);
        ActivityStudyBuddyBinding activityStudyBuddyBinding3 = this.binding;
        if (activityStudyBuddyBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityStudyBuddyBinding3 = null;
        }
        SegmentedProgressBar segmentedProgressBar = activityStudyBuddyBinding3.segmentedProgressBar;
        Intrinsics.checkNotNullExpressionValue(segmentedProgressBar, "segmentedProgressBar");
        segmentedProgressBar.setVisibility(0);
        ActivityStudyBuddyBinding activityStudyBuddyBinding4 = this.binding;
        if (activityStudyBuddyBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            activityStudyBuddyBinding2 = activityStudyBuddyBinding4;
        }
        TextView taskTextView = activityStudyBuddyBinding2.taskTextView;
        Intrinsics.checkNotNullExpressionValue(taskTextView, "taskTextView");
        displayStep(taskTextView, step.getWord().getLocalized().getText(), step.getWord().getLocalized().getVoiceOver(), step.getProgress(), isRepeatAfterMistake);
    }

    @Override // com.lolaspeak.lolaspeak.modules.studybuddy.activity.StudyBuddyActivityInput
    public void displayPhraseStep(StudyBuddyPhraseStep step, boolean isRepeatAfterMistake) {
        Intrinsics.checkNotNullParameter(step, "step");
        resetUiVisibility();
        ActivityStudyBuddyBinding activityStudyBuddyBinding = this.binding;
        ActivityStudyBuddyBinding activityStudyBuddyBinding2 = null;
        if (activityStudyBuddyBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityStudyBuddyBinding = null;
        }
        ImageButton showHintButton = activityStudyBuddyBinding.showHintButton;
        Intrinsics.checkNotNullExpressionValue(showHintButton, "showHintButton");
        showHintButton.setVisibility(0);
        ActivityStudyBuddyBinding activityStudyBuddyBinding3 = this.binding;
        if (activityStudyBuddyBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityStudyBuddyBinding3 = null;
        }
        SegmentedProgressBar segmentedProgressBar = activityStudyBuddyBinding3.segmentedProgressBar;
        Intrinsics.checkNotNullExpressionValue(segmentedProgressBar, "segmentedProgressBar");
        segmentedProgressBar.setVisibility(0);
        ActivityStudyBuddyBinding activityStudyBuddyBinding4 = this.binding;
        if (activityStudyBuddyBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            activityStudyBuddyBinding2 = activityStudyBuddyBinding4;
        }
        TextView taskTextView = activityStudyBuddyBinding2.taskTextView;
        Intrinsics.checkNotNullExpressionValue(taskTextView, "taskTextView");
        displayStep(taskTextView, step.getPhrase().getLocalized().getText(), step.getPhrase().getLocalized().getVoiceOver(), step.getProgress(), isRepeatAfterMistake);
    }

    private final void displayStep(TextView targetTextView, String text, String audio, int progress, boolean isRepeatAfterMistake) {
        targetTextView.setMaxLines(StringExtKt.getWordsCount(text));
        targetTextView.setText(text);
        targetTextView.setVisibility(0);
        ActivityStudyBuddyBinding activityStudyBuddyBinding = this.binding;
        StudyBuddyInteractorInput studyBuddyInteractorInput = null;
        if (activityStudyBuddyBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityStudyBuddyBinding = null;
        }
        activityStudyBuddyBinding.segmentedProgressBar.setProgress(progress);
        if (isRepeatAfterMistake) {
            StudyBuddyInteractorInput studyBuddyInteractorInput2 = this.interactor;
            if (studyBuddyInteractorInput2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("interactor");
            } else {
                studyBuddyInteractorInput = studyBuddyInteractorInput2;
            }
            studyBuddyInteractorInput.onAudioPlaybackEnded();
            return;
        }
        playTaskSound(audio, new Function0() { // from class: com.lolaspeak.lolaspeak.modules.studybuddy.activity.StudyBuddyActivity$$ExternalSyntheticLambda6
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Unit displayStep$lambda$0;
                displayStep$lambda$0 = StudyBuddyActivity.displayStep$lambda$0(StudyBuddyActivity.this);
                return displayStep$lambda$0;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit displayStep$lambda$0(StudyBuddyActivity studyBuddyActivity) {
        StudyBuddyInteractorInput studyBuddyInteractorInput = studyBuddyActivity.interactor;
        if (studyBuddyInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            studyBuddyInteractorInput = null;
        }
        studyBuddyInteractorInput.onAudioPlaybackEnded();
        return Unit.INSTANCE;
    }

    @Override // com.lolaspeak.lolaspeak.modules.studybuddy.activity.StudyBuddyActivityInput
    public void displayInitialUIState(int stepsCount) {
        ActivityStudyBuddyBinding activityStudyBuddyBinding = this.binding;
        if (activityStudyBuddyBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityStudyBuddyBinding = null;
        }
        activityStudyBuddyBinding.segmentedProgressBar.initialize(stepsCount, 0);
        activityStudyBuddyBinding.taskTextView.setText("");
        activityStudyBuddyBinding.answerTextView.setText("");
        resetUiVisibility();
    }

    @Override // com.lolaspeak.lolaspeak.modules.studybuddy.activity.StudyBuddyActivityInput
    public void displayUserSpeechAmplitude(int amplitude) {
        ActivityStudyBuddyBinding activityStudyBuddyBinding = this.binding;
        if (activityStudyBuddyBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityStudyBuddyBinding = null;
        }
        activityStudyBuddyBinding.answerAmplitudeView.setAmplitude(amplitude);
    }

    @Override // com.lolaspeak.lolaspeak.modules.studybuddy.activity.StudyBuddyActivityInput
    public void displayStartRecording() {
        ActivityStudyBuddyBinding activityStudyBuddyBinding = this.binding;
        if (activityStudyBuddyBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityStudyBuddyBinding = null;
        }
        ImageButton pauseButton = activityStudyBuddyBinding.pauseButton;
        Intrinsics.checkNotNullExpressionValue(pauseButton, "pauseButton");
        pauseButton.setVisibility(0);
        ImageButton resumeButton = activityStudyBuddyBinding.resumeButton;
        Intrinsics.checkNotNullExpressionValue(resumeButton, "resumeButton");
        resumeButton.setVisibility(8);
        ImageView micView = activityStudyBuddyBinding.micView;
        Intrinsics.checkNotNullExpressionValue(micView, "micView");
        micView.setVisibility(0);
        View micCircleView = activityStudyBuddyBinding.micCircleView;
        Intrinsics.checkNotNullExpressionValue(micCircleView, "micCircleView");
        micCircleView.setVisibility(0);
        View micCircleView2 = activityStudyBuddyBinding.micCircleView;
        Intrinsics.checkNotNullExpressionValue(micCircleView2, "micCircleView");
        ViewExtKt.performHapticFeedback(micCircleView2);
        startWaitingAnimation();
    }

    @Override // com.lolaspeak.lolaspeak.modules.studybuddy.activity.StudyBuddyActivityInput
    public void displayUserIsSpeaking(boolean speaking) {
        if (speaking) {
            ActivityStudyBuddyBinding activityStudyBuddyBinding = this.binding;
            ActivityStudyBuddyBinding activityStudyBuddyBinding2 = null;
            if (activityStudyBuddyBinding == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityStudyBuddyBinding = null;
            }
            ScalingAmplitudeCirclesView answerAmplitudeView = activityStudyBuddyBinding.answerAmplitudeView;
            Intrinsics.checkNotNullExpressionValue(answerAmplitudeView, "answerAmplitudeView");
            answerAmplitudeView.setVisibility(0);
            ActivityStudyBuddyBinding activityStudyBuddyBinding3 = this.binding;
            if (activityStudyBuddyBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                activityStudyBuddyBinding2 = activityStudyBuddyBinding3;
            }
            View micCircleView = activityStudyBuddyBinding2.micCircleView;
            Intrinsics.checkNotNullExpressionValue(micCircleView, "micCircleView");
            micCircleView.setVisibility(8);
            stopWaitingAnimation();
        }
    }

    private final void startWaitingAnimation() {
        ActivityStudyBuddyBinding activityStudyBuddyBinding = this.binding;
        if (activityStudyBuddyBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityStudyBuddyBinding = null;
        }
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(activityStudyBuddyBinding.micCircleView, (Property<View, Float>) View.ROTATION, 0.0f, 360.0f);
        ofFloat.setDuration(1500L);
        ofFloat.setRepeatCount(-1);
        ofFloat.setInterpolator(new LinearInterpolator());
        ofFloat.start();
        this.starImageAnimator = ofFloat;
    }

    private final void stopWaitingAnimation() {
        ObjectAnimator objectAnimator = this.starImageAnimator;
        if (objectAnimator != null) {
            objectAnimator.cancel();
        }
        this.starImageAnimator = null;
    }

    @Override // com.lolaspeak.lolaspeak.modules.studybuddy.activity.StudyBuddyActivityInput
    public void displayRecordingAnimation() {
        ActivityStudyBuddyBinding activityStudyBuddyBinding = this.binding;
        if (activityStudyBuddyBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityStudyBuddyBinding = null;
        }
        activityStudyBuddyBinding.answerAmplitudeView.startAnimation();
    }

    @Override // com.lolaspeak.lolaspeak.modules.studybuddy.activity.StudyBuddyActivityInput
    public void displayRecordingFinished() {
        ActivityStudyBuddyBinding activityStudyBuddyBinding = this.binding;
        if (activityStudyBuddyBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityStudyBuddyBinding = null;
        }
        ImageView micView = activityStudyBuddyBinding.micView;
        Intrinsics.checkNotNullExpressionValue(micView, "micView");
        micView.setVisibility(8);
        View micCircleView = activityStudyBuddyBinding.micCircleView;
        Intrinsics.checkNotNullExpressionValue(micCircleView, "micCircleView");
        micCircleView.setVisibility(8);
        ScalingAmplitudeCirclesView answerAmplitudeView = activityStudyBuddyBinding.answerAmplitudeView;
        Intrinsics.checkNotNullExpressionValue(answerAmplitudeView, "answerAmplitudeView");
        answerAmplitudeView.setVisibility(8);
        activityStudyBuddyBinding.answerAmplitudeView.stopAnimation();
    }

    @Override // com.lolaspeak.lolaspeak.modules.studybuddy.activity.StudyBuddyActivityInput
    public void displayAnswerIsCorrect(String recognizedText) {
        Intrinsics.checkNotNullParameter(recognizedText, "recognizedText");
        playShortSound$default(this, R.raw.fire_sound, null, 2, null);
        displayUserAnswer(recognizedText, R.color.warnings_green, R.drawable.ic_green_tick_in_circle_56, false);
    }

    @Override // com.lolaspeak.lolaspeak.modules.studybuddy.activity.StudyBuddyActivityInput
    public void displayAnswerIsIncorrect(String recognizedText, boolean showMistakeButton) {
        Intrinsics.checkNotNullParameter(recognizedText, "recognizedText");
        playShortSound$default(this, R.raw.mistake_sound, null, 2, null);
        displayUserAnswer(recognizedText, R.color.warnings_red, R.drawable.ic_red_cross_in_circle_56, showMistakeButton);
    }

    private final void displayUserAnswer(String recognizedText, int colorRes, int imageRes, boolean showMistakeButton) {
        ActivityStudyBuddyBinding activityStudyBuddyBinding = this.binding;
        if (activityStudyBuddyBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityStudyBuddyBinding = null;
        }
        activityStudyBuddyBinding.answerTextView.setMaxLines(StringExtKt.getWordsCount(recognizedText));
        activityStudyBuddyBinding.answerTextView.setText(recognizedText);
        activityStudyBuddyBinding.answerTextView.setTextColor(ContextCompat.getColor(this, colorRes));
        TextView answerTextView = activityStudyBuddyBinding.answerTextView;
        Intrinsics.checkNotNullExpressionValue(answerTextView, "answerTextView");
        answerTextView.setVisibility(0);
        activityStudyBuddyBinding.resultImage.setImageResource(imageRes);
        ImageView resultImage = activityStudyBuddyBinding.resultImage;
        Intrinsics.checkNotNullExpressionValue(resultImage, "resultImage");
        resultImage.setVisibility(0);
        if (showMistakeButton) {
            TextView mistakeButton = activityStudyBuddyBinding.mistakeButton;
            Intrinsics.checkNotNullExpressionValue(mistakeButton, "mistakeButton");
            mistakeButton.setVisibility(0);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.studybuddy.activity.StudyBuddyActivityInput
    public void displayCorrectedWordAnswer(StudyBuddyWordStep step) {
        Intrinsics.checkNotNullParameter(step, "step");
        ActivityStudyBuddyBinding activityStudyBuddyBinding = this.binding;
        if (activityStudyBuddyBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityStudyBuddyBinding = null;
        }
        ImageView resultImage = activityStudyBuddyBinding.resultImage;
        Intrinsics.checkNotNullExpressionValue(resultImage, "resultImage");
        resultImage.setVisibility(8);
        activityStudyBuddyBinding.answerTextView.setMaxLines(StringExtKt.getWordsCount(step.getWord().getWord()));
        activityStudyBuddyBinding.answerTextView.setText(step.getWord().getWord());
        activityStudyBuddyBinding.answerTextView.setTextColor(ContextCompat.getColor(this, R.color.text_label01));
        playTaskSound(step.getWord().getVoiceOver(), new Function0() { // from class: com.lolaspeak.lolaspeak.modules.studybuddy.activity.StudyBuddyActivity$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Unit displayCorrectedWordAnswer$lambda$0$0;
                displayCorrectedWordAnswer$lambda$0$0 = StudyBuddyActivity.displayCorrectedWordAnswer$lambda$0$0(StudyBuddyActivity.this);
                return displayCorrectedWordAnswer$lambda$0$0;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit displayCorrectedWordAnswer$lambda$0$0(StudyBuddyActivity studyBuddyActivity) {
        StudyBuddyInteractorInput studyBuddyInteractorInput = studyBuddyActivity.interactor;
        if (studyBuddyInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            studyBuddyInteractorInput = null;
        }
        studyBuddyInteractorInput.requestToRepeatTask();
        return Unit.INSTANCE;
    }

    @Override // com.lolaspeak.lolaspeak.modules.studybuddy.activity.StudyBuddyActivityInput
    public void displayCorrectedPhraseAnswer(StudyBuddyPhraseStep step) {
        Intrinsics.checkNotNullParameter(step, "step");
        ActivityStudyBuddyBinding activityStudyBuddyBinding = this.binding;
        if (activityStudyBuddyBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityStudyBuddyBinding = null;
        }
        ImageView resultImage = activityStudyBuddyBinding.resultImage;
        Intrinsics.checkNotNullExpressionValue(resultImage, "resultImage");
        resultImage.setVisibility(8);
        TextView mistakeButton = activityStudyBuddyBinding.mistakeButton;
        Intrinsics.checkNotNullExpressionValue(mistakeButton, "mistakeButton");
        mistakeButton.setVisibility(8);
        activityStudyBuddyBinding.answerTextView.setMaxLines(StringExtKt.getWordsCount(step.getPhrase().getText()));
        activityStudyBuddyBinding.answerTextView.setText(step.getPhrase().getText());
        activityStudyBuddyBinding.answerTextView.setTextColor(ContextCompat.getColor(this, R.color.text_label01));
        playTaskSound(step.getPhrase().getAudio(), new Function0() { // from class: com.lolaspeak.lolaspeak.modules.studybuddy.activity.StudyBuddyActivity$$ExternalSyntheticLambda9
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Unit displayCorrectedPhraseAnswer$lambda$0$0;
                displayCorrectedPhraseAnswer$lambda$0$0 = StudyBuddyActivity.displayCorrectedPhraseAnswer$lambda$0$0(StudyBuddyActivity.this);
                return displayCorrectedPhraseAnswer$lambda$0$0;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit displayCorrectedPhraseAnswer$lambda$0$0(StudyBuddyActivity studyBuddyActivity) {
        StudyBuddyInteractorInput studyBuddyInteractorInput = studyBuddyActivity.interactor;
        if (studyBuddyInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            studyBuddyInteractorInput = null;
        }
        studyBuddyInteractorInput.requestToRepeatTask();
        return Unit.INSTANCE;
    }

    @Override // com.lolaspeak.lolaspeak.modules.studybuddy.activity.StudyBuddyActivityInput
    public void displayTaskAudioStop() {
        if (this.tasksPlayer == null) {
            initializeTasksPlayer();
        }
        Player.Listener listener = this.tasksPlayerCompletionCallback;
        ExoPlayer exoPlayer = null;
        if (listener != null) {
            ExoPlayer exoPlayer2 = this.tasksPlayer;
            if (exoPlayer2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tasksPlayer");
                exoPlayer2 = null;
            }
            exoPlayer2.removeListener(listener);
        }
        this.tasksPlayerCompletionCallback = null;
        ExoPlayer exoPlayer3 = this.tasksPlayer;
        if (exoPlayer3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tasksPlayer");
        } else {
            exoPlayer = exoPlayer3;
        }
        exoPlayer.stop();
    }

    @Override // com.lolaspeak.lolaspeak.modules.studybuddy.activity.StudyBuddyActivityInput
    public void displayRewardScreen(List<StudyBuddyResultItem> resultItems) {
        Intrinsics.checkNotNullParameter(resultItems, "resultItems");
        StudyBuddyRouterInput studyBuddyRouterInput = this.router;
        if (studyBuddyRouterInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("router");
            studyBuddyRouterInput = null;
        }
        studyBuddyRouterInput.openRewardScreen(this.rewardResultLauncher, resultItems);
    }

    @Override // com.lolaspeak.lolaspeak.modules.studybuddy.activity.StudyBuddyActivityInput
    public void displayMessageStepPause() {
        ActivityStudyBuddyBinding activityStudyBuddyBinding = this.binding;
        if (activityStudyBuddyBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityStudyBuddyBinding = null;
        }
        ImageButton pauseButton = activityStudyBuddyBinding.pauseButton;
        Intrinsics.checkNotNullExpressionValue(pauseButton, "pauseButton");
        pauseButton.setVisibility(8);
        ImageButton resumeButton = activityStudyBuddyBinding.resumeButton;
        Intrinsics.checkNotNullExpressionValue(resumeButton, "resumeButton");
        resumeButton.setVisibility(0);
    }

    @Override // com.lolaspeak.lolaspeak.modules.studybuddy.activity.StudyBuddyActivityInput
    public void displayWordStepPause(StudyBuddyWordStep step) {
        Intrinsics.checkNotNullParameter(step, "step");
        ActivityStudyBuddyBinding activityStudyBuddyBinding = this.binding;
        if (activityStudyBuddyBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityStudyBuddyBinding = null;
        }
        ImageButton pauseButton = activityStudyBuddyBinding.pauseButton;
        Intrinsics.checkNotNullExpressionValue(pauseButton, "pauseButton");
        pauseButton.setVisibility(8);
        ImageButton resumeButton = activityStudyBuddyBinding.resumeButton;
        Intrinsics.checkNotNullExpressionValue(resumeButton, "resumeButton");
        resumeButton.setVisibility(0);
        if (step.getIsAnswered()) {
            ImageButton showHintButton = activityStudyBuddyBinding.showHintButton;
            Intrinsics.checkNotNullExpressionValue(showHintButton, "showHintButton");
            showHintButton.setVisibility(8);
            ImageView resultImage = activityStudyBuddyBinding.resultImage;
            Intrinsics.checkNotNullExpressionValue(resultImage, "resultImage");
            resultImage.setVisibility(8);
            ImageButton playHintButton = activityStudyBuddyBinding.playHintButton;
            Intrinsics.checkNotNullExpressionValue(playHintButton, "playHintButton");
            playHintButton.setVisibility(0);
            TextView answerTextView = activityStudyBuddyBinding.answerTextView;
            Intrinsics.checkNotNullExpressionValue(answerTextView, "answerTextView");
            answerTextView.setVisibility(0);
            if (step.getFavoritesAvailable()) {
                TextView favoritesButton = activityStudyBuddyBinding.favoritesButton;
                Intrinsics.checkNotNullExpressionValue(favoritesButton, "favoritesButton");
                favoritesButton.setVisibility(0);
            }
            activityStudyBuddyBinding.answerTextView.setMaxLines(StringExtKt.getWordsCount(step.getWord().getWord()));
            activityStudyBuddyBinding.answerTextView.setText(step.getWord().getWord());
            activityStudyBuddyBinding.answerTextView.setTextColor(ContextCompat.getColor(this, R.color.text_label01));
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.studybuddy.activity.StudyBuddyActivityInput
    public void displayPhraseStepPause(StudyBuddyPhraseStep step) {
        Intrinsics.checkNotNullParameter(step, "step");
        ActivityStudyBuddyBinding activityStudyBuddyBinding = this.binding;
        if (activityStudyBuddyBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityStudyBuddyBinding = null;
        }
        ImageButton pauseButton = activityStudyBuddyBinding.pauseButton;
        Intrinsics.checkNotNullExpressionValue(pauseButton, "pauseButton");
        pauseButton.setVisibility(8);
        ImageButton resumeButton = activityStudyBuddyBinding.resumeButton;
        Intrinsics.checkNotNullExpressionValue(resumeButton, "resumeButton");
        resumeButton.setVisibility(0);
        TextView skipButton = activityStudyBuddyBinding.skipButton;
        Intrinsics.checkNotNullExpressionValue(skipButton, "skipButton");
        skipButton.setVisibility(0);
        if (step.getIsAnswered() && step.getIsCorrect()) {
            ImageButton showHintButton = activityStudyBuddyBinding.showHintButton;
            Intrinsics.checkNotNullExpressionValue(showHintButton, "showHintButton");
            showHintButton.setVisibility(8);
            ImageView resultImage = activityStudyBuddyBinding.resultImage;
            Intrinsics.checkNotNullExpressionValue(resultImage, "resultImage");
            resultImage.setVisibility(8);
            ImageButton playHintButton = activityStudyBuddyBinding.playHintButton;
            Intrinsics.checkNotNullExpressionValue(playHintButton, "playHintButton");
            playHintButton.setVisibility(0);
            TextView favoritesButton = activityStudyBuddyBinding.favoritesButton;
            Intrinsics.checkNotNullExpressionValue(favoritesButton, "favoritesButton");
            favoritesButton.setVisibility(0);
            TextView answerTextView = activityStudyBuddyBinding.answerTextView;
            Intrinsics.checkNotNullExpressionValue(answerTextView, "answerTextView");
            answerTextView.setVisibility(0);
            activityStudyBuddyBinding.answerTextView.setMaxLines(StringExtKt.getWordsCount(step.getPhrase().getText()));
            activityStudyBuddyBinding.answerTextView.setText(step.getPhrase().getText());
            activityStudyBuddyBinding.answerTextView.setTextColor(ContextCompat.getColor(this, R.color.text_label01));
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.studybuddy.activity.StudyBuddyActivityInput
    public void displayHint(String hintText, boolean favoritesAvailable) {
        Intrinsics.checkNotNullParameter(hintText, "hintText");
        ActivityStudyBuddyBinding activityStudyBuddyBinding = this.binding;
        if (activityStudyBuddyBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityStudyBuddyBinding = null;
        }
        ImageButton playHintButton = activityStudyBuddyBinding.playHintButton;
        Intrinsics.checkNotNullExpressionValue(playHintButton, "playHintButton");
        playHintButton.setVisibility(0);
        ImageView resultImage = activityStudyBuddyBinding.resultImage;
        Intrinsics.checkNotNullExpressionValue(resultImage, "resultImage");
        resultImage.setVisibility(8);
        ImageButton showHintButton = activityStudyBuddyBinding.showHintButton;
        Intrinsics.checkNotNullExpressionValue(showHintButton, "showHintButton");
        showHintButton.setVisibility(8);
        TextView answerTextView = activityStudyBuddyBinding.answerTextView;
        Intrinsics.checkNotNullExpressionValue(answerTextView, "answerTextView");
        answerTextView.setVisibility(0);
        if (favoritesAvailable) {
            TextView favoritesButton = activityStudyBuddyBinding.favoritesButton;
            Intrinsics.checkNotNullExpressionValue(favoritesButton, "favoritesButton");
            favoritesButton.setVisibility(0);
        }
        activityStudyBuddyBinding.answerTextView.setMaxLines(StringExtKt.getWordsCount(hintText));
        activityStudyBuddyBinding.answerTextView.setText(hintText);
        activityStudyBuddyBinding.answerTextView.setTextColor(ContextCompat.getColor(this, R.color.text_label01));
    }

    @Override // com.lolaspeak.lolaspeak.modules.studybuddy.activity.StudyBuddyActivityInput
    public void displayHintAudio(String hintAudio) {
        Intrinsics.checkNotNullParameter(hintAudio, "hintAudio");
        playTaskSound$default(this, hintAudio, null, 2, null);
    }

    @Override // com.lolaspeak.lolaspeak.modules.studybuddy.activity.StudyBuddyActivityInput
    public void displayWordsCollectionSelector() {
        StudyBuddyRouterInput studyBuddyRouterInput = this.router;
        if (studyBuddyRouterInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("router");
            studyBuddyRouterInput = null;
        }
        studyBuddyRouterInput.openWordsCollectionSelector(this.wordsCollectionSelectorLauncher);
    }

    @Override // com.lolaspeak.lolaspeak.modules.studybuddy.activity.StudyBuddyActivityInput
    public void displayFavoritesScreen(String phraseText, WordsCollectionKind wordsCollectionKind, int wordsUserPackId) {
        Intrinsics.checkNotNullParameter(phraseText, "phraseText");
        Intrinsics.checkNotNullParameter(wordsCollectionKind, "wordsCollectionKind");
        StudyBuddyRouterInput studyBuddyRouterInput = this.router;
        if (studyBuddyRouterInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("router");
            studyBuddyRouterInput = null;
        }
        studyBuddyRouterInput.openFavoritesScreen(phraseText, wordsCollectionKind, wordsUserPackId);
    }

    @Override // com.lolaspeak.lolaspeak.modules.studybuddy.activity.StudyBuddyActivityInput
    public void displayMistakeDetails(String originalText, String originalTextEnglish, String recognizedText, String correctedText, List<WordIndex> mistakeIndices, List<WordIndex> improvedIndices, boolean incorrectMeaning) {
        Intrinsics.checkNotNullParameter(originalText, "originalText");
        Intrinsics.checkNotNullParameter(originalTextEnglish, "originalTextEnglish");
        Intrinsics.checkNotNullParameter(recognizedText, "recognizedText");
        Intrinsics.checkNotNullParameter(correctedText, "correctedText");
        Intrinsics.checkNotNullParameter(mistakeIndices, "mistakeIndices");
        Intrinsics.checkNotNullParameter(improvedIndices, "improvedIndices");
        StudyBuddyRouterInput studyBuddyRouterInput = this.router;
        if (studyBuddyRouterInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("router");
            studyBuddyRouterInput = null;
        }
        studyBuddyRouterInput.openMistakeDetails(originalText, originalTextEnglish, recognizedText, correctedText, mistakeIndices, improvedIndices, incorrectMeaning);
    }

    @Override // com.lolaspeak.lolaspeak.modules.studybuddy.activity.StudyBuddyActivityInput
    public void displayIssueReportModal(Integer wordId, Integer phraseId) {
        StudyBuddyRouterInput studyBuddyRouterInput = this.router;
        if (studyBuddyRouterInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("router");
            studyBuddyRouterInput = null;
        }
        studyBuddyRouterInput.openIssueReportModal(wordId, phraseId);
    }

    @Override // com.lolaspeak.lolaspeak.modules.studybuddy.activity.StudyBuddyActivityInput
    public void displayWordAddedNotification(String word) {
        Intrinsics.checkNotNullParameter(word, "word");
        InnerNotificationBanner.Builder duration = new InnerNotificationBanner.Builder(this, null, 2, null).type(InnerNotificationBanner.NotificationType.SUCCESS).duration(C.DEFAULT_MAX_SEEK_TO_PREVIOUS_POSITION_MS);
        String string = getString(R.string.words_collections_adding_word_success, new Object[]{word});
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        duration.title(string).show();
    }

    private final void resetUiVisibility() {
        ActivityStudyBuddyBinding activityStudyBuddyBinding = this.binding;
        if (activityStudyBuddyBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityStudyBuddyBinding = null;
        }
        ImageButton pauseButton = activityStudyBuddyBinding.pauseButton;
        Intrinsics.checkNotNullExpressionValue(pauseButton, "pauseButton");
        pauseButton.setVisibility(0);
        TextView taskTextView = activityStudyBuddyBinding.taskTextView;
        Intrinsics.checkNotNullExpressionValue(taskTextView, "taskTextView");
        taskTextView.setVisibility(4);
        TextView answerTextView = activityStudyBuddyBinding.answerTextView;
        Intrinsics.checkNotNullExpressionValue(answerTextView, "answerTextView");
        answerTextView.setVisibility(4);
        TextView messageTextView = activityStudyBuddyBinding.messageTextView;
        Intrinsics.checkNotNullExpressionValue(messageTextView, "messageTextView");
        messageTextView.setVisibility(8);
        ImageView resultImage = activityStudyBuddyBinding.resultImage;
        Intrinsics.checkNotNullExpressionValue(resultImage, "resultImage");
        resultImage.setVisibility(8);
        TextView mistakeButton = activityStudyBuddyBinding.mistakeButton;
        Intrinsics.checkNotNullExpressionValue(mistakeButton, "mistakeButton");
        mistakeButton.setVisibility(8);
        TextView favoritesButton = activityStudyBuddyBinding.favoritesButton;
        Intrinsics.checkNotNullExpressionValue(favoritesButton, "favoritesButton");
        favoritesButton.setVisibility(8);
        ScalingAmplitudeCirclesView answerAmplitudeView = activityStudyBuddyBinding.answerAmplitudeView;
        Intrinsics.checkNotNullExpressionValue(answerAmplitudeView, "answerAmplitudeView");
        answerAmplitudeView.setVisibility(8);
        ImageView micView = activityStudyBuddyBinding.micView;
        Intrinsics.checkNotNullExpressionValue(micView, "micView");
        micView.setVisibility(8);
        View micCircleView = activityStudyBuddyBinding.micCircleView;
        Intrinsics.checkNotNullExpressionValue(micCircleView, "micCircleView");
        micCircleView.setVisibility(8);
        ImageButton resumeButton = activityStudyBuddyBinding.resumeButton;
        Intrinsics.checkNotNullExpressionValue(resumeButton, "resumeButton");
        resumeButton.setVisibility(8);
        ImageButton showHintButton = activityStudyBuddyBinding.showHintButton;
        Intrinsics.checkNotNullExpressionValue(showHintButton, "showHintButton");
        showHintButton.setVisibility(8);
        ImageButton playHintButton = activityStudyBuddyBinding.playHintButton;
        Intrinsics.checkNotNullExpressionValue(playHintButton, "playHintButton");
        playHintButton.setVisibility(8);
        TextView skipButton = activityStudyBuddyBinding.skipButton;
        Intrinsics.checkNotNullExpressionValue(skipButton, "skipButton");
        skipButton.setVisibility(8);
    }

    private final void checkPermission(String permission, final Function1<? super Boolean, Unit> result) {
        try {
            PermissionX.init(this).permissions(permission).onExplainRequestReason(new ExplainReasonCallback() { // from class: com.lolaspeak.lolaspeak.modules.studybuddy.activity.StudyBuddyActivity$$ExternalSyntheticLambda10
                @Override // com.permissionx.guolindev.callback.ExplainReasonCallback
                public final void onExplainReason(ExplainScope explainScope, List list) {
                    StudyBuddyActivity.checkPermission$lambda$0(StudyBuddyActivity.this, explainScope, list);
                }
            }).request(new RequestCallback() { // from class: com.lolaspeak.lolaspeak.modules.studybuddy.activity.StudyBuddyActivity$$ExternalSyntheticLambda11
                @Override // com.permissionx.guolindev.callback.RequestCallback
                public final void onResult(boolean z, List list, List list2) {
                    StudyBuddyActivity.checkPermission$lambda$1(Function1.this, z, list, list2);
                }
            });
        } catch (Exception unused) {
            result.invoke(false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void checkPermission$lambda$0(StudyBuddyActivity studyBuddyActivity, ExplainScope scope, List deniedList) {
        Intrinsics.checkNotNullParameter(scope, "scope");
        Intrinsics.checkNotNullParameter(deniedList, "deniedList");
        String string = studyBuddyActivity.getString(R.string.screen_chats_enable_permissions);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        String string2 = studyBuddyActivity.getString(R.string.common_ok);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        scope.showRequestReasonDialog(deniedList, string, string2, studyBuddyActivity.getString(R.string.common_cancel));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void checkPermission$lambda$1(Function1 function1, boolean z, List list, List list2) {
        Intrinsics.checkNotNullParameter(list, "<unused var>");
        Intrinsics.checkNotNullParameter(list2, "<unused var>");
        function1.invoke(Boolean.valueOf(z));
    }
}
