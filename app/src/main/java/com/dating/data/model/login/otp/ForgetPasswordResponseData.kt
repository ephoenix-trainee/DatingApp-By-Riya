package com.dating.data.model.login.otp

import com.dating.data.model.BaseResponse
import com.google.gson.annotations.SerializedName

class ForgetPasswordResponseData : BaseResponse() {
    @SerializedName("user_email")
    var email: String? = ""
}