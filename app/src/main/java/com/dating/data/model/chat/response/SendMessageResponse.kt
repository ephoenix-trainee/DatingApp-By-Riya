package com.dating.data.model.chat.response

import com.dating.data.model.BaseResponse
import com.google.gson.annotations.SerializedName

class SendMessageResponse : BaseResponse() {

    @SerializedName("response")
    var response: SendMessageResponseData = SendMessageResponseData()

}