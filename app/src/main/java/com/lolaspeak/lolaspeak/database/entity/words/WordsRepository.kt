package com.lolaspeak.lolaspeak.database.entity.words

import com.lolaspeak.lolaspeak.database.BackendDatabase
import com.lolaspeak.lolaspeak.database.dao.WordsDataDao
import com.lolaspeak.lolaspeak.database.entity.words.main.WordsAchievementInfo
import com.lolaspeak.lolaspeak.database.entity.words.main.WordsBuildInPackInfoInfo
import com.lolaspeak.lolaspeak.database.entity.words.main.WordsCategoryInfo
import com.lolaspeak.lolaspeak.database.entity.words.main.WordsDataResponseInfo
import com.lolaspeak.lolaspeak.database.entity.words.main.WordsOffsetInfo
import com.lolaspeak.lolaspeak.database.entity.words.main.WordsUserPackProgressInfo
import com.lolaspeak.lolaspeak.database.entity.words.main.WordsUserPackInfoInfo
import com.lolaspeak.lolaspeak.database.entity.words.packs.SentenceItemData
import com.lolaspeak.lolaspeak.database.entity.words.packs.WordItemData
import com.lolaspeak.lolaspeak.database.entity.words.packs.WordsBuiltInPackItemInfo
import com.lolaspeak.lolaspeak.database.entity.words.packs.WordsBuiltInPackResponse
import com.lolaspeak.lolaspeak.database.entity.words.packs.WordsBuiltInPackResponseInfo
import com.lolaspeak.lolaspeak.database.entity.words.packs.WordsCompletedPackResponseInfoInfo
import com.lolaspeak.lolaspeak.database.entity.words.packs.WordsInProgressPackResponseInfoInfo
import com.lolaspeak.lolaspeak.database.entity.words.packs.WordsPackItemMap
import com.lolaspeak.lolaspeak.database.entity.words.packs.WordsProgressPackItemInfo
import com.lolaspeak.lolaspeak.database.entity.words.practice.WordsPracticeDataResponseInfoInfo
<<<<<<< HEAD
=======
import com.lolaspeak.lolaspeak.networking.model.words.main.WordsDataResponse
>>>>>>> 8a9d077b6b00e75722b9b5e52a5fc15b042aff75
import com.lolaspeak.lolaspeak.networking.model.words.wordstolearn.DailyWordsWidgetDataResponse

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
<<<<<<< HEAD
=======

    suspend fun getWordsData(): WordsDataResponse {

    }
>>>>>>> 8a9d077b6b00e75722b9b5e52a5fc15b042aff75
}