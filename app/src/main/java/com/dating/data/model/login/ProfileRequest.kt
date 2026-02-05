package com.dating.data.model.login

import com.google.gson.annotations.SerializedName
import java.io.Serializable

data class ProfileRequest(
    @field:SerializedName("user_id")
    var user_id: String = "",


) : Serializable