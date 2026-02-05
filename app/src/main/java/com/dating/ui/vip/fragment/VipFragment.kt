package com.dating.ui.vip.fragment

import android.content.ActivityNotFoundException
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.util.Log
import android.view.View
import androidx.activity.OnBackPressedCallback
import androidx.fragment.app.viewModels
import com.android.billingclient.api.AcknowledgePurchaseParams
import com.android.billingclient.api.BillingClient
import com.android.billingclient.api.BillingClientStateListener
import com.android.billingclient.api.BillingFlowParams
import com.android.billingclient.api.BillingResult
import com.android.billingclient.api.ProductDetails
import com.android.billingclient.api.Purchase
import com.android.billingclient.api.PurchasesUpdatedListener
import com.android.billingclient.api.QueryProductDetailsParams
import com.android.billingclient.api.QueryPurchasesParams
import com.dating.BR
import com.dating.R
import com.dating.data.model.intro.TransactionVerifyRequest
import com.dating.data.model.intro.response.TransactionVerifyResponse
import com.dating.data.model.login.response.SubscriptionPlan
import com.dating.data.model.transaction.Transaction
import com.dating.data.model.transaction.TransactionCreateRequest
import com.dating.databinding.FragmentVipBinding
import com.dating.ui.base.BaseFragment
import com.dating.ui.vip.fragment.adapter.SubscriptionPlanAdapter
import com.dating.utils.AppConstants
import com.dating.utils.DateTimeUtils
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Date
import java.util.Locale

