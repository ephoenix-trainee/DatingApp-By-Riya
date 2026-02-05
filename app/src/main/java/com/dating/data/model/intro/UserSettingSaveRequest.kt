package com.dating.data.model.intro

import com.google.gson.annotations.SerializedName
import java.io.Serializable

data class UserSettingSaveRequest(

    @field:SerializedName("notification_sound")
    var notificationSound: Int? = null,

    @field:SerializedName("notification_vibration")
    var notificationVibration: Int? = null,

): Serializable