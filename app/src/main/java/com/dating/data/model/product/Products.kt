package com.dating.data.model.product

import com.google.gson.annotations.SerializedName


data class Products(

    @SerializedName("id") var id: Int? = null,
    @SerializedName("productID") var productId: String? = null, //"com.ilu.5500"
    @SerializedName("name") var name: String? = null,
    @SerializedName("offer") var offer: String? = null,
    @SerializedName("price") var price: String? = null,
    @SerializedName("gems") var gems: String? = null,
    @SerializedName("is_once") var isOnce: Int? = 0,
    @SerializedName("image") var image: String? = null,
    @SerializedName("created_at") var createdAt: String? = null,
    @SerializedName("updated_at") var updatedAt: String? = null,
    @SerializedName("deleted_at") var deletedAt: String? = null,
    @SerializedName("offer_text") var offerText: String? = null,
    @SerializedName("image_url") var imageUrl: String? = null,
    var currency: String = "₹"

)