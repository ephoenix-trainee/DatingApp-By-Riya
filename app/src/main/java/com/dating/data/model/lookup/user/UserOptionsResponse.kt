package com.dating.data.model.lookup.user

import com.dating.data.model.BaseResponse
import com.google.gson.annotations.SerializedName

class UserOptionsResponse : BaseResponse() {
    @SerializedName("data")
    var data: List<UserOptionsResponseData>? = null
}