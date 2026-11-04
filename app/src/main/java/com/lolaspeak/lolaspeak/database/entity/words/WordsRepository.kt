package com.lolaspeak.lolaspeak.database.entity.words

import com.google.gson.Gson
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
import com.lolaspeak.lolaspeak.database.entity.words.packs.WordsCompletedPackResponseInfo
import com.lolaspeak.lolaspeak.database.entity.words.packs.WordsInProgressPackResponseInfoInfo
import com.lolaspeak.lolaspeak.database.entity.words.packs.WordsInProgressPackResponseInfo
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
import com.lolaspeak.lolaspeak.networking.model.common.OkResponse
import com.lolaspeak.lolaspeak.networking.model.words.main.WordsCollectionsDataResponse
import com.lolaspeak.lolaspeak.networking.model.words.main.WordsUpdateDataResponse
import com.lolaspeak.lolaspeak.networking.model.words.main.WordsUserPackDataRequest
import com.lolaspeak.lolaspeak.networking.model.words.main.WordsUserPackDataResponse
import com.lolaspeak.lolaspeak.networking.model.words.packs.WordsBuiltInPackItem
import com.lolaspeak.lolaspeak.networking.model.words.packs.WordsBuiltInPackResponse as NetworkWordsBuiltInPackResponse
import com.lolaspeak.lolaspeak.networking.model.words.packs.WordsCompletedPackResponse
import com.lolaspeak.lolaspeak.networking.model.words.packs.WordsProgressPackItem
import com.lolaspeak.lolaspeak.networking.model.words.packs.WordsInProgressPackResponse
import com.lolaspeak.lolaspeak.networking.model.words.packs.WordsPackItemWord as NetworkWordsPackItemWord
import com.lolaspeak.lolaspeak.networking.model.words.packs.WordsUserPackResponse
import com.lolaspeak.lolaspeak.networking.model.words.packs.WordsUserPackItem
import com.lolaspeak.lolaspeak.networking.model.words.practice.WordsPracticeDataResponse
import com.lolaspeak.lolaspeak.networking.model.words.practice.WordsPracticeRequest
import com.lolaspeak.lolaspeak.networking.model.words.wordstolearn.SelectWordsRequest as WordsSelectionRequest
import com.lolaspeak.lolaspeak.networking.model.words.wordstolearn.WordsToLearnDataResponse as NetworkWordsToLearnDataResponse

class WordsRepository(private val db: BackendDatabase) {

    private val dao: WordsDataDao by lazy { db.wordsDataDao() }
    private val gson = Gson()

    suspend fun saveWordsCollectionsDataCache(data: WordsCollectionsDataResponse) {
        saveOfflineResponse(COLLECTIONS_CACHE_KEY, data)
    }

    suspend fun saveUserWordsPackCache(packId: Int, sortBy: String?, data: WordsUserPackResponse) {
        saveOfflineResponse(userPackCacheKey(packId, sortBy), data)
    }

    suspend fun saveFavoriteWordsPackCache(sortBy: String?, data: WordsUserPackResponse) {
        saveOfflineResponse(favoritesPackCacheKey(sortBy), data)
    }

    suspend fun saveWordsToLearnCache(
        userWordFromWidget: Int,
        abTestState: String?,
        data: NetworkWordsToLearnDataResponse
    ) {
        saveOfflineResponse(wordsToLearnCacheKey(userWordFromWidget, abTestState), data)
    }

    suspend fun saveWordsPracticeCache(
        request: WordsPracticeRequest?,
        data: WordsPracticeDataResponse
    ) {
        saveOfflineResponse(wordsPracticeCacheKey(request), data)
    }

    private suspend fun saveOfflineResponse(cacheKey: String, data: Any) {
        dao.saveOfflineResponse(
            WordsOfflineResponseInfo(
                cacheKey = cacheKey,
                payload = gson.toJson(data)
            )
        )
    }

    private suspend inline fun <reified T : Any> getOfflineResponse(cacheKey: String): T {
        val cached = requireNotNull(dao.getOfflineResponse(cacheKey)) {
            "Offline words response '$cacheKey' has not been saved"
        }
        return requireNotNull(gson.fromJson(cached.payload, T::class.java)) {
            "Offline words response '$cacheKey' is invalid"
        }
    }

