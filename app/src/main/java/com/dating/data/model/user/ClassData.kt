package com.dating.data.model.user

import com.google.gson.annotations.SerializedName
import java.io.Serializable

data class ClassData(
    @SerializedName("id")
    val id: Int,

    @SerializedName("className")
    val className: String,

    @SerializedName("registration")
    val registration: String? = "",

    @SerializedName("attendance")
    val attendance: String? = "",

    @SerializedName("attributeDataListList")
    var attributeDataList: List<ClassAttributeData>? = null,

    ) : Serializable

