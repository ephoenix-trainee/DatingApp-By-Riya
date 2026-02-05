package com.dating.data.model.intro

import com.dating.utils.AppConstants
import com.google.gson.annotations.SerializedName
import java.io.Serializable

data class TransactionVerifyRequest(
    @field:SerializedName("packageName")
    var packageName: String? = "",

    @field:SerializedName("subscriptionId")
    var subscriptionId: String? = "",

    @field:SerializedName("token")
    var token: String? = "",

    ) : Serializable