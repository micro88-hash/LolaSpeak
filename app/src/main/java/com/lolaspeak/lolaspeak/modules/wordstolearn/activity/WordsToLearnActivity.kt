package com.lolaspeak.lolaspeak.modules.wordstolearn.activity;

import android.content.Intent;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import androidx.core.view.ViewGroupKt;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.media3.common.MediaItem;
import androidx.media3.common.MimeTypes;
import androidx.media3.common.Player;
import androidx.media3.exoplayer.ExoPlayer;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.MarginPageTransformer;
import androidx.viewpager2.widget.ViewPager2;
import com.lolaspeak.lolaspeak.components.LocalizedActivity;
import com.lolaspeak.lolaspeak.components.SegmentedProgressBar;
import com.lolaspeak.lolaspeak.databinding.ActivityWordsToLearnBinding;
import com.lolaspeak.lolaspeak.extensions.ViewExtKt;
import com.lolaspeak.lolaspeak.helpers.BackgroundFactory;
import com.lolaspeak.lolaspeak.modules.wordstolearn.WordsToLearnConfigurator;
import com.lolaspeak.lolaspeak.modules.wordstolearn.adapters.WordsToLearnItemAdapter;
import com.lolaspeak.lolaspeak.modules.wordstolearn.interactor.WordsToLearnInteractorInput;
import com.lolaspeak.lolaspeak.modules.wordstolearn.model.WordsToLearnItem;
import com.lolaspeak.lolaspeak.modules.wordstolearn.router.WordsToLearnRouterInput;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;