class VipFragment : BaseFragment<FragmentVipBinding, VipFragmentViewModel>(), VipFragmentNavigator,
    SubscriptionPlanAdapter.OnItemClickListener {

    private val viewModelInstance: VipFragmentViewModel by viewModels {
        viewModeFactory
    }
    private var mViewBinding: FragmentVipBinding? = null

    private lateinit var billingClient: BillingClient

    private var productDetails: ProductDetails? = null

    private var subscriptionPlanAdapter = SubscriptionPlanAdapter(ArrayList())

    override fun getBindingVariable(): kotlin.Int = BR.viewModel

//    private var purchaseToken: String? = null
//    private var productId: String? = null

    override fun getLayoutId(): kotlin.Int = R.layout.fragment_vip

    override fun getViewModel(): VipFragmentViewModel = viewModelInstance

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        mViewBinding = getViewDataBinding()
        viewModelInstance.setNavigator(this)
        setStatusBarColor(R.color.transparent)
        requireActivity().window.decorView.systemUiVisibility =
            (View.SYSTEM_UI_FLAG_LAYOUT_FULLSCREEN)

//        toolbar()
        clickListener()
        handleBackPress()
        init()
        callAPI()
        setupBillingClient()
    }

    private fun setupBillingClient() {
        val subscriptionPlans = subscriptionPlanAdapter.data
        billingClient = BillingClient.newBuilder(requireContext())
            .setListener(purchasesUpdatedListener)
            .enablePendingPurchases()
            .build()

        billingClient.startConnection(object : BillingClientStateListener {
            override fun onBillingServiceDisconnected() {
                Log.e("BillingClient", "Disconnected")
            }

            override fun onBillingSetupFinished(billingResult: BillingResult) {
                if (billingResult.responseCode == BillingClient.BillingResponseCode.OK) {
                    queryProductDetails(subscriptionPlans)
                } else if (billingResult.responseCode == BillingClient.BillingResponseCode.ITEM_ALREADY_OWNED) {
                    showMessage("User Already Subscribed")
                } else {
                    Log.e("BillingClient", "Setup failed: ${billingResult.debugMessage}")
                }
            }
        })
    }

    private val purchasesUpdatedListener =
        PurchasesUpdatedListener { billingResult, purchases ->
            if (!isAdded || activity == null) {
                return@PurchasesUpdatedListener
            }

            if (billingResult.responseCode == BillingClient.BillingResponseCode.OK && purchases != null) {
                for (purchase in purchases) {
                    Log.d("OrderDetails", "Purchase Time: ${purchase.purchaseTime}")
                    Log.d("Subscription", "Purchase successful: " + purchase.getOrderId());
                    handlePurchase(purchase)
                }
            } else if (billingResult.responseCode == BillingClient.BillingResponseCode.USER_CANCELED) {
                Log.d("BillingClient", "Purchase canceled by user.")
            } else if (billingResult.responseCode == BillingClient.BillingResponseCode.ITEM_ALREADY_OWNED) {
                Log.d("BillingClient", "Item already owned.")
            } else if (billingResult.responseCode == BillingClient.BillingResponseCode.SERVICE_DISCONNECTED) {
                Log.d("BillingClient", "Service disconnected during purchase.")
            } else if (billingResult.responseCode == BillingClient.BillingResponseCode.ERROR) {
                Log.d("BillingClient", "Error during purchase: ${billingResult.debugMessage}")
            } else {
                Log.e("BillingClient", "Unexpected response code: ${billingResult.responseCode}")
            }
        }

    private fun queryProductDetails(subscriptionPlans: List<SubscriptionPlan>) {
        Log.d(
            "VipFragment",
            "queryProductDetails: Querying product details for subscription plans: $subscriptionPlans"
        )

        val productList = subscriptionPlans.mapNotNull { plan ->
            plan.productId?.let { productId ->
                Log.d("VipFragment", "queryProductDetails: Adding product ID: $productId")
                QueryProductDetailsParams.Product.newBuilder()
                    .setProductId(productId)
                    .setProductType(BillingClient.ProductType.SUBS)
                    .build()
            }
        }

        // Build the query parameters
        val params = QueryProductDetailsParams.newBuilder()
            .setProductList(productList)
            .build()

        // Query product details
        billingClient.queryProductDetailsAsync(params) { billingResult, productDetailsList ->
            if (billingResult.responseCode == BillingClient.BillingResponseCode.OK) {
                if (productDetailsList.isNotEmpty()) {
                    // Log all fetched product details
                    productDetailsList.forEach { productDetails ->
                        Log.d("BillingClient", "Fetched product: ${productDetails.name}")
                        val offerToken = productDetails.subscriptionOfferDetails?.firstOrNull()?.offerToken
                        val pricingPhase = productDetails.subscriptionOfferDetails
                            ?.firstOrNull()
                            ?.pricingPhases
                            ?.pricingPhaseList
                            ?.firstOrNull()

                        if (pricingPhase != null) {
                            val price = pricingPhase.formattedPrice  // e.g., ₹79.00 or $0.99
                            val currency = pricingPhase.priceCurrencyCode // e.g., INR, USD
                            val amountMicros = pricingPhase.priceAmountMicros // use this for calculations

                            Log.d("BillingClient", "Localized Price: $price")
                            Log.d("BillingClient", "Currency Code: $currency")
                            Log.d("BillingClient", "Amount (micros): $amountMicros")
                        } else {
                            Log.w("BillingClient", "No pricing phase available for this product")
                        }
                        if (pricingPhase != null) {
                            val formattedPrice = pricingPhase.formattedPrice
                            Log.d("BillingDebug", "Updating price for ${productDetails.productId} to $formattedPrice")
                            subscriptionPlans.find { it.productId == productDetails.productId }?.price= formattedPrice
                        }
                    }

                    // Handle the product details as needed
                    productDetails = productDetailsList.firstOrNull()
                } else {
                    Log.e("BillingClient", "No product details found for the provided IDs.")
                }
            } else {
                Log.e(
                    "BillingClient",
                    "Error querying product details: ${billingResult.debugMessage}"
                )
            }
        }
    }

    override fun onPriceClick(subscriptionPlan: SubscriptionPlan) {
        Log.d("VipFragment", "onPriceClick: Product ID clicked: ${subscriptionPlan.productId}")
        getViewModel().productId.set(subscriptionPlan.productId)
        getViewModel().price.set(subscriptionPlan.price)
        val productId = subscriptionPlan.productId.toString()
//        val productId = when (subscriptionPlan.level) {
//            1 -> "week_1_vip"
//            2 -> "month_1_vip"
//            3 -> "year_1_vip"  // Updated for yearly VIP
//            else -> {
//                Log.e("VipFragment", "Invalid level: ${subscriptionPlan.level}")
//                return
//            }
//        }
        Log.d("VipFragment", "onPriceClick: Product ID clicked: ${productId}")
        // Query the product details dynamically based on the clicked product ID
        val productList = listOf(
            QueryProductDetailsParams.Product.newBuilder()
                .setProductId(productId)
                .setProductType(BillingClient.ProductType.SUBS)
                .build()
        )

        val params = QueryProductDetailsParams.newBuilder()
            .setProductList(productList)
            .build()

        billingClient.queryProductDetailsAsync(params) { billingResult, productDetailsList ->
            if (billingResult.responseCode == BillingClient.BillingResponseCode.OK && productDetailsList.isNotEmpty()) {

//                if (billingResult.responseCode == BillingClient.BillingResponseCode.ITEM_ALREADY_OWNED) {
//                    Log.d("BillingClient", "Item already owned.")
//                    showMessage("User Already Subscribed")
//                    return@queryProductDetailsAsync
//                }

                val productDetails = productDetailsList[0]
                val offerToken =
                    productDetails.subscriptionOfferDetails?.firstOrNull()?.offerToken

                if (offerToken.isNullOrEmpty()) {
                    Log.e("VipFragment", "Offer token is null. Cannot start purchase flow.")
                    return@queryProductDetailsAsync
                }

                // Check if the user is already subscribed
                billingClient.queryPurchasesAsync(
                    QueryPurchasesParams.newBuilder()
                        .setProductType(BillingClient.ProductType.SUBS)
                        .build()
                ) { billingResult, purchasesList ->
                    if (billingResult.responseCode == BillingClient.BillingResponseCode.OK) {
                        val isAlreadySubscribed =
                            purchasesList.any { it.products.contains(productId) }
                        if (isAlreadySubscribed) {
                            showMessage("You're already subscribed to this plan.")
                            return@queryPurchasesAsync
                        }

                        // Launch the billing flow with the selected product details
                        val productDetailsParams =
                            BillingFlowParams.ProductDetailsParams.newBuilder()
                                .setProductDetails(productDetails)
                                .setOfferToken(offerToken)
                                .build()

                        val billingFlowParams = BillingFlowParams.newBuilder()
                            .setProductDetailsParamsList(listOf(productDetailsParams))
                            .build()

                        val billingResult =
                            billingClient.launchBillingFlow(requireActivity(), billingFlowParams)
                        Log.d("VipFragment", "Billing flow launched: ${billingResult.responseCode}")
                    } else {
                        Log.e(
                            "VipFragment",
                            "Error querying product details: ${billingResult.debugMessage}"
                        )
                    }
                }
            }
        }
    }


    private fun handlePurchase(purchase: Purchase) {
        if (!isAdded || activity == null) {
            return  // Exit early if fragment is not attached
        }

        Log.d("VipFragment", "Handling purchase: ${purchase}")
        if (purchase.purchaseState == Purchase.PurchaseState.PURCHASED) {
//            purchaseToken = purchase.purchaseToken
//            productId = purchase.skus.toString()
            Log.d("VipFragment", "Purchase token: ${purchase.purchaseToken}")
            getViewModel().setPurchaseToken(purchase.purchaseToken) // Save the purchaseToken
            getViewModel().setOrderId(purchase.orderId.toString()) // Save the orderId
            val purchaseDate = Date(purchase.purchaseTime)
             // Format subscriptionFrom using DateTimeUtils
            val formattedDate = DateTimeUtils.dateFormatYYYYMMDD.format(purchaseDate)
            Log.d("VipFragment", "Formatted date: $formattedDate")
            val subscriptionFrom = DateTimeUtils.getDateFromDateFormatToTODateFormat(
                strDate = formattedDate,
                dateFormatFrom = DateTimeUtils.dateFormatYYYYMMDD,
                dateFormatTo = DateTimeUtils.dateFormatYYYY_MM_DD
            )
            log("VipFragment","Subscription From :$subscriptionFrom")
            // Save in ViewModel
            getViewModel().subscriptionFrom.set(subscriptionFrom)
//            getViewModel().subscriptionTo.set(subscriptionEndDate)
            if (!purchase.isAcknowledged) {
                val acknowledgePurchaseParams =
                    AcknowledgePurchaseParams.newBuilder()
                        .setPurchaseToken(purchase.purchaseToken)
                        .build()

                billingClient.acknowledgePurchase(acknowledgePurchaseParams) { billingResult ->
                    if (billingResult.responseCode == BillingClient.BillingResponseCode.OK) {
                        showMessage("Subscription Successfully Done")
                        Log.d("BillingClient", "Purchase acknowledged.")
                        callOrderDetailsApi()
                    } else {
                        Log.e(
                            "BillingClient",
                            "Failed to acknowledge purchase: ${billingResult.debugMessage}"
                        )
                    }
                }
            } else {
                // If already acknowledged, directly call the API
                callOrderDetailsApi()
            }
        }
    }

    private fun callOrderDetailsApi() {
        val purchaseToken = getViewModel().getPurchaseToken()
        log("purchaseToken : $purchaseToken")
        val orderId = getViewModel().getOrderId()
        log("orderId : $orderId")
        val productId = getViewModel().productId.get()
        log("productId : $productId")
        val selectedAmount = getViewModel().price.get().toString()
        val subscriptionFrom = getViewModel().subscriptionFrom.get()
        log("VipFragment","Price of subscription : $selectedAmount")
        val calendar = Calendar.getInstance()
        val day = calendar.get(Calendar.DAY_OF_WEEK)
        val month = calendar.get(Calendar.MONTH)
        val year = calendar.get(Calendar.YEAR)
        log("VipFragment","Subscription Start Date : $subscriptionFrom")
        log("VipFragment","Subscription Day : $day")

        val subscriptionEndDateCurrent = DateTimeUtils.dateFormatYYYY_MM_DD.format(calendar.time)
        log("VipFragment","Subscription End Date Current : $subscriptionEndDateCurrent")
        //FOR 1 Week
        val weekCalendar = calendar.clone() as Calendar
        weekCalendar.add(Calendar.DAY_OF_YEAR, 7)
        val subscriptionEndDateWeek = DateTimeUtils.dateFormatYYYY_MM_DD.format(weekCalendar.time)
        //FOR 1 Month
        calendar.set(Calendar.MONTH, month+1)
        val subscriptionEndDateForMonth = DateTimeUtils.dateFormatYYYY_MM_DD.format(calendar.time)
        //FOR 1 Year
        calendar.set(Calendar.YEAR, year+1)
        val subscriptionEndDateForYear = DateTimeUtils.dateFormatYYYY_MM_DD.format(calendar.time)

        log("VipFragment","Subscription End Date Week : $subscriptionEndDateWeek")
        log("VipFragment","Subscription End Date Month : $subscriptionEndDateForMonth")
        log("VipFragment","Subscription End Date Year : $subscriptionEndDateForYear")
        val subscriptionEndDate = if (getViewModel().productId.get() == "year_1_vip") subscriptionEndDateForYear else if (getViewModel().productId.get() == "week_1_vip") subscriptionEndDateWeek else subscriptionEndDateForMonth
        log("VipFragment","Subscription subscriptionEndDate : $subscriptionEndDate")
        getViewModel().transactionCreate(
            TransactionCreateRequest(
                title = "Subscription Purchased",
                message = "VIP Subscription",
                transactionType = "subscription",
                type = "credit",
                amount = selectedAmount.replace(Regex("[^\\d.]"), ""),
                gems = 0,
                transaction = null,
                subscriptionPlan = "1",
                subscriptionStatus = "1",
                subscriptionFrom = subscriptionFrom ,
                subscriptionTo = subscriptionEndDate
            )
        )
        clearPurchaseData()
    }

    private fun clearPurchaseData() {
        getViewModel().setPurchaseToken("")
        getViewModel().setOrderId("")
        getViewModel().productId.set("")
        log("Purchase data cleared from SharedPreferences.")
    }

    private fun callAPI() {
        getViewModel().getSubscriptionPlan()
    }
