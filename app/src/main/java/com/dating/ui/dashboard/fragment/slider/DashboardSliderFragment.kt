package com.dating.ui.dashboard.fragment.slider

import android.content.ContentValues.TAG
import android.graphics.Color
import android.os.Bundle
import android.util.Log
import android.view.View
import android.view.WindowManager
import androidx.activity.OnBackPressedCallback

import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import com.google.gson.Gson
import com.dating.BR
import com.dating.R
import com.dating.data.model.chat.SendMessageRequest
import com.dating.data.model.chat.response.SendMessageResponseData
import com.dating.data.model.intro.CheckCallAvailableRequest
import com.dating.data.model.intro.response.CheckCallAvailabiltyResponseData
import com.dating.data.model.intro.response.UserData
import com.dating.databinding.LayoutDashboardSliderBinding
import com.dating.ui.base.BaseFragment
import com.dating.utils.AppConstants
import com.dating.utils.extensions.loadImage

class DashboardSliderFragment(val mListener: OnSuccessListener? = null) :
    BaseFragment<LayoutDashboardSliderBinding, DashboardSliderFragmentViewModel>(),
    DashboardSliderFragmentNavigator {
    interface OnSuccessListener {
        fun onSuccess(position: Int, isIncremental: Boolean)
    }


    private var userData: UserData? = null
    private var totalGems: Int = 0
    private var isSubscribe: Int = 0
    private var mViewBinding: LayoutDashboardSliderBinding? = null

    private val viewModelInstance: DashboardSliderFragmentViewModel by viewModels {
        viewModeFactory
    }


    override fun getBindingVariable(): Int = BR.viewModel

    override fun getLayoutId(): Int = R.layout.layout_dashboard_slider

    override fun getViewModel(): DashboardSliderFragmentViewModel = viewModelInstance

    companion object {
        fun getInstance(
            userData: UserData?,
            position: Int,
            totalGems: Int,
            isSubscribe: Int,
            totalSize: Int,
            mListener: OnSuccessListener? = null,
        ): Fragment {
            val bundle = Bundle()
            bundle.putSerializable(AppConstants.EXTRAS.USER_DATA, userData)
            bundle.putInt(AppConstants.EXTRAS.POSITION, position)
            bundle.putInt(AppConstants.EXTRAS.TOTAL_GEMS, totalGems)
            Log.d(TAG, "getInstanceTotalGems: $totalGems")
            bundle.putInt(AppConstants.EXTRAS.IS_SUBSCRIBE, isSubscribe)
            Log.d(TAG, "getInstanceIsSubscribe: $isSubscribe")
            bundle.putInt(AppConstants.EXTRAS.TOOL_LIST_SIZE, totalSize)
            val dependentInfoSliderFragment = DashboardSliderFragment(mListener)
            dependentInfoSliderFragment.arguments = bundle
            return dependentInfoSliderFragment
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
//        requireActivity().window.decorView.systemUiVisibility =
//            (View.SYSTEM_UI_FLAG_LAYOUT_FULLSCREEN)
        if (arguments != null) {
            totalGems = arguments?.getInt(AppConstants.EXTRAS.TOTAL_GEMS, 0) ?: 0
            log("onCreate: total Gems: $totalGems")
            isSubscribe = arguments?.getInt(AppConstants.EXTRAS.IS_SUBSCRIBE, 0) ?: 0
            log("onCreate: Is Subscribe: $isSubscribe")
            userData = arguments?.getSerializable(AppConstants.EXTRAS.USER_DATA) as UserData?
            Log.d(TAG, "onCreate: userData = ${Gson().toJson(userData)}")
            getViewModel().currentPosition.set(arguments?.getInt(AppConstants.EXTRAS.POSITION, 0))
            getViewModel().toolListSize.set(
                arguments?.getInt(
                    AppConstants.EXTRAS.TOOL_LIST_SIZE, 0
                )
            ).also {
                val position = getViewModel().currentPosition.get()
                val isLastPOS = (position == ((getViewModel().toolListSize.get() ?: 0) - 1))
                getViewModel().isLastPosition.set(isLastPOS)
                getViewModel().isFirstPosition.set(position == 0)
            }
//            getViewModel().currentPosition.set(arguments?.getInt(AppConstants.EXTRAS.POSITION, 0))
        }
        if (isAdded) {
//            requireActivity().window.decorView.importantForAutofill =
//                View.IMPORTANT_FOR_AUTOFILL_NO_EXCLUDE_DESCENDANTS
        }

    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        mViewBinding = getViewDataBinding()
        viewModelInstance.setNavigator(this)
        requireActivity().window.apply {
            clearFlags(WindowManager.LayoutParams.FLAG_TRANSLUCENT_STATUS)
            addFlags(WindowManager.LayoutParams.FLAG_DRAWS_SYSTEM_BAR_BACKGROUNDS)
            statusBarColor = Color.TRANSPARENT
        }
        handleBackPress()
        findViewById()
        userData?.let {
            it.getOtherPhotos?.let { otherPhotos ->
                if (otherPhotos.isNotEmpty()) if (!otherPhotos?.first()?.name.isNullOrEmpty()) mViewBinding!!.ivPhoto.loadImage(
                    getViewModel().getMediaUrl().plus("${otherPhotos?.first()?.name}")
                )
            }
        }
//        clickListener()

    }
    override fun onResume() {
        super.onResume()
        requireActivity().window.apply {
            clearFlags(WindowManager.LayoutParams.FLAG_TRANSLUCENT_STATUS)
            addFlags(WindowManager.LayoutParams.FLAG_DRAWS_SYSTEM_BAR_BACKGROUNDS)
            statusBarColor = Color.TRANSPARENT
        }
    }
    private fun clickListener() {
        mViewBinding?.ivProfile?.setOnClickListener {
            log("DashboardSliderFragment","totalGems:{$totalGems}")
            if (getAccessToken() == ""){
                log("DashBoardSlider Onclick ivProfile","Access Token : ${getAccessToken()}")
                showLoginPopUp()
                return@setOnClickListener
            }else {
                navigateToProfileDetailsScreen()
            }
        }
        mViewBinding?.ivVideoCall?.setOnClickListener {
            if (getAccessToken() == ""){
                log("DashboardSlider Onclick VideoCall","Access Token : ${getAccessToken()}")
                showLoginPopUp()
                return@setOnClickListener
            }else {
                if (totalGems <= 0) {
                    showMessage("Not enough Coins to Make a Call.")
                } else {
                    getViewModel().checkCallAvailable(CheckCallAvailableRequest(videoOwnerId = userData?.id.toString()))
                    log("VideoOwnerId:${userData?.id.toString()}")
                }
            }
        }
        mViewBinding?.ivHiMessage?.setOnClickListener {
            if (getAccessToken() == ""){
                log("DashBoardSlider Onclick ivHiMessage","Access Token : ${getAccessToken()}")
                showLoginPopUp()
                return@setOnClickListener
            }else {
                if (isSubscribe == 1) {
                    val message = "Hi!"
                    userData.let {
                        getViewModel().sendMessage(
                            SendMessageRequest(
                                toId = userData?.id,
                                message = message
                            ), userData
                        )
                    }
                } else {
                    navigateToChatDetails()
                }
            }
        }
    }

    override fun sendHiMessageSuccess(
        sendMessageResponseData: SendMessageResponseData,
        userData: UserData?
    ) {
        navigateToChatDetails()
    }

    private fun navigateToChatDetails() {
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

    override fun onIsCallAvailableSuccessfully(checkCallAvailabiltyResponseData: CheckCallAvailabiltyResponseData) {
        if (checkCallAvailabiltyResponseData.callAvailable == true) {
            navigateToVideoCallChatScreen()
        } else {
            showMessage("User Is Busy")
        }
    }

    override fun onBack() {
//        mNavController!!.navigateUp()
        activity?.finish()
    }

    private fun navigateToVideoCallChatScreen() {
        val bundle = Bundle().apply {
            putString(AppConstants.EXTRAS.USER_ID, userData?.id.toString())
            putString(AppConstants.EXTRAS.VIDEO_URL, userData?.videoItem?.videoUrl.toString())
            log("DashboardSlider","Video : ${userData?.videoItem?.videoUrl.toString()}")
        }
        mNavController?.navigate(R.id.callingScreenFragment, bundle)
    }

    private fun navigateToProfileDetailsScreen() {
        val bundle = Bundle().apply {
            putString(AppConstants.EXTRAS.USER_ID, userData?.id.toString())
            putInt(AppConstants.EXTRAS.TOTAL_GEMS, totalGems)
            putInt(AppConstants.EXTRAS.IS_SUBSCRIBE, isSubscribe)
            log("DashboardSliderFragment","UserID:{${userData?.id.toString()}}")
            log("DashboardSliderFragment","totalGems:{$totalGems}")
            log("DashboardSliderFragment","IS_SUBSCRIBE:{$isSubscribe}")
        }
        mNavController?.navigate(R.id.profileDetailsFragment, bundle)
    }

    private fun findViewById() {
        log("introModel>> " + Gson().toJson(userData))
        if (userData != null) {
            userData?.let {
                mViewBinding?.userData = userData
                clickListener()
            }
        }
    }

}