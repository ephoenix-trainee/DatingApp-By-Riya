package com.dating.ui.login.setpassword.fragment

import android.content.Intent
import android.os.Bundle
import android.text.InputType
import android.text.TextUtils
import android.util.Log
import android.view.View
import androidx.activity.OnBackPressedCallback
import androidx.fragment.app.DialogFragment
import androidx.fragment.app.viewModels
import com.dating.BR
import com.dating.BuildConfig
import com.dating.R
import com.dating.data.model.login.ForgetPasswordRequest
import com.dating.data.model.login.LoginRequest
import com.dating.data.model.login.SetPasswordRequest
import com.dating.data.model.login.SignUpRequest
import com.dating.data.model.login.otp.ForgetPasswordResponseData
import com.dating.data.model.login.response.LoginResponseData
import com.dating.data.model.lookup.CommonKeyValue
import com.dating.databinding.FragmentLoginBinding
import com.dating.databinding.FragmentSetNewPasswordBinding
import com.dating.ui.base.BaseFragment
import com.dating.ui.common.AskEmailIdDialog
import com.dating.ui.common.CommonSingleSelectNewDialog
import com.dating.ui.common.DatePickerFragment
import com.dating.ui.dashboard.DashboardActivity
import com.dating.utils.AppConstants
import com.dating.utils.CommonUtils
import com.dating.utils.DateTimeUtils
import com.dating.utils.extensions.visible
import com.google.gson.Gson
import java.util.Calendar

class SetNewPasswordFragment : BaseFragment<FragmentSetNewPasswordBinding, SetNewPasswordFragmentViewModel>(),
    SetNewPasswordFragmentNavigator{

    private val viewModelInstance: SetNewPasswordFragmentViewModel by viewModels {
        viewModeFactory
    }
    private var mViewBinding: FragmentSetNewPasswordBinding? = null

    override fun getBindingVariable(): kotlin.Int = BR.viewModel

    override fun getLayoutId(): kotlin.Int = R.layout.fragment_set_new_password

    override fun getViewModel(): SetNewPasswordFragmentViewModel = viewModelInstance


    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        mViewBinding = getViewDataBinding()
        viewModelInstance.setNavigator(this)

        toolbar()
        clickListener()
        handleBackPress()
//        setupRecyclerView()
    }

    private fun toolbar() {
        mViewBinding!!.toolBarLayout.cvBackArrow.visible()
        mViewBinding!!.toolBarLayout.cvBackArrow.setOnClickListener { onBack() }
    }

    private fun clickListener() {
        mViewBinding?.btnUpdatePassword?.setOnClickListener {
            validateDataAndCallAPI()
        }
        mViewBinding?.ivHidePassword?.setOnClickListener {
            mViewBinding!!.ivHidePassword.setOnClickListener {
                getViewModel().isPasswordVisible.set(!getViewModel().isPasswordVisible.get()).apply {
                    if (getViewModel().isPasswordVisible.get()) mViewBinding!!.etPassword.inputType =
                        InputType.TYPE_CLASS_TEXT or InputType.TYPE_TEXT_VARIATION_PASSWORD
                    else mViewBinding!!.etPassword.inputType =
                        InputType.TYPE_CLASS_TEXT or InputType.TYPE_TEXT_VARIATION_VISIBLE_PASSWORD
                }
            }
        }
        mViewBinding?.ivHideConfirmPassword?.setOnClickListener {
            mViewBinding!!.ivHideConfirmPassword.setOnClickListener {
                getViewModel().isConfirmPasswordVisible.set(!getViewModel().isConfirmPasswordVisible.get()).apply {
                    if (getViewModel().isConfirmPasswordVisible.get()) mViewBinding!!.etConfirmPassword.inputType =
                        InputType.TYPE_CLASS_TEXT or InputType.TYPE_TEXT_VARIATION_PASSWORD
                    else mViewBinding!!.etConfirmPassword.inputType =
                        InputType.TYPE_CLASS_TEXT or InputType.TYPE_TEXT_VARIATION_VISIBLE_PASSWORD
                }
            }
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

//    fun init() {
//        if (BuildConfig.DEBUG) {
//            mViewBinding!!.etEmail.setText("deeps@gmail.com")
//            mViewBinding!!.etPassword.setText("123456")
//        }
//    }

    private fun validateDataAndCallAPI() {
        hideKeyboard()
        val emailId = arguments?.getSerializable(AppConstants.EXTRAS.EMAIL_ID).toString()
        val password = mViewBinding!!.etPassword.text.toString().trim()
        val confirmPassword = mViewBinding!!.etConfirmPassword.text.toString().trim()
        if (TextUtils.isEmpty(password)) {
            showMessage("Please Enter Password")
        }else if (TextUtils.isEmpty(confirmPassword)){
            showMessage("Please Enter Confirm Password")
        }else if ( password != confirmPassword){
            showMessage("Password and Confirm Password Should be Same")
        } else {
            getViewModel().setPassword(SetPasswordRequest(email = emailId, password = password))
        }
    }
    override fun navigateToNextScreen() {
        val bundle = Bundle()
        mNavController!!.navigate(R.id.loginFragment, bundle)
    }

    override fun onBack() {
        mNavController?.navigateUp()
    }


}