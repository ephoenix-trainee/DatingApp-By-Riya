package com.dating.data.model.login

import com.google.gson.annotations.SerializedName
import java.io.Serializable

data class ForgetPasswordRequest(
    @field:SerializedName("email")
    var email: String = "",
) : Serializable