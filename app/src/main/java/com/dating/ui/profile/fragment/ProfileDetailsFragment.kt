package com.dating.ui.profile.fragment

import android.os.Bundle
import android.util.Log
import android.view.View
import android.widget.PopupMenu
import androidx.activity.OnBackPressedCallback
import androidx.appcompat.app.AlertDialog
import androidx.fragment.app.viewModels
import com.dating.BR
import com.dating.R
import com.dating.data.model.chat.SendMessageRequest
import com.dating.data.model.chat.response.SendMessageResponseData
import com.dating.data.model.intro.AddToFavouriteRequest
import com.dating.data.model.intro.CheckCallAvailableRequest
import com.dating.data.model.intro.RemoveToFavouriteRequest
import com.dating.data.model.intro.UserBlockRequest
import com.dating.data.model.intro.response.CheckCallAvailabiltyResponseData
import com.dating.data.model.intro.response.UserData
import com.dating.data.model.login.ProfileRequest
import com.dating.databinding.FragmentProfileDetailsBinding
import com.dating.ui.base.BaseFragment
import com.dating.ui.profile.fragment.adapter.InterestTagListAdapter
import com.dating.ui.profile.fragment.adapter.LanguagesListAdapter
import com.dating.ui.profile.fragment.adapter.ProfileImageListAdapter
import com.dating.utils.AppConstants
import com.dating.utils.extensions.loadImageUrl

class ProfileDetailsFragment :
    BaseFragment<FragmentProfileDetailsBinding, ProfileDetailsFragmentViewModel>(),
    ProfileDetailsFragmentNavigator, ProfileImageListAdapter.OnItemClickListener {

    private val viewModelInstance: ProfileDetailsFragmentViewModel by viewModels {
        viewModeFactory
    }
    private var mViewBinding: FragmentProfileDetailsBinding? = null

    private var videoUrl: String ? = ""

    override fun getBindingVariable(): Int = BR.viewModel

    override fun getLayoutId(): Int = R.layout.fragment_profile_details

    override fun getViewModel(): ProfileDetailsFragmentViewModel = viewModelInstance

    private lateinit var imgListAdapter: ProfileImageListAdapter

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
        callProfileAPI()
    }

    private fun callProfileAPI() {
        getViewModel().profile(ProfileRequest(user_id = userId()))
    }
    private fun totalGems(): Int {
        return arguments?.getInt(AppConstants.EXTRAS.TOTAL_GEMS) ?: 0
    }

    private fun isSubscribe(): Int {
        return arguments?.getInt(AppConstants.EXTRAS.IS_SUBSCRIBE) ?: 0
    }

    private fun userId(): String {
        return arguments?.getString(AppConstants.EXTRAS.USER_ID) ?: ""
    }

    private fun handleBackPress() {
        val callback: OnBackPressedCallback = object : OnBackPressedCallback(true) {
            override fun handleOnBackPressed() {
                onBack()
            }
        }
        requireActivity().onBackPressedDispatcher.addCallback(viewLifecycleOwner, callback)
    }

