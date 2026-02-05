package com.dating.data.model.transaction

import com.google.gson.annotations.SerializedName
import java.io.Serializable

data class TransactionCreateRequest(

    @field:SerializedName("title")
    var title: String?,

    @field:SerializedName("message")
    var message: String?,

    @field:SerializedName("type")
    var type: String?,

    @field:SerializedName("transaction_type")
    var transactionType: String?,

    @field:SerializedName("amount")
    var amount: String?,

    @field:SerializedName("gems")
    var gems: Int?,

    @field:SerializedName("transaction")
    var transaction: String?,

    @field:SerializedName("subscription_plan")
    var subscriptionPlan: String?,

    @field:SerializedName("subscription_status")
    var subscriptionStatus: String?,

    @field:SerializedName("subscription_from")
    var subscriptionFrom: String?,

    @field:SerializedName("subscription_to")
    var subscriptionTo: String?,

): Serializable