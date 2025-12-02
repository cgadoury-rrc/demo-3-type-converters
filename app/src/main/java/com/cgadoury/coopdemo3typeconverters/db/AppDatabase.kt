package com.cgadoury.coopdemo3typeconverters.db

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
import com.cgadoury.coopdemo3typeconverters.api.model.standing.Standing

/**
 * Purpose - app database - the application database, inherits from room database
 *
 * How can we convert from and to complex types (i.e. TeamName -> String) so that
 * we are able to persist data to SQLite with Room?
 *
 * - Add the @TypeConverters annotation to your database class!
 *
 *  This allows room to use custom type converters from the class
 *  that is passed as a parameter (i.e. Converters), across all Dao's and entities
 *
 * - @TypeConverters can also be added to a specific Dao or Entity for use by
 *  that specific item
 */
@TypeConverters(Converters::class)
@Database(entities = [Standing::class], version = 1, exportSchema = false)
abstract class AppDatabase: RoomDatabase() {

    /**
     * Purpose - team dao - the team data access object
     * @return TeamDao: The team data access object
     */
    abstract fun teamDao() : TeamDao

    companion object {
        private var INSTANCE: AppDatabase? = null

        /**
         * Purpose - get instance - gets a singleton instance of app database
         * @param context: The context in which to access the database
         * @return AppDatabase: The application database object
         */
        fun getInstance(context: Context): AppDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context = context.applicationContext,
                    AppDatabase::class.java,
                    "OnTheBench"
                ).fallbackToDestructiveMigration().build()
                INSTANCE = instance
                instance
            }
        }
    }
}