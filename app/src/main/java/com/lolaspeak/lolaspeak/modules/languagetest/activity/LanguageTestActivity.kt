package com.lolaspeak.lolaspeak.modules.languagetest.activity;

import android.animation.ValueAnimator;
import android.content.Intent;
import android.content.res.Resources;
import android.media.MediaPlayer;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.activity.OnBackPressedCallback;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.Insets;
import androidx.core.view.OnApplyWindowInsetsListener;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.viewpager2.widget.ViewPager2;
import com.lolaspeak.lolaspeak.R;
import com.lolaspeak.lolaspeak.components.LocalizedActivity;
import com.lolaspeak.lolaspeak.components.RewardProgress;
import com.lolaspeak.lolaspeak.components.TimerView;
import com.lolaspeak.lolaspeak.databinding.ActivityLanguageTestBinding;
import com.lolaspeak.lolaspeak.databinding.GrammarTestResultsBinding;
import com.lolaspeak.lolaspeak.databinding.VocabularyTestResultsBinding;
import com.lolaspeak.lolaspeak.extensions.ContextExtKt;
import com.lolaspeak.lolaspeak.extensions.ResourcesExtKt;
import com.lolaspeak.lolaspeak.extensions.ViewExtKt;
import com.lolaspeak.lolaspeak.helpers.BackgroundFactory;
import com.lolaspeak.lolaspeak.helpers.UIHelper;
import com.lolaspeak.lolaspeak.modules.languagetest.LanguageTestConfigurator;
import com.lolaspeak.lolaspeak.modules.languagetest.adapters.GrammarTestPageAdapter;
import com.lolaspeak.lolaspeak.modules.languagetest.adapters.LexicalTestPageAdapter;
import com.lolaspeak.lolaspeak.modules.languagetest.adapters.VocabularyTestPageAdapter;
import com.lolaspeak.lolaspeak.modules.languagetest.interactor.LanguageTestInteractorInput;
import com.lolaspeak.lolaspeak.modules.languagetest.model.NextDate;
import com.lolaspeak.lolaspeak.modules.languagetest.model.VocabularyTestPage;
import com.lolaspeak.lolaspeak.modules.languagetest.model.VocabularyTestWordsLevel;
import com.lolaspeak.lolaspeak.modules.languagetest.router.LanguageTestRouterInput;
import com.lolaspeak.lolaspeak.networking.model.firstlaunch.GrammarTestItem;
import com.lolaspeak.lolaspeak.networking.model.firstlaunch.LexicalTestItem;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.CharsKt;
import kotlin.text.StringsKt;

