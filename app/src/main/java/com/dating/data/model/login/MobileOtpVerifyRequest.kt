package com.dating.data.model.login

import com.google.gson.annotations.SerializedName
import java.io.Serializable

data class MobileOtpVerifyRequest(
    @field:SerializedName("otp")
    var otp: String = "",

    @field:SerializedName("email")
    var email: String = "",

) : Serializable