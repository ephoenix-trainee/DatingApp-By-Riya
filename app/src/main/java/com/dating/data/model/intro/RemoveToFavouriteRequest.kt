package com.dating.data.model.intro

import android.net.Uri
import com.google.gson.annotations.SerializedName
import java.io.Serializable

data class RemoveToFavouriteRequest(
    @field:SerializedName("to_id")
    var toId: String?,

    ) : Serializable