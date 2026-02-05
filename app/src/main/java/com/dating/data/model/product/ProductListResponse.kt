package com.dating.data.model.product

import com.dating.data.model.BaseResponse
import com.dating.data.model.intro.GemsData
import com.dating.data.model.intro.response.UserData
import com.google.gson.annotations.SerializedName

class ProductListResponse : BaseResponse() {
    @SerializedName("response")
    var response: List<Products>? = ArrayList()
}