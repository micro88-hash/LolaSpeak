package com.lolaspeak.lolaspeak.database.entity.words

import com.lolaspeak.lolaspeak.database.BackendDatabase
import com.lolaspeak.lolaspeak.database.dao.WordsDataDao
import com.lolaspeak.lolaspeak.database.entity.words.main.WordsAchievementInfo
import com.lolaspeak.lolaspeak.database.entity.words.main.WordsBuildInPackProgressInfo
import com.lolaspeak.lolaspeak.database.entity.words.main.WordsBuildInPackInfoInfo
import com.lolaspeak.lolaspeak.database.entity.words.main.WordsCategoryInfo
import com.lolaspeak.lolaspeak.database.entity.words.main.WordsDataResponseInfo
import com.lolaspeak.lolaspeak.database.entity.words.main.WordsFavoritesPackProgressInfo
import com.lolaspeak.lolaspeak.database.entity.words.main.WordsOffsetInfo
import com.lolaspeak.lolaspeak.database.entity.words.main.WordsUserPackProgressInfo
import com.lolaspeak.lolaspeak.database.entity.words.main.WordsUserPackInfoInfo
import com.lolaspeak.lolaspeak.database.entity.words.packs.SentenceItemData
import com.lolaspeak.lolaspeak.database.entity.words.packs.WordItemData
import com.lolaspeak.lolaspeak.database.entity.words.packs.WordsBuiltInPackItemInfo
import com.lolaspeak.lolaspeak.database.entity.words.packs.WordsBuiltInPackItemWithWord
import com.lolaspeak.lolaspeak.database.entity.words.packs.WordsBuiltInPackResponse
import com.lolaspeak.lolaspeak.database.entity.words.packs.WordsBuiltInPackResponseInfo
import com.lolaspeak.lolaspeak.database.entity.words.packs.WordsCompletedPackResponseInfoInfo
import com.lolaspeak.lolaspeak.database.entity.words.packs.WordsInProgressPackResponseInfoInfo
import com.lolaspeak.lolaspeak.database.entity.words.packs.WordsPackItemMap
import com.lolaspeak.lolaspeak.database.entity.words.packs.WordsProgressPackItemInfo
import com.lolaspeak.lolaspeak.database.entity.words.practice.WordsPracticeDataResponseInfoInfo
import com.lolaspeak.lolaspeak.networking.model.words.main.WordsAchievement
import com.lolaspeak.lolaspeak.networking.model.words.main.WordsBuildInPack
import com.lolaspeak.lolaspeak.networking.model.words.main.WordsCategory
import com.lolaspeak.lolaspeak.networking.model.words.main.WordsDataResponse
import com.lolaspeak.lolaspeak.networking.model.words.main.WordsFavoritesPack
import com.lolaspeak.lolaspeak.networking.model.words.main.WordsOffset
import com.lolaspeak.lolaspeak.networking.model.words.main.WordsPackProgress
import com.lolaspeak.lolaspeak.networking.model.words.main.WordsUserPack
import com.lolaspeak.lolaspeak.networking.model.words.wordstolearn.DailyWordsWidgetDataResponse
import com.lolaspeak.lolaspeak.networking.model.words.packs.WordsBuiltInPackItem
import com.lolaspeak.lolaspeak.networking.model.words.packs.WordsBuiltInPackResponse as NetworkWordsBuiltInPackResponse
import com.lolaspeak.lolaspeak.networking.model.words.packs.WordsPackItemWord as NetworkWordsPackItemWord

class WordsRepository(private val db: BackendDatabase) {

    private val dao: WordsDataDao by lazy { db.wordsDataDao() }

    suspend fun saveWordsDataResponseInfo(data: WordsDataResponseInfo) {
        dao.saveWordsDataResponseInfo(data)
    }

    suspend fun saveWordsOffsetInfo(data: WordsOffsetInfo) {
        dao.saveWordsOffsetInfo(data)
    }

    suspend fun saveWordsCategoryInfo(data: WordsCategoryInfo) {
        dao.saveWordsCategoryInfo(data)
    }

    suspend fun saveWordsBuildInPackInfoInfo(data: WordsBuildInPackInfoInfo) {
        dao.saveWordsBuildInPackInfoInfo(data)
    }

    suspend fun saveWordsPackProgressInfo(data: WordsUserPackProgressInfo) {
        dao.saveWordsPackProgressInfo(data)
    }

