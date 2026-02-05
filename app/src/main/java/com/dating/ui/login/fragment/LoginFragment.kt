package com.dating.ui.login.fragment

import android.app.Activity
import android.os.Bundle
import android.text.InputType
import android.text.TextUtils
import android.util.Log
import android.view.View
import androidx.activity.result.contract.ActivityResultContracts
import androidx.fragment.app.DialogFragment
import androidx.fragment.app.viewModels
import com.dating.BR
import com.dating.BuildConfig
import com.dating.R
import com.dating.data.model.intro.response.UserData
import com.dating.data.model.login.ForgetPasswordRequest
import com.dating.data.model.login.LoginRequest
import com.dating.data.model.login.SignUpRequest
import com.dating.data.model.login.otp.ForgetPasswordResponseData
import com.dating.data.model.login.response.LoginResponse
import com.dating.data.model.lookup.CommonKeyValue
import com.dating.databinding.FragmentLoginBinding
import com.dating.ui.base.BaseFragment
import com.dating.ui.common.AskEmailIdDialog
import com.dating.ui.common.CommonSingleSelectNewDialog
import com.dating.ui.common.DatePickerFragment
import com.dating.utils.AppConstants
import com.dating.utils.CommonUtils
import com.dating.utils.DateTimeUtils
import com.dating.utils.extensions.visible
import com.google.android.gms.auth.api.identity.BeginSignInRequest
import com.google.android.gms.auth.api.signin.GoogleSignIn
import com.google.android.gms.auth.api.signin.GoogleSignInAccount
import com.google.android.gms.auth.api.signin.GoogleSignInClient
import com.google.android.gms.auth.api.signin.GoogleSignInOptions
import com.google.android.gms.common.api.ApiException
import com.google.android.gms.tasks.Task
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.GoogleAuthProvider
import com.google.gson.Gson
import java.util.Calendar

