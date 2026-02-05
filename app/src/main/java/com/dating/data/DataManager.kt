package com.dating.data

import com.dating.data.local.db.DbHelper
import com.dating.data.local.pref.PreferencesHelper
import com.dating.data.model.login.LoginNewRequest
import com.dating.data.model.login.response.LoginNewResponse
import com.dating.data.model.lookup.CommonKeyValue
import com.dating.data.remote.ApiHelper
import com.google.gson.Gson
import io.reactivex.Single

interface DataManager : ApiHelper,
    DbHelper,
    PreferencesHelper {


    fun getGsonNow(): Gson
    fun setUserLoggedIn(isLoggedIn: Boolean)
    fun getVersionName(): String
    fun getGenderList(): List<CommonKeyValue>
}
