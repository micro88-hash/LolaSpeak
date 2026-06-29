package com.lolaspeak.lolaspeak.modules.grammardetails.activity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.activity.result.ActivityResult;
import androidx.activity.result.ActivityResultCallback;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.core.graphics.Insets;
import androidx.core.view.OnApplyWindowInsetsListener;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.ConcatAdapter;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.lolaspeak.lolaspeak.R;
import com.lolaspeak.lolaspeak.components.LocalizedActivity;
import com.lolaspeak.lolaspeak.components.RecyclerViewSpacerItemDecoration;
import com.lolaspeak.lolaspeak.databinding.ActivityGrammarDetailsBinding;
import com.lolaspeak.lolaspeak.helpers.UIHelper;
import com.lolaspeak.lolaspeak.modules.grammardetails.GrammarDetailsConfigurator;
import com.lolaspeak.lolaspeak.modules.grammardetails.adapters.GrammarDetailsHeaderAdapter;
import com.lolaspeak.lolaspeak.modules.grammardetails.adapters.GrammarDetailsItemAdapter;
import com.lolaspeak.lolaspeak.modules.grammardetails.interactor.GrammarDetailsInteractorInput;
import com.lolaspeak.lolaspeak.modules.grammardetails.model.GrammarDetailsItem;
import com.lolaspeak.lolaspeak.modules.grammardetails.router.GrammarDetailsRouterInput;
import com.lolaspeak.lolaspeak.modules.words.model.WordsCollectionKind;
import com.lolaspeak.lolaspeak.networking.model.practice.WordIndex;
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.Source;
import java.io.Serializable;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: GrammarDetailsActivity.kt */
@Metadata(d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\u0018\u0000 .2\u00020\u00012\u00020\u0002:\u0001.B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0012\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012H\u0014J\u0016\u0010\u0013\u001a\u00020\u00102\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bJ\b\u0010\u0014\u001a\u00020\u0010H\u0002J\b\u0010\u0015\u001a\u00020\u0010H\u0016J\u0010\u0010\u0016\u001a\u00020\u00102\u0006\u0010\u0017\u001a\u00020\u0018H\u0016JZ\u0010\u0019\u001a\u00020\u00102\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001d\u001a\u00020\u001b2\u0006\u0010\u001e\u001a\u00020\u00182\u0006\u0010\u001f\u001a\u00020 2\f\u0010!\u001a\b\u0012\u0004\u0012\u00020#0\"2\f\u0010$\u001a\b\u0012\u0004\u0012\u00020#0\"2\f\u0010%\u001a\b\u0012\u0004\u0012\u00020&0\"H\u0016J\b\u0010'\u001a\u00020\u0010H\u0016J \u0010(\u001a\u00020\u00102\u0006\u0010)\u001a\u00020\u001b2\u0006\u0010*\u001a\u00020+2\u0006\u0010,\u001a\u00020-H\u0016R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082.¢\u0006\u0002\n\u0000R\u001c\u0010\u000b\u001a\u0010\u0012\f\u0012\n \u000e*\u0004\u0018\u00010\r0\r0\fX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006/"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/grammardetails/activity/GrammarDetailsActivity;", "Lcom/lolaspeak/lolaspeak/components/LocalizedActivity;", "Lcom/lolaspeak/lolaspeak/modules/grammardetails/activity/GrammarDetailsActivityInput;", "<init>", "()V", "interactor", "Lcom/lolaspeak/lolaspeak/modules/grammardetails/interactor/GrammarDetailsInteractorInput;", "router", "Lcom/lolaspeak/lolaspeak/modules/grammardetails/router/GrammarDetailsRouterInput;", "binding", "Lcom/lolaspeak/lolaspeak/databinding/ActivityGrammarDetailsBinding;", "wordsCollectionSelectorLauncher", "Landroidx/activity/result/ActivityResultLauncher;", "Landroid/content/Intent;", "kotlin.jvm.PlatformType", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "configure", "configureView", "close", "displayLoaderState", "visible", "", "displayGrammarDetails", "originalText", "", "recognizedText", "correctedText", "incorrectMeaning", "source", "Lcom/lolaspeak/lolaspeak/services/analytics/mixpanel/model/Source;", "mistakeIndices", "", "Lcom/lolaspeak/lolaspeak/networking/model/practice/WordIndex;", "improvedIndices", "grammarDetailsItems", "Lcom/lolaspeak/lolaspeak/modules/grammardetails/model/GrammarDetailsItem;", "displayWordsCollectionSelector", "displayFavoritesScreen", "phraseText", "wordsCollectionKind", "Lcom/lolaspeak/lolaspeak/modules/words/model/WordsCollectionKind;", "wordsUserPackId", "", "Companion", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class GrammarDetailsActivity extends LocalizedActivity implements GrammarDetailsActivityInput {
    public static final String ACTIVITY_SOURCE_EXTRA = "ACTIVITY_SOURCE_EXTRA";
    public static final String ASSIGNMENT_TEXT = "ASSIGNMENT_TEXT";
    public static final String GRAMMAR_TASK = "GRAMMAR_TASK";
    public static final String IMPROVED_INDICES_EXTRA = "IMPROVED_INDICES_EXTRA";
    public static final String INCORRECT_MEANING_EXTRA = "INCORRECT_MEANING_EXTRA";
    public static final String MISTAKE_INDICES_EXTRA = "MISTAKE_INDICES_EXTRA";
    public static final String ORIGINAL_TEXT_ENGLISH_EXTRA = "ORIGINAL_TEXT_ENGLISH_EXTRA";
    public static final String ORIGINAL_TEXT_EXTRA = "ORIGINAL_TEXT_EXTRA";
    public static final String RECOGNIZED_TEXT_EXTRA = "RECOGNIZED_TEXT_EXTRA";
    public static final String TARGET_TEXT_EXTRA = "TARGET_TEXT_EXTRA";
    private ActivityGrammarDetailsBinding binding;
    private GrammarDetailsInteractorInput interactor;
    private GrammarDetailsRouterInput router;
    private final ActivityResultLauncher<Intent> wordsCollectionSelectorLauncher;

    public GrammarDetailsActivity() {
        ActivityResultLauncher<Intent> registerForActivityResult = registerForActivityResult(new ActivityResultContracts.StartActivityForResult(), new ActivityResultCallback() { // from class: com.lolaspeak.lolaspeak.modules.grammardetails.activity.GrammarDetailsActivity$$ExternalSyntheticLambda2
            @Override // androidx.activity.result.ActivityResultCallback
            public final void onActivityResult(Object obj) {
                GrammarDetailsActivity.wordsCollectionSelectorLauncher$lambda$0(GrammarDetailsActivity.this, (ActivityResult) obj);
            }
        });
        Intrinsics.checkNotNullExpressionValue(registerForActivityResult, "registerForActivityResult(...)");
        this.wordsCollectionSelectorLauncher = registerForActivityResult;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void wordsCollectionSelectorLauncher$lambda$0(GrammarDetailsActivity grammarDetailsActivity, ActivityResult activityResult) {
        if (activityResult.getResultCode() != -1 || activityResult.getData() == null) {
            return;
        }
        Intent data = activityResult.getData();
        Intrinsics.checkNotNull(data);
        int intExtra = data.getIntExtra("WORDS_USER_PACK_ID_EXTRA", 0);
        Intent data2 = activityResult.getData();
        Intrinsics.checkNotNull(data2);
        Serializable serializableExtra = data2.getSerializableExtra("WORDS_COLLECTION_KIND_EXTRA");
        GrammarDetailsInteractorInput grammarDetailsInteractorInput = null;
        WordsCollectionKind wordsCollectionKind = serializableExtra instanceof WordsCollectionKind ? (WordsCollectionKind) serializableExtra : null;
        if (wordsCollectionKind != null) {
            GrammarDetailsInteractorInput grammarDetailsInteractorInput2 = grammarDetailsActivity.interactor;
            if (grammarDetailsInteractorInput2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("interactor");
            } else {
                grammarDetailsInteractorInput = grammarDetailsInteractorInput2;
            }
            grammarDetailsInteractorInput.requestFavoritesAdd(wordsCollectionKind, intExtra);
        }
    }

    @Override // com.lolaspeak.lolaspeak.components.LocalizedActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ActivityGrammarDetailsBinding inflate = ActivityGrammarDetailsBinding.inflate(getLayoutInflater());
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        this.binding = inflate;
        GrammarDetailsInteractorInput grammarDetailsInteractorInput = null;
        if (inflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            inflate = null;
        }
        setContentView(inflate.getRoot());
        GrammarDetailsConfigurator.INSTANCE.configure(this);
        configureView();
        GrammarDetailsInteractorInput grammarDetailsInteractorInput2 = this.interactor;
        if (grammarDetailsInteractorInput2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
        } else {
            grammarDetailsInteractorInput = grammarDetailsInteractorInput2;
        }
        grammarDetailsInteractorInput.initialize();
    }

    public final void configure(GrammarDetailsInteractorInput interactor, GrammarDetailsRouterInput router) {
        Intrinsics.checkNotNullParameter(interactor, "interactor");
        Intrinsics.checkNotNullParameter(router, "router");
        this.interactor = interactor;
        this.router = router;
    }

    private final void configureView() {
        ActivityGrammarDetailsBinding activityGrammarDetailsBinding = this.binding;
        ActivityGrammarDetailsBinding activityGrammarDetailsBinding2 = null;
        if (activityGrammarDetailsBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityGrammarDetailsBinding = null;
        }
        ViewCompat.setOnApplyWindowInsetsListener(activityGrammarDetailsBinding.grammarDetailsRecyclerView, new OnApplyWindowInsetsListener() { // from class: com.lolaspeak.lolaspeak.modules.grammardetails.activity.GrammarDetailsActivity$$ExternalSyntheticLambda3
            @Override // androidx.core.view.OnApplyWindowInsetsListener
            public final WindowInsetsCompat onApplyWindowInsets(View view, WindowInsetsCompat windowInsetsCompat) {
                WindowInsetsCompat configureView$lambda$0;
                configureView$lambda$0 = GrammarDetailsActivity.configureView$lambda$0(view, windowInsetsCompat);
                return configureView$lambda$0;
            }
        });
        ActivityGrammarDetailsBinding activityGrammarDetailsBinding3 = this.binding;
        if (activityGrammarDetailsBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityGrammarDetailsBinding3 = null;
        }
        GrammarDetailsActivity grammarDetailsActivity = this;
        activityGrammarDetailsBinding3.grammarDetailsRecyclerView.setLayoutManager(new LinearLayoutManager(grammarDetailsActivity));
        ActivityGrammarDetailsBinding activityGrammarDetailsBinding4 = this.binding;
        if (activityGrammarDetailsBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityGrammarDetailsBinding4 = null;
        }
        activityGrammarDetailsBinding4.grammarDetailsRecyclerView.setItemAnimator(null);
        ActivityGrammarDetailsBinding activityGrammarDetailsBinding5 = this.binding;
        if (activityGrammarDetailsBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            activityGrammarDetailsBinding2 = activityGrammarDetailsBinding5;
        }
        activityGrammarDetailsBinding2.grammarDetailsRecyclerView.addItemDecoration(new RecyclerViewSpacerItemDecoration(UIHelper.dip2px(grammarDetailsActivity, 16.0f), 0, true, 2, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final WindowInsetsCompat configureView$lambda$0(View v, WindowInsetsCompat insets) {
        Intrinsics.checkNotNullParameter(v, "v");
        Intrinsics.checkNotNullParameter(insets, "insets");
        Insets insets2 = insets.getInsets(WindowInsetsCompat.Type.systemBars() | WindowInsetsCompat.Type.displayCutout());
        Intrinsics.checkNotNullExpressionValue(insets2, "getInsets(...)");
        v.setPadding(v.getPaddingLeft(), insets2.top, v.getPaddingRight(), insets2.bottom);
        return insets;
    }

    @Override // com.lolaspeak.lolaspeak.modules.grammardetails.activity.GrammarDetailsActivityInput
    public void close() {
        GrammarDetailsRouterInput grammarDetailsRouterInput = this.router;
        if (grammarDetailsRouterInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("router");
            grammarDetailsRouterInput = null;
        }
        grammarDetailsRouterInput.close();
    }

    @Override // com.lolaspeak.lolaspeak.modules.grammardetails.activity.GrammarDetailsActivityInput
    public void displayLoaderState(boolean visible) {
        ActivityGrammarDetailsBinding activityGrammarDetailsBinding = this.binding;
        if (activityGrammarDetailsBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityGrammarDetailsBinding = null;
        }
        activityGrammarDetailsBinding.loader.setVisibility(visible ? 0 : 8);
    }

    @Override // com.lolaspeak.lolaspeak.modules.grammardetails.activity.GrammarDetailsActivityInput
    public void displayGrammarDetails(String originalText, String recognizedText, String correctedText, boolean incorrectMeaning, Source source, List<WordIndex> mistakeIndices, List<WordIndex> improvedIndices, List<GrammarDetailsItem> grammarDetailsItems) {
        int i;
        Intrinsics.checkNotNullParameter(originalText, "originalText");
        Intrinsics.checkNotNullParameter(recognizedText, "recognizedText");
        Intrinsics.checkNotNullParameter(correctedText, "correctedText");
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(mistakeIndices, "mistakeIndices");
        Intrinsics.checkNotNullParameter(improvedIndices, "improvedIndices");
        Intrinsics.checkNotNullParameter(grammarDetailsItems, "grammarDetailsItems");
        if (source == Source.BUDDY) {
            i = R.string.screen_study_buddy_mistake_details;
        } else {
            i = R.string.chats_conversation_free_speaking_grammar_details_header;
        }
        GrammarDetailsHeaderAdapter grammarDetailsHeaderAdapter = new GrammarDetailsHeaderAdapter(i, originalText, recognizedText, correctedText, incorrectMeaning, mistakeIndices, improvedIndices, new Function0() { // from class: com.lolaspeak.lolaspeak.modules.grammardetails.activity.GrammarDetailsActivity$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Unit displayGrammarDetails$lambda$0;
                displayGrammarDetails$lambda$0 = GrammarDetailsActivity.displayGrammarDetails$lambda$0(GrammarDetailsActivity.this);
                return displayGrammarDetails$lambda$0;
            }
        }, new Function0() { // from class: com.lolaspeak.lolaspeak.modules.grammardetails.activity.GrammarDetailsActivity$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Unit displayGrammarDetails$lambda$1;
                displayGrammarDetails$lambda$1 = GrammarDetailsActivity.displayGrammarDetails$lambda$1(GrammarDetailsActivity.this);
                return displayGrammarDetails$lambda$1;
            }
        });
        GrammarDetailsItemAdapter grammarDetailsItemAdapter = new GrammarDetailsItemAdapter(grammarDetailsItems);
        ActivityGrammarDetailsBinding activityGrammarDetailsBinding = this.binding;
        if (activityGrammarDetailsBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityGrammarDetailsBinding = null;
        }
        activityGrammarDetailsBinding.grammarDetailsRecyclerView.setAdapter(new ConcatAdapter((RecyclerView.Adapter<? extends RecyclerView.ViewHolder>[]) new RecyclerView.Adapter[]{grammarDetailsHeaderAdapter, grammarDetailsItemAdapter}));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit displayGrammarDetails$lambda$0(GrammarDetailsActivity grammarDetailsActivity) {
        GrammarDetailsInteractorInput grammarDetailsInteractorInput = grammarDetailsActivity.interactor;
        if (grammarDetailsInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            grammarDetailsInteractorInput = null;
        }
        grammarDetailsInteractorInput.requestToClose();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit displayGrammarDetails$lambda$1(GrammarDetailsActivity grammarDetailsActivity) {
        GrammarDetailsInteractorInput grammarDetailsInteractorInput = grammarDetailsActivity.interactor;
        if (grammarDetailsInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            grammarDetailsInteractorInput = null;
        }
        grammarDetailsInteractorInput.requestWordsCollectionSelector();
        return Unit.INSTANCE;
    }

    @Override // com.lolaspeak.lolaspeak.modules.grammardetails.activity.GrammarDetailsActivityInput
    public void displayWordsCollectionSelector() {
        GrammarDetailsRouterInput grammarDetailsRouterInput = this.router;
        if (grammarDetailsRouterInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("router");
            grammarDetailsRouterInput = null;
        }
        grammarDetailsRouterInput.openWordsCollectionSelector(this.wordsCollectionSelectorLauncher);
    }

    @Override // com.lolaspeak.lolaspeak.modules.grammardetails.activity.GrammarDetailsActivityInput
    public void displayFavoritesScreen(String phraseText, WordsCollectionKind wordsCollectionKind, int wordsUserPackId) {
        Intrinsics.checkNotNullParameter(phraseText, "phraseText");
        Intrinsics.checkNotNullParameter(wordsCollectionKind, "wordsCollectionKind");
        GrammarDetailsRouterInput grammarDetailsRouterInput = this.router;
        if (grammarDetailsRouterInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("router");
            grammarDetailsRouterInput = null;
        }
        grammarDetailsRouterInput.openFavoritesScreen(phraseText, wordsCollectionKind, wordsUserPackId);
    }
}
