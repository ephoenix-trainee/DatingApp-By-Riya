package com.dating.data.model.login.mobile

import com.google.gson.annotations.SerializedName

class VerifyMobileResponseData {
    @SerializedName("otpToken")
    var otpToken: String? = ""
}