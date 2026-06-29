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
import java.util.List
import kotlin.collections.CollectionsKt
class CustomPracticeRouter : CustomPracticeRouterInput {
    private var xi: ,
    fun CustomPracticeRouter(activity: WeakReference<CustomPracticeActivity>): public {
        activity = activity
    }
    fun close(): Unit {
        val customPracticeActivity: CustomPracticeActivity = activity.get()
        if (customPracticeActivity != null) {
        customPracticeActivity.finishAfterTransition()
    }
    fun openPaywall(launcher: ActivityResultLauncher<Intent>): Unit {
        val customPracticeActivity: CustomPracticeActivity = activity.get()
        if (customPracticeActivity != null) {
        val intent: Intent = Intent(customPracticeActivity, (Class<?>) PaywallActivity.class)
        intent.putExtra("ACTIVITY_SOURCE_EXTRA", Source.SEARCH_HISTORY)
        launcher.launch(intent)
    }
    fun openWinbackOffer(launcher: ActivityResultLauncher<Intent>): Unit {
        val customPracticeActivity: CustomPracticeActivity = activity.get()
        if (customPracticeActivity != null) {
        val intent: Intent = Intent(customPracticeActivity, (Class<?>) WinbackOfferActivity.class)
        intent.putExtra("ACTIVITY_SOURCE_EXTRA", Source.SEARCH_HISTORY)
        intent.putExtra(WinbackOfferActivity.IS_FIRST_OFFER_EXTRA, false)
        launcher.launch(intent)
    }
    fun openChatPractice(launcher: ActivityResultLauncher<Intent>, chatId: Int, chatDifficulty: String): Unit {
        val customPracticeActivity: CustomPracticeActivity = activity.get()
        if (customPracticeActivity != null) {
        val intent: Intent = Intent(customPracticeActivity, (Class<?>) ChatPracticeActivity.class)
        intent.putExtra("CHAT_ID_EXTRA", chatId)
        intent.putExtra(ChatPracticeActivity.CHAT_DIFFICULTY_EXTRA, chatDifficulty)
        intent.putExtra(ChatPracticeActivity.IS_FREE_SPEAKING_EXTRA, true)
        intent.putExtra(ChatPracticeActivity.IS_USER_GENERATED_EXTRA, true)
        intent.putExtra("ACTIVITY_SOURCE_EXTRA", Source.SEARCH_HISTORY)
        launcher.launch(intent)
    }
    fun openGrammarExercise(launcher: ActivityResultLauncher<Intent>, aiContentId: Int): Unit {
        val customPracticeActivity: CustomPracticeActivity = activity.get()
        if (customPracticeActivity != null) {
        val intent: Intent = Intent(customPracticeActivity, (Class<?>) WordsPracticeActivity.class)
        intent.putExtra("WORDS_COLLECTION_KIND_EXTRA", WordsCollectionKind.DEFAULT)
        intent.putExtra(WordsPracticeActivity.GRAMMAR_TOPIC_ID_EXTRA, aiContentId)
        intent.putExtra("ACTIVITY_SOURCE_EXTRA", Source.SEARCH_HISTORY)
        launcher.launch(intent)
    }
    fun openGrammarSpeaking(launcher: ActivityResultLauncher<Intent>, aiContentId: Int): Unit {
        val customPracticeActivity: CustomPracticeActivity = activity.get()
        if (customPracticeActivity != null) {
        val intent: Intent = Intent(customPracticeActivity, (Class<?>) GrammarSpeakingActivity.class)
        intent.putExtra(GrammarSpeakingActivity.GRAMMAR_SPEAKING_ID_EXTRA, aiContentId)
        intent.putExtra("IS_AI_CONTENT_EXTRA", true)
        launcher.launch(intent)
    }
    fun openPhrasePack(launcher: ActivityResultLauncher<Intent>, packId: Int): Unit {
        val customPracticeActivity: CustomPracticeActivity = activity.get()
        if (customPracticeActivity != null) {
        val intent: Intent = Intent(customPracticeActivity, (Class<?>) PronunciationActivity.class)
        intent.putExtra("PACK_ID_EXTRA", packId)
        intent.putExtra("IS_AI_CONTENT_EXTRA", true)
        intent.putExtra("ACTIVITY_SOURCE_EXTRA", Source.SEARCH_HISTORY)
        launcher.launch(intent)
    }
    fun openWordsPractice(launcher: ActivityResultLauncher<Intent>, selectedWords: List<Integer>): Unit {
        val customPracticeActivity: CustomPracticeActivity = activity.get()
        if (customPracticeActivity != null) {
        val intent: Intent = Intent(customPracticeActivity, (Class<?>) WordsPracticeActivity.class)
        intent.putExtra("ACTIVITY_SOURCE_EXTRA", Source.SEARCH_HISTORY)
        intent.putExtra("WORDS_COLLECTION_KIND_EXTRA", WordsCollectionKind.DEFAULT)
        intent.putExtra("WORDS_TO_LEARN_EXTRA", toIntArray(selectedWords))
        launcher.launch(intent)
    }
    fun openWordsToLearn(launcher: ActivityResultLauncher<Intent>, aiContentId: Int): Unit {
        val customPracticeActivity: CustomPracticeActivity = activity.get()
        if (customPracticeActivity != null) {
        val intent: Intent = Intent(customPracticeActivity, (Class<?>) WordsToLearnActivity.class)
        intent.putExtra(WordsToLearnActivity.AI_CONTENT_ID_EXTRA, aiContentId)
        launcher.launch(intent)
    }
}
