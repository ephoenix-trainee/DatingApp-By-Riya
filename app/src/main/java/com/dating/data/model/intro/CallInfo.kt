package com.dating.data.model.intro

import com.google.gson.annotations.SerializedName
import java.io.Serializable

data class CallInfo(
    @field:SerializedName("name")
    var name: String?,

    @field:SerializedName("msg")
    var msg: String?,

    @field:SerializedName("profile")
    var profile: Int?,

    @field:SerializedName("msgindicator")
    var msgindicator: String?,

    @field:SerializedName("lastseen")
    var lastseen: String?,

    @field:SerializedName("activitystatus")
    var activitystatus: Int?,

    @field:SerializedName("callicon")
    var callicon: Int?,






) : Serializable