package com.dating.data.model.login.otp

import com.dating.data.model.BaseResponse
import com.google.gson.annotations.SerializedName

class VerifyOtpResponse : BaseResponse() {
    @SerializedName("data")
    var data: VerifyOtpResponseData = VerifyOtpResponseData()
}