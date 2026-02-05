package com.dating.data.model.chat.call

import android.telecom.CallScreeningService.CallResponse
import com.dating.data.model.BaseResponse
import com.google.gson.annotations.SerializedName

class CallHistoryResponse : BaseResponse() {
    @SerializedName("response")
    var response: List<CallHistoryItem>? = ArrayList()
}