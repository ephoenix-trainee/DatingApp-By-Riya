package com.dating.ui.explore.fragment

import android.os.Bundle
import android.view.View
import androidx.activity.OnBackPressedCallback
import androidx.fragment.app.viewModels
import com.dating.BR
import com.dating.R
import com.dating.data.model.chat.SendMessageRequest
import com.dating.data.model.chat.response.SendMessageResponseData
import com.dating.data.model.intro.response.UserData
import com.dating.data.model.login.ProfileRequest
import com.dating.databinding.FragmentExploreBinding
import com.dating.ui.base.BaseFragment
import com.dating.ui.explore.fragment.adapter.ExploreListAdapter
import com.dating.utils.AppConstants

class ExploreFragment : BaseFragment<FragmentExploreBinding, ExploreFragmentViewModel>(),
    ExploreFragmentNavigator, ExploreListAdapter.OnItemClickListener {

    private val viewModelInstance: ExploreFragmentViewModel by viewModels {
        viewModeFactory
    }
    private var mViewBinding: FragmentExploreBinding? = null

    private lateinit var exploreListAdapter: ExploreListAdapter


    override fun getBindingVariable(): kotlin.Int = BR.viewModel

    override fun getLayoutId(): kotlin.Int = R.layout.fragment_explore

    override fun getViewModel(): ExploreFragmentViewModel = viewModelInstance


    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        mViewBinding = getViewDataBinding()
        viewModelInstance.setNavigator(this)
        setStatusBarColor(R.color.white,true)
        toolbar()
        clickListener()
        init()
        callAPI(false)
        handleBackPress()
    }

    private fun callAPI(isRefreshing: Boolean) {
        getViewModel().profile(ProfileRequest(getViewModel().getUserId().toString()))
        log("Explore Fragment: User id = ${getViewModel().getUserId()}")
        setRefreshEnableDisable(isRefreshing)
        getViewModel().userList()
    }

    private fun toolbar() {
//        mViewBinding!!.toolBarLayout.cvBack.visible()
////        mViewBinding!!.toolBarLayout.tvTitle.text = getString(R.string.dependent_info)
//        mViewBinding!!.toolBarLayout.cvBack.setOnClickListener { onBack() }
    }

    private fun clickListener() {

    }

    private fun init() {
        exploreListAdapter = ExploreListAdapter(ArrayList(), getViewModel().getMediaUrl(), this)
        mViewBinding?.rvExplore?.adapter = exploreListAdapter
        mViewBinding!!.swipeRefreshLayout.setOnRefreshListener {
            callAPI(true)
        }

    }


    override fun onBack() {
        mNavController!!.navigateUp()
    }

    private fun setRefreshEnableDisable(isRefreshing: Boolean) {
        mViewBinding!!.swipeRefreshLayout.isRefreshing = isRefreshing
        getViewModel().isRefreshing.set(isRefreshing)
    }

    override fun exploreDataFetchSuccessfully(dataList: List<UserData>) {
        setRefreshEnableDisable(false)
        getViewModel().isDataEmpty.set(dataList.isEmpty())
        exploreListAdapter.data = dataList
    }

    override fun onImageClick(imgUrl: String) {

    }

    override fun onProfileClick(userData: UserData) {
        if (getAccessToken() == ""){
            showLoginPopUp()
            return
        }else {
            var totalGems = getViewModel().totalGems.get()?: 0
            log("ExploreFragment","TotalGems : $totalGems")
            val bundle = Bundle().apply {
                putString(AppConstants.EXTRAS.USER_ID, userData.id.toString())
                putInt(AppConstants.EXTRAS.TOTAL_GEMS, totalGems)
            }
            mNavController?.navigate(R.id.profileDetailsFragment, bundle)
        }
    }

    override fun onSendHiMessage(userData: UserData) {
        if (getAccessToken() == ""){
            showLoginPopUp()
            return
        }else {
            val isSubscribe = getViewModel().isSubcribe.get() ?: 0
            log("Is Subscribe (Yes: 1,No: 0) : $isSubscribe")
            if (isSubscribe == 1) {
                val message = "Hi!"
                userData.let {
                    getViewModel().sendMessage(
                        SendMessageRequest(
                            toId = userData.id,
                            message = message
                        ), userData
                    )
                }
            } else {
                navigateToChatDetails(userData)
            }
        }
//        val message = if (isSubscribe == 1) "Hi!" else ""
//        userData.let {
//            getViewModel().sendMessage(
//                SendMessageRequest(
//                    toId = userData.id, message = message
//                ), userData
//            )
//        }
    }

    override fun sendHiMessageSuccess(
        sendMessageResponseData: SendMessageResponseData, userData: UserData?
    ) {
        navigateToChatDetails(userData)
    }

    private fun navigateToChatDetails(userData: UserData?) {
        val isSubscribe = getViewModel().isSubcribe.get() ?: 0
        log("IsSubscribe (Yes: 1,No: 0) : $isSubscribe")
        val bundle = Bundle().apply {
            userData?.let {
                it.id?.let { it1 -> putInt(AppConstants.EXTRAS.TO_ID, it1) }
                putString(AppConstants.EXTRAS.TO_USER_NAME, it.name)
                putString(AppConstants.EXTRAS.TO_PROFILE_PIC, it.profilePicUrl)
            }
            putInt(AppConstants.EXTRAS.IS_SUBSCRIBE, isSubscribe)
        }
        mNavController?.navigate(R.id.toChatDetailsFragment, bundle)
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