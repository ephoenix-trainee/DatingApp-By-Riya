package com.dating.data.model.login

import com.dating.utils.AppConstants
import com.google.gson.annotations.SerializedName
import java.io.Serializable

data class SignUpRequest(
    @field:SerializedName("email")
    var email: String = "",

    @field:SerializedName("password")
    var password: String? = "",

    @field:SerializedName("name")
    var name: String? = "",

    @field:SerializedName("gender")
    var gender: String? = "",

    @field:SerializedName("birth_date")
    var birthDate: String? = "",

    @field:SerializedName("about")
    var about: String? = "",

    @field:SerializedName("country")
    var country: String? = "",

    @field:SerializedName("deviceId")
    var deviceId: String? = "",

    @field:SerializedName("device_type")
    var deviceType: Int = AppConstants.DEVICE_TYPE_ANDROID_INT,

    @field:SerializedName("social_token")
    var socialToken: String? = "",

    @field:SerializedName("signup_type")
    var signupType: String? = "",
) : Serializable