//
//    private fun toolbar() {
//        mViewBinding!!.toolBarLayout.cvBackArrowWhite.visible()
//        mViewBinding!!.toolBarLayout.cvBackArrowWhite.setOnClickListener { onBack() }
//    }

    private fun clickListener() {
        mViewBinding!!.ivLeftArrow.setOnClickListener { onBack() }
//        mViewBinding!!.ivRightArrow.setOnClickListener {
//            openEmailApp("info.sixbraintech@gmail.com")
//        }
        mViewBinding!!.tvContactUs.setOnClickListener {
            openEmailApp("info.sixbraintech@gmail.com")
        }
    }

    private fun init() {
        subscriptionPlanAdapter = SubscriptionPlanAdapter(ArrayList(), this)
        mViewBinding?.rvMakeGems?.adapter = subscriptionPlanAdapter

    }

    private fun handleBackPress() {
        val callback: OnBackPressedCallback = object : OnBackPressedCallback(true) {
            override fun handleOnBackPressed() {
                onBack()
            }
        }
        requireActivity().onBackPressedDispatcher.addCallback(viewLifecycleOwner, callback)
    }

    override fun onBack() {
        mNavController!!.navigateUp()
    }

    override fun subscriptionPlanSuccessfully(subscriptionPlanList: List<SubscriptionPlan>?) {
        subscriptionPlanList?.let {
            subscriptionPlanAdapter.data = it
            subscriptionPlanAdapter.notifyDataSetChanged()
            queryProductDetails(it)
        }
    }

    override fun transactionVerifySuccessfully(data: TransactionVerifyResponse?) {
        showMessage("Subscription Successfully Done")
    }

    override fun transactionCreateSuccessfully(data: Transaction?) {
        showMessage("Subscription Successfully Done")
    }

    private fun openEmailApp(email: String) {
        val intent = Intent(Intent.ACTION_SENDTO).apply {
            data = Uri.parse("mailto:$email") // Only email apps should handle this
            putExtra(Intent.EXTRA_SUBJECT, "Your Subject Here") // Optional
            putExtra(Intent.EXTRA_TEXT, "Your Message Here") // Optional
        }
        try {
            startActivity(Intent.createChooser(intent, "Send Email"))
        } catch (e: ActivityNotFoundException) {
            log("Email App Not Found")
        }
    }
}