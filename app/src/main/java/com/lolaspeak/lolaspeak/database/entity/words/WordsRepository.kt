package com.lolaspeak.lolaspeak.database.entity.words

import com.lolaspeak.lolaspeak.database.BackendDatabase
import com.lolaspeak.lolaspeak.database.dao.WordsDataDao

class WordsRepository(private val db: BackendDatabase) {

    private val dao: WordsDataDao by lazy { db.wordsDataDao() }

}