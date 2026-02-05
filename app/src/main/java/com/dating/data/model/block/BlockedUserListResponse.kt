package com.dating.data.model.block

import com.dating.data.model.BaseResponse
import com.dating.data.model.intro.response.UserData
import com.google.gson.annotations.SerializedName

class BlockedUserListResponse : BaseResponse() {
    @SerializedName("response")
    var response: List<UserData>? = ArrayList()
}