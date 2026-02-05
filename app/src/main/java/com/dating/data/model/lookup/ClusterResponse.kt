package com.dating.data.model.lookup

import com.dating.data.model.BaseResponse
import com.google.gson.annotations.SerializedName

class ClusterResponse : BaseResponse() {
    @SerializedName("data")
    var data: List<ClusterData> = ArrayList()
}