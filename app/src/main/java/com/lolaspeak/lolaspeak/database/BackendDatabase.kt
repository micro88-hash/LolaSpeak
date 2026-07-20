package com.lolaspeak.lolaspeak.database

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.lolaspeak.lolaspeak.database.dao.InternalDataDao
import com.lolaspeak.lolaspeak.database.entity.InternalDataEntity
import java.io.File

@Database(
    entities = [InternalDataEntity::class],
    version = 1,
    exportSchema = false,
)
abstract class BackendDatabase : RoomDatabase() {

    abstract fun internalDataDao(): InternalDataDao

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
            return Room.databaseBuilder(
                context.applicationContext,
                BackendDatabase::class.java,
                databaseFile.absolutePath,
            ).build()
        }
    }
}