/* compiled from: WordsToLearnActivity.kt */
@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\"\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u000b\u0018\u0000 :2\u00020\u00012\u00020\u0002:\u0001:B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0012\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012H\u0014J\u0016\u0010\u0013\u001a\u00020\u00102\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bJ\b\u0010\u0014\u001a\u00020\u0010H\u0002J\u0016\u0010\u0015\u001a\b\u0018\u00010\u0016R\u00020\f2\u0006\u0010\u0017\u001a\u00020\u0018H\u0002J\b\u0010\u0019\u001a\u00020\u0010H\u0016J\u001e\u0010\u001a\u001a\u00020\u00102\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00180\u001c2\u0006\u0010\u001d\u001a\u00020\u001eH\u0016J\b\u0010\u001f\u001a\u00020\u0010H\u0016J\u0010\u0010 \u001a\u00020\u00102\u0006\u0010!\u001a\u00020\u001eH\u0016J\u0010\u0010\"\u001a\u00020\u00102\u0006\u0010#\u001a\u00020\u0018H\u0016J\u0010\u0010$\u001a\u00020\u00102\u0006\u0010%\u001a\u00020\u0018H\u0016J\u0016\u0010&\u001a\u00020\u00102\f\u0010'\u001a\b\u0012\u0004\u0012\u00020)0(H\u0016J\u0010\u0010*\u001a\u00020\u00102\u0006\u0010+\u001a\u00020\u0018H\u0016J\u0010\u0010,\u001a\u00020\u00102\u0006\u0010-\u001a\u00020\u0018H\u0016J\u0010\u0010.\u001a\u00020\u00102\u0006\u0010/\u001a\u000200H\u0016J\b\u00101\u001a\u00020\u0010H\u0016J\b\u00102\u001a\u00020\u0010H\u0016J\u0010\u00103\u001a\u00020\u00102\u0006\u00104\u001a\u00020\u001eH\u0016J\u0010\u00105\u001a\u00020\u00102\u0006\u00106\u001a\u00020\u001eH\u0016J\b\u00107\u001a\u00020\u0010H\u0002J\b\u00108\u001a\u00020\u0010H\u0002J\b\u00109\u001a\u00020\u0010H\u0014R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006;"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/wordstolearn/activity/WordsToLearnActivity;", "Lcom/lolaspeak/lolaspeak/components/LocalizedActivity;", "Lcom/lolaspeak/lolaspeak/modules/wordstolearn/activity/WordsToLearnActivityInput;", "<init>", "()V", "interactor", "Lcom/lolaspeak/lolaspeak/modules/wordstolearn/interactor/WordsToLearnInteractorInput;", "router", "Lcom/lolaspeak/lolaspeak/modules/wordstolearn/router/WordsToLearnRouterInput;", "binding", "Lcom/lolaspeak/lolaspeak/databinding/ActivityWordsToLearnBinding;", "wordsAdapter", "Lcom/lolaspeak/lolaspeak/modules/wordstolearn/adapters/WordsToLearnItemAdapter;", "wordAudioPlayer", "Landroidx/media3/exoplayer/ExoPlayer;", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "configure", "configureView", "getWordViewHolder", "Lcom/lolaspeak/lolaspeak/modules/wordstolearn/adapters/WordsToLearnItemAdapter$WordsToLearnItemViewHolder;", "position", "", "close", "displaySelectedWordsResult", "words", "", "launchedFromWidget", "", "displayAlreadyLearnedWordsResult", "displayLoaderState", "visible", "displaySelectedWordsCount", "selectedCount", "displayTotalWordsCount", "totalCount", "displayWordsToLearn", "wordsToLearn", "", "Lcom/lolaspeak/lolaspeak/modules/wordstolearn/model/WordsToLearnItem;", "displayIssueReportModal", "wordId", "displayWordItem", "index", "displayWordSoundPlay", "audio", "", "displayWordSoundStop", "displayNoMoreWordsModal", "displayButtonsEnabledState", "enabled", "displayWordsToLearnTooltips", "translationsEnabled", "showPlayButton", "showStopButton", "onDestroy", "Companion", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class WordsToLearnActivity extends LocalizedActivity implements WordsToLearnActivityInput {
    public static final String AI_CONTENT_ID_EXTRA = "AI_CONTENT_ID_EXTRA";
    public static final String JOURNEY_ITEM_ID_EXTRA = "JOURNEY_ITEM_ID_EXTRA";
    public static final String LAUNCHED_FROM_WIDGET_EXTRA = "LAUNCHED_FROM_WIDGET_EXTRA";
    public static final String PRACTICE_ALREADY_LEARNED_WORDS_EXTRA = "PRACTICE_ALREADY_LEARNED_WORDS_EXTRA";
    public static final String USE_WORD_FROM_WIDGET_EXTRA = "USE_WORD_FROM_WIDGET_EXTRA";
    public static final String WORDS_TO_LEARN_EXTRA = "WORDS_TO_LEARN_EXTRA";
    private ActivityWordsToLearnBinding binding;
    private WordsToLearnInteractorInput interactor;
    private WordsToLearnRouterInput router;
    private ExoPlayer wordAudioPlayer;
    private WordsToLearnItemAdapter wordsAdapter;

    @Override // com.lolaspeak.lolaspeak.components.LocalizedActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ActivityWordsToLearnBinding inflate = ActivityWordsToLearnBinding.inflate(getLayoutInflater());
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        this.binding = inflate;
        WordsToLearnInteractorInput wordsToLearnInteractorInput = null;
        if (inflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            inflate = null;
        }
        setContentView(inflate.getRoot());
        WordsToLearnConfigurator.INSTANCE.configure(this);
        configureView();
        WordsToLearnInteractorInput wordsToLearnInteractorInput2 = this.interactor;
        if (wordsToLearnInteractorInput2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
        } else {
            wordsToLearnInteractorInput = wordsToLearnInteractorInput2;
        }
        wordsToLearnInteractorInput.initialize();
    }

    public final void configure(WordsToLearnInteractorInput interactor, WordsToLearnRouterInput router) {
        Intrinsics.checkNotNullParameter(interactor, "interactor");
        Intrinsics.checkNotNullParameter(router, "router");
        this.interactor = interactor;
        this.router = router;
    }

    private final void configureView() {
        WordsToLearnActivity wordsToLearnActivity = this;
        ExoPlayer build = new ExoPlayer.Builder(wordsToLearnActivity).build();
        this.wordAudioPlayer = build;
        Intrinsics.checkNotNull(build);
        build.addListener(new Player.Listener() { // from class: com.lolaspeak.lolaspeak.modules.wordstolearn.activity.WordsToLearnActivity$configureView$1
            @Override // androidx.media3.common.Player.Listener
            public void onPlaybackStateChanged(int playbackState) {
                if (playbackState == 4) {
                    WordsToLearnActivity.this.showPlayButton();
                }
            }
        });
        final ActivityWordsToLearnBinding activityWordsToLearnBinding = this.binding;
        WordsToLearnItemAdapter wordsToLearnItemAdapter = null;
        if (activityWordsToLearnBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityWordsToLearnBinding = null;
        }
        Drawable segmentedProgressNormal$default = BackgroundFactory.segmentedProgressNormal$default(BackgroundFactory.INSTANCE, wordsToLearnActivity, 0.0f, 0.0f, 6, null);
        Drawable segmentedProgressCurrent$default = BackgroundFactory.segmentedProgressCurrent$default(BackgroundFactory.INSTANCE, wordsToLearnActivity, 0.0f, 0.0f, 6, null);
        activityWordsToLearnBinding.segmentedProgressBar.setNormalBackground(segmentedProgressNormal$default);
        activityWordsToLearnBinding.segmentedProgressBar.setCurrentBackground(segmentedProgressCurrent$default);
        activityWordsToLearnBinding.segmentedProgressBar.setPassedBackground(segmentedProgressCurrent$default);
        activityWordsToLearnBinding.closeButton.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.wordstolearn.activity.WordsToLearnActivity$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                WordsToLearnActivity.configureView$lambda$0$0(WordsToLearnActivity.this, view);
            }
        });
        activityWordsToLearnBinding.issueButton.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.wordstolearn.activity.WordsToLearnActivity$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                WordsToLearnActivity.configureView$lambda$0$1(WordsToLearnActivity.this, view);
            }
        });
        activityWordsToLearnBinding.skipButton.setBackground(BackgroundFactory.secondaryButton$default(BackgroundFactory.INSTANCE, wordsToLearnActivity, 0.0f, 0.0f, 6, null));
        activityWordsToLearnBinding.skipButton.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.wordstolearn.activity.WordsToLearnActivity$$ExternalSyntheticLambda2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                WordsToLearnActivity.configureView$lambda$0$2(ActivityWordsToLearnBinding.this, this, view);
            }
        });
        activityWordsToLearnBinding.learnButton.setBackground(BackgroundFactory.primaryButton$default(BackgroundFactory.INSTANCE, wordsToLearnActivity, 0.0f, 0.0f, 6, null));
        activityWordsToLearnBinding.learnButton.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.wordstolearn.activity.WordsToLearnActivity$$ExternalSyntheticLambda3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                WordsToLearnActivity.configureView$lambda$0$3(ActivityWordsToLearnBinding.this, this, view);
            }
        });
        activityWordsToLearnBinding.wordsPager.setOffscreenPageLimit(1);
        activityWordsToLearnBinding.wordsPager.setUserInputEnabled(false);
        activityWordsToLearnBinding.wordsPager.setPageTransformer(new MarginPageTransformer((int) (16 * Resources.getSystem().getDisplayMetrics().density)));
        this.wordsAdapter = new WordsToLearnItemAdapter(new Function0() { // from class: com.lolaspeak.lolaspeak.modules.wordstolearn.activity.WordsToLearnActivity$$ExternalSyntheticLambda4
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Unit configureView$lambda$0$4;
                configureView$lambda$0$4 = WordsToLearnActivity.configureView$lambda$0$4(WordsToLearnActivity.this);
                return configureView$lambda$0$4;
            }
        }, new Function0() { // from class: com.lolaspeak.lolaspeak.modules.wordstolearn.activity.WordsToLearnActivity$$ExternalSyntheticLambda5
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Unit configureView$lambda$0$5;
                configureView$lambda$0$5 = WordsToLearnActivity.configureView$lambda$0$5(WordsToLearnActivity.this);
                return configureView$lambda$0$5;
            }
        });
        ViewPager2 viewPager2 = activityWordsToLearnBinding.wordsPager;
        WordsToLearnItemAdapter wordsToLearnItemAdapter2 = this.wordsAdapter;
        if (wordsToLearnItemAdapter2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("wordsAdapter");
        } else {
            wordsToLearnItemAdapter = wordsToLearnItemAdapter2;
        }
        viewPager2.setAdapter(wordsToLearnItemAdapter);
        activityWordsToLearnBinding.noMoreWordsModal.continueButton.setBackground(BackgroundFactory.primaryButton$default(BackgroundFactory.INSTANCE, wordsToLearnActivity, 0.0f, 0.0f, 6, null));
        activityWordsToLearnBinding.noMoreWordsModal.continueButton.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.wordstolearn.activity.WordsToLearnActivity$$ExternalSyntheticLambda6
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                WordsToLearnActivity.configureView$lambda$0$6(WordsToLearnActivity.this, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void configureView$lambda$0$0(WordsToLearnActivity wordsToLearnActivity, View view) {
        WordsToLearnInteractorInput wordsToLearnInteractorInput = wordsToLearnActivity.interactor;
        if (wordsToLearnInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            wordsToLearnInteractorInput = null;
        }
        wordsToLearnInteractorInput.requestToClose();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void configureView$lambda$0$1(WordsToLearnActivity wordsToLearnActivity, View view) {
        WordsToLearnInteractorInput wordsToLearnInteractorInput = wordsToLearnActivity.interactor;
        if (wordsToLearnInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            wordsToLearnInteractorInput = null;
        }
        wordsToLearnInteractorInput.reportIssue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void configureView$lambda$0$2(ActivityWordsToLearnBinding activityWordsToLearnBinding, WordsToLearnActivity wordsToLearnActivity, View view) {
        if (activityWordsToLearnBinding.skipButton.getAlpha() == 1.0f) {
            Button skipButton = activityWordsToLearnBinding.skipButton;
            Intrinsics.checkNotNullExpressionValue(skipButton, "skipButton");
            ViewExtKt.performHapticFeedback(skipButton);
        }
        WordsToLearnInteractorInput wordsToLearnInteractorInput = wordsToLearnActivity.interactor;
        if (wordsToLearnInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            wordsToLearnInteractorInput = null;
        }
        wordsToLearnInteractorInput.skipCurrentWord();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void configureView$lambda$0$3(ActivityWordsToLearnBinding activityWordsToLearnBinding, WordsToLearnActivity wordsToLearnActivity, View view) {
        if (activityWordsToLearnBinding.learnButton.getAlpha() == 1.0f) {
            Button learnButton = activityWordsToLearnBinding.learnButton;
            Intrinsics.checkNotNullExpressionValue(learnButton, "learnButton");
            ViewExtKt.performHapticFeedback(learnButton);
        }
        WordsToLearnInteractorInput wordsToLearnInteractorInput = wordsToLearnActivity.interactor;
        if (wordsToLearnInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            wordsToLearnInteractorInput = null;
        }
        wordsToLearnInteractorInput.learnCurrentWord();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit configureView$lambda$0$4(WordsToLearnActivity wordsToLearnActivity) {
        WordsToLearnInteractorInput wordsToLearnInteractorInput = wordsToLearnActivity.interactor;
        if (wordsToLearnInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            wordsToLearnInteractorInput = null;
        }
        wordsToLearnInteractorInput.playCurrentWordSound();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit configureView$lambda$0$5(WordsToLearnActivity wordsToLearnActivity) {
        WordsToLearnInteractorInput wordsToLearnInteractorInput = wordsToLearnActivity.interactor;
        if (wordsToLearnInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            wordsToLearnInteractorInput = null;
        }
        wordsToLearnInteractorInput.stopCurrentWordSound();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void configureView$lambda$0$6(WordsToLearnActivity wordsToLearnActivity, View view) {
        Intrinsics.checkNotNull(view);
        ViewExtKt.performHapticFeedback(view);
        WordsToLearnInteractorInput wordsToLearnInteractorInput = wordsToLearnActivity.interactor;
        if (wordsToLearnInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            wordsToLearnInteractorInput = null;
        }
        wordsToLearnInteractorInput.requestPracticeIfNoMoreWords();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final WordsToLearnItemAdapter.WordsToLearnItemViewHolder getWordViewHolder(int position) {
        ActivityWordsToLearnBinding activityWordsToLearnBinding = this.binding;
        if (activityWordsToLearnBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityWordsToLearnBinding = null;
        }
        ViewPager2 wordsPager = activityWordsToLearnBinding.wordsPager;
        Intrinsics.checkNotNullExpressionValue(wordsPager, "wordsPager");
        View view = ViewGroupKt.get(wordsPager, 0);
        Intrinsics.checkNotNull(view, "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView");
        RecyclerView.ViewHolder findViewHolderForAdapterPosition = ((RecyclerView) view).findViewHolderForAdapterPosition(position);
        if (findViewHolderForAdapterPosition instanceof WordsToLearnItemAdapter.WordsToLearnItemViewHolder) {
            return (WordsToLearnItemAdapter.WordsToLearnItemViewHolder) findViewHolderForAdapterPosition;
        }
        return null;
    }

    @Override // com.lolaspeak.lolaspeak.modules.wordstolearn.activity.WordsToLearnActivityInput
    public void close() {
        WordsToLearnRouterInput wordsToLearnRouterInput = this.router;
        if (wordsToLearnRouterInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("router");
            wordsToLearnRouterInput = null;
        }
        wordsToLearnRouterInput.close();
    }

    @Override // com.lolaspeak.lolaspeak.modules.wordstolearn.activity.WordsToLearnActivityInput
    public void displaySelectedWordsResult(Set<Integer> words, boolean launchedFromWidget) {
        Intrinsics.checkNotNullParameter(words, "words");
        Intent intent = new Intent();
        intent.putExtra("WORDS_TO_LEARN_EXTRA", CollectionsKt.toIntArray(words));
        intent.putExtra(LAUNCHED_FROM_WIDGET_EXTRA, launchedFromWidget);
        setResult(-1, intent);
    }

    @Override // com.lolaspeak.lolaspeak.modules.wordstolearn.activity.WordsToLearnActivityInput
    public void displayAlreadyLearnedWordsResult() {
        Intent intent = new Intent();
        intent.putExtra(PRACTICE_ALREADY_LEARNED_WORDS_EXTRA, true);
        setResult(-1, intent);
    }

    @Override // com.lolaspeak.lolaspeak.modules.wordstolearn.activity.WordsToLearnActivityInput
    public void displayLoaderState(boolean visible) {
        ActivityWordsToLearnBinding activityWordsToLearnBinding = this.binding;
        if (activityWordsToLearnBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityWordsToLearnBinding = null;
        }
        LinearLayout loader = activityWordsToLearnBinding.loader;
        Intrinsics.checkNotNullExpressionValue(loader, "loader");
        loader.setVisibility(visible ? 0 : 8);
    }

    @Override // com.lolaspeak.lolaspeak.modules.wordstolearn.activity.WordsToLearnActivityInput
    public void displaySelectedWordsCount(int selectedCount) {
        ActivityWordsToLearnBinding activityWordsToLearnBinding = this.binding;
        ActivityWordsToLearnBinding activityWordsToLearnBinding2 = null;
        if (activityWordsToLearnBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityWordsToLearnBinding = null;
        }
        activityWordsToLearnBinding.selectedWordsCount.setText(String.valueOf(selectedCount));
        ActivityWordsToLearnBinding activityWordsToLearnBinding3 = this.binding;
        if (activityWordsToLearnBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            activityWordsToLearnBinding2 = activityWordsToLearnBinding3;
        }
        activityWordsToLearnBinding2.segmentedProgressBar.setProgress(selectedCount + 1);
    }

    @Override // com.lolaspeak.lolaspeak.modules.wordstolearn.activity.WordsToLearnActivityInput
    public void displayTotalWordsCount(int totalCount) {
        ActivityWordsToLearnBinding activityWordsToLearnBinding = this.binding;
        if (activityWordsToLearnBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityWordsToLearnBinding = null;
        }
        activityWordsToLearnBinding.totalWordsCount.setText(String.valueOf(totalCount));
        ActivityWordsToLearnBinding activityWordsToLearnBinding2 = this.binding;
        if (activityWordsToLearnBinding2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityWordsToLearnBinding2 = null;
        }
        SegmentedProgressBar segmentedProgressBar = activityWordsToLearnBinding2.segmentedProgressBar;
        Intrinsics.checkNotNullExpressionValue(segmentedProgressBar, "segmentedProgressBar");
        SegmentedProgressBar.initialize$default(segmentedProgressBar, totalCount, 0, 2, null);
    }

    @Override // com.lolaspeak.lolaspeak.modules.wordstolearn.activity.WordsToLearnActivityInput
    public void displayWordsToLearn(List<WordsToLearnItem> wordsToLearn) {
        Intrinsics.checkNotNullParameter(wordsToLearn, "wordsToLearn");
        WordsToLearnItemAdapter wordsToLearnItemAdapter = this.wordsAdapter;
        if (wordsToLearnItemAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("wordsAdapter");
            wordsToLearnItemAdapter = null;
        }
        wordsToLearnItemAdapter.submitList(wordsToLearn, new Runnable() { // from class: com.lolaspeak.lolaspeak.modules.wordstolearn.activity.WordsToLearnActivity$$ExternalSyntheticLambda7
            @Override // java.lang.Runnable
            public final void run() {
                WordsToLearnActivity.displayWordsToLearn$lambda$0(WordsToLearnActivity.this);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void displayWordsToLearn$lambda$0(WordsToLearnActivity wordsToLearnActivity) {
        WordsToLearnInteractorInput wordsToLearnInteractorInput = wordsToLearnActivity.interactor;
        if (wordsToLearnInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            wordsToLearnInteractorInput = null;
        }
        wordsToLearnInteractorInput.requestScrollToCurrentWord();
    }

    @Override // com.lolaspeak.lolaspeak.modules.wordstolearn.activity.WordsToLearnActivityInput
    public void displayIssueReportModal(int wordId) {
        WordsToLearnRouterInput wordsToLearnRouterInput = this.router;
        if (wordsToLearnRouterInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("router");
            wordsToLearnRouterInput = null;
        }
        wordsToLearnRouterInput.openIssueReportModal(wordId);
    }

    @Override // com.lolaspeak.lolaspeak.modules.wordstolearn.activity.WordsToLearnActivityInput
    public void displayWordItem(int index) {
        ActivityWordsToLearnBinding activityWordsToLearnBinding = this.binding;
        if (activityWordsToLearnBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityWordsToLearnBinding = null;
        }
        activityWordsToLearnBinding.wordsPager.setCurrentItem(index);
    }

    @Override // com.lolaspeak.lolaspeak.modules.wordstolearn.activity.WordsToLearnActivityInput
    public void displayWordSoundPlay(String audio) {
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
        showStopButton();
    }

    @Override // com.lolaspeak.lolaspeak.modules.wordstolearn.activity.WordsToLearnActivityInput
    public void displayWordSoundStop() {
        ExoPlayer exoPlayer = this.wordAudioPlayer;
        if (exoPlayer != null) {
            exoPlayer.stop();
        }
        showPlayButton();
    }

    @Override // com.lolaspeak.lolaspeak.modules.wordstolearn.activity.WordsToLearnActivityInput
    public void displayNoMoreWordsModal() {
        ActivityWordsToLearnBinding activityWordsToLearnBinding = this.binding;
        if (activityWordsToLearnBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityWordsToLearnBinding = null;
        }
        activityWordsToLearnBinding.noMoreWordsModal.getRoot().setVisibility(0);
    }

    @Override // com.lolaspeak.lolaspeak.modules.wordstolearn.activity.WordsToLearnActivityInput
    public void displayButtonsEnabledState(boolean enabled) {
        ActivityWordsToLearnBinding activityWordsToLearnBinding = this.binding;
        ActivityWordsToLearnBinding activityWordsToLearnBinding2 = null;
        if (activityWordsToLearnBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityWordsToLearnBinding = null;
        }
        activityWordsToLearnBinding.skipButton.setEnabled(enabled);
        ActivityWordsToLearnBinding activityWordsToLearnBinding3 = this.binding;
        if (activityWordsToLearnBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            activityWordsToLearnBinding2 = activityWordsToLearnBinding3;
        }
        activityWordsToLearnBinding2.learnButton.setEnabled(enabled);
    }

    @Override // com.lolaspeak.lolaspeak.modules.wordstolearn.activity.WordsToLearnActivityInput
    public void displayWordsToLearnTooltips(boolean translationsEnabled) {
        BuildersKt.launch(LifecycleOwnerKt.getLifecycleScope(this), null, null, new WordsToLearnActivity$displayWordsToLearnTooltips$1(this, translationsEnabled, null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showPlayButton() {
        WordsToLearnItemAdapter wordsToLearnItemAdapter = this.wordsAdapter;
        if (wordsToLearnItemAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("wordsAdapter");
            wordsToLearnItemAdapter = null;
        }
        int itemCount = wordsToLearnItemAdapter.getItemCount();
        for (int i = 0; i < itemCount; i++) {
            WordsToLearnItemAdapter.WordsToLearnItemViewHolder wordViewHolder = getWordViewHolder(i);
            if (wordViewHolder != null) {
                wordViewHolder.showPlayButton();
            }
        }
    }

    private final void showStopButton() {
        ActivityWordsToLearnBinding activityWordsToLearnBinding = this.binding;
        if (activityWordsToLearnBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityWordsToLearnBinding = null;
        }
        WordsToLearnItemAdapter.WordsToLearnItemViewHolder wordViewHolder = getWordViewHolder(activityWordsToLearnBinding.wordsPager.getCurrentItem());
        if (wordViewHolder != null) {
            wordViewHolder.showStopButton();
        }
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
    }
}
