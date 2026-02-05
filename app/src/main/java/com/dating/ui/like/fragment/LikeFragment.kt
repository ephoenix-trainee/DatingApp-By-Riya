package com.dating.ui.like.fragment

import android.os.Bundle
import android.view.View
import androidx.activity.OnBackPressedCallback
import androidx.fragment.app.viewModels
import com.dating.BR
import com.dating.R
import com.dating.data.model.intro.CheckCallAvailableRequest
import com.dating.data.model.intro.response.CheckCallAvailabiltyResponseData
import com.dating.data.model.intro.response.UserData
import com.dating.data.model.login.ProfileRequest
import com.dating.databinding.FragmentLikeBinding
import com.dating.ui.base.BaseFragment
import com.dating.ui.like.fragment.adapter.ILikeListAdapter
import com.dating.utils.AppConstants

class LikeFragment : BaseFragment<FragmentLikeBinding, LikeFragmentViewModel>(),
    LikeFragmentNavigator, ILikeListAdapter.OnItemClickListener {

    private val viewModelInstance: LikeFragmentViewModel by viewModels {
        viewModeFactory
    }
    private var mViewBinding: FragmentLikeBinding? = null

    private lateinit var iLikeListAdapter: ILikeListAdapter

    private lateinit var likeMeListAdapter: ILikeListAdapter


    override fun getBindingVariable(): kotlin.Int = BR.viewModel

    override fun getLayoutId(): kotlin.Int = R.layout.fragment_like

    override fun getViewModel(): LikeFragmentViewModel = viewModelInstance

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        if (arguments?.containsKey(AppConstants.EXTRAS.FROM) == true) {
            getViewModel().selectedOption.set(arguments?.getInt(AppConstants.EXTRAS.FROM))
        }
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        mViewBinding = getViewDataBinding()
        viewModelInstance.setNavigator(this)
        handleBackPress()
        setStatusBarColor(R.color.white)
        toolbar()
        clickListener()
        init()
        getViewModel().profile(ProfileRequest(user_id = getViewModel().getUserId().toString()))
        callAPI(false)
    }

    private fun init() {
        iLikeListAdapter = ILikeListAdapter(ArrayList(), this)
        mViewBinding?.rvILike?.adapter = iLikeListAdapter

        likeMeListAdapter = ILikeListAdapter(ArrayList(), this)
        mViewBinding?.rvLikeMe?.adapter = likeMeListAdapter

        mViewBinding!!.swipeRefreshLayout.setOnRefreshListener {
            callAPI(true)
        }
    }

    private fun callAPI(isRefreshing: Boolean) {
        setRefreshEnableDisable(isRefreshing)
        if (getViewModel().selectedOption.get() == AppConstants.FROM.FAVOURITE) {
            getViewModel().favouriteList()
        } else {
            getViewModel().likedMeList()
        }
    }

    private fun toolbar() {
//        mViewBinding!!.toolBarLayout.cvBack.visible()
////        mViewBinding!!.toolBarLayout.tvTitle.text = getString(R.string.dependent_info)
//        mViewBinding!!.toolBarLayout.cvBack.setOnClickListener { onBack() }
    }

    private fun clickListener() {

        mViewBinding!!.cvBackArrow.setOnClickListener {
            onBack()
        }
        mViewBinding!!.tvILike.setOnClickListener {
            getViewModel().selectedOption.set(AppConstants.FROM.FAVOURITE).apply {
                callAPI(false)
            }
        }
        mViewBinding!!.tvLikeMe.setOnClickListener {
            getViewModel().selectedOption.set(AppConstants.FROM.LIKEDME).apply {
                callAPI(false)
            }
        }
    }

    private fun setRefreshEnableDisable(isRefreshing: Boolean) {
        mViewBinding!!.swipeRefreshLayout.isRefreshing = isRefreshing
        getViewModel().isRefreshing.set(isRefreshing)
    }


    override fun onBack() {
        mNavController!!.popBackStack()
    }

    override fun favouriteListFetchSuccessfully(dataList: List<UserData>?) {
        setRefreshEnableDisable(false)
        getViewModel().isDataEmpty.set(dataList?.isEmpty() == true)
        if (dataList != null) {
            iLikeListAdapter.data = dataList
        }
    }

    override fun likedMeListFetchSuccessfully(dataList: List<UserData>?) {
        setRefreshEnableDisable(false)
        getViewModel().isDataEmpty.set(dataList?.isEmpty() == true)
        if (dataList != null) {
            likeMeListAdapter.data = dataList
        }
    }

    override fun onChatPress(userData: UserData) {
        val isSubscribe = getViewModel().isSubscribe.get()?:0
        log("OnChatPress","Is Subscribe : $isSubscribe")
        val bundle = Bundle().apply {
            userData?.let {
                it.id?.let { it1 -> putInt(AppConstants.EXTRAS.TO_ID, it1) }
                putString(AppConstants.EXTRAS.TO_USER_NAME, it.name)
                putString(AppConstants.EXTRAS.TO_PROFILE_PIC, it.profilePicUrl)
                putInt(AppConstants.EXTRAS.IS_SUBSCRIBE,isSubscribe)
            }
        }
        mNavController?.navigate(R.id.toChatDetailsFragment, bundle)
    }

    override fun onVideoPress(data: UserData) {
        getViewModel().videoUrl.set(data.videoItem?.videoUrl)
        log("OnVideoPress","Data:${data}")
        val totalGems = getViewModel().totalGems.get() ?: 0
        log("LikeFragment","onVideoPress: TotalGems$totalGems")
        if (totalGems <= 0){
            log("OnVideoPress","TotalGems : ${totalGems}")
            showMessage("Not enough Coins to Make a Video Call.")
        }else {
           getViewModel().checkCallAvailable(CheckCallAvailableRequest(videoOwnerId = data.id.toString()))
//            val bundle = Bundle().apply {
//                data?.let {
//                    it.id.let { it1 -> putString(AppConstants.EXTRAS.USER_ID, it1.toString()) }
//                    putString(AppConstants.EXTRAS.VIDEO_URL, it.videoItem?.videoUrl)
//                    log("LikeFragment","ONCLICK VIDEOCALL: ${data.id}")
//                    log("LikeFragment","ONCLICK VIDEOCALL: ${data.videoItem?.videoUrl}")
//                }
//            }
//            mNavController?.navigate(R.id.callingScreenFragment, bundle)
        }
    }
    override fun onIsCallAvailableSuccessfully(
        userId: String?,
        checkCallAvailabiltyResponseData: CheckCallAvailabiltyResponseData
    ) {
        log("onIsCallAvailableSuccessfully called with callAvailable: ${checkCallAvailabiltyResponseData.callAvailable}")
        if (checkCallAvailabiltyResponseData.callAvailable == true) {
            val videoUrl = getViewModel().videoUrl.get() ?: ""  // Get actual value
            val bundle = Bundle().apply {
                putString(AppConstants.EXTRAS.USER_ID, userId)
                putString(AppConstants.EXTRAS.VIDEO_URL, videoUrl)
            }
            log("LikeFragment","ONCLICK VIDEOCALL: ${userId}")
            log("LikeFragment","ONCLICK VIDEOCALL: ${getViewModel().videoUrl}")
//        mNavController?.navigate(R.id.videoCallChatScreenFragment, bundle)
            mNavController?.navigate(R.id.callingScreenFragment, bundle)
        } else {
            showMessage("User is Busy")
        }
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