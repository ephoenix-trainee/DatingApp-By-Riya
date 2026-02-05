package com.dating.data.model.intro

import android.net.Uri
import com.google.gson.annotations.SerializedName
import java.io.Serializable

data class LikeInfo(
    @field:SerializedName("name")
    var name: String?,

    @field:SerializedName("profile")
    var profile: Int?,

    @field:SerializedName("msgicon")
    var msgicon: Int?,

    @field:SerializedName("videocallicon")
    var videocallicon: Int?,






) : Serializable