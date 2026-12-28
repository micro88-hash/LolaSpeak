package com.lolaspeak.lolaspeak.database.entity.words

import com.lolaspeak.lolaspeak.utils.DbLog
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken
import com.lolaspeak.lolaspeak.database.BackendDatabase
import com.lolaspeak.lolaspeak.database.dao.WordWithProgressRow
import com.lolaspeak.lolaspeak.database.dao.WordsDataDao
import com.lolaspeak.lolaspeak.database.entity.words.main.WordsAchievementInfo
import com.lolaspeak.lolaspeak.database.entity.words.main.WordsBuildInPackInfoInfo
import com.lolaspeak.lolaspeak.database.entity.words.main.WordsBuildInPackProgressInfo
import com.lolaspeak.lolaspeak.database.entity.words.main.WordsCategoryInfo
import com.lolaspeak.lolaspeak.database.entity.words.main.WordsDataResponseInfo
import com.lolaspeak.lolaspeak.database.entity.words.main.WordsFavoritesPackProgressInfo
import com.lolaspeak.lolaspeak.database.entity.words.main.WordsOffsetInfo
import com.lolaspeak.lolaspeak.database.entity.words.main.WordsUserPackInfoInfo
import com.lolaspeak.lolaspeak.database.entity.words.main.WordsUserPackProgressInfo
import com.lolaspeak.lolaspeak.database.entity.words.packs.SentenceItemData
import com.lolaspeak.lolaspeak.database.entity.words.packs.WordItemData
import com.lolaspeak.lolaspeak.database.entity.words.packs.WordsBuiltInPackItemInfo
import com.lolaspeak.lolaspeak.database.entity.words.packs.WordsBuiltInPackResponseInfo
import com.lolaspeak.lolaspeak.database.entity.words.packs.WordsCompletedPackResponseInfoInfo
import com.lolaspeak.lolaspeak.database.entity.words.packs.WordsInProgressPackResponseInfoInfo
import com.lolaspeak.lolaspeak.database.entity.words.packs.WordsPackItemMap
import com.lolaspeak.lolaspeak.database.entity.words.packs.WordsProgressPackItemInfo
import com.lolaspeak.lolaspeak.database.entity.words.practice.WordsPracticeDataResponseInfoInfo
import com.lolaspeak.lolaspeak.extensions.noPunctuation
import com.lolaspeak.lolaspeak.modules.words.model.WordsCollectionKind
import com.lolaspeak.lolaspeak.networking.model.common.OkResponse
import com.lolaspeak.lolaspeak.networking.model.words.main.WordsBuildInPack
import com.lolaspeak.lolaspeak.networking.model.words.main.WordsCategory
import com.lolaspeak.lolaspeak.networking.model.words.main.WordsCollectionsDataResponse
import com.lolaspeak.lolaspeak.networking.model.words.main.WordsDataResponse
import com.lolaspeak.lolaspeak.networking.model.words.main.WordsFavoritesPack
import com.lolaspeak.lolaspeak.networking.model.words.main.WordsOffset
import com.lolaspeak.lolaspeak.networking.model.words.main.WordsPackProgress
import com.lolaspeak.lolaspeak.networking.model.words.main.WordsUpdateDataResponse
import com.lolaspeak.lolaspeak.networking.model.words.main.WordsUserPack
import com.lolaspeak.lolaspeak.networking.model.words.main.WordsUserPackDataRequest
import com.lolaspeak.lolaspeak.networking.model.words.main.WordsUserPackDataResponse
import com.lolaspeak.lolaspeak.networking.model.words.packs.WordsBuiltInPackItem
import com.lolaspeak.lolaspeak.networking.model.words.packs.WordsCompletedPackResponse
import com.lolaspeak.lolaspeak.networking.model.words.packs.WordsInProgressPackResponse
import com.lolaspeak.lolaspeak.networking.model.words.packs.WordsPackItemWord
import com.lolaspeak.lolaspeak.networking.model.words.packs.WordsProgressPackItem
import com.lolaspeak.lolaspeak.networking.model.words.packs.WordsUserPackItem
import com.lolaspeak.lolaspeak.networking.model.words.packs.WordsUserPackResponse
import com.lolaspeak.lolaspeak.networking.model.words.practice.WordsPracticeDataResponse
import com.lolaspeak.lolaspeak.networking.model.words.practice.WordsPracticeItem
import com.lolaspeak.lolaspeak.networking.model.words.practice.WordsPracticeItemData
import com.lolaspeak.lolaspeak.networking.model.words.practice.WordsPracticeItemOption
import com.lolaspeak.lolaspeak.networking.model.words.practice.WordsPracticeRequest
import com.lolaspeak.lolaspeak.networking.model.words.practice.WordsPracticeResultRequest
import com.lolaspeak.lolaspeak.networking.model.words.practice.WordsPracticeStatisticsRequest
import com.lolaspeak.lolaspeak.networking.model.words.practice.WordsPracticeStatisticsResponse
import com.lolaspeak.lolaspeak.networking.model.words.wordstolearn.DailyWordsWidgetDataResponse
import com.lolaspeak.lolaspeak.networking.model.words.wordstolearn.SelectWordsRequest
import com.lolaspeak.lolaspeak.networking.model.words.wordstolearn.WordsToLearnDataResponse
import com.lolaspeak.lolaspeak.networking.model.words.wordstolearn.WordsToLearnItem
import java.util.Calendar
import java.util.Locale
import com.lolaspeak.lolaspeak.networking.model.favorites.SentenceToWordsResponse
import com.lolaspeak.lolaspeak.networking.model.favorites.SentenceToWordsResponseItem
import kotlin.math.roundToInt
import com.lolaspeak.lolaspeak.networking.model.words.packs.WordsBuiltInPackResponse as NetworkWordsBuiltInPackResponse

