package com.dating.data.model.intro.response

import com.google.gson.annotations.SerializedName
import java.io.Serializable

class UserSettingResponseData {
    @SerializedName("id")
    var id: Int? = 0

    @SerializedName("user_id")
    var userId: Int? = 0

    @SerializedName("notification_sound")
    var notificationSound: Int? = 0

    @SerializedName("notification_vibration")
    var notificationVibration: Int? = 0

    @SerializedName("created_at")
    var createdAt: String? = ""

    @SerializedName("updated_at")
    var updatedAt: String? = ""
}

