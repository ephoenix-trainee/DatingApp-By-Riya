package com.dating.data.local.pref

import io.reactivex.Completable

interface PreferencesHelper {

    // app theme
    fun getAppColor(): Int
    fun setAppColor(appColor: Int)

    fun getAppColorString(): String
    fun setAppColorString(appColor: String)

    fun getAccentColor(): Int
    fun setAccentColor(accentColor: Int)

    // header
    fun getDeviceId(): String
    fun setDeviceId(deviceId: String)

    fun getFCMToken(): String
    fun setFCMToken(fcmToken: String)

    fun getAccessToken(): String
    fun setAccessToken(accessToken: String)

    fun getAccessTokenExpire(): String
    fun setAccessTokenExpire(accessTokenExpire: String)

    fun getFirstName(): String
    fun setFirstName(firstName: String)

    fun getLoginEmail(): String
    fun setLoginEmail(email: String)

    fun getLoginPassword(): String
    fun setLoginPassword(password: String)

    fun getLastName(): String
    fun setLastName(lastName: String)

    fun getMediaUrl(): String
    fun setMediaUrl(userMediaBaseURL: String)

    fun getUserProfileImage(): String
    fun setUserProfileImage(imageUrl: String)

    fun getEmailId(): String
    fun setEmailId(emailId: String)

    fun getContinuousToken(): String?
    fun setContinuousToken(continuousToken: String?)

    fun getTokenExpiresOn(): Long
    fun setTokenExpiresOn(millis: Long)

    // user data
    fun getLatitude(): Float
    fun setLatitude(lat: Float)

    fun getLongitude(): Float
    fun setLongitude(lng: Float)

    fun getUserId(): Int
    fun setUserId(userId: Int)

    fun getPurchaseToken(): String
    fun setPurchaseToken(purchaseToken: String)

    fun getOrderId(): String
    fun setOrderId(orderId: String)

    fun getSchoolId(): Long
    fun setSchoolId(schoolId: Long)

    fun clearData(): Completable
    fun clearAllPrefs(): Completable

    fun saveDeviceInfo(text: String)
    fun getDeviceInfo(): String

    //Common
    fun setNotificationSoundState(isChecked: Boolean)
    fun getNotificationSoundState(): Boolean

    fun setNotificationVibrationState(isChecked: Boolean)
    fun getNotificationVibrationState(): Boolean

    fun saveIsAppTutorialDone(isDone: Boolean)
    fun getIsAppTutorialDone(): Boolean

    fun saveIsWearableDeviceSkip(isSkip: Boolean)
    fun getIsWearableDeviceSkip(): Boolean

    fun saveIsOpenFromNotification(isOpen: Boolean)
    fun getIsOpenFromNotification(): Boolean

    fun saveIsNewNotification(isNewNotification: Boolean)
    fun getIsNewNotification(): Boolean

    fun getFCMNotificationCount(): Int
    fun setFCMNotificationCount(count: Int)

    fun getUnreadNotificationCount(): Int
    fun setUnreadNotificationCount(count: Int)

    fun getAndroidAppInstallDateInSeconds(): Long
    fun setAndroidAppInstallDateInSeconds(seconds: Long)

    fun getAndroidHealthSyncData(): String
    fun setAndroidHealthSyncData(data: String)

    fun saveIsLevelUp(isLevelUp: Boolean)
    fun getIsLevelUp(): Boolean

    fun saveLevelUpData(levelUpData: String)
    fun getLevelUpData(): String

    fun savePrivacyPolicyURL(url: String)
    fun getPrivacyPolicyURL(): String

    fun saveTermsOfServicesURL(url: String)
    fun getTermsOfServicesURL(): String

    fun saveAboutURL(url: String)
    fun getAboutURL(): String

    fun saveFAQURL(url: String)
    fun getFAQURL(): String

    fun getCurrentLiveAppVersion(): Int
    fun setCurrentLiveAppVersion(version: Int)

    fun isHideConnectDevice(): Boolean
    fun hideConnectDevice(value: Boolean)

    fun isHideConnectEmployee(): Boolean
    fun hideConnectEmployee(value: Boolean)

    //Garmin
//    fun saveGarminOAuthToken(text: String)
//    fun getGarminOAuthToken(): String
//
//    fun saveGarminOAuthTokenSecret(text: String)
//    fun getGarminOAuthTokenSecret(): String
//
//    fun saveGarminOAuthVerifier(text: String)
//    fun getGarminOAuthVerifier(): String
}