//    private fun toolbar() {
//        mViewBinding!!.toolBarLayout.cvBackArrow.visible()
////        mViewBinding!!.toolBarLayout.tvTitle.text = getString(R.string.dependent_info)
//        mViewBinding!!.toolBarLayout.cvBackArrow.setOnClickListener { onBack() }
//    }

    private fun clickListener() {
        mViewBinding?.ivBackIcon?.setOnClickListener {
            onBack()
        }
        mViewBinding?.ivDotIcon?.setOnClickListener { view ->
            popupMenu(view)
        }
        mViewBinding?.ivLike?.setOnClickListener {
            if (userData()?.liked == true) {
                // If already liked, call removeToFav
                getViewModel().removeToFav(RemoveToFavouriteRequest(toId = userId()))
            } else {
                // If not liked, call addToFav
                getViewModel().addToFav(AddToFavouriteRequest(toId = userId()))
            }
        }
        mViewBinding?.clSayHii?.setOnClickListener {
            log("ProfileDetailsFragment", "${isSubscribe()}")
            if (isSubscribe() == 1) {
                userData()?.let {
                    getViewModel().sendMessage(
                        SendMessageRequest(
                            toId = it.id, message = "Hi!"
                        ),
                        userData()
                    )
                }
            } else {
                // If not subscribed, navigate without sending a message
                navigateToChatDetails(userData())
            }
        }
        mViewBinding?.clVideoCall?.setOnClickListener {
            log("ProfileDetailsFragment", "Total Gems:${totalGems()}")
            if (totalGems() <= 0) {
                showMessage("Not enough Coins to Make a Video Call.")
                return@setOnClickListener
            } else {
                getViewModel().checkCallAvailable(CheckCallAvailableRequest(videoOwnerId = userId()))
            }
        }
    }

    private fun popupMenu(anchorView: View) {
        val popup = PopupMenu(anchorView.context, anchorView)
        popup.menuInflater.inflate(R.menu.popup_menu, popup.menu)

        popup.setOnMenuItemClickListener { item ->
            when (item.itemId) {
                R.id.menu_block -> {
                    displayBlockDialog()
                    // Handle the "Block" option click here
                    // Perform block functionality
                    true
                }

                else -> false
            }
        }
        popup.show()
    }

    private fun displayBlockDialog() {
        val alertDialog = AlertDialog.Builder(requireContext(), R.style.AlertDialogTheme).create()
        alertDialog.setMessage(resources.getString(R.string.block_message))
        alertDialog.setButton(
            AlertDialog.BUTTON_NEGATIVE, resources.getString(R.string.cancel)
        ) { dialog, which -> }
        alertDialog.setButton(
            AlertDialog.BUTTON_POSITIVE, resources.getString(R.string.block)
        ) { dialog, which -> callUserBlockAPI() }
        alertDialog.show()
    }

    private fun callUserBlockAPI() {
        getViewModel().userBlock(UserBlockRequest(userId = userId()))
    }

    override fun addToFavouriteSuccess() {
        callProfileAPI()
    }

    override fun removeFromFavouriteSuccess() {
        callProfileAPI()
    }

    override fun userBlockSuccess() {
        onBack()
    }

    override fun onIsCallAvailableSuccessfully(
        userId: String?,
        checkCallAvailabiltyResponseData: CheckCallAvailabiltyResponseData
    ) {
        log("onIsCallAvailableSuccessfully called with callAvailable: ${checkCallAvailabiltyResponseData.callAvailable}")
        if (checkCallAvailabiltyResponseData.callAvailable == true) {
            val bundle = Bundle().apply {
                putString(AppConstants.EXTRAS.USER_ID, userId)
                putString(AppConstants.EXTRAS.VIDEO_URL, videoUrl)
            }
            mNavController?.navigate(R.id.callingScreenFragment, bundle)
        } else {
            showMessage("User is Busy")
        }
    }

    override fun sendHiMessageSuccess(
        sendMessageResponseData: SendMessageResponseData,
        userData: UserData?
    ) {
        navigateToChatDetails(userData)
    }

    private fun navigateToChatDetails(userData: UserData?) {
        val bundle = Bundle().apply {
            userData?.let {
                it.id?.let { it1 -> putInt(AppConstants.EXTRAS.TO_ID, it1) }
                putString(AppConstants.EXTRAS.TO_USER_NAME, it.name)
                putString(AppConstants.EXTRAS.TO_PROFILE_PIC, it.profilePicUrl)
                putInt(AppConstants.EXTRAS.IS_SUBSCRIBE, isSubscribe())
            }
        }
        mNavController?.navigate(R.id.toChatDetailsFragment, bundle)
    }

    private fun userData(): UserData? {
        return getViewModel().userData.get()
    }

    override fun onBack() {
        mNavController!!.navigateUp()
    }

    override fun profileSuccess(userData: UserData) {
        videoUrl = userData.videoItem?.videoUrl
        userData?.let {
            getViewModel().isDataEmpty.set(false)
//            val videoUrl = userData.video?.videoUrl
//            val videoUrl = "http://commondatastorage.googleapis.com/gtv-videos-bucket/sample/ForBiggerMeltdowns.mp4"
//            Log.d("ProfileDetailsFragment", "Video URL: $videoUrl")
            getViewModel().userData.set(userData)
            it.getOtherPhotos?.let { otherPhotos ->
                imgListAdapter =
                    ProfileImageListAdapter(
                        otherPhotos,
                        mediaBaseUrl = getViewModel().getMediaUrl(),
                        fromExplore = false,
//                        video = videoUrl.toString(),
                        mListener = this
                    )
                mViewBinding?.rvImages?.adapter = imgListAdapter
                mViewBinding?.ivImage?.let {
                    if (otherPhotos.isNotEmpty()) {
                        it.loadImageUrl(
                            otherPhotos[0].imageUrl
                        )
                    }
                }
            }
            mViewBinding?.rvLanguages?.adapter = LanguagesListAdapter(it.languageList(), null)
            mViewBinding?.rvTags?.adapter = InterestTagListAdapter(it.tagList(), null)
        }
    }

    override fun onImageClick(imgUrl: String) {
        val selectedPhoto = imgListAdapter.data.find { it.imageUrl == imgUrl }
//        val isSubscribe = userData()?.subscriptionStatus
        log("onImageClick isSubscribe: ${isSubscribe()}")
        selectedPhoto?.let {
            if (it.accessType == "private") {
                if (isSubscribe() == 1) {
                    mViewBinding?.ivImage?.loadImageUrl(imgUrl)
                } else {
                    showMessage("Subscription needed to view this content")
                }
//                showMessage("Subscription needed to view this content")
            } else {
                mViewBinding?.ivImage?.loadImageUrl(imgUrl)
            }
        }
//        mViewBinding?.ivImage?.loadImageUrl(imgUrl)
    }

    override fun onVideoClick(videoUrl: String) {
        val selectedPhoto = imgListAdapter.data.find { it.imageUrl == videoUrl }
//        val isSubscribe = userData()?.subscriptionStatus
        log("onVideoClick isSubscribe: ${isSubscribe()}")
        selectedPhoto?.let {
            if (it.accessType == "private") {
                if (isSubscribe() == 1) {
                    mViewBinding?.ivImage?.setImageResource(R.drawable.ic_video_background)
                    navigateToVideoPlayerScreen(videoUrl)
                } else {
                    showMessage("Subscription needed to view this content")
                }
//                showMessage("Subscription needed to view this content")
            } else {
                mViewBinding?.ivImage?.setImageResource(R.drawable.ic_video_background)
                navigateToVideoPlayerScreen(videoUrl)
            }
        }
    }

    private fun navigateToVideoPlayerScreen(videoUrl: String) {
        val bundle = Bundle().apply {
            putString(AppConstants.EXTRAS.VIDEO_URL, videoUrl)
        }
        Log.d("navigateToVideoPlayerScreen", "Navigating with bundle: $bundle")
        mNavController?.navigate(R.id.toVideoPlayerScreenFragment, bundle)
    }

}