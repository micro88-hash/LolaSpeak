package com.lolaspeak.lolaspeak.modules.wordspractice.networking

import com.lolaspeak.lolaspeak.networking.model.common.OkResponse
import com.lolaspeak.lolaspeak.networking.model.grammar.GrammarHistoryRequest
import com.lolaspeak.lolaspeak.networking.model.journey.JourneyWordsProgressRequest
import com.lolaspeak.lolaspeak.networking.model.speak.aicontent.AiGenerateGrammarSpeakingResponse
import com.lolaspeak.lolaspeak.networking.model.words.practice.GrammarTopicResultRequest
import com.lolaspeak.lolaspeak.networking.model.words.practice.WordsPracticeDataResponse
import com.lolaspeak.lolaspeak.networking.model.words.practice.WordsPracticeRequest
import com.lolaspeak.lolaspeak.networking.model.words.practice.WordsPracticeResultRequest

interface WordsPracticeNetworkingInput {
    suspend fun getWordsPracticeData(request: WordsPracticeRequest): WordsPracticeDataResponse?
    suspend fun getJourneyWordsPracticeData(journeyItemId: Int): WordsPracticeDataResponse?
    suspend fun getAiGrammarExercise(grammarTopicId: Int): WordsPracticeDataResponse?
    suspend fun generateAiGrammarSpeaking(grammarTopicId: Int): AiGenerateGrammarSpeakingResponse?
    suspend fun getGrammarTopicPracticeData(grammarTopicId: Int, programId: Int): WordsPracticeDataResponse?
    suspend fun saveWordsPracticeResult(request: WordsPracticeResultRequest)
    suspend fun postGrammarTopicProgress(request: GrammarTopicResultRequest)
    suspend fun saveJourneyWordsState(itemId: Int, request: JourneyWordsProgressRequest): OkResponse?
    suspend fun postGrammarHistory(request: GrammarHistoryRequest): OkResponse?
}
