package com.dating.data.model.chat.call


import com.dating.data.model.intro.response.UserData
import com.dating.data.model.intro.response.VideoData
import com.dating.utils.DateTimeUtils
import com.google.gson.annotations.SerializedName
import java.io.Serializable

data class CallHistoryItem(
    @SerializedName("id") var id: Int? = null,
    @SerializedName("user_id") var userId: Int? = null,
    @SerializedName("user_videos_id") var userVideosId: Int? = null,
    @SerializedName("created_at") var createdAt: String? = null,
    @SerializedName("updated_at") var updatedAt: String? = null,
    @SerializedName("get_video") var getVideo: VideoData? = VideoData(),
    @SerializedName("get_user") var getUserData: UserData? = UserData()
) : Serializable {
    fun getDate() = "[Video] " + createdAt?.let {
        DateTimeUtils.getDateFromServerDateFormatToTODateFormat(
            it, DateTimeUtils.dateFormatYYYY_MM_DD_HH_MM
        )
    }
}
