package com.dating.data.model.chat

import com.google.gson.annotations.SerializedName
import java.io.Serializable

data class ChatListRequest(
//    @field:SerializedName("limit")
//    var limit: String = "",
    @field:SerializedName("to_id")
    var to_id: Int? = null
) : Serializable