    suspend fun saveWordsBuildInPackProgressInfo(data: WordsBuildInPackProgressInfo) {
        dao.saveWordsBuildInPackProgressInfo(data)
    }

    suspend fun saveWordsFavoritesPackProgressInfo(data: WordsFavoritesPackProgressInfo) {
        dao.saveWordsFavoritesPackProgressInfo(data)
    }

    suspend fun saveWordsBuiltInPackResponse(data: WordsBuiltInPackResponseInfo) {
        dao.saveWordsBuiltInPackResponseInfo(data)
    }

    suspend fun saveWordsBuiltInPackItemInfo(data: WordsBuiltInPackItemInfo) {
        dao.saveWordsBuiltInPackItemInfo(data)
    }

    suspend fun saveWordsPackItemMap(data: WordsPackItemMap) {
        dao.saveWordsPackItemMap(data)
    }

    suspend fun saveWordsInProgressPackResponseInfoInfo(data: WordsInProgressPackResponseInfoInfo) {
        dao.saveWordsInProgressPackResponseInfoInfo(data)
    }

    suspend fun saveWordsProgressPackItemInfo(data: WordsProgressPackItemInfo) {
        dao.saveWordsProgressPackItemInfo(data)
    }

    suspend fun saveWordsPracticeDataResponseInfoInfo(data: WordsPracticeDataResponseInfoInfo) {
        dao.saveWordsPracticeDataResponseInfoInfo(data)
    }

    suspend fun saveWordItemData(data: WordItemData) {
        dao.saveWordItemData(data)
    }

    suspend fun saveSentenceItemData(data: SentenceItemData) {
        dao.saveSentenceItemData(data)
    }

    suspend fun saveWordsCompletedPackResponseInfoInfo(data: WordsCompletedPackResponseInfoInfo) {
        dao.saveWordsCompletedPackResponseInfoInfo(data)
    }

    suspend fun saveWordsAchievementInfo(data: WordsAchievementInfo) {
        dao.saveWordsAchievementInfo(data)
    }

    suspend fun saveWordsUserPackInfoInfo(data: WordsUserPackInfoInfo) {
        dao.saveWordsUserPackInfoInfo(data)
    }

    suspend fun getWordsDataPackId(): Int {
        return dao.getWordsDataPackId()
    }

    suspend fun getSmallestSentenceIds(offset: Int): List<Int> = dao.getSmallestSentenceIds(offset)

    suspend fun getWordIds(offset: Int): List<Int> = dao.getWordIds(offset)

    suspend fun getWordsInProgressPackResponseInfoId(): Int {
        return dao.getWordsInProgressPackResponseInfoId()
    }

    suspend fun getWordsCompletedPackResponseInfoId(): Int {
        return dao.getWordsCompletedPackResponseInfoId()
    }

    suspend fun getDailyWordsWidgetData() {

    }

