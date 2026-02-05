package com.dating.data.model.login.response

import com.dating.data.model.BaseResponse
import com.google.gson.annotations.SerializedName

class ConfigResponse : BaseResponse() {
    @SerializedName("response")
    var response: ConfigResponseData = ConfigResponseData()
}