package com.dating.data.model.intro.response

import com.google.gson.annotations.SerializedName

data class PageLink(
    @SerializedName("url")
    var url: String? = null,

    @SerializedName("label")
    var label: String? = "",

    @SerializedName("active")
    var active: Boolean? = false
)