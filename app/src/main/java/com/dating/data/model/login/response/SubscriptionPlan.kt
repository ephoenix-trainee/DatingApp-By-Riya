package com.dating.data.model.login.response

import com.google.gson.annotations.SerializedName


data class SubscriptionPlan(
    @SerializedName("productID") var productId: String? = null,
    @SerializedName("level") var level: Int? = null,
    @SerializedName("title") var title: String? = null,
    @SerializedName("frequency") var frequency: String? = null,
    @SerializedName("price") var price: String? = null,
    val currency: String = "₹",

)