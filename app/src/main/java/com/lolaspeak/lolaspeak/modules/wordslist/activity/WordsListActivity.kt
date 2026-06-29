package com.lolaspeak.lolaspeak.modules.wordslist.activity;

import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.LinearLayout;
import androidx.activity.result.ActivityResult;
import androidx.activity.result.ActivityResultCallback;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AlertDialog;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.graphics.Insets;
import androidx.core.view.OnApplyWindowInsetsListener;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.fragment.app.FragmentResultListener;
import androidx.media3.common.MediaItem;
import androidx.media3.common.Player;
import androidx.media3.exoplayer.ExoPlayer;
import androidx.recyclerview.widget.ConcatAdapter;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.aitsuki.swipe.SwipeMenuRecyclerView;
import com.lolaspeak.lolaspeak.R;
import com.lolaspeak.lolaspeak.components.DailyWordsWidgetModal;
import com.lolaspeak.lolaspeak.components.FiveStarRateModal;
import com.lolaspeak.lolaspeak.components.LocalizedActivity;
import com.lolaspeak.lolaspeak.components.ModalTextTooltip;
import com.lolaspeak.lolaspeak.databinding.ActivityWordsListBinding;
import com.lolaspeak.lolaspeak.extensions.ViewExtKt;
import com.lolaspeak.lolaspeak.helpers.BackgroundFactory;
import com.lolaspeak.lolaspeak.helpers.CountDownTimerHelper;
import com.lolaspeak.lolaspeak.modules.dailywords.widget.DailyWordsWidget;
import com.lolaspeak.lolaspeak.modules.sortkindselector.fragment.SortKindSelectorFragment;
import com.lolaspeak.lolaspeak.modules.sortkindselector.model.SortKind;
import com.lolaspeak.lolaspeak.modules.sortkindselector.model.SortKindItem;
import com.lolaspeak.lolaspeak.modules.words.model.WordsCollectionKind;
import com.lolaspeak.lolaspeak.modules.wordslist.WordsListConfigurator;
import com.lolaspeak.lolaspeak.modules.wordslist.adapters.WordsListHeaderAdapter;
import com.lolaspeak.lolaspeak.modules.wordslist.adapters.WordsListItemAdapter;
import com.lolaspeak.lolaspeak.modules.wordslist.components.WordsUserPackMenuModal;
import com.lolaspeak.lolaspeak.modules.wordslist.interactor.WordsListInteractorInput;
import com.lolaspeak.lolaspeak.modules.wordslist.model.WordListItem;
import com.lolaspeak.lolaspeak.modules.wordslist.router.WordsListRouterInput;
import com.revenuecat.purchases.common.Constants;
import com.skydoves.balloon.BalloonAlign;
import java.io.Serializable;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: WordsListActivity.kt */
@Metadata(d1 = {"\u0000\u008e\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0010\u0018\u0000 J2\u00020\u00012\u00020\u0002:\u0001JB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0012\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bH\u0014J\b\u0010\u001c\u001a\u00020\u0019H\u0014J\u0016\u0010\u001d\u001a\u00020\u00192\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bJ\b\u0010\u001e\u001a\u00020\u0019H\u0002J\b\u0010\u001f\u001a\u00020\u0019H\u0016J\u0010\u0010 \u001a\u00020\u00192\u0006\u0010!\u001a\u00020\"H\u0016JN\u0010#\u001a\u00020\u00192\u0006\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020'2\u0006\u0010(\u001a\u00020'2\u0006\u0010)\u001a\u00020'2\f\u0010*\u001a\b\u0012\u0004\u0012\u00020,0+2\u0006\u0010-\u001a\u00020\"2\u0006\u0010.\u001a\u00020/2\u0006\u00100\u001a\u00020\"H\u0016J\u0018\u00101\u001a\u00020\u00192\u0006\u0010-\u001a\u00020\"2\u0006\u0010.\u001a\u00020/H\u0002J\u0016\u00102\u001a\u00020\u00192\f\u0010*\u001a\b\u0012\u0004\u0012\u00020,0+H\u0016J\u0010\u00103\u001a\u00020\u00192\u0006\u00104\u001a\u00020'H\u0016J\b\u00105\u001a\u00020\u0019H\u0016J\u0016\u00106\u001a\u00020\u00192\f\u00107\u001a\b\u0012\u0004\u0012\u0002080+H\u0016J6\u00109\u001a\u00020\u00192\u0006\u0010$\u001a\u00020%2\f\u0010:\u001a\b\u0012\u0004\u0012\u00020;0+2\u0006\u0010<\u001a\u00020;2\u0006\u0010=\u001a\u00020'2\u0006\u0010>\u001a\u00020;H\u0016J\b\u0010?\u001a\u00020\u0019H\u0016J\u0010\u0010@\u001a\u00020\u00192\u0006\u0010<\u001a\u00020;H\u0016J\b\u0010A\u001a\u00020\u0019H\u0016J\b\u0010B\u001a\u00020\u0019H\u0016J\b\u0010C\u001a\u00020\u0019H\u0016J\b\u0010D\u001a\u00020\u0019H\u0016J\u0010\u0010E\u001a\u00020\u00192\u0006\u0010&\u001a\u00020'H\u0016J \u0010F\u001a\u00020\u00192\u0006\u0010<\u001a\u00020;2\u0006\u0010&\u001a\u00020'2\u0006\u0010)\u001a\u00020'H\u0016J\b\u0010G\u001a\u00020\u0019H\u0016J\b\u0010H\u001a\u00020\u0019H\u0016J\b\u0010I\u001a\u00020\u0019H\u0014R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\u0013\u001a\u0010\u0012\f\u0012\n \u0016*\u0004\u0018\u00010\u00150\u00150\u0014X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\u0017\u001a\u0010\u0012\f\u0012\n \u0016*\u0004\u0018\u00010\u00150\u00150\u0014X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006K"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/wordslist/activity/WordsListActivity;", "Lcom/lolaspeak/lolaspeak/components/LocalizedActivity;", "Lcom/lolaspeak/lolaspeak/modules/wordslist/activity/WordsListActivityInput;", "<init>", "()V", "interactor", "Lcom/lolaspeak/lolaspeak/modules/wordslist/interactor/WordsListInteractorInput;", "router", "Lcom/lolaspeak/lolaspeak/modules/wordslist/router/WordsListRouterInput;", "binding", "Lcom/lolaspeak/lolaspeak/databinding/ActivityWordsListBinding;", "wordsListHeaderAdapter", "Lcom/lolaspeak/lolaspeak/modules/wordslist/adapters/WordsListHeaderAdapter;", "wordsListItemAdapter", "Lcom/lolaspeak/lolaspeak/modules/wordslist/adapters/WordsListItemAdapter;", "wordAudioPlayer", "Landroidx/media3/exoplayer/ExoPlayer;", "wordsTimer", "Lcom/lolaspeak/lolaspeak/helpers/CountDownTimerHelper;", "wordsPracticeResultLauncher", "Landroidx/activity/result/ActivityResultLauncher;", "Landroid/content/Intent;", "kotlin.jvm.PlatformType", "wordsCollectionDataLauncher", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "onResume", "configure", "configureView", "close", "displayLoaderState", "visible", "", "displayWordItems", "wordsCollectionKind", "Lcom/lolaspeak/lolaspeak/modules/words/model/WordsCollectionKind;", "packTitle", "", "packIcon", "packEmoji", "items", "", "Lcom/lolaspeak/lolaspeak/modules/wordslist/model/WordListItem;", "practiceAvailable", "expiresInMillis", "", "hasWordsAvailableForPractice", "updateStartButtonAppearance", "displayItemUpdate", "displayPlay", "text", "displayStop", "displaySortModal", "sortOptions", "Lcom/lolaspeak/lolaspeak/modules/sortkindselector/model/SortKindItem;", "displayWordsPractice", "selectedWords", "", "packId", "difficulty", "wordsCount", "displayFiveStarRateModal", "displayFirstWordsFeedbackModal", "displayDailyWordsWidgetModal", "displayWordsListReviewButtonTooltip", "displayWordInReviewHint", "displayWordsUserPackMenuModal", "displayDeleteCollectionAlert", "displayRenameCollection", "displayPaywall", "displayWinbackOffer", "onDestroy", "Companion", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class WordsListActivity extends LocalizedActivity implements WordsListActivityInput {
    public static final String ACTIVITY_SOURCE_EXTRA = "ACTIVITY_SOURCE_EXTRA";
    public static final String DIFFICULTY_EXTRA = "DIFFICULTY_EXTRA";
    public static final String PACK_EMOJI_EXTRA = "PACK_EMOJI_EXTRA";
    public static final String PACK_ICON_EXTRA = "PACK_ICON_EXTRA";
    public static final String PACK_ID_EXTRA = "PACK_ID_EXTRA";
    public static final String PACK_TITLE_EXTRA = "PACK_TITLE_EXTRA";
    public static final String WORDS_COLLECTION_KIND_EXTRA = "WORDS_COLLECTION_KIND_EXTRA";
    public static final String WORDS_COUNT_EXTRA = "WORDS_COUNT_EXTRA";
    private ActivityWordsListBinding binding;
    private WordsListInteractorInput interactor;
    private WordsListRouterInput router;
    private ExoPlayer wordAudioPlayer;
    private final ActivityResultLauncher<Intent> wordsCollectionDataLauncher;
    private WordsListHeaderAdapter wordsListHeaderAdapter;
    private WordsListItemAdapter wordsListItemAdapter;
    private final ActivityResultLauncher<Intent> wordsPracticeResultLauncher;
    private final CountDownTimerHelper wordsTimer = new CountDownTimerHelper();

    /* compiled from: WordsListActivity.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[WordsCollectionKind.values().length];
            try {
                iArr[WordsCollectionKind.COMPLETED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[WordsCollectionKind.IN_PROGRESS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[WordsCollectionKind.FAVORITES.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[WordsCollectionKind.USER_PACKS.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void displayDeleteCollectionAlert$lambda$1(DialogInterface dialogInterface, int i) {
    }

    public WordsListActivity() {
        ActivityResultLauncher<Intent> registerForActivityResult = registerForActivityResult(new ActivityResultContracts.StartActivityForResult(), new ActivityResultCallback() { // from class: com.lolaspeak.lolaspeak.modules.wordslist.activity.WordsListActivity$$ExternalSyntheticLambda0
            @Override // androidx.activity.result.ActivityResultCallback
            public final void onActivityResult(Object obj) {
                WordsListActivity.wordsPracticeResultLauncher$lambda$0(WordsListActivity.this, (ActivityResult) obj);
            }
        });
        Intrinsics.checkNotNullExpressionValue(registerForActivityResult, "registerForActivityResult(...)");
        this.wordsPracticeResultLauncher = registerForActivityResult;
        ActivityResultLauncher<Intent> registerForActivityResult2 = registerForActivityResult(new ActivityResultContracts.StartActivityForResult(), new ActivityResultCallback() { // from class: com.lolaspeak.lolaspeak.modules.wordslist.activity.WordsListActivity$$ExternalSyntheticLambda11
            @Override // androidx.activity.result.ActivityResultCallback
            public final void onActivityResult(Object obj) {
                WordsListActivity.wordsCollectionDataLauncher$lambda$0(WordsListActivity.this, (ActivityResult) obj);
            }
        });
        Intrinsics.checkNotNullExpressionValue(registerForActivityResult2, "registerForActivityResult(...)");
        this.wordsCollectionDataLauncher = registerForActivityResult2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void wordsPracticeResultLauncher$lambda$0(WordsListActivity wordsListActivity, ActivityResult activityResult) {
        if (activityResult.getResultCode() != -1 || activityResult.getData() == null) {
            return;
        }
        Intent data = activityResult.getData();
        Intrinsics.checkNotNull(data);
        int intExtra = data.getIntExtra("PACK_ID_EXTRA", 0);
        Intent data2 = activityResult.getData();
        Intrinsics.checkNotNull(data2);
        int[] intArrayExtra = data2.getIntArrayExtra("WORDS_TO_LEARN_EXTRA");
        List<Integer> list = intArrayExtra != null ? ArraysKt.toList(intArrayExtra) : null;
        WordsListInteractorInput wordsListInteractorInput = wordsListActivity.interactor;
        if (wordsListInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            wordsListInteractorInput = null;
        }
        wordsListInteractorInput.requestFeedback(intExtra != 0 ? Integer.valueOf(intExtra) : null, list);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void wordsCollectionDataLauncher$lambda$0(WordsListActivity wordsListActivity, ActivityResult activityResult) {
        if (activityResult.getResultCode() != -1 || activityResult.getData() == null) {
            return;
        }
        Intent data = activityResult.getData();
        Intrinsics.checkNotNull(data);
        data.getIntExtra("PACK_ID_EXTRA", 0);
        Intent data2 = activityResult.getData();
        Intrinsics.checkNotNull(data2);
        String stringExtra = data2.getStringExtra("PACK_TITLE_EXTRA");
        if (stringExtra == null) {
            stringExtra = "";
        }
        Intent data3 = activityResult.getData();
        Intrinsics.checkNotNull(data3);
        String stringExtra2 = data3.getStringExtra("PACK_EMOJI_EXTRA");
        String str = stringExtra2 != null ? stringExtra2 : "";
        WordsListInteractorInput wordsListInteractorInput = wordsListActivity.interactor;
        if (wordsListInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            wordsListInteractorInput = null;
        }
        wordsListInteractorInput.requestCollectionDataUpdate(stringExtra, str);
    }

    @Override // com.lolaspeak.lolaspeak.components.LocalizedActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ActivityWordsListBinding inflate = ActivityWordsListBinding.inflate(getLayoutInflater());
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        this.binding = inflate;
        if (inflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            inflate = null;
        }
        setContentView(inflate.getRoot());
        WordsListConfigurator.INSTANCE.configure(this);
        configureView();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onResume() {
        super.onResume();
        WordsListInteractorInput wordsListInteractorInput = this.interactor;
        WordsListInteractorInput wordsListInteractorInput2 = null;
        if (wordsListInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            wordsListInteractorInput = null;
        }
        wordsListInteractorInput.setCanShowWidgetPicker(DailyWordsWidget.INSTANCE.canShowWidgetPicker(this));
        WordsListInteractorInput wordsListInteractorInput3 = this.interactor;
        if (wordsListInteractorInput3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
        } else {
            wordsListInteractorInput2 = wordsListInteractorInput3;
        }
        wordsListInteractorInput2.initialize();
    }

    public final void configure(WordsListInteractorInput interactor, WordsListRouterInput router) {
        Intrinsics.checkNotNullParameter(interactor, "interactor");
        Intrinsics.checkNotNullParameter(router, "router");
        this.interactor = interactor;
        this.router = router;
    }

    private final void configureView() {
        WordsListActivity wordsListActivity = this;
        ExoPlayer build = new ExoPlayer.Builder(wordsListActivity).build();
        this.wordAudioPlayer = build;
        Intrinsics.checkNotNull(build);
        build.addListener(new Player.Listener() { // from class: com.lolaspeak.lolaspeak.modules.wordslist.activity.WordsListActivity$configureView$1
            @Override // androidx.media3.common.Player.Listener
            public void onPlaybackStateChanged(int playbackState) {
                WordsListInteractorInput wordsListInteractorInput;
                if (playbackState == 4) {
                    wordsListInteractorInput = WordsListActivity.this.interactor;
                    if (wordsListInteractorInput == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("interactor");
                        wordsListInteractorInput = null;
                    }
                    wordsListInteractorInput.requestAudioFinished();
                }
            }
        });
        final ActivityWordsListBinding activityWordsListBinding = this.binding;
        ActivityWordsListBinding activityWordsListBinding2 = null;
        if (activityWordsListBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityWordsListBinding = null;
        }
        ActivityWordsListBinding activityWordsListBinding3 = this.binding;
        if (activityWordsListBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            activityWordsListBinding2 = activityWordsListBinding3;
        }
        ViewCompat.setOnApplyWindowInsetsListener(activityWordsListBinding2.getRoot(), new OnApplyWindowInsetsListener() { // from class: com.lolaspeak.lolaspeak.modules.wordslist.activity.WordsListActivity$$ExternalSyntheticLambda16
            @Override // androidx.core.view.OnApplyWindowInsetsListener
            public final WindowInsetsCompat onApplyWindowInsets(View view, WindowInsetsCompat windowInsetsCompat) {
                WindowInsetsCompat configureView$lambda$0$0;
                configureView$lambda$0$0 = WordsListActivity.configureView$lambda$0$0(ActivityWordsListBinding.this, view, windowInsetsCompat);
                return configureView$lambda$0$0;
            }
        });
        activityWordsListBinding.startButton.setBackground(BackgroundFactory.primaryButton$default(BackgroundFactory.INSTANCE, wordsListActivity, 0.0f, 0.0f, 6, null));
        activityWordsListBinding.startButton.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.wordslist.activity.WordsListActivity$$ExternalSyntheticLambda2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                WordsListActivity.configureView$lambda$0$1(WordsListActivity.this, view);
            }
        });
        activityWordsListBinding.wordsRecyclerView.setLayoutManager(new LinearLayoutManager(wordsListActivity));
        this.wordsListHeaderAdapter = new WordsListHeaderAdapter(new Function0() { // from class: com.lolaspeak.lolaspeak.modules.wordslist.activity.WordsListActivity$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Unit configureView$lambda$0$2;
                configureView$lambda$0$2 = WordsListActivity.configureView$lambda$0$2(ActivityWordsListBinding.this, this);
                return configureView$lambda$0$2;
            }
        }, new Function0() { // from class: com.lolaspeak.lolaspeak.modules.wordslist.activity.WordsListActivity$$ExternalSyntheticLambda4
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Unit configureView$lambda$0$3;
                configureView$lambda$0$3 = WordsListActivity.configureView$lambda$0$3(ActivityWordsListBinding.this, this);
                return configureView$lambda$0$3;
            }
        }, new Function0() { // from class: com.lolaspeak.lolaspeak.modules.wordslist.activity.WordsListActivity$$ExternalSyntheticLambda5
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Unit configureView$lambda$0$4;
                configureView$lambda$0$4 = WordsListActivity.configureView$lambda$0$4(ActivityWordsListBinding.this, this);
                return configureView$lambda$0$4;
            }
        });
        this.wordsListItemAdapter = new WordsListItemAdapter(new Function1() { // from class: com.lolaspeak.lolaspeak.modules.wordslist.activity.WordsListActivity$$ExternalSyntheticLambda6
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit configureView$lambda$0$5;
                configureView$lambda$0$5 = WordsListActivity.configureView$lambda$0$5(ActivityWordsListBinding.this, this, ((Integer) obj).intValue());
                return configureView$lambda$0$5;
            }
        }, new Function0() { // from class: com.lolaspeak.lolaspeak.modules.wordslist.activity.WordsListActivity$$ExternalSyntheticLambda7
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Unit configureView$lambda$0$6;
                configureView$lambda$0$6 = WordsListActivity.configureView$lambda$0$6(ActivityWordsListBinding.this, this);
                return configureView$lambda$0$6;
            }
        }, new Function1() { // from class: com.lolaspeak.lolaspeak.modules.wordslist.activity.WordsListActivity$$ExternalSyntheticLambda8
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit configureView$lambda$0$7;
                configureView$lambda$0$7 = WordsListActivity.configureView$lambda$0$7(ActivityWordsListBinding.this, this, ((Integer) obj).intValue());
                return configureView$lambda$0$7;
            }
        }, new Function1() { // from class: com.lolaspeak.lolaspeak.modules.wordslist.activity.WordsListActivity$$ExternalSyntheticLambda9
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit configureView$lambda$0$8;
                configureView$lambda$0$8 = WordsListActivity.configureView$lambda$0$8(ActivityWordsListBinding.this, this, (WordListItem) obj);
                return configureView$lambda$0$8;
            }
        });
        activityWordsListBinding.wordsRecyclerView.setAdapter(new ConcatAdapter((RecyclerView.Adapter<? extends RecyclerView.ViewHolder>[]) new RecyclerView.Adapter[]{this.wordsListHeaderAdapter, this.wordsListItemAdapter}));
        WordsListActivity wordsListActivity2 = this;
        getSupportFragmentManager().setFragmentResultListener(SortKindSelectorFragment.SORT_RESULT_KEY, wordsListActivity2, new FragmentResultListener() { // from class: com.lolaspeak.lolaspeak.modules.wordslist.activity.WordsListActivity$$ExternalSyntheticLambda10
            @Override // androidx.fragment.app.FragmentResultListener
            public final void onFragmentResult(String str, Bundle bundle) {
                WordsListActivity.configureView$lambda$1(WordsListActivity.this, str, bundle);
            }
        });
        getSupportFragmentManager().setFragmentResultListener(FiveStarRateModal.FIVE_STAR_RATE_MODAL_RESULT_KEY, wordsListActivity2, new FragmentResultListener() { // from class: com.lolaspeak.lolaspeak.modules.wordslist.activity.WordsListActivity$$ExternalSyntheticLambda17
            @Override // androidx.fragment.app.FragmentResultListener
            public final void onFragmentResult(String str, Bundle bundle) {
                WordsListActivity.configureView$lambda$2(WordsListActivity.this, str, bundle);
            }
        });
        getSupportFragmentManager().setFragmentResultListener(DailyWordsWidgetModal.DAILY_WORDS_WIDGET_MODAL_REQUEST_KEY, wordsListActivity2, new FragmentResultListener() { // from class: com.lolaspeak.lolaspeak.modules.wordslist.activity.WordsListActivity$$ExternalSyntheticLambda18
            @Override // androidx.fragment.app.FragmentResultListener
            public final void onFragmentResult(String str, Bundle bundle) {
                WordsListActivity.configureView$lambda$3(WordsListActivity.this, str, bundle);
            }
        });
        getSupportFragmentManager().setFragmentResultListener(WordsUserPackMenuModal.RENAME_RESULT_KEY, wordsListActivity2, new FragmentResultListener() { // from class: com.lolaspeak.lolaspeak.modules.wordslist.activity.WordsListActivity$$ExternalSyntheticLambda19
            @Override // androidx.fragment.app.FragmentResultListener
            public final void onFragmentResult(String str, Bundle bundle) {
                WordsListActivity.configureView$lambda$4(WordsListActivity.this, str, bundle);
            }
        });
        getSupportFragmentManager().setFragmentResultListener(WordsUserPackMenuModal.DELETE_RESULT_KEY, wordsListActivity2, new FragmentResultListener() { // from class: com.lolaspeak.lolaspeak.modules.wordslist.activity.WordsListActivity$$ExternalSyntheticLambda1
            @Override // androidx.fragment.app.FragmentResultListener
            public final void onFragmentResult(String str, Bundle bundle) {
                WordsListActivity.configureView$lambda$5(WordsListActivity.this, str, bundle);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final WindowInsetsCompat configureView$lambda$0$0(ActivityWordsListBinding activityWordsListBinding, View v, WindowInsetsCompat insets) {
        Intrinsics.checkNotNullParameter(v, "v");
        Intrinsics.checkNotNullParameter(insets, "insets");
        Insets insets2 = insets.getInsets(WindowInsetsCompat.Type.systemBars() | WindowInsetsCompat.Type.displayCutout());
        Intrinsics.checkNotNullExpressionValue(insets2, "getInsets(...)");
        SwipeMenuRecyclerView wordsRecyclerView = activityWordsListBinding.wordsRecyclerView;
        Intrinsics.checkNotNullExpressionValue(wordsRecyclerView, "wordsRecyclerView");
        SwipeMenuRecyclerView swipeMenuRecyclerView = wordsRecyclerView;
        swipeMenuRecyclerView.setPadding(swipeMenuRecyclerView.getPaddingLeft(), insets2.top, swipeMenuRecyclerView.getPaddingRight(), swipeMenuRecyclerView.getPaddingBottom());
        ConstraintLayout contentContainer = activityWordsListBinding.contentContainer;
        Intrinsics.checkNotNullExpressionValue(contentContainer, "contentContainer");
        ConstraintLayout constraintLayout = contentContainer;
        constraintLayout.setPadding(constraintLayout.getPaddingLeft(), constraintLayout.getPaddingTop(), constraintLayout.getPaddingRight(), insets2.bottom);
        return insets;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void configureView$lambda$0$1(WordsListActivity wordsListActivity, View view) {
        Intrinsics.checkNotNull(view);
        ViewExtKt.performHapticFeedback(view);
        WordsListInteractorInput wordsListInteractorInput = wordsListActivity.interactor;
        if (wordsListInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            wordsListInteractorInput = null;
        }
        wordsListInteractorInput.requestWordsPractice();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit configureView$lambda$0$2(ActivityWordsListBinding activityWordsListBinding, WordsListActivity wordsListActivity) {
        SwipeMenuRecyclerView wordsRecyclerView = activityWordsListBinding.wordsRecyclerView;
        Intrinsics.checkNotNullExpressionValue(wordsRecyclerView, "wordsRecyclerView");
        ViewExtKt.performHapticFeedback(wordsRecyclerView);
        WordsListInteractorInput wordsListInteractorInput = wordsListActivity.interactor;
        if (wordsListInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            wordsListInteractorInput = null;
        }
        wordsListInteractorInput.close();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit configureView$lambda$0$3(ActivityWordsListBinding activityWordsListBinding, WordsListActivity wordsListActivity) {
        SwipeMenuRecyclerView wordsRecyclerView = activityWordsListBinding.wordsRecyclerView;
        Intrinsics.checkNotNullExpressionValue(wordsRecyclerView, "wordsRecyclerView");
        ViewExtKt.performHapticFeedback(wordsRecyclerView);
        WordsListInteractorInput wordsListInteractorInput = wordsListActivity.interactor;
        if (wordsListInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            wordsListInteractorInput = null;
        }
        wordsListInteractorInput.requestWordsUserPackMenuModal();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit configureView$lambda$0$4(ActivityWordsListBinding activityWordsListBinding, WordsListActivity wordsListActivity) {
        SwipeMenuRecyclerView wordsRecyclerView = activityWordsListBinding.wordsRecyclerView;
        Intrinsics.checkNotNullExpressionValue(wordsRecyclerView, "wordsRecyclerView");
        ViewExtKt.performHapticFeedback(wordsRecyclerView);
        WordsListInteractorInput wordsListInteractorInput = wordsListActivity.interactor;
        if (wordsListInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            wordsListInteractorInput = null;
        }
        wordsListInteractorInput.requestSortModal();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit configureView$lambda$0$5(ActivityWordsListBinding activityWordsListBinding, WordsListActivity wordsListActivity, int i) {
        SwipeMenuRecyclerView wordsRecyclerView = activityWordsListBinding.wordsRecyclerView;
        Intrinsics.checkNotNullExpressionValue(wordsRecyclerView, "wordsRecyclerView");
        ViewExtKt.performHapticFeedback(wordsRecyclerView);
        WordsListInteractorInput wordsListInteractorInput = wordsListActivity.interactor;
        if (wordsListInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            wordsListInteractorInput = null;
        }
        wordsListInteractorInput.requestPlay(i);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit configureView$lambda$0$6(ActivityWordsListBinding activityWordsListBinding, WordsListActivity wordsListActivity) {
        SwipeMenuRecyclerView wordsRecyclerView = activityWordsListBinding.wordsRecyclerView;
        Intrinsics.checkNotNullExpressionValue(wordsRecyclerView, "wordsRecyclerView");
        ViewExtKt.performHapticFeedback(wordsRecyclerView);
        WordsListInteractorInput wordsListInteractorInput = wordsListActivity.interactor;
        if (wordsListInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            wordsListInteractorInput = null;
        }
        wordsListInteractorInput.requestStop();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit configureView$lambda$0$7(ActivityWordsListBinding activityWordsListBinding, WordsListActivity wordsListActivity, int i) {
        SwipeMenuRecyclerView wordsRecyclerView = activityWordsListBinding.wordsRecyclerView;
        Intrinsics.checkNotNullExpressionValue(wordsRecyclerView, "wordsRecyclerView");
        ViewExtKt.performHapticFeedback(wordsRecyclerView);
        WordsListInteractorInput wordsListInteractorInput = wordsListActivity.interactor;
        if (wordsListInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            wordsListInteractorInput = null;
        }
        wordsListInteractorInput.requestDeleteItem(i);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit configureView$lambda$0$8(ActivityWordsListBinding activityWordsListBinding, WordsListActivity wordsListActivity, WordListItem item) {
        Intrinsics.checkNotNullParameter(item, "item");
        SwipeMenuRecyclerView wordsRecyclerView = activityWordsListBinding.wordsRecyclerView;
        Intrinsics.checkNotNullExpressionValue(wordsRecyclerView, "wordsRecyclerView");
        ViewExtKt.performHapticFeedback(wordsRecyclerView);
        WordsListInteractorInput wordsListInteractorInput = wordsListActivity.interactor;
        if (wordsListInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            wordsListInteractorInput = null;
        }
        wordsListInteractorInput.wordItemClicked(item);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void configureView$lambda$1(WordsListActivity wordsListActivity, String str, Bundle bundle) {
        Intrinsics.checkNotNullParameter(str, "<unused var>");
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        Serializable serializable = bundle.getSerializable(SortKindSelectorFragment.SELECTED_SORT_KIND_PARAM);
        WordsListInteractorInput wordsListInteractorInput = null;
        SortKind sortKind = serializable instanceof SortKind ? (SortKind) serializable : null;
        if (sortKind == null) {
            sortKind = SortKind.CREATED_DESC;
        }
        WordsListInteractorInput wordsListInteractorInput2 = wordsListActivity.interactor;
        if (wordsListInteractorInput2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
        } else {
            wordsListInteractorInput = wordsListInteractorInput2;
        }
        wordsListInteractorInput.requestSort(sortKind);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void configureView$lambda$2(WordsListActivity wordsListActivity, String str, Bundle bundle) {
        Intrinsics.checkNotNullParameter(str, "<unused var>");
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        int i = bundle.getInt(FiveStarRateModal.RATE_RESULT_PARAM, 1);
        WordsListInteractorInput wordsListInteractorInput = wordsListActivity.interactor;
        if (wordsListInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            wordsListInteractorInput = null;
        }
        wordsListInteractorInput.sendFiveStarRateResult(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void configureView$lambda$3(WordsListActivity wordsListActivity, String str, Bundle bundle) {
        Intrinsics.checkNotNullParameter(str, "<unused var>");
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        boolean z = bundle.getBoolean(DailyWordsWidgetModal.DAILY_WORDS_WIDGET_MODAL_RESULT_PARAM, false);
        WordsListInteractorInput wordsListInteractorInput = wordsListActivity.interactor;
        WordsListInteractorInput wordsListInteractorInput2 = null;
        if (wordsListInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            wordsListInteractorInput = null;
        }
        wordsListInteractorInput.trackDailyWordsWidgetModalResult(z);
        WordsListInteractorInput wordsListInteractorInput3 = wordsListActivity.interactor;
        if (wordsListInteractorInput3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
        } else {
            wordsListInteractorInput2 = wordsListInteractorInput3;
        }
        wordsListInteractorInput2.showFeedback();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void configureView$lambda$4(WordsListActivity wordsListActivity, String str, Bundle bundle) {
        Intrinsics.checkNotNullParameter(str, "<unused var>");
        Intrinsics.checkNotNullParameter(bundle, "<unused var>");
        WordsListInteractorInput wordsListInteractorInput = wordsListActivity.interactor;
        if (wordsListInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            wordsListInteractorInput = null;
        }
        wordsListInteractorInput.requestRenameCollection();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void configureView$lambda$5(WordsListActivity wordsListActivity, String str, Bundle bundle) {
        Intrinsics.checkNotNullParameter(str, "<unused var>");
        Intrinsics.checkNotNullParameter(bundle, "<unused var>");
        WordsListInteractorInput wordsListInteractorInput = wordsListActivity.interactor;
        if (wordsListInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            wordsListInteractorInput = null;
        }
        wordsListInteractorInput.requestDeleteCollectionAlert();
    }

    @Override // com.lolaspeak.lolaspeak.modules.wordslist.activity.WordsListActivityInput
    public void close() {
        WordsListRouterInput wordsListRouterInput = this.router;
        if (wordsListRouterInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("router");
            wordsListRouterInput = null;
        }
        wordsListRouterInput.close();
    }

    @Override // com.lolaspeak.lolaspeak.modules.wordslist.activity.WordsListActivityInput
    public void displayLoaderState(boolean visible) {
        ActivityWordsListBinding activityWordsListBinding = this.binding;
        if (activityWordsListBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityWordsListBinding = null;
        }
        LinearLayout loader = activityWordsListBinding.loader;
        Intrinsics.checkNotNullExpressionValue(loader, "loader");
        loader.setVisibility(visible ? 0 : 8);
    }

    @Override // com.lolaspeak.lolaspeak.modules.wordslist.activity.WordsListActivityInput
    public void displayWordItems(WordsCollectionKind wordsCollectionKind, String packTitle, String packIcon, String packEmoji, List<WordListItem> items, boolean practiceAvailable, long expiresInMillis, boolean hasWordsAvailableForPractice) {
        Intrinsics.checkNotNullParameter(wordsCollectionKind, "wordsCollectionKind");
        Intrinsics.checkNotNullParameter(packTitle, "packTitle");
        Intrinsics.checkNotNullParameter(packIcon, "packIcon");
        Intrinsics.checkNotNullParameter(packEmoji, "packEmoji");
        Intrinsics.checkNotNullParameter(items, "items");
        ActivityWordsListBinding activityWordsListBinding = this.binding;
        if (activityWordsListBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityWordsListBinding = null;
        }
        if (items.isEmpty()) {
            int i = WhenMappings.$EnumSwitchMapping$0[wordsCollectionKind.ordinal()];
            if (i == 1) {
                activityWordsListBinding.noItemsMessageText.setVisibility(0);
                activityWordsListBinding.noItemsMessageText.setText(R.string.screen_unspeakable_list_learned_empty_title);
                activityWordsListBinding.noItemsMessageText.setCompoundDrawablesRelativeWithIntrinsicBounds(0, R.drawable.ic_words_70, 0, 0);
            } else if (i == 2) {
                activityWordsListBinding.noItemsMessageText.setVisibility(0);
                activityWordsListBinding.noItemsMessageText.setText(R.string.screen_unspeakable_list_inProgress_empty_title);
                activityWordsListBinding.noItemsMessageText.setCompoundDrawablesRelativeWithIntrinsicBounds(0, R.drawable.ic_words_70, 0, 0);
            } else if (i == 3) {
                activityWordsListBinding.noItemsMessageText.setVisibility(0);
                activityWordsListBinding.noItemsMessageText.setText(R.string.screen_favorites_empty_clarification);
                activityWordsListBinding.noItemsMessageText.setCompoundDrawablesRelativeWithIntrinsicBounds(0, R.drawable.ic_favorites_add_white_70, 0, 0);
            } else if (i == 4) {
                activityWordsListBinding.noItemsMessageText.setVisibility(0);
                activityWordsListBinding.noItemsMessageText.setText(R.string.words_collections_empty_clarification);
                activityWordsListBinding.noItemsMessageText.setCompoundDrawablesRelativeWithIntrinsicBounds(0, R.drawable.ic_collection_add_white_70, 0, 0);
            } else {
                activityWordsListBinding.noItemsMessageText.setVisibility(8);
                activityWordsListBinding.noItemsMessageText.setText("");
            }
        } else {
            activityWordsListBinding.noItemsMessageText.setVisibility(8);
        }
        if (hasWordsAvailableForPractice) {
            activityWordsListBinding.startButton.setVisibility(0);
            updateStartButtonAppearance(practiceAvailable, expiresInMillis);
        } else {
            activityWordsListBinding.startButton.setVisibility(8);
            activityWordsListBinding.wordsTimerTextView.setVisibility(8);
            this.wordsTimer.stop();
        }
        WordsListHeaderAdapter wordsListHeaderAdapter = this.wordsListHeaderAdapter;
        if (wordsListHeaderAdapter != null) {
            wordsListHeaderAdapter.updateData(wordsCollectionKind, packTitle, packIcon, packEmoji, items.size());
        }
        WordsListItemAdapter wordsListItemAdapter = this.wordsListItemAdapter;
        if (wordsListItemAdapter != null) {
            wordsListItemAdapter.submitList(items);
        }
    }

    private final void updateStartButtonAppearance(boolean practiceAvailable, long expiresInMillis) {
        final ActivityWordsListBinding activityWordsListBinding = this.binding;
        if (activityWordsListBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityWordsListBinding = null;
        }
        if (practiceAvailable) {
            activityWordsListBinding.startButtonText.setText(R.string.personalizing_button_start);
            activityWordsListBinding.startButtonLockIcon.setVisibility(8);
            activityWordsListBinding.wordsTimerTextView.setVisibility(8);
            this.wordsTimer.stop();
            return;
        }
        activityWordsListBinding.startButtonLockIcon.setVisibility(0);
        activityWordsListBinding.startButtonText.setText(R.string.screen_journey_unlock);
        activityWordsListBinding.wordsTimerTextView.setVisibility(0);
        this.wordsTimer.setOnFinishListener(new Function0() { // from class: com.lolaspeak.lolaspeak.modules.wordslist.activity.WordsListActivity$$ExternalSyntheticLambda12
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Unit updateStartButtonAppearance$lambda$0$0;
                updateStartButtonAppearance$lambda$0$0 = WordsListActivity.updateStartButtonAppearance$lambda$0$0(WordsListActivity.this);
                return updateStartButtonAppearance$lambda$0$0;
            }
        });
        this.wordsTimer.setOnTickListener(new Function4() { // from class: com.lolaspeak.lolaspeak.modules.wordslist.activity.WordsListActivity$$ExternalSyntheticLambda13
            @Override // kotlin.jvm.functions.Function4
            public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                Unit updateStartButtonAppearance$lambda$0$1;
                updateStartButtonAppearance$lambda$0$1 = WordsListActivity.updateStartButtonAppearance$lambda$0$1(WordsListActivity.this, activityWordsListBinding, (String) obj, (String) obj2, (String) obj3, ((Boolean) obj4).booleanValue());
                return updateStartButtonAppearance$lambda$0$1;
            }
        });
        this.wordsTimer.start(expiresInMillis, 0L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit updateStartButtonAppearance$lambda$0$0(WordsListActivity wordsListActivity) {
        WordsListInteractorInput wordsListInteractorInput = wordsListActivity.interactor;
        if (wordsListInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            wordsListInteractorInput = null;
        }
        wordsListInteractorInput.wordsTimerFinished();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit updateStartButtonAppearance$lambda$0$1(WordsListActivity wordsListActivity, ActivityWordsListBinding activityWordsListBinding, String hours, String minutes, String seconds, boolean z) {
        Intrinsics.checkNotNullParameter(hours, "hours");
        Intrinsics.checkNotNullParameter(minutes, "minutes");
        Intrinsics.checkNotNullParameter(seconds, "seconds");
        String string = wordsListActivity.getString(R.string.words_collections_adding_collection_practice_locked, new Object[]{hours + Constants.SUBS_ID_BASE_PLAN_ID_SEPARATOR + minutes + Constants.SUBS_ID_BASE_PLAN_ID_SEPARATOR + seconds});
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        activityWordsListBinding.wordsTimerTextView.setText(string);
        return Unit.INSTANCE;
    }

    @Override // com.lolaspeak.lolaspeak.modules.wordslist.activity.WordsListActivityInput
    public void displayItemUpdate(List<WordListItem> items) {
        Intrinsics.checkNotNullParameter(items, "items");
        ActivityWordsListBinding activityWordsListBinding = null;
        if (items.isEmpty()) {
            ActivityWordsListBinding activityWordsListBinding2 = this.binding;
            if (activityWordsListBinding2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                activityWordsListBinding = activityWordsListBinding2;
            }
            activityWordsListBinding.noItemsMessageText.setVisibility(0);
        } else {
            ActivityWordsListBinding activityWordsListBinding3 = this.binding;
            if (activityWordsListBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                activityWordsListBinding = activityWordsListBinding3;
            }
            activityWordsListBinding.noItemsMessageText.setVisibility(8);
        }
        WordsListItemAdapter wordsListItemAdapter = this.wordsListItemAdapter;
        if (wordsListItemAdapter != null) {
            wordsListItemAdapter.submitList(items);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.wordslist.activity.WordsListActivityInput
    public void displayStop() {
        ExoPlayer exoPlayer = this.wordAudioPlayer;
        if (exoPlayer != null) {
            exoPlayer.stop();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.wordslist.activity.WordsListActivityInput
    public void displaySortModal(List<SortKindItem> sortOptions) {
        Intrinsics.checkNotNullParameter(sortOptions, "sortOptions");
        WordsListRouterInput wordsListRouterInput = this.router;
        if (wordsListRouterInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("router");
            wordsListRouterInput = null;
        }
        wordsListRouterInput.openSortModal(sortOptions);
    }

    @Override // com.lolaspeak.lolaspeak.modules.wordslist.activity.WordsListActivityInput
    public void displayWordsPractice(WordsCollectionKind wordsCollectionKind, List<Integer> selectedWords, int packId, String difficulty, int wordsCount) {
        Intrinsics.checkNotNullParameter(wordsCollectionKind, "wordsCollectionKind");
        Intrinsics.checkNotNullParameter(selectedWords, "selectedWords");
        Intrinsics.checkNotNullParameter(difficulty, "difficulty");
        WordsListRouterInput wordsListRouterInput = this.router;
        if (wordsListRouterInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("router");
            wordsListRouterInput = null;
        }
        wordsListRouterInput.openWordsPractice(this.wordsPracticeResultLauncher, wordsCollectionKind, selectedWords, packId, difficulty, wordsCount);
    }

    @Override // com.lolaspeak.lolaspeak.modules.wordslist.activity.WordsListActivityInput
    public void displayFiveStarRateModal() {
        WordsListRouterInput wordsListRouterInput = this.router;
        if (wordsListRouterInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("router");
            wordsListRouterInput = null;
        }
        wordsListRouterInput.openFiveStarRateModal();
    }

    @Override // com.lolaspeak.lolaspeak.modules.wordslist.activity.WordsListActivityInput
    public void displayFirstWordsFeedbackModal(int packId) {
        WordsListRouterInput wordsListRouterInput = this.router;
        if (wordsListRouterInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("router");
            wordsListRouterInput = null;
        }
        wordsListRouterInput.openFirstWordsFeedbackModal(packId);
    }

    @Override // com.lolaspeak.lolaspeak.modules.wordslist.activity.WordsListActivityInput
    public void displayDailyWordsWidgetModal() {
        WordsListRouterInput wordsListRouterInput = this.router;
        if (wordsListRouterInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("router");
            wordsListRouterInput = null;
        }
        wordsListRouterInput.openDailyWordsWidgetModal();
    }

    @Override // com.lolaspeak.lolaspeak.modules.wordslist.activity.WordsListActivityInput
    public void displayWordsListReviewButtonTooltip() {
        WordsListActivity wordsListActivity = this;
        WordsListActivity wordsListActivity2 = this;
        ActivityWordsListBinding activityWordsListBinding = this.binding;
        if (activityWordsListBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityWordsListBinding = null;
        }
        LinearLayout startButton = activityWordsListBinding.startButton;
        Intrinsics.checkNotNullExpressionValue(startButton, "startButton");
        new ModalTextTooltip(wordsListActivity, wordsListActivity2, startButton, BalloonAlign.TOP, -2, ModalTextTooltip.HighlightShape.ROUND_RECT, ModalTextTooltip.AnchorActionType.CLICK, R.string.words_tooltip_in_progress_review).show();
    }

    @Override // com.lolaspeak.lolaspeak.modules.wordslist.activity.WordsListActivityInput
    public void displayWordInReviewHint() {
        WordsListRouterInput wordsListRouterInput = this.router;
        if (wordsListRouterInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("router");
            wordsListRouterInput = null;
        }
        wordsListRouterInput.openWordInReviewHint();
    }

    @Override // com.lolaspeak.lolaspeak.modules.wordslist.activity.WordsListActivityInput
    public void displayWordsUserPackMenuModal() {
        WordsListRouterInput wordsListRouterInput = this.router;
        if (wordsListRouterInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("router");
            wordsListRouterInput = null;
        }
        wordsListRouterInput.openWordsUserPackMenuModal();
    }

    @Override // com.lolaspeak.lolaspeak.modules.wordslist.activity.WordsListActivityInput
    public void displayDeleteCollectionAlert(String packTitle) {
        Intrinsics.checkNotNullParameter(packTitle, "packTitle");
        String string = getString(R.string.words_collections_adding_collection_remove_with_name_title, new Object[]{packTitle});
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        String string2 = getString(R.string.words_collections_adding_collection_remove_with_name_description, new Object[]{packTitle});
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        AlertDialog create = new AlertDialog.Builder(this, R.style.Dialog).setTitle(string).setMessage(string2).setCancelable(false).setPositiveButton(R.string.common_delete, new DialogInterface.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.wordslist.activity.WordsListActivity$$ExternalSyntheticLambda14
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                WordsListActivity.displayDeleteCollectionAlert$lambda$0(WordsListActivity.this, dialogInterface, i);
            }
        }).setNegativeButton(R.string.common_cancel, new DialogInterface.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.wordslist.activity.WordsListActivity$$ExternalSyntheticLambda15
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                WordsListActivity.displayDeleteCollectionAlert$lambda$1(dialogInterface, i);
            }
        }).create();
        Intrinsics.checkNotNullExpressionValue(create, "create(...)");
        create.show();
        Button button = create.getButton(-2);
        button.setTextColor(getColor(R.color.warnings_blue));
        Intrinsics.checkNotNull(button);
        Button button2 = button;
        ViewGroup.LayoutParams layoutParams = button2.getLayoutParams();
        if (layoutParams != null) {
            LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) layoutParams;
            layoutParams2.gravity = 17;
            button2.setLayoutParams(layoutParams2);
            Button button3 = create.getButton(-1);
            button3.setTextColor(getColor(R.color.warnings_red));
            Intrinsics.checkNotNull(button3);
            Button button4 = button3;
            ViewGroup.LayoutParams layoutParams3 = button4.getLayoutParams();
            if (layoutParams3 != null) {
                LinearLayout.LayoutParams layoutParams4 = (LinearLayout.LayoutParams) layoutParams3;
                layoutParams4.gravity = 17;
                button4.setLayoutParams(layoutParams4);
                return;
            }
            throw new NullPointerException("null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
        }
        throw new NullPointerException("null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void displayDeleteCollectionAlert$lambda$0(WordsListActivity wordsListActivity, DialogInterface dialogInterface, int i) {
        WordsListInteractorInput wordsListInteractorInput = wordsListActivity.interactor;
        if (wordsListInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            wordsListInteractorInput = null;
        }
        wordsListInteractorInput.requestDeleteCollection();
    }

    @Override // com.lolaspeak.lolaspeak.modules.wordslist.activity.WordsListActivityInput
    public void displayRenameCollection(int packId, String packTitle, String packEmoji) {
        Intrinsics.checkNotNullParameter(packTitle, "packTitle");
        Intrinsics.checkNotNullParameter(packEmoji, "packEmoji");
        WordsListRouterInput wordsListRouterInput = this.router;
        if (wordsListRouterInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("router");
            wordsListRouterInput = null;
        }
        wordsListRouterInput.openRenameCollection(this.wordsCollectionDataLauncher, packId, packTitle, packEmoji);
    }

    @Override // com.lolaspeak.lolaspeak.modules.wordslist.activity.WordsListActivityInput
    public void displayPaywall() {
        WordsListRouterInput wordsListRouterInput = this.router;
        if (wordsListRouterInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("router");
            wordsListRouterInput = null;
        }
        wordsListRouterInput.openPaywall();
    }

    @Override // com.lolaspeak.lolaspeak.modules.wordslist.activity.WordsListActivityInput
    public void displayWinbackOffer() {
        WordsListRouterInput wordsListRouterInput = this.router;
        if (wordsListRouterInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("router");
            wordsListRouterInput = null;
        }
        wordsListRouterInput.openWinbackOffer();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        ExoPlayer exoPlayer = this.wordAudioPlayer;
        if (exoPlayer != null) {
            exoPlayer.stop();
        }
        ExoPlayer exoPlayer2 = this.wordAudioPlayer;
        if (exoPlayer2 != null) {
            exoPlayer2.release();
        }
        this.wordAudioPlayer = null;
        this.wordsTimer.stop();
    }

    @Override // com.lolaspeak.lolaspeak.modules.wordslist.activity.WordsListActivityInput
    public void displayPlay(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        MediaItem fromUri = MediaItem.fromUri(Uri.parse(text));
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
