package com.dating.ui.profile.fragment

import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.util.Log
import android.view.View
import androidx.activity.OnBackPressedCallback
import androidx.fragment.app.viewModels
import com.android.billingclient.api.BillingClient
import com.android.billingclient.api.BillingClientStateListener
import com.android.billingclient.api.BillingResult
import com.android.billingclient.api.QueryProductDetailsParams
import com.dating.BR
import com.dating.R
import com.dating.data.model.intro.response.TransactionVerifyResponse
import com.dating.data.model.intro.response.UserData
import com.dating.data.model.product.Products
import com.dating.data.model.transaction.Transaction
import com.dating.databinding.FragmentProfileBinding
import com.dating.ui.base.BaseFragment
import com.dating.ui.common.MyGemsDialog
import com.dating.utils.AppConstants

class ProfileFragment : BaseFragment<FragmentProfileBinding, ProfileFragmentViewModel>(),
    ProfileFragmentNavigator, MyGemsDialog.OnDialogActionListener {

    private val viewModelInstance: ProfileFragmentViewModel by viewModels {
        viewModeFactory
    }
    private var mViewBinding: FragmentProfileBinding? = null

    override fun getBindingVariable(): kotlin.Int = BR.viewModel

    override fun getLayoutId(): kotlin.Int = R.layout.fragment_profile

    override fun getViewModel(): ProfileFragmentViewModel = viewModelInstance
    private lateinit var billingClient: BillingClient
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        mViewBinding = getViewDataBinding()
        viewModelInstance.setNavigator(this)
        setStatusBarColor(R.color.transparent)
        requireActivity().window.decorView.systemUiVisibility =
            (View.SYSTEM_UI_FLAG_LAYOUT_FULLSCREEN)
        toolbar()

        clickListener()
        if (getAccessToken()!!.isNotEmpty()) {
            getViewModel().profile()
        }
        setupBillingClient()
        handleBackPress()
//        setupRecyclerView()
    }

    private fun setupBillingClient() {
        billingClient = BillingClient.newBuilder(requireContext())
            .enablePendingPurchases()
            .setListener { billingResult, purchases ->
                // You can handle purchase updates here if needed
                Log.d("Billing", "Purchase updated: ${purchases?.size}")
            }
            .build()

        billingClient.startConnection(object : BillingClientStateListener {
            override fun onBillingServiceDisconnected() {
                Log.e("Billing", "Billing service disconnected")
                // Retry connecting later if needed
            }

            override fun onBillingSetupFinished(billingResult: BillingResult) {
                if (billingResult.responseCode == BillingClient.BillingResponseCode.OK) {
                    Log.d("Billing", "Billing client connected")
                    // Now you can make billing calls
                } else {
                    Log.e("Billing", "Billing setup failed: ${billingResult.debugMessage}")
                }
            }
        })
    }

    private fun toolbar() {
//        mViewBinding!!.toolBarLayout.cvBack.visible()
////        mViewBinding!!.toolBarLayout.tvTitle.text = getString(R.string.dependent_info)
//        mViewBinding!!.toolBarLayout.cvBack.setOnClickListener { onBack() }
    }

    private fun clickListener() {

        mViewBinding?.clSetting?.setOnClickListener {
            if (getAccessToken() == "") {
                showLoginPopUp()
                return@setOnClickListener
            } else {
                navigateToSettingScreen()
            }
        }
        mViewBinding?.tvEdit?.setOnClickListener {
            val userData = getViewModel().userData.get()
            if (userData != null) {
                navigateToEditScreen(userData)
            }
//            navigateToEditScreen()
        }
        mViewBinding?.ivProfile?.setOnClickListener {
            val userData = getViewModel().userData.get()
            if (userData != null) {
                navigateToProfileDetailsScreen(userData)
            }
        }
        mViewBinding?.tvILike?.setOnClickListener {
            val userData = getViewModel().userData.get()
            userData?.let { it1 ->
                navigateToILikeOrLikesMeScreen(
                    it1, AppConstants.FROM.FAVOURITE
                )
            }
        }
        mViewBinding?.tvILikeCount?.setOnClickListener {
            mViewBinding?.tvILike?.performClick()
        }
        mViewBinding?.tvLikeMe?.setOnClickListener {
            val userData = getViewModel().userData.get()
            userData?.let { it1 ->
                navigateToILikeOrLikesMeScreen(
                    it1, AppConstants.FROM.LIKEDME
                )
            }
        }
        mViewBinding?.tvLikeMeCount?.setOnClickListener {
            mViewBinding?.tvLikeMe?.performClick()
        }
        mViewBinding?.clFeedBack?.setOnClickListener {
            if (getAccessToken() == "") {
                showLoginPopUp()
                return@setOnClickListener
            } else {
                navigateToFeedbackScreen()
            }
        }
        mViewBinding?.clVip?.setOnClickListener {
            log("Onclick VIP", "Access Token : ${getAccessToken()}")
            if (getAccessToken() == "") {
                showLoginPopUp()
                return@setOnClickListener
            } else {
                navigateToVipScreen()
            }
        }
//        mViewBinding?.clCoinCenter?.setOnClickListener {
//            navigateToMyCoinCenterScreen()
//        }
        mViewBinding?.clMyGems?.setOnClickListener {
            if (getAccessToken() == "") {
                showLoginPopUp()
                return@setOnClickListener
            }
//            if (!billingClient.isReady) {
//                showMessage("Please wait, setting up billing...")
//                return@setOnClickListener
//            }

            getViewModel().productList()
        }
        mViewBinding?.tvLogout?.setOnClickListener {
            displayLogoutDialog()
        }
    }

    private fun showPurchaseGemsDialog(products: List<Products>, totalGems: String) {
        val dialog = MyGemsDialog(
            requireActivity(), products, totalGems, viewModelInstance
        )
        dialog.setListener(this)
        dialog.show()
    }

