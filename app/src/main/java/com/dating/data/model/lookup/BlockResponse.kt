package com.dating.data.model.lookup

import com.dating.data.model.BaseResponse
import com.google.gson.annotations.SerializedName

class BlockResponse : BaseResponse() {
    @SerializedName("data")
    var data: List<BlockData> = ArrayList()
}