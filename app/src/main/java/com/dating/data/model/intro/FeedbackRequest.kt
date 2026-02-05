package com.dating.data.model.intro

import com.google.gson.annotations.SerializedName
import java.io.Serializable

data class FeedbackRequest(
    @field:SerializedName("message")
    var message: String?,

    @field:SerializedName("image")
    var image: String?,

    @field:SerializedName("contact_details")
    var contactDetails: String?,

    ) : Serializable