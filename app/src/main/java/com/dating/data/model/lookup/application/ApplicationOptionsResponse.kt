package com.dating.data.model.lookup.application

import com.dating.data.model.BaseResponse
import com.google.gson.annotations.SerializedName

class ApplicationOptionsResponse : BaseResponse() {
    @SerializedName("data")
    var data: ApplicationOptionsData = ApplicationOptionsData()
}