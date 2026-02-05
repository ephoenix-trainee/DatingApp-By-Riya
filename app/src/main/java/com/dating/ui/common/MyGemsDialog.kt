package com.dating.ui.common

import android.app.Activity
import android.content.Context
import android.widget.FrameLayout
import android.widget.Toast
import androidx.databinding.DataBindingUtil
import androidx.recyclerview.widget.GridLayoutManager
import com.android.billingclient.api.BillingClient
import com.android.billingclient.api.BillingClientStateListener
import com.android.billingclient.api.BillingFlowParams
import com.android.billingclient.api.BillingResult
import com.android.billingclient.api.ConsumeParams
import com.android.billingclient.api.ProductDetails
import com.android.billingclient.api.Purchase
import com.android.billingclient.api.QueryProductDetailsParams
import com.android.billingclient.api.QueryPurchasesParams
import com.dating.R
import com.dating.data.DataManager
import com.dating.data.model.product.Products
import com.dating.data.model.transaction.TransactionCreateRequest
import com.dating.utils.extensions.visible
import com.google.android.material.bottomsheet.BottomSheetBehavior
import com.google.android.material.bottomsheet.BottomSheetDialog
import com.dating.databinding.DialogMyGemsBinding
import com.dating.ui.profile.fragment.ProfileFragmentViewModel
import com.dating.ui.profile.fragment.adapter.BuyGemsListAdapter
import com.dating.utils.CommonUtils.log
import com.google.android.exoplayer2.util.Log
import com.google.gson.Gson

