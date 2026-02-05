package com.dating.data.model.lookup.request

import com.google.gson.annotations.SerializedName

data class BlockRequest(
    @field:SerializedName("districtID")
    var districtID: Long? = 0
)