package com.dating.data.model.intro.response

import com.google.gson.annotations.SerializedName
import java.io.Serializable

class FeedbackResponseData {
    @SerializedName("user_id")
    var userId: Int? = 0

    @SerializedName("message")
    var message: String? = ""

    @SerializedName("contact_details")
    var contactDetails: String? = ""

    @SerializedName("created_at")
    var createdAt: String? = ""

    @SerializedName("updated_at")
    var updatedAt: String? = ""

    @SerializedName("id")
    var id: Int? = 0

}

