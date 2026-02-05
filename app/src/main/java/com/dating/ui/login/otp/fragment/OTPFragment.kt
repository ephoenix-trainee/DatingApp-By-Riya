package com.dating.ui.login.otp.fragment

import android.os.Bundle
import android.text.TextUtils
import android.view.View
import androidx.activity.OnBackPressedCallback
import androidx.fragment.app.viewModels
import com.dating.BR
import com.dating.R
import com.dating.data.model.login.MobileOtpVerifyRequest
import com.dating.data.model.login.SignUpVerifyOtpRequest
import com.dating.data.model.login.otp.ForgetPasswordResponseData
import com.dating.data.model.login.otp.VerifyOtpResponseData
import com.dating.databinding.FragmentOtpBinding
import com.dating.di.component.AppComponent
import com.dating.ui.base.BaseFragment
import com.dating.utils.AppConstants
import com.dating.utils.extensions.visible
import com.google.gson.Gson

class OTPFragment : BaseFragment<FragmentOtpBinding, OTPFragmentViewModel>(),
    OTPFragmentNavigator{

    private val viewModelInstance: OTPFragmentViewModel by viewModels {
        viewModeFactory
    }
    private var mViewBinding: FragmentOtpBinding? = null

    override fun getBindingVariable(): kotlin.Int = BR.viewModel

    override fun getLayoutId(): kotlin.Int = R.layout.fragment_otp

    override fun getViewModel(): OTPFragmentViewModel = viewModelInstance


    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        mViewBinding = getViewDataBinding()
        viewModelInstance.setNavigator(this)

        toolbar()
        clickListener()
        handleBackPress()
        val email = arguments?.getString(AppConstants.EXTRAS.EMAIL_ID, "")
        log("Received Email ID: $email")
        mViewBinding?.tvEmail?.text = email
//        setupRecyclerView()
    }

    private fun toolbar() {
        mViewBinding!!.toolBarLayout.cvBackArrow.visible()
        mViewBinding!!.toolBarLayout.cvBackArrow.setOnClickListener { onBack() }
    }

    private fun clickListener() {
        mViewBinding?.btnConfirm?.setOnClickListener {
                validateDataAndCallAPI1()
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

    private fun validateDataAndCallAPI1() {
        hideKeyboard()
        val email = arguments?.getString(AppConstants.EXTRAS.EMAIL_ID)
        log("Received Email ID: $email")
        val otp = mViewBinding!!.pinView.text.toString().trim()
        if (TextUtils.isEmpty(otp)) {
            showMessage("Please enter 6 Digit OTP")
        } else if (otp.length < 6) {
            showMessage("Please enter valid OTP")
        }else {
            when (arguments?.getString(AppConstants.EXTRAS.FROM)) {
                AppConstants.KEYS.FORGOT_PASSWORD -> {
                    getViewModel().forgetPasswordVerifyOtp(MobileOtpVerifyRequest(email = email.toString(), otp = otp))
                }
                AppConstants.KEYS.SIGN_UP -> {
                    getViewModel().signupVerifyOtp(SignUpVerifyOtpRequest(email = email.toString(), otp = otp))
                }
                else -> {
                    showMessage("Invalid source")
                }
            }
        }
    }
    override fun onBack() {
        mNavController!!.navigateUp()
    }

    override fun navigateToNextScreen() {
        val bundle = Bundle()
        mNavController!!.navigate(R.id.dashboardFragment, bundle)
    }

    override fun forgetPasswordVerifyOtpSuccess(data: VerifyOtpResponseData) {
        log("Forget Password Verify Email: ${Gson().toJson(data)}")
        navigateToSetPasswordScreen(data)
    }

    private fun navigateToSetPasswordScreen(data: VerifyOtpResponseData) {
        val bundle = Bundle().apply {
            putSerializable(AppConstants.EXTRAS.EMAIL_ID, data.email)
        }
        mNavController!!.navigate(R.id.setPasswordFragment, bundle)
    }

}