/**
 * Local words engine used when BackendService.USE_WORDS_DB is on.
 *
 * Content comes from word_item_data, sentence_item_data and the built-in packs; the user's
 * learning state lives in word_progress_info, words_favorite_info, words_selected_word_info,
 * words_user_pack_info_info / words_pack_item_map and a few key/value settings stored in
 * words_offline_response_info.
 */
class WordsRepository(private val db: BackendDatabase) {

    private val dao: WordsDataDao by lazy { db.wordsDataDao() }
    private val streaks by lazy { com.lolaspeak.lolaspeak.database.entity.streak.StreakRepository(db) }
    private val gson = Gson()

    private fun log(message: String) = DbLog.d(DbLog.TAG_WORDS, "  · $message")

    companion object {
        /** Correct answers needed before a word counts as learned (same value the API used). */
        const val SUCCESS_TRAIN_COUNT = 8
        const val DEFAULT_DAILY_WORDS_COUNT = 5
        const val WORDS_TO_LEARN_BATCH = 10
        private const val REVIEW_WORDS_COUNT = 2
        private const val MAX_PUZZLE_WORDS = 12

        private const val KEY_DAILY_WORDS_COUNT = "setting:words-daily-count"
        private fun journeyWordsKey(itemId: Int) = "journey-words:$itemId"
    }

    /*****
     * Main screen
     *****/

    suspend fun getWordsData(): WordsDataResponse {
        val totals = getTotals()
        val favoriteIds = dao.getFavoriteWordIds()
        return WordsDataResponse(
            totalCompleted = totals.completed,
            totalTodayCompleted = totals.todayCompleted,
            totalInProgress = totals.inProgress,
            totalTodayInProgress = totals.todayInProgress,
            unspeakableWordsCount = getDailyWordsCount(),
            successTrainCount = SUCCESS_TRAIN_COUNT,
            secondsNextPractice = 0L,
            practiceAvailable = totals.inProgress > 0,
            wordsFavCount = favoriteIds.size,
            offsets = getOffsets(),
            categories = getCategories(),
            achievements = emptyList(),
            userPacks = getUserPacks(),
            favoritesPack = WordsFavoritesPack(progress = progressOf(favoriteIds)),
            isVocabularyTestCompleted = true,
        )
    }

    suspend fun getWordsUpdateData(): WordsUpdateDataResponse {
        val totals = getTotals()
        return WordsUpdateDataResponse(
            totalCompleted = totals.completed,
            totalTodayCompleted = totals.todayCompleted,
            totalInProgress = totals.inProgress,
            totalTodayInProgress = totals.todayInProgress,
            unspeakableWordsCount = getDailyWordsCount(),
            successTrainCount = SUCCESS_TRAIN_COUNT,
            offsets = getOffsets(),
        )
    }

    suspend fun getWordsCollectionsData(): WordsCollectionsDataResponse =
        WordsCollectionsDataResponse(categories = getCategories(), userPacks = getUserPacks())

    suspend fun prepareUnspeakable(): OkResponse = OkResponse(ok = true)

    suspend fun saveDailyWordsCount(count: Int) {
        putSetting(KEY_DAILY_WORDS_COUNT, count.coerceAtLeast(1))
    }

    suspend fun getDailyWordsCount(): Int =
        getSetting(KEY_DAILY_WORDS_COUNT, Int::class.java) ?: DEFAULT_DAILY_WORDS_COUNT

    private data class Totals(val completed: Int, val inProgress: Int, val todayCompleted: Int, val todayInProgress: Int)

    private suspend fun getTotals(): Totals {
        val since = startOfToday()
        return Totals(
            completed = dao.countCompletedWords(),
            inProgress = dao.countInProgressWords(),
            todayCompleted = dao.countCompletedWordsSince(since),
            todayInProgress = dao.countInProgressWordsSince(since),
        )
    }

    private suspend fun getOffsets(): List<WordsOffset> {
        val offsets = dao.getOffsets()
        val currentIndex = offsets.indexOfFirst { !it.isCompleted }.takeIf { it >= 0 } ?: 0
        return offsets.mapIndexed { index, offset ->
            WordsOffset(
                id = offset.id,
                title = offset.title,
                lowerOffset = offset.lowerOffset,
                upperOffset = offset.upperOffset,
                englishLevel = offset.englishLevel,
                isCurrent = index == currentIndex,
                words = offset.words.filter { it.isNotBlank() },
                wordsCount = offset.wordsCount,
                learned = offset.learned,
                isCompleted = offset.isCompleted,
            )
        }
    }

