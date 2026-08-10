package com.lolaspeak.lolaspeak.database.entity.grammar

import com.lolaspeak.lolaspeak.database.BackendDatabase
import com.lolaspeak.lolaspeak.database.dao.GrammarDataDao
import com.lolaspeak.lolaspeak.extensions.cleaned
import com.lolaspeak.lolaspeak.networking.model.common.OkResponse
import com.lolaspeak.lolaspeak.networking.model.grammar.GrammarExerciseType
import com.lolaspeak.lolaspeak.networking.model.grammar.GrammarHistoryRequest
import com.lolaspeak.lolaspeak.networking.model.grammar.GrammarLevel
import com.lolaspeak.lolaspeak.networking.model.grammar.GrammarNextPractice
import com.lolaspeak.lolaspeak.networking.model.grammar.GrammarProgramResponse
import com.lolaspeak.lolaspeak.networking.model.grammar.GrammarSpeakingCompareRequest
import com.lolaspeak.lolaspeak.networking.model.grammar.GrammarSpeakingCompareResponse
import com.lolaspeak.lolaspeak.networking.model.grammar.GrammarSpeakingProgressRequest
import com.lolaspeak.lolaspeak.networking.model.grammar.GrammarSpeakingProgressResponse
import com.lolaspeak.lolaspeak.networking.model.grammar.GrammarSpeakingResponse
import com.lolaspeak.lolaspeak.networking.model.grammar.GrammarTheoryResponse
import com.lolaspeak.lolaspeak.networking.model.words.practice.GrammarTopicResultRequest
import com.lolaspeak.lolaspeak.networking.model.words.practice.WordsPracticeDataResponse
import java.security.InvalidParameterException

class GrammarRepository (private val db: BackendDatabase) {
    private val dao: GrammarDataDao by lazy { db.grammarDataDao() }

    suspend fun getGrammarProgramAll(): GrammarProgramResponse {
        // fake data for now
        val levels = dao.getCefrLevels()
        val levelPrograms = levels.map { level ->
            val topicData = dao.getProgramsByLevel(level.id).map { program ->
                val practiceList = dao.getProgramPracticeList(program.id)
                    .map { it.toModel() }
                    .map { item ->
                        when (item.type) {
                            GrammarExerciseType.TOPIC -> {
                                val topicHistory = dao.getTopicProgress(item.id)
                                item.copy(started = topicHistory != null)
                            }
                            GrammarExerciseType.SPEAKING -> {
                                val phrases = dao.getSpeakingPhrases(item.id)
                                val passedIndex = phrases.indexOfFirst { it.progress == null }
                                val passedPhrases = if (passedIndex == -1) phrases else phrases.subList(0, passedIndex)
                                item.copy(started = passedPhrases.isNotEmpty())
                            }
                            GrammarExerciseType.THEORY -> {
                                val theoryHistory = dao.getTheoryProgress(item.id)
                                item.copy(started = theoryHistory != null)
                            }
                        }
                    }
                program.toTopicModel(practiceList)
            }
            val rangeProgram = dao.getProgramListForLevel(level.id).map { it.id }
            val lastHistory = dao.getLastHistoryInRange(rangeProgram)
            var total = 0
            var completed = 0
            topicData.forEach { total += it.total; completed += it.completed }
            GrammarLevel(
                id = level.id,
                name = level.name,
                lastProgram = lastHistory?.programId,
                data = topicData,
                total = total,
                completed = completed,
            )
        }
        val lastProgram = dao.getLastHistory()?.let { dao.getProgram(it.programId) }
        return GrammarProgramResponse(lastProgram?.cefrLevel ?: 0, levelPrograms)
    }

    suspend fun getProgramById(id: Int): GrammarProgram? {
        return dao.getProgram(id)
    }

    suspend fun getProgramsByLevel(level: Int): List<GrammarProgram> {
        return dao.getProgramsByLevel(level)
    }

    suspend fun getGrammarTheoryById(id: Int): GrammarTheoryResponse {
        val info = dao.getTheory(id) ?: throw RuntimeException("No theory info")

        return GrammarTheoryResponse(
            id = info.id,
            data = info.data ?: "",
            nextPractice = null
        )
    }

