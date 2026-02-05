package com.dating.data.model.intro

import com.dating.utils.AppConstants
import com.google.gson.annotations.SerializedName
import java.io.Serializable

data class CheckCallAvailableRequest(

    @field:SerializedName("video_owner_id")
    var videoOwnerId: String? = "",

) : Serializable