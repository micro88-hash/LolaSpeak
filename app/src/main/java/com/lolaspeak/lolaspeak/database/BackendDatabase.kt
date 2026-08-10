package com.lolaspeak.lolaspeak.database

import android.content.Context
import android.util.Log
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
import com.lolaspeak.lolaspeak.database.dao.GrammarDataDao
import com.lolaspeak.lolaspeak.database.dao.InternalDataDao
import com.lolaspeak.lolaspeak.database.entity.InternalDataEntity
import com.lolaspeak.lolaspeak.database.entity.grammar.GrammarCefrLevel
import com.lolaspeak.lolaspeak.database.entity.grammar.GrammarHistory
import com.lolaspeak.lolaspeak.database.entity.grammar.GrammarProgram
import com.lolaspeak.lolaspeak.database.entity.grammar.GrammarProgramPractice
import com.lolaspeak.lolaspeak.database.entity.grammar.GrammarSpeaking
import com.lolaspeak.lolaspeak.database.entity.grammar.GrammarSpeakingPhraseContent
import com.lolaspeak.lolaspeak.database.entity.grammar.GrammarSpeakingPhraseInfo
import com.lolaspeak.lolaspeak.database.entity.grammar.GrammarSpeakingPhraseProgress
import com.lolaspeak.lolaspeak.database.entity.grammar.GrammarTheory
import com.lolaspeak.lolaspeak.database.entity.grammar.GrammarTheoryProgress
import com.lolaspeak.lolaspeak.database.entity.grammar.GrammarTopic
import com.lolaspeak.lolaspeak.database.entity.grammar.GrammarTopicExerciseItem
import com.lolaspeak.lolaspeak.database.entity.grammar.GrammarTopicExerciseItemData
import com.lolaspeak.lolaspeak.database.entity.grammar.GrammarTopicProgress
import java.io.File

@Database(
    entities = [InternalDataEntity::class,
        GrammarCefrLevel::class, GrammarHistory::class, GrammarProgram::class,
        GrammarProgramPractice::class,
        GrammarSpeaking::class, GrammarSpeakingPhraseInfo::class,
        GrammarSpeakingPhraseProgress::class, GrammarSpeakingPhraseContent::class,
        GrammarTheory::class, GrammarTheoryProgress::class,
        GrammarTopic::class, GrammarTopicExerciseItem::class,
        GrammarTopicExerciseItemData::class, GrammarTopicProgress::class
               ],
    version = 1,
    exportSchema = false,
)
@TypeConverters(EnumConverters::class, DateConverter::class)
abstract class BackendDatabase : RoomDatabase() {

    abstract fun internalDataDao(): InternalDataDao
    abstract fun grammarDataDao(): GrammarDataDao

    companion object {
        private const val DATABASE_NAME = "backend.db"
        private const val DATABASE_DIR = "database"

        @Volatile
        private var instance: BackendDatabase? = null

        fun getInstance(context: Context): BackendDatabase {
            return instance ?: synchronized(this) {
                instance ?: buildDatabase(context).also { instance = it }
            }
        }

        fun getDatabaseFile(context: Context): File {
            //val databaseDir = context.getDir(DATABASE_DIR, Context.MODE_PRIVATE)
            val databaseDir = context.getExternalFilesDir(DATABASE_DIR)
            return File(databaseDir, DATABASE_NAME)
        }

        private fun buildDatabase(context: Context): BackendDatabase {
            val databaseFile = getDatabaseFile(context.applicationContext)
            Log.d("BackendDatabase", "db path: ${databaseFile.absolutePath}")
            return Room.databaseBuilder(
                context.applicationContext,
                BackendDatabase::class.java,
                databaseFile.absolutePath,
            ).build()
        }
    }
}
