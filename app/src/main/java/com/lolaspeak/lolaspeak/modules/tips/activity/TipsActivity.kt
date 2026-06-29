package com.lolaspeak.lolaspeak.modules.tips.activity;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.content.DialogInterface;
import android.content.Intent;
import android.media.MediaPlayer;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.speech.tts.TextToSpeech;
import android.text.Spannable;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.CompoundButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.activity.result.ActivityResult;
import androidx.activity.result.ActivityResultCallback;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AlertDialog;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsControllerCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.media3.common.C;
import androidx.media3.common.MediaItem;
import androidx.media3.common.Player;
import androidx.media3.common.VideoSize;
import androidx.media3.exoplayer.ExoPlayer;
import com.bumptech.glide.Glide;
import com.lolaspeak.lolaspeak.R;
import com.lolaspeak.lolaspeak.components.LocalizedActivity;
import com.lolaspeak.lolaspeak.components.ModalTextTooltip;
import com.lolaspeak.lolaspeak.databinding.ActivityTipsBinding;
import com.lolaspeak.lolaspeak.databinding.MenuEpisodeSettingBinding;
import com.lolaspeak.lolaspeak.extensions.ContextExtKt;
import com.lolaspeak.lolaspeak.extensions.ResourcesExtKt;
import com.lolaspeak.lolaspeak.extensions.ViewExtKt;
import com.lolaspeak.lolaspeak.modules.favoritesadd.model.FavoritesWordsAddedSource;
import com.lolaspeak.lolaspeak.modules.feedback.fragment.FeedbackFragment;
import com.lolaspeak.lolaspeak.modules.feedback.model.IssueReportSource;
import com.lolaspeak.lolaspeak.modules.tips.TipsConfigurator;
import com.lolaspeak.lolaspeak.modules.tips.interactor.TipsInteractorInput;
import com.lolaspeak.lolaspeak.modules.tips.model.TipsPlaybackSpeed;
import com.lolaspeak.lolaspeak.modules.tips.router.TipsRouterInput;
import com.lolaspeak.lolaspeak.modules.words.model.WordsCollectionKind;
import com.lolaspeak.lolaspeak.networking.DownloadImageTask;
import com.lolaspeak.lolaspeak.networking.model.episodetips.TipsNextVideo;
import com.lolaspeak.lolaspeak.utils.ExoPlayerFactory;
import com.permissionx.guolindev.PermissionX;
import com.permissionx.guolindev.callback.ExplainReasonCallback;
import com.permissionx.guolindev.callback.ForwardToSettingsCallback;
import com.permissionx.guolindev.callback.RequestCallback;
import com.permissionx.guolindev.request.ExplainScope;
import com.permissionx.guolindev.request.ForwardScope;
import com.skydoves.balloon.BalloonAlign;
import java.io.Serializable;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: TipsActivity.kt */
@Metadata(d1 = {"\u0000Â\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u001a\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 \u0083\u00012\u00020\u00012\u00020\u00022\u00020\u0003:\u0002\u0083\u0001B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0012\u0010&\u001a\u00020'2\b\u0010(\u001a\u0004\u0018\u00010)H\u0014J\u0016\u0010*\u001a\u00020'2\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bJ\b\u0010+\u001a\u00020'H\u0003J\b\u0010,\u001a\u00020'H\u0002J\u0010\u0010-\u001a\u00020'2\u0006\u0010.\u001a\u00020/H\u0016J\u0010\u00100\u001a\u00020'2\u0006\u00101\u001a\u00020\u001bH\u0016J\u0018\u00102\u001a\u00020'2\u0006\u00103\u001a\u00020/2\u0006\u00104\u001a\u00020/H\u0016J\u0010\u00105\u001a\u00020'2\u0006\u00106\u001a\u00020\u001bH\u0016J\u0010\u00107\u001a\u00020'2\u0006\u00108\u001a\u00020\u0019H\u0016J\b\u00109\u001a\u00020'H\u0016J\b\u0010:\u001a\u00020'H\u0016J\b\u0010;\u001a\u00020'H\u0016J\u0010\u0010<\u001a\u00020'2\u0006\u0010=\u001a\u00020/H\u0016J\u0010\u0010>\u001a\u00020'2\u0006\u0010=\u001a\u00020/H\u0016J\u0010\u0010?\u001a\u00020'2\u0006\u0010@\u001a\u00020\u001bH\u0016J\u0010\u0010A\u001a\u00020'2\u0006\u0010=\u001a\u00020/H\u0016J\u0010\u0010B\u001a\u00020'2\u0006\u0010@\u001a\u00020\u001bH\u0016J\u0010\u0010C\u001a\u00020'2\u0006\u0010=\u001a\u00020/H\u0016J \u0010D\u001a\u00020'2\u0006\u0010E\u001a\u00020/2\u0006\u0010F\u001a\u00020/2\u0006\u0010G\u001a\u00020/H\u0016J\u0010\u0010H\u001a\u00020'2\u0006\u00108\u001a\u00020\u0019H\u0016J\u0010\u0010I\u001a\u00020'2\u0006\u00104\u001a\u00020JH\u0016J\u0010\u0010K\u001a\u00020'2\u0006\u0010L\u001a\u00020\u0019H\u0016J\u0010\u0010M\u001a\u00020'2\u0006\u0010N\u001a\u00020OH\u0016J\u0010\u0010P\u001a\u00020'2\u0006\u0010Q\u001a\u00020/H\u0016J\u0010\u0010R\u001a\u00020'2\u0006\u0010S\u001a\u00020TH\u0016J \u0010U\u001a\u00020'2\u0006\u0010V\u001a\u00020\u00192\u0006\u0010W\u001a\u00020\u00192\u0006\u0010X\u001a\u00020\u0019H\u0016J\b\u0010Y\u001a\u00020'H\u0016J\u0010\u0010\u001d\u001a\u00020'2\u0006\u0010Z\u001a\u00020\u001bH\u0016J\u0010\u0010[\u001a\u00020'2\u0006\u0010\\\u001a\u00020\u0019H\u0016J\u0018\u0010]\u001a\u00020'2\u0006\u0010^\u001a\u00020/2\u0006\u0010_\u001a\u00020`H\u0016J\b\u0010a\u001a\u00020'H\u0016J\u0010\u0010b\u001a\u00020'2\u0006\u0010c\u001a\u00020\u0019H\u0016J\u0010\u0010d\u001a\u00020'2\u0006\u0010c\u001a\u00020\u0019H\u0016J\u0010\u0010e\u001a\u00020'2\u0006\u0010.\u001a\u00020/H\u0016J\b\u0010f\u001a\u00020'H\u0016J\b\u0010g\u001a\u00020'H\u0016J\u0010\u0010h\u001a\u00020'2\u0006\u0010i\u001a\u00020jH\u0016J\b\u0010k\u001a\u00020'H\u0016J\b\u0010l\u001a\u00020'H\u0016JH\u0010m\u001a\u00020'2\u0006\u0010n\u001a\u00020/2\u0006\u0010o\u001a\u00020\u001b2\u0006\u0010p\u001a\u00020\u001b2\u0006\u0010q\u001a\u00020r2\u0006\u0010^\u001a\u00020/2\u0006\u0010s\u001a\u00020/2\u0006\u0010t\u001a\u00020u2\u0006\u0010v\u001a\u00020/H\u0016J\b\u0010w\u001a\u00020'H\u0016J\b\u0010x\u001a\u00020'H\u0016J$\u0010y\u001a\u00020'2\u0006\u0010z\u001a\u00020\u001b2\u0012\u0010{\u001a\u000e\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020'0|H\u0002J\u0010\u0010}\u001a\u00020'2\u0006\u0010~\u001a\u00020\u0019H\u0016J\b\u0010\u007f\u001a\u00020'H\u0014J\t\u0010\u0080\u0001\u001a\u00020'H\u0014J\t\u0010\u0081\u0001\u001a\u00020'H\u0014J\t\u0010\u0082\u0001\u001a\u00020'H\u0016R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0019X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u001bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u0019X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001d\u001a\u0004\u0018\u00010\u001eX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u001f\u001a\u00020\u0019X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020\u0019X\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010!\u001a\u0010\u0012\f\u0012\n $*\u0004\u0018\u00010#0#0\"X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010%\u001a\u0010\u0012\f\u0012\n $*\u0004\u0018\u00010#0#0\"X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0084\u0001"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/tips/activity/TipsActivity;", "Lcom/lolaspeak/lolaspeak/components/LocalizedActivity;", "Lcom/lolaspeak/lolaspeak/modules/tips/activity/TipsActivityInput;", "Lcom/lolaspeak/lolaspeak/modules/feedback/fragment/FeedbackFragment$DismissListener;", "<init>", "()V", "lastTouchMillis", "", "interactor", "Lcom/lolaspeak/lolaspeak/modules/tips/interactor/TipsInteractorInput;", "router", "Lcom/lolaspeak/lolaspeak/modules/tips/router/TipsRouterInput;", "binding", "Lcom/lolaspeak/lolaspeak/databinding/ActivityTipsBinding;", "settingAlertDialog", "Landroidx/appcompat/app/AlertDialog;", "player", "Landroidx/media3/exoplayer/ExoPlayer;", "progressUpdateHandler", "Landroid/os/Handler;", "congratulateSound", "Landroid/media/MediaPlayer;", "nextVideButtonAnimator", "Landroid/animation/ObjectAnimator;", "speakAnimate", "", "subtitleText", "", "seekByTouchingScreenSides", "textToSpeech", "Landroid/speech/tts/TextToSpeech;", "favoritesOpen", "favoritesJustClosed", "wordsCollectionSelectorLauncher", "Landroidx/activity/result/ActivityResultLauncher;", "Landroid/content/Intent;", "kotlin.jvm.PlatformType", "favoritesResultLauncher", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "configure", "configureView", "getCurrentPlayerPosition", "displayTipsCount", "count", "", "displayVideo", "src", "displayProgress", "idx", "progress", "displayTitle", "title", "setSeekByTouchingScreenSides", "enabled", "play", "pause", "closeModule", "displayMicButtonState", "visibility", "displayRecognitionProgressState", "displaySubtitleText", "text", "displaySubtitleState", "displayTranslationText", "displayTranslationState", "displaySubtitleStyles", "color", "background", "favoritesButtonRes", "displayFavoritesButtonState", "displayRecognitionProgress", "", "displayRecognitionAnimation", "isHear", "displayRecognitionPhrases", "spannable", "Landroid/text/Spannable;", "seekVideoTo", "millis", "displayRateState", "playbackSpeed", "Lcom/lolaspeak/lolaspeak/modules/tips/model/TipsPlaybackSpeed;", "displaySettingsMenu", "subtitles", "translations", "translationIsNeeded", "congratulate", "word", "setTextToSpeechEnabled", "value", "displayIssueReportModal", "tipId", "contentType", "Lcom/lolaspeak/lolaspeak/modules/feedback/model/IssueReportSource;", "displayPermissionsRequest", "displaySettingsButton", "visible", "displayFavoritesButton", "setFinishedTipsCountResult", "showNextVideoModal", "hideNextVideoModal", "bindNextVideoModalData", "nextVideo", "Lcom/lolaspeak/lolaspeak/networking/model/episodetips/TipsNextVideo;", "startNextVideoTimer", "stopNextVideoTimer", "displayFavoritesScreen", "phraseId", "phraseText", "phraseTranslation", "wordsAddedSource", "Lcom/lolaspeak/lolaspeak/modules/favoritesadd/model/FavoritesWordsAddedSource;", "episodeId", "wordsCollectionKind", "Lcom/lolaspeak/lolaspeak/modules/words/model/WordsCollectionKind;", "wordsUserPackId", "displaySlowDownTooltip", "displayWordsCollectionSelector", "checkPermission", "permission", "result", "Lkotlin/Function1;", "displayLoaderState", "showLoader", "onPause", "onResume", "onDestroy", "onFeedbackDialogDismissed", "Companion", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class TipsActivity extends LocalizedActivity implements TipsActivityInput, FeedbackFragment.DismissListener {
    public static final String ACTIVITY_SOURCE_EXTRA = "ACTIVITY_SOURCE_EXTRA";
    public static final String EPISODE_ID_EXTRA = "EPISODE_ID_EXTRA";
    public static final String FINISHED_TIPS_COUNT_EXTRA = "FINISHED_TIPS_COUNT_EXTRA";
    private static final long POLL_INTERVAL_MS = 40;
    public static final String SHOW_FAVORITES_EXTRA = "SHOW_FAVORITES_EXTRA";
    public static final String SHOW_SETTINGS_EXTRA = "SHOW_SETTINGS_EXTRA";
    public static final String TAG = "TipsActivity";
    public static final String TIPS_DATA_EXTRA = "TIPS_DATA_EXTRA";
    public static final String TIPS_SOURCE_EXTRA = "TIPS_SOURCE_EXTRA";
    public static final String TIP_ID_EXTRA = "TIP_ID_EXTRA";
    private static final int TOUCH_DELAY = 500;
    public static final String UNIT_ID_EXTRA = "UNIT_ID_EXTRA";
    private ActivityTipsBinding binding;
    private MediaPlayer congratulateSound;
    private boolean favoritesJustClosed;
    private boolean favoritesOpen;
    private final ActivityResultLauncher<Intent> favoritesResultLauncher;
    private TipsInteractorInput interactor;
    private long lastTouchMillis;
    private ObjectAnimator nextVideButtonAnimator;
    private ExoPlayer player;
    private TipsRouterInput router;
    private boolean seekByTouchingScreenSides;
    private AlertDialog settingAlertDialog;
    private boolean speakAnimate;
    private TextToSpeech textToSpeech;
    private final ActivityResultLauncher<Intent> wordsCollectionSelectorLauncher;
    private Handler progressUpdateHandler = new Handler(Looper.getMainLooper());
    private String subtitleText = "";

    public TipsActivity() {
        ActivityResultLauncher<Intent> registerForActivityResult = registerForActivityResult(new ActivityResultContracts.StartActivityForResult(), new ActivityResultCallback() { // from class: com.lolaspeak.lolaspeak.modules.tips.activity.TipsActivity$$ExternalSyntheticLambda2
            @Override // androidx.activity.result.ActivityResultCallback
            public final void onActivityResult(Object obj) {
                TipsActivity.wordsCollectionSelectorLauncher$lambda$0(TipsActivity.this, (ActivityResult) obj);
            }
        });
        Intrinsics.checkNotNullExpressionValue(registerForActivityResult, "registerForActivityResult(...)");
        this.wordsCollectionSelectorLauncher = registerForActivityResult;
        ActivityResultLauncher<Intent> registerForActivityResult2 = registerForActivityResult(new ActivityResultContracts.StartActivityForResult(), new ActivityResultCallback() { // from class: com.lolaspeak.lolaspeak.modules.tips.activity.TipsActivity$$ExternalSyntheticLambda3
            @Override // androidx.activity.result.ActivityResultCallback
            public final void onActivityResult(Object obj) {
                TipsActivity.favoritesResultLauncher$lambda$0(TipsActivity.this, (ActivityResult) obj);
            }
        });
        Intrinsics.checkNotNullExpressionValue(registerForActivityResult2, "registerForActivityResult(...)");
        this.favoritesResultLauncher = registerForActivityResult2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void wordsCollectionSelectorLauncher$lambda$0(TipsActivity tipsActivity, ActivityResult activityResult) {
        if (activityResult.getResultCode() == -1 && activityResult.getData() != null) {
            Intent data = activityResult.getData();
            Intrinsics.checkNotNull(data);
            int intExtra = data.getIntExtra("WORDS_USER_PACK_ID_EXTRA", 0);
            Intent data2 = activityResult.getData();
            Intrinsics.checkNotNull(data2);
            Serializable serializableExtra = data2.getSerializableExtra("WORDS_COLLECTION_KIND_EXTRA");
            TipsInteractorInput tipsInteractorInput = null;
            WordsCollectionKind wordsCollectionKind = serializableExtra instanceof WordsCollectionKind ? (WordsCollectionKind) serializableExtra : null;
            if (wordsCollectionKind != null) {
                TipsInteractorInput tipsInteractorInput2 = tipsActivity.interactor;
                if (tipsInteractorInput2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("interactor");
                } else {
                    tipsInteractorInput = tipsInteractorInput2;
                }
                tipsInteractorInput.requestAddToFavorites(wordsCollectionKind, intExtra);
                return;
            }
            return;
        }
        tipsActivity.favoritesJustClosed = true;
        tipsActivity.favoritesOpen = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void favoritesResultLauncher$lambda$0(TipsActivity tipsActivity, ActivityResult activityResult) {
        tipsActivity.favoritesJustClosed = true;
        tipsActivity.favoritesOpen = false;
    }

    @Override // com.lolaspeak.lolaspeak.components.LocalizedActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ActivityTipsBinding inflate = ActivityTipsBinding.inflate(getLayoutInflater());
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        this.binding = inflate;
        TipsInteractorInput tipsInteractorInput = null;
        if (inflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            inflate = null;
        }
        setContentView(inflate.getRoot());
        TipsConfigurator.INSTANCE.configure(this);
        configureView();
        TipsInteractorInput tipsInteractorInput2 = this.interactor;
        if (tipsInteractorInput2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
        } else {
            tipsInteractorInput = tipsInteractorInput2;
        }
        tipsInteractorInput.initialize();
    }

    public final void configure(TipsInteractorInput interactor, TipsRouterInput router) {
        Intrinsics.checkNotNullParameter(interactor, "interactor");
        Intrinsics.checkNotNullParameter(router, "router");
        this.interactor = interactor;
        this.router = router;
    }

    private final void configureView() {
        TipsActivity tipsActivity = this;
        this.textToSpeech = new TextToSpeech(tipsActivity, new TextToSpeech.OnInitListener() { // from class: com.lolaspeak.lolaspeak.modules.tips.activity.TipsActivity$$ExternalSyntheticLambda4
            @Override // android.speech.tts.TextToSpeech.OnInitListener
            public final void onInit(int i) {
                TipsActivity.configureView$lambda$0(TipsActivity.this, i);
            }
        });
        final ActivityTipsBinding activityTipsBinding = this.binding;
        if (activityTipsBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityTipsBinding = null;
        }
        activityTipsBinding.favoritesButton.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.tips.activity.TipsActivity$$ExternalSyntheticLambda7
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                TipsActivity.configureView$lambda$1$0(TipsActivity.this, view);
            }
        });
        activityTipsBinding.subtitle.setWordClickListener(new Function2() { // from class: com.lolaspeak.lolaspeak.modules.tips.activity.TipsActivity$$ExternalSyntheticLambda8
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                Unit configureView$lambda$1$1;
                configureView$lambda$1$1 = TipsActivity.configureView$lambda$1$1(TipsActivity.this, (String) obj, ((Integer) obj2).intValue());
                return configureView$lambda$1$1;
            }
        });
        Glide.with((FragmentActivity) this).asGif().load(Integer.valueOf(R.drawable.fire_animation)).into(activityTipsBinding.fire);
        activityTipsBinding.speedButton.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.tips.activity.TipsActivity$$ExternalSyntheticLambda9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                TipsActivity.configureView$lambda$1$2(TipsActivity.this, view);
            }
        });
        activityTipsBinding.closeButton.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.tips.activity.TipsActivity$$ExternalSyntheticLambda10
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                TipsActivity.configureView$lambda$1$3(TipsActivity.this, view);
            }
        });
        activityTipsBinding.settingButton.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.tips.activity.TipsActivity$$ExternalSyntheticLambda12
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                TipsActivity.configureView$lambda$1$4(TipsActivity.this, view);
            }
        });
        activityTipsBinding.mic.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.tips.activity.TipsActivity$$ExternalSyntheticLambda13
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                TipsActivity.configureView$lambda$1$5(TipsActivity.this, view);
            }
        });
        activityTipsBinding.rewindBack.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.tips.activity.TipsActivity$$ExternalSyntheticLambda14
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                TipsActivity.configureView$lambda$1$6(TipsActivity.this, view);
            }
        });
        activityTipsBinding.rewindForward.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.tips.activity.TipsActivity$$ExternalSyntheticLambda15
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                TipsActivity.configureView$lambda$1$7(TipsActivity.this, view);
            }
        });
        activityTipsBinding.videoSurfaceView.setOnTouchListener(new View.OnTouchListener() { // from class: com.lolaspeak.lolaspeak.modules.tips.activity.TipsActivity$$ExternalSyntheticLambda16
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                boolean configureView$lambda$1$8;
                configureView$lambda$1$8 = TipsActivity.configureView$lambda$1$8(ActivityTipsBinding.this, this, view, motionEvent);
                return configureView$lambda$1$8;
            }
        });
        ExoPlayer create = ExoPlayerFactory.INSTANCE.create(tipsActivity);
        this.player = create;
        Intrinsics.checkNotNull(create);
        create.setVideoSurfaceView(activityTipsBinding.videoSurfaceView);
        ExoPlayer exoPlayer = this.player;
        Intrinsics.checkNotNull(exoPlayer);
        exoPlayer.addListener(new Player.Listener() { // from class: com.lolaspeak.lolaspeak.modules.tips.activity.TipsActivity$configureView$2$10
            @Override // androidx.media3.common.Player.Listener
            public void onIsPlayingChanged(boolean isPlaying) {
                Handler handler;
                if (isPlaying) {
                    TipsActivity.this.getCurrentPlayerPosition();
                } else {
                    handler = TipsActivity.this.progressUpdateHandler;
                    handler.removeCallbacksAndMessages(null);
                }
            }

            @Override // androidx.media3.common.Player.Listener
            public void onPlaybackStateChanged(int playbackState) {
                TipsInteractorInput tipsInteractorInput;
                TipsInteractorInput tipsInteractorInput2;
                TipsInteractorInput tipsInteractorInput3 = null;
                if (playbackState != 3) {
                    if (playbackState != 4) {
                        return;
                    }
                    tipsInteractorInput2 = TipsActivity.this.interactor;
                    if (tipsInteractorInput2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("interactor");
                    } else {
                        tipsInteractorInput3 = tipsInteractorInput2;
                    }
                    tipsInteractorInput3.requestNextVideo();
                    return;
                }
                activityTipsBinding.videoSurfaceView.setAlpha(1.0f);
                activityTipsBinding.loader.setVisibility(8);
                activityTipsBinding.loader.setBackground(null);
                tipsInteractorInput = TipsActivity.this.interactor;
                if (tipsInteractorInput == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("interactor");
                } else {
                    tipsInteractorInput3 = tipsInteractorInput;
                }
                tipsInteractorInput3.requestPlay();
            }

            @Override // androidx.media3.common.Player.Listener
            public void onVideoSizeChanged(VideoSize videoSize) {
                Intrinsics.checkNotNullParameter(videoSize, "videoSize");
                super.onVideoSizeChanged(videoSize);
                float width = ((videoSize.width * videoSize.pixelWidthHeightRatio) / videoSize.height) / (activityTipsBinding.videoSurfaceView.getWidth() / activityTipsBinding.videoSurfaceView.getHeight());
                try {
                    if (width >= 1.0f) {
                        activityTipsBinding.videoSurfaceView.setScaleX(width);
                    } else {
                        activityTipsBinding.videoSurfaceView.setScaleY(1.0f / width);
                    }
                } catch (Exception unused) {
                }
            }
        });
        activityTipsBinding.micAnimation.setAnimation("DancingDots.json");
        activityTipsBinding.micAnimation.setRepeatMode(1);
        activityTipsBinding.micAnimation.setRepeatCount(-1);
        activityTipsBinding.micAnimation.addAnimatorListener(new Animator.AnimatorListener() { // from class: com.lolaspeak.lolaspeak.modules.tips.activity.TipsActivity$configureView$2$11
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
                Intrinsics.checkNotNullParameter(animator, "animator");
                z = TipsActivity.this.speakAnimate;
                if (z) {
                    activityTipsBinding.micAnimation.setAnimation("Amplitude.json");
                } else {
                    activityTipsBinding.micAnimation.setAnimation("DancingDots.json");
                }
                activityTipsBinding.micAnimation.playAnimation();
            }
        });
        activityTipsBinding.micAnimation.playAnimation();
        activityTipsBinding.nextVideoContainer.playAgainButton.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.tips.activity.TipsActivity$$ExternalSyntheticLambda5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                TipsActivity.configureView$lambda$1$9(TipsActivity.this, view);
            }
        });
        activityTipsBinding.nextVideoContainer.nextVideoPlayButton.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.tips.activity.TipsActivity$$ExternalSyntheticLambda6
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                TipsActivity.configureView$lambda$1$10(TipsActivity.this, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void configureView$lambda$0(TipsActivity tipsActivity, int i) {
        TextToSpeech textToSpeech;
        if (i == -1 || (textToSpeech = tipsActivity.textToSpeech) == null) {
            return;
        }
        textToSpeech.setLanguage(Locale.US);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void configureView$lambda$1$0(TipsActivity tipsActivity, View view) {
        TipsInteractorInput tipsInteractorInput = tipsActivity.interactor;
        if (tipsInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            tipsInteractorInput = null;
        }
        tipsInteractorInput.requestWordsCollectionSelector();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit configureView$lambda$1$1(TipsActivity tipsActivity, String word, int i) {
        Intrinsics.checkNotNullParameter(word, "word");
        TipsInteractorInput tipsInteractorInput = tipsActivity.interactor;
        if (tipsInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            tipsInteractorInput = null;
        }
        tipsInteractorInput.onWordClicked(word);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void configureView$lambda$1$2(TipsActivity tipsActivity, View view) {
        TipsInteractorInput tipsInteractorInput = tipsActivity.interactor;
        if (tipsInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            tipsInteractorInput = null;
        }
        tipsInteractorInput.requestUpdateSpeed();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void configureView$lambda$1$3(TipsActivity tipsActivity, View view) {
        TipsInteractorInput tipsInteractorInput = tipsActivity.interactor;
        if (tipsInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            tipsInteractorInput = null;
        }
        tipsInteractorInput.closeButtonClicked();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void configureView$lambda$1$4(TipsActivity tipsActivity, View view) {
        TipsInteractorInput tipsInteractorInput = tipsActivity.interactor;
        if (tipsInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            tipsInteractorInput = null;
        }
        tipsInteractorInput.requestSettingsMenu();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void configureView$lambda$1$5(TipsActivity tipsActivity, View view) {
        TipsInteractorInput tipsInteractorInput = tipsActivity.interactor;
        if (tipsInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            tipsInteractorInput = null;
        }
        tipsInteractorInput.requestRecognition();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void configureView$lambda$1$6(TipsActivity tipsActivity, View view) {
        TipsInteractorInput tipsInteractorInput = tipsActivity.interactor;
        if (tipsInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            tipsInteractorInput = null;
        }
        tipsInteractorInput.requestRewindBackward();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void configureView$lambda$1$7(TipsActivity tipsActivity, View view) {
        TipsInteractorInput tipsInteractorInput = tipsActivity.interactor;
        if (tipsInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            tipsInteractorInput = null;
        }
        tipsInteractorInput.requestRewindForward();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean configureView$lambda$1$8(ActivityTipsBinding activityTipsBinding, TipsActivity tipsActivity, View view, MotionEvent motionEvent) {
        LinearLayout loader = activityTipsBinding.loader;
        Intrinsics.checkNotNullExpressionValue(loader, "loader");
        if (loader.getVisibility() == 0) {
            return true;
        }
        TipsInteractorInput tipsInteractorInput = null;
        if (motionEvent.getAction() == 1) {
            TipsInteractorInput tipsInteractorInput2 = tipsActivity.interactor;
            if (tipsInteractorInput2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("interactor");
                tipsInteractorInput2 = null;
            }
            tipsInteractorInput2.requestPlay();
            if (tipsActivity.seekByTouchingScreenSides && new Date().getTime() - tipsActivity.lastTouchMillis < 500) {
                float width = (view.getWidth() / 2) - motionEvent.getX();
                Intrinsics.checkNotNullExpressionValue(tipsActivity.getResources(), "getResources(...)");
                if (width * ResourcesExtKt.getLayoutDirectionSign(r9) > 0.0f) {
                    TipsInteractorInput tipsInteractorInput3 = tipsActivity.interactor;
                    if (tipsInteractorInput3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("interactor");
                        tipsInteractorInput3 = null;
                    }
                    tipsInteractorInput3.requestPrevVideo();
                } else {
                    TipsInteractorInput tipsInteractorInput4 = tipsActivity.interactor;
                    if (tipsInteractorInput4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("interactor");
                        tipsInteractorInput4 = null;
                    }
                    tipsInteractorInput4.requestNextVideo();
                }
            }
        }
        if (motionEvent.getAction() == 0) {
            tipsActivity.lastTouchMillis = new Date().getTime();
            TipsInteractorInput tipsInteractorInput5 = tipsActivity.interactor;
            if (tipsInteractorInput5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("interactor");
            } else {
                tipsInteractorInput = tipsInteractorInput5;
            }
            tipsInteractorInput.requestPause();
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void configureView$lambda$1$9(TipsActivity tipsActivity, View view) {
        TipsInteractorInput tipsInteractorInput = tipsActivity.interactor;
        if (tipsInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            tipsInteractorInput = null;
        }
        tipsInteractorInput.playAgain();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void configureView$lambda$1$10(TipsActivity tipsActivity, View view) {
        TipsInteractorInput tipsInteractorInput = tipsActivity.interactor;
        if (tipsInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            tipsInteractorInput = null;
        }
        tipsInteractorInput.requestNextRecommendedVideo();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void getCurrentPlayerPosition() {
        ExoPlayer exoPlayer = this.player;
        if (exoPlayer != null) {
            Intrinsics.checkNotNull(exoPlayer);
            if (exoPlayer.isPlaying()) {
                ExoPlayer exoPlayer2 = this.player;
                Intrinsics.checkNotNull(exoPlayer2);
                if (exoPlayer2.getDuration() > 0) {
                    TipsInteractorInput tipsInteractorInput = this.interactor;
                    if (tipsInteractorInput == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("interactor");
                        tipsInteractorInput = null;
                    }
                    ExoPlayer exoPlayer3 = this.player;
                    Intrinsics.checkNotNull(exoPlayer3);
                    int currentPosition = (int) exoPlayer3.getCurrentPosition();
                    ExoPlayer exoPlayer4 = this.player;
                    Intrinsics.checkNotNull(exoPlayer4);
                    tipsInteractorInput.setProgress(currentPosition, (int) exoPlayer4.getDuration());
                    this.progressUpdateHandler.postDelayed(new Runnable() { // from class: com.lolaspeak.lolaspeak.modules.tips.activity.TipsActivity$$ExternalSyntheticLambda1
                        @Override // java.lang.Runnable
                        public final void run() {
                            TipsActivity.this.getCurrentPlayerPosition();
                        }
                    }, POLL_INTERVAL_MS);
                }
            }
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.tips.activity.TipsActivityInput
    public void displayTipsCount(int count) {
        ActivityTipsBinding activityTipsBinding = this.binding;
        ActivityTipsBinding activityTipsBinding2 = null;
        if (activityTipsBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityTipsBinding = null;
        }
        activityTipsBinding.progressBar.setVisibility(0);
        ActivityTipsBinding activityTipsBinding3 = this.binding;
        if (activityTipsBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            activityTipsBinding2 = activityTipsBinding3;
        }
        activityTipsBinding2.progressBar.configure(count);
    }

    @Override // com.lolaspeak.lolaspeak.modules.tips.activity.TipsActivityInput
    public void displayProgress(int idx, int progress) {
        ActivityTipsBinding activityTipsBinding = this.binding;
        ActivityTipsBinding activityTipsBinding2 = null;
        if (activityTipsBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityTipsBinding = null;
        }
        activityTipsBinding.progressBar.setProgress(idx, progress);
        ActivityTipsBinding activityTipsBinding3 = this.binding;
        if (activityTipsBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            activityTipsBinding2 = activityTipsBinding3;
        }
        activityTipsBinding2.progressBottom.setProgress(progress);
    }

    @Override // com.lolaspeak.lolaspeak.modules.tips.activity.TipsActivityInput
    public void displayTitle(String title) {
        Intrinsics.checkNotNullParameter(title, "title");
        ActivityTipsBinding activityTipsBinding = this.binding;
        if (activityTipsBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityTipsBinding = null;
        }
        activityTipsBinding.titleLabel.setText(title);
    }

    @Override // com.lolaspeak.lolaspeak.modules.tips.activity.TipsActivityInput
    public void setSeekByTouchingScreenSides(boolean enabled) {
        this.seekByTouchingScreenSides = enabled;
    }

    @Override // com.lolaspeak.lolaspeak.modules.tips.activity.TipsActivityInput
    public void play() {
        ExoPlayer exoPlayer;
        ExoPlayer exoPlayer2 = this.player;
        if ((exoPlayer2 == null || !exoPlayer2.isPlaying()) && (exoPlayer = this.player) != null) {
            exoPlayer.play();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.tips.activity.TipsActivityInput
    public void pause() {
        ExoPlayer exoPlayer;
        ExoPlayer exoPlayer2 = this.player;
        if (exoPlayer2 == null || !exoPlayer2.isPlaying() || (exoPlayer = this.player) == null) {
            return;
        }
        exoPlayer.pause();
    }

    @Override // com.lolaspeak.lolaspeak.modules.tips.activity.TipsActivityInput
    public void closeModule() {
        TipsRouterInput tipsRouterInput = this.router;
        if (tipsRouterInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("router");
            tipsRouterInput = null;
        }
        tipsRouterInput.closeModule();
    }

    @Override // com.lolaspeak.lolaspeak.modules.tips.activity.TipsActivityInput
    public void displayMicButtonState(int visibility) {
        ActivityTipsBinding activityTipsBinding = this.binding;
        if (activityTipsBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityTipsBinding = null;
        }
        activityTipsBinding.mic.setVisibility(visibility);
    }

    @Override // com.lolaspeak.lolaspeak.modules.tips.activity.TipsActivityInput
    public void displayRecognitionProgressState(int visibility) {
        ActivityTipsBinding activityTipsBinding = this.binding;
        ActivityTipsBinding activityTipsBinding2 = null;
        if (activityTipsBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityTipsBinding = null;
        }
        activityTipsBinding.recognitionProgressContainer.setVisibility(visibility);
        ActivityTipsBinding activityTipsBinding3 = this.binding;
        if (activityTipsBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            activityTipsBinding2 = activityTipsBinding3;
        }
        activityTipsBinding2.micAnimationContainer.setVisibility(visibility);
    }

    @Override // com.lolaspeak.lolaspeak.modules.tips.activity.TipsActivityInput
    public void displaySubtitleText(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        this.subtitleText = text;
        ActivityTipsBinding activityTipsBinding = this.binding;
        if (activityTipsBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityTipsBinding = null;
        }
        activityTipsBinding.subtitle.setText(text);
    }

    @Override // com.lolaspeak.lolaspeak.modules.tips.activity.TipsActivityInput
    public void displaySubtitleState(int visibility) {
        ActivityTipsBinding activityTipsBinding = this.binding;
        if (activityTipsBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityTipsBinding = null;
        }
        activityTipsBinding.subtitleContainer.setVisibility(visibility);
    }

    @Override // com.lolaspeak.lolaspeak.modules.tips.activity.TipsActivityInput
    public void displayTranslationText(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        ActivityTipsBinding activityTipsBinding = this.binding;
        if (activityTipsBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityTipsBinding = null;
        }
        activityTipsBinding.subtitleTranslation.setText(text);
    }

    @Override // com.lolaspeak.lolaspeak.modules.tips.activity.TipsActivityInput
    public void displayTranslationState(int visibility) {
        ActivityTipsBinding activityTipsBinding = this.binding;
        if (activityTipsBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityTipsBinding = null;
        }
        activityTipsBinding.subtitleTranslation.setVisibility(visibility);
    }

    @Override // com.lolaspeak.lolaspeak.modules.tips.activity.TipsActivityInput
    public void displaySubtitleStyles(int color, int background, int favoritesButtonRes) {
        ActivityTipsBinding activityTipsBinding = this.binding;
        ActivityTipsBinding activityTipsBinding2 = null;
        if (activityTipsBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityTipsBinding = null;
        }
        activityTipsBinding.subtitleContainer.setBackgroundResource(background);
        ActivityTipsBinding activityTipsBinding3 = this.binding;
        if (activityTipsBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityTipsBinding3 = null;
        }
        activityTipsBinding3.subtitle.setTextColor(color);
        ActivityTipsBinding activityTipsBinding4 = this.binding;
        if (activityTipsBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            activityTipsBinding2 = activityTipsBinding4;
        }
        activityTipsBinding2.favoritesButton.setImageResource(favoritesButtonRes);
    }

    @Override // com.lolaspeak.lolaspeak.modules.tips.activity.TipsActivityInput
    public void displayFavoritesButtonState(boolean enabled) {
        ActivityTipsBinding activityTipsBinding = this.binding;
        ActivityTipsBinding activityTipsBinding2 = null;
        if (activityTipsBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityTipsBinding = null;
        }
        activityTipsBinding.favoritesButton.setEnabled(enabled);
        if (enabled) {
            return;
        }
        ActivityTipsBinding activityTipsBinding3 = this.binding;
        if (activityTipsBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            activityTipsBinding2 = activityTipsBinding3;
        }
        activityTipsBinding2.favoritesButton.setImageResource(R.drawable.ic_favorites_add_practice_gray_24);
    }

    @Override // com.lolaspeak.lolaspeak.modules.tips.activity.TipsActivityInput
    public void displayRecognitionProgress(float progress) {
        ActivityTipsBinding activityTipsBinding = this.binding;
        if (activityTipsBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityTipsBinding = null;
        }
        activityTipsBinding.arcProgress.setProgress(progress);
    }

    @Override // com.lolaspeak.lolaspeak.modules.tips.activity.TipsActivityInput
    public void displayRecognitionAnimation(boolean isHear) {
        this.speakAnimate = isHear;
    }

    @Override // com.lolaspeak.lolaspeak.modules.tips.activity.TipsActivityInput
    public void displayRecognitionPhrases(Spannable spannable) {
        Intrinsics.checkNotNullParameter(spannable, "spannable");
        ActivityTipsBinding activityTipsBinding = this.binding;
        if (activityTipsBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityTipsBinding = null;
        }
        activityTipsBinding.subtitle.setText(spannable, TextView.BufferType.SPANNABLE);
    }

    @Override // com.lolaspeak.lolaspeak.modules.tips.activity.TipsActivityInput
    public void seekVideoTo(int millis) {
        ExoPlayer exoPlayer = this.player;
        if (exoPlayer != null) {
            exoPlayer.seekTo(millis);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.tips.activity.TipsActivityInput
    public void displayRateState(TipsPlaybackSpeed playbackSpeed) {
        Intrinsics.checkNotNullParameter(playbackSpeed, "playbackSpeed");
        ActivityTipsBinding activityTipsBinding = this.binding;
        ActivityTipsBinding activityTipsBinding2 = null;
        if (activityTipsBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityTipsBinding = null;
        }
        activityTipsBinding.speedButton.setText(playbackSpeed.getTextRes());
        ActivityTipsBinding activityTipsBinding3 = this.binding;
        if (activityTipsBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            activityTipsBinding2 = activityTipsBinding3;
        }
        activityTipsBinding2.speedButton.setCompoundDrawablesRelativeWithIntrinsicBounds(0, 0, playbackSpeed.getIconRes(), 0);
        ExoPlayer exoPlayer = this.player;
        if (exoPlayer != null) {
            exoPlayer.setPlaybackSpeed(playbackSpeed.getValue());
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.tips.activity.TipsActivityInput
    public void displaySettingsMenu(boolean subtitles, boolean translations, boolean translationIsNeeded) {
        Window window;
        Window window2;
        Window window3;
        TipsActivity tipsActivity = this;
        AlertDialog.Builder builder = new AlertDialog.Builder(tipsActivity, R.style.SettingAlertDialog);
        MenuEpisodeSettingBinding inflate = MenuEpisodeSettingBinding.inflate(LayoutInflater.from(tipsActivity), null, false);
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        inflate.getRoot().setMinimumWidth(ContextExtKt.getFullScreenSize(tipsActivity).getWidth());
        ConstraintLayout root = inflate.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        ConstraintLayout constraintLayout = root;
        constraintLayout.setPadding(constraintLayout.getPaddingLeft(), constraintLayout.getPaddingTop(), constraintLayout.getPaddingRight(), ContextExtKt.getSystemInsets(tipsActivity).bottom);
        inflate.switchParentPhrases.setChecked(subtitles);
        inflate.switchTranslations.setChecked(translations);
        inflate.switchParentPhrases.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.lolaspeak.lolaspeak.modules.tips.activity.TipsActivity$$ExternalSyntheticLambda21
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                TipsActivity.displaySettingsMenu$lambda$0(TipsActivity.this, compoundButton, z);
            }
        });
        inflate.switchTranslations.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.lolaspeak.lolaspeak.modules.tips.activity.TipsActivity$$ExternalSyntheticLambda22
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                TipsActivity.displaySettingsMenu$lambda$1(TipsActivity.this, compoundButton, z);
            }
        });
        if (!translationIsNeeded) {
            inflate.translationContainer.setVisibility(8);
            inflate.dividerTop.setVisibility(8);
        }
        inflate.issueContainer.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.tips.activity.TipsActivity$$ExternalSyntheticLambda23
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                TipsActivity.displaySettingsMenu$lambda$2(TipsActivity.this, view);
            }
        });
        builder.setView(inflate.getRoot());
        AlertDialog create = builder.create();
        this.settingAlertDialog = create;
        if (create != null && (window3 = create.getWindow()) != null) {
            WindowCompat.enableEdgeToEdge(window3);
            WindowInsetsControllerCompat insetsController = WindowCompat.getInsetsController(window3, window3.getDecorView());
            insetsController.setAppearanceLightStatusBars(false);
            insetsController.setAppearanceLightNavigationBars(false);
            window3.setNavigationBarContrastEnforced(false);
        }
        try {
            AlertDialog alertDialog = this.settingAlertDialog;
            if (alertDialog != null) {
                alertDialog.show();
            }
            AlertDialog alertDialog2 = this.settingAlertDialog;
            if (alertDialog2 != null && (window2 = alertDialog2.getWindow()) != null) {
                window2.setGravity(80);
            }
            AlertDialog alertDialog3 = this.settingAlertDialog;
            if (alertDialog3 != null && (window = alertDialog3.getWindow()) != null) {
                window.setLayout(-1, -2);
            }
            AlertDialog alertDialog4 = this.settingAlertDialog;
            if (alertDialog4 != null) {
                alertDialog4.setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: com.lolaspeak.lolaspeak.modules.tips.activity.TipsActivity$$ExternalSyntheticLambda24
                    @Override // android.content.DialogInterface.OnCancelListener
                    public final void onCancel(DialogInterface dialogInterface) {
                        TipsActivity.displaySettingsMenu$lambda$4(TipsActivity.this, dialogInterface);
                    }
                });
            }
        } catch (WindowManager.BadTokenException unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void displaySettingsMenu$lambda$0(TipsActivity tipsActivity, CompoundButton compoundButton, boolean z) {
        TipsInteractorInput tipsInteractorInput = tipsActivity.interactor;
        if (tipsInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            tipsInteractorInput = null;
        }
        tipsInteractorInput.requestChangeSubtitlesState(z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void displaySettingsMenu$lambda$1(TipsActivity tipsActivity, CompoundButton compoundButton, boolean z) {
        TipsInteractorInput tipsInteractorInput = tipsActivity.interactor;
        if (tipsInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            tipsInteractorInput = null;
        }
        tipsInteractorInput.requestChangeTranslationsState(z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void displaySettingsMenu$lambda$2(TipsActivity tipsActivity, View view) {
        TipsInteractorInput tipsInteractorInput = tipsActivity.interactor;
        if (tipsInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            tipsInteractorInput = null;
        }
        tipsInteractorInput.reportIssue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void displaySettingsMenu$lambda$4(TipsActivity tipsActivity, DialogInterface dialogInterface) {
        TipsInteractorInput tipsInteractorInput = tipsActivity.interactor;
        TipsInteractorInput tipsInteractorInput2 = null;
        if (tipsInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            tipsInteractorInput = null;
        }
        tipsInteractorInput.requestPlay();
        TipsInteractorInput tipsInteractorInput3 = tipsActivity.interactor;
        if (tipsInteractorInput3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
        } else {
            tipsInteractorInput2 = tipsInteractorInput3;
        }
        tipsInteractorInput2.requestStartNextVideoTimer();
    }

    @Override // com.lolaspeak.lolaspeak.modules.tips.activity.TipsActivityInput
    public void congratulate() {
        ActivityTipsBinding activityTipsBinding = this.binding;
        ActivityTipsBinding activityTipsBinding2 = null;
        if (activityTipsBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityTipsBinding = null;
        }
        activityTipsBinding.fire.setVisibility(0);
        ActivityTipsBinding activityTipsBinding3 = this.binding;
        if (activityTipsBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            activityTipsBinding2 = activityTipsBinding3;
        }
        ImageView fire = activityTipsBinding2.fire;
        Intrinsics.checkNotNullExpressionValue(fire, "fire");
        ViewExtKt.performHapticFeedback(fire);
        if (this.congratulateSound == null) {
            this.congratulateSound = MediaPlayer.create(this, R.raw.fire_sound);
        }
        MediaPlayer mediaPlayer = this.congratulateSound;
        Intrinsics.checkNotNull(mediaPlayer);
        mediaPlayer.start();
        MediaPlayer mediaPlayer2 = this.congratulateSound;
        Intrinsics.checkNotNull(mediaPlayer2);
        mediaPlayer2.setOnCompletionListener(new MediaPlayer.OnCompletionListener() { // from class: com.lolaspeak.lolaspeak.modules.tips.activity.TipsActivity$$ExternalSyntheticLambda20
            @Override // android.media.MediaPlayer.OnCompletionListener
            public final void onCompletion(MediaPlayer mediaPlayer3) {
                TipsActivity.congratulate$lambda$0(TipsActivity.this, mediaPlayer3);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void congratulate$lambda$0(TipsActivity tipsActivity, MediaPlayer mediaPlayer) {
        ActivityTipsBinding activityTipsBinding = tipsActivity.binding;
        if (activityTipsBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityTipsBinding = null;
        }
        activityTipsBinding.fire.setVisibility(8);
    }

    @Override // com.lolaspeak.lolaspeak.modules.tips.activity.TipsActivityInput
    public void textToSpeech(String word) {
        Intrinsics.checkNotNullParameter(word, "word");
        TextToSpeech textToSpeech = this.textToSpeech;
        if (textToSpeech != null) {
            textToSpeech.speak(word, 0, null, UUID.randomUUID().toString());
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.tips.activity.TipsActivityInput
    public void setTextToSpeechEnabled(boolean value) {
        ActivityTipsBinding activityTipsBinding = this.binding;
        if (activityTipsBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityTipsBinding = null;
        }
        activityTipsBinding.subtitle.setEnabled(value);
    }

    @Override // com.lolaspeak.lolaspeak.modules.tips.activity.TipsActivityInput
    public void displayIssueReportModal(int tipId, IssueReportSource contentType) {
        Intrinsics.checkNotNullParameter(contentType, "contentType");
        AlertDialog alertDialog = this.settingAlertDialog;
        if (alertDialog != null) {
            alertDialog.dismiss();
        }
        TipsRouterInput tipsRouterInput = null;
        this.settingAlertDialog = null;
        TipsRouterInput tipsRouterInput2 = this.router;
        if (tipsRouterInput2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("router");
        } else {
            tipsRouterInput = tipsRouterInput2;
        }
        tipsRouterInput.openIssueReportModal(tipId, contentType);
    }

    @Override // com.lolaspeak.lolaspeak.modules.tips.activity.TipsActivityInput
    public void displayPermissionsRequest() {
        checkPermission("android.permission.RECORD_AUDIO", new Function1() { // from class: com.lolaspeak.lolaspeak.modules.tips.activity.TipsActivity$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit displayPermissionsRequest$lambda$0;
                displayPermissionsRequest$lambda$0 = TipsActivity.displayPermissionsRequest$lambda$0(TipsActivity.this, ((Boolean) obj).booleanValue());
                return displayPermissionsRequest$lambda$0;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit displayPermissionsRequest$lambda$0(TipsActivity tipsActivity, boolean z) {
        TipsInteractorInput tipsInteractorInput = null;
        if (z) {
            TipsInteractorInput tipsInteractorInput2 = tipsActivity.interactor;
            if (tipsInteractorInput2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("interactor");
            } else {
                tipsInteractorInput = tipsInteractorInput2;
            }
            tipsInteractorInput.onPermissionsGranted();
        } else {
            TipsInteractorInput tipsInteractorInput3 = tipsActivity.interactor;
            if (tipsInteractorInput3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("interactor");
            } else {
                tipsInteractorInput = tipsInteractorInput3;
            }
            tipsInteractorInput.closeModule();
        }
        return Unit.INSTANCE;
    }

    @Override // com.lolaspeak.lolaspeak.modules.tips.activity.TipsActivityInput
    public void displaySettingsButton(boolean visible) {
        ActivityTipsBinding activityTipsBinding = this.binding;
        if (activityTipsBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityTipsBinding = null;
        }
        activityTipsBinding.settingButton.setVisibility(visible ? 0 : 8);
    }

    @Override // com.lolaspeak.lolaspeak.modules.tips.activity.TipsActivityInput
    public void displayFavoritesButton(boolean visible) {
        ActivityTipsBinding activityTipsBinding = this.binding;
        if (activityTipsBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityTipsBinding = null;
        }
        activityTipsBinding.favoritesButton.setVisibility(visible ? 0 : 8);
    }

    @Override // com.lolaspeak.lolaspeak.modules.tips.activity.TipsActivityInput
    public void setFinishedTipsCountResult(int count) {
        Intent intent = new Intent();
        intent.putExtra(FINISHED_TIPS_COUNT_EXTRA, count);
        setResult(-1, intent);
    }

    @Override // com.lolaspeak.lolaspeak.modules.tips.activity.TipsActivityInput
    public void showNextVideoModal() {
        ActivityTipsBinding activityTipsBinding = this.binding;
        ActivityTipsBinding activityTipsBinding2 = null;
        if (activityTipsBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityTipsBinding = null;
        }
        activityTipsBinding.videoSurfaceView.setAlpha(0.0f);
        ActivityTipsBinding activityTipsBinding3 = this.binding;
        if (activityTipsBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            activityTipsBinding2 = activityTipsBinding3;
        }
        activityTipsBinding2.nextVideoContainer.getRoot().setVisibility(0);
    }

    @Override // com.lolaspeak.lolaspeak.modules.tips.activity.TipsActivityInput
    public void hideNextVideoModal() {
        ActivityTipsBinding activityTipsBinding = this.binding;
        if (activityTipsBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityTipsBinding = null;
        }
        activityTipsBinding.nextVideoContainer.getRoot().setVisibility(8);
    }

    @Override // com.lolaspeak.lolaspeak.modules.tips.activity.TipsActivityInput
    public void bindNextVideoModalData(TipsNextVideo nextVideo) {
        Intrinsics.checkNotNullParameter(nextVideo, "nextVideo");
        DownloadImageTask.INSTANCE.preload(this, nextVideo.getCoverImage());
        ActivityTipsBinding activityTipsBinding = this.binding;
        ActivityTipsBinding activityTipsBinding2 = null;
        if (activityTipsBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityTipsBinding = null;
        }
        ImageView nextVideoCoverImage = activityTipsBinding.nextVideoContainer.nextVideoCoverImage;
        Intrinsics.checkNotNullExpressionValue(nextVideoCoverImage, "nextVideoCoverImage");
        DownloadImageTask.execute$default(new DownloadImageTask(nextVideoCoverImage), nextVideo.getCoverImage(), false, null, 4, null);
        ActivityTipsBinding activityTipsBinding3 = this.binding;
        if (activityTipsBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityTipsBinding3 = null;
        }
        activityTipsBinding3.nextVideoContainer.nextVideoPackTitle.setText(nextVideo.getPackTitle());
        ActivityTipsBinding activityTipsBinding4 = this.binding;
        if (activityTipsBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            activityTipsBinding2 = activityTipsBinding4;
        }
        activityTipsBinding2.nextVideoContainer.nextVideoName.setText(nextVideo.getName());
    }

    @Override // com.lolaspeak.lolaspeak.modules.tips.activity.TipsActivityInput
    public void startNextVideoTimer() {
        stopNextVideoTimer();
        ActivityTipsBinding activityTipsBinding = this.binding;
        if (activityTipsBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityTipsBinding = null;
        }
        ObjectAnimator ofInt = ObjectAnimator.ofInt(activityTipsBinding.nextVideoContainer.nextVideButtonProgress, "progress", 0, 1000);
        this.nextVideButtonAnimator = ofInt;
        if (ofInt != null) {
            ofInt.setDuration(C.DEFAULT_MAX_SEEK_TO_PREVIOUS_POSITION_MS);
        }
        ObjectAnimator objectAnimator = this.nextVideButtonAnimator;
        if (objectAnimator != null) {
            objectAnimator.addListener(new Animator.AnimatorListener() { // from class: com.lolaspeak.lolaspeak.modules.tips.activity.TipsActivity$startNextVideoTimer$$inlined$addListener$default$1
                @Override // android.animation.Animator.AnimatorListener
                public void onAnimationCancel(Animator animator) {
                }

                @Override // android.animation.Animator.AnimatorListener
                public void onAnimationRepeat(Animator animator) {
                }

                @Override // android.animation.Animator.AnimatorListener
                public void onAnimationStart(Animator animator) {
                }

                @Override // android.animation.Animator.AnimatorListener
                public void onAnimationEnd(Animator animator) {
                    TipsInteractorInput tipsInteractorInput;
                    tipsInteractorInput = TipsActivity.this.interactor;
                    if (tipsInteractorInput == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("interactor");
                        tipsInteractorInput = null;
                    }
                    tipsInteractorInput.requestNextRecommendedVideo();
                }
            });
        }
        ObjectAnimator objectAnimator2 = this.nextVideButtonAnimator;
        if (objectAnimator2 != null) {
            objectAnimator2.start();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.tips.activity.TipsActivityInput
    public void stopNextVideoTimer() {
        ObjectAnimator objectAnimator = this.nextVideButtonAnimator;
        if (objectAnimator != null) {
            objectAnimator.removeAllListeners();
        }
        ObjectAnimator objectAnimator2 = this.nextVideButtonAnimator;
        if (objectAnimator2 != null) {
            objectAnimator2.cancel();
        }
        ActivityTipsBinding activityTipsBinding = null;
        this.nextVideButtonAnimator = null;
        ActivityTipsBinding activityTipsBinding2 = this.binding;
        if (activityTipsBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            activityTipsBinding = activityTipsBinding2;
        }
        activityTipsBinding.nextVideoContainer.nextVideButtonProgress.setProgress(0);
    }

    @Override // com.lolaspeak.lolaspeak.modules.tips.activity.TipsActivityInput
    public void displayFavoritesScreen(int phraseId, String phraseText, String phraseTranslation, FavoritesWordsAddedSource wordsAddedSource, int tipId, int episodeId, WordsCollectionKind wordsCollectionKind, int wordsUserPackId) {
        Intrinsics.checkNotNullParameter(phraseText, "phraseText");
        Intrinsics.checkNotNullParameter(phraseTranslation, "phraseTranslation");
        Intrinsics.checkNotNullParameter(wordsAddedSource, "wordsAddedSource");
        Intrinsics.checkNotNullParameter(wordsCollectionKind, "wordsCollectionKind");
        TipsRouterInput tipsRouterInput = this.router;
        if (tipsRouterInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("router");
            tipsRouterInput = null;
        }
        tipsRouterInput.openFavoritesScreen(this.favoritesResultLauncher, phraseId, phraseText, phraseTranslation, wordsAddedSource, tipId, episodeId, wordsCollectionKind, wordsUserPackId);
    }

    @Override // com.lolaspeak.lolaspeak.modules.tips.activity.TipsActivityInput
    public void displaySlowDownTooltip() {
        TipsActivity tipsActivity = this;
        TipsActivity tipsActivity2 = this;
        ActivityTipsBinding activityTipsBinding = this.binding;
        if (activityTipsBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityTipsBinding = null;
        }
        TextView speedButton = activityTipsBinding.speedButton;
        Intrinsics.checkNotNullExpressionValue(speedButton, "speedButton");
        new ModalTextTooltip(tipsActivity, tipsActivity2, speedButton, BalloonAlign.TOP, -2, ModalTextTooltip.HighlightShape.ROUND_RECT, ModalTextTooltip.AnchorActionType.CLICK, R.string.video_hint_slow_down).setOnDismissListener(new Function1() { // from class: com.lolaspeak.lolaspeak.modules.tips.activity.TipsActivity$$ExternalSyntheticLambda11
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit displaySlowDownTooltip$lambda$0;
                displaySlowDownTooltip$lambda$0 = TipsActivity.displaySlowDownTooltip$lambda$0(TipsActivity.this, ((Boolean) obj).booleanValue());
                return displaySlowDownTooltip$lambda$0;
            }
        }).show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit displaySlowDownTooltip$lambda$0(TipsActivity tipsActivity, boolean z) {
        TipsInteractorInput tipsInteractorInput = tipsActivity.interactor;
        if (tipsInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            tipsInteractorInput = null;
        }
        tipsInteractorInput.requestPlay();
        return Unit.INSTANCE;
    }

    @Override // com.lolaspeak.lolaspeak.modules.tips.activity.TipsActivityInput
    public void displayWordsCollectionSelector() {
        this.favoritesOpen = true;
        TipsRouterInput tipsRouterInput = this.router;
        if (tipsRouterInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("router");
            tipsRouterInput = null;
        }
        tipsRouterInput.openWordsCollectionSelector(this.wordsCollectionSelectorLauncher);
    }

    private final void checkPermission(String permission, final Function1<? super Boolean, Unit> result) {
        try {
            PermissionX.init(this).permissions(permission).onExplainRequestReason(new ExplainReasonCallback() { // from class: com.lolaspeak.lolaspeak.modules.tips.activity.TipsActivity$$ExternalSyntheticLambda17
                @Override // com.permissionx.guolindev.callback.ExplainReasonCallback
                public final void onExplainReason(ExplainScope explainScope, List list) {
                    TipsActivity.checkPermission$lambda$0(TipsActivity.this, explainScope, list);
                }
            }).onForwardToSettings(new ForwardToSettingsCallback() { // from class: com.lolaspeak.lolaspeak.modules.tips.activity.TipsActivity$$ExternalSyntheticLambda18
                @Override // com.permissionx.guolindev.callback.ForwardToSettingsCallback
                public final void onForwardToSettings(ForwardScope forwardScope, List list) {
                    TipsActivity.checkPermission$lambda$1(TipsActivity.this, forwardScope, list);
                }
            }).request(new RequestCallback() { // from class: com.lolaspeak.lolaspeak.modules.tips.activity.TipsActivity$$ExternalSyntheticLambda19
                @Override // com.permissionx.guolindev.callback.RequestCallback
                public final void onResult(boolean z, List list, List list2) {
                    TipsActivity.checkPermission$lambda$2(Function1.this, z, list, list2);
                }
            });
        } catch (Exception unused) {
            result.invoke(false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void checkPermission$lambda$0(TipsActivity tipsActivity, ExplainScope scope, List deniedList) {
        Intrinsics.checkNotNullParameter(scope, "scope");
        Intrinsics.checkNotNullParameter(deniedList, "deniedList");
        String string = tipsActivity.getString(R.string.screen_chats_enable_permissions);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        String string2 = tipsActivity.getString(R.string.common_ok);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        scope.showRequestReasonDialog(deniedList, string, string2, tipsActivity.getString(R.string.common_cancel));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void checkPermission$lambda$1(TipsActivity tipsActivity, ForwardScope scope, List deniedList) {
        Intrinsics.checkNotNullParameter(scope, "scope");
        Intrinsics.checkNotNullParameter(deniedList, "deniedList");
        String string = tipsActivity.getString(R.string.screen_chats_enable_permissions_in_settings);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        String string2 = tipsActivity.getString(R.string.common_settings);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        scope.showForwardToSettingsDialog(deniedList, string, string2, tipsActivity.getString(R.string.common_cancel));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void checkPermission$lambda$2(Function1 function1, boolean z, List list, List list2) {
        Intrinsics.checkNotNullParameter(list, "<unused var>");
        Intrinsics.checkNotNullParameter(list2, "<unused var>");
        function1.invoke(Boolean.valueOf(z));
    }

    @Override // com.lolaspeak.lolaspeak.modules.tips.activity.TipsActivityInput
    public void displayLoaderState(boolean showLoader) {
        ActivityTipsBinding activityTipsBinding = this.binding;
        if (activityTipsBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityTipsBinding = null;
        }
        LinearLayout loader = activityTipsBinding.loader;
        Intrinsics.checkNotNullExpressionValue(loader, "loader");
        loader.setVisibility(showLoader ? 0 : 8);
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onPause() {
        super.onPause();
        TipsInteractorInput tipsInteractorInput = this.interactor;
        TipsInteractorInput tipsInteractorInput2 = null;
        if (tipsInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            tipsInteractorInput = null;
        }
        tipsInteractorInput.requestStopNextVideoTimer();
        TipsInteractorInput tipsInteractorInput3 = this.interactor;
        if (tipsInteractorInput3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
        } else {
            tipsInteractorInput2 = tipsInteractorInput3;
        }
        tipsInteractorInput2.requestPause();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onResume() {
        super.onResume();
        if (this.favoritesOpen) {
            return;
        }
        TipsInteractorInput tipsInteractorInput = this.interactor;
        TipsInteractorInput tipsInteractorInput2 = null;
        if (tipsInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            tipsInteractorInput = null;
        }
        tipsInteractorInput.requestStartNextVideoTimer();
        if (this.favoritesJustClosed) {
            this.favoritesJustClosed = false;
            TipsInteractorInput tipsInteractorInput3 = this.interactor;
            if (tipsInteractorInput3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("interactor");
            } else {
                tipsInteractorInput2 = tipsInteractorInput3;
            }
            tipsInteractorInput2.favoritesClosed();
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
        TipsInteractorInput tipsInteractorInput = this.interactor;
        if (tipsInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            tipsInteractorInput = null;
        }
        tipsInteractorInput.requestPause();
        ExoPlayer exoPlayer = this.player;
        if (exoPlayer != null) {
            exoPlayer.stop();
        }
        ExoPlayer exoPlayer2 = this.player;
        if (exoPlayer2 != null) {
            exoPlayer2.release();
        }
        this.player = null;
    }

    @Override // com.lolaspeak.lolaspeak.modules.feedback.fragment.FeedbackFragment.DismissListener
    public void onFeedbackDialogDismissed() {
        TipsInteractorInput tipsInteractorInput = this.interactor;
        TipsInteractorInput tipsInteractorInput2 = null;
        if (tipsInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            tipsInteractorInput = null;
        }
        tipsInteractorInput.requestPlay();
        TipsInteractorInput tipsInteractorInput3 = this.interactor;
        if (tipsInteractorInput3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
        } else {
            tipsInteractorInput2 = tipsInteractorInput3;
        }
        tipsInteractorInput2.requestStartNextVideoTimer();
    }

    @Override // com.lolaspeak.lolaspeak.modules.tips.activity.TipsActivityInput
    public void displayVideo(String src) {
        Intrinsics.checkNotNullParameter(src, "src");
        MediaItem fromUri = MediaItem.fromUri(Uri.parse(src));
        Intrinsics.checkNotNullExpressionValue(fromUri, "fromUri(...)");
        ExoPlayer exoPlayer = this.player;
        if (exoPlayer != null) {
            exoPlayer.setPlayWhenReady(false);
        }
        ExoPlayer exoPlayer2 = this.player;
        if (exoPlayer2 != null) {
            exoPlayer2.setMediaItem(fromUri);
        }
        ExoPlayer exoPlayer3 = this.player;
        if (exoPlayer3 != null) {
            exoPlayer3.prepare();
        }
    }
}
