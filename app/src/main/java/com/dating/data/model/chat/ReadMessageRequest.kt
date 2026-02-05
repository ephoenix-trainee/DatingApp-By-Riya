package com.dating.data.model.chat

import com.google.gson.annotations.SerializedName
import java.io.Serializable

data class ReadMessageRequest(
    @field:SerializedName("id")
    var id: Int?,

) : Serializable