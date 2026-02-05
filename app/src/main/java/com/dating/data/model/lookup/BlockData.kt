package com.dating.data.model.lookup

import com.google.gson.annotations.SerializedName
import java.io.Serializable

data class BlockData(

    @field:SerializedName("districtID")
    var districtID: Int,
    @field:SerializedName("blockID")
    var blockID: Int,
    @field:SerializedName("blockName")
    var blockName: String = "",

) : Serializable