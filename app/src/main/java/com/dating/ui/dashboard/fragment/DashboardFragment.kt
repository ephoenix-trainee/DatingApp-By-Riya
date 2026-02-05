package com.dating.ui.dashboard.fragment

import android.graphics.Color
import android.os.Bundle
import android.view.View
import androidx.fragment.app.viewModels
import androidx.viewpager2.widget.ViewPager2
import androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
import com.dating.BR
import com.dating.R
import com.dating.data.model.intro.CheckCallAvailableRequest
import com.dating.data.model.intro.response.CheckCallAvailabiltyResponseData
import com.dating.data.model.intro.response.UserData
import com.dating.data.model.intro.response.UserListResponse
import com.dating.data.model.login.ProfileRequest
import com.dating.data.model.lookup.CommonKeyValue
import com.dating.databinding.FragmentDashboardBinding
import com.dating.ui.base.BaseFragment
import com.dating.ui.common.FilterDialog
import com.dating.ui.dashboard.fragment.adapter.RecommendedAdapter
import com.dating.utils.AppConstants
import com.google.gson.Gson

class DashboardFragment : BaseFragment<FragmentDashboardBinding, DashboardFragmentViewModel>(),
    DashboardFragmentNavigator, RecommendedAdapter.OnItemClickListener {

    private val viewModelInstance: DashboardFragmentViewModel by viewModels {
        viewModeFactory
    }
    private var mViewBinding: FragmentDashboardBinding? = null

    private var recommendedAdapter = RecommendedAdapter(ArrayList())
    private var dashboardPagerFragmentAdapter: DashboardPagerFragmentAdapter? = null
    private var videoUrl: String? = null

    override fun getBindingVariable(): kotlin.Int = BR.viewModel

    override fun getLayoutId(): kotlin.Int = R.layout.fragment_dashboard

    override fun getViewModel(): DashboardFragmentViewModel = viewModelInstance

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        mViewBinding = getViewDataBinding()
        viewModelInstance.setNavigator(this)
//        setStatusBarColor(R.color.white, true)
        toolbar()
        clickListener()
        init()
        getViewModel().profile(ProfileRequest(user_id = getViewModel().getUserId().toString()))
        log("UserId: ${getViewModel().getUserId()}")
        callAPI(false)
    }

    override fun onResume() {
        super.onResume()
        setStatusBarColor(R.color.white, true)
    }

    private fun init() {
        recommendedAdapter = RecommendedAdapter(ArrayList(), getViewModel().getMediaUrl(), this)
        mViewBinding!!.rvPhotos.adapter = recommendedAdapter

        mViewBinding!!.swipeRefreshLayout.setOnRefreshListener {
            callAPI(true)
        }

        dashboardPagerFragmentAdapter = DashboardPagerFragmentAdapter(
            childFragmentManager, lifecycle
        )
        // set Orientation in your ViewPager2
        mViewBinding!!.viewPagerDiscover.orientation = ViewPager2.ORIENTATION_VERTICAL
        mViewBinding!!.viewPagerDiscover.offscreenPageLimit = 1
        mViewBinding!!.viewPagerDiscover.adapter = dashboardPagerFragmentAdapter
//        mViewBinding!!.viewPagerDiscover.isUserInputEnabled = false

        mViewBinding?.viewPagerDiscover?.registerOnPageChangeCallback(object :
            OnPageChangeCallback() {
            override fun onPageSelected(position: Int) {
                super.onPageSelected(position)
            }

            override fun onPageScrollStateChanged(state: Int) {
                log("onPageScrollStateChanged STATE $state")
                if (getViewModel().isLastPosition.get() && state == 1) {
                }
            }
        })
    }

    private fun callAPI(isRefreshing: Boolean) {
        setRefreshEnableDisable(isRefreshing)
        getViewModel().userList()
    }

    private fun toolbar() {
//        mViewBinding!!.toolBarLayout.cvBack.visible()
////        mViewBinding!!.toolBarLayout.tvTitle.text = getString(R.string.dependent_info)
//        mViewBinding!!.toolBarLayout.cvBack.setOnClickListener { onBack() }
    }

    private fun clickListener() {
        mViewBinding!!.clFilter.setOnClickListener {
            filterDialog()
        }
        mViewBinding!!.tvRecommended.setOnClickListener {
            setStatusBarColor(R.color.lightBg, true).apply {
                getViewModel().onOptionSelected(0)
            }
        }
        mViewBinding!!.tvDiscover.setOnClickListener {
//            setStatusBarColor(R.color.transparent, false).apply {
//                getViewModel().onOptionSelected(1)
//            }
            requireActivity().window.apply {
                statusBarColor = Color.TRANSPARENT
            }
            getViewModel().onOptionSelected(1)
        }


    }
    override fun onBack() {
//        requireActivity().finish()
        mNavController!!.navigateUp()
    }

    override fun recommendedDataFetchSuccessfully(response: UserListResponse) {
        setRefreshEnableDisable(false)
        response.response.let { userData ->
            getViewModel().isDataEmpty.set(userData.isEmpty())
            recommendedAdapter.data = userData
            dashboardPagerFragmentAdapter!!.setIntroModels(
                data = userData,
                totalGems = getViewModel().totalGems.get() ?: 0,
                isSubscribe = getViewModel().isSubcribe.get()!!
            )
            log("DashboardFragment totalGEMS: ${getViewModel().totalGems.get() ?: 0}")
            log("DashboardFragment IsSubscribe: ${getViewModel().isSubcribe.get() ?: 0}")
        }
    }

    override fun onProfileItemClick(userData: UserData) {
        val totalGems = getViewModel().totalGems.get() ?: 0
        val isSubscribe = getViewModel().isSubcribe.get() ?: 0
        log("DashboardFragment","isSubscribe: $isSubscribe")
        log("DashboardFragment","ProfileItemClick: $totalGems")
        log("onProfileItemClick", "Access Token : ${getAccessToken()}")
        if (getAccessToken() == "") {
            showLoginPopUp()
            return
        }
        val bundle = Bundle().apply {
            putString(AppConstants.EXTRAS.USER_ID, userData.id.toString())
            putInt(AppConstants.EXTRAS.TOTAL_GEMS, totalGems!!)
            putInt(AppConstants.EXTRAS.IS_SUBSCRIBE, isSubscribe)
        }
        mNavController?.navigate(R.id.profileDetailsFragment, bundle)
    }

    override fun onVideoCallIconClick(userData: UserData) {
        log("onVideoCallIconClick", "User Data: ${Gson().toJson(userData)}")
//        val accessToken = getViewModel().getAccessToken()
        log("onVideoCallIconClick", "Access Token : ${getAccessToken()}")
        if (getAccessToken() == "") {
            showLoginPopUp()
            return
        } else {
            val userId = userData.id.toString()
            videoUrl = userData.videoItem?.videoUrl
            log("DashBoardFragment", "Video URL: $videoUrl")
            val totalGems = getViewModel().totalGems.get() ?: 0
            log("Recommended Total Gems : $totalGems")
            if (totalGems <= 0) {
                showMessage("Not enough Coins to Make a Video Call.")
                return
            } else {
                getViewModel().checkCallAvailable(CheckCallAvailableRequest(videoOwnerId = userId))
            }
        }
    }

    override fun onIsCallAvailableSuccessfully(
        userId: String?,
        checkCallAvailabiltyResponseData: CheckCallAvailabiltyResponseData
    ) {
        log("onIsCallAvailableSuccessfully called with callAvailable: ${checkCallAvailabiltyResponseData.callAvailable}")
        if (checkCallAvailabiltyResponseData.callAvailable == true) {
            val bundle = Bundle().apply {
                putString(AppConstants.EXTRAS.USER_ID, userId)
                putString(AppConstants.EXTRAS.VIDEO_URL, videoUrl.toString())
            }
//        mNavController?.navigate(R.id.videoCallChatScreenFragment, bundle)
            mNavController?.navigate(R.id.callingScreenFragment, bundle)
        } else {
            showMessage("User is Busy")
        }
    }

    private fun filterDialog() {
        FilterDialog(requireActivity(),
            getViewModel().minAge.get(),
            getViewModel().maxAge.get(),
            getViewModel().getCountryList(),
            getViewModel().selectedCountry.get(),
            object : FilterDialog.OnDialogSelectActivityFeelListener {
                override fun onFilterApply(minAge: Int, maxAge: Int, country: CommonKeyValue?) {
                    getViewModel().minAge.set(minAge)
                    getViewModel().selectedCountry.set(country)
                    getViewModel().maxAge.set(maxAge).apply {
                        callAPI(false)
                    }
                }
            }).show()
    }

    private fun setRefreshEnableDisable(isRefreshing: Boolean) {
        mViewBinding!!.swipeRefreshLayout.isRefreshing = isRefreshing
        getViewModel().isRefreshing.set(isRefreshing)
    }
}