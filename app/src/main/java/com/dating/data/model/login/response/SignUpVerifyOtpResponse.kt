package com.dating.data.model.login.response

import com.dating.data.model.BaseResponse
import com.google.gson.annotations.SerializedName

class SignUpVerifyOtpResponse : BaseResponse() {
    @SerializedName("response")
    var data: SignUpVerifyOtpResponseData = SignUpVerifyOtpResponseData()

    @SerializedName("access_token")
    var accessToken: String? = null

    @SerializedName("success")
    var success: Int? = 0


}