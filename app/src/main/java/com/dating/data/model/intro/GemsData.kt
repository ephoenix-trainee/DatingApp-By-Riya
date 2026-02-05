package com.dating.data.model.intro

import com.google.gson.annotations.SerializedName
import java.io.Serializable

data class GemsData(
    @field:SerializedName("time")
    val time: String?,

    @field:SerializedName("language")
    val vipType: String?,

    @field:SerializedName("tags")
    val gemsAmount: String?,

    @field:SerializedName("price")
    val price: String?,

    @field:SerializedName("daimonds")
    val diamonds: Int?,

    ) : Serializable