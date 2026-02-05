package com.dating.data.model.chat

import com.google.gson.annotations.SerializedName

data class Chat(
    @SerializedName("userName")
    var userName: String? = "",

    @SerializedName("lastMessage")
    var lastMessage: String? = "",

    @SerializedName("timestamp")
    var timestamp: String? = "",

    @SerializedName("profileImageUrl")
    var profileImageUrl: String? = "",
)

