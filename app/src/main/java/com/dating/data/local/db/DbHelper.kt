package com.dating.data.local.db

import androidx.lifecycle.LiveData
import com.dating.data.model.appconfig.AppConfig
import com.dating.data.model.home.ActivityTypes
import com.dating.data.model.intro.response.UserData
import io.reactivex.Completable
import io.reactivex.Single

interface DbHelper {

    fun clearAllData(): Completable

    fun saveAppConfig(appConfig: AppConfig)
    fun getAppConfig(): Single<AppConfig>


    fun saveActivityType(data: ActivityTypes)
    fun saveActivityTypes(dataList: List<ActivityTypes>)
    fun getActivityTypes(): List<ActivityTypes>
    fun getActivityTypesCount(): Single<Int>

    fun saveUser(user: UserData)
    fun getUserLiveData(): LiveData<UserData>

}