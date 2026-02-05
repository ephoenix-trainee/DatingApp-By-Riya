package com.dating.data.model.login.mobile

import com.dating.data.model.BaseResponse
import com.google.gson.annotations.SerializedName

class VerifyMobileResponse : BaseResponse() {
    @SerializedName("data")
    var data: VerifyMobileResponseData = VerifyMobileResponseData()
}