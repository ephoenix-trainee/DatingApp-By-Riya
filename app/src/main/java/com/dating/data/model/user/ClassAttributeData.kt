package com.dating.data.model.user

import com.google.gson.annotations.SerializedName

data class ClassAttributeData(
    @SerializedName("id") val id: String,
    @SerializedName("classValue") var classValue: String? = "",
)