    private suspend fun getCategories(): List<WordsCategory> {
        val progressByPack = dao.getBuiltInPackProgress().associateBy { it.packId }
        val packsByCategory = dao.getBuiltInPacks().groupBy { it.wordsCategoryInfoId }
        return dao.getCategories().map { category ->
            WordsCategory(
                id = category.id,
                title = category.title,
                position = category.position,
                translation = category.translation,
                availableForFree = category.availableForFree,
                packs = packsByCategory[category.id].orEmpty().map { pack ->
                    val progress = progressByPack[pack.id]
                    WordsBuildInPack(
                        id = pack.id,
                        title = pack.title,
                        cover = pack.cover,
                        position = pack.position,
                        translation = pack.translation,
                        wordsCount = pack.wordsCount,
                        progress = WordsPackProgress(
                            total = progress?.total ?: pack.wordsCount,
                            completed = progress?.completed ?: 0,
                            inProgress = progress?.inProgress ?: 0,
                        ),
                        availableForFree = pack.availableForFree,
                        englishLevel = pack.englishLevel,
                    )
                },
            )
        }
    }

    private suspend fun getUserPacks(): List<WordsUserPack> = dao.getUserPacks().map { pack ->
        WordsUserPack(
            id = pack.id,
            title = pack.title,
            emoji = pack.emoji,
            progress = progressOf(dao.getUserPackWordIds(pack.id)),
        )
    }

    private suspend fun progressOf(wordIds: List<Int>): WordsPackProgress {
        if (wordIds.isEmpty()) return WordsPackProgress(total = 0, completed = 0, inProgress = 0)
        val progress = dao.getWordProgressList(wordIds.distinct())
        return WordsPackProgress(
            total = wordIds.distinct().size,
            completed = progress.count { it.completed },
            inProgress = progress.count { !it.completed },
        )
    }

    /*****
     * Word lists
     *****/

    suspend fun getBuiltInWordsPack(packId: Int, sortBy: String?): NetworkWordsBuiltInPackResponse {
        val items = dao.getBuiltInPackItemInfos(packId)
        val rows = dao.getWordsWithProgress(items.map { it.wordId }).associateBy { it.id }
        val data = items.mapNotNull { item ->
            val row = rows[item.wordId] ?: return@mapNotNull null
            WordsBuiltInPackItem(
                id = item.id,
                word = row.toPackItemWord(),
                position = item.position,
                pack = packId,
                mistakeTotal = row.mistakeTotal,
                trainTotal = row.trainTotal,
                completed = row.completed,
            )
        }
        val sorted = when (sortBy) {
            "word__word" -> data.sortedWith(compareBy({ it.word.text.lowercase(Locale.ROOT) }, { it.id }))
            "-word__word" -> data.sortedWith(compareByDescending<WordsBuiltInPackItem> { it.word.text.lowercase(Locale.ROOT) }.thenBy { it.id })
            else -> data
        }
        return NetworkWordsBuiltInPackResponse(
            data = sorted,
            successTrainCount = SUCCESS_TRAIN_COUNT,
            secondsNextPractice = 0L,
            practiceAvailable = sorted.any { !it.completed },
        )
    }

    suspend fun getCompletedWords(sortBy: String?): WordsCompletedPackResponse {
        val items = sortProgressItems(dao.getWordsWithProgress(completed = true), sortBy)
        return WordsCompletedPackResponse(
            completed = items.map { it.toProgressItem() },
            successTrainCount = SUCCESS_TRAIN_COUNT,
            secondsNextPractice = 0L,
            practiceAvailable = items.isNotEmpty(),
        )
    }

    suspend fun getInProgressWords(sortBy: String?): WordsInProgressPackResponse {
        val items = sortProgressItems(dao.getWordsWithProgress(completed = false), sortBy)
        return WordsInProgressPackResponse(
            inProgress = items.map { it.toProgressItem() },
            successTrainCount = SUCCESS_TRAIN_COUNT,
            secondsNextPractice = 0L,
            practiceAvailable = items.isNotEmpty(),
        )
    }

    suspend fun getUserWordsPack(packId: Int, sortBy: String?): WordsUserPackResponse =
        userPackResponse(dao.getUserPackWordIds(packId), sortBy)

    suspend fun getFavoriteWordsPack(sortBy: String?): WordsUserPackResponse =
        userPackResponse(dao.getFavoriteWordIds(), sortBy)

    private suspend fun userPackResponse(wordIds: List<Int>, sortBy: String?): WordsUserPackResponse {
        // wordIds come newest first, which is the "-created_at" order
        val rows = dao.getWordsWithProgress(wordIds.distinct()).associateBy { it.id }
        val ordered = wordIds.distinct().mapNotNull { rows[it] }
        val sorted = when (sortBy) {
            "word__word" -> ordered.sortedWith(compareBy({ it.word.lowercase(Locale.ROOT) }, { it.id }))
            "-word__word" -> ordered.sortedWith(compareByDescending<WordWithProgressRow> { it.word.lowercase(Locale.ROOT) }.thenBy { it.id })
            "created_at" -> ordered.reversed()
            else -> ordered
        }
        return WordsUserPackResponse(
            data = sorted.map { row ->
                WordsUserPackItem(
                    word = row.toPackItemWord(),
                    mistakeTotal = row.mistakeTotal,
                    trainTotal = row.trainTotal,
                    completed = row.completed,
                    isAvailableForPractice = true,
                )
            },
            successTrainCount = SUCCESS_TRAIN_COUNT,
            secondsNextPractice = 0L,
            practiceAvailable = sorted.isNotEmpty(),
        )
    }

