package com.dating.data.model.lookup

import com.google.gson.annotations.SerializedName
import java.io.Serializable

data class DistrictData(

    @field:SerializedName("districtID")
    var districtID: Long,
    @field:SerializedName("districtName")
    var districtName: String = "",
) : Serializable