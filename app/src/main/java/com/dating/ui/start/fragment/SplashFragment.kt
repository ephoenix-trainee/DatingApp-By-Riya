package com.dating.ui.start.fragment

import android.content.Intent
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.text.TextUtils
import android.view.View
import androidx.activity.OnBackPressedCallback
import androidx.appcompat.app.AlertDialog
import androidx.core.content.ContextCompat
import androidx.fragment.app.viewModels
import com.dating.BR
import com.dating.BuildConfig
import com.dating.R
import com.dating.data.model.intro.response.UserData
import com.dating.data.model.lookup.application.AppVersion
import com.dating.databinding.FragmentSplashBinding
import com.dating.ui.base.BaseFragment
import com.dating.ui.dashboard.DashboardActivity
import com.dating.utils.CommonUtils
import kotlin.system.exitProcess

class SplashFragment : BaseFragment<FragmentSplashBinding, SplashFragmentViewModel>(),
    SplashFragmentNavigator {

    private val viewModelInstance: SplashFragmentViewModel by viewModels {
        viewModeFactory
    }
    private var mViewBinding: FragmentSplashBinding? = null
    override fun getBindingVariable(): Int = BR.viewModel

    override fun getLayoutId(): Int = R.layout.fragment_splash

    override fun getViewModel(): SplashFragmentViewModel = viewModelInstance

    private var SCREEN_DELAY: Long = 2000

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        mViewBinding = getViewDataBinding()
        viewModelInstance.setNavigator(this)

        saveDeviceInfo()
        handleBackPress()
        setAppColor()
        clickListener()
        init()
//        if (BuildConfig.DEBUG){
//            navigateToNextScreen()
//        }else
        if (TextUtils.isEmpty(getViewModel().getMediaUrl()))
            getViewModel().config()
        else
            navigateToNextScreen()
    }

    fun init() {
    }


    private fun clickListener() {
    }

    private fun updateApp() {
        CommonUtils.openAppInGooglePlay(requireActivity())
        exitApplication()
    }


    private fun setAppColor() {
        getViewModel().getDataManager()
            .setAppColor(ContextCompat.getColor(requireActivity(), R.color.dark_green))
        getViewModel().getDataManager().setAppColorString(resources.getString(R.string.themeColor))
    }

    private fun saveDeviceInfo() {
        getViewModel().setContinuousToken(null)
        try {
            if (TextUtils.isEmpty(getViewModel().getDataManager().getDeviceInfo())) {
                getViewModel().getDataManager().saveDeviceInfo(
                    CommonUtils.getDeviceName()
                        .toString() + "||" + CommonUtils.getOsVersionAndCode() + "||" + CommonUtils.getAndroidDeviceId() + "||" + CommonUtils.getAppVersion()
                )
            }
        } catch (e: Exception) {
            e.printStackTrace()
        }
        //TODO
//        if (getViewModel().getDataManager().getAndroidAppInstallDateInSeconds() == 0L) {
//            val currentDate = System.currentTimeMillis()
//            getViewModel().getDataManager().setAndroidAppInstallDateInSeconds(currentDate)
//        } else {
//            val firstLaunchDate =
//                getViewModel().getDataManager().getAndroidAppInstallDateInSeconds()
//            val currentDate = System.currentTimeMillis()
//            val daysSinceFirstLaunch = TimeUnit.MILLISECONDS.toDays(currentDate - firstLaunchDate)
//
//            if (daysSinceFirstLaunch > 20) {
//                requireActivity().finishAffinity() // Close the app or disable features
//                return
//            }
//        }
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
//        requireActivity().finish()
        mNavController?.navigateUp()
    }

    override fun displayAppUpdateDialog(androidAppVersion: AppVersion) {
        val alertDialog = AlertDialog.Builder(
            requireActivity(), R.style.AlertDialogTheme
        ).create()
        alertDialog.setTitle(resources.getString(R.string.app_update))
        alertDialog.setMessage(
            String.format(
                resources.getString(R.string.new_version), resources.getString(R.string.app_name)
            ).plus("\n\n").plus(androidAppVersion.releaseNote)
        )
        alertDialog.setButton(
            AlertDialog.BUTTON_NEGATIVE, resources.getString(R.string.exit)
        ) { dialog, which -> exitApplication() }
        alertDialog.setButton(
            AlertDialog.BUTTON_POSITIVE, resources.getString(R.string.update)
        ) { dialog, which ->
            CommonUtils.openAppInGooglePlay(requireActivity())
            exitApplication()
        }
        alertDialog.setCanceledOnTouchOutside(false)
        alertDialog.setCancelable(false)
        alertDialog.show()
    }

    private fun exitApplication() {
        // Exit
        requireActivity().finishAffinity()
        exitProcess(0)
    }

    override fun navigateToNextScreen() {
        Handler(Looper.getMainLooper()).postDelayed({
            if (isAdded) {
                var intent = Intent(requireActivity(), DashboardActivity::class.java)//LoginActivity
                if (getViewModel().getAccessToken().isNotEmpty()) {
                    intent = Intent(requireActivity(), DashboardActivity::class.java)
                }
                intent.flags = Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_NEW_TASK
                startActivity(intent)
                requireActivity().finish()
            }
        }, if (BuildConfig.DEBUG) 0 else SCREEN_DELAY)
    }


    override fun userInfoFetchSuccess(user: UserData?) {
        if (user != null) {
//            /authFlow(user, null)
        }
    }
}
