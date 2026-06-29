package com.lolaspeak.lolaspeak.modules.speak.router;

import android.app.ActivityOptions;
import android.content.Intent;
import android.view.View;
import androidx.activity.result.ActivityResultLauncher;
import androidx.fragment.app.FragmentActivity;
import com.lolaspeak.lolaspeak.R;
import com.lolaspeak.lolaspeak.modules.achievement.activity.AchievementActivity;
import com.lolaspeak.lolaspeak.modules.achievement.model.AchievementItem;
import com.lolaspeak.lolaspeak.modules.chatpractice.activity.ChatPracticeActivity;
import com.lolaspeak.lolaspeak.modules.courselist.activity.CourseListActivity;
import com.lolaspeak.lolaspeak.modules.custompractice.activity.CustomPracticeActivity;
import com.lolaspeak.lolaspeak.modules.episodes.activity.EpisodesActivity;
import com.lolaspeak.lolaspeak.modules.freespeaking.activity.FreeSpeakingActivity;
import com.lolaspeak.lolaspeak.modules.grammarspeaking.activity.GrammarSpeakingActivity;
import com.lolaspeak.lolaspeak.modules.languages.activity.LanguagesActivity;
import com.lolaspeak.lolaspeak.modules.languages.model.LanguagesScreenType;
import com.lolaspeak.lolaspeak.modules.leaderboardresult.activity.LeaderboardResultActivity;
import com.lolaspeak.lolaspeak.modules.leaderboardresult.model.LeaderboardResultData;
import com.lolaspeak.lolaspeak.modules.main.activity.MainActivityInput;
import com.lolaspeak.lolaspeak.modules.phrasepacklist.activity.PhrasePackListActivity;
import com.lolaspeak.lolaspeak.modules.profile.activity.ProfileActivity;
import com.lolaspeak.lolaspeak.modules.pronunciation.activity.PronunciationActivity;
import com.lolaspeak.lolaspeak.modules.readingchats.activity.ReadingChatsActivity;
import com.lolaspeak.lolaspeak.modules.speak.fragment.SpeakFragment;
import com.lolaspeak.lolaspeak.modules.streakdaycompleted.activity.StreakDayCompletedActivity;
import com.lolaspeak.lolaspeak.modules.studybuddy.activity.StudyBuddyActivity;
import com.lolaspeak.lolaspeak.modules.words.model.WordsCollectionKind;
import com.lolaspeak.lolaspeak.modules.wordspractice.activity.WordsPracticeActivity;
import com.lolaspeak.lolaspeak.modules.wordstolearn.activity.WordsToLearnActivity;
import com.lolaspeak.lolaspeak.networking.model.streak.StreakProgress;
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.Source;
import io.sentry.protocol.Request;
import java.lang.ref.WeakReference;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: SpeakRouter.kt */
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0016J\u0010\u0010\u000b\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\rH\u0016J\u0018\u0010\u000e\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\u0011H\u0016J\u0010\u0010\u0012\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\u0014H\u0016J\u0010\u0010\u0015\u001a\u00020\b2\u0006\u0010\u0016\u001a\u00020\u0017H\u0016J\b\u0010\u0018\u001a\u00020\bH\u0016J\b\u0010\u0019\u001a\u00020\bH\u0016J\b\u0010\u001a\u001a\u00020\bH\u0016J\b\u0010\u001b\u001a\u00020\bH\u0016J\b\u0010\u001c\u001a\u00020\bH\u0016J(\u0010\u001d\u001a\u00020\b2\u0006\u0010\u001e\u001a\u00020\n2\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\u00112\u0006\u0010\"\u001a\u00020\u0011H\u0016J\u0010\u0010#\u001a\u00020\b2\u0006\u0010$\u001a\u00020%H\u0016J\u0016\u0010&\u001a\u00020\b2\f\u0010'\u001a\b\u0012\u0004\u0012\u00020)0(H\u0016J\b\u0010*\u001a\u00020\bH\u0016J\u001e\u0010+\u001a\u00020\b2\f\u0010'\u001a\b\u0012\u0004\u0012\u00020)0(2\u0006\u0010,\u001a\u00020\nH\u0016J\u0016\u0010-\u001a\u00020\b2\f\u0010.\u001a\b\u0012\u0004\u0012\u00020\n0/H\u0016J\u001e\u00100\u001a\u00020\b2\f\u0010'\u001a\b\u0012\u0004\u0012\u00020)0(2\u0006\u0010,\u001a\u00020\nH\u0016J\u0010\u00101\u001a\u00020\b2\u0006\u0010,\u001a\u00020\nH\u0016J\u0018\u00102\u001a\u00020\b2\u0006\u00103\u001a\u00020 2\u0006\u00104\u001a\u00020\nH\u0016J\b\u00105\u001a\u00020\bH\u0016R\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u00066"}, d2 = {"Lcom/lolaspeak/lolaspeak/modules/speak/router/SpeakRouter;", "Lcom/lolaspeak/lolaspeak/modules/speak/router/SpeakRouterInput;", "fragment", "Ljava/lang/ref/WeakReference;", "Lcom/lolaspeak/lolaspeak/modules/speak/fragment/SpeakFragment;", "<init>", "(Ljava/lang/ref/WeakReference;)V", "openCourse", "", "id", "", "openPaywall", "source", "Lcom/lolaspeak/lolaspeak/services/analytics/mixpanel/model/Source;", "openPhrasePack", "packId", "isAiContent", "", "openAchievement", "achievement", "Lcom/lolaspeak/lolaspeak/modules/achievement/model/AchievementItem;", "openStreakDayCompleted", "streakProgress", "Lcom/lolaspeak/lolaspeak/networking/model/streak/StreakProgress;", "openProfile", "openCourseList", "openPhrasePackList", "openFreeSpeakingList", "openReadingChats", "openChatPractice", "chatId", "chatDifficulty", "", "isFreeSpeaking", "isUserGenerated", "openLeaderboardResult", "data", "Lcom/lolaspeak/lolaspeak/modules/leaderboardresult/model/LeaderboardResultData;", "openLanguagesScreen", "launcher", "Landroidx/activity/result/ActivityResultLauncher;", "Landroid/content/Intent;", "openStudyBuddy", "openWordsToLearn", "aiContentId", "openWordsPractice", "selectedWords", "", "openGrammarExercise", "openGrammarSpeaking", "openSearchHistory", "searchText", "selectedTab", "openGiftPurchaseScreen", "app_lolaspeakProdRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes5.dex */
public final class SpeakRouter implements SpeakRouterInput {
    private final WeakReference<SpeakFragment> fragment;

    public SpeakRouter(WeakReference<SpeakFragment> fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.fragment = fragment;
    }

    @Override // com.lolaspeak.lolaspeak.modules.speak.router.SpeakRouterInput
    public void openCourse(int id) {
        SpeakFragment speakFragment = this.fragment.get();
        if (speakFragment != null) {
            Intent intent = new Intent(speakFragment.getActivity(), (Class<?>) EpisodesActivity.class);
            intent.putExtra(EpisodesActivity.COURSE_ID_EXTRA, id);
            FragmentActivity activity = speakFragment.getActivity();
            if (activity != null) {
                activity.startActivity(intent);
            }
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.speak.router.SpeakRouterInput
    public void openPaywall(Source source) {
        Intrinsics.checkNotNullParameter(source, "source");
        SpeakFragment speakFragment = this.fragment.get();
        MainActivityInput mainActivityInput = (MainActivityInput) (speakFragment != null ? speakFragment.getActivity() : null);
        if (mainActivityInput == null) {
            return;
        }
        mainActivityInput.paywallRequestedFromChildFragment(source);
    }

    @Override // com.lolaspeak.lolaspeak.modules.speak.router.SpeakRouterInput
    public void openPhrasePack(int packId, boolean isAiContent) {
        SpeakFragment speakFragment = this.fragment.get();
        if (speakFragment != null) {
            Intent intent = new Intent(speakFragment.getActivity(), (Class<?>) PronunciationActivity.class);
            intent.putExtra("PACK_ID_EXTRA", packId);
            intent.putExtra("IS_AI_CONTENT_EXTRA", isAiContent);
            intent.putExtra("ACTIVITY_SOURCE_EXTRA", Source.SPEAK);
            FragmentActivity activity = speakFragment.getActivity();
            if (activity != null) {
                activity.startActivity(intent);
            }
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.speak.router.SpeakRouterInput
    public void openAchievement(AchievementItem achievement) {
        FragmentActivity activity;
        Intrinsics.checkNotNullParameter(achievement, "achievement");
        SpeakFragment speakFragment = this.fragment.get();
        if (speakFragment == null || (activity = speakFragment.getActivity()) == null) {
            return;
        }
        Intent intent = new Intent(activity, (Class<?>) AchievementActivity.class);
        intent.putExtra(AchievementActivity.ACHIEVEMENT_ITEM_EXTRA, achievement);
        intent.putExtra(AchievementActivity.IS_NEW_ACHIEVEMENT_EXTRA, true);
        activity.startActivity(intent);
    }

    @Override // com.lolaspeak.lolaspeak.modules.speak.router.SpeakRouterInput
    public void openStreakDayCompleted(StreakProgress streakProgress) {
        FragmentActivity activity;
        Intrinsics.checkNotNullParameter(streakProgress, "streakProgress");
        SpeakFragment speakFragment = this.fragment.get();
        if (speakFragment == null || (activity = speakFragment.getActivity()) == null) {
            return;
        }
        Intent intent = new Intent(activity, (Class<?>) StreakDayCompletedActivity.class);
        intent.putExtra(StreakDayCompletedActivity.STREAK_PROGRESS_EXTRA, streakProgress);
        activity.startActivity(intent);
    }

    @Override // com.lolaspeak.lolaspeak.modules.speak.router.SpeakRouterInput
    public void openProfile() {
        SpeakFragment speakFragment = this.fragment.get();
        if (speakFragment != null) {
            Intent intent = new Intent(speakFragment.getActivity(), (Class<?>) ProfileActivity.class);
            FragmentActivity activity = speakFragment.getActivity();
            if (activity != null) {
                activity.startActivity(intent);
            }
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.speak.router.SpeakRouterInput
    public void openCourseList() {
        SpeakFragment speakFragment = this.fragment.get();
        if (speakFragment != null) {
            Intent intent = new Intent(speakFragment.getActivity(), (Class<?>) CourseListActivity.class);
            FragmentActivity activity = speakFragment.getActivity();
            if (activity != null) {
                activity.startActivity(intent);
            }
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.speak.router.SpeakRouterInput
    public void openPhrasePackList() {
        SpeakFragment speakFragment = this.fragment.get();
        if (speakFragment != null) {
            Intent intent = new Intent(speakFragment.getActivity(), (Class<?>) PhrasePackListActivity.class);
            FragmentActivity activity = speakFragment.getActivity();
            if (activity != null) {
                activity.startActivity(intent);
            }
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.speak.router.SpeakRouterInput
    public void openFreeSpeakingList() {
        SpeakFragment speakFragment = this.fragment.get();
        if (speakFragment != null) {
            Intent intent = new Intent(speakFragment.getActivity(), (Class<?>) FreeSpeakingActivity.class);
            FragmentActivity activity = speakFragment.getActivity();
            if (activity != null) {
                activity.startActivity(intent);
            }
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.speak.router.SpeakRouterInput
    public void openReadingChats() {
        SpeakFragment speakFragment = this.fragment.get();
        if (speakFragment != null) {
            Intent intent = new Intent(speakFragment.getActivity(), (Class<?>) ReadingChatsActivity.class);
            FragmentActivity activity = speakFragment.getActivity();
            if (activity != null) {
                activity.startActivity(intent);
            }
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.speak.router.SpeakRouterInput
    public void openChatPractice(int chatId, String chatDifficulty, boolean isFreeSpeaking, boolean isUserGenerated) {
        Intrinsics.checkNotNullParameter(chatDifficulty, "chatDifficulty");
        SpeakFragment speakFragment = this.fragment.get();
        if (speakFragment != null) {
            Intent intent = new Intent(speakFragment.getActivity(), (Class<?>) ChatPracticeActivity.class);
            intent.putExtra("CHAT_ID_EXTRA", chatId);
            intent.putExtra(ChatPracticeActivity.CHAT_DIFFICULTY_EXTRA, chatDifficulty);
            intent.putExtra(ChatPracticeActivity.IS_FREE_SPEAKING_EXTRA, isFreeSpeaking);
            intent.putExtra(ChatPracticeActivity.IS_USER_GENERATED_EXTRA, isUserGenerated);
            intent.putExtra("ACTIVITY_SOURCE_EXTRA", Source.SPEAK);
            FragmentActivity activity = speakFragment.getActivity();
            if (activity != null) {
                activity.startActivity(intent);
            }
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.speak.router.SpeakRouterInput
    public void openLeaderboardResult(LeaderboardResultData data) {
        Intrinsics.checkNotNullParameter(data, "data");
        SpeakFragment speakFragment = this.fragment.get();
        if (speakFragment != null) {
            Intent intent = new Intent(speakFragment.getActivity(), (Class<?>) LeaderboardResultActivity.class);
            intent.putExtra(LeaderboardResultActivity.LEADERBOARD_RESULT_DATA_EXTRA, data);
            FragmentActivity activity = speakFragment.getActivity();
            if (activity != null) {
                activity.startActivity(intent);
            }
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.speak.router.SpeakRouterInput
    public void openLanguagesScreen(ActivityResultLauncher<Intent> launcher) {
        FragmentActivity activity;
        Intrinsics.checkNotNullParameter(launcher, "launcher");
        SpeakFragment speakFragment = this.fragment.get();
        if (speakFragment == null || (activity = speakFragment.getActivity()) == null) {
            return;
        }
        Intent intent = new Intent(activity, (Class<?>) LanguagesActivity.class);
        intent.putExtra(LanguagesActivity.SCREEN_TYPE_EXTRA, LanguagesScreenType.NATIVE_LANGUAGE);
        launcher.launch(intent);
    }

    @Override // com.lolaspeak.lolaspeak.modules.speak.router.SpeakRouterInput
    public void openStudyBuddy() {
        SpeakFragment speakFragment = this.fragment.get();
        if (speakFragment != null) {
            Intent intent = new Intent(speakFragment.getActivity(), (Class<?>) StudyBuddyActivity.class);
            FragmentActivity activity = speakFragment.getActivity();
            if (activity != null) {
                activity.startActivity(intent);
            }
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.speak.router.SpeakRouterInput
    public void openWordsToLearn(ActivityResultLauncher<Intent> launcher, int aiContentId) {
        Intrinsics.checkNotNullParameter(launcher, "launcher");
        SpeakFragment speakFragment = this.fragment.get();
        if (speakFragment != null) {
            Intent intent = new Intent(speakFragment.getActivity(), (Class<?>) WordsToLearnActivity.class);
            intent.putExtra(WordsToLearnActivity.AI_CONTENT_ID_EXTRA, aiContentId);
            launcher.launch(intent);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.speak.router.SpeakRouterInput
    public void openWordsPractice(List<Integer> selectedWords) {
        Intrinsics.checkNotNullParameter(selectedWords, "selectedWords");
        SpeakFragment speakFragment = this.fragment.get();
        if (speakFragment != null) {
            Intent intent = new Intent(speakFragment.getActivity(), (Class<?>) WordsPracticeActivity.class);
            intent.putExtra("ACTIVITY_SOURCE_EXTRA", Source.SPEAK);
            intent.putExtra("WORDS_COLLECTION_KIND_EXTRA", WordsCollectionKind.DEFAULT);
            intent.putExtra("WORDS_TO_LEARN_EXTRA", CollectionsKt.toIntArray(selectedWords));
            FragmentActivity activity = speakFragment.getActivity();
            if (activity != null) {
                activity.startActivity(intent);
            }
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.speak.router.SpeakRouterInput
    public void openGrammarExercise(ActivityResultLauncher<Intent> launcher, int aiContentId) {
        Intrinsics.checkNotNullParameter(launcher, "launcher");
        SpeakFragment speakFragment = this.fragment.get();
        if (speakFragment != null) {
            Intent intent = new Intent(speakFragment.getActivity(), (Class<?>) WordsPracticeActivity.class);
            intent.putExtra("WORDS_COLLECTION_KIND_EXTRA", WordsCollectionKind.DEFAULT);
            intent.putExtra(WordsPracticeActivity.GRAMMAR_TOPIC_ID_EXTRA, aiContentId);
            intent.putExtra("ACTIVITY_SOURCE_EXTRA", Source.SPEAK);
            launcher.launch(intent);
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.speak.router.SpeakRouterInput
    public void openGrammarSpeaking(int aiContentId) {
        SpeakFragment speakFragment = this.fragment.get();
        if (speakFragment != null) {
            Intent intent = new Intent(speakFragment.getActivity(), (Class<?>) GrammarSpeakingActivity.class);
            intent.putExtra(GrammarSpeakingActivity.GRAMMAR_SPEAKING_ID_EXTRA, aiContentId);
            intent.putExtra("IS_AI_CONTENT_EXTRA", true);
            FragmentActivity activity = speakFragment.getActivity();
            if (activity != null) {
                activity.startActivity(intent);
            }
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.speak.router.SpeakRouterInput
    public void openSearchHistory(String searchText, int selectedTab) {
        Intrinsics.checkNotNullParameter(searchText, "searchText");
        SpeakFragment speakFragment = this.fragment.get();
        if (speakFragment != null) {
            Intent intent = new Intent(speakFragment.getActivity(), (Class<?>) CustomPracticeActivity.class);
            if (searchText.length() > 0) {
                intent.putExtra(CustomPracticeActivity.SEARCH_TEXT_EXTRA, searchText);
            }
            if (selectedTab >= 0) {
                intent.putExtra(CustomPracticeActivity.SELECTED_TAB_EXTRA, selectedTab);
            }
            View view = speakFragment.getView();
            View findViewById = view != null ? view.findViewById(R.id.searchTextContainer) : null;
            if (findViewById != null && speakFragment.getActivity() != null) {
                ActivityOptions makeSceneTransitionAnimation = ActivityOptions.makeSceneTransitionAnimation(speakFragment.requireActivity(), findViewById, "search_text_container_transition");
                FragmentActivity activity = speakFragment.getActivity();
                if (activity != null) {
                    activity.startActivity(intent, makeSceneTransitionAnimation.toBundle());
                    return;
                }
                return;
            }
            FragmentActivity activity2 = speakFragment.getActivity();
            if (activity2 != null) {
                activity2.startActivity(intent);
            }
        }
    }

    @Override // com.lolaspeak.lolaspeak.modules.speak.router.SpeakRouterInput
    public void openGiftPurchaseScreen() {
        SpeakFragment speakFragment = this.fragment.get();
        MainActivityInput mainActivityInput = (MainActivityInput) (speakFragment != null ? speakFragment.getActivity() : null);
        if (mainActivityInput == null) {
            return;
        }
        mainActivityInput.giftPurchaseRequestedFromChildFragment();
    }
}
