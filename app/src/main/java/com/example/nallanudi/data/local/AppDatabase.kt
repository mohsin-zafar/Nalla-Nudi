package com.example.nallanudi.data.local

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.sqlite.db.SupportSQLiteDatabase
import com.example.nallanudi.data.model.SavedWord
import com.example.nallanudi.data.model.Term
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import org.json.JSONArray
import java.io.InputStream

@Database(entities = [Term::class, SavedWord::class], version = 2, exportSchema = false)
abstract class AppDatabase : RoomDatabase() {

    abstract fun termDao(): TermDao
    abstract fun savedWordDao(): SavedWordDao

    companion object {
        @Volatile
        private var INSTANCE: AppDatabase? = null

        fun getDatabase(context: Context, scope: CoroutineScope): AppDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "nalla_nudi_database"
                )
                    .fallbackToDestructiveMigration() // Simplifies dataset refresh for this upgrade
                    .addCallback(object : RoomDatabase.Callback() {
                        override fun onCreate(db: SupportSQLiteDatabase) {
                            super.onCreate(db)
                            scope.launch(Dispatchers.IO) {
                                populateDatabase(context, getDatabase(context, scope).termDao())
                            }
                        }
                    })
                    .build()
                INSTANCE = instance
                instance
            }
        }

        private suspend fun populateDatabase(context: Context, termDao: TermDao) {
            try {
                val inputStream: InputStream = context.assets.open("terms.json")
                val size = inputStream.available()
                val buffer = ByteArray(size)
                inputStream.read(buffer)
                inputStream.close()
                val jsonString = String(buffer, Charsets.UTF_8)
                val jsonArray = JSONArray(jsonString)

                val terms = mutableListOf<Term>()
                for (i in 0 until jsonArray.length()) {
                    val obj = jsonArray.getJSONObject(i)
                    terms.add(
                        Term(
                            englishWord = obj.getString("englishWord"),
                            kannadaMeaning = obj.getString("kannadaMeaning"),
                            explanation = obj.getString("explanation"),
                            kannadaExplanation = obj.getString("kannadaExplanation"),
                            subject = obj.getString("subject")
                        )
                    )
                }
                termDao.insertAll(terms)
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }
    }
}
