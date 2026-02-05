package com.dating.data.model.intro.response

import com.google.gson.annotations.SerializedName
import java.io.Serializable

data class OtherPhoto(
    @SerializedName("id")
    var id: Int? = 0,

    @SerializedName("user_id")
    var userId: Int? = 0,

    @SerializedName("name")
    var name: String? = "",

    @SerializedName("file_type")
    var fileType: String? = "",

    @SerializedName("access_type")
    var accessType: String? = "",

    @SerializedName("created_at")
    var createdAt: String? = "",

    @SerializedName("updated_at")
    var updatedAt: String? = "",

    @SerializedName("image_url")
    var imageUrl: String? = "",
): Serializable{
}





