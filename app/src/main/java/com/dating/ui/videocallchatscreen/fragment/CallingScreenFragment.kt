package com.dating.ui.videocallchatscreen.fragment

import android.Manifest
import android.content.pm.PackageManager
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.view.View
import androidx.activity.OnBackPressedCallback
import androidx.camera.core.CameraSelector
import androidx.camera.core.Preview
import androidx.camera.lifecycle.ProcessCameraProvider
import androidx.core.app.ActivityCompat
import androidx.core.content.ContextCompat
import androidx.fragment.app.viewModels
import androidx.navigation.fragment.findNavController
import com.dating.BR
import com.dating.R
import com.dating.databinding.FragmentCallingScreenBinding
import com.dating.databinding.FragmentVideoCallChatScreenBinding
import com.dating.ui.base.BaseFragment
import com.dating.utils.AppConstants
import com.google.android.exoplayer2.ExoPlayer
import com.google.android.exoplayer2.MediaItem
import com.google.android.exoplayer2.Player
import java.util.concurrent.ExecutorService
import java.util.concurrent.Executors

class CallingScreenFragment :
    BaseFragment<FragmentCallingScreenBinding, CallingScreenFragmentViewModel>(),
    CallingScreenFragmentNavigator {

    private val viewModelInstance: CallingScreenFragmentViewModel by viewModels {
        viewModeFactory
    }
    private var videoId: Int? = null

    private var handler: Handler = Handler(Looper.getMainLooper())

    private var apiCalled = false

    private var mViewBinding: FragmentCallingScreenBinding? = null

    override fun getBindingVariable(): kotlin.Int = BR.viewModel

    override fun getLayoutId(): kotlin.Int = R.layout.fragment_calling_screen

    override fun getViewModel(): CallingScreenFragmentViewModel = viewModelInstance
    private lateinit var cameraExecutor: ExecutorService

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        if (arguments != null) {
            val userId = arguments?.getString(AppConstants.EXTRAS.USER_ID)
            getViewModel().userId.set(userId)
            val videoUrl = arguments?.getString(AppConstants.EXTRAS.VIDEO_URL)
            getViewModel().videoUrl.set(videoUrl.toString())
        }
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        mViewBinding = getViewDataBinding()
        viewModelInstance.setNavigator(this)
        showCallingScreenForDuration(2000)
        handleBackPress()
    }
    private fun toolbar() {
    }

    private fun clickListener() {

    }

    private fun showCallingScreenForDuration(duration: Long) {
        // You can add any animation or progress indicator here before navigating
        handler.postDelayed({
            val bundle = Bundle().apply {
                putString(AppConstants.EXTRAS.USER_ID, getViewModel().userId.get())
                putString(AppConstants.EXTRAS.VIDEO_URL, getViewModel().videoUrl.get())
            }
             navigateToVideocallScreen(bundle)
        }, duration)
    }

    private fun navigateToVideocallScreen(bundle: Bundle) {
        log("CallingScreenFragment","Bundle : $bundle")
        val videoUrl = getViewModel().videoUrl.get()
//        val videoUrl = "https://muzyvideo.com/muzyvideo/public/uploads/users_media/LH9gzZoQj5Gqy9lULcKrfo4mN4bXfB.mp4"//TODO REMEMBER TO UNCOMMENT THIS LINE
        log("CallingScreen","VideoUrl:$videoUrl")
        if (videoUrl.isNullOrEmpty() || videoUrl.equals("null", ignoreCase = true)) {
            //TODO Only videoUrl.isNullOrEmpty() condition is not working
            log("CallingScreen", "VideoUrl is null or empty. Aborting navigation.")
            showMessage("Sorry,User is not Available")   //Video is coming Null
            onBack()
        }
        else{
            log("CallingScreen", "Navigating to video call screen with VideoUrl: $videoUrl")
            mNavController?.navigate(R.id.videoCallChatScreenFragment, bundle)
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

    override fun onBack() {
        mNavController!!.navigateUp()
    }
}