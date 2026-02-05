package com.dating.data.model.intro

import com.google.gson.annotations.SerializedName

data class ImageDeleteRequest(
    @field:SerializedName("image_name")
    var imageName: String?,
)