package com.dating.data.model.chat.response

import com.google.gson.annotations.SerializedName
import java.io.Serializable
data class ChatListUser(
    @SerializedName("id")
    var id: Int? = null,

    @SerializedName("name")
    var name: String? = null,

    @SerializedName("email")
    var email: String? = null,

    @SerializedName("otp")
    var otp: Int? = null,

    @SerializedName("otp_valid")
    var otpValid: String? = null,

    @SerializedName("is_verified")
    var isVerified: Int? = null,

    @SerializedName("device_id")
    var deviceId: String? = null,

    @SerializedName("device_type")
    var deviceType: Int? = null,

    @SerializedName("role")
    var role: String? = null,

    @SerializedName("is_adminadded")
    var isAdminAdded: Int? = null,

    @SerializedName("status")
    var status: Int? = null,

    @SerializedName("gender")
    var gender: String? = null,

    @SerializedName("social_token")
    var socialToken: String? = null,

    @SerializedName("signup_type")
    var signupType: String? = null,

    @SerializedName("profile_pic")
    var profilePic: String? = null,

    @SerializedName("birth_date")
    var birthDate: String? = null,

    @SerializedName("age")
    var age: Int? = null,

    @SerializedName("is_online")
    var online: Int? = 0,

    @SerializedName("about")
    var about: String? = null,

    @SerializedName("country")
    var country: String? = null,

    @SerializedName("language")
    var language: String? = null,

    @SerializedName("tags")
    var tags: String? = null,

    @SerializedName("subscription_plan")
    var subscriptionPlan: Int? = null,

    @SerializedName("subscription_status")
    var subscriptionStatus: Int? = null,

    @SerializedName("subscription_from")
    var subscriptionFrom: String? = null,

    @SerializedName("subscription_to")
    var subscriptionTo: String? = null,

    @SerializedName("total_gems")
    var totalGems: Int? = null,

    @SerializedName("created_at")
    var createdAt: String? = null,

    @SerializedName("updated_at")
    var updatedAt: String? = null,

    @SerializedName("profile_pic_url")
    var profilePicUrl: String? = null
):Serializable{
    fun isOnline(): Boolean = online == 1
}