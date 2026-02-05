package com.dating.data.model.favourite

import com.dating.data.model.BaseResponse
import com.dating.data.model.intro.response.UserData
import com.google.gson.annotations.SerializedName

class FavouriteListResponse : BaseResponse() {
    @SerializedName("response")
    var response: List<UserData>? = ArrayList()
}