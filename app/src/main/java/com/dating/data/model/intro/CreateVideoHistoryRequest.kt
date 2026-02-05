package com.dating.data.model.intro

import com.dating.utils.AppConstants
import com.google.gson.annotations.SerializedName
import java.io.Serializable

data class CreateVideoHistoryRequest(

    @field:SerializedName("user_videos_id")
    var userVideoId: String? = "",

    @field:SerializedName("video_owner_id")
    var videoOwnerId: String? = "",

    ) : Serializable