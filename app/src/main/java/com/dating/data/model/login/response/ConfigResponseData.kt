package com.dating.data.model.login.response

import com.google.gson.annotations.SerializedName

class ConfigResponseData {

    @SerializedName("userMediaBaseURL")
    var userMediaBaseURL: String? = ""

    @SerializedName("subcription_plan")
    var subscriptionPlanList: List<SubscriptionPlan>? = ArrayList()

    @SerializedName("static_pages")
    var staticPages: StaticPages? = null
}