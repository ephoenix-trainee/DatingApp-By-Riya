package com.dating.data.remote

import android.annotation.SuppressLint
import androidx.lifecycle.MutableLiveData
import com.androidnetworking.common.Priority
import com.androidnetworking.error.ANError
import com.androidnetworking.interfaces.OkHttpResponseAndStringRequestListener
import com.dating.data.local.pref.PreferencesHelper
import com.dating.data.model.BaseResponse
import com.dating.data.model.block.BlockedUserListResponse
import com.dating.data.model.chat.ChatListRequest
import com.dating.data.model.chat.ReadMessageRequest
import com.dating.data.model.chat.SendMessageRequest
import com.dating.data.model.chat.call.CallHistoryResponse
import com.dating.data.model.chat.response.ChatListResponse
import com.dating.data.model.chat.response.SendMessageResponse
import com.dating.data.model.favourite.FavouriteListResponse
import com.dating.data.model.fileupload.UploadFileResponse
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
import com.dating.data.model.lookup.DistrictResponse
import com.dating.data.model.lookup.DropdownResponse
import com.dating.data.model.lookup.request.BlockRequest
import com.dating.data.model.product.ProductListResponse
import com.dating.data.model.transaction.TransactionCreateRequest
import com.dating.data.model.transaction.TransactionCreateResponse
import com.dating.data.model.transaction.TransactionListResponse
import com.dating.data.model.user.UserResponse
import com.dating.utils.CommonUtils
import com.rx2androidnetworking.Rx2ANRequest
import com.rx2androidnetworking.Rx2AndroidNetworking
import io.reactivex.Single
import okhttp3.Response
import java.io.File
import javax.inject.Inject
import javax.inject.Singleton


