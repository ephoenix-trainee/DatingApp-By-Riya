package com.dating.data.model.chat

import com.google.gson.annotations.SerializedName
import java.io.Serializable

data class SendMessageRequest(
    @field:SerializedName("to_id")
    var toId: Int?,

    @field:SerializedName("message")
    var message: String? = "",

) : Serializable