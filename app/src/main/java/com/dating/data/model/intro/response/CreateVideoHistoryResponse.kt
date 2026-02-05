package com.dating.data.model.intro.response

import com.dating.data.model.BaseResponse
import com.google.gson.annotations.SerializedName

class CreateVideoHistoryResponse : BaseResponse() {
    @SerializedName("response")
    var response: CreateVideoHistoryResponseData = CreateVideoHistoryResponseData()
//    var response: CreateVideoHistoryResponseData = CallHistoryItem()
}