package com.lolaspeak.lolaspeak.modules.wordsreward.activity;

import android.content.Intent;
import android.media.MediaPlayer;
import android.os.Bundle;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.lolaspeak.lolaspeak.R;
import com.lolaspeak.lolaspeak.components.LocalizedActivity;
import com.lolaspeak.lolaspeak.components.RewardProgress;
import com.lolaspeak.lolaspeak.databinding.ActivityWordsRewardBinding;
import com.lolaspeak.lolaspeak.extensions.ViewExtKt;
import com.lolaspeak.lolaspeak.helpers.BackgroundFactory;
import com.lolaspeak.lolaspeak.modules.wordsreward.WordsRewardConfigurator;
import com.lolaspeak.lolaspeak.modules.wordsreward.adapters.WordsProgressItemAdapter;
import com.lolaspeak.lolaspeak.modules.wordsreward.interactor.WordsRewardInteractorInput;
import com.lolaspeak.lolaspeak.modules.wordsreward.router.WordsRewardRouterInput;
import com.lolaspeak.lolaspeak.networking.model.journey.JourneyWordsProgressRequest;
import com.lolaspeak.lolaspeak.networking.model.words.packs.WordsProgressPackItem;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: WordsRewardActivity.kt */
@Metadata(d1 = {"\u0000c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006*\u0001\u000f\u0018\u0000 .2\u00020\u00012\u00020\u0002:\u0001.B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0012\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017H\u0014J\u0016\u0010\u0018\u001a\u00020\u00152\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bJ\b\u0010\u0019\u001a\u00020\u0015H\u0002J\b\u0010\u001a\u001a\u00020\u0015H\u0016J\u0010\u0010\u001b\u001a\u00020\u00152\u0006\u0010\u001c\u001a\u00020\u001dH\u0016J\u0016\u0010\u001e\u001a\u00020\u00152\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020!0 H\u0016J\u0010\u0010\"\u001a\u00020\u00152\u0006\u0010#\u001a\u00020!H\u0016J\b\u0010$\u001a\u00020\u0015H\u0016J\b\u0010%\u001a\u00020\u0015H\u0016J\u001e\u0010&\u001a\u00020\u00152\u0006\u0010'\u001a\u00020!2\f\u0010(\u001a\b\u0012\u0004\u0012\u00020)0 H\u0017J\u001e\u0010*\u001a\u00020\u00152\u0006\u0010+\u001a\u00020!2\f\u0010,\u001a\b\u0012\u0004\u0012\u00020)0 H\u0017J\b\u0010-\u001a\u00020\u0015H\u0014R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082.¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082.¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\r\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0010R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0012X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006/"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/wordsreward/activity/WordsRewardActivity;", "Lcom/lolaspeak/lolaspeak/components/LocalizedActivity;", "Lcom/lolaspeak/lolaspeak/modules/wordsreward/activity/WordsRewardActivityInput;", "<init>", "()V", "interactor", "Lcom/lolaspeak/lolaspeak/modules/wordsreward/interactor/WordsRewardInteractorInput;", "router", "Lcom/lolaspeak/lolaspeak/modules/wordsreward/router/WordsRewardRouterInput;", "binding", "Lcom/lolaspeak/lolaspeak/databinding/ActivityWordsRewardBinding;", "fillingProgressAudioPlayer", "Landroid/media/MediaPlayer;", "fillingProgressCompletedAudioPlayer", "progressAnimationListener", "com/lolaspeak/lolaspeak/modules/wordsreward/activity/WordsRewardActivity$progressAnimationListener$1", "Lcom/lolaspeak/lolaspeak/modules/wordsreward/activity/WordsRewardActivity$progressAnimationListener$1;", "learnedWordsAdapter", "Lcom/lolaspeak/lolaspeak/modules/wordsreward/adapters/WordsProgressItemAdapter;", "inProgressWordsAdapter", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "configure", "configureView", "close", "displayShowTranslations", "value", "", "displayActivityResult", "completedIds", "", "", "displayScore", "score", "stopProgressAudio", "playProgressCompletedAudio", "displayCompletedWords", "newLearned", "completed", "Lcom/lolaspeak/lolaspeak/networking/model/words/packs/WordsProgressPackItem;", "displayInProgressWords", "newInProgress", "inProgress", "onDestroy", "Companion", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class WordsRewardActivity extends LocalizedActivity implements WordsRewardActivityInput {
    public static final String COMPLETED_IDS_EXTRA = "COMPLETED_IDS_EXTRA";
    public static final String CORRECT_AMOUNT_EXTRA = "CORRECT_AMOUNT_EXTRA";
    public static final String EXERCISES_AMOUNT_EXTRA = "EXERCISES_AMOUNT_EXTRA";
    public static final String WORDS_EXTRA = "WORDS_EXTRA";
    public static final String WORDS_IN_PROGRESS_BEFORE_PRACTICE_EXTRA = "WORDS_IN_PROGRESS_BEFORE_PRACTICE_EXTRA";
    public static final String WORDS_LEARNED_BEFORE_PRACTICE_EXTRA = "WORDS_LEARNED_BEFORE_PRACTICE_EXTRA";
    private ActivityWordsRewardBinding binding;
    private MediaPlayer fillingProgressAudioPlayer;
    private MediaPlayer fillingProgressCompletedAudioPlayer;
    private WordsRewardInteractorInput interactor;
    private WordsRewardRouterInput router;
    private final WordsRewardActivity$progressAnimationListener$1 progressAnimationListener = new RewardProgress.OnRewardProgressListener() { // from class: com.lolaspeak.lolaspeak.modules.wordsreward.activity.WordsRewardActivity$progressAnimationListener$1
        @Override // com.lolaspeak.lolaspeak.components.RewardProgress.OnRewardProgressListener
        public void onProgressAnimationEnd(double x, double y) {
            WordsRewardInteractorInput wordsRewardInteractorInput;
            wordsRewardInteractorInput = WordsRewardActivity.this.interactor;
            if (wordsRewardInteractorInput == null) {
                Intrinsics.throwUninitializedPropertyAccessException("interactor");
                wordsRewardInteractorInput = null;
            }
            wordsRewardInteractorInput.notifyProgressAnimationEnd(x, y);
        }
    };
    private final WordsProgressItemAdapter learnedWordsAdapter = new WordsProgressItemAdapter();
    private final WordsProgressItemAdapter inProgressWordsAdapter = new WordsProgressItemAdapter();

    @Override // com.lolaspeak.lolaspeak.components.LocalizedActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ActivityWordsRewardBinding inflate = ActivityWordsRewardBinding.inflate(getLayoutInflater());
        Intrinsics.checkNotNullExpressionValue(inflate, "inflate(...)");
        this.binding = inflate;
        WordsRewardInteractorInput wordsRewardInteractorInput = null;
        if (inflate == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            inflate = null;
        }
        setContentView(inflate.getRoot());
        WordsRewardConfigurator.INSTANCE.configure(this);
        configureView();
        WordsRewardInteractorInput wordsRewardInteractorInput2 = this.interactor;
        if (wordsRewardInteractorInput2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
        } else {
            wordsRewardInteractorInput = wordsRewardInteractorInput2;
        }
        wordsRewardInteractorInput.initialize();
    }

    public final void configure(WordsRewardInteractorInput interactor, WordsRewardRouterInput router) {
        Intrinsics.checkNotNullParameter(interactor, "interactor");
        Intrinsics.checkNotNullParameter(router, "router");
        this.interactor = interactor;
        this.router = router;
    }

    private final void configureView() {
        WordsRewardActivity wordsRewardActivity = this;
        this.fillingProgressAudioPlayer = MediaPlayer.create(wordsRewardActivity, R.raw.filling_progress);
        this.fillingProgressCompletedAudioPlayer = MediaPlayer.create(wordsRewardActivity, R.raw.success);
        ActivityWordsRewardBinding activityWordsRewardBinding = this.binding;
        ActivityWordsRewardBinding activityWordsRewardBinding2 = null;
        if (activityWordsRewardBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityWordsRewardBinding = null;
        }
        activityWordsRewardBinding.learnedWordsContainer.setBackground(BackgroundFactory.cardViewNormal$default(BackgroundFactory.INSTANCE, wordsRewardActivity, 0.0f, 0.0f, 6, null));
        ActivityWordsRewardBinding activityWordsRewardBinding3 = this.binding;
        if (activityWordsRewardBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityWordsRewardBinding3 = null;
        }
        activityWordsRewardBinding3.inProgressWordsContainer.setBackground(BackgroundFactory.cardViewNormal$default(BackgroundFactory.INSTANCE, wordsRewardActivity, 0.0f, 0.0f, 6, null));
        ActivityWordsRewardBinding activityWordsRewardBinding4 = this.binding;
        if (activityWordsRewardBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityWordsRewardBinding4 = null;
        }
        activityWordsRewardBinding4.closeButton.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.wordsreward.activity.WordsRewardActivity$$ExternalSyntheticLambda2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                WordsRewardActivity.configureView$lambda$0(WordsRewardActivity.this, view);
            }
        });
        ActivityWordsRewardBinding activityWordsRewardBinding5 = this.binding;
        if (activityWordsRewardBinding5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityWordsRewardBinding5 = null;
        }
        activityWordsRewardBinding5.continueButton.setBackground(BackgroundFactory.primaryButton$default(BackgroundFactory.INSTANCE, wordsRewardActivity, 0.0f, 0.0f, 6, null));
        ActivityWordsRewardBinding activityWordsRewardBinding6 = this.binding;
        if (activityWordsRewardBinding6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityWordsRewardBinding6 = null;
        }
        activityWordsRewardBinding6.continueButton.setOnClickListener(new View.OnClickListener() { // from class: com.lolaspeak.lolaspeak.modules.wordsreward.activity.WordsRewardActivity$$ExternalSyntheticLambda3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                WordsRewardActivity.configureView$lambda$1(WordsRewardActivity.this, view);
            }
        });
        ActivityWordsRewardBinding activityWordsRewardBinding7 = this.binding;
        if (activityWordsRewardBinding7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityWordsRewardBinding7 = null;
        }
        activityWordsRewardBinding7.learnedWordsRecyclerView.setLayoutManager(new LinearLayoutManager(wordsRewardActivity));
        ActivityWordsRewardBinding activityWordsRewardBinding8 = this.binding;
        if (activityWordsRewardBinding8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityWordsRewardBinding8 = null;
        }
        activityWordsRewardBinding8.learnedWordsRecyclerView.setAdapter(this.learnedWordsAdapter);
        ActivityWordsRewardBinding activityWordsRewardBinding9 = this.binding;
        if (activityWordsRewardBinding9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityWordsRewardBinding9 = null;
        }
        activityWordsRewardBinding9.inProgressWordsRecyclerView.setLayoutManager(new LinearLayoutManager(wordsRewardActivity));
        ActivityWordsRewardBinding activityWordsRewardBinding10 = this.binding;
        if (activityWordsRewardBinding10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            activityWordsRewardBinding2 = activityWordsRewardBinding10;
        }
        activityWordsRewardBinding2.inProgressWordsRecyclerView.setAdapter(this.inProgressWordsAdapter);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void configureView$lambda$0(WordsRewardActivity wordsRewardActivity, View view) {
        WordsRewardInteractorInput wordsRewardInteractorInput = wordsRewardActivity.interactor;
        if (wordsRewardInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            wordsRewardInteractorInput = null;
        }
        wordsRewardInteractorInput.requestToClose();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void configureView$lambda$1(WordsRewardActivity wordsRewardActivity, View view) {
        WordsRewardInteractorInput wordsRewardInteractorInput = wordsRewardActivity.interactor;
        if (wordsRewardInteractorInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("interactor");
            wordsRewardInteractorInput = null;
        }
        wordsRewardInteractorInput.requestToClose();
    }

    @Override // com.lolaspeak.lolaspeak.modules.wordsreward.activity.WordsRewardActivityInput
    public void close() {
        WordsRewardRouterInput wordsRewardRouterInput = this.router;
        if (wordsRewardRouterInput == null) {
            Intrinsics.throwUninitializedPropertyAccessException("router");
            wordsRewardRouterInput = null;
        }
        wordsRewardRouterInput.close();
    }

    @Override // com.lolaspeak.lolaspeak.modules.wordsreward.activity.WordsRewardActivityInput
    public void displayShowTranslations(boolean value) {
        this.learnedWordsAdapter.setShowTranslations(value);
        this.inProgressWordsAdapter.setShowTranslations(value);
    }

    @Override // com.lolaspeak.lolaspeak.modules.wordsreward.activity.WordsRewardActivityInput
    public void displayActivityResult(List<Integer> completedIds) {
        Intrinsics.checkNotNullParameter(completedIds, "completedIds");
        Intent intent = new Intent();
        intent.putExtra(COMPLETED_IDS_EXTRA, CollectionsKt.toIntArray(completedIds));
        setResult(-1, intent);
    }

    @Override // com.lolaspeak.lolaspeak.modules.wordsreward.activity.WordsRewardActivityInput
    public void displayScore(int score) {
        ActivityWordsRewardBinding activityWordsRewardBinding = this.binding;
        ActivityWordsRewardBinding activityWordsRewardBinding2 = null;
        if (activityWordsRewardBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityWordsRewardBinding = null;
        }
        activityWordsRewardBinding.progressBar.setListener(this.progressAnimationListener);
        ActivityWordsRewardBinding activityWordsRewardBinding3 = this.binding;
        if (activityWordsRewardBinding3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityWordsRewardBinding3 = null;
        }
        activityWordsRewardBinding3.progressBar.setDuration(2100);
        ActivityWordsRewardBinding activityWordsRewardBinding4 = this.binding;
        if (activityWordsRewardBinding4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
        } else {
            activityWordsRewardBinding2 = activityWordsRewardBinding4;
        }
        activityWordsRewardBinding2.progressBar.setProgress(score);
        MediaPlayer mediaPlayer = this.fillingProgressAudioPlayer;
        if (mediaPlayer != null) {
            mediaPlayer.start();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.wordsreward.activity.WordsRewardActivityInput
    public void stopProgressAudio() {
        ActivityWordsRewardBinding activityWordsRewardBinding = this.binding;
        if (activityWordsRewardBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityWordsRewardBinding = null;
        }
        activityWordsRewardBinding.progressBar.setListener(null);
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

    @Override // com.lolaspeak.lolaspeak.modules.wordsreward.activity.WordsRewardActivityInput
    public void playProgressCompletedAudio() {
        MediaPlayer create = MediaPlayer.create(this, R.raw.success);
        this.fillingProgressCompletedAudioPlayer = create;
        if (create != null) {
            create.start();
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.wordsreward.activity.WordsRewardActivityInput
    public void displayCompletedWords(int newLearned, List<WordsProgressPackItem> completed) {
        Intrinsics.checkNotNullParameter(completed, "completed");
        if (completed.isEmpty()) {
            return;
        }
        ActivityWordsRewardBinding activityWordsRewardBinding = null;
        if (newLearned > 0) {
            ActivityWordsRewardBinding activityWordsRewardBinding2 = this.binding;
            if (activityWordsRewardBinding2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityWordsRewardBinding2 = null;
            }
            activityWordsRewardBinding2.learnedWordsTextView.setText("+" + newLearned);
            ActivityWordsRewardBinding activityWordsRewardBinding3 = this.binding;
            if (activityWordsRewardBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                activityWordsRewardBinding = activityWordsRewardBinding3;
            }
            activityWordsRewardBinding.learnedWordsTextView.setVisibility(0);
        } else {
            ActivityWordsRewardBinding activityWordsRewardBinding4 = this.binding;
            if (activityWordsRewardBinding4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                activityWordsRewardBinding = activityWordsRewardBinding4;
            }
            activityWordsRewardBinding.learnedWordsTextView.setVisibility(8);
        }
        this.learnedWordsAdapter.submitList(completed, new Runnable() { // from class: com.lolaspeak.lolaspeak.modules.wordsreward.activity.WordsRewardActivity$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                WordsRewardActivity.displayCompletedWords$lambda$0(WordsRewardActivity.this);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void displayCompletedWords$lambda$0(WordsRewardActivity wordsRewardActivity) {
        ActivityWordsRewardBinding activityWordsRewardBinding = wordsRewardActivity.binding;
        if (activityWordsRewardBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityWordsRewardBinding = null;
        }
        ConstraintLayout learnedWordsContainer = activityWordsRewardBinding.learnedWordsContainer;
        Intrinsics.checkNotNullExpressionValue(learnedWordsContainer, "learnedWordsContainer");
        ViewExtKt.visible$default(learnedWordsContainer, false, 0L, 3, null);
    }

    @Override // com.lolaspeak.lolaspeak.modules.wordsreward.activity.WordsRewardActivityInput
    public void displayInProgressWords(int newInProgress, List<WordsProgressPackItem> inProgress) {
        Intrinsics.checkNotNullParameter(inProgress, "inProgress");
        if (inProgress.isEmpty()) {
            return;
        }
        ActivityWordsRewardBinding activityWordsRewardBinding = null;
        if (newInProgress > 0) {
            ActivityWordsRewardBinding activityWordsRewardBinding2 = this.binding;
            if (activityWordsRewardBinding2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
                activityWordsRewardBinding2 = null;
            }
            activityWordsRewardBinding2.inProgressWordsTextView.setText("+" + newInProgress);
            ActivityWordsRewardBinding activityWordsRewardBinding3 = this.binding;
            if (activityWordsRewardBinding3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                activityWordsRewardBinding = activityWordsRewardBinding3;
            }
            activityWordsRewardBinding.inProgressWordsTextView.setVisibility(0);
        } else {
            ActivityWordsRewardBinding activityWordsRewardBinding4 = this.binding;
            if (activityWordsRewardBinding4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("binding");
            } else {
                activityWordsRewardBinding = activityWordsRewardBinding4;
            }
            activityWordsRewardBinding.inProgressWordsTextView.setVisibility(8);
        }
        this.inProgressWordsAdapter.submitList(inProgress, new Runnable() { // from class: com.lolaspeak.lolaspeak.modules.wordsreward.activity.WordsRewardActivity$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                WordsRewardActivity.displayInProgressWords$lambda$0(WordsRewardActivity.this);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void displayInProgressWords$lambda$0(WordsRewardActivity wordsRewardActivity) {
        ActivityWordsRewardBinding activityWordsRewardBinding = wordsRewardActivity.binding;
        if (activityWordsRewardBinding == null) {
            Intrinsics.throwUninitializedPropertyAccessException("binding");
            activityWordsRewardBinding = null;
        }
        ConstraintLayout inProgressWordsContainer = activityWordsRewardBinding.inProgressWordsContainer;
        Intrinsics.checkNotNullExpressionValue(inProgressWordsContainer, "inProgressWordsContainer");
        ViewExtKt.visible$default(inProgressWordsContainer, false, 0L, 3, null);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        stopProgressAudio();
    }
}
