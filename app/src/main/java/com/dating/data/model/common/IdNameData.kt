package com.dating.data.model.common

import android.graphics.drawable.Drawable
import com.dating.data.model.lookup.user.SubSectionData
import com.google.gson.annotations.SerializedName
import java.io.Serializable

data class IdNameData(
    @field:SerializedName("key")
    var key: String = "",
    @field:SerializedName("value")
    var value: String = "",
    @field:SerializedName("icon")
    var icon: Drawable? = null,
    @field:SerializedName("isSelected")
    var isSelected: Boolean = false,
    @field:SerializedName("isShowForward")
    var isShowForward: Boolean = false,
    @field:SerializedName("descriptions")
    var descriptions: String = "",
) : Serializable {
    constructor() : this(
        key = "",
        value = "",
        icon = null,
        isSelected = false,
        isShowForward = false
    )
    fun toSubSectionData() = SubSectionData(key,value,descriptions,isSelected)
}