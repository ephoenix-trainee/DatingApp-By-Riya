package com.dating.data.model.home.request

import com.google.gson.annotations.SerializedName
import java.io.Serializable

data class GetActivitySummaryRequest(
    @field:SerializedName("startDate")
    var startDate: String = "",
    @field:SerializedName("endDate")
    var endDate: String = "",
    @field:SerializedName("analysisDuration")
    var analysisDuration: Int = 0,
    @field:SerializedName("activityTypesNo")
    var activityTypesNo: String? = null,
    @field:SerializedName("activityTypes")
    var activityTypes: String? = null,
) : Serializable {
    constructor() : this(
        startDate = "",
        endDate = "",
        analysisDuration = 0,
        activityTypesNo = "",
        activityTypes = ""
    )
}