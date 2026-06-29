package com.lolaspeak.lolaspeak.modules.grammarspeaking.activity;

import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.media.MediaPlayer;
import android.os.Bundle;
import android.transition.ChangeBounds;
import android.transition.TransitionManager;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.Space;
import android.widget.TextView;
import androidx.activity.result.ActivityResult;
import androidx.activity.result.ActivityResultCallback;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.graphics.Insets;
import androidx.core.view.OnApplyWindowInsetsListener;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.DefaultItemAnimator;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.bumptech.glide.Glide;
import com.bumptech.glide.load.resource.gif.GifDrawable;
import com.facebook.appevents.internal.ViewHierarchyConstants;
import com.google.android.material.card.MaterialCardView;
import com.lolaspeak.lolaspeak.R;
import com.lolaspeak.lolaspeak.components.LocalizedActivity;
import com.lolaspeak.lolaspeak.components.ScalingAmplitudeCirclesView;
import com.lolaspeak.lolaspeak.components.SegmentedProgressBar;
import com.lolaspeak.lolaspeak.databinding.ActivityGrammarSpeakingBinding;
import com.lolaspeak.lolaspeak.extensions.ViewExtKt;
import com.lolaspeak.lolaspeak.helpers.BackgroundFactory;
import com.lolaspeak.lolaspeak.helpers.UIHelper;
import com.lolaspeak.lolaspeak.modules.chatpractice.components.ChatAnswerComponent;
import com.lolaspeak.lolaspeak.modules.grammarspeaking.GrammarSpeakingConfigurator;
import com.lolaspeak.lolaspeak.modules.grammarspeaking.adapters.GrammarSpeakingTaskItemAdapter;
import com.lolaspeak.lolaspeak.modules.grammarspeaking.interactor.GrammarSpeakingInteractorInput;
import com.lolaspeak.lolaspeak.modules.grammarspeaking.model.GrammarSpeakingTaskItem;
import com.lolaspeak.lolaspeak.modules.grammarspeaking.router.GrammarSpeakingRouterInput;
import com.lolaspeak.lolaspeak.modules.words.model.WordsCollectionKind;
import com.lolaspeak.lolaspeak.networking.model.grammar.GrammarNextPractice;
import com.lolaspeak.lolaspeak.networking.model.grammar.GrammarSpeakingPhrase;
import com.permissionx.guolindev.PermissionX;
import com.permissionx.guolindev.callback.ExplainReasonCallback;
import com.permissionx.guolindev.callback.ForwardToSettingsCallback;
import com.permissionx.guolindev.callback.RequestCallback;
import com.permissionx.guolindev.request.ExplainScope;
import com.permissionx.guolindev.request.ForwardScope;
import java.io.Serializable;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: GrammarSpeakingActivity.kt */
@Metadata(d1 = {"\u0000\u009a\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 f2\u00020\u00012\u00020\u0002:\u0001fB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0012\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bH\u0014J\u0016\u0010\u001c\u001a\u00020\u00192\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bJ\b\u0010\u001d\u001a\u00020\u0019H\u0003J\b\u0010\u001e\u001a\u00020\u0019H\u0016J\b\u0010\u001f\u001a\u00020\u0019H\u0014J\u0010\u0010 \u001a\u00020\u00192\u0006\u0010!\u001a\u00020\"H\u0016J\b\u0010#\u001a\u00020\u0019H\u0016J\u0010\u0010$\u001a\u00020\u00192\u0006\u0010%\u001a\u00020\"H\u0016J\u0010\u0010&\u001a\u00020\u00192\u0006\u0010'\u001a\u00020(H\u0016J\u0010\u0010)\u001a\u00020\u00192\u0006\u0010*\u001a\u00020(H\u0016J\u0016\u0010+\u001a\u00020\u00192\f\u0010,\u001a\b\u0012\u0004\u0012\u00020.0-H\u0016J\u0010\u0010/\u001a\u00020\u00192\u0006\u00100\u001a\u000201H\u0016J\u0010\u00102\u001a\u00020\u00192\u0006\u0010!\u001a\u00020\"H\u0016J\b\u00103\u001a\u00020\u0019H\u0016J\b\u00104\u001a\u00020\u0019H\u0016J\b\u00105\u001a\u00020\u0019H\u0016J\b\u00106\u001a\u00020\u0019H\u0016J\b\u00107\u001a\u00020\u0019H\u0016J\b\u00108\u001a\u00020\u0019H\u0016J\b\u00109\u001a\u00020\u0019H\u0016J \u0010:\u001a\u00020\u00192\u0006\u0010;\u001a\u00020<2\u0006\u0010=\u001a\u00020>2\u0006\u0010?\u001a\u00020(H\u0016J\b\u0010@\u001a\u00020\u0019H\u0016J\b\u0010A\u001a\u00020\u0019H\u0016J\u0010\u0010B\u001a\u00020\u00192\u0006\u0010C\u001a\u00020\"H\u0016J\u0010\u0010D\u001a\u00020\u00192\u0006\u0010E\u001a\u00020(H\u0016J\u0010\u0010F\u001a\u00020\u00192\u0006\u0010G\u001a\u00020<H\u0016J\u0018\u0010H\u001a\u00020\u00192\u0006\u0010I\u001a\u00020<2\u0006\u0010J\u001a\u00020\"H\u0016J\b\u0010K\u001a\u00020\u0019H\u0016J\u0018\u0010L\u001a\u00020\u00192\u0006\u0010M\u001a\u00020(2\u0006\u0010N\u001a\u00020\"H\u0016J\b\u0010O\u001a\u00020\u0019H\u0016J\b\u0010P\u001a\u00020\u0019H\u0016J(\u0010Q\u001a\u00020\u00192\u0006\u0010R\u001a\u00020<2\u0006\u0010S\u001a\u00020<2\u0006\u0010T\u001a\u00020<2\u0006\u0010U\u001a\u00020<H\u0016J\u0010\u0010V\u001a\u00020\u00192\u0006\u0010W\u001a\u00020(H\u0016J\u0010\u0010X\u001a\u00020\u00192\u0006\u0010!\u001a\u00020\"H\u0016J\u0018\u0010Y\u001a\u00020\u00192\u0006\u0010Z\u001a\u00020(2\u0006\u0010[\u001a\u00020\"H\u0016J\u0010\u0010\\\u001a\u00020\u00192\u0006\u0010]\u001a\u00020^H\u0016J\b\u0010_\u001a\u00020\u0019H\u0016J\u0018\u0010`\u001a\u00020\u00192\u0006\u0010a\u001a\u00020b2\u0006\u0010!\u001a\u00020\"H\u0002J\u001c\u0010c\u001a\u00020\u00192\u0012\u0010d\u001a\u000e\u0012\u0004\u0012\u00020\"\u0012\u0004\u0012\u00020\u00190eH\u0002R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\u0012\u001a\u0010\u0012\f\u0012\n \u0015*\u0004\u0018\u00010\u00140\u00140\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\u0016\u001a\u0010\u0012\f\u0012\n \u0015*\u0004\u0018\u00010\u00140\u00140\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\u0017\u001a\u0010\u0012\f\u0012\n \u0015*\u0004\u0018\u00010\u00140\u00140\u0013X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006g"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/grammarspeaking/activity/GrammarSpeakingActivity;", "Lcom/lolaspeak/lolaspeak/components/LocalizedActivity;", "Lcom/lolaspeak/lolaspeak/modules/grammarspeaking/activity/GrammarSpeakingActivityInput;", "<init>", "()V", "interactor", "Lcom/lolaspeak/lolaspeak/modules/grammarspeaking/interactor/GrammarSpeakingInteractorInput;", "router", "Lcom/lolaspeak/lolaspeak/modules/grammarspeaking/router/GrammarSpeakingRouterInput;", "binding", "Lcom/lolaspeak/lolaspeak/databinding/ActivityGrammarSpeakingBinding;", "taskItemAdapter", "Lcom/lolaspeak/lolaspeak/modules/grammarspeaking/adapters/GrammarSpeakingTaskItemAdapter;", "congratulateSound", "Landroid/media/MediaPlayer;", "correctAnswerBackground", "Landroid/graphics/drawable/Drawable;", "incorrectAnswerBackground", "languagesLauncher", "Landroidx/activity/result/ActivityResultLauncher;", "Landroid/content/Intent;", "kotlin.jvm.PlatformType", "grammarRewardResultLauncher", "wordsCollectionSelectorLauncher", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "configure", "configureView", "close", "onDestroy", "displayLoaderState", "visible", "", "displayLanguagesScreen", "displayReplayUserAudioButtonState", "isPlaying", "displayProgressBarTotal", "totalPhrasesCount", "", "displayProgressBarProgress", "progress", "displayTaskItems", "taskItems", "", "Lcom/lolaspeak/lolaspeak/modules/grammarspeaking/model/GrammarSpeakingTaskItem;", "displayHintText", "currentTask", "Lcom/lolaspeak/lolaspeak/networking/model/grammar/GrammarSpeakingPhrase;", "displayHintButtonState", "displayTryAgainView", "displayStartOverView", "displayUserInputControlsView", "displayUserInputControlsViewHidden", "displayContinueViewHidden", "displayEmptyResult", "displayWordsCollectionSelector", "displayFavoritesScreen", "phraseText", "", "wordsCollectionKind", "Lcom/lolaspeak/lolaspeak/modules/words/model/WordsCollectionKind;", "wordsUserPackId", "displayRecordingFinished", "displayRecognitionError", "displayUserIsSpeaking", "isSpeaking", "displayUserSpeechAmplitude", "amplitude", "displayUserAudioPreview", "filepath", "displayTaskResult", "recognizedText", "isCorrect", "displayFinishView", "displayRewardScreen", "quality", "nextPracticeAvailable", "displayChatComponentWaiting", "displayChatComponentReset", "displayGrammar", "sentence", "targetSentence", "grammarTask", "assignmentText", "displayIssueReportModal", "grammarSpeakingId", "displayTheoryButtonState", "displayTheory", "theoryId", "isAiContent", "displayActivityResult", "nextPractice", "Lcom/lolaspeak/lolaspeak/networking/model/grammar/GrammarNextPractice;", "displayCongratulation", "updateBottomPanelViewVisibility", "view", "Landroid/view/View;", "checkPermission", "result", "Lkotlin/Function1;", "Companion", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class GrammarSpeakingActivity extends LocalizedActivity implements GrammarSpeakingActivityInput {
    public static final String GRAMMAR_PROGRAM_ID_EXTRA = "GRAMMAR_PROGRAM_ID_EXTRA";
    public static final String GRAMMAR_SPEAKING_ID_EXTRA = "GRAMMAR_SPEAKING_ID_EXTRA";
    public static final String IS_AI_CONTENT_EXTRA = "IS_AI_CONTENT_EXTRA";
    public static final String NEXT_PRACTICE_EXTRA = "NEXT_PRACTICE_EXTRA";
    private ActivityGrammarSpeakingBinding binding;
    private MediaPlayer congratulateSound;
    private Drawable correctAnswerBackground;
    private final ActivityResultLauncher<Intent> grammarRewardResultLauncher;
    private Drawable incorrectAnswerBackground;
    private GrammarSpeakingInteractorInput interactor;
    private final ActivityResultLauncher<Intent> languagesLauncher;
    private GrammarSpeakingRouterInput router;
    private GrammarSpeakingTaskItemAdapter taskItemAdapter;
    private final ActivityResultLauncher<Intent> wordsCollectionSelectorLauncher;

    public GrammarSpeakingActivity() {
        ActivityResultLauncher<Intent> registerForActivityResult = registerForActivityResult(new ActivityResultContracts.StartActivityForResult(), new ActivityResultCallback() { // from class: com.lolaspeak.lolaspeak.modules.grammarspeaking.activity.GrammarSpeakingActivity$$ExternalSyntheticLambda19
            @Override // androidx.activity.result.ActivityResultCallback
            public final void onActivityResult(Object obj) {
                GrammarSpeakingActivity.languagesLauncher$lambda$0(GrammarSpeakingActivity.this, (ActivityResult) obj);
            }
        });
        Intrinsics.checkNotNullExpressionValue(registerForActivityResult, "registerForActivityResult(...)");
        this.languagesLauncher = registerForActivityResult;
        ActivityResultLauncher<Intent> registerForActivityResult2 = registerForActivityResult(new ActivityResultContracts.StartActivityForResult(), new ActivityResultCallback() { // from class: com.lolaspeak.lolaspeak.modules.grammarspeaking.activity.GrammarSpeakingActivity$$ExternalSyntheticLambda20
            @Override // androidx.activity.result.ActivityResultCallback
            public final void onActivityResult(Object obj) {
                GrammarSpeakingActivity.grammarRewardResultLauncher$lambda$0(GrammarSpeakingActivity.this, (ActivityResult) obj);
            }
        });
        Intrinsics.checkNotNullExpressionValue(registerForActivityResult2, "registerForActivityResult(...)");
        this.grammarRewardResultLauncher = registerForActivityResult2;
        ActivityResultLauncher<Intent> registerForActivityResult3 = registerForActivityResult(new ActivityResultContracts.StartActivityForResult(), new ActivityResultCallback() { // from class: com.lolaspeak.lolaspeak.modules.grammarspeaking.activity.GrammarSpeakingActivity$$ExternalSyntheticLambda21
            @Override // androidx.activity.result.ActivityResultCallback
            public final void onActivityResult(Object obj) {
                GrammarSpeakingActivity.wordsCollectionSelectorLauncher$lambda$0(GrammarSpeakingActivity.this, (ActivityResult) obj);
            }
        });
        Intrinsics.checkNotNullExpressionValue(registerForActivityResult3, "registerForActivityResult(...)");
        this.wordsCollectionSelectorLauncher = registerForActivityResult3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void languagesLauncher$lambda$0(GrammarSpeakingActivity grammarSpeakingActivity, ActivityResult activityResult) {
        GrammarSpeakingInteractorInput grammarSpeakingInteractorInput = grammarSpeakingActivity.interactor;
        if (grammarSpeakingInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            grammarSpeakingInteractorInput = null;
        }
        grammarSpeakingInteractorInput.initialize();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void grammarRewardResultLauncher$lambda$0(GrammarSpeakingActivity grammarSpeakingActivity, ActivityResult activityResult) {
        GrammarSpeakingInteractorInput grammarSpeakingInteractorInput = null;
        if (activityResult.getResultCode() == -1 && activityResult.getData() != null) {
            Intent data = activityResult.getData();
            Intrinsics.checkNotNull(data);
            boolean booleanExtra = data.getBooleanExtra("TRY_AGAIN_EXTRA", false);
            Intent data2 = activityResult.getData();
            Intrinsics.checkNotNull(data2);
            boolean booleanExtra2 = data2.getBooleanExtra("NEXT_PRACTICE_EXTRA", false);
            if (booleanExtra) {
                GrammarSpeakingInteractorInput grammarSpeakingInteractorInput2 = grammarSpeakingActivity.interactor;
                if (grammarSpeakingInteractorInput2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("interactor");
                } else {
                    grammarSpeakingInteractorInput = grammarSpeakingInteractorInput2;
                }
                grammarSpeakingInteractorInput.startOverFromReward();
                return;
            }
            if (booleanExtra2) {
                GrammarSpeakingInteractorInput grammarSpeakingInteractorInput3 = grammarSpeakingActivity.interactor;
                if (grammarSpeakingInteractorInput3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("interactor");
                } else {
                    grammarSpeakingInteractorInput = grammarSpeakingInteractorInput3;
                }
                grammarSpeakingInteractorInput.requestNextPractice();
                return;
            }
            GrammarSpeakingInteractorInput grammarSpeakingInteractorInput4 = grammarSpeakingActivity.interactor;
            if (grammarSpeakingInteractorInput4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("interactor");
            } else {
                grammarSpeakingInteractorInput = grammarSpeakingInteractorInput4;
            }
            grammarSpeakingInteractorInput.close();
            return;
        }
        GrammarSpeakingInteractorInput grammarSpeakingInteractorInput5 = grammarSpeakingActivity.interactor;
        if (grammarSpeakingInteractorInput5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
        } else {
            grammarSpeakingInteractorInput = grammarSpeakingInteractorInput5;
        }
        grammarSpeakingInteractorInput.close();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void wordsCollectionSelectorLauncher$lambda$0(GrammarSpeakingActivity grammarSpeakingActivity, ActivityResult activityResult) {
        if (activityResult.getResultCode() != -1 || activityResult.getData() == null) {
            return;
        }
        Intent data = activityResult.getData();
        Intrinsics.checkNotNull(data);
        int intExtra = data.getIntExtra("WORDS_USER_PACK_ID_EXTRA", 0);
        Intent data2 = activityResult.getData();
        Intrinsics.checkNotNull(data2);
        Serializable serializableExtra = data2.getSerializableExtra("WORDS_COLLECTION_KIND_EXTRA");
        GrammarSpeakingInteractorInput grammarSpeakingInteractorInput = null;
        WordsCollectionKind wordsCollectionKind = serializableExtra instanceof WordsCollectionKind ? (WordsCollectionKind) serializableExtra : null;
        if (wordsCollectionKind != null) {
            GrammarSpeakingInteractorInput grammarSpeakingInteractorInput2 = grammarSpeakingActivity.interactor;
            if (grammarSpeakingInteractorInput2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("interactor");
            } else {
                grammarSpeakingInteractorInput = grammarSpeakingInteractorInput2;
            }
            grammarSpeakingInteractorInput.requestFavoritesAdd(wordsCollectionKind, intExtra);
        }
    }

    @Override // com.lolaspeak.lolaspeak.components.LocalizedActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ActivityGrammarSpeakingBinding inflate = ActivityGrammarSpeakingBinding.inflate(getLayoutInflater());
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        this.binding = inflate;
        GrammarSpeakingInteractorInput grammarSpeakingInteractorInput = null;
        if (inflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            inflate = null;
        }
        setContentView(inflate.getRoot());
        getWindow().addFlags(128);
        GrammarSpeakingConfigurator.INSTANCE.configure(this);
        configureView();
        GrammarSpeakingInteractorInput grammarSpeakingInteractorInput2 = this.interactor;
        if (grammarSpeakingInteractorInput2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
        } else {
            grammarSpeakingInteractorInput = grammarSpeakingInteractorInput2;
        }
        grammarSpeakingInteractorInput.checkSecondLanguage();
    }

    public final void configure(GrammarSpeakingInteractorInput interactor, GrammarSpeakingRouterInput router) {
        Intrinsics.checkNotNullParameter(interactor, "interactor");
        Intrinsics.checkNotNullParameter(router, "router");
        this.interactor = interactor;
        this.router = router;
    }

    private final void configureView() {
        GrammarSpeakingActivity grammarSpeakingActivity = this;
        this.correctAnswerBackground = BackgroundFactory.grammarSpeakingCurrentTaskCorrect$default(BackgroundFactory.INSTANCE, grammarSpeakingActivity, 0.0f, 0.0f, 6, null);
        this.incorrectAnswerBackground = BackgroundFactory.grammarSpeakingCurrentTaskIncorrect$default(BackgroundFactory.INSTANCE, grammarSpeakingActivity, 0.0f, 0.0f, 6, null);
        final ActivityGrammarSpeakingBinding activityGrammarSpeakingBinding = this.binding;
        GrammarSpeakingTaskItemAdapter grammarSpeakingTaskItemAdapter = null;
        if (activityGrammarSpeakingBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityGrammarSpeakingBinding = null;
        }
        ViewCompat.setOnApplyWindowInsetsListener(activityGrammarSpeakingBinding.getRoot(), new OnApplyWindowInsetsListener() { // from class: com.lolaspeak.lolaspeak.modules.grammarspeaking.activity.GrammarSpeakingActivity$$ExternalSyntheticLambda3
            @Override // androidx.core.view.OnApplyWindowInsetsListener
            public final WindowInsetsCompat onApplyWindowInsets(View view, WindowInsetsCompat windowInsetsCompat) {
                WindowInsetsCompat configureView$lambda$0$0;
                configureView$lambda$0$0 = GrammarSpeakingActivity.configureView$lambda$0$0(ActivityGrammarSpeakingBinding.this, view, windowInsetsCompat);
                return configureView$lambda$0$0;
            }
        });
        this.taskItemAdapter = new GrammarSpeakingTaskItemAdapter(new Function1() { // from class: com.lolaspeak.lolaspeak.modules.grammarspeaking.activity.GrammarSpeakingActivity$$ExternalSyntheticLambda7
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit configureView$lambda$0$1;
                configureView$lambda$0$1 = GrammarSpeakingActivity.configureView$lambda$0$1(ActivityGrammarSpeakingBinding.this, this, (GrammarSpeakingTaskItem) obj);
                return configureView$lambda$0$1;
            }
        });
        Drawable segmentedProgressNormal$default = BackgroundFactory.segmentedProgressNormal$default(BackgroundFactory.INSTANCE, grammarSpeakingActivity, 0.0f, 0.0f, 6, null);
        Drawable segmentedProgressCurrent$default = BackgroundFactory.segmentedProgressCurrent$default(BackgroundFactory.INSTANCE, grammarSpeakingActivity, 0.0f, 0.0f, 6, null);
        ActivityGrammarSpeakingBinding activityGrammarSpeakingBinding2 = this.binding;
        if (activityGrammarSpeakingBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityGrammarSpeakingBinding2 = null;
        }
        activityGrammarSpeakingBinding2.segmentedProgressBar.setNormalBackground(segmentedProgressNormal$default);
        ActivityGrammarSpeakingBinding activityGrammarSpeakingBinding3 = this.binding;
        if (activityGrammarSpeakingBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityGrammarSpeakingBinding3 = null;
        }
        activityGrammarSpeakingBinding3.segmentedProgressBar.setCurrentBackground(segmentedProgressCurrent$default);
        ActivityGrammarSpeakingBinding activityGrammarSpeakingBinding4 = this.binding;
        if (activityGrammarSpeakingBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityGrammarSpeakingBinding4 = null;
        }
        activityGrammarSpeakingBinding4.segmentedProgressBar.setPassedBackground(segmentedProgressCurrent$default);
        activityGrammarSpeakingBinding.closeButton.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.grammarspeaking.activity.GrammarSpeakingActivity$$ExternalSyntheticLambda8
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                GrammarSpeakingActivity.configureView$lambda$0$2(GrammarSpeakingActivity.this, view);
            }
        });
        activityGrammarSpeakingBinding.issueButton.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.grammarspeaking.activity.GrammarSpeakingActivity$$ExternalSyntheticLambda9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                GrammarSpeakingActivity.configureView$lambda$0$3(GrammarSpeakingActivity.this, view);
            }
        });
        activityGrammarSpeakingBinding.theoryButton.setBackground(BackgroundFactory.INSTANCE.secondaryButton(grammarSpeakingActivity, 20.0f, 1.0f));
        activityGrammarSpeakingBinding.theoryButton.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.grammarspeaking.activity.GrammarSpeakingActivity$$ExternalSyntheticLambda10
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                GrammarSpeakingActivity.configureView$lambda$0$4(GrammarSpeakingActivity.this, view);
            }
        });
        activityGrammarSpeakingBinding.continueButton.setBackground(BackgroundFactory.INSTANCE.primaryButton(grammarSpeakingActivity, 16.0f, 1.0f));
        activityGrammarSpeakingBinding.startOverButton.setBackground(BackgroundFactory.INSTANCE.secondaryButton(grammarSpeakingActivity, 16.0f, 1.0f));
        activityGrammarSpeakingBinding.startOverButton.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.grammarspeaking.activity.GrammarSpeakingActivity$$ExternalSyntheticLambda12
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                GrammarSpeakingActivity.configureView$lambda$0$5(GrammarSpeakingActivity.this, view);
            }
        });
        ChatAnswerComponent chatAnswerComponent = activityGrammarSpeakingBinding.chatAnswerComponent;
        ScalingAmplitudeCirclesView scalingAmplitudeCirclesView = activityGrammarSpeakingBinding.scalingAmplitudeCirclesView;
        Intrinsics.checkNotNullExpressionValue(scalingAmplitudeCirclesView, "scalingAmplitudeCirclesView");
        chatAnswerComponent.setAmplitudeVisualizerView(scalingAmplitudeCirclesView);
        activityGrammarSpeakingBinding.chatAnswerComponent.onStart(new Function0() { // from class: com.lolaspeak.lolaspeak.modules.grammarspeaking.activity.GrammarSpeakingActivity$$ExternalSyntheticLambda13
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Unit configureView$lambda$0$6;
                configureView$lambda$0$6 = GrammarSpeakingActivity.configureView$lambda$0$6(GrammarSpeakingActivity.this);
                return configureView$lambda$0$6;
            }
        });
        activityGrammarSpeakingBinding.chatAnswerComponent.onEnd(new Function0() { // from class: com.lolaspeak.lolaspeak.modules.grammarspeaking.activity.GrammarSpeakingActivity$$ExternalSyntheticLambda14
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Unit configureView$lambda$0$7;
                configureView$lambda$0$7 = GrammarSpeakingActivity.configureView$lambda$0$7(GrammarSpeakingActivity.this);
                return configureView$lambda$0$7;
            }
        });
        activityGrammarSpeakingBinding.chatAnswerComponent.onSend(new Function0() { // from class: com.lolaspeak.lolaspeak.modules.grammarspeaking.activity.GrammarSpeakingActivity$$ExternalSyntheticLambda15
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Unit configureView$lambda$0$8;
                configureView$lambda$0$8 = GrammarSpeakingActivity.configureView$lambda$0$8(GrammarSpeakingActivity.this);
                return configureView$lambda$0$8;
            }
        });
        activityGrammarSpeakingBinding.chatAnswerComponent.onCancel(new Function0() { // from class: com.lolaspeak.lolaspeak.modules.grammarspeaking.activity.GrammarSpeakingActivity$$ExternalSyntheticLambda16
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Unit configureView$lambda$0$9;
                configureView$lambda$0$9 = GrammarSpeakingActivity.configureView$lambda$0$9(GrammarSpeakingActivity.this);
                return configureView$lambda$0$9;
            }
        });
        activityGrammarSpeakingBinding.replayUserAudioButton.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.grammarspeaking.activity.GrammarSpeakingActivity$$ExternalSyntheticLambda4
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                GrammarSpeakingActivity.configureView$lambda$0$10(GrammarSpeakingActivity.this, view);
            }
        });
        activityGrammarSpeakingBinding.hintButton.setOnTouchListener(new View.OnTouchListener() { // from class: com.lolaspeak.lolaspeak.modules.grammarspeaking.activity.GrammarSpeakingActivity$$ExternalSyntheticLambda5
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                boolean configureView$lambda$0$11;
                configureView$lambda$0$11 = GrammarSpeakingActivity.configureView$lambda$0$11(ActivityGrammarSpeakingBinding.this, view, motionEvent);
                return configureView$lambda$0$11;
            }
        });
        activityGrammarSpeakingBinding.grammarButton.setBackground(BackgroundFactory.greenButton$default(BackgroundFactory.INSTANCE, grammarSpeakingActivity, 0.0f, 0.0f, 6, null));
        activityGrammarSpeakingBinding.grammarButton.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.grammarspeaking.activity.GrammarSpeakingActivity$$ExternalSyntheticLambda6
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                GrammarSpeakingActivity.configureView$lambda$0$12(GrammarSpeakingActivity.this, view);
            }
        });
        RecyclerView recyclerView = activityGrammarSpeakingBinding.taskRecyclerView;
        DefaultItemAnimator defaultItemAnimator = new DefaultItemAnimator();
        defaultItemAnimator.setAddDuration(300L);
        defaultItemAnimator.setChangeDuration(300L);
        defaultItemAnimator.setRemoveDuration(300L);
        defaultItemAnimator.setMoveDuration(300L);
        recyclerView.setItemAnimator(defaultItemAnimator);
        activityGrammarSpeakingBinding.taskRecyclerView.setLayoutManager(new LinearLayoutManager(grammarSpeakingActivity, 1, true));
        RecyclerView recyclerView2 = activityGrammarSpeakingBinding.taskRecyclerView;
        GrammarSpeakingTaskItemAdapter grammarSpeakingTaskItemAdapter2 = this.taskItemAdapter;
        if (grammarSpeakingTaskItemAdapter2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("taskItemAdapter");
        } else {
            grammarSpeakingTaskItemAdapter = grammarSpeakingTaskItemAdapter2;
        }
        recyclerView2.setAdapter(grammarSpeakingTaskItemAdapter);
        Glide.with((FragmentActivity) this).asGif().load(Integer.valueOf(R.drawable.fire_animation)).into(activityGrammarSpeakingBinding.fire);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final WindowInsetsCompat configureView$lambda$0$0(ActivityGrammarSpeakingBinding activityGrammarSpeakingBinding, View v, WindowInsetsCompat insets) {
        Intrinsics.checkNotNullParameter(v, "v");
        Intrinsics.checkNotNullParameter(insets, "insets");
        Insets insets2 = insets.getInsets(WindowInsetsCompat.Type.systemBars() | WindowInsetsCompat.Type.displayCutout());
        Intrinsics.checkNotNullExpressionValue(insets2, "getInsets(...)");
        ConstraintLayout headerView = activityGrammarSpeakingBinding.headerView;
        Intrinsics.checkNotNullExpressionValue(headerView, "headerView");
        ConstraintLayout constraintLayout = headerView;
        constraintLayout.setPadding(constraintLayout.getPaddingLeft(), insets2.top, constraintLayout.getPaddingRight(), constraintLayout.getPaddingBottom());
        ConstraintLayout userInputControlsContainer = activityGrammarSpeakingBinding.userInputControlsContainer;
        Intrinsics.checkNotNullExpressionValue(userInputControlsContainer, "userInputControlsContainer");
        ConstraintLayout constraintLayout2 = userInputControlsContainer;
        constraintLayout2.setPadding(constraintLayout2.getPaddingLeft(), constraintLayout2.getPaddingTop(), constraintLayout2.getPaddingRight(), insets2.bottom);
        ConstraintLayout continueViewControlsContainer = activityGrammarSpeakingBinding.continueViewControlsContainer;
        Intrinsics.checkNotNullExpressionValue(continueViewControlsContainer, "continueViewControlsContainer");
        ConstraintLayout constraintLayout3 = continueViewControlsContainer;
        constraintLayout3.setPadding(constraintLayout3.getPaddingLeft(), constraintLayout3.getPaddingTop(), constraintLayout3.getPaddingRight(), insets2.bottom);
        Space bottomPanelViewSpacer = activityGrammarSpeakingBinding.bottomPanelViewSpacer;
        Intrinsics.checkNotNullExpressionValue(bottomPanelViewSpacer, "bottomPanelViewSpacer");
        Space space = bottomPanelViewSpacer;
        ViewGroup.LayoutParams layoutParams = space.getLayoutParams();
        if (layoutParams != null) {
            layoutParams.height = insets2.bottom;
            space.setLayoutParams(layoutParams);
            return insets;
        }
        throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit configureView$lambda$0$1(ActivityGrammarSpeakingBinding activityGrammarSpeakingBinding, GrammarSpeakingActivity grammarSpeakingActivity, GrammarSpeakingTaskItem it) {
        Intrinsics.checkNotNullParameter(it, "it");
        RecyclerView taskRecyclerView = activityGrammarSpeakingBinding.taskRecyclerView;
        Intrinsics.checkNotNullExpressionValue(taskRecyclerView, "taskRecyclerView");
        ViewExtKt.performHapticFeedback(taskRecyclerView);
        GrammarSpeakingInteractorInput grammarSpeakingInteractorInput = grammarSpeakingActivity.interactor;
        if (grammarSpeakingInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            grammarSpeakingInteractorInput = null;
        }
        grammarSpeakingInteractorInput.requestWordsCollectionSelector(it);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void configureView$lambda$0$2(GrammarSpeakingActivity grammarSpeakingActivity, View view) {
        GrammarSpeakingInteractorInput grammarSpeakingInteractorInput = grammarSpeakingActivity.interactor;
        if (grammarSpeakingInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            grammarSpeakingInteractorInput = null;
        }
        grammarSpeakingInteractorInput.onCloseClicked();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void configureView$lambda$0$3(GrammarSpeakingActivity grammarSpeakingActivity, View view) {
        Intrinsics.checkNotNull(view);
        ViewExtKt.performHapticFeedback(view);
        GrammarSpeakingInteractorInput grammarSpeakingInteractorInput = grammarSpeakingActivity.interactor;
        if (grammarSpeakingInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            grammarSpeakingInteractorInput = null;
        }
        grammarSpeakingInteractorInput.requestIssue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void configureView$lambda$0$4(GrammarSpeakingActivity grammarSpeakingActivity, View view) {
        Intrinsics.checkNotNull(view);
        ViewExtKt.performHapticFeedback(view);
        GrammarSpeakingInteractorInput grammarSpeakingInteractorInput = grammarSpeakingActivity.interactor;
        if (grammarSpeakingInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            grammarSpeakingInteractorInput = null;
        }
        grammarSpeakingInteractorInput.requestTheory();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void configureView$lambda$0$5(GrammarSpeakingActivity grammarSpeakingActivity, View view) {
        Intrinsics.checkNotNull(view);
        ViewExtKt.performHapticFeedback(view);
        GrammarSpeakingInteractorInput grammarSpeakingInteractorInput = grammarSpeakingActivity.interactor;
        if (grammarSpeakingInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            grammarSpeakingInteractorInput = null;
        }
        grammarSpeakingInteractorInput.startOverClicked();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit configureView$lambda$0$6(GrammarSpeakingActivity grammarSpeakingActivity) {
        GrammarSpeakingInteractorInput grammarSpeakingInteractorInput = grammarSpeakingActivity.interactor;
        if (grammarSpeakingInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            grammarSpeakingInteractorInput = null;
        }
        grammarSpeakingInteractorInput.startUserAnswer();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit configureView$lambda$0$7(GrammarSpeakingActivity grammarSpeakingActivity) {
        GrammarSpeakingInteractorInput grammarSpeakingInteractorInput = grammarSpeakingActivity.interactor;
        if (grammarSpeakingInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            grammarSpeakingInteractorInput = null;
        }
        grammarSpeakingInteractorInput.finishUserAnswer();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit configureView$lambda$0$8(GrammarSpeakingActivity grammarSpeakingActivity) {
        GrammarSpeakingInteractorInput grammarSpeakingInteractorInput = grammarSpeakingActivity.interactor;
        if (grammarSpeakingInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            grammarSpeakingInteractorInput = null;
        }
        grammarSpeakingInteractorInput.sendUserAnswer();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit configureView$lambda$0$9(GrammarSpeakingActivity grammarSpeakingActivity) {
        GrammarSpeakingInteractorInput grammarSpeakingInteractorInput = grammarSpeakingActivity.interactor;
        if (grammarSpeakingInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            grammarSpeakingInteractorInput = null;
        }
        grammarSpeakingInteractorInput.cancelUserAnswer();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void configureView$lambda$0$10(GrammarSpeakingActivity grammarSpeakingActivity, View view) {
        Intrinsics.checkNotNull(view);
        ViewExtKt.performHapticFeedback(view);
        GrammarSpeakingInteractorInput grammarSpeakingInteractorInput = grammarSpeakingActivity.interactor;
        if (grammarSpeakingInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            grammarSpeakingInteractorInput = null;
        }
        grammarSpeakingInteractorInput.toggleUserAudio();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean configureView$lambda$0$11(ActivityGrammarSpeakingBinding activityGrammarSpeakingBinding, View view, MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            Intrinsics.checkNotNull(view);
            ViewExtKt.performHapticFeedback(view);
            activityGrammarSpeakingBinding.hintTextView.setVisibility(0);
            activityGrammarSpeakingBinding.hintSeparatorView.setVisibility(0);
        } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
            Intrinsics.checkNotNull(view);
            ViewExtKt.performHapticFeedback(view);
            activityGrammarSpeakingBinding.hintTextView.setVisibility(8);
            activityGrammarSpeakingBinding.hintSeparatorView.setVisibility(8);
        }
        return view.onTouchEvent(motionEvent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void configureView$lambda$0$12(GrammarSpeakingActivity grammarSpeakingActivity, View view) {
        Intrinsics.checkNotNull(view);
        ViewExtKt.performHapticFeedback(view);
        GrammarSpeakingInteractorInput grammarSpeakingInteractorInput = grammarSpeakingActivity.interactor;
        if (grammarSpeakingInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            grammarSpeakingInteractorInput = null;
        }
        grammarSpeakingInteractorInput.requestGrammar();
    }

    @Override // com.lolaspeak.lolaspeak.modules.grammarspeaking.activity.GrammarSpeakingActivityInput
    public void close() {
        GrammarSpeakingRouterInput grammarSpeakingRouterInput = this.router;
        if (grammarSpeakingRouterInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("router");
            grammarSpeakingRouterInput = null;
        }
        grammarSpeakingRouterInput.close();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        GrammarSpeakingInteractorInput grammarSpeakingInteractorInput = this.interactor;
        if (grammarSpeakingInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            grammarSpeakingInteractorInput = null;
        }
        grammarSpeakingInteractorInput.onDestroy();
    }

    @Override // com.lolaspeak.lolaspeak.modules.grammarspeaking.activity.GrammarSpeakingActivityInput
    public void displayLoaderState(boolean visible) {
        ActivityGrammarSpeakingBinding activityGrammarSpeakingBinding = this.binding;
        if (activityGrammarSpeakingBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityGrammarSpeakingBinding = null;
        }
        LinearLayout loader = activityGrammarSpeakingBinding.loader;
        Intrinsics.checkNotNullExpressionValue(loader, "loader");
        loader.setVisibility(visible ? 0 : 8);
    }

    @Override // com.lolaspeak.lolaspeak.modules.grammarspeaking.activity.GrammarSpeakingActivityInput
    public void displayLanguagesScreen() {
        GrammarSpeakingRouterInput grammarSpeakingRouterInput = this.router;
        if (grammarSpeakingRouterInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("router");
            grammarSpeakingRouterInput = null;
        }
        grammarSpeakingRouterInput.openLanguagesScreen(this.languagesLauncher);
    }

    @Override // com.lolaspeak.lolaspeak.modules.grammarspeaking.activity.GrammarSpeakingActivityInput
    public void displayReplayUserAudioButtonState(boolean isPlaying) {
        int i;
        ActivityGrammarSpeakingBinding activityGrammarSpeakingBinding = this.binding;
        if (activityGrammarSpeakingBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityGrammarSpeakingBinding = null;
        }
        ImageView imageView = activityGrammarSpeakingBinding.replayUserAudioButton;
        if (isPlaying) {
            i = R.drawable.ic_stop_glassy;
        } else {
            i = R.drawable.ic_record_voice_over_glassy;
        }
        imageView.setImageResource(i);
    }

    @Override // com.lolaspeak.lolaspeak.modules.grammarspeaking.activity.GrammarSpeakingActivityInput
    public void displayProgressBarTotal(int totalPhrasesCount) {
        ActivityGrammarSpeakingBinding activityGrammarSpeakingBinding = this.binding;
        if (activityGrammarSpeakingBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityGrammarSpeakingBinding = null;
        }
        SegmentedProgressBar segmentedProgressBar = activityGrammarSpeakingBinding.segmentedProgressBar;
        Intrinsics.checkNotNullExpressionValue(segmentedProgressBar, "segmentedProgressBar");
        SegmentedProgressBar.initialize$default(segmentedProgressBar, totalPhrasesCount, 0, 2, null);
    }

    @Override // com.lolaspeak.lolaspeak.modules.grammarspeaking.activity.GrammarSpeakingActivityInput
    public void displayProgressBarProgress(int progress) {
        ActivityGrammarSpeakingBinding activityGrammarSpeakingBinding = this.binding;
        if (activityGrammarSpeakingBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityGrammarSpeakingBinding = null;
        }
        activityGrammarSpeakingBinding.segmentedProgressBar.setProgress(progress);
    }

    @Override // com.lolaspeak.lolaspeak.modules.grammarspeaking.activity.GrammarSpeakingActivityInput
    public void displayTaskItems(List<GrammarSpeakingTaskItem> taskItems) {
        Intrinsics.checkNotNullParameter(taskItems, "taskItems");
        GrammarSpeakingTaskItemAdapter grammarSpeakingTaskItemAdapter = this.taskItemAdapter;
        ActivityGrammarSpeakingBinding activityGrammarSpeakingBinding = null;
        if (grammarSpeakingTaskItemAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("taskItemAdapter");
            grammarSpeakingTaskItemAdapter = null;
        }
        grammarSpeakingTaskItemAdapter.submitList(taskItems);
        ActivityGrammarSpeakingBinding activityGrammarSpeakingBinding2 = this.binding;
        if (activityGrammarSpeakingBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            activityGrammarSpeakingBinding = activityGrammarSpeakingBinding2;
        }
        activityGrammarSpeakingBinding.taskRecyclerView.postDelayed(new Runnable() { // from class: com.lolaspeak.lolaspeak.modules.grammarspeaking.activity.GrammarSpeakingActivity$$ExternalSyntheticLambda25
            @Override // java.lang.Runnable
            public final void run() {
                GrammarSpeakingActivity.displayTaskItems$lambda$0(GrammarSpeakingActivity.this);
            }
        }, 50L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void displayTaskItems$lambda$0(GrammarSpeakingActivity grammarSpeakingActivity) {
        ActivityGrammarSpeakingBinding activityGrammarSpeakingBinding = grammarSpeakingActivity.binding;
        if (activityGrammarSpeakingBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityGrammarSpeakingBinding = null;
        }
        activityGrammarSpeakingBinding.taskRecyclerView.smoothScrollToPosition(0);
    }

    @Override // com.lolaspeak.lolaspeak.modules.grammarspeaking.activity.GrammarSpeakingActivityInput
    public void displayHintText(GrammarSpeakingPhrase currentTask) {
        Intrinsics.checkNotNullParameter(currentTask, "currentTask");
        ActivityGrammarSpeakingBinding activityGrammarSpeakingBinding = this.binding;
        ActivityGrammarSpeakingBinding activityGrammarSpeakingBinding2 = null;
        if (activityGrammarSpeakingBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityGrammarSpeakingBinding = null;
        }
        activityGrammarSpeakingBinding.taskTextView.setText(currentTask.getContent().getTextLocalized());
        ActivityGrammarSpeakingBinding activityGrammarSpeakingBinding3 = this.binding;
        if (activityGrammarSpeakingBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityGrammarSpeakingBinding3 = null;
        }
        activityGrammarSpeakingBinding3.taskPhraseTextView.setText(currentTask.getContent().getTextToShow());
        ActivityGrammarSpeakingBinding activityGrammarSpeakingBinding4 = this.binding;
        if (activityGrammarSpeakingBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            activityGrammarSpeakingBinding2 = activityGrammarSpeakingBinding4;
        }
        activityGrammarSpeakingBinding2.hintTextView.setText(currentTask.getContent().getEnglishSentence());
    }

    @Override // com.lolaspeak.lolaspeak.modules.grammarspeaking.activity.GrammarSpeakingActivityInput
    public void displayHintButtonState(boolean visible) {
        ActivityGrammarSpeakingBinding activityGrammarSpeakingBinding = this.binding;
        if (activityGrammarSpeakingBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityGrammarSpeakingBinding = null;
        }
        ImageButton hintButton = activityGrammarSpeakingBinding.hintButton;
        Intrinsics.checkNotNullExpressionValue(hintButton, "hintButton");
        hintButton.setVisibility(visible ? 0 : 8);
    }

    @Override // com.lolaspeak.lolaspeak.modules.grammarspeaking.activity.GrammarSpeakingActivityInput
    public void displayTryAgainView() {
        ActivityGrammarSpeakingBinding activityGrammarSpeakingBinding = this.binding;
        if (activityGrammarSpeakingBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityGrammarSpeakingBinding = null;
        }
        activityGrammarSpeakingBinding.startOverButton.setVisibility(8);
        activityGrammarSpeakingBinding.continueButton.setText(R.string.common_try_again);
        activityGrammarSpeakingBinding.continueButton.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.grammarspeaking.activity.GrammarSpeakingActivity$$ExternalSyntheticLambda17
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                GrammarSpeakingActivity.displayTryAgainView$lambda$0$0(GrammarSpeakingActivity.this, view);
            }
        });
        MaterialCardView continueView = activityGrammarSpeakingBinding.continueView;
        Intrinsics.checkNotNullExpressionValue(continueView, "continueView");
        updateBottomPanelViewVisibility(continueView, true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void displayTryAgainView$lambda$0$0(GrammarSpeakingActivity grammarSpeakingActivity, View view) {
        Intrinsics.checkNotNull(view);
        ViewExtKt.performHapticFeedback(view);
        GrammarSpeakingInteractorInput grammarSpeakingInteractorInput = grammarSpeakingActivity.interactor;
        if (grammarSpeakingInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            grammarSpeakingInteractorInput = null;
        }
        grammarSpeakingInteractorInput.startOverClicked();
    }

    @Override // com.lolaspeak.lolaspeak.modules.grammarspeaking.activity.GrammarSpeakingActivityInput
    public void displayStartOverView() {
        ActivityGrammarSpeakingBinding activityGrammarSpeakingBinding = this.binding;
        if (activityGrammarSpeakingBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityGrammarSpeakingBinding = null;
        }
        activityGrammarSpeakingBinding.startOverButton.setVisibility(0);
        activityGrammarSpeakingBinding.continueButton.setText(R.string.common_continue);
        activityGrammarSpeakingBinding.continueButton.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.grammarspeaking.activity.GrammarSpeakingActivity$$ExternalSyntheticLambda18
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                GrammarSpeakingActivity.displayStartOverView$lambda$0$0(GrammarSpeakingActivity.this, view);
            }
        });
        MaterialCardView continueView = activityGrammarSpeakingBinding.continueView;
        Intrinsics.checkNotNullExpressionValue(continueView, "continueView");
        updateBottomPanelViewVisibility(continueView, true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void displayStartOverView$lambda$0$0(GrammarSpeakingActivity grammarSpeakingActivity, View view) {
        Intrinsics.checkNotNull(view);
        ViewExtKt.performHapticFeedback(view);
        GrammarSpeakingInteractorInput grammarSpeakingInteractorInput = grammarSpeakingActivity.interactor;
        if (grammarSpeakingInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            grammarSpeakingInteractorInput = null;
        }
        grammarSpeakingInteractorInput.requestContinuePractice();
    }

    @Override // com.lolaspeak.lolaspeak.modules.grammarspeaking.activity.GrammarSpeakingActivityInput
    public void displayUserInputControlsView() {
        ActivityGrammarSpeakingBinding activityGrammarSpeakingBinding = this.binding;
        if (activityGrammarSpeakingBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityGrammarSpeakingBinding = null;
        }
        activityGrammarSpeakingBinding.chatAnswerComponent.resetInitialState();
        activityGrammarSpeakingBinding.hintTextView.setVisibility(8);
        activityGrammarSpeakingBinding.hintSeparatorView.setVisibility(8);
        MaterialCardView userInputControlsView = activityGrammarSpeakingBinding.userInputControlsView;
        Intrinsics.checkNotNullExpressionValue(userInputControlsView, "userInputControlsView");
        updateBottomPanelViewVisibility(userInputControlsView, true);
        activityGrammarSpeakingBinding.bottomPanelView.postDelayed(new Runnable() { // from class: com.lolaspeak.lolaspeak.modules.grammarspeaking.activity.GrammarSpeakingActivity$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                GrammarSpeakingActivity.displayUserInputControlsView$lambda$0$0(GrammarSpeakingActivity.this);
            }
        }, 300L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void displayUserInputControlsView$lambda$0$0(final GrammarSpeakingActivity grammarSpeakingActivity) {
        grammarSpeakingActivity.checkPermission(new Function1() { // from class: com.lolaspeak.lolaspeak.modules.grammarspeaking.activity.GrammarSpeakingActivity$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit displayUserInputControlsView$lambda$0$0$0;
                displayUserInputControlsView$lambda$0$0$0 = GrammarSpeakingActivity.displayUserInputControlsView$lambda$0$0$0(GrammarSpeakingActivity.this, ((Boolean) obj).booleanValue());
                return displayUserInputControlsView$lambda$0$0$0;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit displayUserInputControlsView$lambda$0$0$0(GrammarSpeakingActivity grammarSpeakingActivity, boolean z) {
        if (!z) {
            GrammarSpeakingInteractorInput grammarSpeakingInteractorInput = grammarSpeakingActivity.interactor;
            if (grammarSpeakingInteractorInput == null) {
                Intrinsics.throwUninitializedPropertyAccessException("interactor");
                grammarSpeakingInteractorInput = null;
            }
            grammarSpeakingInteractorInput.close();
        }
        return Unit.INSTANCE;
    }

    @Override // com.lolaspeak.lolaspeak.modules.grammarspeaking.activity.GrammarSpeakingActivityInput
    public void displayUserInputControlsViewHidden() {
        ActivityGrammarSpeakingBinding activityGrammarSpeakingBinding = this.binding;
        if (activityGrammarSpeakingBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityGrammarSpeakingBinding = null;
        }
        MaterialCardView userInputControlsView = activityGrammarSpeakingBinding.userInputControlsView;
        Intrinsics.checkNotNullExpressionValue(userInputControlsView, "userInputControlsView");
        updateBottomPanelViewVisibility(userInputControlsView, false);
    }

    @Override // com.lolaspeak.lolaspeak.modules.grammarspeaking.activity.GrammarSpeakingActivityInput
    public void displayContinueViewHidden() {
        ActivityGrammarSpeakingBinding activityGrammarSpeakingBinding = this.binding;
        if (activityGrammarSpeakingBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityGrammarSpeakingBinding = null;
        }
        MaterialCardView continueView = activityGrammarSpeakingBinding.continueView;
        Intrinsics.checkNotNullExpressionValue(continueView, "continueView");
        updateBottomPanelViewVisibility(continueView, false);
    }

    @Override // com.lolaspeak.lolaspeak.modules.grammarspeaking.activity.GrammarSpeakingActivityInput
    public void displayEmptyResult() {
        ActivityGrammarSpeakingBinding activityGrammarSpeakingBinding = this.binding;
        ActivityGrammarSpeakingBinding activityGrammarSpeakingBinding2 = null;
        if (activityGrammarSpeakingBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityGrammarSpeakingBinding = null;
        }
        activityGrammarSpeakingBinding.answerContainer.setVisibility(8);
        ActivityGrammarSpeakingBinding activityGrammarSpeakingBinding3 = this.binding;
        if (activityGrammarSpeakingBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            activityGrammarSpeakingBinding2 = activityGrammarSpeakingBinding3;
        }
        activityGrammarSpeakingBinding2.replayUserAudioButton.setVisibility(8);
    }

    @Override // com.lolaspeak.lolaspeak.modules.grammarspeaking.activity.GrammarSpeakingActivityInput
    public void displayWordsCollectionSelector() {
        GrammarSpeakingRouterInput grammarSpeakingRouterInput = this.router;
        if (grammarSpeakingRouterInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("router");
            grammarSpeakingRouterInput = null;
        }
        grammarSpeakingRouterInput.openWordsCollectionSelector(this.wordsCollectionSelectorLauncher);
    }

    @Override // com.lolaspeak.lolaspeak.modules.grammarspeaking.activity.GrammarSpeakingActivityInput
    public void displayFavoritesScreen(String phraseText, WordsCollectionKind wordsCollectionKind, int wordsUserPackId) {
        Intrinsics.checkNotNullParameter(phraseText, "phraseText");
        Intrinsics.checkNotNullParameter(wordsCollectionKind, "wordsCollectionKind");
        GrammarSpeakingRouterInput grammarSpeakingRouterInput = this.router;
        if (grammarSpeakingRouterInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("router");
            grammarSpeakingRouterInput = null;
        }
        grammarSpeakingRouterInput.openFavoritesScreen(phraseText, wordsCollectionKind, wordsUserPackId);
    }

    @Override // com.lolaspeak.lolaspeak.modules.grammarspeaking.activity.GrammarSpeakingActivityInput
    public void displayRecordingFinished() {
        ActivityGrammarSpeakingBinding activityGrammarSpeakingBinding = this.binding;
        if (activityGrammarSpeakingBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityGrammarSpeakingBinding = null;
        }
        activityGrammarSpeakingBinding.chatAnswerComponent.setRecordingFinished();
    }

    @Override // com.lolaspeak.lolaspeak.modules.grammarspeaking.activity.GrammarSpeakingActivityInput
    public void displayRecognitionError() {
        ActivityGrammarSpeakingBinding activityGrammarSpeakingBinding = this.binding;
        ActivityGrammarSpeakingBinding activityGrammarSpeakingBinding2 = null;
        if (activityGrammarSpeakingBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityGrammarSpeakingBinding = null;
        }
        activityGrammarSpeakingBinding.chatAnswerComponent.resetInitialState();
        ActivityGrammarSpeakingBinding activityGrammarSpeakingBinding3 = this.binding;
        if (activityGrammarSpeakingBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            activityGrammarSpeakingBinding2 = activityGrammarSpeakingBinding3;
        }
        activityGrammarSpeakingBinding2.replayUserAudioButton.setVisibility(8);
    }

    @Override // com.lolaspeak.lolaspeak.modules.grammarspeaking.activity.GrammarSpeakingActivityInput
    public void displayUserIsSpeaking(boolean isSpeaking) {
        ActivityGrammarSpeakingBinding activityGrammarSpeakingBinding = this.binding;
        if (activityGrammarSpeakingBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityGrammarSpeakingBinding = null;
        }
        activityGrammarSpeakingBinding.chatAnswerComponent.onUserIsSpeaking(isSpeaking);
    }

    @Override // com.lolaspeak.lolaspeak.modules.grammarspeaking.activity.GrammarSpeakingActivityInput
    public void displayUserSpeechAmplitude(int amplitude) {
        ActivityGrammarSpeakingBinding activityGrammarSpeakingBinding = this.binding;
        if (activityGrammarSpeakingBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityGrammarSpeakingBinding = null;
        }
        activityGrammarSpeakingBinding.chatAnswerComponent.updateUserSpeechAmplitude(amplitude);
    }

    @Override // com.lolaspeak.lolaspeak.modules.grammarspeaking.activity.GrammarSpeakingActivityInput
    public void displayUserAudioPreview(String filepath) {
        Intrinsics.checkNotNullParameter(filepath, "filepath");
        ActivityGrammarSpeakingBinding activityGrammarSpeakingBinding = this.binding;
        if (activityGrammarSpeakingBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityGrammarSpeakingBinding = null;
        }
        activityGrammarSpeakingBinding.chatAnswerComponent.recordingIsReadyToSend();
        activityGrammarSpeakingBinding.replayUserAudioButton.setImageResource(R.drawable.ic_record_voice_over_glassy);
        ImageView replayUserAudioButton = activityGrammarSpeakingBinding.replayUserAudioButton;
        Intrinsics.checkNotNullExpressionValue(replayUserAudioButton, "replayUserAudioButton");
        replayUserAudioButton.setVisibility(0);
    }

    @Override // com.lolaspeak.lolaspeak.modules.grammarspeaking.activity.GrammarSpeakingActivityInput
    public void displayTaskResult(String recognizedText, boolean isCorrect) {
        Intrinsics.checkNotNullParameter(recognizedText, "recognizedText");
        ActivityGrammarSpeakingBinding activityGrammarSpeakingBinding = this.binding;
        if (activityGrammarSpeakingBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityGrammarSpeakingBinding = null;
        }
        LinearLayout answerContainer = activityGrammarSpeakingBinding.answerContainer;
        Intrinsics.checkNotNullExpressionValue(answerContainer, "answerContainer");
        answerContainer.setVisibility(0);
        TextView grammarButton = activityGrammarSpeakingBinding.grammarButton;
        Intrinsics.checkNotNullExpressionValue(grammarButton, "grammarButton");
        grammarButton.setVisibility(isCorrect ? 8 : 0);
        activityGrammarSpeakingBinding.answerTextView.setText(recognizedText);
        if (isCorrect) {
            activityGrammarSpeakingBinding.answerTextView.setBackground(this.correctAnswerBackground);
            TextView answerTextView = activityGrammarSpeakingBinding.answerTextView;
            Intrinsics.checkNotNullExpressionValue(answerTextView, "answerTextView");
            TextView textView = answerTextView;
            textView.setPadding(textView.getPaddingLeft(), textView.getPaddingTop(), textView.getPaddingRight(), UIHelper.dip2px(this, 20.0f));
            return;
        }
        activityGrammarSpeakingBinding.answerTextView.setBackground(this.incorrectAnswerBackground);
        TextView answerTextView2 = activityGrammarSpeakingBinding.answerTextView;
        Intrinsics.checkNotNullExpressionValue(answerTextView2, "answerTextView");
        TextView textView2 = answerTextView2;
        textView2.setPadding(textView2.getPaddingLeft(), textView2.getPaddingTop(), textView2.getPaddingRight(), UIHelper.dip2px(this, 40.0f));
    }

    @Override // com.lolaspeak.lolaspeak.modules.grammarspeaking.activity.GrammarSpeakingActivityInput
    public void displayFinishView() {
        ActivityGrammarSpeakingBinding activityGrammarSpeakingBinding = this.binding;
        if (activityGrammarSpeakingBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityGrammarSpeakingBinding = null;
        }
        activityGrammarSpeakingBinding.startOverButton.setVisibility(8);
        activityGrammarSpeakingBinding.continueButton.setText(R.string.screen_practice_modal_exit_button_close);
        activityGrammarSpeakingBinding.continueButton.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.grammarspeaking.activity.GrammarSpeakingActivity$$ExternalSyntheticLambda26
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                GrammarSpeakingActivity.displayFinishView$lambda$0$0(GrammarSpeakingActivity.this, view);
            }
        });
        MaterialCardView userInputControlsView = activityGrammarSpeakingBinding.userInputControlsView;
        Intrinsics.checkNotNullExpressionValue(userInputControlsView, "userInputControlsView");
        updateBottomPanelViewVisibility(userInputControlsView, false);
        MaterialCardView continueView = activityGrammarSpeakingBinding.continueView;
        Intrinsics.checkNotNullExpressionValue(continueView, "continueView");
        updateBottomPanelViewVisibility(continueView, true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void displayFinishView$lambda$0$0(GrammarSpeakingActivity grammarSpeakingActivity, View view) {
        Intrinsics.checkNotNull(view);
        ViewExtKt.performHapticFeedback(view);
        GrammarSpeakingInteractorInput grammarSpeakingInteractorInput = grammarSpeakingActivity.interactor;
        if (grammarSpeakingInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            grammarSpeakingInteractorInput = null;
        }
        grammarSpeakingInteractorInput.requireRewardScreen();
    }

    @Override // com.lolaspeak.lolaspeak.modules.grammarspeaking.activity.GrammarSpeakingActivityInput
    public void displayRewardScreen(int quality, boolean nextPracticeAvailable) {
        GrammarSpeakingRouterInput grammarSpeakingRouterInput = this.router;
        if (grammarSpeakingRouterInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("router");
            grammarSpeakingRouterInput = null;
        }
        grammarSpeakingRouterInput.openRewardScreen(this.grammarRewardResultLauncher, quality, nextPracticeAvailable);
    }

    @Override // com.lolaspeak.lolaspeak.modules.grammarspeaking.activity.GrammarSpeakingActivityInput
    public void displayChatComponentWaiting() {
        ActivityGrammarSpeakingBinding activityGrammarSpeakingBinding = this.binding;
        if (activityGrammarSpeakingBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityGrammarSpeakingBinding = null;
        }
        activityGrammarSpeakingBinding.chatAnswerComponent.showWaitingState();
    }

    @Override // com.lolaspeak.lolaspeak.modules.grammarspeaking.activity.GrammarSpeakingActivityInput
    public void displayChatComponentReset() {
        ActivityGrammarSpeakingBinding activityGrammarSpeakingBinding = this.binding;
        if (activityGrammarSpeakingBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityGrammarSpeakingBinding = null;
        }
        activityGrammarSpeakingBinding.chatAnswerComponent.resetInitialState();
    }

    @Override // com.lolaspeak.lolaspeak.modules.grammarspeaking.activity.GrammarSpeakingActivityInput
    public void displayGrammar(String sentence, String targetSentence, String grammarTask, String assignmentText) {
        Intrinsics.checkNotNullParameter(sentence, "sentence");
        Intrinsics.checkNotNullParameter(targetSentence, "targetSentence");
        Intrinsics.checkNotNullParameter(grammarTask, "grammarTask");
        Intrinsics.checkNotNullParameter(assignmentText, "assignmentText");
        GrammarSpeakingRouterInput grammarSpeakingRouterInput = this.router;
        if (grammarSpeakingRouterInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("router");
            grammarSpeakingRouterInput = null;
        }
        grammarSpeakingRouterInput.openGrammar(sentence, targetSentence, grammarTask, assignmentText);
    }

    @Override // com.lolaspeak.lolaspeak.modules.grammarspeaking.activity.GrammarSpeakingActivityInput
    public void displayIssueReportModal(int grammarSpeakingId) {
        GrammarSpeakingRouterInput grammarSpeakingRouterInput = this.router;
        if (grammarSpeakingRouterInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("router");
            grammarSpeakingRouterInput = null;
        }
        grammarSpeakingRouterInput.openIssueReportModal(grammarSpeakingId);
    }

    @Override // com.lolaspeak.lolaspeak.modules.grammarspeaking.activity.GrammarSpeakingActivityInput
    public void displayTheoryButtonState(boolean visible) {
        ActivityGrammarSpeakingBinding activityGrammarSpeakingBinding = this.binding;
        if (activityGrammarSpeakingBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityGrammarSpeakingBinding = null;
        }
        TextView theoryButton = activityGrammarSpeakingBinding.theoryButton;
        Intrinsics.checkNotNullExpressionValue(theoryButton, "theoryButton");
        theoryButton.setVisibility(visible ? 0 : 8);
    }

    @Override // com.lolaspeak.lolaspeak.modules.grammarspeaking.activity.GrammarSpeakingActivityInput
    public void displayTheory(int theoryId, boolean isAiContent) {
        GrammarSpeakingRouterInput grammarSpeakingRouterInput = this.router;
        if (grammarSpeakingRouterInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("router");
            grammarSpeakingRouterInput = null;
        }
        grammarSpeakingRouterInput.openTheory(theoryId, isAiContent);
    }

    @Override // com.lolaspeak.lolaspeak.modules.grammarspeaking.activity.GrammarSpeakingActivityInput
    public void displayActivityResult(GrammarNextPractice nextPractice) {
        Intrinsics.checkNotNullParameter(nextPractice, "nextPractice");
        Intent intent = new Intent();
        intent.putExtra("NEXT_PRACTICE_EXTRA", nextPractice);
        setResult(-1, intent);
    }

    @Override // com.lolaspeak.lolaspeak.modules.grammarspeaking.activity.GrammarSpeakingActivityInput
    public void displayCongratulation() {
        if (this.congratulateSound == null) {
            this.congratulateSound = MediaPlayer.create(this, R.raw.fire_sound);
        }
        final ActivityGrammarSpeakingBinding activityGrammarSpeakingBinding = this.binding;
        if (activityGrammarSpeakingBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityGrammarSpeakingBinding = null;
        }
        Drawable drawable = activityGrammarSpeakingBinding.fire.getDrawable();
        if (drawable instanceof GifDrawable) {
            GifDrawable gifDrawable = (GifDrawable) drawable;
            gifDrawable.stop();
            gifDrawable.startFromFirstFrame();
        }
        MediaPlayer mediaPlayer = this.congratulateSound;
        Intrinsics.checkNotNull(mediaPlayer);
        mediaPlayer.start();
        ImageView fire = activityGrammarSpeakingBinding.fire;
        Intrinsics.checkNotNullExpressionValue(fire, "fire");
        ViewExtKt.performHapticFeedback(fire);
        activityGrammarSpeakingBinding.fire.post(new Runnable() { // from class: com.lolaspeak.lolaspeak.modules.grammarspeaking.activity.GrammarSpeakingActivity$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                GrammarSpeakingActivity.displayCongratulation$lambda$0$0(ActivityGrammarSpeakingBinding.this);
            }
        });
        MediaPlayer mediaPlayer2 = this.congratulateSound;
        Intrinsics.checkNotNull(mediaPlayer2);
        mediaPlayer2.setOnCompletionListener(new MediaPlayer.OnCompletionListener() { // from class: com.lolaspeak.lolaspeak.modules.grammarspeaking.activity.GrammarSpeakingActivity$$ExternalSyntheticLambda11
            @Override // android.media.MediaPlayer.OnCompletionListener
            public final void onCompletion(MediaPlayer mediaPlayer3) {
                GrammarSpeakingActivity.displayCongratulation$lambda$0$1(ActivityGrammarSpeakingBinding.this, mediaPlayer3);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void displayCongratulation$lambda$0$0(ActivityGrammarSpeakingBinding activityGrammarSpeakingBinding) {
        activityGrammarSpeakingBinding.fire.setVisibility(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void displayCongratulation$lambda$0$1(ActivityGrammarSpeakingBinding activityGrammarSpeakingBinding, MediaPlayer mediaPlayer) {
        activityGrammarSpeakingBinding.fire.setVisibility(8);
    }

    private final void updateBottomPanelViewVisibility(View view, boolean visible) {
        ActivityGrammarSpeakingBinding activityGrammarSpeakingBinding = this.binding;
        if (activityGrammarSpeakingBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityGrammarSpeakingBinding = null;
        }
        ViewParent parent = activityGrammarSpeakingBinding.bottomPanelView.getParent();
        Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type android.view.ViewGroup");
        TransitionManager.beginDelayedTransition((ViewGroup) parent, new ChangeBounds());
        if (visible) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams == null) {
                throw new NullPointerException("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
            }
            ConstraintLayout.LayoutParams layoutParams2 = (ConstraintLayout.LayoutParams) layoutParams;
            ConstraintLayout.LayoutParams layoutParams3 = layoutParams2;
            layoutParams3.topToBottom = -1;
            layoutParams3.bottomToBottom = 0;
            view.setLayoutParams(layoutParams2);
            return;
        }
        ViewGroup.LayoutParams layoutParams4 = view.getLayoutParams();
        if (layoutParams4 == null) {
            throw new NullPointerException("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        }
        ConstraintLayout.LayoutParams layoutParams5 = (ConstraintLayout.LayoutParams) layoutParams4;
        ConstraintLayout.LayoutParams layoutParams6 = layoutParams5;
        layoutParams6.topToBottom = 0;
        layoutParams6.bottomToBottom = -1;
        view.setLayoutParams(layoutParams5);
    }

    private final void checkPermission(final Function1<? super Boolean, Unit> result) {
        try {
            PermissionX.init(this).permissions("android.permission.RECORD_AUDIO").onExplainRequestReason(new ExplainReasonCallback() { // from class: com.lolaspeak.lolaspeak.modules.grammarspeaking.activity.GrammarSpeakingActivity$$ExternalSyntheticLambda22
                @Override // com.permissionx.guolindev.callback.ExplainReasonCallback
                public final void onExplainReason(ExplainScope explainScope, List list) {
                    GrammarSpeakingActivity.checkPermission$lambda$0(GrammarSpeakingActivity.this, explainScope, list);
                }
            }).onForwardToSettings(new ForwardToSettingsCallback() { // from class: com.lolaspeak.lolaspeak.modules.grammarspeaking.activity.GrammarSpeakingActivity$$ExternalSyntheticLambda23
                @Override // com.permissionx.guolindev.callback.ForwardToSettingsCallback
                public final void onForwardToSettings(ForwardScope forwardScope, List list) {
                    GrammarSpeakingActivity.checkPermission$lambda$1(GrammarSpeakingActivity.this, forwardScope, list);
                }
            }).request(new RequestCallback() { // from class: com.lolaspeak.lolaspeak.modules.grammarspeaking.activity.GrammarSpeakingActivity$$ExternalSyntheticLambda24
                @Override // com.permissionx.guolindev.callback.RequestCallback
                public final void onResult(boolean z, List list, List list2) {
                    GrammarSpeakingActivity.checkPermission$lambda$2(Function1.this, z, list, list2);
                }
            });
        } catch (Exception unused) {
            result.invoke(false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void checkPermission$lambda$0(GrammarSpeakingActivity grammarSpeakingActivity, ExplainScope scope, List deniedList) {
        Intrinsics.checkNotNullParameter(scope, "scope");
        Intrinsics.checkNotNullParameter(deniedList, "deniedList");
        String string = grammarSpeakingActivity.getString(R.string.screen_chats_enable_permissions);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        String string2 = grammarSpeakingActivity.getString(R.string.common_ok);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        scope.showRequestReasonDialog(deniedList, string, string2, grammarSpeakingActivity.getString(R.string.common_cancel));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void checkPermission$lambda$1(GrammarSpeakingActivity grammarSpeakingActivity, ForwardScope scope, List deniedList) {
        Intrinsics.checkNotNullParameter(scope, "scope");
        Intrinsics.checkNotNullParameter(deniedList, "deniedList");
        String string = grammarSpeakingActivity.getString(R.string.screen_chats_enable_permissions_in_settings);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        String string2 = grammarSpeakingActivity.getString(R.string.common_settings);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        scope.showForwardToSettingsDialog(deniedList, string, string2, grammarSpeakingActivity.getString(R.string.common_cancel));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void checkPermission$lambda$2(Function1 function1, boolean z, List list, List list2) {
        Intrinsics.checkNotNullParameter(list, "<unused var>");
        Intrinsics.checkNotNullParameter(list2, "<unused var>");
        function1.invoke(Boolean.valueOf(z));
    }
}
