package com.dating.data.model.intro.response

import com.google.gson.annotations.SerializedName
import java.io.Serializable

class UserListResponseData {
    @SerializedName("current_page")
    var currentPage: Int? = 0

    @SerializedName("data")
    var data: List<UserData>? = ArrayList()

    @SerializedName("first_page_url")
    var firstPageUrl: String? = ""

    @SerializedName("from")
    var from: Int? = 0

    @SerializedName("last_page")
    var lastPage: Int? = 0

    @SerializedName("last_page_url")
    var lastPageUrl: String? = ""

    @SerializedName("links")
    var links: List<PageLink>? = ArrayList()

    @SerializedName("next_page_url")
    var nextPageUrl: String? = ""

    @SerializedName("path")
    var path: String? = ""

    @SerializedName("per_page")
    var perPage: Int? = 0

    @SerializedName("prev_page_url")
    var prevPageUrl: String? = ""

    @SerializedName("to")
    var to: Int? = 0

    @SerializedName("total")
    var total: Int? = 0
}

