package com.lolaspeak.lolaspeak.modules.custompractice.router

import android.content.Intent
import androidx.activity.result.ActivityResultLauncher
import com.lolaspeak.lolaspeak.modules.chatpractice.activity.ChatPracticeActivity
import com.lolaspeak.lolaspeak.modules.custompractice.activity.CustomPracticeActivity
import com.lolaspeak.lolaspeak.modules.grammarspeaking.activity.GrammarSpeakingActivity
import com.lolaspeak.lolaspeak.modules.paywall.activity.PaywallActivity
import com.lolaspeak.lolaspeak.modules.pronunciation.activity.PronunciationActivity
import com.lolaspeak.lolaspeak.modules.winbackoffer.activity.WinbackOfferActivity
import com.lolaspeak.lolaspeak.modules.words.model.WordsCollectionKind
import com.lolaspeak.lolaspeak.modules.wordspractice.activity.WordsPracticeActivity
import com.lolaspeak.lolaspeak.modules.wordstolearn.activity.WordsToLearnActivity
import com.lolaspeak.lolaspeak.services.analytics.mixpanel.model.Source
import java.lang.ref.WeakReference

class CustomPracticeRouter(
    private val activity: WeakReference<CustomPracticeActivity>
) : CustomPracticeRouterInput {

    override fun close() {
        activity.get()?.finishAfterTransition()
    }

    override fun openPaywall(launcher: ActivityResultLauncher<Intent>) {
        val customPracticeActivity = activity.get() ?: return
        val intent = Intent(customPracticeActivity, PaywallActivity::class.java)
        intent.putExtra(PaywallActivity.ACTIVITY_SOURCE_EXTRA, Source.SEARCH_HISTORY)
        launcher.launch(intent)
    }

    override fun openWinbackOffer(launcher: ActivityResultLauncher<Intent>) {
        val customPracticeActivity = activity.get() ?: return
        val intent = Intent(customPracticeActivity, WinbackOfferActivity::class.java)
        intent.putExtra(WinbackOfferActivity.ACTIVITY_SOURCE_EXTRA, Source.SEARCH_HISTORY)
        intent.putExtra(WinbackOfferActivity.IS_FIRST_OFFER_EXTRA, false)
        launcher.launch(intent)
    }

    override fun openChatPractice(
        launcher: ActivityResultLauncher<Intent>,
        chatId: Int,
        chatDifficulty: String
    ) {
        val customPracticeActivity = activity.get() ?: return
        val intent = Intent(customPracticeActivity, ChatPracticeActivity::class.java)
        intent.putExtra(ChatPracticeActivity.CHAT_ID_EXTRA, chatId)
        intent.putExtra(ChatPracticeActivity.CHAT_DIFFICULTY_EXTRA, chatDifficulty)
        intent.putExtra(ChatPracticeActivity.IS_FREE_SPEAKING_EXTRA, true)
        intent.putExtra(ChatPracticeActivity.IS_USER_GENERATED_EXTRA, true)
        intent.putExtra(ChatPracticeActivity.ACTIVITY_SOURCE_EXTRA, Source.SEARCH_HISTORY)
        launcher.launch(intent)
    }

    override fun openGrammarExercise(launcher: ActivityResultLauncher<Intent>, aiContentId: Int) {
        val customPracticeActivity = activity.get() ?: return
        val intent = Intent(customPracticeActivity, WordsPracticeActivity::class.java)
        intent.putExtra(WordsPracticeActivity.WORDS_COLLECTION_KIND_EXTRA, WordsCollectionKind.DEFAULT)
        intent.putExtra(WordsPracticeActivity.GRAMMAR_TOPIC_ID_EXTRA, aiContentId)
        intent.putExtra(WordsPracticeActivity.ACTIVITY_SOURCE_EXTRA, Source.SEARCH_HISTORY)
        launcher.launch(intent)
    }

    override fun openGrammarSpeaking(launcher: ActivityResultLauncher<Intent>, aiContentId: Int) {
        val customPracticeActivity = activity.get() ?: return
        val intent = Intent(customPracticeActivity, GrammarSpeakingActivity::class.java)
        intent.putExtra(GrammarSpeakingActivity.GRAMMAR_SPEAKING_ID_EXTRA, aiContentId)
        intent.putExtra(GrammarSpeakingActivity.IS_AI_CONTENT_EXTRA, true)
        launcher.launch(intent)
    }

    override fun openPhrasePack(launcher: ActivityResultLauncher<Intent>, packId: Int) {
        val customPracticeActivity = activity.get() ?: return
        val intent = Intent(customPracticeActivity, PronunciationActivity::class.java)
        intent.putExtra(PronunciationActivity.PACK_ID_EXTRA, packId)
        intent.putExtra(PronunciationActivity.IS_AI_CONTENT_EXTRA, true)
        intent.putExtra(PronunciationActivity.ACTIVITY_SOURCE_EXTRA, Source.SEARCH_HISTORY)
        launcher.launch(intent)
    }

    override fun openWordsPractice(
        launcher: ActivityResultLauncher<Intent>,
        selectedWords: List<Int>
    ) {
        val customPracticeActivity = activity.get() ?: return
        val intent = Intent(customPracticeActivity, WordsPracticeActivity::class.java)
        intent.putExtra(WordsPracticeActivity.ACTIVITY_SOURCE_EXTRA, Source.SEARCH_HISTORY)
        intent.putExtra(WordsPracticeActivity.WORDS_COLLECTION_KIND_EXTRA, WordsCollectionKind.DEFAULT)
        intent.putExtra(WordsPracticeActivity.WORDS_TO_LEARN_EXTRA, selectedWords.toIntArray())
        launcher.launch(intent)
    }

    override fun openWordsToLearn(launcher: ActivityResultLauncher<Intent>, aiContentId: Int) {
        val customPracticeActivity = activity.get() ?: return
        val intent = Intent(customPracticeActivity, WordsToLearnActivity::class.java)
        intent.putExtra(WordsToLearnActivity.AI_CONTENT_ID_EXTRA, aiContentId)
        launcher.launch(intent)
    }
}
