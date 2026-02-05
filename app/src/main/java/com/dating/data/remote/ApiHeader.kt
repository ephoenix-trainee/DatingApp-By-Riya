package com.dating.data.remote

import com.dating.data.local.pref.PreferencesHelper
import com.dating.utils.CommonUtils
import com.google.gson.annotations.SerializedName
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class ApiHeader @Inject constructor(private val preferencesHelper: PreferencesHelper) {
    fun getApiHeader(): TokenHeader {
//        val newToken = "34|LTOqeM8QMJwHT3rorvDaNHQbLwodfZ4xVfTTHXoa46d32bca",
//        preferencesHelper.setAccessToken(newToken) // Store the new token
//        val token = preferencesHelper.getAccessToken()
        CommonUtils.log("token = " + preferencesHelper.getAccessToken())
        CommonUtils.log("deviceId = " + preferencesHelper.getDeviceId())
        CommonUtils.log("getDeviceInfo model = " + preferencesHelper.getDeviceInfo())

        return if (preferencesHelper.getContinuousToken()
                .isNullOrEmpty() || preferencesHelper.getContinuousToken()
                ?.compareTo("NoMoreRecords") == 0
        ) TokenHeader(
            preferencesHelper.getAccessToken(),
            preferencesHelper.getDeviceId(),
            preferencesHelper.getDeviceInfo(),
        ) else TokenHeaderContinuous(
            preferencesHelper.getAccessToken(),
            preferencesHelper.getContinuousToken(),
            preferencesHelper.getDeviceId(),
            preferencesHelper.getDeviceInfo(),
        )
    }

    class TokenHeaderContinuous(
        accessToken: String,
        continuationToken: String? = null,
        deviceid: String,
        deviceInfo: String
    ) :
        TokenHeader(accessToken, deviceid, deviceInfo) {
//        @SerializedName("Authorization")
//        private val mAccessToken: String = String.format("Bearer %s", accessToken)
//
//        @SerializedName("Accept")
//        private val acceptHeader: String = "application/json"

        @SerializedName("continuationToken")
        private val continuationToken: String = String.format("%s", continuationToken)

    }

    open class TokenHeader(accessToken: String, deviceid: String, deviceInfo: String) {
        @SerializedName("Authorization")
        private val mAccessToken: String = String.format("Bearer %s", accessToken)

        @SerializedName("locale")
        private val locale: String = "en"

        @SerializedName("deviceId")
        private val deviceId: String = deviceid

        @SerializedName("platform")
        private val platform: String = "Android"

        @SerializedName("model")
        private val model: String = deviceInfo

        @SerializedName("Accept")
        private val acceptHeader: String = "application/json"
    }
}