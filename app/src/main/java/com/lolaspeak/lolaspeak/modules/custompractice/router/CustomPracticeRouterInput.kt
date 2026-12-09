package com.lolaspeak.lolaspeak.modules.custompractice.router

import android.content.Intent
import androidx.activity.result.ActivityResultLauncher

interface CustomPracticeRouterInput {
    fun close()
    fun openPaywall(launcher: ActivityResultLauncher<Intent>)
    fun openWinbackOffer(launcher: ActivityResultLauncher<Intent>)
    fun openChatPractice(
        launcher: ActivityResultLauncher<Intent>,
        chatId: Int,
        chatDifficulty: String
    )
    fun openGrammarExercise(launcher: ActivityResultLauncher<Intent>, aiContentId: Int)
    fun openGrammarSpeaking(launcher: ActivityResultLauncher<Intent>, aiContentId: Int)
    fun openPhrasePack(launcher: ActivityResultLauncher<Intent>, packId: Int)
    fun openWordsPractice(launcher: ActivityResultLauncher<Intent>, selectedWords: List<Int>)
    fun openWordsToLearn(launcher: ActivityResultLauncher<Intent>, aiContentId: Int)
}
