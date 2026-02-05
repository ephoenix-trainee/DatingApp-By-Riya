package com.dating.data.model.login

import com.google.gson.annotations.SerializedName
import java.io.Serializable

data class UploadAadharRequest(
    @field:SerializedName("aadhar_number")
    var aadharNumber: String = "",
) : Serializable