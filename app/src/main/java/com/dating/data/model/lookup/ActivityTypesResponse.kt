package com.dating.data.model.lookup

import com.dating.data.model.BaseResponse
import com.dating.data.model.home.ActivityTypes
import com.google.gson.annotations.SerializedName

class ActivityTypesResponse : BaseResponse() {
    @SerializedName("data")
    var data: List<ActivityTypes> = ArrayList()
}