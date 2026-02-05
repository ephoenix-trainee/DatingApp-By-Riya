package com.dating.data.model.intro.response

import com.google.gson.annotations.SerializedName
import java.io.Serializable

class CheckCallAvailabiltyResponseData {

    @SerializedName("callAvilable")
    var callAvailable: Boolean? = false

}

