package com.lolaspeak.lolaspeak.modules.favoritesadd.activity;

import android.content.res.Resources;
import android.os.Bundle;
import android.speech.tts.TextToSpeech;
import android.speech.tts.UtteranceProgressListener;
import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.view.MotionEvent;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.core.view.ViewGroupKt;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.CompositePageTransformer;
import androidx.viewpager2.widget.MarginPageTransformer;
import androidx.viewpager2.widget.ViewPager2;
import com.lolaspeak.lolaspeak.R;
import com.lolaspeak.lolaspeak.components.LocalizedActivity;
import com.lolaspeak.lolaspeak.databinding.ActivityFavoritesAddBinding;
import com.lolaspeak.lolaspeak.extensions.ViewExtKt;
import com.lolaspeak.lolaspeak.extensions.ViewGroupExtKt;
import com.lolaspeak.lolaspeak.helpers.BackgroundFactory;
import com.lolaspeak.lolaspeak.listeners.TouchClickListener;
import com.lolaspeak.lolaspeak.modules.favoritesadd.FavoritesAddConfigurator;
import com.lolaspeak.lolaspeak.modules.favoritesadd.adapters.FavoritesAddWordsAdapter;
import com.lolaspeak.lolaspeak.modules.favoritesadd.interactor.FavoritesAddInteractorInput;
import com.lolaspeak.lolaspeak.modules.favoritesadd.model.SelectableWordItem;
import com.lolaspeak.lolaspeak.modules.favoritesadd.model.SentenceToWordsItem;
import com.lolaspeak.lolaspeak.modules.favoritesadd.router.FavoritesAddRouterInput;
import java.util.List;
import java.util.Locale;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: FavoritesAddActivity.kt */
@Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 22\u00020\u00012\u00020\u0002:\u00012B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0012\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012H\u0014J\u0016\u0010\u0013\u001a\u00020\u00102\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bJ\b\u0010\u0014\u001a\u00020\u0010H\u0002J\b\u0010\u0015\u001a\u00020\u0010H\u0002J\b\u0010\u0016\u001a\u00020\u0010H\u0016J\u0010\u0010\u0017\u001a\u00020\u00102\u0006\u0010\u0018\u001a\u00020\u0019H\u0016J\u0010\u0010\u001a\u001a\u00020\u00102\u0006\u0010\u001b\u001a\u00020\u001cH\u0016J\b\u0010\u001d\u001a\u00020\u0010H\u0016J\u0010\u0010\u001e\u001a\u00020\u00102\u0006\u0010\u001f\u001a\u00020\u0019H\u0016J\u001e\u0010 \u001a\u00020\u00102\f\u0010!\u001a\b\u0012\u0004\u0012\u00020#0\"2\u0006\u0010$\u001a\u00020\u0019H\u0016J\u001e\u0010%\u001a\u00020\u00102\u0006\u0010&\u001a\u00020\u001c2\f\u0010'\u001a\b\u0012\u0004\u0012\u00020(0\"H\u0016J\u0018\u0010)\u001a\u00020\u00102\u0006\u0010*\u001a\u00020+2\u0006\u0010\u001f\u001a\u00020\u0019H\u0016J\b\u0010,\u001a\u00020\u0010H\u0016J\u0010\u0010-\u001a\u00020\u00102\u0006\u0010*\u001a\u00020+H\u0016J\u0010\u0010.\u001a\u00020\u00102\u0006\u0010*\u001a\u00020+H\u0016J\u0016\u0010/\u001a\b\u0018\u000100R\u00020\f2\u0006\u0010*\u001a\u00020+H\u0002J\b\u00101\u001a\u00020\u0010H\u0014R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000¨\u00063"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/favoritesadd/activity/FavoritesAddActivity;", "Lcom/lolaspeak/lolaspeak/components/LocalizedActivity;", "Lcom/lolaspeak/lolaspeak/modules/favoritesadd/activity/FavoritesAddActivityInput;", "<init>", "()V", "interactor", "Lcom/lolaspeak/lolaspeak/modules/favoritesadd/interactor/FavoritesAddInteractorInput;", "router", "Lcom/lolaspeak/lolaspeak/modules/favoritesadd/router/FavoritesAddRouterInput;", "binding", "Lcom/lolaspeak/lolaspeak/databinding/ActivityFavoritesAddBinding;", "wordsAdapter", "Lcom/lolaspeak/lolaspeak/modules/favoritesadd/adapters/FavoritesAddWordsAdapter;", "textToSpeech", "Landroid/speech/tts/TextToSpeech;", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "configure", "configureView", "textToSpeechFinished", "close", "displayLoaderState", "visible", "", "displayPlay", "text", "", "displayStop", "displayAddRemoveButtons", "isAdded", "displayWords", "words", "", "Lcom/lolaspeak/lolaspeak/modules/favoritesadd/model/SentenceToWordsItem;", "showTranslation", "displayPhraseText", "phraseText", "selectableWordItems", "Lcom/lolaspeak/lolaspeak/modules/favoritesadd/model/SelectableWordItem;", "displayWordCard", "position", "", "displayPlayButtons", "displayWordStopButton", "displayWordByIndex", "getWordViewHolder", "Lcom/lolaspeak/lolaspeak/modules/favoritesadd/adapters/FavoritesAddWordsAdapter$ViewHolder;", "onDestroy", "Companion", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class FavoritesAddActivity extends LocalizedActivity implements FavoritesAddActivityInput {
    public static final String COURSE_NAME_EXTRA = "COURSE_NAME_EXTRA";
    public static final String ENGLISH_LEVEL_EXTRA = "ENGLISH_LEVEL_EXTRA";
    public static final String EPISODE_ID_EXTRA = "EPISODE_ID_EXTRA";
    public static final String PHRASE_ID_EXTRA = "PHRASE_ID_EXTRA";
    public static final String PHRASE_TEXT_EXTRA = "PHRASE_TEXT_EXTRA";
    public static final String PHRASE_TRANSLATION_EXTRA = "PHRASE_TRANSLATION_EXTRA";
    public static final String PRONUNCIATION_PACK_ID_EXTRA = "PRONUNCIATION_PACK_ID_EXTRA";
    public static final String SPEAKER_NAME_EXTRA = "SPEAKER_NAME_EXTRA";
    public static final String TIP_ID_EXTRA = "TIP_ID_EXTRA";
    public static final String TOPIC_ID_EXTRA = "TOPIC_ID_EXTRA";
    public static final String WORDS_ADDED_SOURCE_EXTRA = "WORDS_ADDED_SOURCE_EXTRA";
    public static final String WORDS_COLLECTION_KIND_EXTRA = "WORDS_COLLECTION_KIND_EXTRA";
    public static final String WORDS_USER_PACK_ID_EXTRA = "WORDS_USER_PACK_ID_EXTRA";
    private ActivityFavoritesAddBinding binding;
    private FavoritesAddInteractorInput interactor;
    private FavoritesAddRouterInput router;
    private TextToSpeech textToSpeech;
    private FavoritesAddWordsAdapter wordsAdapter;

    /* compiled from: FavoritesAddActivity.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[SelectableWordItem.State.values().length];
            try {
                iArr[SelectableWordItem.State.DISABLED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[SelectableWordItem.State.NORMAL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[SelectableWordItem.State.SELECTED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    @Override // com.lolaspeak.lolaspeak.components.LocalizedActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ActivityFavoritesAddBinding inflate = ActivityFavoritesAddBinding.inflate(getLayoutInflater());
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        this.binding = inflate;
        FavoritesAddInteractorInput favoritesAddInteractorInput = null;
        if (inflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            inflate = null;
        }
        setContentView(inflate.getRoot());
        FavoritesAddConfigurator.INSTANCE.configure(this);
        configureView();
        FavoritesAddInteractorInput favoritesAddInteractorInput2 = this.interactor;
        if (favoritesAddInteractorInput2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
        } else {
            favoritesAddInteractorInput = favoritesAddInteractorInput2;
        }
        favoritesAddInteractorInput.initialize();
    }

    public final void configure(FavoritesAddInteractorInput interactor, FavoritesAddRouterInput router) {
        Intrinsics.checkNotNullParameter(interactor, "interactor");
        Intrinsics.checkNotNullParameter(router, "router");
        this.interactor = interactor;
        this.router = router;
    }

    private final void configureView() {
        FavoritesAddActivity favoritesAddActivity = this;
        TextToSpeech textToSpeech = new TextToSpeech(favoritesAddActivity, new TextToSpeech.OnInitListener() { // from class: com.lolaspeak.lolaspeak.modules.favoritesadd.activity.FavoritesAddActivity$$ExternalSyntheticLambda0
            @Override // android.speech.tts.TextToSpeech.OnInitListener
            public final void onInit(int i) {
                FavoritesAddActivity.configureView$lambda$0(FavoritesAddActivity.this, i);
            }
        });
        this.textToSpeech = textToSpeech;
        Intrinsics.checkNotNull(textToSpeech);
        textToSpeech.setOnUtteranceProgressListener(new UtteranceProgressListener() { // from class: com.lolaspeak.lolaspeak.modules.favoritesadd.activity.FavoritesAddActivity$configureView$2
            @Override // android.speech.tts.UtteranceProgressListener
            public void onStart(String utteranceId) {
            }

            @Override // android.speech.tts.UtteranceProgressListener
            public void onDone(String utteranceId) {
                FavoritesAddActivity.this.textToSpeechFinished();
            }

            @Override // android.speech.tts.UtteranceProgressListener
            public void onError(String utteranceId) {
                FavoritesAddActivity.this.textToSpeechFinished();
            }
        });
        final ActivityFavoritesAddBinding activityFavoritesAddBinding = this.binding;
        if (activityFavoritesAddBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityFavoritesAddBinding = null;
        }
        activityFavoritesAddBinding.closeButton.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.favoritesadd.activity.FavoritesAddActivity$$ExternalSyntheticLambda3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                FavoritesAddActivity.configureView$lambda$1$0(FavoritesAddActivity.this, view);
            }
        });
        activityFavoritesAddBinding.addButton.setBackground(BackgroundFactory.primaryButton$default(BackgroundFactory.INSTANCE, favoritesAddActivity, 0.0f, 0.0f, 6, null));
        activityFavoritesAddBinding.addButton.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.favoritesadd.activity.FavoritesAddActivity$$ExternalSyntheticLambda4
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                FavoritesAddActivity.configureView$lambda$1$1(ActivityFavoritesAddBinding.this, this, view);
            }
        });
        activityFavoritesAddBinding.removeButton.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.favoritesadd.activity.FavoritesAddActivity$$ExternalSyntheticLambda5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                FavoritesAddActivity.configureView$lambda$1$2(ActivityFavoritesAddBinding.this, this, view);
            }
        });
        activityFavoritesAddBinding.phraseTextView.setWordClickListener(new Function2() { // from class: com.lolaspeak.lolaspeak.modules.favoritesadd.activity.FavoritesAddActivity$$ExternalSyntheticLambda6
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                Unit configureView$lambda$1$3;
                configureView$lambda$1$3 = FavoritesAddActivity.configureView$lambda$1$3(FavoritesAddActivity.this, (String) obj, ((Integer) obj2).intValue());
                return configureView$lambda$1$3;
            }
        });
        View childAt = activityFavoritesAddBinding.wordsPager.getChildAt(0);
        Intrinsics.checkNotNull(childAt, "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView");
        ((RecyclerView) childAt).setOverScrollMode(2);
        CompositePageTransformer compositePageTransformer = new CompositePageTransformer();
        compositePageTransformer.addTransformer(new MarginPageTransformer((int) (16 * Resources.getSystem().getDisplayMetrics().density)));
        compositePageTransformer.addTransformer(new ViewPager2.PageTransformer() { // from class: com.lolaspeak.lolaspeak.modules.favoritesadd.activity.FavoritesAddActivity$$ExternalSyntheticLambda7
            @Override // androidx.viewpager2.widget.ViewPager2.PageTransformer
            public final void transformPage(View view, float f) {
                FavoritesAddActivity.configureView$lambda$1$4(view, f);
            }
        });
        activityFavoritesAddBinding.wordsPager.setPageTransformer(compositePageTransformer);
        activityFavoritesAddBinding.wordsPager.registerOnPageChangeCallback(new ViewPager2.OnPageChangeCallback() { // from class: com.lolaspeak.lolaspeak.modules.favoritesadd.activity.FavoritesAddActivity$configureView$3$6
            @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
            public void onPageSelected(int position) {
                FavoritesAddInteractorInput favoritesAddInteractorInput;
                super.onPageSelected(position);
                favoritesAddInteractorInput = FavoritesAddActivity.this.interactor;
                if (favoritesAddInteractorInput == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("interactor");
                    favoritesAddInteractorInput = null;
                }
                favoritesAddInteractorInput.setCurrentWordIndex(position);
                ViewPager2 wordsPager = activityFavoritesAddBinding.wordsPager;
                Intrinsics.checkNotNullExpressionValue(wordsPager, "wordsPager");
                ViewExtKt.performHapticFeedback(wordsPager);
                if (position == 0) {
                    activityFavoritesAddBinding.prevWordButton.setVisibility(4);
                } else {
                    activityFavoritesAddBinding.prevWordButton.setVisibility(0);
                }
                if (position == (activityFavoritesAddBinding.wordsPager.getAdapter() != null ? r2.getItemCount() : 0) - 1) {
                    activityFavoritesAddBinding.nextWordButton.setVisibility(4);
                } else {
                    activityFavoritesAddBinding.nextWordButton.setVisibility(0);
                }
            }
        });
        activityFavoritesAddBinding.prevWordButton.setOnTouchListener(new TouchClickListener(favoritesAddActivity, new Function1() { // from class: com.lolaspeak.lolaspeak.modules.favoritesadd.activity.FavoritesAddActivity$$ExternalSyntheticLambda8
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit configureView$lambda$1$5;
                configureView$lambda$1$5 = FavoritesAddActivity.configureView$lambda$1$5(ActivityFavoritesAddBinding.this, (MotionEvent) obj);
                return configureView$lambda$1$5;
            }
        }, new Function0() { // from class: com.lolaspeak.lolaspeak.modules.favoritesadd.activity.FavoritesAddActivity$$ExternalSyntheticLambda9
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Unit configureView$lambda$1$6;
                configureView$lambda$1$6 = FavoritesAddActivity.configureView$lambda$1$6(ActivityFavoritesAddBinding.this);
                return configureView$lambda$1$6;
            }
        }));
        activityFavoritesAddBinding.nextWordButton.setOnTouchListener(new TouchClickListener(favoritesAddActivity, new Function1() { // from class: com.lolaspeak.lolaspeak.modules.favoritesadd.activity.FavoritesAddActivity$$ExternalSyntheticLambda10
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit configureView$lambda$1$7;
                configureView$lambda$1$7 = FavoritesAddActivity.configureView$lambda$1$7(ActivityFavoritesAddBinding.this, (MotionEvent) obj);
                return configureView$lambda$1$7;
            }
        }, new Function0() { // from class: com.lolaspeak.lolaspeak.modules.favoritesadd.activity.FavoritesAddActivity$$ExternalSyntheticLambda11
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Unit configureView$lambda$1$8;
                configureView$lambda$1$8 = FavoritesAddActivity.configureView$lambda$1$8(ActivityFavoritesAddBinding.this);
                return configureView$lambda$1$8;
            }
        }));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void configureView$lambda$0(FavoritesAddActivity favoritesAddActivity, int i) {
        TextToSpeech textToSpeech;
        if (i == -1 || (textToSpeech = favoritesAddActivity.textToSpeech) == null) {
            return;
        }
        textToSpeech.setLanguage(Locale.US);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void configureView$lambda$1$0(FavoritesAddActivity favoritesAddActivity, View view) {
        FavoritesAddInteractorInput favoritesAddInteractorInput = favoritesAddActivity.interactor;
        if (favoritesAddInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            favoritesAddInteractorInput = null;
        }
        favoritesAddInteractorInput.close();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void configureView$lambda$1$1(ActivityFavoritesAddBinding activityFavoritesAddBinding, FavoritesAddActivity favoritesAddActivity, View view) {
        LinearLayout addButton = activityFavoritesAddBinding.addButton;
        Intrinsics.checkNotNullExpressionValue(addButton, "addButton");
        ViewGroupExtKt.setGroupEnabled(addButton, false);
        FavoritesAddInteractorInput favoritesAddInteractorInput = favoritesAddActivity.interactor;
        if (favoritesAddInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            favoritesAddInteractorInput = null;
        }
        favoritesAddInteractorInput.requestAdd();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void configureView$lambda$1$2(ActivityFavoritesAddBinding activityFavoritesAddBinding, FavoritesAddActivity favoritesAddActivity, View view) {
        activityFavoritesAddBinding.removeButton.setEnabled(false);
        FavoritesAddInteractorInput favoritesAddInteractorInput = favoritesAddActivity.interactor;
        if (favoritesAddInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            favoritesAddInteractorInput = null;
        }
        favoritesAddInteractorInput.requestRemove();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit configureView$lambda$1$3(FavoritesAddActivity favoritesAddActivity, String str, int i) {
        Intrinsics.checkNotNullParameter(str, "<unused var>");
        FavoritesAddInteractorInput favoritesAddInteractorInput = favoritesAddActivity.interactor;
        if (favoritesAddInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            favoritesAddInteractorInput = null;
        }
        favoritesAddInteractorInput.setCurrentWordByTextClick(i);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void configureView$lambda$1$4(View page, float f) {
        Intrinsics.checkNotNullParameter(page, "page");
        page.setAlpha(1.0f - (Math.min(1.0f, Math.abs(f)) * 0.7f));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit configureView$lambda$1$5(ActivityFavoritesAddBinding activityFavoritesAddBinding, MotionEvent motionEvent) {
        Intrinsics.checkNotNullParameter(motionEvent, "motionEvent");
        activityFavoritesAddBinding.wordsPager.dispatchTouchEvent(motionEvent);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit configureView$lambda$1$6(ActivityFavoritesAddBinding activityFavoritesAddBinding) {
        activityFavoritesAddBinding.wordsPager.setCurrentItem(r1.getCurrentItem() - 1);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit configureView$lambda$1$7(ActivityFavoritesAddBinding activityFavoritesAddBinding, MotionEvent motionEvent) {
        Intrinsics.checkNotNullParameter(motionEvent, "motionEvent");
        activityFavoritesAddBinding.wordsPager.dispatchTouchEvent(motionEvent);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit configureView$lambda$1$8(ActivityFavoritesAddBinding activityFavoritesAddBinding) {
        ViewPager2 viewPager2 = activityFavoritesAddBinding.wordsPager;
        viewPager2.setCurrentItem(viewPager2.getCurrentItem() + 1);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void textToSpeechFinished() {
        FavoritesAddInteractorInput favoritesAddInteractorInput = this.interactor;
        if (favoritesAddInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            favoritesAddInteractorInput = null;
        }
        favoritesAddInteractorInput.requestSpeechFinished();
    }

    @Override // com.lolaspeak.lolaspeak.modules.favoritesadd.activity.FavoritesAddActivityInput
    public void close() {
        FavoritesAddRouterInput favoritesAddRouterInput = this.router;
        if (favoritesAddRouterInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("router");
            favoritesAddRouterInput = null;
        }
        favoritesAddRouterInput.close();
    }

    @Override // com.lolaspeak.lolaspeak.modules.favoritesadd.activity.FavoritesAddActivityInput
    public void displayLoaderState(boolean visible) {
        ActivityFavoritesAddBinding activityFavoritesAddBinding = this.binding;
        if (activityFavoritesAddBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityFavoritesAddBinding = null;
        }
        LinearLayout loader = activityFavoritesAddBinding.loader;
        Intrinsics.checkNotNullExpressionValue(loader, "loader");
        loader.setVisibility(visible ? 0 : 8);
    }

    @Override // com.lolaspeak.lolaspeak.modules.favoritesadd.activity.FavoritesAddActivityInput
    public void displayPlay(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        TextToSpeech textToSpeech = this.textToSpeech;
        if (textToSpeech != null) {
            textToSpeech.speak(text, 0, null, UUID.randomUUID().toString());
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.favoritesadd.activity.FavoritesAddActivityInput
    public void displayStop() {
        TextToSpeech textToSpeech = this.textToSpeech;
        if (textToSpeech != null) {
            textToSpeech.stop();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.favoritesadd.activity.FavoritesAddActivityInput
    public void displayAddRemoveButtons(boolean isAdded) {
        ActivityFavoritesAddBinding activityFavoritesAddBinding = this.binding;
        if (activityFavoritesAddBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityFavoritesAddBinding = null;
        }
        if (isAdded) {
            activityFavoritesAddBinding.addButton.setVisibility(8);
            activityFavoritesAddBinding.removeButton.setVisibility(0);
            activityFavoritesAddBinding.removeButton.setEnabled(true);
        } else {
            activityFavoritesAddBinding.removeButton.setVisibility(8);
            activityFavoritesAddBinding.addButton.setVisibility(0);
            LinearLayout addButton = activityFavoritesAddBinding.addButton;
            Intrinsics.checkNotNullExpressionValue(addButton, "addButton");
            ViewGroupExtKt.setGroupEnabled(addButton, true);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.favoritesadd.activity.FavoritesAddActivityInput
    public void displayWords(List<SentenceToWordsItem> words, boolean showTranslation) {
        Intrinsics.checkNotNullParameter(words, "words");
        ActivityFavoritesAddBinding activityFavoritesAddBinding = null;
        if (!words.isEmpty()) {
            ActivityFavoritesAddBinding activityFavoritesAddBinding2 = this.binding;
            if (activityFavoritesAddBinding2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityFavoritesAddBinding2 = null;
            }
            activityFavoritesAddBinding2.wordsPager.setOffscreenPageLimit(words.size());
        }
        this.wordsAdapter = new FavoritesAddWordsAdapter(words, showTranslation, new Function0() { // from class: com.lolaspeak.lolaspeak.modules.favoritesadd.activity.FavoritesAddActivity$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Unit displayWords$lambda$0;
                displayWords$lambda$0 = FavoritesAddActivity.displayWords$lambda$0(FavoritesAddActivity.this);
                return displayWords$lambda$0;
            }
        }, new Function0() { // from class: com.lolaspeak.lolaspeak.modules.favoritesadd.activity.FavoritesAddActivity$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Unit displayWords$lambda$1;
                displayWords$lambda$1 = FavoritesAddActivity.displayWords$lambda$1(FavoritesAddActivity.this);
                return displayWords$lambda$1;
            }
        });
        ActivityFavoritesAddBinding activityFavoritesAddBinding3 = this.binding;
        if (activityFavoritesAddBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            activityFavoritesAddBinding = activityFavoritesAddBinding3;
        }
        activityFavoritesAddBinding.wordsPager.setAdapter(this.wordsAdapter);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit displayWords$lambda$0(FavoritesAddActivity favoritesAddActivity) {
        FavoritesAddInteractorInput favoritesAddInteractorInput = favoritesAddActivity.interactor;
        if (favoritesAddInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            favoritesAddInteractorInput = null;
        }
        favoritesAddInteractorInput.requestPlay();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit displayWords$lambda$1(FavoritesAddActivity favoritesAddActivity) {
        FavoritesAddInteractorInput favoritesAddInteractorInput = favoritesAddActivity.interactor;
        if (favoritesAddInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            favoritesAddInteractorInput = null;
        }
        favoritesAddInteractorInput.requestStop();
        return Unit.INSTANCE;
    }

    @Override // com.lolaspeak.lolaspeak.modules.favoritesadd.activity.FavoritesAddActivityInput
    public void displayPhraseText(String phraseText, List<SelectableWordItem> selectableWordItems) {
        int i;
        Intrinsics.checkNotNullParameter(phraseText, "phraseText");
        Intrinsics.checkNotNullParameter(selectableWordItems, "selectableWordItems");
        SpannableString spannableString = new SpannableString(phraseText);
        for (SelectableWordItem selectableWordItem : selectableWordItems) {
            int i2 = WhenMappings.$EnumSwitchMapping$0[selectableWordItem.getState().ordinal()];
            if (i2 == 1) {
                i = R.color.interface_int04;
            } else if (i2 == 2) {
                i = R.color.text_label03;
            } else {
                if (i2 != 3) {
                    throw new NoWhenBranchMatchedException();
                }
                i = R.color.text_label01;
            }
            if (selectableWordItem.getStartIndex() >= 0 && selectableWordItem.getEndIndex() <= phraseText.length()) {
                try {
                    spannableString.setSpan(new ForegroundColorSpan(ContextCompat.getColor(this, i)), selectableWordItem.getStartIndex(), selectableWordItem.getEndIndex(), 33);
                } catch (Exception unused) {
                }
            }
        }
        ActivityFavoritesAddBinding activityFavoritesAddBinding = this.binding;
        if (activityFavoritesAddBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityFavoritesAddBinding = null;
        }
        activityFavoritesAddBinding.phraseTextView.setText(spannableString, TextView.BufferType.SPANNABLE);
    }

    @Override // com.lolaspeak.lolaspeak.modules.favoritesadd.activity.FavoritesAddActivityInput
    public void displayWordCard(int position, boolean isAdded) {
        FavoritesAddWordsAdapter.ViewHolder wordViewHolder = getWordViewHolder(position);
        if (wordViewHolder != null) {
            wordViewHolder.setViewState(isAdded);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.favoritesadd.activity.FavoritesAddActivityInput
    public void displayPlayButtons() {
        FavoritesAddWordsAdapter favoritesAddWordsAdapter = this.wordsAdapter;
        if (favoritesAddWordsAdapter != null) {
            Intrinsics.checkNotNull(favoritesAddWordsAdapter);
            int itemCount = favoritesAddWordsAdapter.getItemCount();
            for (int i = 0; i < itemCount; i++) {
                FavoritesAddWordsAdapter.ViewHolder wordViewHolder = getWordViewHolder(i);
                if (wordViewHolder != null) {
                    wordViewHolder.showPlayButton();
                }
            }
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.favoritesadd.activity.FavoritesAddActivityInput
    public void displayWordStopButton(int position) {
        FavoritesAddWordsAdapter.ViewHolder wordViewHolder = getWordViewHolder(position);
        if (wordViewHolder != null) {
            wordViewHolder.showStopButton();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.favoritesadd.activity.FavoritesAddActivityInput
    public void displayWordByIndex(int position) {
        ActivityFavoritesAddBinding activityFavoritesAddBinding = this.binding;
        if (activityFavoritesAddBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityFavoritesAddBinding = null;
        }
        activityFavoritesAddBinding.wordsPager.setCurrentItem(position);
    }

    private final FavoritesAddWordsAdapter.ViewHolder getWordViewHolder(int position) {
        ActivityFavoritesAddBinding activityFavoritesAddBinding = this.binding;
        if (activityFavoritesAddBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityFavoritesAddBinding = null;
        }
        ViewPager2 wordsPager = activityFavoritesAddBinding.wordsPager;
        Intrinsics.checkNotNullExpressionValue(wordsPager, "wordsPager");
        View view = ViewGroupKt.get(wordsPager, 0);
        Intrinsics.checkNotNull(view, "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView");
        RecyclerView.ViewHolder findViewHolderForAdapterPosition = ((RecyclerView) view).findViewHolderForAdapterPosition(position);
        if (findViewHolderForAdapterPosition instanceof FavoritesAddWordsAdapter.ViewHolder) {
            return (FavoritesAddWordsAdapter.ViewHolder) findViewHolderForAdapterPosition;
        }
        return null;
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
    }
}
