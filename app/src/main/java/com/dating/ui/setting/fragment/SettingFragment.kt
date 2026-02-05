package com.dating.ui.setting.fragment

import android.content.Context
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.view.View
import androidx.activity.OnBackPressedCallback
import androidx.appcompat.app.AlertDialog
import androidx.fragment.app.viewModels
import com.dating.BR
import com.dating.R
import com.dating.data.model.intro.UserSettingSaveRequest
import com.dating.data.model.intro.response.UserData
import com.dating.data.model.intro.response.UserSettingResponseData
import com.dating.data.model.login.response.StaticPages
import com.dating.databinding.FragmentSettingBinding
import com.dating.ui.base.BaseFragment
import com.dating.utils.AppConstants
import com.dating.utils.extensions.visible
import com.google.android.material.switchmaterial.SwitchMaterial
import java.io.File
import java.text.DecimalFormat

class SettingFragment : BaseFragment<FragmentSettingBinding, SettingFragmentViewModel>(),
    SettingFragmentNavigator {

    private val viewModelInstance: SettingFragmentViewModel by viewModels {
        viewModeFactory
    }
    private var mViewBinding: FragmentSettingBinding? = null

    override fun getBindingVariable(): kotlin.Int = BR.viewModel

    override fun getLayoutId(): kotlin.Int = R.layout.fragment_setting

    override fun getViewModel(): SettingFragmentViewModel = viewModelInstance


    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        mViewBinding = getViewDataBinding()
        viewModelInstance.setNavigator(this)
        setStatusBarColor(R.color.white ,true)

        // Set initial cache size
        getViewModel().cacheSize.value = getCacheSize()
        // Observe cache size changes and update UI
        getViewModel().cacheSize.observe(viewLifecycleOwner) { size ->
            mViewBinding?.tvMB?.text = size
        }
        toolbar()
        clickListener()
        findViewById()
        callAPIOfUserSetting()
        callAPIOfStaticPages()
        handleBackPress()

    }

    private fun callAPIOfStaticPages() {
        getViewModel().getStaticPages()
    }

    private fun callAPIOfUserSetting() {
        getViewModel().userSetting()
    }

    private fun findViewById() {
        val isNotificationSoundEnabled = getViewModel().getNotificationSoundState() //return true by default
        val isNotificationVibrationEnabled = getViewModel().getNotificationVibrationState()//return true by default

        // Initialize switches
        mViewBinding?.swNotificationSound?.isChecked = isNotificationSoundEnabled
        mViewBinding?.swNotificationVibration?.isChecked = isNotificationVibrationEnabled

        // Set listeners to call API when toggled
        mViewBinding?.swNotificationSound?.setOnCheckedChangeListener { _, isChecked ->
            saveUserSetting(notificationSoundEnabled = isChecked)
            getViewModel().setNotificationSoundState(isChecked)
        }

        mViewBinding?.swNotificationVibration?.setOnCheckedChangeListener { _, isChecked ->
            saveUserSetting(notificationVibrationEnabled = isChecked)
            getViewModel().setNotificationVibrationState(isChecked)
        }
    }

    private fun saveUserSetting(
        notificationSoundEnabled: Boolean? = null,
        notificationVibrationEnabled: Boolean? = null
    ) {
        val finalNotificationSoundState = notificationSoundEnabled ?: mViewBinding?.swNotificationSound?.isChecked ?: true
        val finalNotificationVibrationState = notificationVibrationEnabled ?: mViewBinding?.swNotificationVibration?.isChecked ?: true

        val userSettingSaveRequest = UserSettingSaveRequest(
            notificationSound = if (finalNotificationSoundState) 1 else 0,
            notificationVibration = if (finalNotificationVibrationState) 1 else 0
        )
        // Call the API
        getViewModel().userSettingSave(userSettingSaveRequest)
    }

    private fun toolbar() {
        mViewBinding!!.toolBarLayout.cvBackArrow.visible()
        mViewBinding!!.toolBarLayout.tvTitle.text = getString(R.string.settings)
        mViewBinding!!.toolBarLayout.cvBackArrow.setOnClickListener { onBack() }
    }

    private fun clickListener() {
        mViewBinding!!.clAboutUs.setOnClickListener {
            val getAboutUsUrl = getViewModel().getAboutURL()
            openWebPage(getAboutUsUrl)
            log("About Us Url : $getAboutUsUrl")
//            openWebPage("https://www.google.com")
        }

        mViewBinding!!.clPrivacyPolicy.setOnClickListener {
            val getPrivacyPolicyUrl = getViewModel().getPrivacyPolicyURL()
            openWebPage(getPrivacyPolicyUrl)
            log("PrivacyPolicyUrl : $getPrivacyPolicyUrl")
        }

        mViewBinding!!.clTermsAndCondition.setOnClickListener {
            val getTermsOfServicesURL = getViewModel().getTermsOfServicesURL()
            openWebPage(getTermsOfServicesURL)
            log("TermsAndCondition : $getTermsOfServicesURL")
        }

        mViewBinding!!.clDeleteAccount.setOnClickListener {
            deleteAccountAlert()
        }

        mViewBinding!!.clBlocklist.setOnClickListener {
            navigateToBlockListScreen()
        }

        mViewBinding?.clClearCache?.setOnClickListener {
            clearCache() // Clear cache
            getViewModel().cacheSize.value = getCacheSize()
        }

    }

    private fun openWebPage(url: String) {
        val intent = Intent(Intent.ACTION_VIEW, Uri.parse(url))
        if (intent.resolveActivity(requireActivity().packageManager) != null) {
            startActivity(intent)
        }
    }

    override fun onBack() {
        mNavController!!.navigateUp()
    }

    override fun navigateToNextScreen() {
        val bundle = Bundle()
        mNavController!!.navigate(R.id.toProfileFragment, bundle)
    }

    private fun deleteAccountAlert() {
        val alertDialog = AlertDialog.Builder(requireActivity(), R.style.AlertDialogTheme).create()
        alertDialog.setTitle(resources.getString(R.string.delete_account))
        alertDialog.setMessage(resources.getString(R.string.delete_account_message))
        alertDialog.setButton(
            AlertDialog.BUTTON_NEGATIVE, resources.getString(R.string.cancel)
        ) { dialog, which -> }
        alertDialog.setButton(
            AlertDialog.BUTTON_POSITIVE, resources.getString(R.string.delete)
        ) { dialog, which ->
            run {
                getViewModel().deleteAccount()
            }
        }
        alertDialog.show()
    }
    private fun navigateToBlockListScreen() {
        val bundle = Bundle()
        mNavController!!.navigate(R.id.blockListFragment, bundle)
    }

    override fun accountDeleteSuccess() {
        getBaseActivity().logout()
    }

    override fun userSettingSuccessfully(response: UserSettingResponseData) {
        response.notificationSound?.let {
            mViewBinding?.swNotificationSound?.isChecked = it == 1
            getViewModel().setNotificationSoundState(it == 1)
        }
        response.notificationVibration?.let {
            mViewBinding?.swNotificationVibration?.isChecked = it == 1
            getViewModel().setNotificationVibrationState(it == 1)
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

    private fun getCacheSize(): String {
        val context = requireContext()
        var size: Long = getFolderSize(context.cacheDir)
        if (context.externalCacheDir != null) {
            size += getFolderSize(context.externalCacheDir!!)
        }
        return readableFileSize(size)
    }

    private fun clearCache() {
        val context = requireContext()
        try {
            context.cacheDir?.deleteRecursively()
            context.externalCacheDir?.deleteRecursively()
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }

    private fun getFolderSize(file: File): Long {
        var size: Long = 0
        try {
            for (child in file.listFiles() ?: return 0) {
                size += if (child.isDirectory) getFolderSize(child) else child.length()
            }
        } catch (e: Exception) {
            e.printStackTrace()
        }
        return size
    }

    private fun readableFileSize(size: Long): String {
        if (size <= 0) return "0 MB"
        val units = arrayOf("B", "KB", "MB", "GB", "TB")
        val digitGroups = (Math.log10(size.toDouble()) / Math.log10(1024.0)).toInt()
        return DecimalFormat("#,##0.00").format(size / Math.pow(1024.0, digitGroups.toDouble())) + " " + units[digitGroups]
    }

}