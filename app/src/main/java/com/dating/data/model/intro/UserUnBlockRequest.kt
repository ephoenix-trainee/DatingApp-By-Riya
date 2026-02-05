package com.dating.data.model.intro

import com.google.gson.annotations.SerializedName
import java.io.Serializable

data class UserUnBlockRequest(

    @field:SerializedName("to_id")
    var userId: String?,

): Serializable