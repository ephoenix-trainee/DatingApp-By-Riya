package com.dating.data.model.lookup

import com.google.gson.annotations.SerializedName
import java.io.Serializable

data class CommonKeyValue(
    @field:SerializedName("text")
    var text: String,
    @field:SerializedName("value")
    var value: String = "",
    @field:SerializedName("icon")
    var icon: String? = null,
    @field:SerializedName("isSelected")
    var isSelected: Boolean = false,
//    @field:SerializedName("descriptions")
//    var descriptions: String = "",
) : Serializable