    suspend fun getWordsData(): WordsDataResponse {
        val savedData = requireNotNull(dao.getWordsDataResponse()) {
            "Words data has not been saved to the database"
        }
        val responseInfo = savedData.wordsDataResponse
        val favoritesProgress = requireNotNull(savedData.favoritesPackProgress) {
            "Words favorites progress has not been saved to the database"
        }

        return WordsDataResponse(
            totalCompleted = responseInfo.totalCompleted,
            totalTodayCompleted = responseInfo.totalTodayCompleted,
            totalInProgress = responseInfo.totalInProgress,
            totalTodayInProgress = responseInfo.totalTodayInProgress,
            unspeakableWordsCount = responseInfo.unspeakableWordsCount,
            successTrainCount = responseInfo.successTrainCount,
            secondsNextPractice = responseInfo.secondsNextPractice,
            practiceAvailable = responseInfo.practiceAvailable,
            wordsFavCount = responseInfo.wordsFavCount,
            offsets = savedData.offsets.map { offset ->
                WordsOffset(
                    id = offset.id,
                    title = offset.title,
                    lowerOffset = offset.lowerOffset,
                    upperOffset = offset.upperOffset,
                    englishLevel = offset.englishLevel,
                    isCurrent = offset.isCurrent,
                    words = offset.words,
                    wordsCount = offset.wordsCount,
                    learned = offset.learned,
                    isCompleted = offset.isCompleted
                )
            },
            categories = savedData.categories.map { category ->
                WordsCategory(
                    id = category.wordsCategory.id,
                    title = category.wordsCategory.title,
                    position = category.wordsCategory.position,
                    translation = category.wordsCategory.translation,
                    availableForFree = category.wordsCategory.availableForFree,
                    packs = category.packs.map { pack ->
                        val progress = requireNotNull(pack.progress) {
                            "Words pack ${pack.wordsBuildInPackInfo.id} progress has not been saved"
                        }
                        WordsBuildInPack(
                            id = pack.wordsBuildInPackInfo.id,
                            title = pack.wordsBuildInPackInfo.title,
                            cover = pack.wordsBuildInPackInfo.cover,
                            position = pack.wordsBuildInPackInfo.position,
                            translation = pack.wordsBuildInPackInfo.translation,
                            wordsCount = pack.wordsBuildInPackInfo.wordsCount,
                            progress = WordsPackProgress(
                                total = progress.total,
                                completed = progress.completed,
                                inProgress = progress.inProgress
                            ),
                            availableForFree = pack.wordsBuildInPackInfo.availableForFree,
                            englishLevel = pack.wordsBuildInPackInfo.englishLevel
                        )
                    }
                )
            },
            achievements = savedData.achievements.map { achievement ->
                WordsAchievement(
                    id = achievement.id,
                    image = achievement.image,
                    shareImage = achievement.shareImage,
                    bigImage = achievement.bigImage,
                    state = achievement.state,
                    totalAmount = achievement.totalAmount,
                    inProgressAmount = achievement.inProgressAmount,
                    completedAmount = achievement.completedAmount
                )
            },
            userPacks = savedData.userPacks.map { userPack ->
                WordsUserPack(
                    id = userPack.wordsUserPackInfo.id,
                    title = userPack.wordsUserPackInfo.title,
                    emoji = userPack.wordsUserPackInfo.emoji,
                    progress = userPack.progress?.let { progress ->
                        WordsPackProgress(
                            total = progress.total,
                            completed = progress.completed,
                            inProgress = progress.inProgress
                        )
                    }
                )
            },
            favoritesPack = WordsFavoritesPack(
                progress = WordsPackProgress(
                    total = favoritesProgress.total,
                    completed = favoritesProgress.completed,
                    inProgress = favoritesProgress.inProgress
                )
            ),
            isVocabularyTestCompleted = responseInfo.isVocabularyTestCompleted
        )
    }

    suspend fun getBuiltInWordsPack(
        packId: Int,
        sortBy: String?
    ): NetworkWordsBuiltInPackResponse {
        val responseInfo = requireNotNull(dao.getWordsBuiltInPackResponseInfo(packId)) {
            "Built-in words pack $packId has not been saved to the database"
        }
        val packItems = dao.getWordsBuiltInPackItems(packId)
        val sortedItems = when (sortBy) {
            "word__word" -> packItems.sortedWith(
                compareBy<WordsBuiltInPackItemWithWord> {
                    requireNotNull(it.word) { "Word ${it.item.wordId} for pack $packId is missing" }
                        .word.orEmpty().lowercase()
                }.thenBy { it.item.position }.thenBy { it.item.id }
            )
            "-word__word" -> packItems.sortedWith(
                compareByDescending<WordsBuiltInPackItemWithWord> {
                    requireNotNull(it.word) { "Word ${it.item.wordId} for pack $packId is missing" }
                        .word.orEmpty().lowercase()
                }.thenBy { it.item.position }.thenBy { it.item.id }
            )
            else -> packItems
        }

        return NetworkWordsBuiltInPackResponse(
            data = sortedItems.map { packItem ->
                val word = requireNotNull(packItem.word) {
                    "Word ${packItem.item.wordId} for pack $packId is missing"
                }
                WordsBuiltInPackItem(
                    id = packItem.item.id,
                    word = NetworkWordsPackItemWord(
                        id = word.id,
                        transcription = word.transcription.orEmpty(),
                        translation = word.translation.orEmpty(),
                        text = word.word,
                        voiceOver = word.audio,
                        cefrLevel = word.cefrLevel,
                        description = word.description
                    ),
                    position = packItem.item.position,
                    pack = packItem.item.packId,
                    mistakeTotal = packItem.item.mistakeTotal,
                    trainTotal = packItem.item.trainTotal,
                    completed = packItem.item.completed
                )
            },
            successTrainCount = responseInfo.successTrainCount,
            secondsNextPractice = responseInfo.secondsNextPractice,
            practiceAvailable = responseInfo.practiceAvailable
        )
    }
}