    private fun userPackCacheKey(packId: Int, sortBy: String?) =
        "words-user-pack:$packId:${sortBy ?: "null"}"

    private fun userPackCachePrefix(packId: Int) = "words-user-pack:$packId:"

    private fun favoritesPackCacheKey(sortBy: String?) =
        "words-favorites-pack:${sortBy ?: "null"}"

    private fun wordsToLearnCacheKey(userWordFromWidget: Int, abTestState: String?) =
        "words-to-learn:$userWordFromWidget:${abTestState ?: "null"}"

    private fun wordsPracticeCacheKey(request: WordsPracticeRequest?) =
        "words-practice:${request?.wordsType?.name ?: "null"}:${request?.packId ?: "null"}:" +
            (request?.words?.sorted()?.joinToString(",") ?: "null")

    private companion object {
        const val COLLECTIONS_CACHE_KEY = "words-collections"
        const val FAVORITES_CACHE_PREFIX = "words-favorites-pack:"
    }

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

    suspend fun deleteWordFromCollection(packId: Int, wordId: Int): OkResponse {
        var removed = dao.deleteWordFromCollection(packId, wordId) > 0
        var removedItem: WordsUserPackItem? = null
        dao.getOfflineResponses(userPackCachePrefix(packId)).forEach { cache ->
            val response = requireNotNull(gson.fromJson(cache.payload, WordsUserPackResponse::class.java)) {
                "Offline words pack $packId is invalid"
            }
            val item = response.data.firstOrNull { it.word.id == wordId }
            val filteredItems = response.data.filterNot { it.word.id == wordId }
            if (filteredItems.size != response.data.size) {
                saveOfflineResponse(cache.cacheKey, response.copy(data = filteredItems))
                removedItem = removedItem ?: item
                removed = true
            }
        }
        removedItem?.let { item ->
            dao.decrementUserPackProgress(
                packId = packId,
                completedCount = if (item.completed) 1 else 0,
                inProgressCount = if (item.completed) 0 else 1
            )
        }
        return OkResponse(ok = removed)
    }

    suspend fun deleteWordFromFavorites(wordId: Int): OkResponse {
        var removed = false
        var removedItem: WordsUserPackItem? = null
        dao.getOfflineResponses(FAVORITES_CACHE_PREFIX).forEach { cache ->
            val response = requireNotNull(gson.fromJson(cache.payload, WordsUserPackResponse::class.java)) {
                "Offline favorite words pack is invalid"
            }
            val item = response.data.firstOrNull { it.word.id == wordId }
            val filteredItems = response.data.filterNot { it.word.id == wordId }
            if (filteredItems.size != response.data.size) {
                saveOfflineResponse(cache.cacheKey, response.copy(data = filteredItems))
                removedItem = removedItem ?: item
                removed = true
            }
        }
        removedItem?.let { item ->
            dao.decrementWordsFavoriteCount()
            dao.decrementFavoritesPackProgress(
                completedCount = if (item.completed) 1 else 0,
                inProgressCount = if (item.completed) 0 else 1
            )
        }
        return OkResponse(ok = removed)
    }

    suspend fun getWordsCollectionsData(): WordsCollectionsDataResponse {
        val cached = dao.getOfflineResponse(COLLECTIONS_CACHE_KEY)
        if (cached != null) {
            return requireNotNull(gson.fromJson(cached.payload, WordsCollectionsDataResponse::class.java)) {
                "Offline words collections response is invalid"
            }
        }

        val wordsData = getWordsData()
        return WordsCollectionsDataResponse(
            categories = wordsData.categories,
            userPacks = wordsData.userPacks
        )
    }

    suspend fun prepareUnspeakable(): OkResponse {
        requireNotNull(dao.getWordsDataResponse()) {
            "Words data has not been saved to the database"
        }
        return OkResponse(ok = true)
    }

