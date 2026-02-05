package com.dating.data.model.transaction

import com.dating.data.model.BaseResponse
import com.google.gson.annotations.SerializedName

class TransactionCreateResponse : BaseResponse() {
    @SerializedName("response")
    var response: Transaction? = Transaction()
}