    private fun sortProgressItems(items: List<WordWithProgressRow>, sortBy: String?) = when (sortBy) {
        "word__word" -> items.sortedWith(compareBy({ it.word.lowercase(Locale.ROOT) }, { it.id }))
        "-word__word" -> items.sortedWith(compareByDescending<WordWithProgressRow> { it.word.lowercase(Locale.ROOT) }.thenBy { it.id })
        "created_at" -> items.sortedWith(compareBy({ it.updatedAt }, { it.id }))
        else -> items // newest first
    }

    /*****
     * Collections & favorites
     *****/

    suspend fun createWordsUserPack(request: WordsUserPackDataRequest): WordsUserPackDataResponse {
        val packId = dao.getNextLocalUserPackId()
        dao.saveWordsUserPackInfoInfo(
            WordsUserPackInfoInfo(id = packId, packId = 0, title = request.title, emoji = request.emoji)
        )
        return WordsUserPackDataResponse(ok = true, categoryId = packId)
    }

    suspend fun updateWordsUserPack(packId: Int, request: WordsUserPackDataRequest?): WordsUserPackDataResponse {
        val updated = request != null && dao.updateUserPack(packId, request.title, request.emoji) > 0
        return WordsUserPackDataResponse(ok = updated, categoryId = packId)
    }

    suspend fun deleteCollection(packId: Int): OkResponse {
        val deleted = dao.deleteWordsUserPackInfo(packId) > 0
        dao.deleteUserPackWords(packId)
        dao.deleteWordsUserPackProgress(packId)
        return OkResponse(ok = deleted)
    }

    suspend fun addWordToCollection(packId: Int, wordId: Int): OkResponse {
        if (dao.getUserPack(packId) == null || dao.getWord(wordId) == null) return OkResponse(ok = false)
        if (dao.countUserPackWord(packId, wordId) == 0) {
            dao.saveWordsPackItemMap(WordsPackItemMap(wordId = wordId, packId = packId))
        }
        return OkResponse(ok = true)
    }

    suspend fun deleteWordFromCollection(packId: Int, wordId: Int): OkResponse =
        OkResponse(ok = dao.deleteWordFromCollection(packId, wordId) > 0)

    suspend fun addWordToFavorites(wordId: Int): OkResponse {
        if (dao.getWord(wordId) == null) return OkResponse(ok = false)
        dao.saveFavorite(WordsFavoriteInfo(wordId = wordId, createdAt = System.currentTimeMillis()))
        return OkResponse(ok = true)
    }

    suspend fun deleteWordFromFavorites(wordId: Int): OkResponse =
        OkResponse(ok = dao.deleteFavorite(wordId) > 0)

    /*****
     * Words to learn
     *****/

    suspend fun getWordsToLearn(userWordFromWidget: Int, abTestState: String?): WordsToLearnDataResponse =
        WordsToLearnDataResponse(
            data = dao.getWordsToLearnCandidates(emptyList(), WORDS_TO_LEARN_BATCH).map { it.toLearnItem() },
            unspeakableWordsCount = getDailyWordsCount(),
        )

    /**
     * Home-screen widget word: the next word the user hasn't started, skipped or selected yet
     * (same order as the words-to-learn list). Skipping in the widget stores the word in
     * words_selected_word_info, so the next call returns the following word. When every word
     * is used up, it falls back to a word that is still in progress.
     * Streak fields come from StreakRepository.
     */
    /**
     * GET /api/v1/widgets/words: one word of the user's current vocabulary level.
     *
     * The current level is the words_offset_info range that contains the number of learned words
     * (Beginner 0-100, Elementary 100-500, ...). The word is picked from that level's words the
     * user has not learned yet; it is fixed for the day (changes at local midnight).
     * If the level has no word left, the next levels are tried, then the general "words to learn" order.
     */
    suspend fun getDailyWordsWidgetData(): DailyWordsWidgetDataResponse {
        val learned = dao.countCompletedWords()
        val offsets = dao.getOffsets()
        val currentIndex = offsets.indexOfFirst { learned < (it.upperOffset ?: Int.MAX_VALUE) }
            .takeIf { it >= 0 } ?: offsets.lastIndex
        val dayNumber = java.util.concurrent.TimeUnit.MILLISECONDS.toDays(
            System.currentTimeMillis() + java.util.TimeZone.getDefault().getOffset(System.currentTimeMillis())
        ).toInt()

        var source = ""
        var word: WordItemData? = null
        for (index in currentIndex.coerceAtLeast(0) until offsets.size) {
            val levelWords = dao.getUnlearnedWordsByText(offsets[index].words.filter { it.isNotBlank() })
            if (levelWords.isNotEmpty()) {
                word = levelWords[dayNumber % levelWords.size]
                source = "level '${offsets[index].title}'" + if (index != currentIndex) " (next level)" else ""
                break
            }
        }
        if (word == null) {
            word = dao.getWordsToLearnCandidates(emptyList(), 1).firstOrNull()
                ?: dao.getInProgressWordIdsForPractice(1).firstOrNull()?.let { dao.getWord(it) }
                ?: throw IllegalStateException("No word available for the daily words widget")
            source = "words-to-learn fallback"
        }
        log("widget word: id=${word.id} '${word.word}' learned=$learned " +
            "currentLevel='${offsets.getOrNull(currentIndex)?.title}' source=$source")
        return DailyWordsWidgetDataResponse(
            word = word.toLearnItem(),
            streaksCount = streaks.currentStreak(),
            todayStreakActivated = streaks.isTodayActivated(),
        )
    }

