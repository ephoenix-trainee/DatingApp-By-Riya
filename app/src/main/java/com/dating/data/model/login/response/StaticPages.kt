package com.dating.data.model.login.response

import com.google.gson.annotations.SerializedName


data class StaticPages(
    @SerializedName("about_us") var aboutUs: String? = null,
    @SerializedName("privacy_policy") var privacyPolicy: String? = null,
    @SerializedName("terms&condtion") var termsAndCondtion: String? = null,//TODO Change name acc to response

)