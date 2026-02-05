package com.dating.data.model.lookup

import com.dating.data.model.BaseResponse
import com.google.gson.annotations.SerializedName

class DropdownResponse : BaseResponse() {
    @SerializedName("data")
    var data: DropdownResponseData = DropdownResponseData()
}