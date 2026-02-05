package com.dating.data.model.chat.response

import com.dating.data.model.intro.response.PageLink
import com.google.gson.annotations.SerializedName
import java.io.Serializable
data class User(
    @SerializedName("id")
    var id: Int? = 0,

    @SerializedName("name")
    var name: String? = "",

    @SerializedName("profile_pic")
    var profilePic: String? = null,

    @SerializedName("profile_pic_url")
    var profilePicUrl: String? = null
) : Serializable