    suspend fun saveSelectedWords(request: SelectWordsRequest) {
        log("selected words: prepareBatch=${request.prepareBatch} " +
            request.words.joinToString { "${it.word}${if (it.skipped) "(skipped)" else ""}" })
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

    /*****
     * Practice
     *****/

    suspend fun startWordsPractice(request: WordsPracticeRequest?): WordsPracticeDataResponse {
        val daily = getDailyWordsCount()
        val explicitWords = request?.words.orEmpty()
        val mainIds: List<Int>
        var reviewIds: List<Int> = emptyList()
        when {
            explicitWords.isNotEmpty() -> mainIds = explicitWords
            request?.wordsType == WordsCollectionKind.PACKS && request.packId != null -> {
                val packWords = dao.getBuiltInPackWordIds(request.packId)
                val progress = dao.getWordProgressList(packWords).associateBy { it.wordId }
                mainIds = packWords.filter { progress[it]?.completed != true }.take(daily)
                    .ifEmpty { packWords.take(daily) }
            }
            request?.wordsType == WordsCollectionKind.USER_PACKS && request.packId != null ->
                mainIds = dao.getUserPackWordIds(request.packId).take(daily)
            request?.wordsType == WordsCollectionKind.FAVORITES ->
                mainIds = dao.getFavoriteWordIds().take(daily)
            request?.wordsType == WordsCollectionKind.COMPLETED ->
                mainIds = dao.getCompletedWordIdsForPractice(daily)
            else -> {
                // IN_PROGRESS / DEFAULT daily practice + a short review of learned words
                mainIds = dao.getInProgressWordIdsForPractice(daily)
                reviewIds = dao.getCompletedWordIdsForPractice(REVIEW_WORDS_COUNT)
            }
        }
        log("practice: type=${request?.wordsType} packId=${request?.packId} dailyCount=$daily " +
            "explicitWords=$explicitWords -> main=$mainIds review=$reviewIds")
        return buildPractice(mainIds, reviewIds)
    }

    suspend fun saveWordsPracticeResult(request: WordsPracticeResultRequest) {
        if (dao.getWord(request.word) == null) {
            log("practice result ignored: word ${request.word} is not in word_item_data")
            return
        }
        val now = System.currentTimeMillis()
        val previous = dao.getWordProgress(request.word)
        val trainTotal = (previous?.trainTotal ?: 0) + request.trainTotal
        val mistakeTotal = (previous?.mistakeTotal ?: 0) + (request.mistakeTotal ?: 0)
        val completed = previous?.completed == true || trainTotal - mistakeTotal >= SUCCESS_TRAIN_COUNT
        dao.saveWordProgress(
            WordProgressInfo(
                wordId = request.word,
                trainTotal = trainTotal,
                mistakeTotal = mistakeTotal,
                completed = completed,
                createdAt = previous?.createdAt?.takeIf { it > 0 } ?: now,
                updatedAt = if (previous?.completed == true) previous.updatedAt else now,
            )
        )
        log("progress word ${request.word}: train ${previous?.trainTotal ?: 0} -> $trainTotal, " +
            "mistakes ${previous?.mistakeTotal ?: 0} -> $mistakeTotal, " +
            "score ${trainTotal - mistakeTotal}/$SUCCESS_TRAIN_COUNT, completed ${previous?.completed ?: false} -> $completed" +
            if (completed && previous?.completed != true) "  ★ LEARNED" else "")
    }

    suspend fun retrieveWordsPracticeStatistics(request: WordsPracticeStatisticsRequest): WordsPracticeStatisticsResponse {
        val rows = dao.getWordsWithProgress(request.words.orEmpty().distinct())
        val completed = rows.filter { it.completed }
        val inProgress = rows.filterNot { it.completed }
        val percent = if (rows.isEmpty()) 0 else (completed.size * 100f / rows.size).roundToInt()
        return WordsPracticeStatisticsResponse(
            completed = completed.map { it.toProgressItem() },
            totalCompleted = completed.size,
            inProgress = inProgress.map { it.toProgressItem() },
            totalInProgress = inProgress.size,
            percent = percent,
            successTrainCount = SUCCESS_TRAIN_COUNT,
            wordsInProgressTotal = dao.countInProgressWords(),
            wordsLearnedTotal = dao.countCompletedWords(),
        )
    }

    /*****
     * Journey words items
     *****/

    suspend fun getJourneyWordsToLearn(itemId: Int): WordsToLearnDataResponse =
        getWordsToLearn(0, null)

    suspend fun startJourneyWords(itemId: Int, wordIds: List<Int>) {
        putSetting(journeyWordsKey(itemId), wordIds)
    }

    suspend fun getJourneyWordsPracticeData(itemId: Int, inProgressItem: Boolean): WordsPracticeDataResponse {
        val daily = getDailyWordsCount()
        val ids = if (inProgressItem) {
            dao.getInProgressWordIdsForPractice(daily).ifEmpty { dao.getCompletedWordIdsForPractice(daily) }
        } else {
            val type = object : TypeToken<List<Int>>() {}.type
            val started: List<Int>? = dao.getOfflineResponse(journeyWordsKey(itemId))?.let { gson.fromJson(it.payload, type) }
            started.orEmpty().ifEmpty { dao.getWordsToLearnCandidates(emptyList(), daily).map { it.id } }
        }
        return buildPractice(ids, emptyList())
    }

    /*****
     * Practice generation
     *****/

    private class ItemsBuilder {
        private var nextId = 1
        val items = mutableListOf<WordsPracticeItem>()
        fun add(name: String, type: String, data: WordsPracticeItemData) {
            items += WordsPracticeItem(id = nextId++, name = name, type = type, data = data)
        }
    }

    private suspend fun buildPractice(mainIds: List<Int>, reviewIds: List<Int>): WordsPracticeDataResponse {
        val mainWords = orderedWords(mainIds)
        val reviewWords = orderedWords(reviewIds.filterNot { it in mainIds })
        val builder = ItemsBuilder()
        generateItems(builder, mainWords, full = true)
        val repeatBuilder = ItemsBuilder()
        generateItems(repeatBuilder, reviewWords, full = false)
        return WordsPracticeDataResponse(
            data = builder.items,
            repeatData = repeatBuilder.items.ifEmpty { null },
            wordsInProgressTotal = dao.countInProgressWords(),
            wordsLearnedTotal = dao.countCompletedWords(),
            nextPractice = null,
            theoryId = null,
        )
    }

    private suspend fun orderedWords(ids: List<Int>): List<WordItemData> {
        if (ids.isEmpty()) return emptyList()
        val byId = dao.getWords(ids.distinct()).associateBy { it.id }
        return ids.distinct().mapNotNull { byId[it] }.filter { !it.translation.isNullOrBlank() }
    }

    /**
     * Exercises per word (same kinds the API produced):
     * single choice → fill in the blank → pairs (whole set) → sentence puzzle → read & speak.
     * [full] = false only creates single-choice items (used for the spaced-repetition block).
     */
    private suspend fun generateItems(builder: ItemsBuilder, words: List<WordItemData>, full: Boolean) {
        if (words.isEmpty()) return
        val choice = mutableListOf<Pair<String, WordsPracticeItemData>>()
        val blanks = mutableListOf<WordsPracticeItemData>()
        val puzzles = mutableListOf<Pair<String, WordsPracticeItemData>>()
        val speaks = mutableListOf<WordsPracticeItemData>()

        words.forEachIndexed { index, word ->
            val distractors = dao.getRandomWords(listOf(word.id), 3)
            val options = (distractors + word).shuffled().map { it.toOption() }
            val listen = !word.audio.isNullOrBlank() && index % 2 == 1
            choice += (if (listen) "LISTEN_SINGLE_CHOICE" else "TRANSLATE_SINGLE_CHOICE") to WordsPracticeItemData(
                correctId = word.id,
                options = options,
                sentence = null,
                translation = word.translation,
                audio = word.audio,
                word = word.word,
                task = null,
            )
            if (!full) return@forEachIndexed

            val sentences = dao.getSentencesForWord(word.id).filter { !it.sentence2.isNullOrBlank() }
            val blankSentence = sentences.filter { it.sentence.orEmpty().contains("***") }.randomOrNull()
            blankSentence?.let { s ->
                val answer = blankAnswer(s, word)
                val blankOptions = (distractors.map { it.toOption() } +
                    WordsPracticeItemOption(word.id, answer, word.translation, word.audio)).shuffled()
                blanks += WordsPracticeItemData(
                    correctId = word.id,
                    options = blankOptions,
                    sentence = s.sentence,
                    sentence2 = s.sentence2,
                    translation = s.translation,
                    audio = s.audio,
                    word = word.word,
                    task = null,
                )
            }

            val fullSentence = (sentences.filter { it !== blankSentence }.randomOrNull() ?: blankSentence)
            fullSentence?.let { s ->
                val text = s.sentence2.orEmpty().trim()
                val tokens = text.noPunctuation.split(' ')
                if (tokens.size in 2..MAX_PUZZLE_WORDS && tokens.none { it.isEmpty() }) {
                    val listenPuzzle = !s.audio.isNullOrBlank() && index % 2 == 0
                    puzzles += (if (listenPuzzle) "LISTEN_PUZZLE" else "TRANSLATE_PUZZLE") to WordsPracticeItemData(
                        correctId = word.id,
                        options = tokens.mapIndexed { i, t -> WordsPracticeItemOption(i + 1, t, null, null) }.shuffled(),
                        sentence = text,
                        sentence2 = text,
                        translation = s.translation,
                        audio = s.audio,
                        word = word.word,
                        task = null,
                    )
                }
                speaks += WordsPracticeItemData(
                    correctId = word.id,
                    options = emptyList(),
                    sentence = text,
                    sentence2 = text,
                    translation = s.translation,
                    audio = s.audio,
                    word = word.word,
                    task = null,
                )
            }
        }

        choice.forEach { (type, data) -> builder.add("${data.word}/$type", type, data) }
        blanks.forEach { builder.add("${it.word}/FILL_IN_BLANKS", "FILL_IN_BLANKS", it) }
        if (full && words.size >= 3) {
            val pairWords = words.take(5)
            builder.add(
                "pairs/TRANSLATE_PAIRS", "TRANSLATE_PAIRS",
                WordsPracticeItemData(
                    correctId = pairWords.first().id,
                    options = pairWords.map { it.toOption() },
                    sentence = null,
                    translation = null,
                    audio = null,
                    word = null,
                    task = null,
                )
            )
        }
        puzzles.forEach { (type, data) -> builder.add("${data.word}/$type", type, data) }
        speaks.forEach { builder.add("${it.word}/READ_SPEAK", "READ_SPEAK", it) }
    }

    /** The word that fills the *** gap, taken from the full sentence at the same position. */
    private fun blankAnswer(sentence: SentenceItemData, word: WordItemData): String {
        val parts = sentence.sentence.orEmpty().split(" ")
        val full = sentence.sentence2.orEmpty().split(" ")
        val index = parts.indexOfFirst { it.contains("***") }
        val token = if (index >= 0 && parts.size == full.size) full[index] else word.word
        return token.noPunctuation.ifBlank { word.word }
    }

    /*****
     * Sentence -> words (pronunciation details, "add words" of a phrase)
     *****/

    /**
     * What the server's sentence_to_words answered: one item per word of [sentence], in the order of the sentence
     * (the pronunciation details screen pairs them by position, so a word that is not in the vocabulary still gets an
     * item, with favorites = false). The words are split like PronunciationDetailsInteractor does it. A form that
     * is not in the vocabulary itself (plural, past, -ing, 's, n't) is answered with its base word as the lemma.
     */
    suspend fun sentenceToWords(sentence: String): SentenceToWordsResponse {
        // one item per token, empty ones included: the pronunciation details screen matches the items to its own
        // words by position (the favorites screen skips the empty ones)
        val tokens = sentence.trim().replace(Regex("[.,:;?!]"), "").split(" ")
        return SentenceToWordsResponse(
            tokens.mapIndexed { index, token ->
                val entry = findVocabularyWord(token)
                if (entry == null) {
                    SentenceToWordsResponseItem(
                        id = -(index + 1), favorites = false, word = token, lemma = null,
                        transcription = null, translation = null, voiceOver = null, description = null,
                    )
                } else {
                    SentenceToWordsResponseItem(
                        id = entry.id,
                        favorites = true,
                        word = token,
                        lemma = if (entry.word.equals(token, ignoreCase = true)) null
                        else SentenceToWordsResponseItem.Lemma(base = entry.word, type = null, id = entry.id),
                        transcription = entry.transcription?.ifBlank { null },
                        translation = entry.translation?.ifBlank { null },
                        voiceOver = entry.audio?.ifBlank { null },
                        description = entry.description?.filter { it.isNotBlank() },
                    )
                }
            },
        )
    }

    private suspend fun findVocabularyWord(token: String): WordItemData? {
        val word = token.trim().trim('"', '\u201c', '\u201d', '(', ')', '-').lowercase(Locale.ROOT).replace('\u2019', '\'')
        if (word.isEmpty()) return null
        for (candidate in wordCandidates(word)) {
            dao.getWordByText(candidate)?.let { return it }
        }
        return null
    }

    /** The word itself first, then the base forms it could be (kept short: the vocabulary is the filter). */
    private fun wordCandidates(word: String): List<String> {
        val out = LinkedHashSet<String>()
        out += word
        var base = word
        for (suffix in listOf("'s", "n't", "'re", "'ll", "'ve", "'d", "'m")) {
            if (base.endsWith(suffix) && base.length > suffix.length) {
                base = base.removeSuffix(suffix)
                out += base
                if (suffix == "n't") {
                    // can't -> can, won't -> will, don't -> do
                    if (base == "ca") out += "can" else if (base == "wo") out += "will"
                }
                break
            }
        }
        val b = base
        fun add(s: String) { if (s.length >= 2) out += s }
        when {
            b.endsWith("ies") -> add(b.dropLast(3) + "y")
            b.endsWith("ves") -> { add(b.dropLast(3) + "f"); add(b.dropLast(3) + "fe") }
            b.endsWith("es") -> { add(b.dropLast(2)); add(b.dropLast(1)) }
            b.endsWith("s") && !b.endsWith("ss") -> add(b.dropLast(1))
        }
        when {
            b.endsWith("ied") -> add(b.dropLast(3) + "y")
            b.endsWith("ed") -> {
                add(b.dropLast(2)); add(b.dropLast(1))
                if (b.length > 4 && b[b.length - 3] == b[b.length - 4]) add(b.dropLast(3))
            }
            b.endsWith("ing") -> {
                add(b.dropLast(3)); add(b.dropLast(3) + "e")
                if (b.length > 5 && b[b.length - 4] == b[b.length - 5]) add(b.dropLast(4))
            }
        }
        return out.toList()
    }

    /*****
     * Mapping helpers
     *****/

    private fun WordItemData.toOption() = WordsPracticeItemOption(id = id, word = word, translation = translation, audio = audio)

    private fun WordItemData.toLearnItem() = WordsToLearnItem(
        id = id,
        word = word,
        transcription = transcription.orEmpty(),
        translation = translation.orEmpty(),
        description = description?.filter { it.isNotBlank() },
        voiceOver = audio?.ifBlank { null },
    )

    private fun WordWithProgressRow.toPackItemWord() = WordsPackItemWord(
        id = id,
        transcription = transcription.orEmpty(),
        translation = translation.orEmpty(),
        text = word,
        voiceOver = audio?.ifBlank { null },
        cefrLevel = cefrLevel,
        description = descriptionList,
    )

    private fun WordWithProgressRow.toProgressItem() = WordsProgressPackItem(
        id = id,
        word = word,
        trainTotal = trainTotal,
        mistakeTotal = mistakeTotal,
        completed = completed,
        translation = translation.orEmpty(),
        transcription = transcription.orEmpty(),
        voiceOver = audio?.ifBlank { null },
        description = descriptionList,
    )

    private fun startOfToday(): Long = Calendar.getInstance().apply {
        set(Calendar.HOUR_OF_DAY, 0); set(Calendar.MINUTE, 0); set(Calendar.SECOND, 0); set(Calendar.MILLISECOND, 0)
    }.timeInMillis

    private suspend fun putSetting(key: String, value: Any) {
        dao.saveOfflineResponse(WordsOfflineResponseInfo(cacheKey = key, payload = gson.toJson(value)))
    }

    private suspend fun <T> getSetting(key: String, type: Class<T>): T? =
        dao.getOfflineResponse(key)?.let { runCatching { gson.fromJson(it.payload, type) }.getOrNull() }

    /*****
     * Seeding helpers used by BackendService.save*() (kept for the DB build tooling)
     *****/

    // API response snapshots written by the seeding code in BackendService. Reads are computed from the
    // base tables, so these are only kept as raw reference data.
    suspend fun saveWordsCollectionsDataCache(response: WordsCollectionsDataResponse) =
        putSetting("snapshot:words-collections", response)
    suspend fun saveUserWordsPackCache(packId: Int, sortBy: String?, response: WordsUserPackResponse) =
        putSetting("snapshot:words-user-pack:$packId:$sortBy", response)
    suspend fun saveFavoriteWordsPackCache(sortBy: String?, response: WordsUserPackResponse) =
        putSetting("snapshot:words-favorites:$sortBy", response)
    suspend fun saveWordsPracticeCache(request: WordsPracticeRequest?, response: WordsPracticeDataResponse) =
        putSetting("snapshot:words-practice:${gson.toJson(request)}", response)
    suspend fun saveWordsToLearnCache(userWordFromWidget: Int, abTestState: String?, response: WordsToLearnDataResponse) =
        putSetting("snapshot:words-to-learn:$userWordFromWidget:$abTestState", response)

    suspend fun saveWordsDataResponseInfo(data: WordsDataResponseInfo) = dao.saveWordsDataResponseInfo(data)
    suspend fun saveWordsOffsetInfo(data: WordsOffsetInfo) = dao.saveWordsOffsetInfo(data)
    suspend fun saveWordsCategoryInfo(data: WordsCategoryInfo) = dao.saveWordsCategoryInfo(data)
    suspend fun saveWordsBuildInPackInfoInfo(data: WordsBuildInPackInfoInfo) = dao.saveWordsBuildInPackInfoInfo(data)
    suspend fun saveWordsPackProgressInfo(data: WordsUserPackProgressInfo) = dao.saveWordsPackProgressInfo(data)
    suspend fun saveWordsBuildInPackProgressInfo(data: WordsBuildInPackProgressInfo) = dao.saveWordsBuildInPackProgressInfo(data)
    suspend fun saveWordsFavoritesPackProgressInfo(data: WordsFavoritesPackProgressInfo) = dao.saveWordsFavoritesPackProgressInfo(data)
    suspend fun saveWordsBuiltInPackResponse(data: WordsBuiltInPackResponseInfo) = dao.saveWordsBuiltInPackResponseInfo(data)
    suspend fun saveWordsBuiltInPackItemInfo(data: WordsBuiltInPackItemInfo) = dao.saveWordsBuiltInPackItemInfo(data)
    suspend fun saveWordsPackItemMap(data: WordsPackItemMap) = dao.saveWordsPackItemMap(data)
    suspend fun saveWordsInProgressPackResponseInfoInfo(data: WordsInProgressPackResponseInfoInfo) = dao.saveWordsInProgressPackResponseInfoInfo(data)
    suspend fun saveWordsProgressPackItemInfo(data: WordsProgressPackItemInfo) = dao.saveWordsProgressPackItemInfo(data)
    suspend fun saveWordsPracticeDataResponseInfoInfo(data: WordsPracticeDataResponseInfoInfo) = dao.saveWordsPracticeDataResponseInfoInfo(data)
    suspend fun saveWordItemData(data: WordItemData) = dao.saveWordItemData(data)
    suspend fun saveSentenceItemData(data: SentenceItemData) = dao.saveSentenceItemData(data)
    suspend fun saveWordsCompletedPackResponseInfoInfo(data: WordsCompletedPackResponseInfoInfo): Int =
        dao.saveWordsCompletedPackResponseInfoInfo(data).toInt()
    suspend fun saveWordsAchievementInfo(data: WordsAchievementInfo) = dao.saveWordsAchievementInfo(data)
    suspend fun saveWordsUserPackInfoInfo(data: WordsUserPackInfoInfo) = dao.saveWordsUserPackInfoInfo(data)
    suspend fun getWordsDataPackId(): Int = dao.getWordsDataPackId()
    suspend fun getSmallestSentenceIds(offset: Int): List<Int> = dao.getSmallestSentenceIds(offset)
    suspend fun getWordIds(offset: Int): List<Int> = dao.getWordIds(offset)
    suspend fun getWordsInProgressPackResponseInfoId(): Int = dao.getWordsInProgressPackResponseInfoId()
    suspend fun getWordsCompletedPackResponseInfoId(): Int = dao.getWordsCompletedPackResponseInfoId()
}