    suspend fun getGrammarTheoryByIdAndProgramId(id: Int, programId: Int): GrammarTheoryResponse {
        val info = dao.getTheory(id) ?: throw RuntimeException("No theory info")

        val currentPractice = dao.getProgramPractice(programId, id, GrammarExerciseType.THEORY)
        val nextPractice = currentPractice?.nextPracticeId?.let { nextId ->
            val practiceInfo = dao.getProgramPracticeById(nextId) ?: return@let null
            val program = dao.getProgram(practiceInfo.programId) ?: return@let null
            val level = dao.getCefrLevel(program.cefrLevel).toModel()
            return@let GrammarNextPractice(
                id = practiceInfo.exerciseId,
                type = practiceInfo.exerciseType,
                state = practiceInfo.state,
                started = false,  //practice.started,
                programId = program.id,
                locked = program.locked,
                cefrLevel = level,
            )
        }
        return GrammarTheoryResponse(
            id = info.id,
            data = info.data ?: "",
            nextPractice = nextPractice
        )
    }

    suspend fun getGrammarTopicByIdAndProgramId(id: Int, programId: Int): WordsPracticeDataResponse {
        val info = dao.getTopic(id) ?: throw RuntimeException("No topic info")
        val itemData = dao.getTopicItem(id).map { it.toPracticeModel(dao.getTopicItemData(it.id)?.toPracticeItemData()) }

        val currentPractice = dao.getProgramPractice(programId, id, GrammarExerciseType.TOPIC)
        val nextPractice = currentPractice?.nextPracticeId?.let { nextId ->
            val practiceInfo = dao.getProgramPracticeById(nextId) ?: return@let null
            val program = dao.getProgram(practiceInfo.programId) ?: return@let null
            val level = dao.getCefrLevel(program.cefrLevel).toModel()
            return@let GrammarNextPractice(
                id = practiceInfo.exerciseId,
                type = practiceInfo.exerciseType,
                state = practiceInfo.state,
                started = false,  //practice.started,
                programId = program.id,
                locked = program.locked,
                cefrLevel = level,
            )
        }
        return WordsPracticeDataResponse(
            data = itemData,
            theoryId = info.theoryId,
            nextPractice = nextPractice,
            repeatData = null,
            wordsLearnedTotal = 0,
            wordsInProgressTotal = 0
        )
    }

    suspend fun postGrammarTopicProgress(request: GrammarTopicResultRequest) {
        val previous = dao.getTopicProgress(request.exerciseItem) ?: GrammarTopicProgress(request.exerciseItem, 0, 0)
        val newData = GrammarTopicProgress(previous.exerciseItem, previous.trainTotal + request.trainTotal, previous.mistakeTotal + (request.mistakeTotal ?: 0))
        dao.setTopicProgress(newData)
    }

    suspend fun putGrammarSpeakingCompare(taskId: Int, request: GrammarSpeakingCompareRequest): GrammarSpeakingCompareResponse {
        // TODO: string compare engine
        val content = dao.getSpeakingPhraseContent(taskId) ?: return GrammarSpeakingCompareResponse(
            meaning = false,
            grammar = false
        )
        if (request.userSentence.cleaned == content.englishSentence.cleaned) {
            return GrammarSpeakingCompareResponse(meaning = true, grammar = true)
        } else {
            if (request.userSentence.cleaned.isNotEmpty()) {
                return GrammarSpeakingCompareResponse(meaning = false, grammar = true)
            }
            return GrammarSpeakingCompareResponse(meaning = false, grammar = false)
        }
    }

    suspend fun getGrammarSpeaking(id: Int, programId: Int): GrammarSpeakingResponse {
        val info = dao.getSpeakingInfo(id) ?: throw RuntimeException("No speaking info")

        val phrases = dao.getSpeakingPhrases(id)
        val passedIndex = phrases.indexOfFirst { it.progress == null }
        val passedPhrases = if (passedIndex == -1) phrases else phrases.subList(0, passedIndex)
        val nextPhrase = if (passedIndex == -1) phrases.firstOrNull() else phrases.getOrNull(passedIndex)
        val currentPractice = dao.getProgramPractice(programId, id, GrammarExerciseType.SPEAKING)
        val nextPractice = currentPractice?.nextPracticeId?.let { nextId ->
            val practiceInfo = dao.getProgramPracticeById(nextId) ?: return@let null
            val program = dao.getProgram(practiceInfo.programId) ?: return@let null
            val level = dao.getCefrLevel(program.cefrLevel).toModel()
            return@let GrammarNextPractice(
                id = practiceInfo.exerciseId,
                type = practiceInfo.exerciseType,
                state = practiceInfo.state,
                started = false,  //practice.started,
                programId = program.id,
                locked = program.locked,
                cefrLevel = level,
            )
        }

        return GrammarSpeakingResponse(
            id = info.id,
            title = info.title,
            topic = info.topic,
            cefrLevel = info.cefrLevel,
            theoryId = info.theoryId,
            isUserPhraseMap = phrases.map { it.phraseInfo.isUsersPhrase },
            totalPhrasesCount = phrases.size,
            started = phrases.any { it.progress != null },
            phrases = passedPhrases.map { it.toModel() },
            next = nextPhrase?.toModel(),
            nextPractice = nextPractice
        )
    }

