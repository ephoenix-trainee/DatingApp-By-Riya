package com.dating.data.model.intro.response

import com.dating.DatingApp
import com.dating.utils.AppConstants
import com.google.gson.annotations.SerializedName

data class Languages(
    @SerializedName("language")
    var language: String? = "",
)

