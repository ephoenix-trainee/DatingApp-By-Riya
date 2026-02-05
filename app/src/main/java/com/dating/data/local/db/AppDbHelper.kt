package com.dating.data.local.db

import androidx.lifecycle.LiveData
import com.dating.data.model.appconfig.AppConfig
import com.dating.data.model.home.ActivityTypes
import com.dating.data.model.intro.response.UserData
import com.dating.utils.CommonUtils.log
import io.reactivex.Completable
import io.reactivex.Single
import io.reactivex.android.schedulers.AndroidSchedulers
import io.reactivex.schedulers.Schedulers
import java.util.concurrent.TimeUnit
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class AppDbHelper @Inject
constructor(private val appDatabase: AppDatabase) :
    DbHelper {

    override fun clearAllData(): Completable {
        return Completable
            .fromAction { appDatabase.clearAllTables() }.subscribeOn(Schedulers.io())
            .observeOn(AndroidSchedulers.mainThread())
            .delay(1000, TimeUnit.MILLISECONDS)
    }


    override fun saveAppConfig(appConfig: AppConfig) {
        appDatabase.appConfigDao().create(appConfig)
    }

    override fun getAppConfig(): Single<AppConfig> {
        return appDatabase.appConfigDao().getData()
    }

    override fun saveActivityTypes(dataList: List<ActivityTypes>) {
        appDatabase.activityTypesDao().createOrReplace(dataList)
    }

    override fun saveActivityType(data: ActivityTypes) {
        appDatabase.activityTypesDao().createOrReplace(data)
    }

    override fun getActivityTypes(): List<ActivityTypes> {
        return appDatabase.activityTypesDao().getAll()
    }

    override fun getActivityTypesCount(): Single<Int> {
        return appDatabase.activityTypesDao().count()
    }

    override fun saveUser(user: UserData) {
        appDatabase.userDao().deleteAll() // Clear old user data
        appDatabase.userDao().createOrReplace(user)
        log("Saved New User: id=${user.id}, name=${user.name}")
    }

    override fun getUserLiveData(): LiveData<UserData> {
        return appDatabase.userDao().getLiveData()
    }
}