    suspend fun getGrammarSpeaking(id: Int): GrammarSpeakingResponse {
        val info = dao.getSpeakingInfo(id) ?: throw RuntimeException("No speaking info")

        val phrases = dao.getSpeakingPhrases(id)
        val passedIndex = phrases.indexOfFirst { it.progress == null }
        val passedPhrases = if (passedIndex == -1) phrases else phrases.subList(0, passedIndex)
        val nextPhrase = if (passedIndex == -1) phrases.firstOrNull() else phrases.getOrNull(passedIndex)
        return GrammarSpeakingResponse(
            id = info.id,
            title = info.title,
            topic = info.topic,
            cefrLevel = info.cefrLevel,
            theoryId = info.theoryId,
            isUserPhraseMap = phrases.map { it.phraseInfo.isUsersPhrase },
            totalPhrasesCount = phrases.size,
            started = phrases.any { it.progress != null },
            phrases = passedPhrases.map { it.toModel() },
            next = nextPhrase?.toModel(),
            nextPractice = null
        )
    }

    suspend fun postGrammarHistory(request: GrammarHistoryRequest): OkResponse {
        dao.addHistory(request.toEntity())
        return OkResponse(true)
    }

    suspend fun postGrammarTheoryProgress(theoryId: Int): OkResponse {
        dao.saveGrammarTheoryProgress(GrammarTheoryProgress(theoryId))
        return OkResponse(true)
    }

    suspend fun postGrammarSpeakingProgress(taskId: Int, request: GrammarSpeakingProgressRequest): GrammarSpeakingProgressResponse {
        dao.saveSpeakingPhraseProgress(request.toEntity(taskId))

        val phrase = dao.getSpeakingPhrase(taskId) ?: throw InvalidParameterException("phrase id is not available")
        val phrases = dao.getSpeakingPhrases(phrase.phraseInfo.speakingId)

        val passedIndex = phrases.indexOfFirst { it.progress == null }
        val passedPhrases = if (passedIndex == -1) phrases else phrases.subList(0, passedIndex)
        val nextPhrase = if (passedIndex == -1) phrases.firstOrNull() else phrases.getOrNull(passedIndex)

        return GrammarSpeakingProgressResponse(
            nextPhrases = passedPhrases.map { it.toModel() },
            nextAnswer = nextPhrase?.toModel(),
            completed = nextPhrase == null
        )
    }

    /***
     * private methods
     * */


    /***
     * TEMP public methods for save database
     * */
    // onetime method
    suspend fun initGrammarCefrLevel() {
        dao.insert(GrammarCefrLevel(1, "A1"))
        dao.insert(GrammarCefrLevel(2, "A2"))
        dao.insert(GrammarCefrLevel(3, "B1"))
        dao.insert(GrammarCefrLevel(4, "B2"))
        dao.insert(GrammarCefrLevel(5, "C1"))
        dao.insert(GrammarCefrLevel(6, "C2"))
    }

    suspend fun saveTheory(entity: GrammarTheory) = dao.saveTheory(entity)
    suspend fun updateTheory(id: Int, data: String? = null, dataEn: String? = null) = dao.updateTheory(id, data, dataEn)
    suspend fun saveProgram(entity: GrammarProgram) = dao.saveProgram(entity)
    suspend fun saveProgramPractice(entity: GrammarProgramPractice) = dao.saveProgramPractice(entity)
    suspend fun getProgramPractice(programId: Int, exerciseId: Int, exerciseType: GrammarExerciseType) = dao.getProgramPractice(programId, exerciseId, exerciseType)
    suspend fun updateNextProgramPractice(practiceId: Int, nextId: Int) = dao.updateNextProgramPractice(practiceId, nextId)
    suspend fun saveSpeak(entity: GrammarSpeaking) = dao.saveSpeaking(entity)
    suspend fun saveSpeakPhraseInfo(entity: GrammarSpeakingPhraseInfo) = dao.saveSpeakingPhraseInfo(entity)
    suspend fun saveSpeakPhraseContent(entity: GrammarSpeakingPhraseContent) = dao.saveSpeakingPhraseContent(entity)
    suspend fun saveTopic(entity: GrammarTopic) = dao.saveTopic(entity)
    suspend fun saveTopicPracticeItem(entity: GrammarTopicExerciseItem) = dao.saveTopicPracticeItem(entity)
    suspend fun saveTopicPracticeItemData(entity: GrammarTopicExerciseItemData) = dao.saveTopicPracticeItemData(entity)
}