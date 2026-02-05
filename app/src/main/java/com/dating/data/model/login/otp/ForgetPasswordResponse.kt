package com.dating.data.model.login.otp

import com.dating.data.model.BaseResponse
import com.google.gson.annotations.SerializedName

class ForgetPasswordResponse : BaseResponse() {

    @SerializedName("data")
    var data: ForgetPasswordResponseData = ForgetPasswordResponseData()
}