@Singleton
class AppApiHelper @Inject constructor(
    val mApiHeader: ApiHeader,
    val preferencesHelper: PreferencesHelper,
) : ApiHelper {

    private val isDeleteActivityDone = MutableLiveData(false)
    override fun getIsDeleteActivityDone(): MutableLiveData<Boolean?> = isDeleteActivityDone
    override fun setIsDeleteActivityDone(isDone: Boolean?) {
        isDeleteActivityDone.value = isDone
    }

//    override fun getAppConfigAPI(): Single<AppConfigResponse> {
//        val rxRequest: Rx2ANRequest.GetRequestBuilder =
//            Rx2AndroidNetworking.get(ApiEndPoint.ENDPOINT_APP_CONFIG)
//
//        return rxRequest.build().getObjectSingle(AppConfigResponse::class.java)
//    }

    private fun saveContinuousTokenForLoadMore(rxRequest: Rx2ANRequest.GetRequestBuilder) {
        rxRequest.build()
            .getAsOkHttpResponseAndString(object : OkHttpResponseAndStringRequestListener {
                override fun onResponse(okHttpResponse: Response?, response: String?) {
                    CommonUtils.log(
                        " HEADERS continuationToken>>> ${
                            okHttpResponse?.headers()?.get("continuationToken")
                        }"
                    )
                    okHttpResponse?.headers()?.get("continuationToken")
                        ?.let { preferencesHelper.setContinuousToken(it) }
                }

                override fun onError(anError: ANError) {
                    // error handling
                }
            })
    }

    /*LOOKUP*/
    override fun getDistrict(): Single<DistrictResponse> {
        val rxRequest: Rx2ANRequest.GetRequestBuilder =
            Rx2AndroidNetworking.get(ApiEndPoint.ENDPOINT_GET_ALL_DISTRICT)
                .addHeaders(mApiHeader.getApiHeader())

        return rxRequest.build().getObjectSingle(DistrictResponse::class.java)
    }

    override fun getBlock(districtId: Long): Single<BlockResponse> {
        val rxRequest: Rx2ANRequest.PostRequestBuilder =
            Rx2AndroidNetworking.post(ApiEndPoint.ENDPOINT_GET_BLOCK_BY_DISTRICT_ID)
                .addHeaders(mApiHeader.getApiHeader())
                .addApplicationJsonBody(BlockRequest(districtID = districtId))
        return rxRequest.build().getObjectSingle(BlockResponse::class.java)
    }

    override fun getCluster(): Single<ClusterResponse> {
        val rxRequest: Rx2ANRequest.GetRequestBuilder =
            Rx2AndroidNetworking.get(ApiEndPoint.ENDPOINT_GET_CLUSTER)
                .addHeaders(mApiHeader.getApiHeader())

        return rxRequest.build().getObjectSingle(ClusterResponse::class.java)
    }

    override fun getAllDropdown(): Single<DropdownResponse> {
        val rxRequest: Rx2ANRequest.GetRequestBuilder =
            Rx2AndroidNetworking.get(ApiEndPoint.ENDPOINT_GET_ALL_DISTRICT)
                .addHeaders(mApiHeader.getApiHeader())

        return rxRequest.build().getObjectSingle(DropdownResponse::class.java)
    }

    override fun getActivityTypesAPI(): Single<ActivityTypesResponse> {
        val rxRequest: Rx2ANRequest.GetRequestBuilder =
            Rx2AndroidNetworking.get(ApiEndPoint.ENDPOINT_GET_ALL_DISTRICT)
                .addHeaders(mApiHeader.getApiHeader())

        return rxRequest.build().getObjectSingle(ActivityTypesResponse::class.java)
    }

    override fun config(): Single<ConfigResponse> {
        val rxRequest: Rx2ANRequest.GetRequestBuilder =
            Rx2AndroidNetworking.get(ApiEndPoint.ENDPOINT_CONFIG)
                .addHeaders(mApiHeader.getApiHeader())

        return rxRequest.build().getObjectSingle(ConfigResponse::class.java)
    }

    override fun guestUser(): Single<LoginResponse> {
        val rxRequest: Rx2ANRequest.GetRequestBuilder =
            Rx2AndroidNetworking.get(ApiEndPoint.GUEST_LOGIN)
                .addHeaders(mApiHeader.getApiHeader())

        return rxRequest.build().getObjectSingle(LoginResponse::class.java)
    }

    override fun login(loginRequest: LoginRequest): Single<LoginResponse> {
        val rxRequest: Rx2ANRequest.PostRequestBuilder =
            Rx2AndroidNetworking.post(ApiEndPoint.ENDPOINT_LOGIN)
                .addHeaders(mApiHeader.getApiHeader()).addApplicationJsonBody(loginRequest)
        return rxRequest.build().getObjectSingle(LoginResponse::class.java)
    }
    override fun loginNew(
        request: LoginNewRequest
    ): Single<LoginNewResponse> {

        val rxRequest: Rx2ANRequest.PostRequestBuilder =
            Rx2AndroidNetworking.post(ApiEndPoint.ENDPOINT_LOGIN_NEW)
                .addHeaders(mApiHeader.getApiHeader())
                .addApplicationJsonBody(request)

        return rxRequest.build().getObjectSingle(LoginNewResponse::class.java)
    }
    override fun signUp(
        request: SignUpRequest
    ): Single<SignUpResponse> {

        val rxRequest: Rx2ANRequest.PostRequestBuilder =
            Rx2AndroidNetworking.post(ApiEndPoint.ENDPOINT_SIGN_UP_NEW) // new endpoint
                .addHeaders(mApiHeader.getApiHeader())
                .addApplicationJsonBody(request)

        return rxRequest.build().getObjectSingle(SignUpResponse::class.java)
    }




    override fun signup(signUpRequest: SignUpRequest): Single<LoginResponse> {
        val rxRequest: Rx2ANRequest.PostRequestBuilder =
            Rx2AndroidNetworking.post(ApiEndPoint.ENDPOINT_SIGNUP)
                .addHeaders(mApiHeader.getApiHeader()).addApplicationJsonBody(signUpRequest)
        return rxRequest.build().getObjectSingle(LoginResponse::class.java)
    }

    override fun signupVerifyOtp(signUpVerifyOtpRequest: SignUpVerifyOtpRequest): Single<SignUpVerifyOtpResponse> {
        val rxRequest: Rx2ANRequest.PostRequestBuilder =
            Rx2AndroidNetworking.post(ApiEndPoint.ENDPOINT_SIGNUP_VERIFY_OTP)
                .addHeaders(mApiHeader.getApiHeader())
                .addApplicationJsonBody(signUpVerifyOtpRequest)
        return rxRequest.build().getObjectSingle(SignUpVerifyOtpResponse::class.java)
    }

    override fun forgetPassword(forgetPasswordRequest: ForgetPasswordRequest): Single<ForgetPasswordResponseData> {
        val rxRequest: Rx2ANRequest.PostRequestBuilder =
            Rx2AndroidNetworking.post(ApiEndPoint.ENDPOINT_FORGET_PASSWORD)
                .addHeaders(mApiHeader.getApiHeader()).addApplicationJsonBody(forgetPasswordRequest)
        return rxRequest.build().getObjectSingle(ForgetPasswordResponseData::class.java)
    }

    override fun forgetPasswordVerifyOtp(mobileOtpVerifyRequest: MobileOtpVerifyRequest): Single<VerifyOtpResponseData> {
        val rxRequest: Rx2ANRequest.PostRequestBuilder =
            Rx2AndroidNetworking.post(ApiEndPoint.ENDPOINT_FORGET_PASSWORD_VERIFY_OTP)
                .addHeaders(mApiHeader.getApiHeader())
                .addApplicationJsonBody(mobileOtpVerifyRequest)
        return rxRequest.build().getObjectSingle(VerifyOtpResponseData::class.java)
    }

    override fun setPassword(setPasswordRequest: SetPasswordRequest): Single<BaseResponse> {
        val rxRequest: Rx2ANRequest.PostRequestBuilder =
            Rx2AndroidNetworking.post(ApiEndPoint.ENDPOINT_SET_PASSWORD)
                .addHeaders(mApiHeader.getApiHeader()).addApplicationJsonBody(setPasswordRequest)
        return rxRequest.build().getObjectSingle(BaseResponse::class.java)
    }

    override fun userList(userListRequest: UserListRequest): Single<UserListResponse> {
        val rxRequest: Rx2ANRequest.GetRequestBuilder =
            Rx2AndroidNetworking.get(ApiEndPoint.ENDPOINT_USER_LIST)
                .addHeaders(mApiHeader.getApiHeader())
                .addQueryParameter(userListRequest)

        return rxRequest.build().getObjectSingle(UserListResponse::class.java)
    }

    override fun profile(profileRequest: ProfileRequest?): Single<ProfileResponse> {
        val rxRequest: Rx2ANRequest.GetRequestBuilder =
            Rx2AndroidNetworking.get(ApiEndPoint.ENDPOINT_PROFILE)
                .addHeaders(mApiHeader.getApiHeader())
        profileRequest?.let {
            rxRequest.addQueryParameter(profileRequest)
        }

        return rxRequest.build().getObjectSingle(ProfileResponse::class.java)
    }

    override fun profileUpdate(profileUpdateRequest: ProfileUpdateRequest): Single<ProfileUpdateResponse> {
        val rxRequest: Rx2ANRequest.PostRequestBuilder =
            Rx2AndroidNetworking.post(ApiEndPoint.ENDPOINT_PROFILE_UPDATE)
                .addHeaders(mApiHeader.getApiHeader()).addApplicationJsonBody(profileUpdateRequest)
        return rxRequest.build().getObjectSingle(ProfileUpdateResponse::class.java)
    }

    override fun chatList(chatListRequest: ChatListRequest): Single<ChatListResponse> {
        val rxRequest: Rx2ANRequest.GetRequestBuilder =
            Rx2AndroidNetworking.get(ApiEndPoint.ENDPOINT_CHAT_LIST)
                .addHeaders(mApiHeader.getApiHeader())
                .addQueryParameter(chatListRequest)

        return rxRequest.build().getObjectSingle(ChatListResponse::class.java)
    }

    override fun callHistory(): Single<CallHistoryResponse> {
        val rxRequest: Rx2ANRequest.GetRequestBuilder =
            Rx2AndroidNetworking.get(ApiEndPoint.ENDPOINT_CALL_HISTORY_LIST)
                .addHeaders(mApiHeader.getApiHeader())

        return rxRequest.build().getObjectSingle(CallHistoryResponse::class.java)
    }

    override fun favouriteList(): Single<FavouriteListResponse> {
        val rxRequest: Rx2ANRequest.GetRequestBuilder =
            Rx2AndroidNetworking.get(ApiEndPoint.ENDPOINT_FAVOURITE_LIST)
                .addHeaders(mApiHeader.getApiHeader())

        return rxRequest.build().getObjectSingle(FavouriteListResponse::class.java)
    }

    override fun productList(): Single<ProductListResponse> {
        val rxRequest: Rx2ANRequest.GetRequestBuilder =
            Rx2AndroidNetworking.get(ApiEndPoint.ENDPOINT_PRODUCT_LIST)
                .addHeaders(mApiHeader.getApiHeader())

        return rxRequest.build().getObjectSingle(ProductListResponse::class.java)
    }

    override fun likedMeList(): Single<FavouriteListResponse> {
        val rxRequest: Rx2ANRequest.GetRequestBuilder =
            Rx2AndroidNetworking.get(ApiEndPoint.ENDPOINT_LIKED_ME_LIST)
                .addHeaders(mApiHeader.getApiHeader())

        return rxRequest.build().getObjectSingle(FavouriteListResponse::class.java)
    }

    override fun addToFav(addToFavouriteRequest: AddToFavouriteRequest): Single<BaseResponse> {
        val rxRequest: Rx2ANRequest.PostRequestBuilder =
            Rx2AndroidNetworking.post(ApiEndPoint.ENDPOINT_ADD_TO_FAV)
                .addHeaders(mApiHeader.getApiHeader())
                .addApplicationJsonBody(addToFavouriteRequest)
        return rxRequest.build().getObjectSingle(BaseResponse::class.java)
    }


    override fun removeToFav(removeToFavouriteRequest: RemoveToFavouriteRequest): Single<BaseResponse> {
        val rxRequest: Rx2ANRequest.PostRequestBuilder =
            Rx2AndroidNetworking.post(ApiEndPoint.ENDPOINT_REMOVE_TO_FAV)
                .addHeaders(mApiHeader.getApiHeader())
                .addApplicationJsonBody(removeToFavouriteRequest)
        return rxRequest.build().getObjectSingle(BaseResponse::class.java)
    }

    override fun sendMessage(sendMessageRequest: SendMessageRequest): Single<SendMessageResponse> {
        val rxRequest: Rx2ANRequest.PostRequestBuilder =
            Rx2AndroidNetworking.post(ApiEndPoint.ENDPOINT_SEND_MESSAGE)
                .addHeaders(mApiHeader.getApiHeader())
                .addApplicationJsonBody(sendMessageRequest)
        return rxRequest.build().getObjectSingle(SendMessageResponse::class.java)
    }

    override fun readMessage(readMessageRequest: ReadMessageRequest): Single<SendMessageResponse> {
        val rxRequest: Rx2ANRequest.PostRequestBuilder =
            Rx2AndroidNetworking.post(ApiEndPoint.ENDPOINT_READ_MESSAGE)
                .addHeaders(mApiHeader.getApiHeader())
                .addApplicationJsonBody(readMessageRequest)
        return rxRequest.build().getObjectSingle(SendMessageResponse::class.java)
    }

    override fun feedback(feedbackRequest: FeedbackRequest): Single<FeedbackResponse> {
        val rxRequest: Rx2ANRequest.PostRequestBuilder =
            Rx2AndroidNetworking.post(ApiEndPoint.ENDPOINT_FEEDBACK)
                .addHeaders(mApiHeader.getApiHeader())
                .addApplicationJsonBody(feedbackRequest)
        return rxRequest.build().getObjectSingle(FeedbackResponse::class.java)
    }

    override fun deleteImage(imageDeleteRequest: ImageDeleteRequest): Single<BaseResponse> {
        val rxRequest: Rx2ANRequest.PostRequestBuilder =
            Rx2AndroidNetworking.post(ApiEndPoint.ENDPOINT_DELETE_IMAGE)
                .addHeaders(mApiHeader.getApiHeader())
                .addApplicationJsonBody(imageDeleteRequest)
        return rxRequest.build().getObjectSingle(BaseResponse::class.java)
    }

    override fun deleteAccount(): Single<BaseResponse> {
        val rxRequest: Rx2ANRequest.PostRequestBuilder =
            Rx2AndroidNetworking.post(ApiEndPoint.ENDPOINT_DELETE_ACCOUNT)
                .addHeaders(mApiHeader.getApiHeader())
        return rxRequest.build().getObjectSingle(BaseResponse::class.java)
    }

    override fun userBlock(userBlockRequest : UserBlockRequest): Single<BaseResponse> {
        val rxRequest: Rx2ANRequest.PostRequestBuilder =
            Rx2AndroidNetworking.post(ApiEndPoint.ENDPOINT_USER_BLOCK)
                .addHeaders(mApiHeader.getApiHeader())
                .addApplicationJsonBody(userBlockRequest)
        return rxRequest.build().getObjectSingle(BaseResponse::class.java)
    }

    override fun userUnBlock(userUnBlockRequest : UserUnBlockRequest): Single<BaseResponse> {
        val rxRequest: Rx2ANRequest.PostRequestBuilder =
            Rx2AndroidNetworking.post(ApiEndPoint.ENDPOINT_USER_UNBLOCK)
                .addHeaders(mApiHeader.getApiHeader())
                .addApplicationJsonBody(userUnBlockRequest)
        return rxRequest.build().getObjectSingle(BaseResponse::class.java)
    }

    override fun blockedUserList(): Single<BlockedUserListResponse> {
        val rxRequest: Rx2ANRequest.GetRequestBuilder =
            Rx2AndroidNetworking.get(ApiEndPoint.ENDPOINT_BLOCKED_USER_LIST)
                .addHeaders(mApiHeader.getApiHeader())

        return rxRequest.build().getObjectSingle(BlockedUserListResponse::class.java)
    }

    override fun createVideoHistory(createVideoHistoryRequest : CreateVideoHistoryRequest): Single<CreateVideoHistoryResponse> {
        val rxRequest: Rx2ANRequest.PostRequestBuilder =
            Rx2AndroidNetworking.post(ApiEndPoint.ENDPOINT_CREATE_VIDEO_HISTORY)
                .addHeaders(mApiHeader.getApiHeader())
                .addApplicationJsonBody(createVideoHistoryRequest)
        return rxRequest.build().getObjectSingle(CreateVideoHistoryResponse::class.java)
    }

    override fun checkCallAvailable(checkCallAvailableRequest : CheckCallAvailableRequest): Single<CheckCallAvailabiltyResponse> {
        val rxRequest: Rx2ANRequest.PostRequestBuilder =
            Rx2AndroidNetworking.post(ApiEndPoint.ENDPOINT_CHECK_CALL_AVAILABLE)
                .addHeaders(mApiHeader.getApiHeader())
                .addApplicationJsonBody(checkCallAvailableRequest)
        return rxRequest.build().getObjectSingle(CheckCallAvailabiltyResponse::class.java)
    }

    override fun userSetting(): Single<UserSettingResponse> {
        val rxRequest: Rx2ANRequest.GetRequestBuilder =
            Rx2AndroidNetworking.get(ApiEndPoint.ENDPOINT_USER_SETTING)
                .addHeaders(mApiHeader.getApiHeader())

        return rxRequest.build().getObjectSingle(UserSettingResponse::class.java)
    }

    override fun userSettingSave(userSettingSaveRequest : UserSettingSaveRequest): Single<UserSettingSaveResponse> {
        val rxRequest: Rx2ANRequest.PostRequestBuilder =
            Rx2AndroidNetworking.post(ApiEndPoint.ENDPOINT_USER_SETTING_SAVE)
                .addHeaders(mApiHeader.getApiHeader())
                .addApplicationJsonBody(userSettingSaveRequest)
        return rxRequest.build().getObjectSingle(UserSettingSaveResponse::class.java)
    }

    override fun transactionCreate(transactionCreateRequest : TransactionCreateRequest): Single<TransactionCreateResponse> {
        val rxRequest: Rx2ANRequest.PostRequestBuilder =
            Rx2AndroidNetworking.post(ApiEndPoint.ENDPOINT_TRANSACTION_CREATE)
                .addHeaders(mApiHeader.getApiHeader())
                .addApplicationJsonBody(transactionCreateRequest)
        return rxRequest.build().getObjectSingle(TransactionCreateResponse::class.java)
    }

    override fun transactionList(): Single<TransactionListResponse> {
        val rxRequest: Rx2ANRequest.GetRequestBuilder =
            Rx2AndroidNetworking.get(ApiEndPoint.ENDPOINT_TRANSACTION_LIST)
                .addHeaders(mApiHeader.getApiHeader())

        return rxRequest.build().getObjectSingle(TransactionListResponse::class.java)
    }

    override fun transactionVerify(transactionVerifyRequest: TransactionVerifyRequest): Single<TransactionVerifyResponse> {
        val rxRequest: Rx2ANRequest.PostRequestBuilder =
            Rx2AndroidNetworking.post(ApiEndPoint.ENDPOINT_TRANSACTION_VERIFY)
                .addHeaders(mApiHeader.getApiHeader())
                .addApplicationJsonBody(transactionVerifyRequest)
        return rxRequest.build().getObjectSingle(TransactionVerifyResponse::class.java)
    }

    override fun uploadFile(
        file: File?, isAadharCard: Boolean
    ): Single<UploadFileResponse> {
        val rxRequest: Rx2ANRequest.MultiPartBuilder =
            Rx2AndroidNetworking.upload(ApiEndPoint.ENDPOINT_UPLOAD_FILE)
                .addHeaders(mApiHeader.getApiHeader())
                //.addMultipartParameter(uploadAadharRequest)
                .setPriority(Priority.HIGH)
        if (file != null) {
            rxRequest.addMultipartFile("file", file)
//            if (isAadharCard) {
//            } else {
//                rxRequest.addMultipartFile("MemberPhoto", file)
//            }
        }
        return rxRequest.build().getObjectSingle(UploadFileResponse::class.java)
    }

    override fun uploadImages(file: List<File>?): Single<BaseResponse> {
        val rxRequest: Rx2ANRequest.MultiPartBuilder =
            Rx2AndroidNetworking.upload(ApiEndPoint.ENDPOINT_UPLOAD_IMAGE)
                .addHeaders(mApiHeader.getApiHeader())
                //.addMultipartParameter(uploadAadharRequest)
                .setPriority(Priority.HIGH)
        if (file != null) {
            rxRequest.addMultipartFileList("file", file)
        }
        return rxRequest.build().getObjectSingle(BaseResponse::class.java)
    }


    /*USER*/
    override fun validateUser(): Single<UserResponse> {
        val rxRequest: Rx2ANRequest.GetRequestBuilder =
            Rx2AndroidNetworking.get(ApiEndPoint.ENDPOINT_GET_ALL_DISTRICT)
                .addHeaders(mApiHeader.getApiHeader())

        return rxRequest.build().getObjectSingle(UserResponse::class.java)
    }

}