package com.dating.data.model.transaction

import com.google.gson.annotations.SerializedName


data class Transaction(

    @SerializedName("id") var id: Int? = null,
    @SerializedName("user_id") var userId: Int? = null,
    @SerializedName("title") var title: String? = null,
    @SerializedName("transaction_type") var transactionType: String? = null,
    @SerializedName("message") var message: String? = null,
    @SerializedName("type") var type: String? = null,
    @SerializedName("amount") var amount: Int? = null,
    @SerializedName("gems") var gems: Int? = null,
    @SerializedName("transaction") var transaction: String? = null,
    @SerializedName("created_at") var createdAt: String? = null,
    @SerializedName("updated_at") var updatedAt: String? = null,

)