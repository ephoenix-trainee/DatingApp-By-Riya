package com.dating.data.model.intro.response

import com.dating.data.model.BaseResponse
import com.google.gson.annotations.SerializedName

class FeedbackResponse : BaseResponse() {
    @SerializedName("response")
    var response: FeedbackResponseData = FeedbackResponseData()
}