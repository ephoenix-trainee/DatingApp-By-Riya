package com.dating.data.model.login.response

import com.google.gson.annotations.SerializedName

class SignUpVerifyOtpResponseData {
    @SerializedName("id")
    var userID: Int? = 0

    @SerializedName("name")
    var name: String? = ""

    @SerializedName("email")
    var email: String? = ""

    @SerializedName("otp")
    var otp: Int? = 0

    @SerializedName("otp_valid")
    var otpValid: String? = ""

    @SerializedName("is_verified")
    var isVerified: Int? = 0

    @SerializedName("device_id")
    var deviceId: String? = ""

    @SerializedName("device_type")
    var deviceType: Int? = 0

    @SerializedName("role")
    var role: String? = ""

    @SerializedName("is_adminadded")
    var isAdminAdded: Int? = 0

    @SerializedName("status")
    var status: Int? = 0

    @SerializedName("gender")
    var gender: String? = ""

    @SerializedName("social_token")
    var socialToken: String? = null

    @SerializedName("signup_type")
    var signupType: String? = ""

    @SerializedName("profile_pic")
    var profilePic: String? = null

    @SerializedName("birth_date")
    var birthDate: String? = ""

    @SerializedName("age")
    var age: String? = ""

    @SerializedName("is_online")
    var online: Int? = 0

    @SerializedName("about")
    var about: String? = ""

    @SerializedName("country")
    var country: String? = ""

    @SerializedName("language")
    var language: String? = null

    @SerializedName("tags")
    var tags: String? = null

    @SerializedName("created_at")
    var createdAt: String? = ""

    @SerializedName("updated_at")
    var updatedAt: String? = ""
}