package com.dating.data.model.intro

import android.net.Uri
import com.google.gson.annotations.SerializedName
import java.io.Serializable

data class ActivityPhotos(
    @field:SerializedName("id")
    var id: Int,
    @field:SerializedName("url")
    var url: String?,
    @field:SerializedName("name")
    var name: String? = null,
    @field:SerializedName("uri")
    var uri: Uri?,

    @field:SerializedName("isSelected")
    var isSelected: Boolean = false,
) : Serializable