package com.dating.data.model.login

import com.google.gson.annotations.SerializedName
import java.io.Serializable

data class SetPasswordRequest(
    @field:SerializedName("email")
    var email: String = "",

    @field:SerializedName("password")
    var password: String = "",


    ) : Serializable