/* compiled from: LanguageTestActivity.kt */
@Metadata(d1 = {"\u0000\u009c\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 S2\u00020\u00012\u00020\u0002:\u0001SB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0012\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019H\u0014J\u0016\u0010\u001a\u001a\u00020\u00172\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bJ\b\u0010\u001b\u001a\u00020\u0017H\u0002J\u0010\u0010\u001c\u001a\u00020\u00172\u0006\u0010\u001d\u001a\u00020\u001eH\u0002J\u0010\u0010\u001f\u001a\u00020\u00172\u0006\u0010 \u001a\u00020!H\u0002J\b\u0010\"\u001a\u00020\u0017H\u0002J\b\u0010#\u001a\u00020\u0017H\u0016J\u0010\u0010$\u001a\u00020\u00172\u0006\u0010%\u001a\u00020&H\u0016J\u0016\u0010'\u001a\u00020\u00172\f\u0010(\u001a\b\u0012\u0004\u0012\u00020*0)H\u0016J\u0010\u0010+\u001a\u00020\u00172\u0006\u0010,\u001a\u00020-H\u0016J\u0018\u0010.\u001a\u00020\u00172\u0006\u0010/\u001a\u00020-2\u0006\u00100\u001a\u00020-H\u0016J\b\u00101\u001a\u00020\u0017H\u0016J\u0018\u00102\u001a\u00020\u00172\u0006\u0010/\u001a\u00020-2\u0006\u00100\u001a\u00020-H\u0002J\u0010\u00103\u001a\u00020\u00172\u0006\u00104\u001a\u00020&H\u0016J\b\u00105\u001a\u00020\u0017H\u0016J\b\u00106\u001a\u00020\u0017H\u0016J\u0016\u00107\u001a\u00020\u00172\f\u00108\u001a\b\u0012\u0004\u0012\u0002090)H\u0016J\b\u0010:\u001a\u00020\u0017H\u0016J\b\u0010;\u001a\u00020\u0017H\u0016J\b\u0010<\u001a\u00020\u0017H\u0016J\b\u0010=\u001a\u00020\u0017H\u0016J\u0010\u0010>\u001a\u00020\u00172\u0006\u0010,\u001a\u00020-H\u0016J\u0018\u0010?\u001a\u00020\u00172\u0006\u0010@\u001a\u00020A2\u0006\u0010B\u001a\u00020AH\u0016J\u0016\u0010C\u001a\u00020\u00172\f\u0010D\u001a\b\u0012\u0004\u0012\u00020E0)H\u0016J\b\u0010F\u001a\u00020\u0017H\u0016J\b\u0010G\u001a\u00020\u0017H\u0016J\u0010\u0010H\u001a\u00020\u00172\u0006\u0010,\u001a\u00020-H\u0016J\b\u0010I\u001a\u00020\u0017H\u0016J \u0010J\u001a\u00020\u00172\u0006\u0010K\u001a\u00020-2\u0006\u0010L\u001a\u00020A2\u0006\u0010M\u001a\u00020-H\u0016J\b\u0010N\u001a\u00020\u0017H\u0002J\u0018\u0010O\u001a\u00020\u00172\u0006\u0010@\u001a\u00020A2\u0006\u0010B\u001a\u00020AH\u0002J\b\u0010P\u001a\u00020QH\u0002J\b\u0010R\u001a\u00020\u0017H\u0014R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006T"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/languagetest/activity/LanguageTestActivity;", "Lcom/lolaspeak/lolaspeak/components/LocalizedActivity;", "Lcom/lolaspeak/lolaspeak/modules/languagetest/activity/LanguageTestActivityInput;", "<init>", "()V", "interactor", "Lcom/lolaspeak/lolaspeak/modules/languagetest/interactor/LanguageTestInteractorInput;", "router", "Lcom/lolaspeak/lolaspeak/modules/languagetest/router/LanguageTestRouterInput;", "binding", "Lcom/lolaspeak/lolaspeak/databinding/ActivityLanguageTestBinding;", "vocabularyTestPageAdapter", "Lcom/lolaspeak/lolaspeak/modules/languagetest/adapters/VocabularyTestPageAdapter;", "grammarTestPageAdapter", "Lcom/lolaspeak/lolaspeak/modules/languagetest/adapters/GrammarTestPageAdapter;", "lexicalTestPageAdapter", "Lcom/lolaspeak/lolaspeak/modules/languagetest/adapters/LexicalTestPageAdapter;", "fillingProgressAudioPlayer", "Landroid/media/MediaPlayer;", "fillingProgressCompletedAudioPlayer", "resultIntent", "Landroid/content/Intent;", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "configure", "configureView", "setInvitationTimeTextColor", "textView", "Landroid/widget/TextView;", "setInvitationLogoSize", "imageView", "Landroid/widget/ImageView;", "setupBackPressedHandler", "close", "displayLoaderState", "visible", "", "displayVocabularyPages", "vocabularyPages", "", "Lcom/lolaspeak/lolaspeak/modules/languagetest/model/VocabularyTestPage;", "displayVocabularyPage", "index", "", "displayVocabularyTestResult", "vocabSizeToday", "vocabSizeNext", "displayVocabularyTestResultHidden", "animateVocabularyTestResult", "displayStartPracticeAfterResult", "startPracticeAfter", "displayTestCompletedActivityResult", "displayPrepareScreen", "displayGrammarPages", "grammarPages", "Lcom/lolaspeak/lolaspeak/networking/model/firstlaunch/GrammarTestItem;", "displayGrammarTestInvitation", "displayGrammarTest", "displayGrammarTestHidden", "displayGrammarTestResultHidden", "displayGrammarPage", "displayGrammarTestResult", "levelToday", "", "levelNext", "displayLexicalPages", "lexicalPages", "Lcom/lolaspeak/lolaspeak/networking/model/firstlaunch/LexicalTestItem;", "displayLexicalTestInvitation", "displayLexicalTest", "displayLexicalPage", "displayStopLexicalTestTimer", "displayLexicalTestResult", "quality", "percentage", "seconds", "stopProgressAudio", "animateGrammarTestResult", "calculateNextDate", "Lcom/lolaspeak/lolaspeak/modules/languagetest/model/NextDate;", "onDestroy", "Companion", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class LanguageTestActivity extends LocalizedActivity implements LanguageTestActivityInput {
    public static final String SHOW_EXTENDED_TEST_EXTRA = "SHOW_EXTENDED_TEST_EXTRA";
    public static final String SHOW_PREPARE_SCREEN_EXTRA = "SHOW_PREPARE_SCREEN_EXTRA";
    public static final String START_PRACTICE_AFTER_EXTRA = "START_PRACTICE_AFTER_EXTRA";
    public static final String VOCABULARY_TEST_COMPLETED_EXTRA = "VOCABULARY_TEST_COMPLETED_EXTRA";
    private ActivityLanguageTestBinding binding;
    private MediaPlayer fillingProgressAudioPlayer;
    private MediaPlayer fillingProgressCompletedAudioPlayer;
    private GrammarTestPageAdapter grammarTestPageAdapter;
    private LanguageTestInteractorInput interactor;
    private LexicalTestPageAdapter lexicalTestPageAdapter;
    private final Intent resultIntent = new Intent();
    private LanguageTestRouterInput router;
    private VocabularyTestPageAdapter vocabularyTestPageAdapter;

    @Override // com.lolaspeak.lolaspeak.components.LocalizedActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ActivityLanguageTestBinding inflate = ActivityLanguageTestBinding.inflate(getLayoutInflater());
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        this.binding = inflate;
        LanguageTestInteractorInput languageTestInteractorInput = null;
        if (inflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            inflate = null;
        }
        setContentView(inflate.getRoot());
        LanguageTestConfigurator.INSTANCE.configure(this);
        configureView();
        LanguageTestInteractorInput languageTestInteractorInput2 = this.interactor;
        if (languageTestInteractorInput2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
        } else {
            languageTestInteractorInput = languageTestInteractorInput2;
        }
        languageTestInteractorInput.initialize();
    }

    public final void configure(LanguageTestInteractorInput interactor, LanguageTestRouterInput router) {
        Intrinsics.checkNotNullParameter(interactor, "interactor");
        Intrinsics.checkNotNullParameter(router, "router");
        this.interactor = interactor;
        this.router = router;
    }

    private final void configureView() {
        final ActivityLanguageTestBinding activityLanguageTestBinding;
        LanguageTestActivity languageTestActivity = this;
        this.fillingProgressAudioPlayer = MediaPlayer.create(languageTestActivity, R.raw.filling_progress);
        this.fillingProgressCompletedAudioPlayer = MediaPlayer.create(languageTestActivity, R.raw.success);
        ActivityLanguageTestBinding activityLanguageTestBinding2 = this.binding;
        LexicalTestPageAdapter lexicalTestPageAdapter = null;
        if (activityLanguageTestBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityLanguageTestBinding = null;
        } else {
            activityLanguageTestBinding = activityLanguageTestBinding2;
        }
        ViewCompat.setOnApplyWindowInsetsListener(activityLanguageTestBinding.getRoot(), new OnApplyWindowInsetsListener() { // from class: com.lolaspeak.lolaspeak.modules.languagetest.activity.LanguageTestActivity$$ExternalSyntheticLambda9
            @Override // androidx.core.view.OnApplyWindowInsetsListener
            public final WindowInsetsCompat onApplyWindowInsets(View view, WindowInsetsCompat windowInsetsCompat) {
                WindowInsetsCompat configureView$lambda$0$0;
                configureView$lambda$0$0 = LanguageTestActivity.configureView$lambda$0$0(LanguageTestActivity.this, activityLanguageTestBinding, view, windowInsetsCompat);
                return configureView$lambda$0$0;
            }
        });
        activityLanguageTestBinding.closeButton.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.languagetest.activity.LanguageTestActivity$$ExternalSyntheticLambda10
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                LanguageTestActivity.configureView$lambda$0$1(LanguageTestActivity.this, view);
            }
        });
        activityLanguageTestBinding.nextButton.setBackground(BackgroundFactory.primaryButton$default(BackgroundFactory.INSTANCE, languageTestActivity, 0.0f, 0.0f, 6, null));
        activityLanguageTestBinding.nextButton.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.languagetest.activity.LanguageTestActivity$$ExternalSyntheticLambda11
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                LanguageTestActivity.configureView$lambda$0$2(LanguageTestActivity.this, view);
            }
        });
        activityLanguageTestBinding.skipButton.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.languagetest.activity.LanguageTestActivity$$ExternalSyntheticLambda12
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                LanguageTestActivity.configureView$lambda$0$3(LanguageTestActivity.this, view);
            }
        });
        activityLanguageTestBinding.vocabularyPager.setOffscreenPageLimit(2);
        activityLanguageTestBinding.vocabularyPager.setUserInputEnabled(false);
        this.vocabularyTestPageAdapter = new VocabularyTestPageAdapter(new Function2() { // from class: com.lolaspeak.lolaspeak.modules.languagetest.activity.LanguageTestActivity$$ExternalSyntheticLambda13
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                Unit configureView$lambda$0$4;
                configureView$lambda$0$4 = LanguageTestActivity.configureView$lambda$0$4(LanguageTestActivity.this, (VocabularyTestWordsLevel) obj, (List) obj2);
                return configureView$lambda$0$4;
            }
        });
        ViewPager2 viewPager2 = activityLanguageTestBinding.vocabularyPager;
        VocabularyTestPageAdapter vocabularyTestPageAdapter = this.vocabularyTestPageAdapter;
        if (vocabularyTestPageAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("vocabularyTestPageAdapter");
            vocabularyTestPageAdapter = null;
        }
        viewPager2.setAdapter(vocabularyTestPageAdapter);
        activityLanguageTestBinding.grammarPager.setOffscreenPageLimit(2);
        activityLanguageTestBinding.grammarPager.setUserInputEnabled(false);
        this.grammarTestPageAdapter = new GrammarTestPageAdapter(new Function2() { // from class: com.lolaspeak.lolaspeak.modules.languagetest.activity.LanguageTestActivity$$ExternalSyntheticLambda14
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                Unit configureView$lambda$0$5;
                configureView$lambda$0$5 = LanguageTestActivity.configureView$lambda$0$5(ActivityLanguageTestBinding.this, this, ((Integer) obj).intValue(), ((Boolean) obj2).booleanValue());
                return configureView$lambda$0$5;
            }
        });
        ViewPager2 viewPager22 = activityLanguageTestBinding.grammarPager;
        GrammarTestPageAdapter grammarTestPageAdapter = this.grammarTestPageAdapter;
        if (grammarTestPageAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("grammarTestPageAdapter");
            grammarTestPageAdapter = null;
        }
        viewPager22.setAdapter(grammarTestPageAdapter);
        activityLanguageTestBinding.lexicalPager.setOffscreenPageLimit(2);
        activityLanguageTestBinding.lexicalPager.setUserInputEnabled(false);
        this.lexicalTestPageAdapter = new LexicalTestPageAdapter(new Function2() { // from class: com.lolaspeak.lolaspeak.modules.languagetest.activity.LanguageTestActivity$$ExternalSyntheticLambda15
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                Unit configureView$lambda$0$6;
                configureView$lambda$0$6 = LanguageTestActivity.configureView$lambda$0$6(ActivityLanguageTestBinding.this, this, ((Integer) obj).intValue(), ((Boolean) obj2).booleanValue());
                return configureView$lambda$0$6;
            }
        });
        ViewPager2 viewPager23 = activityLanguageTestBinding.lexicalPager;
        LexicalTestPageAdapter lexicalTestPageAdapter2 = this.lexicalTestPageAdapter;
        if (lexicalTestPageAdapter2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("lexicalTestPageAdapter");
        } else {
            lexicalTestPageAdapter = lexicalTestPageAdapter2;
        }
        viewPager23.setAdapter(lexicalTestPageAdapter);
        activityLanguageTestBinding.vocabularyTestResults.resultsAnimation.setAnimation("vocabulary_test_results.json");
        activityLanguageTestBinding.grammarTestResults.resultsAnimation.setAnimation("vocabulary_test_results.json");
        activityLanguageTestBinding.prepareAnimation.setAnimation("vocabulary_test_prepare.json");
        activityLanguageTestBinding.prepareAnimation.setRepeatMode(1);
        activityLanguageTestBinding.prepareAnimation.setRepeatCount(-1);
        TextView timeTextView = activityLanguageTestBinding.grammarTestInvitation.timeTextView;
        Intrinsics.checkNotNullExpressionValue(timeTextView, "timeTextView");
        setInvitationTimeTextColor(timeTextView);
        TextView timeTextView2 = activityLanguageTestBinding.lexicalTestInvitation.timeTextView;
        Intrinsics.checkNotNullExpressionValue(timeTextView2, "timeTextView");
        setInvitationTimeTextColor(timeTextView2);
        ImageView logoImage = activityLanguageTestBinding.grammarTestInvitation.logoImage;
        Intrinsics.checkNotNullExpressionValue(logoImage, "logoImage");
        setInvitationLogoSize(logoImage);
        ImageView logoImage2 = activityLanguageTestBinding.lexicalTestInvitation.logoImage;
        Intrinsics.checkNotNullExpressionValue(logoImage2, "logoImage");
        setInvitationLogoSize(logoImage2);
        setupBackPressedHandler();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final WindowInsetsCompat configureView$lambda$0$0(LanguageTestActivity languageTestActivity, ActivityLanguageTestBinding activityLanguageTestBinding, View v, WindowInsetsCompat insets) {
        Intrinsics.checkNotNullParameter(v, "v");
        Intrinsics.checkNotNullParameter(insets, "insets");
        Insets insets2 = insets.getInsets(WindowInsetsCompat.Type.systemBars() | WindowInsetsCompat.Type.displayCutout());
        Intrinsics.checkNotNullExpressionValue(insets2, "getInsets(...)");
        int dip2px = insets2.bottom + UIHelper.dip2px(languageTestActivity, 76.0f);
        ConstraintLayout prepareScreen = activityLanguageTestBinding.prepareScreen;
        Intrinsics.checkNotNullExpressionValue(prepareScreen, "prepareScreen");
        ConstraintLayout constraintLayout = prepareScreen;
        constraintLayout.setPadding(constraintLayout.getPaddingLeft(), constraintLayout.getPaddingTop(), constraintLayout.getPaddingRight(), dip2px);
        ConstraintLayout vocabularyTestContainer = activityLanguageTestBinding.vocabularyTestContainer;
        Intrinsics.checkNotNullExpressionValue(vocabularyTestContainer, "vocabularyTestContainer");
        ConstraintLayout constraintLayout2 = vocabularyTestContainer;
        constraintLayout2.setPadding(constraintLayout2.getPaddingLeft(), constraintLayout2.getPaddingTop(), constraintLayout2.getPaddingRight(), dip2px);
        FrameLayout vocabularyTestResultsContainer = activityLanguageTestBinding.vocabularyTestResultsContainer;
        Intrinsics.checkNotNullExpressionValue(vocabularyTestResultsContainer, "vocabularyTestResultsContainer");
        FrameLayout frameLayout = vocabularyTestResultsContainer;
        frameLayout.setPadding(frameLayout.getPaddingLeft(), frameLayout.getPaddingTop(), frameLayout.getPaddingRight(), dip2px);
        ViewPager2 grammarPager = activityLanguageTestBinding.grammarPager;
        Intrinsics.checkNotNullExpressionValue(grammarPager, "grammarPager");
        ViewPager2 viewPager2 = grammarPager;
        viewPager2.setPadding(viewPager2.getPaddingLeft(), viewPager2.getPaddingTop(), viewPager2.getPaddingRight(), dip2px);
        FrameLayout grammarTestResultsContainer = activityLanguageTestBinding.grammarTestResultsContainer;
        Intrinsics.checkNotNullExpressionValue(grammarTestResultsContainer, "grammarTestResultsContainer");
        FrameLayout frameLayout2 = grammarTestResultsContainer;
        frameLayout2.setPadding(frameLayout2.getPaddingLeft(), frameLayout2.getPaddingTop(), frameLayout2.getPaddingRight(), dip2px);
        ViewPager2 lexicalPager = activityLanguageTestBinding.lexicalPager;
        Intrinsics.checkNotNullExpressionValue(lexicalPager, "lexicalPager");
        ViewPager2 viewPager22 = lexicalPager;
        viewPager22.setPadding(viewPager22.getPaddingLeft(), viewPager22.getPaddingTop(), viewPager22.getPaddingRight(), dip2px);
        FrameLayout lexicalTestResultsContainer = activityLanguageTestBinding.lexicalTestResultsContainer;
        Intrinsics.checkNotNullExpressionValue(lexicalTestResultsContainer, "lexicalTestResultsContainer");
        FrameLayout frameLayout3 = lexicalTestResultsContainer;
        frameLayout3.setPadding(frameLayout3.getPaddingLeft(), frameLayout3.getPaddingTop(), frameLayout3.getPaddingRight(), dip2px);
        LinearLayout bottomButtonsContainer = activityLanguageTestBinding.bottomButtonsContainer;
        Intrinsics.checkNotNullExpressionValue(bottomButtonsContainer, "bottomButtonsContainer");
        LinearLayout linearLayout = bottomButtonsContainer;
        linearLayout.setPadding(linearLayout.getPaddingLeft(), linearLayout.getPaddingTop(), linearLayout.getPaddingRight(), insets2.bottom);
        return insets;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void configureView$lambda$0$1(LanguageTestActivity languageTestActivity, View view) {
        LanguageTestInteractorInput languageTestInteractorInput = languageTestActivity.interactor;
        if (languageTestInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            languageTestInteractorInput = null;
        }
        languageTestInteractorInput.requestToClose();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void configureView$lambda$0$2(LanguageTestActivity languageTestActivity, View view) {
        Intrinsics.checkNotNull(view);
        ViewExtKt.performHapticFeedback(view);
        LanguageTestInteractorInput languageTestInteractorInput = languageTestActivity.interactor;
        if (languageTestInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            languageTestInteractorInput = null;
        }
        languageTestInteractorInput.requestNextPage();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void configureView$lambda$0$3(LanguageTestActivity languageTestActivity, View view) {
        Intrinsics.checkNotNull(view);
        ViewExtKt.performHapticFeedback(view);
        LanguageTestInteractorInput languageTestInteractorInput = languageTestActivity.interactor;
        if (languageTestInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            languageTestInteractorInput = null;
        }
        languageTestInteractorInput.requestSkipPage();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit configureView$lambda$0$4(LanguageTestActivity languageTestActivity, VocabularyTestWordsLevel level, List items) {
        Intrinsics.checkNotNullParameter(level, "level");
        Intrinsics.checkNotNullParameter(items, "items");
        LanguageTestInteractorInput languageTestInteractorInput = languageTestActivity.interactor;
        if (languageTestInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            languageTestInteractorInput = null;
        }
        languageTestInteractorInput.onSelectionChanged(level, items);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit configureView$lambda$0$5(ActivityLanguageTestBinding activityLanguageTestBinding, final LanguageTestActivity languageTestActivity, final int i, final boolean z) {
        ViewPager2 grammarPager = activityLanguageTestBinding.grammarPager;
        Intrinsics.checkNotNullExpressionValue(grammarPager, "grammarPager");
        ViewExtKt.performHapticFeedback(grammarPager);
        activityLanguageTestBinding.grammarPager.postDelayed(new Runnable() { // from class: com.lolaspeak.lolaspeak.modules.languagetest.activity.LanguageTestActivity$$ExternalSyntheticLambda2
            @Override // java.lang.Runnable
            public final void run() {
                LanguageTestActivity.configureView$lambda$0$5$0(LanguageTestActivity.this, i, z);
            }
        }, 300L);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void configureView$lambda$0$5$0(LanguageTestActivity languageTestActivity, int i, boolean z) {
        LanguageTestInteractorInput languageTestInteractorInput = languageTestActivity.interactor;
        LanguageTestInteractorInput languageTestInteractorInput2 = null;
        if (languageTestInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            languageTestInteractorInput = null;
        }
        languageTestInteractorInput.onGrammarResultReceived(i, z);
        LanguageTestInteractorInput languageTestInteractorInput3 = languageTestActivity.interactor;
        if (languageTestInteractorInput3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
        } else {
            languageTestInteractorInput2 = languageTestInteractorInput3;
        }
        languageTestInteractorInput2.requestNextPage();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit configureView$lambda$0$6(ActivityLanguageTestBinding activityLanguageTestBinding, final LanguageTestActivity languageTestActivity, final int i, final boolean z) {
        ViewPager2 lexicalPager = activityLanguageTestBinding.lexicalPager;
        Intrinsics.checkNotNullExpressionValue(lexicalPager, "lexicalPager");
        ViewExtKt.performHapticFeedback(lexicalPager);
        activityLanguageTestBinding.lexicalPager.postDelayed(new Runnable() { // from class: com.lolaspeak.lolaspeak.modules.languagetest.activity.LanguageTestActivity$$ExternalSyntheticLambda6
            @Override // java.lang.Runnable
            public final void run() {
                LanguageTestActivity.configureView$lambda$0$6$0(LanguageTestActivity.this, i, z);
            }
        }, 300L);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void configureView$lambda$0$6$0(LanguageTestActivity languageTestActivity, int i, boolean z) {
        LanguageTestInteractorInput languageTestInteractorInput = languageTestActivity.interactor;
        LanguageTestInteractorInput languageTestInteractorInput2 = null;
        if (languageTestInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            languageTestInteractorInput = null;
        }
        languageTestInteractorInput.onLexicalResultReceived(i, z);
        LanguageTestInteractorInput languageTestInteractorInput3 = languageTestActivity.interactor;
        if (languageTestInteractorInput3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
        } else {
            languageTestInteractorInput2 = languageTestInteractorInput3;
        }
        languageTestInteractorInput2.requestNextPage();
    }

    private final void setInvitationTimeTextColor(TextView textView) {
        String str;
        CharSequence text = textView.getText();
        if (text == null || (str = text.toString()) == null) {
            str = "";
        }
        String str2 = str;
        int indexOf$default = StringsKt.indexOf$default((CharSequence) str2, '\n', 0, false, 6, (Object) null);
        if (indexOf$default == -1 || indexOf$default >= str.length() - 1) {
            return;
        }
        SpannableString spannableString = new SpannableString(str2);
        int i = indexOf$default + 1;
        int color = ContextCompat.getColor(this, R.color.warnings_blue);
        if (i < str.length()) {
            spannableString.setSpan(new ForegroundColorSpan(color), i, str.length(), 33);
            textView.setText(spannableString);
        }
    }

    private final void setInvitationLogoSize(ImageView imageView) {
        LanguageTestActivity languageTestActivity = this;
        if (ContextExtKt.isSmallScreen(languageTestActivity)) {
            int dip2px = UIHelper.dip2px(languageTestActivity, 200.0f);
            ImageView imageView2 = imageView;
            ViewGroup.LayoutParams layoutParams = imageView2.getLayoutParams();
            if (layoutParams != null) {
                layoutParams.height = dip2px;
                layoutParams.width = dip2px;
                imageView2.setLayoutParams(layoutParams);
                return;
            }
            throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
        }
        int dip2px2 = UIHelper.dip2px(languageTestActivity, 280.0f);
        ImageView imageView3 = imageView;
        ViewGroup.LayoutParams layoutParams2 = imageView3.getLayoutParams();
        if (layoutParams2 != null) {
            layoutParams2.height = dip2px2;
            layoutParams2.width = dip2px2;
            imageView3.setLayoutParams(layoutParams2);
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
    }

    private final void setupBackPressedHandler() {
        getOnBackPressedDispatcher().addCallback(this, new OnBackPressedCallback() { // from class: com.lolaspeak.lolaspeak.modules.languagetest.activity.LanguageTestActivity$setupBackPressedHandler$backPressedCallback$1
            {
                super(true);
            }

            @Override // androidx.activity.OnBackPressedCallback
            public void handleOnBackPressed() {
                LanguageTestInteractorInput languageTestInteractorInput;
                languageTestInteractorInput = LanguageTestActivity.this.interactor;
                if (languageTestInteractorInput == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("interactor");
                    languageTestInteractorInput = null;
                }
                languageTestInteractorInput.requestToClose();
            }
        });
    }

    @Override // com.lolaspeak.lolaspeak.modules.languagetest.activity.LanguageTestActivityInput
    public void close() {
        LanguageTestRouterInput languageTestRouterInput = this.router;
        if (languageTestRouterInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("router");
            languageTestRouterInput = null;
        }
        languageTestRouterInput.close();
    }

    @Override // com.lolaspeak.lolaspeak.modules.languagetest.activity.LanguageTestActivityInput
    public void displayLoaderState(boolean visible) {
        ActivityLanguageTestBinding activityLanguageTestBinding = this.binding;
        if (activityLanguageTestBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityLanguageTestBinding = null;
        }
        LinearLayout loader = activityLanguageTestBinding.loader;
        Intrinsics.checkNotNullExpressionValue(loader, "loader");
        loader.setVisibility(visible ? 0 : 8);
    }

    @Override // com.lolaspeak.lolaspeak.modules.languagetest.activity.LanguageTestActivityInput
    public void displayVocabularyPages(List<VocabularyTestPage> vocabularyPages) {
        Intrinsics.checkNotNullParameter(vocabularyPages, "vocabularyPages");
        VocabularyTestPageAdapter vocabularyTestPageAdapter = this.vocabularyTestPageAdapter;
        if (vocabularyTestPageAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("vocabularyTestPageAdapter");
            vocabularyTestPageAdapter = null;
        }
        vocabularyTestPageAdapter.submitList(vocabularyPages);
    }

    @Override // com.lolaspeak.lolaspeak.modules.languagetest.activity.LanguageTestActivityInput
    public void displayVocabularyPage(int index) {
        ActivityLanguageTestBinding activityLanguageTestBinding = this.binding;
        if (activityLanguageTestBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityLanguageTestBinding = null;
        }
        activityLanguageTestBinding.vocabularyPager.setCurrentItem(index);
    }

    @Override // com.lolaspeak.lolaspeak.modules.languagetest.activity.LanguageTestActivityInput
    public void displayVocabularyTestResult(final int vocabSizeToday, final int vocabSizeNext) {
        ActivityLanguageTestBinding activityLanguageTestBinding = this.binding;
        ActivityLanguageTestBinding activityLanguageTestBinding2 = null;
        if (activityLanguageTestBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityLanguageTestBinding = null;
        }
        activityLanguageTestBinding.mainPager.setCurrentItem(1);
        NextDate calculateNextDate = calculateNextDate();
        ActivityLanguageTestBinding activityLanguageTestBinding3 = this.binding;
        if (activityLanguageTestBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            activityLanguageTestBinding2 = activityLanguageTestBinding3;
        }
        VocabularyTestResultsBinding vocabularyTestResultsBinding = activityLanguageTestBinding2.vocabularyTestResults;
        vocabularyTestResultsBinding.nextWordsDate.setText(calculateNextDate.getDay());
        vocabularyTestResultsBinding.nextWordsMonth.setText(calculateNextDate.getMonth());
        vocabularyTestResultsBinding.resultsAnimation.postDelayed(new Runnable() { // from class: com.lolaspeak.lolaspeak.modules.languagetest.activity.LanguageTestActivity$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                LanguageTestActivity.this.animateVocabularyTestResult(vocabSizeToday, vocabSizeNext);
            }
        }, 300L);
    }

    @Override // com.lolaspeak.lolaspeak.modules.languagetest.activity.LanguageTestActivityInput
    public void displayVocabularyTestResultHidden() {
        ActivityLanguageTestBinding activityLanguageTestBinding = this.binding;
        if (activityLanguageTestBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityLanguageTestBinding = null;
        }
        FrameLayout vocabularyTestResultsContainer = activityLanguageTestBinding.vocabularyTestResultsContainer;
        Intrinsics.checkNotNullExpressionValue(vocabularyTestResultsContainer, "vocabularyTestResultsContainer");
        vocabularyTestResultsContainer.setVisibility(8);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void animateVocabularyTestResult(final int vocabSizeToday, final int vocabSizeNext) {
        ActivityLanguageTestBinding activityLanguageTestBinding = this.binding;
        if (activityLanguageTestBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityLanguageTestBinding = null;
        }
        final VocabularyTestResultsBinding vocabularyTestResultsBinding = activityLanguageTestBinding.vocabularyTestResults;
        vocabularyTestResultsBinding.resultsAnimation.playAnimation();
        vocabularyTestResultsBinding.todayText.animate().alpha(1.0f).setDuration(700L).setStartDelay(500L).withLayer().start();
        vocabularyTestResultsBinding.todayWordsCount.animate().alpha(1.0f).setDuration(200L).setStartDelay(600L).withStartAction(new Runnable() { // from class: com.lolaspeak.lolaspeak.modules.languagetest.activity.LanguageTestActivity$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                LanguageTestActivity.animateVocabularyTestResult$lambda$0$0(vocabSizeToday, vocabularyTestResultsBinding);
            }
        }).withLayer().start();
        vocabularyTestResultsBinding.estimatedText.animate().alpha(1.0f).setDuration(400L).setStartDelay(800L).withLayer().start();
        vocabularyTestResultsBinding.todayWordsText.animate().alpha(1.0f).setDuration(400L).setStartDelay(800L).withLayer().start();
        vocabularyTestResultsBinding.nextWordsCount.animate().alpha(1.0f).setDuration(200L).setStartDelay(2100L).withStartAction(new Runnable() { // from class: com.lolaspeak.lolaspeak.modules.languagetest.activity.LanguageTestActivity$$ExternalSyntheticLambda7
            @Override // java.lang.Runnable
            public final void run() {
                LanguageTestActivity.animateVocabularyTestResult$lambda$0$1(vocabSizeNext, vocabularyTestResultsBinding);
            }
        }).withLayer().start();
        vocabularyTestResultsBinding.nextMilestoneText.animate().alpha(1.0f).setDuration(400L).setStartDelay(2200L).withLayer().start();
        vocabularyTestResultsBinding.nextWordsText.animate().alpha(1.0f).setDuration(400L).setStartDelay(2200L).withLayer().start();
        vocabularyTestResultsBinding.nextWordsDate.animate().alpha(1.0f).setDuration(400L).setStartDelay(2200L).withLayer().start();
        vocabularyTestResultsBinding.nextWordsMonth.animate().alpha(1.0f).setDuration(400L).setStartDelay(2200L).withLayer().start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void animateVocabularyTestResult$lambda$0$0(int i, final VocabularyTestResultsBinding vocabularyTestResultsBinding) {
        ValueAnimator duration = ValueAnimator.ofInt(0, i).setDuration(1000L);
        duration.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.lolaspeak.lolaspeak.modules.languagetest.activity.LanguageTestActivity$$ExternalSyntheticLambda8
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                LanguageTestActivity.animateVocabularyTestResult$lambda$0$0$0(VocabularyTestResultsBinding.this, valueAnimator);
            }
        });
        duration.start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void animateVocabularyTestResult$lambda$0$0$0(VocabularyTestResultsBinding vocabularyTestResultsBinding, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        vocabularyTestResultsBinding.todayWordsCount.setText(String.valueOf(((Integer) animatedValue).intValue()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void animateVocabularyTestResult$lambda$0$1(int i, final VocabularyTestResultsBinding vocabularyTestResultsBinding) {
        ValueAnimator duration = ValueAnimator.ofInt(0, i).setDuration(1000L);
        duration.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.lolaspeak.lolaspeak.modules.languagetest.activity.LanguageTestActivity$$ExternalSyntheticLambda3
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                LanguageTestActivity.animateVocabularyTestResult$lambda$0$1$0(VocabularyTestResultsBinding.this, valueAnimator);
            }
        });
        duration.start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void animateVocabularyTestResult$lambda$0$1$0(VocabularyTestResultsBinding vocabularyTestResultsBinding, ValueAnimator it) {
        Intrinsics.checkNotNullParameter(it, "it");
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
        vocabularyTestResultsBinding.nextWordsCount.setText(String.valueOf(((Integer) animatedValue).intValue()));
    }

    @Override // com.lolaspeak.lolaspeak.modules.languagetest.activity.LanguageTestActivityInput
    public void displayStartPracticeAfterResult(boolean startPracticeAfter) {
        this.resultIntent.putExtra(START_PRACTICE_AFTER_EXTRA, startPracticeAfter);
        setResult(-1, this.resultIntent);
    }

    @Override // com.lolaspeak.lolaspeak.modules.languagetest.activity.LanguageTestActivityInput
    public void displayTestCompletedActivityResult() {
        this.resultIntent.putExtra(VOCABULARY_TEST_COMPLETED_EXTRA, true);
        setResult(-1, this.resultIntent);
    }

    @Override // com.lolaspeak.lolaspeak.modules.languagetest.activity.LanguageTestActivityInput
    public void displayPrepareScreen() {
        final ActivityLanguageTestBinding activityLanguageTestBinding = this.binding;
        if (activityLanguageTestBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityLanguageTestBinding = null;
        }
        activityLanguageTestBinding.mainPager.animate().alpha(0.0f).setDuration(300L).withLayer().start();
        activityLanguageTestBinding.nextButton.animate().alpha(0.0f).setDuration(300L).withLayer().withStartAction(new Runnable() { // from class: com.lolaspeak.lolaspeak.modules.languagetest.activity.LanguageTestActivity$$ExternalSyntheticLambda4
            @Override // java.lang.Runnable
            public final void run() {
                LanguageTestActivity.displayPrepareScreen$lambda$0$0(ActivityLanguageTestBinding.this);
            }
        }).start();
        ConstraintLayout prepareScreen = activityLanguageTestBinding.prepareScreen;
        Intrinsics.checkNotNullExpressionValue(prepareScreen, "prepareScreen");
        prepareScreen.setVisibility(0);
        activityLanguageTestBinding.prepareScreen.animate().alpha(1.0f).setDuration(300L).withLayer().start();
        activityLanguageTestBinding.prepareAnimation.playAnimation();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void displayPrepareScreen$lambda$0$0(ActivityLanguageTestBinding activityLanguageTestBinding) {
        Button nextButton = activityLanguageTestBinding.nextButton;
        Intrinsics.checkNotNullExpressionValue(nextButton, "nextButton");
        nextButton.setVisibility(8);
    }

    @Override // com.lolaspeak.lolaspeak.modules.languagetest.activity.LanguageTestActivityInput
    public void displayGrammarPages(List<GrammarTestItem> grammarPages) {
        Intrinsics.checkNotNullParameter(grammarPages, "grammarPages");
        GrammarTestPageAdapter grammarTestPageAdapter = this.grammarTestPageAdapter;
        if (grammarTestPageAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("grammarTestPageAdapter");
            grammarTestPageAdapter = null;
        }
        grammarTestPageAdapter.submitList(grammarPages);
    }

    @Override // com.lolaspeak.lolaspeak.modules.languagetest.activity.LanguageTestActivityInput
    public void displayGrammarTestInvitation() {
        ActivityLanguageTestBinding activityLanguageTestBinding = this.binding;
        ActivityLanguageTestBinding activityLanguageTestBinding2 = null;
        if (activityLanguageTestBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityLanguageTestBinding = null;
        }
        activityLanguageTestBinding.mainPager.setCurrentItem(2);
        ActivityLanguageTestBinding activityLanguageTestBinding3 = this.binding;
        if (activityLanguageTestBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityLanguageTestBinding3 = null;
        }
        activityLanguageTestBinding3.nextButton.setText(R.string.personalizing_button_start);
        ActivityLanguageTestBinding activityLanguageTestBinding4 = this.binding;
        if (activityLanguageTestBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityLanguageTestBinding4 = null;
        }
        Button nextButton = activityLanguageTestBinding4.nextButton;
        Intrinsics.checkNotNullExpressionValue(nextButton, "nextButton");
        nextButton.setVisibility(0);
        ActivityLanguageTestBinding activityLanguageTestBinding5 = this.binding;
        if (activityLanguageTestBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            activityLanguageTestBinding2 = activityLanguageTestBinding5;
        }
        TextView skipButton = activityLanguageTestBinding2.skipButton;
        Intrinsics.checkNotNullExpressionValue(skipButton, "skipButton");
        skipButton.setVisibility(0);
    }

    @Override // com.lolaspeak.lolaspeak.modules.languagetest.activity.LanguageTestActivityInput
    public void displayGrammarTest() {
        ActivityLanguageTestBinding activityLanguageTestBinding = this.binding;
        ActivityLanguageTestBinding activityLanguageTestBinding2 = null;
        if (activityLanguageTestBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityLanguageTestBinding = null;
        }
        activityLanguageTestBinding.mainPager.setCurrentItem(3);
        ActivityLanguageTestBinding activityLanguageTestBinding3 = this.binding;
        if (activityLanguageTestBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityLanguageTestBinding3 = null;
        }
        Button nextButton = activityLanguageTestBinding3.nextButton;
        Intrinsics.checkNotNullExpressionValue(nextButton, "nextButton");
        nextButton.setVisibility(8);
        ActivityLanguageTestBinding activityLanguageTestBinding4 = this.binding;
        if (activityLanguageTestBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            activityLanguageTestBinding2 = activityLanguageTestBinding4;
        }
        TextView skipButton = activityLanguageTestBinding2.skipButton;
        Intrinsics.checkNotNullExpressionValue(skipButton, "skipButton");
        skipButton.setVisibility(0);
    }

    @Override // com.lolaspeak.lolaspeak.modules.languagetest.activity.LanguageTestActivityInput
    public void displayGrammarTestHidden() {
        ActivityLanguageTestBinding activityLanguageTestBinding = this.binding;
        if (activityLanguageTestBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityLanguageTestBinding = null;
        }
        ViewPager2 grammarPager = activityLanguageTestBinding.grammarPager;
        Intrinsics.checkNotNullExpressionValue(grammarPager, "grammarPager");
        grammarPager.setVisibility(8);
    }

    @Override // com.lolaspeak.lolaspeak.modules.languagetest.activity.LanguageTestActivityInput
    public void displayGrammarTestResultHidden() {
        ActivityLanguageTestBinding activityLanguageTestBinding = this.binding;
        if (activityLanguageTestBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityLanguageTestBinding = null;
        }
        FrameLayout grammarTestResultsContainer = activityLanguageTestBinding.grammarTestResultsContainer;
        Intrinsics.checkNotNullExpressionValue(grammarTestResultsContainer, "grammarTestResultsContainer");
        grammarTestResultsContainer.setVisibility(8);
    }

    @Override // com.lolaspeak.lolaspeak.modules.languagetest.activity.LanguageTestActivityInput
    public void displayGrammarPage(int index) {
        ActivityLanguageTestBinding activityLanguageTestBinding = this.binding;
        if (activityLanguageTestBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityLanguageTestBinding = null;
        }
        activityLanguageTestBinding.grammarPager.setCurrentItem(index);
    }

    @Override // com.lolaspeak.lolaspeak.modules.languagetest.activity.LanguageTestActivityInput
    public void displayGrammarTestResult(final String levelToday, final String levelNext) {
        Intrinsics.checkNotNullParameter(levelToday, "levelToday");
        Intrinsics.checkNotNullParameter(levelNext, "levelNext");
        ActivityLanguageTestBinding activityLanguageTestBinding = this.binding;
        ActivityLanguageTestBinding activityLanguageTestBinding2 = null;
        if (activityLanguageTestBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityLanguageTestBinding = null;
        }
        activityLanguageTestBinding.mainPager.setCurrentItem(4);
        ActivityLanguageTestBinding activityLanguageTestBinding3 = this.binding;
        if (activityLanguageTestBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityLanguageTestBinding3 = null;
        }
        activityLanguageTestBinding3.nextButton.setText(R.string.screen_practice_guide_control_next);
        ActivityLanguageTestBinding activityLanguageTestBinding4 = this.binding;
        if (activityLanguageTestBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityLanguageTestBinding4 = null;
        }
        Button nextButton = activityLanguageTestBinding4.nextButton;
        Intrinsics.checkNotNullExpressionValue(nextButton, "nextButton");
        nextButton.setVisibility(0);
        ActivityLanguageTestBinding activityLanguageTestBinding5 = this.binding;
        if (activityLanguageTestBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityLanguageTestBinding5 = null;
        }
        TextView skipButton = activityLanguageTestBinding5.skipButton;
        Intrinsics.checkNotNullExpressionValue(skipButton, "skipButton");
        skipButton.setVisibility(8);
        NextDate calculateNextDate = calculateNextDate();
        ActivityLanguageTestBinding activityLanguageTestBinding6 = this.binding;
        if (activityLanguageTestBinding6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            activityLanguageTestBinding2 = activityLanguageTestBinding6;
        }
        GrammarTestResultsBinding grammarTestResultsBinding = activityLanguageTestBinding2.grammarTestResults;
        grammarTestResultsBinding.nextLevelDate.setText(calculateNextDate.getDay());
        grammarTestResultsBinding.nextLevelMonth.setText(calculateNextDate.getMonth());
        grammarTestResultsBinding.resultsAnimation.postDelayed(new Runnable() { // from class: com.lolaspeak.lolaspeak.modules.languagetest.activity.LanguageTestActivity$$ExternalSyntheticLambda5
            @Override // java.lang.Runnable
            public final void run() {
                LanguageTestActivity.this.animateGrammarTestResult(levelToday, levelNext);
            }
        }, 300L);
    }

    @Override // com.lolaspeak.lolaspeak.modules.languagetest.activity.LanguageTestActivityInput
    public void displayLexicalPages(List<LexicalTestItem> lexicalPages) {
        Intrinsics.checkNotNullParameter(lexicalPages, "lexicalPages");
        LexicalTestPageAdapter lexicalTestPageAdapter = this.lexicalTestPageAdapter;
        if (lexicalTestPageAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("lexicalTestPageAdapter");
            lexicalTestPageAdapter = null;
        }
        lexicalTestPageAdapter.submitList(lexicalPages);
    }

    @Override // com.lolaspeak.lolaspeak.modules.languagetest.activity.LanguageTestActivityInput
    public void displayLexicalTestInvitation() {
        ActivityLanguageTestBinding activityLanguageTestBinding = this.binding;
        ActivityLanguageTestBinding activityLanguageTestBinding2 = null;
        if (activityLanguageTestBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityLanguageTestBinding = null;
        }
        activityLanguageTestBinding.mainPager.setCurrentItem(5);
        ActivityLanguageTestBinding activityLanguageTestBinding3 = this.binding;
        if (activityLanguageTestBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityLanguageTestBinding3 = null;
        }
        activityLanguageTestBinding3.nextButton.setText(R.string.personalizing_button_start);
        ActivityLanguageTestBinding activityLanguageTestBinding4 = this.binding;
        if (activityLanguageTestBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityLanguageTestBinding4 = null;
        }
        Button nextButton = activityLanguageTestBinding4.nextButton;
        Intrinsics.checkNotNullExpressionValue(nextButton, "nextButton");
        nextButton.setVisibility(0);
        ActivityLanguageTestBinding activityLanguageTestBinding5 = this.binding;
        if (activityLanguageTestBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            activityLanguageTestBinding2 = activityLanguageTestBinding5;
        }
        TextView skipButton = activityLanguageTestBinding2.skipButton;
        Intrinsics.checkNotNullExpressionValue(skipButton, "skipButton");
        skipButton.setVisibility(0);
    }

    @Override // com.lolaspeak.lolaspeak.modules.languagetest.activity.LanguageTestActivityInput
    public void displayLexicalTest() {
        ActivityLanguageTestBinding activityLanguageTestBinding = this.binding;
        if (activityLanguageTestBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityLanguageTestBinding = null;
        }
        activityLanguageTestBinding.mainPager.setCurrentItem(6);
        Button nextButton = activityLanguageTestBinding.nextButton;
        Intrinsics.checkNotNullExpressionValue(nextButton, "nextButton");
        nextButton.setVisibility(8);
        TextView skipButton = activityLanguageTestBinding.skipButton;
        Intrinsics.checkNotNullExpressionValue(skipButton, "skipButton");
        skipButton.setVisibility(0);
        TimerView timerView = activityLanguageTestBinding.timerView;
        Intrinsics.checkNotNullExpressionValue(timerView, "timerView");
        timerView.setVisibility(0);
        activityLanguageTestBinding.timerView.start();
    }

    @Override // com.lolaspeak.lolaspeak.modules.languagetest.activity.LanguageTestActivityInput
    public void displayLexicalPage(int index) {
        ActivityLanguageTestBinding activityLanguageTestBinding = this.binding;
        if (activityLanguageTestBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityLanguageTestBinding = null;
        }
        activityLanguageTestBinding.lexicalPager.setCurrentItem(index);
    }

    @Override // com.lolaspeak.lolaspeak.modules.languagetest.activity.LanguageTestActivityInput
    public void displayStopLexicalTestTimer() {
        ActivityLanguageTestBinding activityLanguageTestBinding = this.binding;
        LanguageTestInteractorInput languageTestInteractorInput = null;
        if (activityLanguageTestBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityLanguageTestBinding = null;
        }
        TimerView timerView = activityLanguageTestBinding.timerView;
        Intrinsics.checkNotNullExpressionValue(timerView, "timerView");
        timerView.setVisibility(8);
        activityLanguageTestBinding.timerView.pause();
        int elapsedTimeSeconds = activityLanguageTestBinding.timerView.getElapsedTimeSeconds();
        LanguageTestInteractorInput languageTestInteractorInput2 = this.interactor;
        if (languageTestInteractorInput2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
        } else {
            languageTestInteractorInput = languageTestInteractorInput2;
        }
        languageTestInteractorInput.requestLexicalTestResult(elapsedTimeSeconds);
    }

    @Override // com.lolaspeak.lolaspeak.modules.languagetest.activity.LanguageTestActivityInput
    public void displayLexicalTestResult(int quality, String percentage, int seconds) {
        Intrinsics.checkNotNullParameter(percentage, "percentage");
        ActivityLanguageTestBinding activityLanguageTestBinding = this.binding;
        if (activityLanguageTestBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityLanguageTestBinding = null;
        }
        activityLanguageTestBinding.mainPager.setCurrentItem(7);
        activityLanguageTestBinding.nextButton.setText(R.string.screen_practice_guide_control_next);
        Button nextButton = activityLanguageTestBinding.nextButton;
        Intrinsics.checkNotNullExpressionValue(nextButton, "nextButton");
        nextButton.setVisibility(0);
        TextView skipButton = activityLanguageTestBinding.skipButton;
        Intrinsics.checkNotNullExpressionValue(skipButton, "skipButton");
        skipButton.setVisibility(8);
        if (percentage.length() > 0) {
            Resources resources = getResources();
            Intrinsics.checkNotNullExpressionValue(resources, "getResources(...)");
            String sb = (ResourcesExtKt.isRtl(resources) ? new StringBuilder("%").append(percentage) : new StringBuilder().append(percentage).append("%")).toString();
            String string = getString(R.string.onboarding_lexical_test_result_subtitle, new Object[]{sb});
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            String str = string;
            SpannableString spannableString = new SpannableString(str);
            int indexOf$default = StringsKt.indexOf$default((CharSequence) str, sb, 0, false, 6, (Object) null);
            if (indexOf$default != -1) {
                spannableString.setSpan(new ForegroundColorSpan(ContextCompat.getColor(this, R.color.warnings_blue)), indexOf$default, sb.length() + indexOf$default, 33);
            }
            activityLanguageTestBinding.lexicalTestResults.subtitleText.setText(spannableString);
        } else {
            TextView subtitleText = activityLanguageTestBinding.lexicalTestResults.subtitleText;
            Intrinsics.checkNotNullExpressionValue(subtitleText, "subtitleText");
            subtitleText.setVisibility(8);
        }
        activityLanguageTestBinding.lexicalTestResults.progressBar.setListener(new RewardProgress.OnRewardProgressListener() { // from class: com.lolaspeak.lolaspeak.modules.languagetest.activity.LanguageTestActivity$displayLexicalTestResult$1$progressAnimationListener$1
            @Override // com.lolaspeak.lolaspeak.components.RewardProgress.OnRewardProgressListener
            public void onProgressAnimationEnd(double x, double y) {
                MediaPlayer mediaPlayer;
                LanguageTestActivity.this.stopProgressAudio();
                LanguageTestActivity languageTestActivity = LanguageTestActivity.this;
                languageTestActivity.fillingProgressCompletedAudioPlayer = MediaPlayer.create(languageTestActivity, R.raw.success);
                mediaPlayer = LanguageTestActivity.this.fillingProgressCompletedAudioPlayer;
                Intrinsics.checkNotNull(mediaPlayer);
                mediaPlayer.start();
            }
        });
        activityLanguageTestBinding.lexicalTestResults.progressBar.setDuration(2100);
        activityLanguageTestBinding.lexicalTestResults.progressBar.setProgress(quality);
        MediaPlayer mediaPlayer = this.fillingProgressAudioPlayer;
        if (mediaPlayer != null) {
            mediaPlayer.start();
        }
        activityLanguageTestBinding.lexicalTestResults.secondsNumber.setText(String.valueOf(seconds));
        activityLanguageTestBinding.lexicalTestResults.secondsLabel.setText(getResources().getQuantityString(R.plurals.common_plural_seconds_without_digits, seconds));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void stopProgressAudio() {
        try {
            MediaPlayer mediaPlayer = this.fillingProgressAudioPlayer;
            if (mediaPlayer != null) {
                mediaPlayer.stop();
            }
        } catch (Exception unused) {
        }
        try {
            MediaPlayer mediaPlayer2 = this.fillingProgressCompletedAudioPlayer;
            if (mediaPlayer2 != null) {
                mediaPlayer2.stop();
            }
        } catch (Exception unused2) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void animateGrammarTestResult(String levelToday, String levelNext) {
        ActivityLanguageTestBinding activityLanguageTestBinding = this.binding;
        if (activityLanguageTestBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityLanguageTestBinding = null;
        }
        GrammarTestResultsBinding grammarTestResultsBinding = activityLanguageTestBinding.grammarTestResults;
        grammarTestResultsBinding.todayLevel.setText(levelToday);
        grammarTestResultsBinding.nextLevel.setText(levelNext);
        grammarTestResultsBinding.resultsAnimation.playAnimation();
        grammarTestResultsBinding.todayText.animate().alpha(1.0f).setDuration(700L).setStartDelay(500L).withLayer().start();
        grammarTestResultsBinding.todayLevel.animate().alpha(1.0f).setDuration(200L).setStartDelay(600L).withLayer().start();
        grammarTestResultsBinding.estimatedText.animate().alpha(1.0f).setDuration(400L).setStartDelay(800L).withLayer().start();
        grammarTestResultsBinding.nextLevel.animate().alpha(1.0f).setDuration(200L).setStartDelay(2100L).withLayer().start();
        grammarTestResultsBinding.nextMilestoneText.animate().alpha(1.0f).setDuration(400L).setStartDelay(2200L).withLayer().start();
        grammarTestResultsBinding.nextLevelDate.animate().alpha(1.0f).setDuration(400L).setStartDelay(2200L).withLayer().start();
        grammarTestResultsBinding.nextLevelMonth.animate().alpha(1.0f).setDuration(400L).setStartDelay(2200L).withLayer().start();
    }

    private final NextDate calculateNextDate() {
        Locale locale = Locale.getDefault();
        LocalDate plusMonths = LocalDate.now().plusMonths(1L);
        String format = plusMonths.format(DateTimeFormatter.ofPattern("d", locale));
        String format2 = plusMonths.format(DateTimeFormatter.ofPattern("MMMM", locale));
        Intrinsics.checkNotNull(format2);
        if (format2.length() > 0) {
            StringBuilder sb = new StringBuilder();
            char charAt = format2.charAt(0);
            Intrinsics.checkNotNull(locale);
            StringBuilder append = sb.append((Object) CharsKt.uppercase(charAt, locale));
            String substring = format2.substring(1);
            Intrinsics.checkNotNullExpressionValue(substring, "substring(...)");
            format2 = append.append(substring).toString();
        }
        Intrinsics.checkNotNull(format);
        return new NextDate(format, format2);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        stopProgressAudio();
    }
}
