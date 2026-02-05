package com.dating.data.local.db

import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
import com.dating.DatingApp
import com.dating.data.local.db.Daos.ActivityTypesDao
import com.dating.data.local.db.Daos.AppConfigDao
import com.dating.data.local.db.Daos.UserDao
import com.dating.data.model.appconfig.AppConfig
import com.dating.data.model.home.ActivityTypes
import com.dating.data.model.intro.response.UserData
import com.dating.data.model.user.User
import com.dating.utils.AppConstants

@Database(
    entities = [
        AppConfig::class,
        UserData::class,
        ActivityTypes::class,
    ],
    version = 12,
    exportSchema = false
)
@TypeConverters(Converters::class)
abstract class AppDatabase : RoomDatabase() {
    abstract fun appConfigDao(): AppConfigDao
    abstract fun userDao(): UserDao
    abstract fun activityTypesDao(): ActivityTypesDao

    companion object {
        @get:Synchronized
        val db: AppDatabase by lazy {
            Room.databaseBuilder(DatingApp.appContext, AppDatabase::class.java, AppConstants.DB_NAME)
                .allowMainThreadQueries()
                .fallbackToDestructiveMigration()
                .build()
        }
    }
}
