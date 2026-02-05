package com.dating.data.model.transaction

import com.dating.data.model.BaseResponse
import com.google.gson.annotations.SerializedName

class TransactionListResponse : BaseResponse() {
    @SerializedName("response")
    var response: List<Transaction>? = ArrayList()
}