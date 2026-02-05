package com.dating.data.local.db

import androidx.lifecycle.LiveData
import androidx.room.*
import com.dating.data.model.appconfig.AppConfig
import com.dating.data.model.home.ActivityTypes
import com.dating.data.model.intro.response.UserData
import com.dating.data.model.user.User
import com.dating.utils.AppConstants
import io.reactivex.Single

class Daos {
    @Dao
    abstract class BaseDao<T> {
        @Insert
        abstract fun create(obj: T): Long

        @Insert
        abstract fun create(objs: Collection<T>): Single<List<Long>>

        @Insert(onConflict = OnConflictStrategy.REPLACE)
        abstract fun createOrReplace(obj: T)

        @Insert(onConflict = OnConflictStrategy.REPLACE)
        abstract fun createOrReplace(obj: Collection<T>)

        @Insert(onConflict = OnConflictStrategy.REPLACE)
        abstract fun createOrReplaceAll(obj: Collection<T>): Single<List<Long>>

        @Insert
        protected abstract fun insert(obj: T): Long

        @Insert(onConflict = OnConflictStrategy.IGNORE)
        protected abstract fun insertIgnoringConflict(obj: T): Long

        @Insert(onConflict = OnConflictStrategy.IGNORE)
        abstract fun insertIgnoringConflict(obj: Collection<T>): Single<List<Long>>

        @Update
        abstract fun update(obj: T)

        @Update
        abstract fun update(obj: List<T>)

        @Delete
        abstract fun delete(obj: T): Int

        @Delete
        abstract fun delete(objs: Collection<T>)

        @Transaction
        open fun createOrUpdate(obj: T) {
            val id = insertIgnoringConflict(obj)
            if (id == -1L) {
                update(obj)
            }
        }
    }

    @Dao
    abstract class AppConfigDao : BaseDao<AppConfig>() {
        @Query("SELECT * FROM AppConfig")
        abstract fun getData(): Single<AppConfig>
    }

    @Dao
    abstract class UserDao : BaseDao<UserData>() {
        @Query("SELECT * FROM User ORDER BY id DESC LIMIT 1")
        abstract fun getById(): UserData?

        @Query("SELECT * FROM User WHERE id = :userId")
        abstract fun getByUserId(userId: String): UserData?

        @Query("SELECT * FROM User ORDER BY id ASC")
        abstract fun getAll(): Single<List<UserData>>

        @Query("SELECT COUNT(id) FROM User")
        abstract fun count(): Single<Int>

        @Query("SELECT * FROM User ORDER BY id ASC")
        abstract fun getAllLiveData(): LiveData<List<UserData>>

        @Query("SELECT * FROM user ORDER BY id DESC LIMIT 1")
        abstract fun getLiveData(): LiveData<UserData>

        @Query("DELETE FROM User")
        abstract fun deleteAll()
    }

    @Dao
    abstract class ActivityTypesDao : BaseDao<ActivityTypes>() {
        @Query("SELECT * FROM ActivityTypes")
        abstract fun getAll(): List<ActivityTypes>

        @Query("SELECT * FROM ActivityTypes WHERE `key` = '${AppConstants.KEYS.ALL}'")
        abstract fun getActivityTypeAll(): ActivityTypes

        @Query("SELECT COUNT(`key`) FROM ActivityTypes")
        abstract fun count(): Single<Int>

        @Query("DELETE FROM ActivityTypes")
        abstract fun deleteAll()
    }

}