    suspend fun createWordsUserPack(
        request: WordsUserPackDataRequest
    ): WordsUserPackDataResponse {
        val savedData = requireNotNull(dao.getWordsDataResponse()) {
            "Words data has not been saved to the database"
        }
        val packId = dao.getNextUserPackId()
        dao.saveWordsUserPackInfoInfo(
            WordsUserPackInfoInfo(
                id = packId,
                packId = savedData.wordsDataResponse.id,
                title = request.title,
                emoji = request.emoji
            )
        )

        val collections = getWordsCollectionsData()
        val userPack = WordsUserPack(
            id = packId,
            title = request.title,
            emoji = request.emoji,
            progress = null
        )
        saveOfflineResponse(COLLECTIONS_CACHE_KEY, collections.copy(userPacks = collections.userPacks + userPack))
        val emptyPackResponse = WordsUserPackResponse(
                data = emptyList(),
                successTrainCount = 0,
                secondsNextPractice = 0L,
                practiceAvailable = false
            )
        listOf(null, "created_at", "-created_at", "word__word", "-word__word").forEach { sortBy ->
            saveOfflineResponse(userPackCacheKey(packId, sortBy), emptyPackResponse)
        }
        return WordsUserPackDataResponse(ok = true, categoryId = packId)
    }

    suspend fun deleteCollection(packId: Int): OkResponse {
        val deleted = dao.deleteWordsUserPackInfo(packId) > 0
        dao.deleteWordsUserPackProgress(packId)
        dao.deleteOfflineResponses(userPackCachePrefix(packId))

        val cachedCollections = dao.getOfflineResponse(COLLECTIONS_CACHE_KEY)
        if (cachedCollections != null) {
            val collections = requireNotNull(
                gson.fromJson(cachedCollections.payload, WordsCollectionsDataResponse::class.java)
            ) {
                "Offline words collections response is invalid"
            }
            saveOfflineResponse(
                COLLECTIONS_CACHE_KEY,
                collections.copy(userPacks = collections.userPacks.filterNot { it.id == packId })
            )
        }
        return OkResponse(ok = deleted)
    }

