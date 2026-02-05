package com.dating.data.model.intro.response

import androidx.room.Entity
import androidx.room.Ignore
import androidx.room.PrimaryKey
import com.dating.utils.AppConstants
import com.google.gson.annotations.SerializedName
import java.io.Serializable

@Entity(tableName = "User")
data class UserData(
    @PrimaryKey
    @field:SerializedName("id")
    var id: Int? = 0,
    @field:SerializedName("name")
    var name: String? = "",
    @field:SerializedName("email")
    var email: String? = "",
    @field:SerializedName("otp")
    var otp: Int? = 0,
    @field:SerializedName("otp_valid")
    var otpValid: String? = "",
    @field:SerializedName("is_verified")
    var verified: Int? = 0,
    @field:SerializedName("device_id")
    var deviceId: String? = "",
    @field:SerializedName("device_type")
    var deviceType: Int? = 0,
    @field:SerializedName("role")
    var role: String? = "",
    @field:SerializedName("is_adminadded")
    var adminAdded: Int? = 0,
    @field:SerializedName("status")
    var status: Int? = 0,
    @field:SerializedName("gender")
    var gender: String? = "",
    @field:SerializedName("social_token")
    var socialToken: String? = null,
    @field:SerializedName("signup_type")
    var signupType: String? = "",
    @field:SerializedName("profile_pic")
    var profilePic: String? = null,
    @field:SerializedName("profile_pic_url")
    var profilePicUrl: String? = null,
    @field:SerializedName("birth_date")
    var birthDate: String? = "",
    @field:SerializedName("age")
    var age: Int? = 0,
    @field:SerializedName("is_online")
    var online: Int? = 0,
    @field:SerializedName("about")
    var about: String? = "",
    @field:SerializedName("country")
    var country: String? = "",
    @field:SerializedName("per_minute_gems")
    var perMinuteGems: String? = "",
    @field:SerializedName("language")
    var language: String? = "",
    @field:SerializedName("tags")
    var tags: String? = "",
    @field:SerializedName("created_at")
    var createdAt: String? = "",
    @field:SerializedName("updated_at")
    var updatedAt: String? = "",
    @field:SerializedName("access_token")
    var accessToken: String? = "",
    @field:SerializedName("subscription_plan")
    var subscriptionPlan: Int? = 0,
    @field:SerializedName("subscription_status")
    var subscriptionStatus: Int? = 0,
    @field:SerializedName("subscription_from")
    var subscriptionFrom: String? = "",
    @field:SerializedName("subscription_to")
    var subscriptionTo: String? = "",
    @field:SerializedName("total_gems")
    var totalGems: Int? = 0,
    @Ignore
    @SerializedName("myLikesCount")
    var myLikesCount: Int? = 0,
    @Ignore
    @SerializedName("likesMeCount")
    var likesMeCount: Int? = 0,
    @Ignore
    @SerializedName("videoItem")
    var videoItem: Video? = null,
    @Ignore
    @SerializedName("get_other_photos")
    var getOtherPhotos: List<OtherPhoto>? = ArrayList(),
    @Ignore
    @SerializedName("is_liked")
    var liked: Boolean? = false
//            List<LikeData>? = ArrayList(),
) : Serializable {
    fun tagList(): List<Tags> = tags?.split(",")?.map { Tags(it) } ?: emptyList()
    fun languageList(): List<Languages> = language?.split(",")?.map { Languages(it) } ?: emptyList()
    fun isGenderMale(): Boolean = gender == AppConstants.GENDER.MALE.name
    fun isOnline(): Boolean = online == 1
}