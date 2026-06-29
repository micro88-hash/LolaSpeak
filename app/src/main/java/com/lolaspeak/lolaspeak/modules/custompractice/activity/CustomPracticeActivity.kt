package com.lolaspeak.lolaspeak.modules.custompractice.activity;

import android.animation.ValueAnimator;
import android.content.Intent;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.activity.result.ActivityResult;
import androidx.activity.result.ActivityResultCallback;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.content.res.AppCompatResources;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.graphics.Insets;
import androidx.core.view.OnApplyWindowInsetsListener;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.lolaspeak.lolaspeak.R;
import com.lolaspeak.lolaspeak.components.CustomTabLayout;
import com.lolaspeak.lolaspeak.components.DashedCircularProgressView;
import com.lolaspeak.lolaspeak.components.LocalizedActivity;
import com.lolaspeak.lolaspeak.components.RecyclerViewSpacerItemDecoration;
import com.lolaspeak.lolaspeak.components.ShimmerLayout;
import com.lolaspeak.lolaspeak.databinding.ActivityCustomPracticeBinding;
import com.lolaspeak.lolaspeak.extensions.ViewExtKt;
import com.lolaspeak.lolaspeak.helpers.BackgroundFactory;
import com.lolaspeak.lolaspeak.helpers.UIHelper;
import com.lolaspeak.lolaspeak.modules.custompractice.CustomPracticeConfigurator;
import com.lolaspeak.lolaspeak.modules.custompractice.adapters.SearchHistoryItemAdapter;
import com.lolaspeak.lolaspeak.modules.custompractice.adapters.SearchPromptItemAdapter;
import com.lolaspeak.lolaspeak.modules.custompractice.interactor.CustomPracticeInteractorInput;
import com.lolaspeak.lolaspeak.modules.custompractice.model.AiContentDisplayData;
import com.lolaspeak.lolaspeak.modules.custompractice.model.AiContentType;
import com.lolaspeak.lolaspeak.modules.custompractice.model.AiTabLayoutItemType;
import com.lolaspeak.lolaspeak.modules.custompractice.model.SearchHistoryItem;
import com.lolaspeak.lolaspeak.modules.custompractice.model.SearchPromptItem;
import com.lolaspeak.lolaspeak.modules.custompractice.router.CustomPracticeRouterInput;
import com.lolaspeak.lolaspeak.networking.DownloadImageTask;
import com.lolaspeak.lolaspeak.networking.model.grammar.GrammarNextPractice;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: CustomPracticeActivity.kt */
@Metadata(d1 = {"\u0000\u0084\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0011\u0018\u0000 Q2\u00020\u00012\u00020\u0002:\u0001QB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0012\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aH\u0014J\u0016\u0010\u001b\u001a\u00020\u00182\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bJ\b\u0010\u001c\u001a\u00020\u0018H\u0002J\b\u0010\u001d\u001a\u00020\u0018H\u0016J\u0016\u0010\u001e\u001a\u00020\u00182\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020!0 H\u0016J\b\u0010\"\u001a\u00020\u0018H\u0016J\b\u0010#\u001a\u00020\u0018H\u0016J\u0018\u0010$\u001a\u00020\u00182\u0006\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020(H\u0016J\u0010\u0010)\u001a\u00020\u00182\u0006\u0010*\u001a\u00020&H\u0016J\u0010\u0010+\u001a\u00020\u00182\u0006\u0010*\u001a\u00020&H\u0016J\u0010\u0010,\u001a\u00020\u00182\u0006\u0010-\u001a\u00020&H\u0016J\u0016\u0010.\u001a\u00020\u00182\f\u0010/\u001a\b\u0012\u0004\u0012\u00020&0 H\u0016J\u0010\u00100\u001a\u00020\u00182\u0006\u0010*\u001a\u00020&H\u0016J\u0010\u00101\u001a\u00020\u00182\u0006\u00102\u001a\u000203H\u0016J\u0018\u00104\u001a\u00020\u00182\u0006\u00105\u001a\u0002062\u0006\u00107\u001a\u000203H\u0016J\u0018\u00108\u001a\u00020\u00182\u0006\u00102\u001a\u0002032\u0006\u00109\u001a\u000203H\u0016J\u0010\u0010:\u001a\u00020\u00182\u0006\u00102\u001a\u000203H\u0016J\u0010\u0010;\u001a\u00020\u00182\u0006\u0010<\u001a\u00020=H\u0016J\u0010\u0010>\u001a\u00020\u00182\u0006\u0010<\u001a\u00020=H\u0016J\u0016\u0010?\u001a\u00020\u00182\f\u0010@\u001a\b\u0012\u0004\u0012\u00020A0 H\u0016J\u0016\u0010B\u001a\u00020\u00182\f\u0010@\u001a\b\u0012\u0004\u0012\u00020A0 H\u0016J\u0010\u0010C\u001a\u00020\u00182\u0006\u0010D\u001a\u00020(H\u0016J\u0010\u0010E\u001a\u00020\u00182\u0006\u00102\u001a\u000203H\u0016J\u0010\u0010F\u001a\u00020\u00182\u0006\u0010G\u001a\u00020(H\u0016J\b\u0010H\u001a\u00020\u0018H\u0016J\b\u0010I\u001a\u00020\u0018H\u0016J\u0010\u0010J\u001a\u00020\u00182\u0006\u00102\u001a\u000203H\u0016J\u0010\u0010K\u001a\u00020\u00182\u0006\u00102\u001a\u000203H\u0016J\u0010\u0010L\u001a\u00020\u00182\u0006\u00102\u001a\u000203H\u0016J\u0010\u0010M\u001a\u00020\u00182\u0006\u00102\u001a\u000203H\u0016J\u0010\u0010N\u001a\u00020\u00182\u0006\u00102\u001a\u000203H\u0016J\u0010\u0010O\u001a\u00020\u00182\u0006\u00102\u001a\u000203H\u0016J\u0010\u0010P\u001a\u00020\u00182\u0006\u00102\u001a\u000203H\u0016R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u000eX\u0082.¢\u0006\u0002\n\u0000R\u001c\u0010\u0010\u001a\u0010\u0012\f\u0012\n \u0013*\u0004\u0018\u00010\u00120\u00120\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\u0014\u001a\u0010\u0012\f\u0012\n \u0013*\u0004\u0018\u00010\u00120\u00120\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\u0015\u001a\u0010\u0012\f\u0012\n \u0013*\u0004\u0018\u00010\u00120\u00120\u0011X\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\u0016\u001a\u0010\u0012\f\u0012\n \u0013*\u0004\u0018\u00010\u00120\u00120\u0011X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006R"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/custompractice/activity/CustomPracticeActivity;", "Lcom/lolaspeak/lolaspeak/components/LocalizedActivity;", "Lcom/lolaspeak/lolaspeak/modules/custompractice/activity/CustomPracticeActivityInput;", "<init>", "()V", "interactor", "Lcom/lolaspeak/lolaspeak/modules/custompractice/interactor/CustomPracticeInteractorInput;", "router", "Lcom/lolaspeak/lolaspeak/modules/custompractice/router/CustomPracticeRouterInput;", "binding", "Lcom/lolaspeak/lolaspeak/databinding/ActivityCustomPracticeBinding;", "searchHistoryItemAdapter", "Lcom/lolaspeak/lolaspeak/modules/custompractice/adapters/SearchHistoryItemAdapter;", "promptsTopAdapter", "Lcom/lolaspeak/lolaspeak/modules/custompractice/adapters/SearchPromptItemAdapter;", "promptsBottomAdapter", "practiceResultLauncher", "Landroidx/activity/result/ActivityResultLauncher;", "Landroid/content/Intent;", "kotlin.jvm.PlatformType", "grammarExerciseResultLauncher", "wordsToLearnResultLauncher", "paywallResultLauncher", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "configure", "configureView", "close", "displayHistoryItems", "historyItems", "", "Lcom/lolaspeak/lolaspeak/modules/custompractice/model/SearchHistoryItem;", "displayPaywall", "displayWinbackOffer", "displayChatPractice", "chatId", "", "chatDifficulty", "", "displayGrammarExercise", "aiContentId", "displayGrammarSpeaking", "displayPhrasePack", "packId", "displayWordsPractice", "selectedWords", "displayWordsToLearn", "displaySkeletonVisibility", "show", "", "displayGeneratedAiContentData", "data", "Lcom/lolaspeak/lolaspeak/modules/custompractice/model/AiContentDisplayData;", "available", "displayGeneratedAiContentVisibility", "animate", "displaySendButtonVisibility", "displaySearchTypeIcon", "type", "Lcom/lolaspeak/lolaspeak/modules/custompractice/model/AiTabLayoutItemType;", "displaySearchTypeTab", "displayTopPromptItems", "items", "Lcom/lolaspeak/lolaspeak/modules/custompractice/model/SearchPromptItem;", "displayBottomPromptItems", "displaySearchText", "text", "displayNotFoundVisibility", "displaySearchNotFoundText", "searchTerm", "displayShowKeyboard", "displayHideKeyboard", "displayHistoryButtonVisibility", "displayHistoryItemsVisibility", "displayTopPromptsVisibility", "displayBottomPromptsVisibility", "displaySearchTypeVisibility", "displaySearchErrorState", "displayClearButtonVisibility", "Companion", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class CustomPracticeActivity extends LocalizedActivity implements CustomPracticeActivityInput {
    public static final String SEARCH_TEXT_EXTRA = "SEARCH_TEXT_EXTRA";
    public static final String SELECTED_TAB_EXTRA = "SELECTED_TAB_EXTRA";
    private ActivityCustomPracticeBinding binding;
    private final ActivityResultLauncher<Intent> grammarExerciseResultLauncher;
    private CustomPracticeInteractorInput interactor;
    private final ActivityResultLauncher<Intent> paywallResultLauncher;
    private final ActivityResultLauncher<Intent> practiceResultLauncher;
    private SearchPromptItemAdapter promptsBottomAdapter;
    private SearchPromptItemAdapter promptsTopAdapter;
    private CustomPracticeRouterInput router;
    private SearchHistoryItemAdapter searchHistoryItemAdapter;
    private final ActivityResultLauncher<Intent> wordsToLearnResultLauncher;

    public CustomPracticeActivity() {
        ActivityResultLauncher<Intent> registerForActivityResult = registerForActivityResult(new ActivityResultContracts.StartActivityForResult(), new ActivityResultCallback() { // from class: com.lolaspeak.lolaspeak.modules.custompractice.activity.CustomPracticeActivity$$ExternalSyntheticLambda13
            @Override // androidx.activity.result.ActivityResultCallback
            public final void onActivityResult(Object obj) {
                CustomPracticeActivity.practiceResultLauncher$lambda$0(CustomPracticeActivity.this, (ActivityResult) obj);
            }
        });
        Intrinsics.checkNotNullExpressionValue(registerForActivityResult, "registerForActivityResult(...)");
        this.practiceResultLauncher = registerForActivityResult;
        ActivityResultLauncher<Intent> registerForActivityResult2 = registerForActivityResult(new ActivityResultContracts.StartActivityForResult(), new ActivityResultCallback() { // from class: com.lolaspeak.lolaspeak.modules.custompractice.activity.CustomPracticeActivity$$ExternalSyntheticLambda14
            @Override // androidx.activity.result.ActivityResultCallback
            public final void onActivityResult(Object obj) {
                CustomPracticeActivity.grammarExerciseResultLauncher$lambda$0(CustomPracticeActivity.this, (ActivityResult) obj);
            }
        });
        Intrinsics.checkNotNullExpressionValue(registerForActivityResult2, "registerForActivityResult(...)");
        this.grammarExerciseResultLauncher = registerForActivityResult2;
        ActivityResultLauncher<Intent> registerForActivityResult3 = registerForActivityResult(new ActivityResultContracts.StartActivityForResult(), new ActivityResultCallback() { // from class: com.lolaspeak.lolaspeak.modules.custompractice.activity.CustomPracticeActivity$$ExternalSyntheticLambda15
            @Override // androidx.activity.result.ActivityResultCallback
            public final void onActivityResult(Object obj) {
                CustomPracticeActivity.wordsToLearnResultLauncher$lambda$0(CustomPracticeActivity.this, (ActivityResult) obj);
            }
        });
        Intrinsics.checkNotNullExpressionValue(registerForActivityResult3, "registerForActivityResult(...)");
        this.wordsToLearnResultLauncher = registerForActivityResult3;
        ActivityResultLauncher<Intent> registerForActivityResult4 = registerForActivityResult(new ActivityResultContracts.StartActivityForResult(), new ActivityResultCallback() { // from class: com.lolaspeak.lolaspeak.modules.custompractice.activity.CustomPracticeActivity$$ExternalSyntheticLambda16
            @Override // androidx.activity.result.ActivityResultCallback
            public final void onActivityResult(Object obj) {
                CustomPracticeActivity.paywallResultLauncher$lambda$0(CustomPracticeActivity.this, (ActivityResult) obj);
            }
        });
        Intrinsics.checkNotNullExpressionValue(registerForActivityResult4, "registerForActivityResult(...)");
        this.paywallResultLauncher = registerForActivityResult4;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void practiceResultLauncher$lambda$0(CustomPracticeActivity customPracticeActivity, ActivityResult activityResult) {
        CustomPracticeInteractorInput customPracticeInteractorInput = customPracticeActivity.interactor;
        if (customPracticeInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            customPracticeInteractorInput = null;
        }
        customPracticeInteractorInput.requestCurrentPageUpdate();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void grammarExerciseResultLauncher$lambda$0(CustomPracticeActivity customPracticeActivity, ActivityResult activityResult) {
        CustomPracticeInteractorInput customPracticeInteractorInput = null;
        if (activityResult.getResultCode() == -1 && activityResult.getData() != null) {
            Intent data = activityResult.getData();
            Intrinsics.checkNotNull(data);
            Parcelable parcelableExtra = data.getParcelableExtra("NEXT_PRACTICE_EXTRA");
            GrammarNextPractice grammarNextPractice = parcelableExtra instanceof GrammarNextPractice ? (GrammarNextPractice) parcelableExtra : null;
            if (grammarNextPractice != null) {
                CustomPracticeInteractorInput customPracticeInteractorInput2 = customPracticeActivity.interactor;
                if (customPracticeInteractorInput2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("interactor");
                } else {
                    customPracticeInteractorInput = customPracticeInteractorInput2;
                }
                customPracticeInteractorInput.requestGrammarNextPractice(grammarNextPractice);
                return;
            }
            CustomPracticeInteractorInput customPracticeInteractorInput3 = customPracticeActivity.interactor;
            if (customPracticeInteractorInput3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("interactor");
            } else {
                customPracticeInteractorInput = customPracticeInteractorInput3;
            }
            customPracticeInteractorInput.requestCurrentPageUpdate();
            return;
        }
        CustomPracticeInteractorInput customPracticeInteractorInput4 = customPracticeActivity.interactor;
        if (customPracticeInteractorInput4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
        } else {
            customPracticeInteractorInput = customPracticeInteractorInput4;
        }
        customPracticeInteractorInput.requestCurrentPageUpdate();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void wordsToLearnResultLauncher$lambda$0(CustomPracticeActivity customPracticeActivity, ActivityResult activityResult) {
        if (activityResult.getResultCode() != -1 || activityResult.getData() == null) {
            return;
        }
        Intent data = activityResult.getData();
        Intrinsics.checkNotNull(data);
        int[] intArrayExtra = data.getIntArrayExtra("WORDS_TO_LEARN_EXTRA");
        if (intArrayExtra != null) {
            if (intArrayExtra.length == 0) {
                return;
            }
            List<Integer> list = ArraysKt.toList(intArrayExtra);
            CustomPracticeInteractorInput customPracticeInteractorInput = customPracticeActivity.interactor;
            if (customPracticeInteractorInput == null) {
                Intrinsics.throwUninitializedPropertyAccessException("interactor");
                customPracticeInteractorInput = null;
            }
            customPracticeInteractorInput.requestSelectedWordsPractice(list);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void paywallResultLauncher$lambda$0(CustomPracticeActivity customPracticeActivity, ActivityResult activityResult) {
        CustomPracticeInteractorInput customPracticeInteractorInput = customPracticeActivity.interactor;
        if (customPracticeInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            customPracticeInteractorInput = null;
        }
        customPracticeInteractorInput.updateAfterPaywall();
    }

    @Override // com.lolaspeak.lolaspeak.components.LocalizedActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ActivityCustomPracticeBinding inflate = ActivityCustomPracticeBinding.inflate(getLayoutInflater());
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        this.binding = inflate;
        CustomPracticeInteractorInput customPracticeInteractorInput = null;
        if (inflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            inflate = null;
        }
        setContentView(inflate.getRoot());
        CustomPracticeConfigurator.INSTANCE.configure(this);
        configureView();
        CustomPracticeInteractorInput customPracticeInteractorInput2 = this.interactor;
        if (customPracticeInteractorInput2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
        } else {
            customPracticeInteractorInput = customPracticeInteractorInput2;
        }
        customPracticeInteractorInput.initialize();
    }

    public final void configure(CustomPracticeInteractorInput interactor, CustomPracticeRouterInput router) {
        Intrinsics.checkNotNullParameter(interactor, "interactor");
        Intrinsics.checkNotNullParameter(router, "router");
        this.interactor = interactor;
        this.router = router;
    }

    private final void configureView() {
        final ActivityCustomPracticeBinding activityCustomPracticeBinding;
        CustomPracticeActivity customPracticeActivity = this;
        final int dip2px = UIHelper.dip2px(customPracticeActivity, 6.0f);
        final int dip2px2 = UIHelper.dip2px(customPracticeActivity, 24.0f);
        final int dip2px3 = UIHelper.dip2px(customPracticeActivity, 48.0f);
        ActivityCustomPracticeBinding activityCustomPracticeBinding2 = this.binding;
        SearchPromptItemAdapter searchPromptItemAdapter = null;
        if (activityCustomPracticeBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityCustomPracticeBinding = null;
        } else {
            activityCustomPracticeBinding = activityCustomPracticeBinding2;
        }
        View decorView = getWindow().getDecorView();
        OnApplyWindowInsetsListener onApplyWindowInsetsListener = new OnApplyWindowInsetsListener() { // from class: com.lolaspeak.lolaspeak.modules.custompractice.activity.CustomPracticeActivity$$ExternalSyntheticLambda20
            @Override // androidx.core.view.OnApplyWindowInsetsListener
            public final WindowInsetsCompat onApplyWindowInsets(View view, WindowInsetsCompat windowInsetsCompat) {
                WindowInsetsCompat configureView$lambda$0$0;
                configureView$lambda$0$0 = CustomPracticeActivity.configureView$lambda$0$0(ActivityCustomPracticeBinding.this, dip2px3, dip2px2, this, dip2px, view, windowInsetsCompat);
                return configureView$lambda$0$0;
            }
        };
        final ActivityCustomPracticeBinding activityCustomPracticeBinding3 = activityCustomPracticeBinding;
        ViewCompat.setOnApplyWindowInsetsListener(decorView, onApplyWindowInsetsListener);
        activityCustomPracticeBinding3.closeButton.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.custompractice.activity.CustomPracticeActivity$$ExternalSyntheticLambda3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                CustomPracticeActivity.configureView$lambda$0$1(CustomPracticeActivity.this, view);
            }
        });
        activityCustomPracticeBinding3.historyButton.setBackground(BackgroundFactory.INSTANCE.greenButton(customPracticeActivity, 16.0f, 1.0f));
        activityCustomPracticeBinding3.historyButton.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.custompractice.activity.CustomPracticeActivity$$ExternalSyntheticLambda4
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                CustomPracticeActivity.configureView$lambda$0$2(CustomPracticeActivity.this, view);
            }
        });
        activityCustomPracticeBinding3.startGeneratedAiContentButton.setBackground(BackgroundFactory.primaryButton$default(BackgroundFactory.INSTANCE, customPracticeActivity, 0.0f, 0.0f, 6, null));
        activityCustomPracticeBinding3.generatedAiContentClickableArea.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.custompractice.activity.CustomPracticeActivity$$ExternalSyntheticLambda5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                CustomPracticeActivity.configureView$lambda$0$3(CustomPracticeActivity.this, view);
            }
        });
        activityCustomPracticeBinding3.startGeneratedAiContentButton.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.custompractice.activity.CustomPracticeActivity$$ExternalSyntheticLambda6
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                CustomPracticeActivity.configureView$lambda$0$4(CustomPracticeActivity.this, view);
            }
        });
        activityCustomPracticeBinding3.searchTextInput.addTextChangedListener(new TextWatcher() { // from class: com.lolaspeak.lolaspeak.modules.custompractice.activity.CustomPracticeActivity$configureView$1$6
            @Override // android.text.TextWatcher
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {
            }

            @Override // android.text.TextWatcher
            public void onTextChanged(CharSequence s, int start, int before, int count) {
            }

            @Override // android.text.TextWatcher
            public void afterTextChanged(Editable s) {
                CustomPracticeInteractorInput customPracticeInteractorInput;
                String str;
                customPracticeInteractorInput = CustomPracticeActivity.this.interactor;
                if (customPracticeInteractorInput == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("interactor");
                    customPracticeInteractorInput = null;
                }
                if (s == null || (str = s.toString()) == null) {
                    str = "";
                }
                customPracticeInteractorInput.searchTextChanged(str);
            }
        });
        activityCustomPracticeBinding3.searchTextInput.setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: com.lolaspeak.lolaspeak.modules.custompractice.activity.CustomPracticeActivity$$ExternalSyntheticLambda7
            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
                boolean configureView$lambda$0$5;
                configureView$lambda$0$5 = CustomPracticeActivity.configureView$lambda$0$5(CustomPracticeActivity.this, activityCustomPracticeBinding3, textView, i, keyEvent);
                return configureView$lambda$0$5;
            }
        });
        activityCustomPracticeBinding3.sendRequestButton.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.custompractice.activity.CustomPracticeActivity$$ExternalSyntheticLambda8
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                CustomPracticeActivity.configureView$lambda$0$6(CustomPracticeActivity.this, activityCustomPracticeBinding3, view);
            }
        });
        activityCustomPracticeBinding3.clearTextButton.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.custompractice.activity.CustomPracticeActivity$$ExternalSyntheticLambda9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                CustomPracticeActivity.configureView$lambda$0$7(CustomPracticeActivity.this, view);
            }
        });
        activityCustomPracticeBinding3.searchTypeTabLayout.setOnTabSelectedListener(new Function2() { // from class: com.lolaspeak.lolaspeak.modules.custompractice.activity.CustomPracticeActivity$$ExternalSyntheticLambda10
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                Unit configureView$lambda$0$8;
                configureView$lambda$0$8 = CustomPracticeActivity.configureView$lambda$0$8(ActivityCustomPracticeBinding.this, this, ((Integer) obj).intValue(), (CustomTabLayout.TabItem) obj2);
                return configureView$lambda$0$8;
            }
        });
        activityCustomPracticeBinding3.searchHistoryRecyclerView.setLayoutManager(new LinearLayoutManager(customPracticeActivity));
        this.searchHistoryItemAdapter = new SearchHistoryItemAdapter(new Function1() { // from class: com.lolaspeak.lolaspeak.modules.custompractice.activity.CustomPracticeActivity$$ExternalSyntheticLambda12
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit configureView$lambda$0$9;
                configureView$lambda$0$9 = CustomPracticeActivity.configureView$lambda$0$9(ActivityCustomPracticeBinding.this, this, (SearchHistoryItem) obj);
                return configureView$lambda$0$9;
            }
        });
        RecyclerView recyclerView = activityCustomPracticeBinding3.searchHistoryRecyclerView;
        SearchHistoryItemAdapter searchHistoryItemAdapter = this.searchHistoryItemAdapter;
        if (searchHistoryItemAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("searchHistoryItemAdapter");
            searchHistoryItemAdapter = null;
        }
        recyclerView.setAdapter(searchHistoryItemAdapter);
        activityCustomPracticeBinding3.searchHistoryRecyclerView.addOnScrollListener(new RecyclerView.OnScrollListener() { // from class: com.lolaspeak.lolaspeak.modules.custompractice.activity.CustomPracticeActivity$configureView$1$12
            @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
            public void onScrolled(RecyclerView recyclerView2, int dx, int dy) {
                CustomPracticeInteractorInput customPracticeInteractorInput;
                CustomPracticeInteractorInput customPracticeInteractorInput2;
                Intrinsics.checkNotNullParameter(recyclerView2, "recyclerView");
                super.onScrolled(recyclerView2, dx, dy);
                CustomPracticeInteractorInput customPracticeInteractorInput3 = null;
                if (dy > 0) {
                    customPracticeInteractorInput2 = CustomPracticeActivity.this.interactor;
                    if (customPracticeInteractorInput2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("interactor");
                        customPracticeInteractorInput2 = null;
                    }
                    customPracticeInteractorInput2.onHistoryScrolledUp();
                }
                RecyclerView.LayoutManager layoutManager = recyclerView2.getLayoutManager();
                Intrinsics.checkNotNull(layoutManager, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
                LinearLayoutManager linearLayoutManager = (LinearLayoutManager) layoutManager;
                customPracticeInteractorInput = CustomPracticeActivity.this.interactor;
                if (customPracticeInteractorInput == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("interactor");
                } else {
                    customPracticeInteractorInput3 = customPracticeInteractorInput;
                }
                customPracticeInteractorInput3.checkNewPageNeeded(linearLayoutManager.findLastVisibleItemPosition());
            }
        });
        this.promptsTopAdapter = new SearchPromptItemAdapter(new Function1() { // from class: com.lolaspeak.lolaspeak.modules.custompractice.activity.CustomPracticeActivity$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit configureView$lambda$0$10;
                configureView$lambda$0$10 = CustomPracticeActivity.configureView$lambda$0$10(ActivityCustomPracticeBinding.this, this, (SearchPromptItem) obj);
                return configureView$lambda$0$10;
            }
        });
        activityCustomPracticeBinding3.promptsRecyclerViewTop.setLayoutManager(new LinearLayoutManager(customPracticeActivity, 0, false));
        activityCustomPracticeBinding3.promptsRecyclerViewTop.addItemDecoration(new RecyclerViewSpacerItemDecoration(0, UIHelper.dip2px(customPracticeActivity, 12.0f), false, 5, null));
        RecyclerView recyclerView2 = activityCustomPracticeBinding3.promptsRecyclerViewTop;
        SearchPromptItemAdapter searchPromptItemAdapter2 = this.promptsTopAdapter;
        if (searchPromptItemAdapter2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("promptsTopAdapter");
            searchPromptItemAdapter2 = null;
        }
        recyclerView2.setAdapter(searchPromptItemAdapter2);
        this.promptsBottomAdapter = new SearchPromptItemAdapter(new Function1() { // from class: com.lolaspeak.lolaspeak.modules.custompractice.activity.CustomPracticeActivity$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit configureView$lambda$0$11;
                configureView$lambda$0$11 = CustomPracticeActivity.configureView$lambda$0$11(ActivityCustomPracticeBinding.this, this, (SearchPromptItem) obj);
                return configureView$lambda$0$11;
            }
        });
        activityCustomPracticeBinding3.promptsRecyclerViewBottom.setLayoutManager(new LinearLayoutManager(customPracticeActivity, 0, false));
        activityCustomPracticeBinding3.promptsRecyclerViewBottom.addItemDecoration(new RecyclerViewSpacerItemDecoration(0, UIHelper.dip2px(customPracticeActivity, 12.0f), false, 5, null));
        RecyclerView recyclerView3 = activityCustomPracticeBinding3.promptsRecyclerViewBottom;
        SearchPromptItemAdapter searchPromptItemAdapter3 = this.promptsBottomAdapter;
        if (searchPromptItemAdapter3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("promptsBottomAdapter");
        } else {
            searchPromptItemAdapter = searchPromptItemAdapter3;
        }
        recyclerView3.setAdapter(searchPromptItemAdapter);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final WindowInsetsCompat configureView$lambda$0$0(ActivityCustomPracticeBinding activityCustomPracticeBinding, int i, int i2, CustomPracticeActivity customPracticeActivity, int i3, View view, WindowInsetsCompat insets) {
        Intrinsics.checkNotNullParameter(view, "<unused var>");
        Intrinsics.checkNotNullParameter(insets, "insets");
        boolean isVisible = insets.isVisible(WindowInsetsCompat.Type.ime());
        int i4 = insets.getInsets(WindowInsetsCompat.Type.ime()).bottom;
        Insets insets2 = insets.getInsets(WindowInsetsCompat.Type.systemBars() | WindowInsetsCompat.Type.displayCutout());
        Intrinsics.checkNotNullExpressionValue(insets2, "getInsets(...)");
        ConstraintLayout topButtonsContainer = activityCustomPracticeBinding.topButtonsContainer;
        Intrinsics.checkNotNullExpressionValue(topButtonsContainer, "topButtonsContainer");
        ConstraintLayout constraintLayout = topButtonsContainer;
        constraintLayout.setPadding(constraintLayout.getPaddingLeft(), insets2.top, constraintLayout.getPaddingRight(), constraintLayout.getPaddingBottom());
        if (isVisible) {
            ConstraintLayout root = activityCustomPracticeBinding.getRoot();
            Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
            ConstraintLayout constraintLayout2 = root;
            constraintLayout2.setPadding(constraintLayout2.getPaddingLeft(), constraintLayout2.getPaddingTop(), constraintLayout2.getPaddingRight(), i4);
            RecyclerView searchHistoryRecyclerView = activityCustomPracticeBinding.searchHistoryRecyclerView;
            Intrinsics.checkNotNullExpressionValue(searchHistoryRecyclerView, "searchHistoryRecyclerView");
            RecyclerView recyclerView = searchHistoryRecyclerView;
            recyclerView.setPadding(recyclerView.getPaddingLeft(), recyclerView.getPaddingTop(), recyclerView.getPaddingRight(), i);
            RecyclerView promptsRecyclerViewBottom = activityCustomPracticeBinding.promptsRecyclerViewBottom;
            Intrinsics.checkNotNullExpressionValue(promptsRecyclerViewBottom, "promptsRecyclerViewBottom");
            RecyclerView recyclerView2 = promptsRecyclerViewBottom;
            recyclerView2.setPadding(recyclerView2.getPaddingLeft(), recyclerView2.getPaddingTop(), recyclerView2.getPaddingRight(), i2);
            CustomPracticeInteractorInput customPracticeInteractorInput = customPracticeActivity.interactor;
            if (customPracticeInteractorInput == null) {
                Intrinsics.throwUninitializedPropertyAccessException("interactor");
                customPracticeInteractorInput = null;
            }
            customPracticeInteractorInput.onKeyboardShown();
            return insets;
        }
        ConstraintLayout root2 = activityCustomPracticeBinding.getRoot();
        Intrinsics.checkNotNullExpressionValue(root2, "getRoot(...)");
        ConstraintLayout constraintLayout3 = root2;
        constraintLayout3.setPadding(constraintLayout3.getPaddingLeft(), constraintLayout3.getPaddingTop(), constraintLayout3.getPaddingRight(), 0);
        RecyclerView searchHistoryRecyclerView2 = activityCustomPracticeBinding.searchHistoryRecyclerView;
        Intrinsics.checkNotNullExpressionValue(searchHistoryRecyclerView2, "searchHistoryRecyclerView");
        RecyclerView recyclerView3 = searchHistoryRecyclerView2;
        recyclerView3.setPadding(recyclerView3.getPaddingLeft(), recyclerView3.getPaddingTop(), recyclerView3.getPaddingRight(), insets2.bottom + i);
        RecyclerView promptsRecyclerViewBottom2 = activityCustomPracticeBinding.promptsRecyclerViewBottom;
        Intrinsics.checkNotNullExpressionValue(promptsRecyclerViewBottom2, "promptsRecyclerViewBottom");
        RecyclerView recyclerView4 = promptsRecyclerViewBottom2;
        recyclerView4.setPadding(recyclerView4.getPaddingLeft(), recyclerView4.getPaddingTop(), recyclerView4.getPaddingRight(), insets2.bottom + i3);
        return insets;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void configureView$lambda$0$1(CustomPracticeActivity customPracticeActivity, View view) {
        CustomPracticeInteractorInput customPracticeInteractorInput = customPracticeActivity.interactor;
        if (customPracticeInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            customPracticeInteractorInput = null;
        }
        customPracticeInteractorInput.close();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void configureView$lambda$0$2(CustomPracticeActivity customPracticeActivity, View view) {
        Intrinsics.checkNotNull(view);
        ViewExtKt.performHapticFeedback(view);
        CustomPracticeInteractorInput customPracticeInteractorInput = customPracticeActivity.interactor;
        if (customPracticeInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            customPracticeInteractorInput = null;
        }
        customPracticeInteractorInput.onHistoryButtonClicked();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void configureView$lambda$0$3(CustomPracticeActivity customPracticeActivity, View view) {
        CustomPracticeInteractorInput customPracticeInteractorInput = customPracticeActivity.interactor;
        if (customPracticeInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            customPracticeInteractorInput = null;
        }
        customPracticeInteractorInput.requestLastGeneratedAiContent();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void configureView$lambda$0$4(CustomPracticeActivity customPracticeActivity, View view) {
        CustomPracticeInteractorInput customPracticeInteractorInput = customPracticeActivity.interactor;
        if (customPracticeInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            customPracticeInteractorInput = null;
        }
        customPracticeInteractorInput.requestLastGeneratedAiContent();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean configureView$lambda$0$5(CustomPracticeActivity customPracticeActivity, ActivityCustomPracticeBinding activityCustomPracticeBinding, TextView textView, int i, KeyEvent keyEvent) {
        if (i != 3) {
            return false;
        }
        Intrinsics.checkNotNull(textView);
        ViewExtKt.performHapticFeedback(textView);
        CustomPracticeInteractorInput customPracticeInteractorInput = customPracticeActivity.interactor;
        if (customPracticeInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            customPracticeInteractorInput = null;
        }
        customPracticeInteractorInput.requestSearchQuerySubmit(activityCustomPracticeBinding.searchTextInput.getText().toString());
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void configureView$lambda$0$6(CustomPracticeActivity customPracticeActivity, ActivityCustomPracticeBinding activityCustomPracticeBinding, View view) {
        Intrinsics.checkNotNull(view);
        ViewExtKt.performHapticFeedback(view);
        CustomPracticeInteractorInput customPracticeInteractorInput = customPracticeActivity.interactor;
        if (customPracticeInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            customPracticeInteractorInput = null;
        }
        customPracticeInteractorInput.requestSearchQuerySubmit(activityCustomPracticeBinding.searchTextInput.getText().toString());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void configureView$lambda$0$7(CustomPracticeActivity customPracticeActivity, View view) {
        Intrinsics.checkNotNull(view);
        ViewExtKt.performHapticFeedback(view);
        CustomPracticeInteractorInput customPracticeInteractorInput = customPracticeActivity.interactor;
        if (customPracticeInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            customPracticeInteractorInput = null;
        }
        customPracticeInteractorInput.requestClearText();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit configureView$lambda$0$8(ActivityCustomPracticeBinding activityCustomPracticeBinding, CustomPracticeActivity customPracticeActivity, int i, CustomTabLayout.TabItem tabItem) {
        Intrinsics.checkNotNullParameter(tabItem, "<unused var>");
        CustomTabLayout searchTypeTabLayout = activityCustomPracticeBinding.searchTypeTabLayout;
        Intrinsics.checkNotNullExpressionValue(searchTypeTabLayout, "searchTypeTabLayout");
        ViewExtKt.performHapticFeedback(searchTypeTabLayout);
        CustomPracticeInteractorInput customPracticeInteractorInput = customPracticeActivity.interactor;
        if (customPracticeInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            customPracticeInteractorInput = null;
        }
        customPracticeInteractorInput.selectedTabChanged(i);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit configureView$lambda$0$9(ActivityCustomPracticeBinding activityCustomPracticeBinding, CustomPracticeActivity customPracticeActivity, SearchHistoryItem it) {
        Intrinsics.checkNotNullParameter(it, "it");
        RecyclerView searchHistoryRecyclerView = activityCustomPracticeBinding.searchHistoryRecyclerView;
        Intrinsics.checkNotNullExpressionValue(searchHistoryRecyclerView, "searchHistoryRecyclerView");
        ViewExtKt.performHapticFeedback(searchHistoryRecyclerView);
        CustomPracticeInteractorInput customPracticeInteractorInput = customPracticeActivity.interactor;
        if (customPracticeInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            customPracticeInteractorInput = null;
        }
        customPracticeInteractorInput.requestSearchHistoryItem(it);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit configureView$lambda$0$10(ActivityCustomPracticeBinding activityCustomPracticeBinding, CustomPracticeActivity customPracticeActivity, SearchPromptItem item) {
        Intrinsics.checkNotNullParameter(item, "item");
        RecyclerView promptsRecyclerViewTop = activityCustomPracticeBinding.promptsRecyclerViewTop;
        Intrinsics.checkNotNullExpressionValue(promptsRecyclerViewTop, "promptsRecyclerViewTop");
        ViewExtKt.performHapticFeedback(promptsRecyclerViewTop);
        CustomPracticeInteractorInput customPracticeInteractorInput = customPracticeActivity.interactor;
        if (customPracticeInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            customPracticeInteractorInput = null;
        }
        customPracticeInteractorInput.onPromptItemClicked(item);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit configureView$lambda$0$11(ActivityCustomPracticeBinding activityCustomPracticeBinding, CustomPracticeActivity customPracticeActivity, SearchPromptItem item) {
        Intrinsics.checkNotNullParameter(item, "item");
        RecyclerView promptsRecyclerViewBottom = activityCustomPracticeBinding.promptsRecyclerViewBottom;
        Intrinsics.checkNotNullExpressionValue(promptsRecyclerViewBottom, "promptsRecyclerViewBottom");
        ViewExtKt.performHapticFeedback(promptsRecyclerViewBottom);
        CustomPracticeInteractorInput customPracticeInteractorInput = customPracticeActivity.interactor;
        if (customPracticeInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            customPracticeInteractorInput = null;
        }
        customPracticeInteractorInput.onPromptItemClicked(item);
        return Unit.INSTANCE;
    }

    @Override // com.lolaspeak.lolaspeak.modules.custompractice.activity.CustomPracticeActivityInput
    public void close() {
        CustomPracticeRouterInput customPracticeRouterInput = this.router;
        if (customPracticeRouterInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("router");
            customPracticeRouterInput = null;
        }
        customPracticeRouterInput.close();
    }

    @Override // com.lolaspeak.lolaspeak.modules.custompractice.activity.CustomPracticeActivityInput
    public void displayHistoryItems(List<SearchHistoryItem> historyItems) {
        Intrinsics.checkNotNullParameter(historyItems, "historyItems");
        SearchHistoryItemAdapter searchHistoryItemAdapter = this.searchHistoryItemAdapter;
        if (searchHistoryItemAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("searchHistoryItemAdapter");
            searchHistoryItemAdapter = null;
        }
        searchHistoryItemAdapter.submitList(historyItems);
    }

    @Override // com.lolaspeak.lolaspeak.modules.custompractice.activity.CustomPracticeActivityInput
    public void displayPaywall() {
        CustomPracticeRouterInput customPracticeRouterInput = this.router;
        if (customPracticeRouterInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("router");
            customPracticeRouterInput = null;
        }
        customPracticeRouterInput.openPaywall(this.paywallResultLauncher);
    }

    @Override // com.lolaspeak.lolaspeak.modules.custompractice.activity.CustomPracticeActivityInput
    public void displayWinbackOffer() {
        CustomPracticeRouterInput customPracticeRouterInput = this.router;
        if (customPracticeRouterInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("router");
            customPracticeRouterInput = null;
        }
        customPracticeRouterInput.openWinbackOffer(this.paywallResultLauncher);
    }

    @Override // com.lolaspeak.lolaspeak.modules.custompractice.activity.CustomPracticeActivityInput
    public void displayChatPractice(int chatId, String chatDifficulty) {
        Intrinsics.checkNotNullParameter(chatDifficulty, "chatDifficulty");
        CustomPracticeRouterInput customPracticeRouterInput = this.router;
        if (customPracticeRouterInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("router");
            customPracticeRouterInput = null;
        }
        customPracticeRouterInput.openChatPractice(this.practiceResultLauncher, chatId, chatDifficulty);
    }

    @Override // com.lolaspeak.lolaspeak.modules.custompractice.activity.CustomPracticeActivityInput
    public void displayGrammarExercise(int aiContentId) {
        CustomPracticeRouterInput customPracticeRouterInput = this.router;
        if (customPracticeRouterInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("router");
            customPracticeRouterInput = null;
        }
        customPracticeRouterInput.openGrammarExercise(this.grammarExerciseResultLauncher, aiContentId);
    }

    @Override // com.lolaspeak.lolaspeak.modules.custompractice.activity.CustomPracticeActivityInput
    public void displayGrammarSpeaking(int aiContentId) {
        CustomPracticeRouterInput customPracticeRouterInput = this.router;
        if (customPracticeRouterInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("router");
            customPracticeRouterInput = null;
        }
        customPracticeRouterInput.openGrammarSpeaking(this.practiceResultLauncher, aiContentId);
    }

    @Override // com.lolaspeak.lolaspeak.modules.custompractice.activity.CustomPracticeActivityInput
    public void displayPhrasePack(int packId) {
        CustomPracticeRouterInput customPracticeRouterInput = this.router;
        if (customPracticeRouterInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("router");
            customPracticeRouterInput = null;
        }
        customPracticeRouterInput.openPhrasePack(this.practiceResultLauncher, packId);
    }

    @Override // com.lolaspeak.lolaspeak.modules.custompractice.activity.CustomPracticeActivityInput
    public void displayWordsPractice(List<Integer> selectedWords) {
        Intrinsics.checkNotNullParameter(selectedWords, "selectedWords");
        CustomPracticeRouterInput customPracticeRouterInput = this.router;
        if (customPracticeRouterInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("router");
            customPracticeRouterInput = null;
        }
        customPracticeRouterInput.openWordsPractice(this.practiceResultLauncher, selectedWords);
    }

    @Override // com.lolaspeak.lolaspeak.modules.custompractice.activity.CustomPracticeActivityInput
    public void displayWordsToLearn(int aiContentId) {
        CustomPracticeRouterInput customPracticeRouterInput = this.router;
        if (customPracticeRouterInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("router");
            customPracticeRouterInput = null;
        }
        customPracticeRouterInput.openWordsToLearn(this.wordsToLearnResultLauncher, aiContentId);
    }

    @Override // com.lolaspeak.lolaspeak.modules.custompractice.activity.CustomPracticeActivityInput
    public void displaySkeletonVisibility(boolean show) {
        ActivityCustomPracticeBinding activityCustomPracticeBinding = this.binding;
        if (activityCustomPracticeBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityCustomPracticeBinding = null;
        }
        ShimmerLayout root = activityCustomPracticeBinding.skeletonView.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        root.setVisibility(show ? 0 : 8);
    }

    @Override // com.lolaspeak.lolaspeak.modules.custompractice.activity.CustomPracticeActivityInput
    public void displayGeneratedAiContentData(AiContentDisplayData data, boolean available) {
        Intrinsics.checkNotNullParameter(data, "data");
        CustomPracticeActivity customPracticeActivity = this;
        int dip2px = UIHelper.dip2px(customPracticeActivity, 132.0f);
        int dip2px2 = UIHelper.dip2px(customPracticeActivity, 200.0f);
        ActivityCustomPracticeBinding activityCustomPracticeBinding = this.binding;
        if (activityCustomPracticeBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityCustomPracticeBinding = null;
        }
        if (data.getType() == AiContentType.AI_CHAT) {
            ImageView generatedAiContentLogo = activityCustomPracticeBinding.generatedAiContentLogo;
            Intrinsics.checkNotNullExpressionValue(generatedAiContentLogo, "generatedAiContentLogo");
            ImageView imageView = generatedAiContentLogo;
            ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
            if (layoutParams != null) {
                layoutParams.height = dip2px2;
                layoutParams.width = dip2px2;
                imageView.setLayoutParams(layoutParams);
                ImageView generatedAiContentLogo2 = activityCustomPracticeBinding.generatedAiContentLogo;
                Intrinsics.checkNotNullExpressionValue(generatedAiContentLogo2, "generatedAiContentLogo");
                DownloadImageTask.execute$default(new DownloadImageTask(generatedAiContentLogo2), data.getImage(), null, 2, null);
            } else {
                throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
            }
        } else {
            ImageView generatedAiContentLogo3 = activityCustomPracticeBinding.generatedAiContentLogo;
            Intrinsics.checkNotNullExpressionValue(generatedAiContentLogo3, "generatedAiContentLogo");
            ImageView imageView2 = generatedAiContentLogo3;
            ViewGroup.LayoutParams layoutParams2 = imageView2.getLayoutParams();
            if (layoutParams2 != null) {
                layoutParams2.height = dip2px;
                layoutParams2.width = dip2px;
                imageView2.setLayoutParams(layoutParams2);
                activityCustomPracticeBinding.generatedAiContentLogo.setImageResource(data.getType().getCoverImage());
            } else {
                throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
            }
        }
        activityCustomPracticeBinding.generatedAiContentTypeIcon.setImageResource(data.getType().getInactiveIcon());
        activityCustomPracticeBinding.generatedAiContentTypeText.setText(data.getType().getTitleRes());
        activityCustomPracticeBinding.generatedAiContentTitle.setText(data.getTitle());
        activityCustomPracticeBinding.generatedAiContentProgress.setDashCount(data.getTotal());
        if (data.getStarted()) {
            DashedCircularProgressView generatedAiContentProgress = activityCustomPracticeBinding.generatedAiContentProgress;
            Intrinsics.checkNotNullExpressionValue(generatedAiContentProgress, "generatedAiContentProgress");
            generatedAiContentProgress.setVisibility(0);
            ImageView generatedAiContentGoalsStar = activityCustomPracticeBinding.generatedAiContentGoalsStar;
            Intrinsics.checkNotNullExpressionValue(generatedAiContentGoalsStar, "generatedAiContentGoalsStar");
            generatedAiContentGoalsStar.setVisibility(0);
            activityCustomPracticeBinding.generatedAiContentProgress.setProgress(data.getCompleted());
            activityCustomPracticeBinding.generatedAiContentGoalsStar.setImageResource(data.getCompleted() > 0 ? R.drawable.ic_star_24_yellow : R.drawable.ic_star_24_label03_70);
        } else {
            DashedCircularProgressView generatedAiContentProgress2 = activityCustomPracticeBinding.generatedAiContentProgress;
            Intrinsics.checkNotNullExpressionValue(generatedAiContentProgress2, "generatedAiContentProgress");
            generatedAiContentProgress2.setVisibility(8);
            ImageView generatedAiContentGoalsStar2 = activityCustomPracticeBinding.generatedAiContentGoalsStar;
            Intrinsics.checkNotNullExpressionValue(generatedAiContentGoalsStar2, "generatedAiContentGoalsStar");
            generatedAiContentGoalsStar2.setVisibility(8);
        }
        if (available) {
            ImageView startGeneratedAiContentButtonLockIcon = activityCustomPracticeBinding.startGeneratedAiContentButtonLockIcon;
            Intrinsics.checkNotNullExpressionValue(startGeneratedAiContentButtonLockIcon, "startGeneratedAiContentButtonLockIcon");
            startGeneratedAiContentButtonLockIcon.setVisibility(8);
            activityCustomPracticeBinding.startGeneratedAiContentButtonText.setText(data.getStarted() ? R.string.common_continue : R.string.personalizing_button_start);
            return;
        }
        ImageView startGeneratedAiContentButtonLockIcon2 = activityCustomPracticeBinding.startGeneratedAiContentButtonLockIcon;
        Intrinsics.checkNotNullExpressionValue(startGeneratedAiContentButtonLockIcon2, "startGeneratedAiContentButtonLockIcon");
        startGeneratedAiContentButtonLockIcon2.setVisibility(0);
        activityCustomPracticeBinding.startGeneratedAiContentButtonText.setText(R.string.screen_journey_unlock);
    }

    @Override // com.lolaspeak.lolaspeak.modules.custompractice.activity.CustomPracticeActivityInput
    public void displayGeneratedAiContentVisibility(boolean show, boolean animate) {
        int dip2px = show ? UIHelper.dip2px(this, 246.0f) : 0;
        ActivityCustomPracticeBinding activityCustomPracticeBinding = this.binding;
        ActivityCustomPracticeBinding activityCustomPracticeBinding2 = null;
        if (activityCustomPracticeBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityCustomPracticeBinding = null;
        }
        if (activityCustomPracticeBinding.generatedAiContentContainer.getHeight() == dip2px) {
            return;
        }
        if (animate) {
            ActivityCustomPracticeBinding activityCustomPracticeBinding3 = this.binding;
            if (activityCustomPracticeBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                activityCustomPracticeBinding2 = activityCustomPracticeBinding3;
            }
            ValueAnimator ofInt = ValueAnimator.ofInt(activityCustomPracticeBinding2.generatedAiContentContainer.getHeight(), dip2px);
            ofInt.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.lolaspeak.lolaspeak.modules.custompractice.activity.CustomPracticeActivity$$ExternalSyntheticLambda18
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                    CustomPracticeActivity.displayGeneratedAiContentVisibility$lambda$0(CustomPracticeActivity.this, valueAnimator);
                }
            });
            ofInt.setDuration(250L);
            ofInt.start();
            return;
        }
        ActivityCustomPracticeBinding activityCustomPracticeBinding4 = this.binding;
        if (activityCustomPracticeBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            activityCustomPracticeBinding2 = activityCustomPracticeBinding4;
        }
        ConstraintLayout generatedAiContentContainer = activityCustomPracticeBinding2.generatedAiContentContainer;
        Intrinsics.checkNotNullExpressionValue(generatedAiContentContainer, "generatedAiContentContainer");
        ConstraintLayout constraintLayout = generatedAiContentContainer;
        ViewGroup.LayoutParams layoutParams = constraintLayout.getLayoutParams();
        if (layoutParams != null) {
            layoutParams.height = dip2px;
            constraintLayout.setLayoutParams(layoutParams);
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void displayGeneratedAiContentVisibility$lambda$0(CustomPracticeActivity customPracticeActivity, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        ActivityCustomPracticeBinding activityCustomPracticeBinding = customPracticeActivity.binding;
        if (activityCustomPracticeBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityCustomPracticeBinding = null;
        }
        ConstraintLayout generatedAiContentContainer = activityCustomPracticeBinding.generatedAiContentContainer;
        Intrinsics.checkNotNullExpressionValue(generatedAiContentContainer, "generatedAiContentContainer");
        ConstraintLayout constraintLayout = generatedAiContentContainer;
        ViewGroup.LayoutParams layoutParams = constraintLayout.getLayoutParams();
        if (layoutParams != null) {
            Object animatedValue = it.getAnimatedValue();
            Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
            layoutParams.height = ((Integer) animatedValue).intValue();
            constraintLayout.setLayoutParams(layoutParams);
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
    }

    @Override // com.lolaspeak.lolaspeak.modules.custompractice.activity.CustomPracticeActivityInput
    public void displaySendButtonVisibility(boolean show) {
        ActivityCustomPracticeBinding activityCustomPracticeBinding = null;
        ActivityCustomPracticeBinding activityCustomPracticeBinding2 = this.binding;
        if (show) {
            if (activityCustomPracticeBinding2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                activityCustomPracticeBinding = activityCustomPracticeBinding2;
            }
            ImageView sendRequestButton = activityCustomPracticeBinding.sendRequestButton;
            Intrinsics.checkNotNullExpressionValue(sendRequestButton, "sendRequestButton");
            ViewExtKt.visible$default(sendRequestButton, false, 0L, 3, null);
            return;
        }
        if (activityCustomPracticeBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            activityCustomPracticeBinding = activityCustomPracticeBinding2;
        }
        ImageView sendRequestButton2 = activityCustomPracticeBinding.sendRequestButton;
        Intrinsics.checkNotNullExpressionValue(sendRequestButton2, "sendRequestButton");
        ViewExtKt.gone$default(sendRequestButton2, false, 0L, 3, null);
    }

    @Override // com.lolaspeak.lolaspeak.modules.custompractice.activity.CustomPracticeActivityInput
    public void displaySearchTypeIcon(AiTabLayoutItemType type) {
        Intrinsics.checkNotNullParameter(type, "type");
        ActivityCustomPracticeBinding activityCustomPracticeBinding = this.binding;
        if (activityCustomPracticeBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityCustomPracticeBinding = null;
        }
        activityCustomPracticeBinding.searchTypeIcon.setImageResource(type.getAiContentType().getActiveIcon());
    }

    @Override // com.lolaspeak.lolaspeak.modules.custompractice.activity.CustomPracticeActivityInput
    public void displaySearchTypeTab(AiTabLayoutItemType type) {
        Intrinsics.checkNotNullParameter(type, "type");
        ActivityCustomPracticeBinding activityCustomPracticeBinding = this.binding;
        if (activityCustomPracticeBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityCustomPracticeBinding = null;
        }
        activityCustomPracticeBinding.searchTypeTabLayout.selectTab(type.getTabPosition(), false, false);
    }

    @Override // com.lolaspeak.lolaspeak.modules.custompractice.activity.CustomPracticeActivityInput
    public void displayTopPromptItems(List<SearchPromptItem> items) {
        Intrinsics.checkNotNullParameter(items, "items");
        SearchPromptItemAdapter searchPromptItemAdapter = this.promptsTopAdapter;
        if (searchPromptItemAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("promptsTopAdapter");
            searchPromptItemAdapter = null;
        }
        searchPromptItemAdapter.submitList(items, new Runnable() { // from class: com.lolaspeak.lolaspeak.modules.custompractice.activity.CustomPracticeActivity$$ExternalSyntheticLambda19
            @Override // java.lang.Runnable
            public final void run() {
                CustomPracticeActivity.displayTopPromptItems$lambda$0(CustomPracticeActivity.this);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void displayTopPromptItems$lambda$0(final CustomPracticeActivity customPracticeActivity) {
        ActivityCustomPracticeBinding activityCustomPracticeBinding = customPracticeActivity.binding;
        if (activityCustomPracticeBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityCustomPracticeBinding = null;
        }
        activityCustomPracticeBinding.promptsRecyclerViewTop.post(new Runnable() { // from class: com.lolaspeak.lolaspeak.modules.custompractice.activity.CustomPracticeActivity$$ExternalSyntheticLambda11
            @Override // java.lang.Runnable
            public final void run() {
                CustomPracticeActivity.displayTopPromptItems$lambda$0$0(CustomPracticeActivity.this);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void displayTopPromptItems$lambda$0$0(CustomPracticeActivity customPracticeActivity) {
        ActivityCustomPracticeBinding activityCustomPracticeBinding = customPracticeActivity.binding;
        if (activityCustomPracticeBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityCustomPracticeBinding = null;
        }
        activityCustomPracticeBinding.promptsRecyclerViewTop.scrollToPosition(0);
    }

    @Override // com.lolaspeak.lolaspeak.modules.custompractice.activity.CustomPracticeActivityInput
    public void displayBottomPromptItems(List<SearchPromptItem> items) {
        Intrinsics.checkNotNullParameter(items, "items");
        SearchPromptItemAdapter searchPromptItemAdapter = this.promptsBottomAdapter;
        if (searchPromptItemAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("promptsBottomAdapter");
            searchPromptItemAdapter = null;
        }
        searchPromptItemAdapter.submitList(items, new Runnable() { // from class: com.lolaspeak.lolaspeak.modules.custompractice.activity.CustomPracticeActivity$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                CustomPracticeActivity.displayBottomPromptItems$lambda$0(CustomPracticeActivity.this);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void displayBottomPromptItems$lambda$0(final CustomPracticeActivity customPracticeActivity) {
        ActivityCustomPracticeBinding activityCustomPracticeBinding = customPracticeActivity.binding;
        if (activityCustomPracticeBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityCustomPracticeBinding = null;
        }
        activityCustomPracticeBinding.promptsRecyclerViewBottom.post(new Runnable() { // from class: com.lolaspeak.lolaspeak.modules.custompractice.activity.CustomPracticeActivity$$ExternalSyntheticLambda17
            @Override // java.lang.Runnable
            public final void run() {
                CustomPracticeActivity.displayBottomPromptItems$lambda$0$0(CustomPracticeActivity.this);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void displayBottomPromptItems$lambda$0$0(CustomPracticeActivity customPracticeActivity) {
        ActivityCustomPracticeBinding activityCustomPracticeBinding = customPracticeActivity.binding;
        if (activityCustomPracticeBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityCustomPracticeBinding = null;
        }
        activityCustomPracticeBinding.promptsRecyclerViewBottom.scrollToPosition(0);
    }

    @Override // com.lolaspeak.lolaspeak.modules.custompractice.activity.CustomPracticeActivityInput
    public void displaySearchText(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        ActivityCustomPracticeBinding activityCustomPracticeBinding = this.binding;
        ActivityCustomPracticeBinding activityCustomPracticeBinding2 = null;
        if (activityCustomPracticeBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityCustomPracticeBinding = null;
        }
        activityCustomPracticeBinding.searchTextInput.setText(text);
        ActivityCustomPracticeBinding activityCustomPracticeBinding3 = this.binding;
        if (activityCustomPracticeBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            activityCustomPracticeBinding2 = activityCustomPracticeBinding3;
        }
        activityCustomPracticeBinding2.searchTextInput.setSelection(text.length());
    }

    @Override // com.lolaspeak.lolaspeak.modules.custompractice.activity.CustomPracticeActivityInput
    public void displayNotFoundVisibility(boolean show) {
        ActivityCustomPracticeBinding activityCustomPracticeBinding = this.binding;
        if (activityCustomPracticeBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityCustomPracticeBinding = null;
        }
        TextView notFoundTextView = activityCustomPracticeBinding.notFoundTextView;
        Intrinsics.checkNotNullExpressionValue(notFoundTextView, "notFoundTextView");
        notFoundTextView.setVisibility(show ? 0 : 8);
    }

    @Override // com.lolaspeak.lolaspeak.modules.custompractice.activity.CustomPracticeActivityInput
    public void displaySearchNotFoundText(String searchTerm) {
        Intrinsics.checkNotNullParameter(searchTerm, "searchTerm");
        ActivityCustomPracticeBinding activityCustomPracticeBinding = this.binding;
        if (activityCustomPracticeBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityCustomPracticeBinding = null;
        }
        activityCustomPracticeBinding.notFoundTextView.setText(getString(R.string.screen_speak_search_no_results, new Object[]{searchTerm}));
        displayNotFoundVisibility(true);
    }

    @Override // com.lolaspeak.lolaspeak.modules.custompractice.activity.CustomPracticeActivityInput
    public void displayShowKeyboard() {
        ActivityCustomPracticeBinding activityCustomPracticeBinding = this.binding;
        if (activityCustomPracticeBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityCustomPracticeBinding = null;
        }
        EditText searchTextInput = activityCustomPracticeBinding.searchTextInput;
        Intrinsics.checkNotNullExpressionValue(searchTextInput, "searchTextInput");
        ViewExtKt.showKeyboard(searchTextInput);
    }

    @Override // com.lolaspeak.lolaspeak.modules.custompractice.activity.CustomPracticeActivityInput
    public void displayHideKeyboard() {
        ActivityCustomPracticeBinding activityCustomPracticeBinding = this.binding;
        if (activityCustomPracticeBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityCustomPracticeBinding = null;
        }
        EditText searchTextInput = activityCustomPracticeBinding.searchTextInput;
        Intrinsics.checkNotNullExpressionValue(searchTextInput, "searchTextInput");
        ViewExtKt.hideKeyboard(searchTextInput);
    }

    @Override // com.lolaspeak.lolaspeak.modules.custompractice.activity.CustomPracticeActivityInput
    public void displayHistoryButtonVisibility(boolean show) {
        ActivityCustomPracticeBinding activityCustomPracticeBinding = null;
        ActivityCustomPracticeBinding activityCustomPracticeBinding2 = this.binding;
        if (show) {
            if (activityCustomPracticeBinding2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                activityCustomPracticeBinding = activityCustomPracticeBinding2;
            }
            ImageButton historyButton = activityCustomPracticeBinding.historyButton;
            Intrinsics.checkNotNullExpressionValue(historyButton, "historyButton");
            ViewExtKt.visible$default(historyButton, false, 0L, 3, null);
            return;
        }
        if (activityCustomPracticeBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            activityCustomPracticeBinding = activityCustomPracticeBinding2;
        }
        ImageButton historyButton2 = activityCustomPracticeBinding.historyButton;
        Intrinsics.checkNotNullExpressionValue(historyButton2, "historyButton");
        ViewExtKt.gone$default(historyButton2, false, 0L, 3, null);
    }

    @Override // com.lolaspeak.lolaspeak.modules.custompractice.activity.CustomPracticeActivityInput
    public void displayHistoryItemsVisibility(boolean show) {
        ActivityCustomPracticeBinding activityCustomPracticeBinding = this.binding;
        if (activityCustomPracticeBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityCustomPracticeBinding = null;
        }
        RecyclerView searchHistoryRecyclerView = activityCustomPracticeBinding.searchHistoryRecyclerView;
        Intrinsics.checkNotNullExpressionValue(searchHistoryRecyclerView, "searchHistoryRecyclerView");
        searchHistoryRecyclerView.setVisibility(show ? 0 : 8);
    }

    @Override // com.lolaspeak.lolaspeak.modules.custompractice.activity.CustomPracticeActivityInput
    public void displayTopPromptsVisibility(boolean show) {
        ActivityCustomPracticeBinding activityCustomPracticeBinding = this.binding;
        if (activityCustomPracticeBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityCustomPracticeBinding = null;
        }
        RecyclerView promptsRecyclerViewTop = activityCustomPracticeBinding.promptsRecyclerViewTop;
        Intrinsics.checkNotNullExpressionValue(promptsRecyclerViewTop, "promptsRecyclerViewTop");
        promptsRecyclerViewTop.setVisibility(show ? 0 : 8);
    }

    @Override // com.lolaspeak.lolaspeak.modules.custompractice.activity.CustomPracticeActivityInput
    public void displayBottomPromptsVisibility(boolean show) {
        ActivityCustomPracticeBinding activityCustomPracticeBinding = null;
        ActivityCustomPracticeBinding activityCustomPracticeBinding2 = this.binding;
        if (show) {
            if (activityCustomPracticeBinding2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                activityCustomPracticeBinding = activityCustomPracticeBinding2;
            }
            RecyclerView promptsRecyclerViewBottom = activityCustomPracticeBinding.promptsRecyclerViewBottom;
            Intrinsics.checkNotNullExpressionValue(promptsRecyclerViewBottom, "promptsRecyclerViewBottom");
            ViewExtKt.visible$default(promptsRecyclerViewBottom, false, 0L, 3, null);
            return;
        }
        if (activityCustomPracticeBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            activityCustomPracticeBinding = activityCustomPracticeBinding2;
        }
        RecyclerView promptsRecyclerViewBottom2 = activityCustomPracticeBinding.promptsRecyclerViewBottom;
        Intrinsics.checkNotNullExpressionValue(promptsRecyclerViewBottom2, "promptsRecyclerViewBottom");
        ViewExtKt.gone$default(promptsRecyclerViewBottom2, false, 0L, 3, null);
    }

    @Override // com.lolaspeak.lolaspeak.modules.custompractice.activity.CustomPracticeActivityInput
    public void displaySearchTypeVisibility(boolean show) {
        ActivityCustomPracticeBinding activityCustomPracticeBinding = this.binding;
        if (activityCustomPracticeBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityCustomPracticeBinding = null;
        }
        ConstraintLayout searchTypeContainer = activityCustomPracticeBinding.searchTypeContainer;
        Intrinsics.checkNotNullExpressionValue(searchTypeContainer, "searchTypeContainer");
        searchTypeContainer.setVisibility(show ? 0 : 8);
    }

    @Override // com.lolaspeak.lolaspeak.modules.custompractice.activity.CustomPracticeActivityInput
    public void displaySearchErrorState(boolean show) {
        ActivityCustomPracticeBinding activityCustomPracticeBinding = null;
        if (show) {
            Drawable drawable = AppCompatResources.getDrawable(this, R.drawable.speak_search_border_gradient_red);
            ActivityCustomPracticeBinding activityCustomPracticeBinding2 = this.binding;
            if (activityCustomPracticeBinding2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityCustomPracticeBinding2 = null;
            }
            activityCustomPracticeBinding2.searchBorder.setBorderDrawable(drawable);
            ActivityCustomPracticeBinding activityCustomPracticeBinding3 = this.binding;
            if (activityCustomPracticeBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                activityCustomPracticeBinding = activityCustomPracticeBinding3;
            }
            activityCustomPracticeBinding.searchGlow.setImageResource(R.drawable.speak_search_glow_red);
            return;
        }
        Drawable drawable2 = AppCompatResources.getDrawable(this, R.drawable.speak_search_border_gradient_green);
        ActivityCustomPracticeBinding activityCustomPracticeBinding4 = this.binding;
        if (activityCustomPracticeBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityCustomPracticeBinding4 = null;
        }
        activityCustomPracticeBinding4.searchBorder.setBorderDrawable(drawable2);
        ActivityCustomPracticeBinding activityCustomPracticeBinding5 = this.binding;
        if (activityCustomPracticeBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            activityCustomPracticeBinding = activityCustomPracticeBinding5;
        }
        activityCustomPracticeBinding.searchGlow.setImageResource(R.drawable.speak_search_glow_green);
    }

    @Override // com.lolaspeak.lolaspeak.modules.custompractice.activity.CustomPracticeActivityInput
    public void displayClearButtonVisibility(boolean show) {
        ActivityCustomPracticeBinding activityCustomPracticeBinding = null;
        ActivityCustomPracticeBinding activityCustomPracticeBinding2 = this.binding;
        if (show) {
            if (activityCustomPracticeBinding2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                activityCustomPracticeBinding = activityCustomPracticeBinding2;
            }
            ImageView clearTextButton = activityCustomPracticeBinding.clearTextButton;
            Intrinsics.checkNotNullExpressionValue(clearTextButton, "clearTextButton");
            ViewExtKt.visible$default(clearTextButton, false, 0L, 3, null);
            return;
        }
        if (activityCustomPracticeBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            activityCustomPracticeBinding = activityCustomPracticeBinding2;
        }
        ImageView clearTextButton2 = activityCustomPracticeBinding.clearTextButton;
        Intrinsics.checkNotNullExpressionValue(clearTextButton2, "clearTextButton");
        ViewExtKt.gone$default(clearTextButton2, false, 0L, 3, null);
    }
}
