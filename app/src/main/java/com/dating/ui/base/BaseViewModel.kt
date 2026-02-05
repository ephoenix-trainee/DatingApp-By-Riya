package com.dating.ui.base

import androidx.databinding.ObservableBoolean
import androidx.databinding.ObservableField
import androidx.lifecycle.LiveData
import androidx.lifecycle.ViewModel
import com.google.gson.Gson
import com.dating.data.DataManager
import com.dating.data.model.chat.SendMessageRequest
import com.dating.data.model.intro.response.UserData
import com.dating.data.model.lookup.CommonKeyValue
import com.dating.utils.AppConstants
import com.dating.utils.rx.SchedulerProvider
import io.reactivex.Completable
import io.reactivex.disposables.CompositeDisposable
import io.reactivex.disposables.Disposable
import java.io.File
import java.lang.ref.WeakReference

abstract class BaseViewModel<N : BaseNavigator>(
    private val dataManager: DataManager,
    val schedulerProvider: SchedulerProvider,
    val mCompositeDisposable: CompositeDisposable,
) : ViewModel() {

    lateinit var mNavigator: WeakReference<N>

    fun getDataManager(): DataManager = dataManager

    fun getScheduleProvider(): SchedulerProvider = schedulerProvider

    fun getCompositeDisposable(): CompositeDisposable = mCompositeDisposable

    private val mAccentColor = dataManager.getAccentColor()
    private val mAppColor = dataManager.getAppColor()
    private val mAppColorString = dataManager.getAppColorString()

    private val isForcefullyAppUpdateDownload = ObservableBoolean(false)
    private val forcefullyAppURL = ObservableField("")
    private val forcefullyAppUpdateDownloadMessage = ObservableField("")
    var loggedInUserId = ObservableField<Int>(getUserId())

    val isNewNotificationObserver = ObservableBoolean(false)

    val profileImageUrl = ObservableField<String>()

    //    val schoolId = ObservableField<Long>(0)
    fun getNavigator(): N? {
        return mNavigator.get()
    }

    fun setNavigator(navigator: N) {
        this.mNavigator = WeakReference(navigator)
    }

    private val isEmpty = ObservableBoolean(true)

    open fun isEmpty(): ObservableBoolean? {
        return isEmpty
    }

    open fun setIsEmpty(isEmpty: Boolean) {
        this.isEmpty.set(isEmpty)
    }

    open fun getAccentColor(): Int {
        return mAccentColor
    }

    open fun getAppColor(): Int {
        return mAppColor
    }

    open fun getAppColorString(): String {
        return mAppColorString
    }

    fun getUserId(): Int {
        return getDataManager().getUserId()
    }

    fun getPurchaseToken():String {
        return getDataManager().getPurchaseToken()
    }

    fun setPurchaseToken(purchaseToken: String) {
        getDataManager().setPurchaseToken(purchaseToken)
    }

    fun getOrderId():String {
        return getDataManager().getOrderId()
    }

    fun setOrderId(orderId: String) {
        getDataManager().setOrderId(orderId)
    }

    fun getSchoolId(): Long {
        return getDataManager().getSchoolId()
    }

    fun setSchoolId(schoolId: Long) {
        getDataManager().setSchoolId(schoolId)
    }

    fun getPrivacyPolicyURL(): String {
        return getDataManager().getPrivacyPolicyURL()
    }

    fun getFirstName(): String {
        return getDataManager().getFirstName()
    }

    fun getLastName(): String {
        return getDataManager().getLastName()
    }

    fun getMediaUrl(): String {
        return getDataManager().getMediaUrl()
    }

    fun getUserProfileImage(): String {
        return getDataManager().getUserProfileImage()
    }

    fun getTermsOfServicesURL(): String {
        return getDataManager().getTermsOfServicesURL()
    }


    fun getAboutURL(): String {
        return getDataManager().getAboutURL()
    }

    fun getAndroidHealthLastSyncDateInSeconds(): Long {
        return getDataManager().getAndroidAppInstallDateInSeconds()
//        if (getDataManager().getAndroidHealthLastSyncDateInSeconds() == 0.toLong())
//            Instant.now().epochSecond
//        else

    }

    fun setAndroidHealthLastSyncDateInSeconds(seconds: Long) {
        getDataManager().setAndroidAppInstallDateInSeconds(seconds)
    }

    fun getAndroidHealthSyncData(): String {
        return getDataManager().getAndroidHealthSyncData()
    }

    fun setAndroidHealthSyncData(data: String) {
        getDataManager().setAndroidHealthSyncData(data)
    }

    fun getFAQURL(): String {
        return getDataManager().getFAQURL()
    }

    fun getContinuousToken(): String? {
        return getDataManager().getContinuousToken()
    }

    fun isNotContinuousToken(): Boolean {
        return getDataManager().getContinuousToken()
            ?.isEmpty() == true || getDataManager().getContinuousToken()
            ?.compareTo("NoMoreRecords") == 0
    }

    fun setContinuousToken(continuousToken: String?) {
        getDataManager().setContinuousToken(continuousToken)
    }

    open val user = ObservableField<UserData>()

    fun getUserLiveData(): LiveData<UserData> {
        return getDataManager().getUserLiveData()
    }

    open fun getIsForcefullyAppUpdateDownload(): ObservableBoolean? {
        return isForcefullyAppUpdateDownload
    }

    open fun setIsForcefullyAppUpdateDownload(isForcefullyAppUpdateDownload: Boolean) {
        this.isForcefullyAppUpdateDownload.set(isForcefullyAppUpdateDownload)
    }

    open fun getForcefullyAppUpdateDownloadMessage(): ObservableField<String?>? {
        return forcefullyAppUpdateDownloadMessage
    }

    open fun getForcefullyAppURL(): ObservableField<String?>? {
        return forcefullyAppURL
    }

    open fun setForcefullyAppUpdateDownloadMessage(forcefullyAppUpdateDownloadMessage: String?) {
        this.forcefullyAppUpdateDownloadMessage.set(forcefullyAppUpdateDownloadMessage)
    }

    open fun setForcefullyAppURL(forcefullyAppURL: String?) {
        this.forcefullyAppURL.set(forcefullyAppURL)
    }

    var currentLat = ObservableField<Double>(0.0)
    var currentLng = ObservableField<Double>(0.0)
//    private var currentLat: Double = 0.0
//
//    fun getLatitude(): Double {
//        return currentLat
//    }
//
//    fun setCurrentLat(lat: Double) {
//        if (lat != 0.0) {
//            this.currentLat = lat
//            getDataManager().setLatitude(lat = lat.toFloat())
//        }
//    }

//    private var currentLng: Double = 0.0
//
//    fun getLongitude(): Double {
//        return currentLng
//    }
//
//    fun setCurrentLng(lat: Double) {
//        if (lat != 0.0) {
//            this.currentLng = lat
//            getDataManager().setLongitude(lng = lat.toFloat())
//        }
//    }

    fun getLastLat(): Double {
        return getDataManager().getLatitude().toDouble()
    }

    fun getLastLng(): Double {
        return getDataManager().getLongitude().toDouble()
    }

    fun setAccessToken(accessToken: String) {
        getDataManager().setAccessToken(accessToken = accessToken)
    }

    fun getAccessToken(): String {
        return getDataManager().getAccessToken()
    }

    fun setLoginEmail(email: String) {
        getDataManager().setLoginEmail(email)
    }

    fun getLoginEmail(): String {
        return getDataManager().getLoginEmail()
    }

    fun setLoginPassword(password: String) {
        getDataManager().setLoginPassword(password)
    }

    fun getLoginPassword(): String {
        return getDataManager().getLoginPassword()
    }

    fun setAccessTokenExpire(accessTokenExpire: String) {
        getDataManager().setAccessTokenExpire(accessTokenExpire = accessTokenExpire)
    }

    fun getAccessTokenExpire(): String {
        return getDataManager().getAccessTokenExpire()
    }

    fun setVolunteerName(volunteerName: String) {
        getDataManager().setFirstName(firstName = volunteerName)
    }

    fun setVolunteerLastName(volunteerLastName: String) {
        getDataManager().setLastName(lastName = volunteerLastName)
    }
    fun saveAccessToken(token: String) {
        dataManager.setAccessToken(token)
    }

    fun setUserLoggedIn(isLoggedIn: Boolean) {
        dataManager.setUserLoggedIn(isLoggedIn)
    }

    fun setVolunteerConfig(volunteerConfig: String) {
        getDataManager().setMediaUrl(userMediaBaseURL = volunteerConfig)
    }

    fun setVolunteerImg(volunteerImg: String) {
        getDataManager().setUserProfileImage(imageUrl = volunteerImg)
    }

    fun getVolunteerName(): String {
        return getDataManager().getFirstName()
    }

    fun getVolunteerEmail(): String {
        return getDataManager().getEmailId()
    }

    fun getVolunteerLastName(): String {
        return getDataManager().getLastName()
    }

    fun getVolunteerConfig(): String {
        return getDataManager().getMediaUrl()
    }

    fun getVolunteerImg(): String {
        return getDataManager().getUserProfileImage()
    }

    fun setVolunteerEmail(emailId: String) {
        getDataManager().setEmailId(emailId = emailId)
    }

    fun getMobileNumber(): String {
        return getDataManager().getEmailId()
    }


    fun setDeviceId(deviceId: String) {
        getDataManager().setDeviceId(deviceId = deviceId)
    }

    fun getDeviceId(): String {
        return getDataManager().getDeviceId()
    }

    fun setCurrentLiveAppVersion(version: Int) {
        getDataManager().setCurrentLiveAppVersion(version = version)
    }

    fun getCurrentLiveAppVersion(): Int {
        return getDataManager().getCurrentLiveAppVersion()
    }

    fun setTokenExpiresOn(millis: Long) {
        getDataManager().setTokenExpiresOn(millis = millis)
    }

    fun getTokenExpiresOn(): Long {
        return getDataManager().getTokenExpiresOn()
    }

    fun clearData(): Completable {
        return getDataManager().clearData()
    }

    private fun clearAllData() {
        val disposable = getDataManager().clearAllData()
            .subscribeOn(getScheduleProvider().io())
            .observeOn(getScheduleProvider().ui())
            .subscribe {
                getNavigator()?.logoutSuccess()
            }
        getCompositeDisposable().add(disposable)
    }

    fun setNotificationSoundState(isChecked: Boolean) {
        getDataManager().setNotificationSoundState(isChecked)
    }

    fun getNotificationSoundState(): Boolean {
        return getDataManager().getNotificationSoundState()
    }

    fun setNotificationVibrationState(isChecked: Boolean) {
        getDataManager().setNotificationVibrationState(isChecked)
    }

    fun getNotificationVibrationState(): Boolean {
        return getDataManager().getNotificationVibrationState()
    }

    fun saveIsAppTutorialDone(isDone: Boolean) {
        getDataManager().saveIsAppTutorialDone(isDone = isDone)
    }

    fun getIsAppTutorialDone(): Boolean {
        return getDataManager().getIsAppTutorialDone()
    }

    fun saveIsWearableDeviceSkip(isSkip: Boolean) {
        getDataManager().saveIsWearableDeviceSkip(isSkip = isSkip)
    }

    fun getIsWearableDeviceSkip(): Boolean {
        return getDataManager().getIsWearableDeviceSkip()
    }

    fun saveIsOpenFromNotification(isOpen: Boolean) {
        getDataManager().saveIsOpenFromNotification(isOpen = isOpen)
    }

    fun getIsOpenFromNotification(): Boolean {
        return getDataManager().getIsOpenFromNotification()
    }

    fun saveIsNewNotification(isNewNotification: Boolean) {
        getDataManager().saveIsNewNotification(isNewNotification = isNewNotification)
    }

    fun getIIsNewNotification(): Boolean {
        return getDataManager().getIsNewNotification()
    }

    fun saveIsLevelUp(isLevelUp: Boolean) {
        getDataManager().saveIsLevelUp(isLevelUp = isLevelUp)
    }

    fun getIsLevelUp(): Boolean {
        return getDataManager().getIsLevelUp()
    }

    fun saveLevelUpData(levelUpData: String) {
        getDataManager().saveLevelUpData(levelUpData = levelUpData)
    }

    fun getLevelUpData(): String {
        return getDataManager().getLevelUpData()
    }

    fun setUnreadNotificationCount(count: Int) {
        getDataManager().setUnreadNotificationCount(count = count)
    }

    fun getUnreadNotificationCount(): Int {
        return getDataManager().getUnreadNotificationCount()
    }


    fun getGenderList(): List<CommonKeyValue> {
        val list = ArrayList<CommonKeyValue>()
        list.add(CommonKeyValue(text = AppConstants.GENDER.MALE.name, value = AppConstants.GENDER.MALE.type))
        list.add(CommonKeyValue(text = AppConstants.GENDER.FEMALE.name, value = AppConstants.GENDER.FEMALE.type))
        list.add(CommonKeyValue(text = AppConstants.GENDER.OTHER.name, value = AppConstants.GENDER.OTHER.type))
        return list;
    }

    fun getLanguageList(): List<CommonKeyValue> {
        val list = ArrayList<CommonKeyValue>()
        list.add(CommonKeyValue(text = "English", value = "English"))
        list.add(CommonKeyValue(text = "Hindi", value = "Hindi"))
        list.add(CommonKeyValue(text = "Gujarati", value = "Gujarati"))
        return list;
    }
    fun getCountryList(): List<CommonKeyValue> {
        val list = ArrayList<CommonKeyValue>()
        list.add(CommonKeyValue(text = "India", value = "India"))
        list.add(CommonKeyValue(text = "US", value = "US"))
        list.add(CommonKeyValue(text = "Europe", value = "Europe"))
        return list;
    }
//    fun getCountry() {
////        getNavigator()?.showLoading()
//        val disposable: Disposable = getDataManager()
//            .getDistrict()
//            .subscribeOn(schedulerProvider.io())
//            .observeOn(schedulerProvider.ui())
//            .subscribe({ response ->
//                if (response.isSuccess()) {
//                    districtDataList.set(response.data)
//                    getNavigator()?.districtFetchSuccess(response.data)
//                }
//            }, { throwable ->
////                getNavigator()?.hideLoading()
//                getNavigator()?.handleError(throwable)
//            })
//        mCompositeDisposable.add(disposable)
//    }

    fun getAllDropdown() {
        getNavigator()?.showLoading()
//        val disposable: Disposable = getDataManager()
//            .getAllDropdown()
//            .subscribeOn(schedulerProvider.io())
//            .observeOn(schedulerProvider.ui())
//            .subscribe({ response ->
//                getNavigator()?.hideLoading()
//                if (response.isSuccess()) {
//                    getNavigator()?.dropdownFetchSuccess(response.data)
//                }
//                getNavigator()?.districtFetchSuccess(response.data)
//            }, { throwable ->
//                getNavigator()?.hideLoading()
//                getNavigator()?.handleError(throwable)
//            })
//        mCompositeDisposable.add(disposable)
    }

    fun uploadFile(
        file: File,
        isAadharCard: Boolean,
    ) {
        getNavigator()?.log("uploadFile>> ${file.name} isAadharCard = $isAadharCard")
        getNavigator()?.showLoading()
        val disposable: Disposable = getDataManager()
            .uploadFile(file = file, isAadharCard = isAadharCard)
            .subscribeOn(schedulerProvider.io())
            .observeOn(schedulerProvider.ui())
            .subscribe({ response ->
                getNavigator()?.log("uploadFile response>>> ${Gson().toJson(response)}")
                getNavigator()?.hideLoading()
                if (response.isSuccess()) {
                    getNavigator()?.onImageUploadSuccess(response.data.filename)
                } else {
                    getNavigator()?.showMessage(response.getMessage())
                }
            }, { throwable ->
                getNavigator()?.hideLoading()
                getNavigator()?.handleError(throwable)
            })
        mCompositeDisposable.add(disposable)
    }

    fun sendMessage(sendMessageRequest: SendMessageRequest, userData: UserData? = null) {
        getNavigator()?.showLoading()
        getNavigator()?.log(
            "SendMessageRequest request>>> $sendMessageRequest"
        )
        val disposable: Disposable =
            getDataManager().sendMessage(sendMessageRequest).subscribeOn(schedulerProvider.io())
                .observeOn(schedulerProvider.ui()).subscribe({ response ->
                    getNavigator()?.hideLoading()
                    if (response != null) {
                        getNavigator()?.log(
                            "SendMessage response>>> ${
                                Gson().toJson(
                                    response
                                )
                            }"
                        )
                        if (response.isSuccess()) {
                            getNavigator()?.sendHiMessageSuccess(
                                response.response,
                                userData
                            )
//                        getNavigator()?.navigateToNextScreen()
                        } else {
                            getNavigator()?.showMessage(response.getMessage())
                        }
                    }
                }, { throwable ->
                    getNavigator()?.hideLoading()
                    getNavigator()?.handleError(throwable)
                })
        mCompositeDisposable.add(disposable)
    }
}