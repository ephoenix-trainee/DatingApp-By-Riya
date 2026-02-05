package com.dating.data.model.lookup

import com.google.gson.annotations.SerializedName
import java.io.Serializable

data class ClusterData(

    @field:SerializedName("clusterID")
    var clusterID: Long,
    @field:SerializedName("clusterName")
    var clusterName: String = "",

) : Serializable