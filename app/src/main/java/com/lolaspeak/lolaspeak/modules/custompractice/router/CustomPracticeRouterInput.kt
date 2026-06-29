package com.lolaspeak.lolaspeak.modules.custompractice.router

import android.content.Intent
import androidx.activity.result.ActivityResultLauncher
import java.util.List
interface CustomPracticeRouterInput {

    fun close(): Unit
    fun openChatPractice(launcher: ActivityResultLauncher<Intent>, chatId: Int, chatDifficulty: String): Unit
    fun openGrammarExercise(launcher: ActivityResultLauncher<Intent>, aiContentId: Int): Unit
    fun openGrammarSpeaking(launcher: ActivityResultLauncher<Intent>, aiContentId: Int): Unit
    fun openPaywall(launcher: ActivityResultLauncher<Intent>): Unit
    fun openPhrasePack(launcher: ActivityResultLauncher<Intent>, packId: Int): Unit
    fun openWinbackOffer(launcher: ActivityResultLauncher<Intent>): Unit
    fun openWordsPractice(launcher: ActivityResultLauncher<Intent>, selectedWords: List<Integer>): Unit
    fun openWordsToLearn(launcher: ActivityResultLauncher<Intent>, aiContentId: Int): Unit
}
