package com.dating.data.model.intro

import com.google.gson.annotations.SerializedName
import java.io.Serializable

data class DependentModel(
    @SerializedName("headMemberId")
    var headMemberId: Long = 0,
    @SerializedName("lastName")
    var lastName: String = "",
    @SerializedName("middlename")
    var middlename: String = ""
) : Serializable