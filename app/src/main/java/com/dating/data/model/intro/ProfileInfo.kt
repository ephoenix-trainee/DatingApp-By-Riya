package com.dating.data.model.intro

import android.net.Uri
import com.google.gson.annotations.SerializedName
import java.io.Serializable

data class ProfileInfo(
    @field:SerializedName("img")
    var img: String?,

    @field:SerializedName("language")
    var language: String?,

    @field:SerializedName("tags")
    var tags: String?,






) : Serializable