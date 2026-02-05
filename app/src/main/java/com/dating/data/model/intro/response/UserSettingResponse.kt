package com.dating.data.model.intro.response

import com.dating.data.model.BaseResponse
import com.google.gson.annotations.SerializedName

class UserSettingResponse : BaseResponse() {
    @SerializedName("response")
    var response: UserSettingResponseData? = UserSettingResponseData()
}