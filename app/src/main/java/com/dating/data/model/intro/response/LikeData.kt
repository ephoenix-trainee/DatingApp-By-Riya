package com.dating.data.model.intro.response

import com.dating.DatingApp
import com.dating.utils.AppConstants
import com.google.gson.annotations.SerializedName
import java.io.Serializable

data class LikeData(
    @SerializedName("id")
    var id: Int? = 0,

    @SerializedName("from_id")
    var fromId: Int? = 0,

    @SerializedName("to_id")
    var toId: Int? = 0,

    @SerializedName("created_at")
    var createdAt: String? = "",

    @SerializedName("updated_at")
    var updatedAt: String? = "",

): Serializable





