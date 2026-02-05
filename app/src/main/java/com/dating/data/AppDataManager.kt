package com.dating.data

import android.content.Context
import android.content.pm.PackageInfo
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import com.dating.R
import com.dating.data.local.db.DbHelper
import com.dating.data.local.pref.PreferencesHelper
import com.dating.data.model.BaseResponse
import com.dating.data.model.appconfig.AppConfig
import com.dating.data.model.block.BlockedUserListResponse
import com.dating.data.model.chat.ChatListRequest
import com.dating.data.model.chat.ReadMessageRequest
import com.dating.data.model.chat.SendMessageRequest
import com.dating.data.model.chat.call.CallHistoryResponse
import com.dating.data.model.chat.response.ChatListResponse
import com.dating.data.model.chat.response.SendMessageResponse
import com.dating.data.model.favourite.FavouriteListResponse
import com.dating.data.model.fileupload.UploadFileResponse
import com.dating.data.model.home.ActivityTypes
import com.dating.data.model.intro.AddToFavouriteRequest
import com.dating.data.model.intro.CheckCallAvailableRequest
import com.dating.data.model.intro.CreateVideoHistoryRequest
import com.dating.data.model.intro.FeedbackRequest
import com.dating.data.model.intro.ImageDeleteRequest
import com.dating.data.model.intro.RemoveToFavouriteRequest
import com.dating.data.model.intro.TransactionVerifyRequest
import com.dating.data.model.intro.UserBlockRequest
import com.dating.data.model.intro.UserListRequest
import com.dating.data.model.intro.UserSettingSaveRequest
import com.dating.data.model.intro.UserUnBlockRequest
import com.dating.data.model.intro.response.CheckCallAvailabiltyResponse
import com.dating.data.model.intro.response.CreateVideoHistoryResponse
import com.dating.data.model.intro.response.FeedbackResponse
import com.dating.data.model.intro.response.TransactionVerifyResponse
import com.dating.data.model.intro.response.UserData
import com.dating.data.model.intro.response.UserListResponse
import com.dating.data.model.intro.response.UserSettingResponse
import com.dating.data.model.intro.response.UserSettingSaveResponse
import com.dating.data.model.login.ForgetPasswordRequest
import com.dating.data.model.login.LoginNewRequest
import com.dating.data.model.login.LoginRequest
import com.dating.data.model.login.MobileOtpVerifyRequest
import com.dating.data.model.login.ProfileRequest
import com.dating.data.model.login.ProfileUpdateRequest
import com.dating.data.model.login.SetPasswordRequest
import com.dating.data.model.login.SignUpRequest
import com.dating.data.model.login.SignUpVerifyOtpRequest
import com.dating.data.model.login.otp.ForgetPasswordResponseData
import com.dating.data.model.login.otp.VerifyOtpResponseData
import com.dating.data.model.login.response.ConfigResponse
import com.dating.data.model.login.response.LoginNewResponse
import com.dating.data.model.login.response.LoginResponse
import com.dating.data.model.login.response.ProfileResponse
import com.dating.data.model.login.response.ProfileUpdateResponse
import com.dating.data.model.login.response.SignUpResponse
import com.dating.data.model.login.response.SignUpVerifyOtpResponse
import com.dating.data.model.lookup.ActivityTypesResponse
import com.dating.data.model.lookup.BlockResponse
import com.dating.data.model.lookup.ClusterResponse
import com.dating.data.model.lookup.CommonKeyValue
import com.dating.data.model.lookup.DistrictResponse
import com.dating.data.model.lookup.DropdownResponse
import com.dating.data.model.product.ProductListResponse
import com.dating.data.model.transaction.TransactionCreateRequest
import com.dating.data.model.transaction.TransactionCreateResponse
import com.dating.data.model.transaction.TransactionListResponse
import com.dating.data.model.user.UserResponse
import com.dating.data.remote.ApiHelper
import com.google.gson.Gson
import io.reactivex.Completable
import io.reactivex.Single
import java.io.File
import javax.inject.Inject
import javax.inject.Singleton


