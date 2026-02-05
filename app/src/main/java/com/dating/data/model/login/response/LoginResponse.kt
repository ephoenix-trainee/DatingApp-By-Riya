package com.dating.data.model.login.response

import com.dating.data.model.BaseResponse
import com.dating.data.model.intro.response.UserData
import com.google.gson.annotations.SerializedName

class LoginResponse : BaseResponse() {
    @SerializedName("response")
    var data: UserData = UserData()
}