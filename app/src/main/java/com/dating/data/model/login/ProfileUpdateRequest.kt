package com.dating.data.model.login

import com.google.gson.annotations.SerializedName
import java.io.Serializable

data class ProfileUpdateRequest(

    @field:SerializedName("name")
    var name: String? = "",

    @field:SerializedName("about")
    var about: String? = "",

    @field:SerializedName("birth_date")
    var birth_date: String? = "",

    @field:SerializedName("gender")
    var gender: String? = "",

    @field:SerializedName("language")
    var language: String? = "",

    @field:SerializedName("email")
    var email: String? = "",

    @field:SerializedName("country")
    var country: String? = "",

    @field:SerializedName("profile_pic")
    var profile_pic: String? = "",

) : Serializable