@Singleton
class AppDataManager @Inject constructor(
    val context: Context,
    val apiHelper: ApiHelper,
    val dbHelper: DbHelper,
    val mPreferencesHelper: PreferencesHelper,
    val gson: Gson,
//    val mAnalyticsLogger: AnalyticsLogger,
) : DataManager {
    override fun getIsDeleteActivityDone(): MutableLiveData<Boolean?> {
        return apiHelper.getIsDeleteActivityDone()
    }
    override fun setUserLoggedIn(isLoggedIn: Boolean) {
        if (isLoggedIn) {
            setAccessToken(getAccessToken())
        } else {
            clearAllPrefs().subscribe()
        }
    }

    override fun setIsDeleteActivityDone(isDone: Boolean?) {
        apiHelper.setIsDeleteActivityDone(isDone)
    }

    override fun validateUser(): Single<UserResponse> {
        return apiHelper.validateUser()
    }

    override fun getDistrict(): Single<DistrictResponse> {
        return apiHelper.getDistrict()
    }

    override fun getBlock(districtId: Long): Single<BlockResponse> {
        return apiHelper.getBlock(districtId)
    }

    override fun getCluster(): Single<ClusterResponse> {
        return apiHelper.getCluster()
    }

    override fun getAllDropdown(): Single<DropdownResponse> {
        return apiHelper.getAllDropdown()
    }

    override fun getActivityTypesAPI(): Single<ActivityTypesResponse> {
        return apiHelper.getActivityTypesAPI()
    }

    override fun config(): Single<ConfigResponse> {
        return apiHelper.config()
    }

    override fun guestUser(): Single<LoginResponse> {
        return apiHelper.guestUser()
    }

    override fun login(loginRequest: LoginRequest): Single<LoginResponse> {
        return apiHelper.login(loginRequest).flatMap label@{ response: LoginResponse ->
            if (response.isSuccess())
                response.data?.let { saveUser(it) }
            return@label Single.just(response)
        }
//        return apiHelper.login(loginRequest)
    }
    override fun loginNew(
        request: LoginNewRequest
    ): Single<LoginNewResponse> {
        return apiHelper.loginNew(request)
    }
    override fun signUp(request: SignUpRequest): Single<SignUpResponse> {
        return apiHelper.signUp(request)
    }


    override fun getGenderList(): List<CommonKeyValue> {
        return listOf(
            CommonKeyValue("Male", "Male"),
            CommonKeyValue("Female", "Female"),
            CommonKeyValue("Other", "Other")
        )
    }
    override fun signup(signUpRequest: SignUpRequest): Single<LoginResponse> {
        return apiHelper.signup(signUpRequest).flatMap label@{ response: LoginResponse ->
            if (response.isSuccess())
                response.data?.let { saveUser(it) }
            return@label Single.just(response)
        }
    }

    override fun signupVerifyOtp(signUpVerifyOtpRequest: SignUpVerifyOtpRequest): Single<SignUpVerifyOtpResponse> {
        return apiHelper.signupVerifyOtp(signUpVerifyOtpRequest)
    }

    override fun forgetPassword(forgetPasswordRequest: ForgetPasswordRequest): Single<ForgetPasswordResponseData> {
        return apiHelper.forgetPassword(forgetPasswordRequest)
    }

    override fun forgetPasswordVerifyOtp(mobileOtpVerifyRequest: MobileOtpVerifyRequest): Single<VerifyOtpResponseData> {
        return apiHelper.forgetPasswordVerifyOtp(mobileOtpVerifyRequest)
    }

    override fun setPassword(setPasswordRequest: SetPasswordRequest): Single<BaseResponse> {
        return apiHelper.setPassword(setPasswordRequest)
    }

    override fun profile(profileRequest: ProfileRequest?): Single<ProfileResponse> {
        return apiHelper.profile(profileRequest)
    }

    override fun profileUpdate(profileUpdateRequest: ProfileUpdateRequest): Single<ProfileUpdateResponse> {
        return apiHelper.profileUpdate(profileUpdateRequest)
    }

    override fun userList(userListRequest: UserListRequest): Single<UserListResponse> {
        return apiHelper.userList(userListRequest)
    }

    override fun chatList(chatListRequest: ChatListRequest): Single<ChatListResponse> {
        return apiHelper.chatList(chatListRequest)
    }

    override fun callHistory(): Single<CallHistoryResponse> {
        return apiHelper.callHistory()
    }

    override fun favouriteList(): Single<FavouriteListResponse> {
        return apiHelper.favouriteList()
    }

    override fun productList(): Single<ProductListResponse> {
        return apiHelper.productList()
    }

    override fun likedMeList(): Single<FavouriteListResponse> {
        return apiHelper.likedMeList()
    }

    override fun addToFav(addToFavouriteRequest: AddToFavouriteRequest): Single<BaseResponse> {
        return apiHelper.addToFav(addToFavouriteRequest)
    }

    override fun removeToFav(removeToFavouriteRequest: RemoveToFavouriteRequest): Single<BaseResponse> {
        return apiHelper.removeToFav(removeToFavouriteRequest)
    }

    override fun sendMessage(sendMessageRequest: SendMessageRequest): Single<SendMessageResponse> {
        return apiHelper.sendMessage(sendMessageRequest)
    }

    override fun readMessage(readMessageRequest : ReadMessageRequest): Single<SendMessageResponse> {
        return apiHelper.readMessage(readMessageRequest)
    }

    override fun feedback(feedbackRequest: FeedbackRequest): Single<FeedbackResponse> {
        return apiHelper.feedback(feedbackRequest)
    }

    override fun deleteImage(imageDeleteRequest: ImageDeleteRequest): Single<BaseResponse> {
        return apiHelper.deleteImage(imageDeleteRequest)
    }

    override fun deleteAccount(): Single<BaseResponse> {
        return apiHelper.deleteAccount()
    }

    override fun userBlock(userBlockRequest: UserBlockRequest): Single<BaseResponse> {
        return apiHelper.userBlock(userBlockRequest)
    }

    override fun userUnBlock(userUnBlockRequest: UserUnBlockRequest): Single<BaseResponse> {
        return apiHelper.userUnBlock(userUnBlockRequest)
    }

    override fun blockedUserList(): Single<BlockedUserListResponse> {
        return apiHelper.blockedUserList()
    }

    override fun createVideoHistory(createVideoHistoryRequest : CreateVideoHistoryRequest): Single<CreateVideoHistoryResponse> {
        return apiHelper.createVideoHistory(createVideoHistoryRequest)
    }

    override fun checkCallAvailable(checkCallAvailableRequest: CheckCallAvailableRequest): Single<CheckCallAvailabiltyResponse> {
        return apiHelper.checkCallAvailable(checkCallAvailableRequest)
    }

    override fun userSetting(): Single<UserSettingResponse> {
        return apiHelper.userSetting()
    }

    override fun userSettingSave(userSettingSaveRequest: UserSettingSaveRequest): Single<UserSettingSaveResponse> {
        return apiHelper.userSettingSave(userSettingSaveRequest)
    }

    override fun transactionList(): Single<TransactionListResponse> {
        return apiHelper.transactionList()
    }

    override fun transactionCreate(transactionCreateRequest: TransactionCreateRequest): Single<TransactionCreateResponse> {
        return apiHelper.transactionCreate(transactionCreateRequest)
    }

    override fun transactionVerify(transactionVerifyRequest: TransactionVerifyRequest): Single<TransactionVerifyResponse> {
        return apiHelper.transactionVerify(transactionVerifyRequest)
    }

    override fun uploadFile(
        file: File?,
        isAadharCard: Boolean
    ): Single<UploadFileResponse> {
        return apiHelper.uploadFile(file, isAadharCard)
    }

    override fun uploadImages(file: List<File>?): Single<BaseResponse> {
        return apiHelper.uploadImages(file)
    }

    // TODO Database
    override fun clearAllData(): Completable {
        return dbHelper.clearAllData().andThen(clearAllPrefs())
    }

//    override fun getAppConfigAPI(): Single<AppConfigResponse> {
//        return apiHelper.getAppConfigAPI()
//            .flatMap label@{ response: AppConfigResponse ->
////                saveAppConfig(response.data)
//                return@label Single.just(response)
//            }
//    }

    override fun getAppConfig(): Single<AppConfig> {
        return dbHelper.getAppConfig()
    }

    override fun saveAppConfig(appConfig: AppConfig) {
        dbHelper.saveAppConfig(appConfig)
    }

    override fun saveActivityTypes(dataList: List<ActivityTypes>) {
        dbHelper.saveActivityTypes(dataList)
    }

    override fun saveActivityType(data: ActivityTypes) {
        dbHelper.saveActivityType(data)
    }

    override fun getActivityTypes(): List<ActivityTypes> {
        return dbHelper.getActivityTypes()
    }

    override fun getActivityTypesCount(): Single<kotlin.Int> {
        return dbHelper.getActivityTypesCount()
    }

    override fun saveUser(user: UserData) {
//        mAnalyticsLogger.setUserId(user.userId)
//        mPreferencesHelper.setUserId(userId = user.userId)
        dbHelper.saveUser(user)
    }

    override fun getUserLiveData(): LiveData<UserData> {
        return dbHelper.getUserLiveData()
    }

//    override fun getUserData(): Single<User> {
//        return dbHelper.getUserData()
//    }

    //TODO Preferences
    override fun getLatitude(): Float {
        return mPreferencesHelper.getLatitude()
    }

    override fun setLatitude(lat: Float) {
        mPreferencesHelper.setLatitude(lat)
    }

    override fun getLongitude(): Float {
        return mPreferencesHelper.getLongitude()
    }

    override fun setLongitude(lng: Float) {
        mPreferencesHelper.setLongitude(lng)
    }

    override fun getDeviceId(): String {
        return mPreferencesHelper.getDeviceId()
    }

    override fun setDeviceId(deviceId: String) {
        mPreferencesHelper.setDeviceId(deviceId)
    }

    override fun getFCMToken(): String {
        return mPreferencesHelper.getFCMToken()
    }

    override fun setFCMToken(fcmToken: String) {
        mPreferencesHelper.setFCMToken(fcmToken)
    }

    override fun getAccessToken(): String {
        return mPreferencesHelper.getAccessToken()
    }

    override fun setAccessToken(accessToken: String) {
        mPreferencesHelper.setAccessToken(accessToken)
    }

    override fun getAccessTokenExpire(): String {
        return mPreferencesHelper.getAccessTokenExpire()
    }

    override fun setAccessTokenExpire(accessTokenExpire: String) {
        mPreferencesHelper.setAccessTokenExpire(accessTokenExpire)
    }

    override fun getLoginEmail(): String {
        return mPreferencesHelper.getLoginEmail()
    }

    override fun setLoginEmail(email: String) {
        mPreferencesHelper.setLoginEmail(email)
    }

    override fun getLoginPassword(): String {
        return mPreferencesHelper.getLoginPassword()
    }

    override fun setLoginPassword(password: String) {
        mPreferencesHelper.setLoginPassword(password)
    }

    override fun getFirstName(): String {
        return mPreferencesHelper.getFirstName()
    }

    override fun setFirstName(firstName: String) {
        mPreferencesHelper.setFirstName(firstName)
    }

    override fun getLastName(): String {
        return mPreferencesHelper.getLastName()
    }

    override fun setLastName(lastName: String) {
        mPreferencesHelper.setLastName(lastName)
    }

    override fun getMediaUrl(): String {
        return mPreferencesHelper.getMediaUrl()
    }

    override fun setMediaUrl(userMediaBaseURL: String) {
        mPreferencesHelper.setMediaUrl(userMediaBaseURL)
    }

    override fun getUserProfileImage(): String {
        return mPreferencesHelper.getUserProfileImage()
    }

    override fun setUserProfileImage(imageUrl: String) {
        mPreferencesHelper.setUserProfileImage(imageUrl)
    }

    override fun getEmailId(): String {
        return mPreferencesHelper.getEmailId()
    }

    override fun setEmailId(emailId: String) {
        mPreferencesHelper.setEmailId(emailId)
    }

    override fun getContinuousToken(): String? {
        return mPreferencesHelper.getContinuousToken()
    }

    override fun setContinuousToken(continuousToken: String?) {
        mPreferencesHelper.setContinuousToken(continuousToken)
    }

    override fun getUserId(): Int {
        return mPreferencesHelper.getUserId()
    }

    override fun setUserId(userId: Int) {
        mPreferencesHelper.setUserId(userId)
    }

    override fun getPurchaseToken(): String {
        return mPreferencesHelper.getPurchaseToken()
    }

    override fun setPurchaseToken(purchaseToken: String) {
        mPreferencesHelper.setPurchaseToken(purchaseToken)
    }

    override fun getOrderId(): String {
        return mPreferencesHelper.getOrderId()
    }

    override fun setOrderId(orderId: String) {
        mPreferencesHelper.setOrderId(orderId)
    }

    override fun getSchoolId(): Long {
        return mPreferencesHelper.getSchoolId()
    }

    override fun setSchoolId(schoolId: Long) {
        mPreferencesHelper.setSchoolId(schoolId)
    }

    override fun getTokenExpiresOn(): Long {
        return mPreferencesHelper.getTokenExpiresOn()
    }

    override fun setTokenExpiresOn(millis: Long) {
        mPreferencesHelper.setTokenExpiresOn(millis)
    }

    override fun getDeviceInfo(): String {
        return mPreferencesHelper.getDeviceInfo()
    }

    override fun saveDeviceInfo(text: String) {
        mPreferencesHelper.saveDeviceInfo(text)
    }

    override fun clearData(): Completable {
        return mPreferencesHelper.clearData()
    }

    override fun clearAllPrefs(): Completable {
        return mPreferencesHelper.clearAllPrefs()
    }

    override fun getAppColor(): kotlin.Int {
        return mPreferencesHelper.getAppColor()
    }

    override fun setAppColor(appColor: kotlin.Int) {
        mPreferencesHelper.setAppColor(appColor)
    }

    override fun getAppColorString(): String {
        return mPreferencesHelper.getAppColorString()
    }

    override fun setAppColorString(appColor: String) {
        mPreferencesHelper.setAppColorString(appColor)
    }

    override fun getAccentColor(): kotlin.Int {
        return mPreferencesHelper.getAccentColor()
    }

    override fun setAccentColor(bgColor: kotlin.Int) {
        mPreferencesHelper.setAccentColor(bgColor)
    }

    override fun getGsonNow(): Gson {
        return gson
    }

    override fun getVersionName(): String {
        val pInfo: PackageInfo =
            context.packageManager.getPackageInfo(context.packageName, 0)
        return context.resources.getString(R.string.app_name) + " v" + pInfo.versionName
    }

    override fun getNotificationSoundState(): Boolean {
        return mPreferencesHelper.getNotificationSoundState()
    }

    override fun setNotificationSoundState(isChecked: Boolean) {
        mPreferencesHelper.setNotificationSoundState(isChecked)
    }

    override fun getNotificationVibrationState(): Boolean {
        return mPreferencesHelper.getNotificationVibrationState()
    }

    override fun setNotificationVibrationState(isChecked: Boolean) {
        mPreferencesHelper.setNotificationVibrationState(isChecked)
    }

    override fun getIsAppTutorialDone(): Boolean {
        return mPreferencesHelper.getIsAppTutorialDone()
    }

    override fun saveIsAppTutorialDone(isDone: Boolean) {
        mPreferencesHelper.saveIsAppTutorialDone(isDone)
    }

    override fun getIsWearableDeviceSkip(): Boolean {
        return mPreferencesHelper.getIsWearableDeviceSkip()
    }

    override fun saveIsWearableDeviceSkip(isSkip: Boolean) {
        mPreferencesHelper.saveIsWearableDeviceSkip(isSkip)
    }

    override fun getIsOpenFromNotification(): Boolean {
        return mPreferencesHelper.getIsOpenFromNotification()
    }

    override fun saveIsOpenFromNotification(isOpen: Boolean) {
        mPreferencesHelper.saveIsOpenFromNotification(isOpen)
    }

    override fun getIsNewNotification(): Boolean {
        return mPreferencesHelper.getIsNewNotification()
    }

    override fun saveIsNewNotification(isNewNotification: Boolean) {
        mPreferencesHelper.saveIsNewNotification(isNewNotification)
    }

    override fun getFCMNotificationCount(): kotlin.Int {
        return mPreferencesHelper.getFCMNotificationCount()
    }

    override fun setFCMNotificationCount(count: kotlin.Int) {
        mPreferencesHelper.setFCMNotificationCount(count)
    }

    override fun getUnreadNotificationCount(): kotlin.Int {
        return mPreferencesHelper.getUnreadNotificationCount()
    }

    override fun setUnreadNotificationCount(count: kotlin.Int) {
        mPreferencesHelper.setUnreadNotificationCount(count)
    }

    override fun getAndroidAppInstallDateInSeconds(): Long {
        return mPreferencesHelper.getAndroidAppInstallDateInSeconds()
    }

    override fun setAndroidAppInstallDateInSeconds(seconds: Long) {
        mPreferencesHelper.setAndroidAppInstallDateInSeconds(seconds)
    }

    override fun getAndroidHealthSyncData(): String {
        return mPreferencesHelper.getAndroidHealthSyncData()
    }

    override fun setAndroidHealthSyncData(data: String) {
        mPreferencesHelper.setAndroidHealthSyncData(data)
    }

    override fun getIsLevelUp(): Boolean {
        return mPreferencesHelper.getIsLevelUp()
    }

    override fun saveIsLevelUp(isLevelUp: Boolean) {
        mPreferencesHelper.saveIsLevelUp(isLevelUp)
    }

    override fun getLevelUpData(): String {
        return mPreferencesHelper.getLevelUpData()
    }

    override fun saveLevelUpData(levelUpData: String) {
        mPreferencesHelper.saveLevelUpData(levelUpData)
    }

    override fun getPrivacyPolicyURL(): String {
        return mPreferencesHelper.getPrivacyPolicyURL()
    }

    override fun savePrivacyPolicyURL(url: String) {
        mPreferencesHelper.savePrivacyPolicyURL(url)
    }

    override fun getTermsOfServicesURL(): String {
        return mPreferencesHelper.getTermsOfServicesURL()
    }

    override fun saveTermsOfServicesURL(url: String) {
        mPreferencesHelper.saveTermsOfServicesURL(url)
    }

    override fun getAboutURL(): String {
        return mPreferencesHelper.getAboutURL()
    }

    override fun saveAboutURL(url: String) {
        mPreferencesHelper.saveAboutURL(url)
    }

    override fun getFAQURL(): String {
        return mPreferencesHelper.getFAQURL()
    }

    override fun saveFAQURL(url: String) {
        mPreferencesHelper.saveFAQURL(url)
    }

    override fun getCurrentLiveAppVersion(): kotlin.Int {
        return mPreferencesHelper.getCurrentLiveAppVersion()
    }

    override fun setCurrentLiveAppVersion(version: kotlin.Int) {
        mPreferencesHelper.setCurrentLiveAppVersion(version)
    }

    override fun isHideConnectDevice(): Boolean {
        return mPreferencesHelper.isHideConnectDevice()
    }

    override fun hideConnectDevice(value: Boolean) {
        mPreferencesHelper.hideConnectDevice(value)
    }

    override fun isHideConnectEmployee(): Boolean {
        return mPreferencesHelper.isHideConnectEmployee()
    }

    override fun hideConnectEmployee(value: Boolean) {
        mPreferencesHelper.hideConnectEmployee(value)
    }
}