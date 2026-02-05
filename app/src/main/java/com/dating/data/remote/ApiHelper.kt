package com.dating.data.remote

import androidx.lifecycle.MutableLiveData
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
import com.dating.data.model.product.ProductListResponse
import com.dating.data.model.transaction.TransactionCreateRequest
import com.dating.data.model.transaction.TransactionCreateResponse
import com.dating.data.model.transaction.TransactionListResponse
import com.dating.data.model.user.UserResponse
import io.reactivex.Single
import java.io.File

interface ApiHelper {
//    fun getAppConfigAPI(): Single<AppConfigResponse>

    fun getIsDeleteActivityDone(): MutableLiveData<Boolean?>
    fun setIsDeleteActivityDone(isDone: Boolean?)

    fun validateUser(): Single<UserResponse>

    /*LOOKUP*/
    fun getDistrict(): Single<DistrictResponse>
    fun getBlock(districtId: Long): Single<BlockResponse>
    fun getCluster(): Single<ClusterResponse>

    fun getAllDropdown(): Single<DropdownResponse>
    fun getActivityTypesAPI(): Single<ActivityTypesResponse>

    fun config(): Single<ConfigResponse>
    fun guestUser(): Single<LoginResponse>
    fun login(loginRequest: LoginRequest): Single<LoginResponse>
    fun loginNew(
        request: LoginNewRequest
    ): Single<LoginNewResponse>
    fun signUp(request: SignUpRequest): Single<SignUpResponse> // new



    fun signup(signUpRequest: SignUpRequest): Single<LoginResponse>
    fun signupVerifyOtp(signUpVerifyOtpRequest: SignUpVerifyOtpRequest): Single<SignUpVerifyOtpResponse>
    fun forgetPassword(forgetPasswordRequest: ForgetPasswordRequest): Single<ForgetPasswordResponseData>
    fun forgetPasswordVerifyOtp(mobileOtpVerifyRequest: MobileOtpVerifyRequest): Single<VerifyOtpResponseData>
    fun setPassword(setPasswordRequest: SetPasswordRequest): Single<BaseResponse>
    fun profile(profileRequest: ProfileRequest? = null): Single<ProfileResponse>
    fun profileUpdate(profileUpdateRequest: ProfileUpdateRequest): Single<ProfileUpdateResponse>
    fun userList(userListRequest: UserListRequest): Single<UserListResponse>
    fun chatList(chatListRequest: ChatListRequest): Single<ChatListResponse>
    fun callHistory(): Single<CallHistoryResponse>
    fun favouriteList(): Single<FavouriteListResponse>
    fun likedMeList(): Single<FavouriteListResponse>
    fun productList(): Single<ProductListResponse>
    fun addToFav(addToFavouriteRequest: AddToFavouriteRequest): Single<BaseResponse>
    fun removeToFav(removeToFavouriteRequest: RemoveToFavouriteRequest): Single<BaseResponse>
    fun sendMessage(sendMessageRequest: SendMessageRequest): Single<SendMessageResponse>
    fun readMessage(readMessageRequest: ReadMessageRequest): Single<SendMessageResponse>
    fun feedback(feedbackRequest: FeedbackRequest): Single<FeedbackResponse>
    fun deleteImage(imageDeleteRequest: ImageDeleteRequest): Single<BaseResponse>
    fun deleteAccount(): Single<BaseResponse>
    fun userBlock(userBlockRequest: UserBlockRequest): Single<BaseResponse>
    fun userUnBlock(userUnBlockRequest: UserUnBlockRequest): Single<BaseResponse>
    fun blockedUserList(): Single<BlockedUserListResponse>
    fun createVideoHistory(createVideoHistoryRequest : CreateVideoHistoryRequest): Single<CreateVideoHistoryResponse>
    fun checkCallAvailable(checkCallAvailableRequest: CheckCallAvailableRequest): Single<CheckCallAvailabiltyResponse>
    fun userSetting(): Single<UserSettingResponse>
    fun userSettingSave(userSettingSaveRequest: UserSettingSaveRequest): Single<UserSettingSaveResponse>
    fun transactionList(): Single<TransactionListResponse>
    fun transactionCreate(transactionCreateRequest: TransactionCreateRequest): Single<TransactionCreateResponse>
    fun transactionVerify(transactionVerifyRequest: TransactionVerifyRequest): Single<TransactionVerifyResponse>
    fun uploadFile(
        file: File?,
        isAadharCard: Boolean
    ): Single<UploadFileResponse>

    fun uploadImages(
        file: List<File>?
    ): Single<BaseResponse>

}
