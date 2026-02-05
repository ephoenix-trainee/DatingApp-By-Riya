package com.dating.data.model.intro.response

import com.google.gson.annotations.SerializedName
import java.io.Serializable

data class VideoData(
    @SerializedName("id")
    val id: Int? = 0,

    @SerializedName("user_id")
    val userId: Int? = 0,

    @SerializedName("video_type")
    val videoType: String? = "",

    @SerializedName("access_type")
    val accessType: String? = "",

    @SerializedName("name")
    val name: String? = "",

    @SerializedName("created_at")
    val createdAt: String? = "",

    @SerializedName("updated_at")
    val updatedAt: String? = "",

    @SerializedName("video_url")
    val videoUrl: String? = "",

    @SerializedName("get_user")
    val userData: UserData? = null,
    ) : Serializable {

}





