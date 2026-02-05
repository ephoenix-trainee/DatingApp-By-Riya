package com.dating.data.model.lookup

import com.dating.data.model.BaseResponse
import com.google.gson.annotations.SerializedName

class DistrictResponse : BaseResponse() {
    @SerializedName("data")
    var data: List<DistrictData> = ArrayList()
}