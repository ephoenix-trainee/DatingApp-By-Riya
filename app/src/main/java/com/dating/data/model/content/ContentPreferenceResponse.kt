package com.dating.data.model.content

import com.dating.data.model.BaseResponse
import com.google.gson.annotations.SerializedName

class ContentPreferenceResponse : BaseResponse() {
    @SerializedName("data")
    var data: ContentPreferenceResponseData? = null
}