class MyGemsDialog(
    private val mActivity: Context,
    private var dataList: List<Products>,
    private var totalGems: String,
    private val viewModel: ProfileFragmentViewModel
) : BottomSheetDialog(
    mActivity, R.style.BottomSheetDialogStyle
), BuyGemsListAdapter.OnItemClickListener {
    private var billingClient: BillingClient? = null
    private var bindingSheet: DialogMyGemsBinding? = null
    private var getDataManager: DataManager? = null
    private lateinit var gemsAdapter: BuyGemsListAdapter
    var onDialogActionListener: OnDialogActionListener? = null

    private var selectedAmount: String? = ""
    private var selectedGems: Int? = 0

    private var isBillingClientReady = false

    fun setListener(listener: OnDialogActionListener) {
        this.onDialogActionListener = listener
    }

    override fun show() {

        super.show()
        val bottomSheet =
            findViewById<FrameLayout>(com.google.android.material.R.id.design_bottom_sheet)
        if (bottomSheet != null) {
            BottomSheetBehavior.from(bottomSheet).state = BottomSheetBehavior.STATE_EXPANDED
        }
    }

    init {
        this.bindingSheet =
            DataBindingUtil.inflate(this.layoutInflater, R.layout.dialog_my_gems, null, false)
        this.setContentView(bindingSheet!!.root)
        setupRecyclerView()
        setupBillingClient()
        // Set total gems to TextView in XML
        bindingSheet?.apply {
            tvMyTotalGems.text = totalGems
        }
    }

    private fun setupRecyclerView() {
        bindingSheet?.ivClose?.visible()
        bindingSheet?.ivClose?.setOnClickListener {
            dismiss()
        }

        gemsAdapter = BuyGemsListAdapter(dataList, this)
        bindingSheet?.rvMakeGems?.apply {
            layoutManager = GridLayoutManager(mActivity, 3)
            adapter = gemsAdapter
        }

        bindingSheet?.btnContinue?.setOnClickListener {

        }
    }

    private fun setupBillingClient() {
        billingClient = BillingClient.newBuilder(mActivity)
            .setListener { billingResult, purchases ->
                Log.d(
                    "MyGemsDialog",
                    "Billing Response: ${billingResult.responseCode} - ${billingResult.debugMessage}"
                )
                if (billingResult.responseCode == BillingClient.BillingResponseCode.OK && purchases != null) {
                    for (purchase in purchases) {
                        Log.d("MyGemsDialog", "Purchase Details: $purchase")
                        handlePurchases(purchase) // Process each purchase
                    }
                }
            }
            .enablePendingPurchases()
            .build()

        billingClient?.startConnection(object : BillingClientStateListener {
            override fun onBillingServiceDisconnected() {
                // Retry connection if disconnected
                isBillingClientReady = false
                billingClient?.startConnection(this)
            }

            override fun onBillingSetupFinished(billingResult: BillingResult) {
                if (billingResult.responseCode == BillingClient.BillingResponseCode.OK) {
                    isBillingClientReady = true
                    queryAndConsumeAcknowledgedPurchases()
                }
            }
        })
    }

    private fun queryAndConsumeAcknowledgedPurchases() {
        val params = QueryPurchasesParams.newBuilder()
            .setProductType(BillingClient.ProductType.INAPP)
            .build()

        billingClient?.queryPurchasesAsync(params) { billingResult, purchasesList ->
            if (billingResult.responseCode == BillingClient.BillingResponseCode.OK) {
                purchasesList.forEach { purchase ->
                    Log.d("MyGemsDialog", "Found previously acknowledged purchase: ${purchase.products}")

                    // ✅ If the purchase is acknowledged but still owned, consume it
                    if (purchase.isAcknowledged) {
                        consumePurchase(purchase)
                    }
                }
            }
        }
    }
    private fun consumePurchase(purchase: Purchase) {
        val consumeParams = ConsumeParams.newBuilder()
            .setPurchaseToken(purchase.purchaseToken)
            .build()

        billingClient?.consumeAsync(consumeParams) { billingResult, _ ->
            if (billingResult.responseCode == BillingClient.BillingResponseCode.OK) {
                Log.d("MyGemsDialog", "Previously owned product consumed successfully! User can buy again.")
            } else {
                Log.e("MyGemsDialog", "Failed to consume previous purchase: ${billingResult.debugMessage}")
            }
        }
    }
    // Initiate a purchase for the given product ID
    private fun initiatePurchase(productId: String) {
        Log.d("MyGemsDialog", "Initiating purchase for product ID: $productId")

        if (!isBillingClientReady) {
            Log.d("MyGemsDialog", "Billing client not ready. Reconnecting...")
            billingClient?.startConnection(object : BillingClientStateListener {
                override fun onBillingSetupFinished(billingResult: BillingResult) {
                    if (billingResult.responseCode == BillingClient.BillingResponseCode.OK) {
                        isBillingClientReady = true
                        launchBillingFlow(productId)
                    } else {
                        Toast.makeText(
                            mActivity,
                            "Billing setup failed: ${billingResult.debugMessage}",
                            Toast.LENGTH_SHORT
                        ).show()
                    }
                }

                override fun onBillingServiceDisconnected() {
                    isBillingClientReady = false
                }
            })
            return
        }

        launchBillingFlow(productId)
    }


    private fun launchBillingFlow(productId: String) {
        Log.d("MyGemsDialog", "launchBillingFlow for product ID: ${productId}")
        val productDetailsParams = QueryProductDetailsParams.newBuilder()
            .setProductList(
                listOf(
                    QueryProductDetailsParams.Product.newBuilder()
                        .setProductId(productId)
                        .setProductType(BillingClient.ProductType.INAPP)
                        .build()
                )
            )
            .build()

        billingClient?.queryProductDetailsAsync(productDetailsParams) { billingResult, productDetailsList ->
            if (billingResult.responseCode == BillingClient.BillingResponseCode.OK && productDetailsList.isNotEmpty()) {
                val productDetails = productDetailsList[0]
                updatePrices(productDetailsList)
                val productDetailsParams = BillingFlowParams.ProductDetailsParams.newBuilder()
                    .setProductDetails(productDetails)
                    .build()

                val billingFlowParams = BillingFlowParams.newBuilder()
                    .setProductDetailsParamsList(listOf(productDetailsParams))
                    .build()

                billingClient?.launchBillingFlow(mActivity as Activity, billingFlowParams)
            } else {
                Toast.makeText(mActivity, "Unable to find product details.", Toast.LENGTH_SHORT)
                    .show()
            }
        }
    }
    private fun updatePrices(productDetailsList: List<ProductDetails>) {
        // Create a copy of the original list
        val updatedList = dataList.toMutableList()

        log("updatedList before ${Gson().toJson(updatedList)}")

        // Update prices for each product
        productDetailsList.forEach { productDetails ->
            val formattedPrice = productDetails.subscriptionOfferDetails
                ?.firstOrNull()
                ?.pricingPhases
                ?.pricingPhaseList
                ?.firstOrNull()
                ?.formattedPrice
                ?: return@forEach // Skip if no price found

            // Find and update the matching product
            val index = updatedList.indexOfFirst { it.productId == productDetails.productId }
            if (index != -1) {
                updatedList[index].price = formattedPrice
            }
            log("updatedList after ${Gson().toJson(updatedList)}")
        }

        // Update UI on main thread
        (mActivity as? Activity)?.runOnUiThread {
            gemsAdapter.updateData(updatedList)
        }
    }

    private fun handlePurchases(purchase: Purchase) {
        Log.d("MyGemsDialog", "🔍 handlePurchases() called for: ${purchase.skus}")

        when (purchase.purchaseState) {
            Purchase.PurchaseState.PURCHASED -> {
                Log.d("MyGemsDialog", "✅ Purchase State: PURCHASED")

                val consumeParams = ConsumeParams.newBuilder()
                    .setPurchaseToken(purchase.purchaseToken)
                    .build()

                billingClient?.consumeAsync(consumeParams) { billingResult, _ ->
                    if (billingResult.responseCode == BillingClient.BillingResponseCode.OK) {
                        Log.d("MyGemsDialog", "✅ Purchase consumed successfully!")

                        // ✅ API Call
                        Log.d("MyGemsDialog", "🚀 Calling transactionVerify API")
                        viewModel.transactionCreate(
                            TransactionCreateRequest(
                                title = "Product Purchased",
                                message = "Gems",
                                transactionType = "gems",
                                type = "credit",
                                amount = selectedAmount?.replace(Regex("[^\\d.]"), ""),
                                gems = selectedGems,
                                transaction = null,
                                subscriptionPlan = "0",
                                subscriptionStatus = "0",
                                subscriptionFrom = "" ,
                                subscriptionTo =""
                            )
                        )
                    } else {
                        Log.e("MyGemsDialog", "❌ Failed to consume purchase: ${billingResult.debugMessage}")
                    }
                }
            }

            Purchase.PurchaseState.PENDING -> {
                Log.w("MyGemsDialog", "⚠️ Purchase is PENDING. Waiting for user to complete payment.")
                Toast.makeText(mActivity, "Purchase pending. Please complete the payment.", Toast.LENGTH_LONG).show()
            }

            Purchase.PurchaseState.UNSPECIFIED_STATE -> {
                Log.e("MyGemsDialog", "❌ Purchase state is UNSPECIFIED. No action taken.")
            }
        }
    }
    override fun dismiss() {
        super.dismiss()
        billingClient?.let {
            if (it.isReady) {
                it.endConnection() // Disconnect only if connected
            }
        }
    }

    interface OnDialogActionListener {
    }

    override fun onPriceSpecialClick(product: Products) {
        val productId = product.productId.toString()
        selectedAmount = product.price
        selectedGems = product.gems!!.toInt()
        Log.d("MyGemsDialog", "Amount: $selectedAmount")
        Log.d("MyGemsDialog", "Gems: $selectedGems")
        if (productId == null) {
            Log.e("MyGemsDialog", "Product ID is null for product ID: ${product.id}")
            return
        }
//        val productId = when (product.id) {
//            1 -> "com.ilu.5500"
//            2 -> "com.ilu.12000"
//            3 -> "com.ilu.20000"
//            else -> {
//                Log.e("MyGemsDialog", "Invalid product ID: ${product.id}")
//                return
//            }
//        }
        Log.d("MyGemsDialog", "Initiating purchase for product ID: $productId")
        initiatePurchase(productId)
    }
}