//    private fun setupRecyclerView() {
////        val photoList = ArrayList<ActivityPhotos>()
//        exploreListAdapter = ExploreListAdapter(getViewModel().exploreList, null)
//        mViewBinding?.rvexplore?.adapter = exploreListAdapter
//
//    }

    private fun navigateToSettingScreen() {
        val bundle = Bundle()
        mNavController!!.navigate(R.id.settingFragment, bundle)
    }

    private fun navigateToEditScreen(userData: UserData) {
        val bundle = Bundle().apply {
            putSerializable(AppConstants.EXTRAS.USER_DATA, userData) // Passing the userData
        }
        mNavController!!.navigate(R.id.editProfileFragment, bundle)
    }

    private fun navigateToProfileDetailsScreen(userData: UserData) {
        val currentUserId = getViewModel().getUserId()
        log("currentUserId : $currentUserId")
        if (userData.id == currentUserId) {
            showMessage("You are viewing your own profile!")
        } else {
            val totalGems = getViewModel().totalGems.get() ?: 0
            val bundle = Bundle().apply {
                putSerializable(
                    AppConstants.EXTRAS.USER_ID, userData.id.toString()
                ) // Passing the userData
                putInt(AppConstants.EXTRAS.TOTAL_GEMS, totalGems)
            }
            mNavController!!.navigate(R.id.profileDetailsFragment, bundle)
        }
    }

    private fun navigateToILikeOrLikesMeScreen(userData: UserData, from: Int) {
        val bundle = Bundle().apply {
            putInt(
                AppConstants.EXTRAS.FROM, from
            )
            putSerializable(
                AppConstants.EXTRAS.USER_ID, userData.id.toString()
            )
        }
        mNavController!!.navigate(R.id.toLikeFragment, bundle)
    }

    private fun navigateToFeedbackScreen() {
        val bundle = Bundle()
        mNavController!!.navigate(R.id.feedBackFragment, bundle)
    }

    private fun navigateToVipScreen() {
        val bundle = Bundle()
        mNavController!!.navigate(R.id.vipFragment, bundle)
    }

    private fun navigateToMyCoinCenterScreen() {
        val bundle = Bundle()
        mNavController!!.navigate(R.id.beamCenterFragment, bundle)
    }

    override fun onBack() {
        mNavController!!.navigateUp()
    }

    override fun profileSuccess(userData: UserData) {
        getViewModel().userData.set(userData)
        getViewModel().totalGems.set(userData.totalGems)
    }

    override fun productListFetchSuccessfully(dataList: List<Products>?) {
        dataList?.let { products ->
            val totalGems = (getViewModel().totalGems.get() ?: 0).coerceAtLeast(0)
            Log.d("PriceDebug", "Original products: ${products.map { it.productId to it.price }}")
            getViewModel().getNavigator()?.showLoading()
            // 1. First check if billing client is ready
            if (!billingClient.isReady) {
                Log.e("PriceDebug", "Billing client not connected!")
                Handler(Looper.getMainLooper()).postDelayed({
                    getViewModel().getNavigator()?.hideLoading()
                    showPurchaseGemsDialog(products, totalGems.toString())
                }, 2000)
                return@let
            }
            // 2. Get product IDs
            val productIds = products.mapNotNull { it.productId }

            // 3. Query prices
            val params = QueryProductDetailsParams.newBuilder()
                .setProductList(productIds.map { id ->
                    QueryProductDetailsParams.Product.newBuilder()
                        .setProductId(id)
                        .setProductType(BillingClient.ProductType.INAPP)
                        .build()
                })
                .build()

            billingClient.queryProductDetailsAsync(params) { billingResult, productDetailsList ->
                Log.d("PriceDebug", "Billing response: ${billingResult.responseCode}")


                when (billingResult.responseCode) {
                    BillingClient.BillingResponseCode.OK -> {
                        val updatedProducts = products.map { product ->
                            val newPrice = productDetailsList?.find { it.productId == product.productId }
                                ?.oneTimePurchaseOfferDetails?.formattedPrice ?: product.price

                            Log.d("PriceDebug", "Updated ${product.productId}: ${product.price} -> $newPrice")
                            product.copy(price = newPrice)
                        }
                        Handler(Looper.getMainLooper()).postDelayed({
                            getViewModel().getNavigator()?.hideLoading()
                            showPurchaseGemsDialog(updatedProducts, totalGems.toString())
                        }, 2000)
                    }

                    else -> {
                        Log.e("PriceDebug", "Failed to get prices: ${billingResult.debugMessage}")
                        Handler(Looper.getMainLooper()).postDelayed({
                            getViewModel().getNavigator()?.hideLoading()
                            showPurchaseGemsDialog(products, totalGems.toString())
                        }, 2000)
                    }
                }
            }
        }
    }

    override fun transactionVerifySuccessfully(response: TransactionVerifyResponse) {
        showMessage("Products Purchase successfully")
    }

    override fun transactionCreateSuccessfully(response: Transaction?) {
        showMessage("Gems Purchased successfully")
        getViewModel().profile()
    }

    private fun handleBackPress() {
        val callback: OnBackPressedCallback = object : OnBackPressedCallback(true) {
            override fun handleOnBackPressed() {
                onBack()
            }
        }
        requireActivity().onBackPressedDispatcher.addCallback(viewLifecycleOwner, callback)
    }
}