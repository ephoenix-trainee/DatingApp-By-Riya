package com.dating.ui.loginnew.fragment

import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.text.TextUtils
import android.view.View
import androidx.fragment.app.DialogFragment
import androidx.fragment.app.viewModels
import com.dating.BR
import com.dating.R
import com.dating.data.model.intro.response.UserData
import com.dating.data.model.login.ForgetPasswordRequest
import com.dating.data.model.login.LoginNewRequest
import com.dating.data.model.login.SignUpRequest
import com.dating.data.model.login.otp.ForgetPasswordResponseData
import com.dating.data.model.lookup.CommonKeyValue
import com.dating.databinding.FragmentLoginNewBinding
import com.dating.ui.base.BaseFragment
import com.dating.ui.common.AskEmailIdDialog
import com.dating.ui.common.CommonSingleSelectNewDialog
import com.dating.ui.common.DatePickerFragment
import com.dating.utils.AppConstants
import com.dating.utils.CommonUtils
import com.dating.utils.DateTimeUtils
import androidx.navigation.fragment.findNavController
import com.dating.data.model.login.LoginRequest
import com.dating.ui.dashboard.DashboardActivity
import java.util.Calendar

class LoginNewFragment :
    BaseFragment<FragmentLoginNewBinding, LoginNewFragmentViewModel>(),
    LoginNewFragmentNavigator,
    CommonSingleSelectNewDialog.OnDialogCommonSingleItemSelectedListener,
    DatePickerFragment.DateSelectListener,
    AskEmailIdDialog.OnDialogActionListener {

    // -------------------------
    // ViewModel (SAFE – no clash)
    // -------------------------
    private val loginViewModel: LoginNewFragmentViewModel by viewModels {
        viewModeFactory
    }
    private var mViewBinding: FragmentLoginNewBinding? = null

    override fun getViewModel(): LoginNewFragmentViewModel = loginViewModel

    // Alias (IMPORTANT: NOT named viewModel)

    private val binding get() = getViewDataBinding()!!

    // -------------------------
    // BaseFragment overrides
    // -------------------------
    override fun getBindingVariable(): Int = BR.viewModel
    override fun getLayoutId(): Int = R.layout.fragment_login_new

    // -------------------------
    // Lifecycle
    // -------------------------
    override fun onAttach(context: Context) {
        super.onAttach(context)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
       // getViewModel().onOptionSelected(AppConstants.IS_LOGIN_SIGNUP.LOGIN) // Show Login by default
//        getViewModel().onOptionSelected(AppConstants.IS_LOGIN_SIGNUP.SIGNUP)
        binding.lifecycleOwner = viewLifecycleOwner

        getViewModel().setNavigator(this)
        setupClickListeners()
        binding.tvSwitchModeLogin.setOnClickListener {
            getViewModel().isLoginSelected.set(AppConstants.IS_LOGIN_SIGNUP.SIGNUP)
        }

        binding.tvSwitchModeSignUp.setOnClickListener {
            getViewModel().isLoginSelected.set(AppConstants.IS_LOGIN_SIGNUP.LOGIN)
        }

//        toolbar()
    }


    // -------------------------
    // Click listeners
    // -------------------------
    private fun setupClickListeners() {
        binding.etGender.setOnClickListener { showGenderDialog() }
        binding.etDOB.setOnClickListener { selectDOB() }
    binding.btnLogin.setOnClickListener {
        validateLogin()
    }

    binding.btnSignUp.setOnClickListener {
        validateSignUp()
    }


    binding.tvForgetPassword.setOnClickListener { showForgetPasswordDialog() }
        binding.ivHidePassword.setOnClickListener { togglePasswordVisibility() }






}

    private fun togglePasswordVisibility() {
        getViewModel().togglePasswordVisibility()
    }

    // -------------------------
    // Validation
    // -------------------------
    private fun validateLogin() {
        val email = binding.etEmail.text.toString().trim()
        val password = binding.etPassword.text.toString().trim()

        if (email.isEmpty()) {
            showMessage("Please enter email address")
        } else if (!CommonUtils.isValidEmail(email)) {
            showMessage("Please enter valid email address")
        } else if (password.isEmpty()) {
            showMessage("Please enter password")
        } else {
            // All validations passed
            getViewModel().email.set(email)
            getViewModel().password.set(password)
            getViewModel().loginNew(LoginNewRequest(email = email, password = password))
        }
    }




    private fun validateSignUp() {
        val email = binding.etEmail.text.toString().trim()
        val password = binding.etPassword.text.toString().trim()
        val name = binding.etName.text.toString().trim()
        val gender = getViewModel().selectedGender.get()?.value
        val birthDate = getViewModel().birthDate.get()

        if (TextUtils.isEmpty(name)) {
            showMessage("Please enter name")
        } else if (TextUtils.isEmpty(email)) {
            showMessage("Please enter email address")
        } else if (!CommonUtils.isValidEmail(email)) {
            showMessage("Please enter valid email address")
        } else if (TextUtils.isEmpty(password)) {
            showMessage("Please enter password")
        } else if (gender == null) {
            showMessage("Please select gender")
        } else if (birthDate.isNullOrEmpty()) {
            showMessage("Please select DOB")
        } else {
            // All validations passed, proceed with sign-up
            val request = SignUpRequest(
                email = email,
                password = password,
                name = name,
                gender = gender.toString(),
                birthDate = birthDate,
                about = "",
                country = "",
                deviceId = getViewModel().getDataManager().getDeviceId()
            )
            getViewModel().email.set(email)
            getViewModel().password.set(password)
            getViewModel().signup(request)
        }
    }


    // -------------------------
    // Date Picker
    // -------------------------
    private fun selectDOB() {
        val cal = Calendar.getInstance()
        getViewModel().birthYear.get()?.let {
            cal[Calendar.YEAR] = it
            cal[Calendar.MONTH] = (getViewModel().birthMonth.get() ?: 1) - 1
            cal[Calendar.DAY_OF_MONTH] = getViewModel().birthDay.get() ?: 1
        } ?: run { cal[Calendar.YEAR] -= 20 }

        val dialog: DialogFragment = DatePickerFragment(
            isSetCurrentDateMaxDate = true,
            dateSelectListener = this,
            forWhom = AppConstants.FROM.BIRTH_DATE,
            preSelectedCal = cal
        )
        dialog.show(requireActivity().supportFragmentManager, "DOB_PICKER")
    }

    override fun onDateSet(year: Int, month: Int, day: Int, forWhom: String) {
        if (forWhom == AppConstants.FROM.BIRTH_DATE) {
            getViewModel().birthYear.set(year)
            getViewModel().birthMonth.set(month)
            getViewModel().birthDay.set(day)
            getViewModel().birthDate.set(
                DateTimeUtils.getDateFromDateFormatToTODateFormat(
                    "$year $month $day",
                    DateTimeUtils.dateFormatYYYYMMDD,
                    DateTimeUtils.dateFormatYYYY_MM_DD
                )
            )
        }
    }

    // -------------------------
    // Gender
    // -------------------------
    private fun showGenderDialog() {
        CommonSingleSelectNewDialog(
            requireActivity(),
            false,
            getViewModel().fetchGenderList(),
            getViewModel().selectedGender.get(),
            this,
            AppConstants.FROM.GENDER
        ).show()
    }

    override fun onCommonDialogSingleItemSelected(
        forWhom: String?,
        position: Int,
        selectedData: CommonKeyValue
    ) {
        if (forWhom == AppConstants.FROM.GENDER) {
            getViewModel().selectedGender.set(selectedData)
            getViewModel().selectedGenderText.set(selectedData.value)
        }
    }

    override fun onCommonDialogItemSelected(
        forWhom: String?,
        selectedDataList: List<CommonKeyValue>
    ) {}

    // -------------------------
    // Forget Password
    // -------------------------
    private fun showForgetPasswordDialog() {
        val dialog = AskEmailIdDialog(requireActivity(), getViewModel().lastEmailId.get())
        dialog.setListener(this)
        dialog.show()
    }

    override fun fetchEmailIdCall(emailId: String) {
        getViewModel().lastEmailId.set(emailId)
        getViewModel().forgetPassword(ForgetPasswordRequest(emailId))
    }

    override fun forgetPasswordSuccess(data: ForgetPasswordResponseData?) {
        data?.let { showMessage("Password reset link sent to ${it.email}") }
    }

    // -------------------------
    // Navigator callbacks
    // -------------------------
    override fun loginSuccess(data: UserData?, loginRequest: LoginNewRequest?) {
        data?.accessToken?.let { getViewModel().getDataManager().setAccessToken(it) }
        goToDashboard()
    }

    override fun signupSuccess(data: UserData?) {
        data?.accessToken?.let { getViewModel().getDataManager().setAccessToken(it) }
        goToDashboard()
    }

    override fun guestUserSuccess(response: UserData) {}

    override fun onBack() {
        requireActivity().onBackPressed()
    }

    private fun goToDashboard() {
        val intent = Intent(requireActivity(), DashboardActivity::class.java)
        intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
        startActivity(intent)
    }




    override fun navigateToNextScreen() {}
    override fun navigateToOtpScreen() {}
}