class LoginFragment : BaseFragment<FragmentLoginBinding, LoginFragmentViewModel>(),
    LoginFragmentNavigator, CommonSingleSelectNewDialog.OnDialogCommonSingleItemSelectedListener,
    DatePickerFragment.DateSelectListener, AskEmailIdDialog.OnDialogActionListener {

    private lateinit var signInRequest: BeginSignInRequest
    private val viewModelInstance: LoginFragmentViewModel by viewModels {
        viewModeFactory
    }
    private var mViewBinding: FragmentLoginBinding? = null

    override fun getBindingVariable(): kotlin.Int = BR.viewModel

    override fun getLayoutId(): kotlin.Int = R.layout.fragment_login

    override fun getViewModel(): LoginFragmentViewModel = viewModelInstance

    private lateinit var auth: FirebaseAuth

    private lateinit var googleSignInClient: GoogleSignInClient

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        auth = FirebaseAuth.getInstance()
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        mViewBinding = getViewDataBinding()
        viewModelInstance.setNavigator(this)
        init()
        toolbar()
        clickListener()
//        setupRecyclerView()
    }

    private fun toolbar() {
        mViewBinding!!.toolBarLayout.cvBackArrow.visible()
        mViewBinding!!.toolBarLayout.cvBackArrow.setOnClickListener { onBack() }
    }

    private fun clickListener() {
        mViewBinding?.etGender?.setOnClickListener {
            showGenderDialog()
        }
        mViewBinding?.etDOB?.setOnClickListener {
            selectDOB()
        }
        mViewBinding?.btnContinueAsGuest?.setOnClickListener {
            continueAsGuest()
        }
        mViewBinding?.btnLogin?.setOnClickListener {
            validateDataAndCallLoginAPI()
        }
        mViewBinding?.btnSignUp?.setOnClickListener {
            validateDataAndCallSignupAPI()
        }
        mViewBinding?.tvForgetPassword?.setOnClickListener {
            showUDISEPopup()
        }
        mViewBinding!!.ivHidePassword.setOnClickListener {
            getViewModel().isPasswordVisible.set(!getViewModel().isPasswordVisible.get()).apply {
                if (getViewModel().isPasswordVisible.get()) mViewBinding!!.etPassword.inputType =
                    InputType.TYPE_CLASS_TEXT or InputType.TYPE_TEXT_VARIATION_PASSWORD
                else mViewBinding!!.etPassword.inputType =
                    InputType.TYPE_CLASS_TEXT or InputType.TYPE_TEXT_VARIATION_VISIBLE_PASSWORD
            }
        }
    }

    fun init() {
        if (BuildConfig.DEBUG) {
            mViewBinding!!.etEmail.setText("hardik@yopmail.com")
            mViewBinding!!.etPassword.setText("123456")
        }
        if (!TextUtils.isEmpty(getViewModel().getLoginEmail())) {
            mViewBinding!!.etEmail.setText(getViewModel().getLoginEmail())
            mViewBinding!!.etPassword.setText(getViewModel().getLoginPassword())
        }

        // Configure Google Sign-In
        signInRequest = BeginSignInRequest.builder()
            .setGoogleIdTokenRequestOptions(
                BeginSignInRequest.GoogleIdTokenRequestOptions.builder()
                    .setSupported(true)
                    // Your server's client ID, not your Android client ID.
                    .setServerClientId(getString(R.string.your_web_client_id))
                    // Only show accounts previously used to sign in.
                    .setFilterByAuthorizedAccounts(true)
                    .build()
            )
            .build()

        val gso = GoogleSignInOptions.Builder(GoogleSignInOptions.DEFAULT_SIGN_IN)
            .requestIdToken(getString(R.string.your_web_client_id))
            .requestEmail()
            .build()


        googleSignInClient = GoogleSignIn.getClient(requireActivity(), gso)

        mViewBinding!!.ivGoogle.setOnClickListener {
            signIn()
        }
    }

    private fun validateDataAndCallLoginAPI() {
        hideKeyboard()
        val emailId = mViewBinding!!.etEmail.text.toString().trim()
        val password = mViewBinding!!.etPassword.text.toString().trim()
        if (TextUtils.isEmpty(emailId)) {
            showMessage("Please enter email address")
        } else if (!CommonUtils.isValidEmail(emailId)) {
            showMessage("Please enter valid email address")
        } else if (TextUtils.isEmpty(password)) {
            showMessage("Please enter password")
        } else {
            getViewModel().login(LoginRequest(email = emailId, password = password))
        }
    }

    private fun validateDataAndCallSignupAPI() {
        hideKeyboard()
        val emailId = mViewBinding!!.etEmail.text.toString().trim()
        val password = mViewBinding!!.etPassword.text.toString().trim()
        val name = mViewBinding!!.etName.text.toString().trim()
        val gender = getViewModel().selectedGender.get()?.value
        val birthDate = getViewModel().birthDate.get()
        Log.d(
            "SignupValidation",
            "Email: $emailId, Password: $password, Name: $name, Gender: $gender, BirthDate: $birthDate"
        )
        if (TextUtils.isEmpty(emailId)) {
            showMessage("Please enter email address")
        } else if (!CommonUtils.isValidEmail(emailId)) {
            showMessage("Please enter valid email address")
        } else if (TextUtils.isEmpty(password)) {
            showMessage("Please enter password")
        } else if (TextUtils.isEmpty(name)) {
            showMessage("Please enter Name")
        } else if (gender == null) {
            showMessage("Please select Gender")
        } else if (birthDate == null) {
            showMessage("Please select DOB")
        } else {
            getViewModel().signup(
                SignUpRequest(
                    email = emailId,
                    password = password,
                    name = name,
                    gender = gender.toString(),
                    birthDate = birthDate.toString(),
                    about = "",
                    country = "",
                    deviceId = getViewModel().getDeviceId(),
                )
            )
        }
    }
    private fun continueAsGuest() {
        getViewModel().guestUser()
    }


    override fun fetchEmailIdCall(emailId: String) {
        getViewModel().lastEmailId.set(emailId)

        val forgetPasswordRequest = ForgetPasswordRequest(email = emailId)
        getViewModel().forgetPassword(forgetPasswordRequest)
    }


    private fun selectDOB() {
        val preSelectedCal = Calendar.getInstance()
        if (getViewModel().birthYear.get() != null) {
            preSelectedCal[Calendar.YEAR] = getViewModel().birthYear.get()!!
            preSelectedCal[Calendar.MONTH] = getViewModel().birthMonth.get()!! - 1
            preSelectedCal[Calendar.DAY_OF_MONTH] = getViewModel().birthDay.get()!!
        } else {
            preSelectedCal[Calendar.YEAR] = preSelectedCal[Calendar.YEAR] - 20
        }
        val newFragment: DialogFragment = DatePickerFragment(
            isSetCurrentDateMaxDate = true,
            dateSelectListener = this,
            forWhom = AppConstants.FROM.BIRTH_DATE,
            preSelectedCal = preSelectedCal
        )
        newFragment.show(requireActivity().supportFragmentManager, "datePicker")
    }

    override fun onDateSet(year: Int, month: Int, day: Int, forWhom: String) {
        when (forWhom) {
            AppConstants.FROM.BIRTH_DATE -> {
                getViewModel().birthYear.set(year)
                getViewModel().birthMonth.set(month)
                getViewModel().birthDay.set(day).also {
                    getViewModel().birthDate.set(
                        DateTimeUtils.getDateFromDateFormatToTODateFormat(
                            strDate = "${getViewModel().birthYear.get()} ${getViewModel().birthMonth.get()} ${getViewModel().birthDay.get()}",
                            dateFormatFrom = DateTimeUtils.dateFormatYYYYMMDD,
                            dateFormatTo = DateTimeUtils.dateFormatYYYY_MM_DD
                        )
                    )
                }
            }
        }
    }

    private fun showUDISEPopup() {
        val dialog = AskEmailIdDialog(
            requireActivity(),
            getViewModel().lastEmailId.get(),
        )
        dialog.setListener(this)
        dialog.show()
    }

    override fun onCommonDialogSingleItemSelected(
        forWhom: String?, position: Int, selectedData: CommonKeyValue
    ) {
        when (forWhom) {
            AppConstants.FROM.GENDER -> {
                getViewModel().selectedGender.set(selectedData)
            }
        }
    }

    override fun onCommonDialogItemSelected(
        forWhom: String?,
        selectedDataList: List<CommonKeyValue>
    ) {

    }

    private fun showGenderDialog() {
        val genderList = getViewModel().getGenderList()
        val dialog = CommonSingleSelectNewDialog(
            requireActivity(),
            isMultiSelection = false,
            genderList,
            getViewModel().selectedGender.get(),
            this,
            forWhom = AppConstants.FROM.GENDER
        )
        dialog.show()
    }

    override fun loginSuccess(data: UserData, loginRequest: LoginRequest) {
        if (mViewBinding!!.cbIsSaveInfoLogin.isChecked) {
            getViewModel().setLoginEmail(email = loginRequest.email)
            getViewModel().setLoginPassword(password = loginRequest.password)
        } else {
            getViewModel().setLoginEmail("")
            getViewModel().setLoginPassword("")
        }
        data.accessToken?.let { getViewModel().setAccessToken(it) }
        log("Access Token: ${data.accessToken}")
        navigateToNextScreen()
        log("Login Success: ${Gson().toJson(data)}")
    }

    override fun signupSuccess(data: UserData) {
        data.accessToken?.let { getViewModel().setAccessToken(it) }
        log("Access Token: ${data.accessToken}")
        signOut()
        navigateToNextScreen()
        log("Login Success: ${Gson().toJson(data)}")
    }

    override fun guestUserSuccess(response: UserData) {
        response.accessToken?.let { getViewModel().setAccessToken(it) }
        navigateToNextScreen()
    }

    override fun forgetPasswordSuccess(data: ForgetPasswordResponseData) {
        navigateToOtpScreen(data)
        log("Forget Password Success: ${Gson().toJson(data)}")
    }

    override fun navigateToNextScreen() {
//        val bundle = Bundle().apply {
//            putString(AppConstants.EXTRAS.ACCESS_TOKEN, data.accessToken)
//        }
        val bundle = Bundle()
//            .apply {
//            putBoolean(AppConstants.EXTRAS.IS_GUEST, true)
//        }
        mNavController!!.navigate(R.id.dashboardFragment, bundle)
    }

    override fun navigateToOtpScreen() {
        val bundle = Bundle().apply {
            putString(AppConstants.EXTRAS.EMAIL_ID, mViewBinding!!.etEmail.text.toString())
            putString(AppConstants.EXTRAS.FROM, AppConstants.KEYS.SIGN_UP)
        }
        mNavController!!.navigate(R.id.otpFragment, bundle)
    }

    private fun navigateToOtpScreen(data: ForgetPasswordResponseData) {
//        val bundle = Bundle()
        val bundle = Bundle().apply {
            putString(AppConstants.EXTRAS.EMAIL_ID, data.email)
            putString(AppConstants.EXTRAS.FROM, AppConstants.KEYS.FORGOT_PASSWORD)
        }
        mNavController!!.navigate(R.id.otpFragment, bundle)
    }

    override fun onBack() {
        if (getViewModel().isLoginSelected.get() == AppConstants.IS_LOGIN_SIGNUP.SIGNUP) {
            getViewModel().isLoginSelected.set(AppConstants.IS_LOGIN_SIGNUP.LOGIN)
        } else {
            requireActivity().finish()
        }
    }

    private fun signIn() {
        signOut()
        val signInIntent = googleSignInClient.signInIntent
        googleSignInLauncher.launch(signInIntent) // Use the launcher to start the sign-in intent
    }

    private fun signOut() {
        auth.signOut()
        googleSignInClient.signOut().addOnCompleteListener(requireActivity()) {
            // User signed out
        }
    }

    // Registering the activity result callback
    private val googleSignInLauncher = registerForActivityResult(
        ActivityResultContracts.StartActivityForResult()
    ) { result ->
//        val task = GoogleSignIn.getSignedInAccountFromIntent(result.data)
//        handleSignInResult(task)
//        if (result.resultCode == Activity.RESULT_OK) {
//            val task = GoogleSignIn.getSignedInAccountFromIntent(result.data)
//            handleSignInResult(task)
//            try {
//                val account = task.getResult(ApiException::class.java)
//                // Successfully signed in
//            } catch (e: ApiException) {
//                log("GoogleSignIn Sign-in failed. Code: ${e.statusCode} $e")
//            }
//        } else {
//            // Handle cancel or failure
//            Log.e("GoogleSignIn", "Sign-in canceled or failed.")
//            log("Sign-in canceled or failed. result ${Gson().toJson(result)}")
//        }
        val task = GoogleSignIn.getSignedInAccountFromIntent(result.data)
        try {
            val account = task.getResult(ApiException::class.java)!!
            firebaseAuthWithGoogle(account.idToken!!)
        } catch (e: ApiException) {
            Log.w("TAG", "Google sign in failed", e)
        }
    }

    private fun firebaseAuthWithGoogle(idToken: String) {
        log("firebaseAuthWithGoogle idToken : $idToken")
        val credential = GoogleAuthProvider.getCredential(idToken, null)
        auth.signInWithCredential(credential)
            .addOnCompleteListener(requireActivity()) { task ->
                if (task.isSuccessful) {
                    // Sign-in successful
                    val user = auth.currentUser

                    log("TAG" + "signInWithCredential:success, user: ${Gson().toJson(user)}")
                    user?.let {
                        getViewModel().signup(
                            SignUpRequest(
                                email = it.email ?: "",
//                                password = password,
                                name = it.displayName,
//                                gender = gender.toString(),
//                                birthDate = birthDate.toString(),
                                about = "",
                                country = "",
                                deviceId = getViewModel().getDeviceId(),
                                socialToken = it.uid,
                                signupType = AppConstants.SIGNUP_TYPE.GOOGLE,

                                )
                        )
                    }
                } else {
                    // Sign-in failed
                    log("TAG" + "signInWithCredential:failure ${task.exception}")
                }
            }
    }
}