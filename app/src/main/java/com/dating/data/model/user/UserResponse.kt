package com.dating.data.model.user

import com.dating.data.model.BaseResponse
import com.google.gson.annotations.SerializedName

class UserResponse : BaseResponse() {
    @SerializedName("data")
    var data: User? = null
}