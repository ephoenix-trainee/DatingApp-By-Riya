package com.dating.data.model.login

import com.google.gson.annotations.SerializedName
import java.io.Serializable

data class LoginNewRequest(

    // Common fields (Login + Signup)
    @field:SerializedName("email")
    var email: String = "",

    @field:SerializedName("password")
    var password: String = "",

    // Signup-only fields
//    @field:SerializedName("name")
//    var name: String = "",
//
//    @field:SerializedName("gender")
//    var gender: String = "",
//
//    @field:SerializedName("dob")
//    var dob: String = ""

) : Serializable
