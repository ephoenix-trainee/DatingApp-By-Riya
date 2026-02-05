package com.dating.data.model.intro

import com.google.gson.annotations.SerializedName
import java.io.Serializable

data class ExploreInfo(
    @field:SerializedName("profile")
    var profile: Int?,

    @field:SerializedName("activitystatus")
    var activitystatus: Int?,

    @field:SerializedName("name")
    var name: String?,

    @field:SerializedName("country_language")
    var country_language: String?,

    @field:SerializedName("countryicon")
    var countryicon: Int?,

//    @field:SerializedName("languague")
//    var languague: String?,

    @field:SerializedName("gendericon")
    var gendericon: Int?,

    @field:SerializedName("gender")
    var gender: String?,

    @field:SerializedName("msgicon")
    var msgicon: Int?,

    @field:SerializedName("doticon")
    var doticon: Int?,

    @SerializedName("photoList")
    var photoList: List<Photo>? = ArrayList(),
    ) : Serializable

data class Photo(
    @SerializedName("images")
    val images: String,
)