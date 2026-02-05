package com.dating.data.model.intro.response

import com.dating.data.model.BaseResponse
import com.google.gson.annotations.SerializedName

class TransactionVerifyResponse{

    @SerializedName("startTimeMillis")
    var startTimeMillis: String? = ""

    @SerializedName("expiryTimeMillis")
    var expiryTimeMillis: String? = ""

    @SerializedName("autoRenewing")
    var autoRenewing: String? = ""

    @SerializedName("priceCurrencyCode")
    var priceCurrencyCode: String? = ""

    @SerializedName("priceAmountMicros")
    var priceAmountMicros: Long? = null

    @SerializedName("countryCode")
    var countryCode: String? = ""

    @SerializedName("developerPayload")
    var developerPayload: String? = ""

    @SerializedName("cancelReason")
    var cancelReason: Int? = null

    @SerializedName("userCancellationTimeMillis")
    var userCancellationTimeMillis: String? = ""

    @SerializedName("orderId")
    var orderId: String? = ""

    @SerializedName("linkedPurchaseToken")
    var linkedPurchaseToken: String? = ""

    @SerializedName("purchaseType")
    var purchaseType: String? = ""

    @SerializedName("acknowledgementState")
    var acknowledgementState: Int? = null

    @SerializedName("kind")
    var kind: String? = ""

}