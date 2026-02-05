package com.dating.data.model.intro

import com.dating.utils.AppConstants
import com.google.gson.annotations.SerializedName
import java.io.Serializable

data class UserListRequest(
    @field:SerializedName("min_age")
    var minAge: Int? = AppConstants.DefaultValues.MIN_AGE,

    @field:SerializedName("max_age")
    var maxAge: Int? = AppConstants.DefaultValues.MAX_AGE,

    @field:SerializedName("country")
    var country: String? = "",

    ) : Serializable