    suspend fun getWordsUpdateData(): WordsUpdateDataResponse {
        val savedData = requireNotNull(dao.getWordsDataResponse()) {
            "Words data has not been saved to the database"
        }
        val responseInfo = savedData.wordsDataResponse
        return WordsUpdateDataResponse(
            totalCompleted = responseInfo.totalCompleted,
            totalTodayCompleted = responseInfo.totalTodayCompleted,
            totalInProgress = responseInfo.totalInProgress,
            totalTodayInProgress = responseInfo.totalTodayInProgress,
            unspeakableWordsCount = responseInfo.unspeakableWordsCount,
            successTrainCount = responseInfo.successTrainCount,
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
            }
        )
    }

    suspend fun getUserWordsPack(packId: Int, sortBy: String?): WordsUserPackResponse {
        return sortUserPackResponse(
            getOfflineResponse(userPackCacheKey(packId, sortBy)),
            sortBy
        )
    }

    suspend fun getFavoriteWordsPack(sortBy: String?): WordsUserPackResponse {
        val cache = dao.getOfflineResponse(favoritesPackCacheKey(sortBy))
        if (cache != null) {
            val response = requireNotNull(gson.fromJson(cache.payload, WordsUserPackResponse::class.java)) {
                "Offline favorite words pack is invalid"
            }
            return sortUserPackResponse(response, sortBy)
        }

        val favoriteProgress = requireNotNull(dao.getWordsDataResponse()?.favoritesPackProgress) {
            "Words favorites progress has not been saved to the database"
        }
        check(favoriteProgress.total == 0) {
            "Offline favorite words are not available because their response has not been saved"
        }
        return WordsUserPackResponse(
            data = emptyList(),
            successTrainCount = 0,
            secondsNextPractice = 0L,
            practiceAvailable = false
        )
    }

    private fun sortUserPackResponse(
        response: WordsUserPackResponse,
        sortBy: String?
    ): WordsUserPackResponse {
        val sortedData = when (sortBy) {
            "word__word" -> response.data.sortedWith(
                compareBy<com.lolaspeak.lolaspeak.networking.model.words.packs.WordsUserPackItem> {
                    it.word.text.lowercase()
                }.thenBy { it.word.id }
            )
            "-word__word" -> response.data.sortedWith(
                compareByDescending<com.lolaspeak.lolaspeak.networking.model.words.packs.WordsUserPackItem> {
                    it.word.text.lowercase()
                }.thenBy { it.word.id }
            )
            else -> response.data
        }
        return response.copy(data = sortedData)
    }

    suspend fun getWordsToLearn(
        userWordFromWidget: Int,
        abTestState: String?
    ): NetworkWordsToLearnDataResponse {
        val response = getOfflineResponse<NetworkWordsToLearnDataResponse>(
            wordsToLearnCacheKey(userWordFromWidget, abTestState)
        )
        val consumedIds = dao.getConsumedSelectedWordIds().toSet()
        return response.copy(data = response.data.filterNot { it.id in consumedIds })
    }

    suspend fun saveSelectedWords(request: WordsSelectionRequest) {
        request.words.forEach { answer ->
            dao.saveSelectedWord(
                WordsSelectedWordInfo(
                    wordId = answer.word,
                    skipped = answer.skipped,
                    consumed = request.prepareBatch
                )
            )
        }
    }

    suspend fun startWordsPractice(request: WordsPracticeRequest?): WordsPracticeDataResponse {
        return getOfflineResponse(wordsPracticeCacheKey(request))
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

    suspend fun saveWordsCompletedPackResponseInfoInfo(data: WordsCompletedPackResponseInfoInfo): Int {
        return dao.saveWordsCompletedPackResponseInfoInfo(data).toInt()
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

    suspend fun getCompletedWords(sortBy: String?): WordsCompletedPackResponse {
        val savedData = requireNotNull(dao.getWordsCompletedPackResponse()) {
            "Completed words have not been saved to the database"
        }
        val sortedItems = when (sortBy) {
            "word__word" -> savedData.completed.sortedWith(
                compareBy<WordsProgressPackItemInfo> { it.word.lowercase() }.thenBy { it.id }
            )
            "-word__word" -> savedData.completed.sortedWith(
                compareByDescending<WordsProgressPackItemInfo> { it.word.lowercase() }.thenBy { it.id }
            )
            "created_at" -> savedData.completed.sortedBy { it.id }
            "-created_at" -> savedData.completed.sortedByDescending { it.id }
            else -> savedData.completed
        }

        return WordsCompletedPackResponse(
            completed = sortedItems.map { item ->
                WordsProgressPackItem(
                    id = item.id,
                    word = item.word,
                    trainTotal = item.trainTotal,
                    mistakeTotal = item.mistakeTotal,
                    completed = item.completed,
                    translation = item.translation,
                    transcription = item.transcription,
                    voiceOver = item.voiceOver,
                    description = item.description
                )
            },
            successTrainCount = savedData.wordsCompletedPackResponseInfo.successTrainCount,
            secondsNextPractice = savedData.wordsCompletedPackResponseInfo.secondsNextPractice,
            practiceAvailable = savedData.wordsCompletedPackResponseInfo.practiceAvailable
        )
    }

    suspend fun getInProgressWords(sortBy: String?): WordsInProgressPackResponse {
        val savedData = requireNotNull(dao.getWordsInProgressPackResponse()) {
            "In-progress words have not been saved to the database"
        }
        val sortedItems = when (sortBy) {
            "word__word" -> savedData.inProgress.sortedWith(
                compareBy<WordsProgressPackItemInfo> { it.word.lowercase() }.thenBy { it.id }
            )
            "-word__word" -> savedData.inProgress.sortedWith(
                compareByDescending<WordsProgressPackItemInfo> { it.word.lowercase() }.thenBy { it.id }
            )
            "created_at" -> savedData.inProgress.sortedBy { it.id }
            "-created_at" -> savedData.inProgress.sortedByDescending { it.id }
            else -> savedData.inProgress
        }

        return WordsInProgressPackResponse(
            inProgress = sortedItems.map { item ->
                WordsProgressPackItem(
                    id = item.id,
                    word = item.word,
                    trainTotal = item.trainTotal,
                    mistakeTotal = item.mistakeTotal,
                    completed = item.completed,
                    translation = item.translation,
                    transcription = item.transcription,
                    voiceOver = item.voiceOver,
                    description = item.description
                )
            },
            successTrainCount = savedData.wordsInProgressPackResponseInfo.successTrainCount,
            secondsNextPractice = savedData.wordsInProgressPackResponseInfo.secondsNextPractice,
            practiceAvailable = savedData.wordsInProgressPackResponseInfo.practiceAvailable
        )
    }
}