package com.dating.ui.base
import com.dating.ui.dashboard.DashboardActivity
import android.app.Activity
import android.content.Context
import android.content.Intent
import android.os.Build
import android.os.Bundle
import android.telephony.TelephonyManager
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.view.WindowManager
import android.view.inputmethod.InputMethodManager
import androidx.annotation.LayoutRes
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.widget.AppCompatImageView
import androidx.core.content.ContextCompat
import androidx.databinding.DataBindingUtil
import androidx.databinding.ViewDataBinding
import androidx.fragment.app.Fragment
import androidx.fragment.app.FragmentActivity
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.lifecycleScope
import androidx.navigation.NavController
import androidx.navigation.Navigation.findNavController
import androidx.navigation.fragment.NavHostFragment.Companion.findNavController
import com.androidnetworking.common.ANConstants
import com.androidnetworking.error.ANError
import com.google.gson.Gson
import com.dating.R
import com.dating.data.model.BaseResponse
import com.dating.data.model.chat.response.SendMessageResponseData
import com.dating.data.model.home.ActivityTypes
import com.dating.data.model.intro.response.UserData
import com.dating.data.model.lookup.DropdownResponseData
import com.dating.ui.common.AskLoginSignUpDialog
import com.dating.ui.common.AskSubscriptionDialog
import com.dating.ui.start.SplashActivity
import com.dating.utils.AppConstants
import com.dating.utils.AppConstants.StatusCodes.Companion.AUTHORIZATION_FAILED
import com.dating.utils.AppConstants.StatusCodes.Companion.FORBIDDEN
import com.dating.utils.CommonUtils
import com.dating.utils.NetworkUtils
import com.dating.utils.widget.toolbar.MenuTintUtils
import dagger.android.support.AndroidSupportInjection
import kotlinx.coroutines.launch
import okhttp3.Response
import javax.inject.Inject


abstract class BaseFragment<T : ViewDataBinding, V : BaseViewModel<*>> : Fragment(), BaseNavigator{

    lateinit var mRootView: View

    //    private lateinit var mViewDataBinding: T
    private var mViewDataBinding: T? = null
    private lateinit var mViewModel: V
    var mNavController: NavController? = null
        private set

    @Inject
    lateinit var viewModeFactory: ViewModelProvider.Factory

    /**
     * Override for set binding variable
     *
     * @return variable id
     */
    abstract fun getBindingVariable(): Int

    /**
     * @return layout resource id
     */
    @LayoutRes
    abstract fun getLayoutId(): Int

    /**
     * Override for set view model
     *
     * @return view model instance
     */
    abstract fun getViewModel(): V

//    @Inject
//    protected var mAnalyticsLogger: AnalyticsLogger? = null

    fun getViewDataBinding(): T? {
        return mViewDataBinding
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        performDependencyInjection()
        super.onCreate(savedInstanceState)
        mViewModel = getViewModel()
    }

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?,
    ): View? {
        mViewDataBinding = DataBindingUtil.inflate(inflater, getLayoutId(), container, false)

        mViewDataBinding!!.lifecycleOwner = viewLifecycleOwner
        mViewDataBinding!!.setVariable(getBindingVariable(), mViewModel)
        mViewDataBinding!!.executePendingBindings()

        mRootView = mViewDataBinding!!.root
        return mRootView
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        mNavController = findNavController(this)

        loadDataFromDB()
    }

    private fun loadDataFromDB() {
//        getViewModel().getCountryListFromDbLiveData().observe(
//            viewLifecycleOwner,
//            androidx.lifecycle.Observer { countryList ->
//                log("countryList  ${Gson().toJson(countryList)}")
//                if (isAdded)
//                    if (countryList.isNotEmpty() && getViewModel().countryDataList.isEmpty()) {
//                        getViewModel().countryDataList = countryList
//                    }
//            })

        getViewModel().getUserLiveData()
            .observe(viewLifecycleOwner, androidx.lifecycle.Observer { user ->
//                log("getUserLiveData>> " + Gson().toJson(user))
                if (user != null) {
                    getViewModel().user.set(user)
                }
            })
    }

    protected open fun getBaseActivity(): BaseActivity<*, *> =
        requireActivity() as BaseActivity<*, *>


    private fun performDependencyInjection() = AndroidSupportInjection.inject(this)

    protected open fun setStatusBarColor(
        statusBarColor: Int,
        isLight: Boolean = false,
    ) {
//        val window: android.view.Window = getBaseActivity().window
//        window.clearFlags(WindowManager.LayoutParams.FLAG_TRANSLUCENT_STATUS)
////        window.clearFlags(WindowManager.LayoutParams.FLAG_LAYOUT_NO_LIMITS)
////        window.clearFlags(WindowManager.LayoutParams.FLAG_FULLSCREEN)
//        window.addFlags(WindowManager.LayoutParams.FLAG_DRAWS_SYSTEM_BAR_BACKGROUNDS)
//        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) {
//            var flags: Int = window.decorView.systemUiVisibility
//            flags = if (isLight) {
//                flags and View.SYSTEM_UI_FLAG_LIGHT_STATUS_BAR.inv()
//            } else {
//                flags or View.SYSTEM_UI_FLAG_LIGHT_STATUS_BAR
//            }
//            window.decorView.systemUiVisibility = flags
//        }
//        window.statusBarColor = statusBarColor

//        activity?.window?.statusBarColor = ContextCompat.getColor(requireActivity(), statusBarColor)
//        activity?.window?.navigationBarColor =
//            ContextCompat.getColor(requireContext(), statusBarColor)
        val window = requireActivity().window
        requireActivity().window.decorView.systemUiVisibility =
            (View.SYSTEM_UI_FLAG_VISIBLE)
        activity?.window?.statusBarColor = ContextCompat.getColor(requireActivity(), statusBarColor)
//        activity?.window?.navigationBarColor = statusBarColor
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) {
            val decorView = window.decorView
            decorView.systemUiVisibility = if (isLight) {
                View.SYSTEM_UI_FLAG_LIGHT_STATUS_BAR // Light text/icons for dark background
            } else {
                0 // Default dark text/icons for light background
            }
        }
    }

    protected open fun setStatusBarOverlay(isLight: Boolean) {
        val window: android.view.Window = getBaseActivity().window
        window.setFlags(
            WindowManager.LayoutParams.FLAG_TRANSLUCENT_STATUS,
            WindowManager.LayoutParams.FLAG_TRANSLUCENT_STATUS
        )
//        window.setFlags(WindowManager.LayoutParams.FLAG_FULLSCREEN,
//            WindowManager.LayoutParams.FLAG_FULLSCREEN)
//        window.setFlags(WindowManager.LayoutParams.FLAG_LAYOUT_NO_LIMITS,
//            WindowManager.LayoutParams.FLAG_LAYOUT_NO_LIMITS)

//        var flags: Int = window.decorView.systemUiVisibility
//        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) {
//            flags = flags or View.SYSTEM_UI_FLAG_LIGHT_STATUS_BAR
//        }
//        window.decorView.systemUiVisibility = flags

    }

    protected open fun setStatusBarHeight(view: View) {

        val statusBarHeight = MenuTintUtils.getStatusBarHeight(requireActivity())
        val lp = view.layoutParams
        lp.height = statusBarHeight
        view.layoutParams = lp

    }

    override fun showLoading() {
//        activity?.runOnUiThread {
//        }
        try {
            if (isAdded) if (progressDialog != null && !progressDialog!!.isShowing) {
                progressDialog!!.show()
            } else {
                initProgressDialog()
                progressDialog!!.show()
            }
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }

    override fun hideLoading() {
//        activity?.runOnUiThread {
        if (progressDialog != null && progressDialog!!.isShowing) {
            progressDialog!!.dismiss()
        }
//        }
    }

    private var progressDialog: AlertDialog? = null

    open fun initProgressDialog() {
        val inflater = layoutInflater
        val alertLayout: View = inflater.inflate(R.layout.dialog_loading, null)
        val builder1 = AlertDialog.Builder(this.activity!!)
        builder1.setView(alertLayout)
        builder1.setCancelable(true)
        progressDialog = builder1.create()
        progressDialog!!.setCancelable(true)
        progressDialog!!.window!!.setBackgroundDrawableResource(R.color.transparent)
    }

    protected fun getAccessToken(): String? {
        return getViewModel()?.getAccessToken()
    }

    override fun showMessage(message: String?) {
        getBaseActivity().showMessage(message)
    }

    override fun showCenterMessage(message: String?) {
        getBaseActivity().showCenterMessage(message)
    }

    override fun showMessage(messageId: Int) {
        showMessage(getString(messageId))
    }

    override fun showAlert(message: String?) {
        getBaseActivity().showAlert(message)
    }

    override fun showComingSoon() {
        showMessage(getString(R.string.under_development))
    }

    override fun handleError(throwable: Throwable?) {
        throwable?.printStackTrace()
        log("handleError== " + throwable?.message)
        if (throwable is ANError) {
//            Log.e("handleError", throwable.localizedMessage)
            val networkResponse: Response? =
                if (throwable.response != null) throwable.response.networkResponse() else null

            try {
                if (networkResponse == null || throwable.errorBody == null) {
                    requireActivity().runOnUiThread {
                        if (!isNetworkConnected()) {
                            showMessage(R.string.no_internet)
                        } else {
                            showMessage(R.string.some_thing_wrong)
                        }
                    }
                } else if (throwable.errorCode == 0 && throwable.errorDetail == ANConstants.CONNECTION_ERROR) { // No internet available
                    requireActivity().runOnUiThread {
                        showMessage(
                            R.string.connection_error
                        )
                    }
                } else if (throwable.errorCode == AUTHORIZATION_FAILED || throwable.errorCode == FORBIDDEN) {
                    requireActivity().runOnUiThread { showMessage(R.string.session_expired) }
                    logoutSuccess()
                } else {
                    requireActivity().runOnUiThread { showMessage(R.string.request_timeout) }
                }
            } catch (e: Exception) {
                e.printStackTrace()
            }

            // Display error message from error response
            try {
                val errorResponse: BaseResponse =
                    Gson().fromJson(throwable.errorBody, BaseResponse::class.java)
                if (errorResponse.getMessage() != "") {
                    requireActivity().runOnUiThread {
                        showMessage(
                            errorResponse.getMessage()
                        )
                    }
                    return
                }
            } catch (e: Exception) {
            }
        } else {
            requireActivity().runOnUiThread { showMessage(throwable!!.message) }
        }
    }

    override fun isNetworkConnected(): Boolean {
        if (!isAdded) return false
        val isNetwork = NetworkUtils.isNetworkConnected(requireContext())
        if (!isNetwork) {
            showMessage(R.string.no_internet)
        }
        return isNetwork
    }

    open fun isNetworkConnected_NoToast(activity: FragmentActivity): Boolean {
        return NetworkUtils.isNetworkConnected(activity)
    }

    open fun hideKeyboard() {
        val imm: InputMethodManager =
            requireActivity().getSystemService(Activity.INPUT_METHOD_SERVICE) as InputMethodManager
        //Find the currently focused view, so we can grab the correct window token from it.
        var view = requireActivity().currentFocus
        //If no view currently has focus, create a new one, just so we can grab a window token from it
        if (view == null) {
            view = View(requireActivity())
        }
        imm.hideSoftInputFromWindow(view.windowToken, 0)
    }

    override fun log(message: String?) {
        if (isAdded) getBaseActivity().log(message)
    }

    protected open fun log(title: String, message: String) {
        getBaseActivity().log("$title : $message")
    }

    override fun onImageUploadSuccess(imageUrl: String?) {
        getBaseActivity().onImageUploadSuccess(imageUrl)
    }


    override fun languageUpdated(language: String) {
        getBaseActivity().languageUpdated(language)
    }

    fun getDeviceCountryCode(): String? {
        val tm = context?.getSystemService(Context.TELEPHONY_SERVICE) as TelephonyManager?
        return tm?.networkCountryIso?.uppercase()
    }


    override fun dropdownFetchSuccess(dropdownResponseData: DropdownResponseData) {

    }

    open fun displayLogoutDialog() {
        val alertDialog = AlertDialog.Builder(requireContext(), R.style.AlertDialogTheme).create()
        alertDialog.setMessage(resources.getString(R.string.logout_message))
        alertDialog.setButton(
            AlertDialog.BUTTON_NEGATIVE, resources.getString(R.string.cancel)
        ) { dialog, which -> }
        alertDialog.setButton(
            AlertDialog.BUTTON_POSITIVE, resources.getString(R.string.logout)
        ) { dialog, which -> logout() }
        alertDialog.show()
    }

    open fun showLoginPopUp() {
        val dialog = AskLoginSignUpDialog(requireActivity())
        dialog.setListener(object : AskLoginSignUpDialog.OnDialogActionListener {
            override fun onLoginClicked() {
                onLoginClickedAction()
            }
        })
        dialog.show()
    }

    open fun onLoginClickedAction() {
        mNavController?.navigate(R.id.loginFragment)
    }

    override fun logout() {
        getBaseActivity().logout()
    }

    override fun refreshApp() {
        // Start splash
        val intent = Intent(requireActivity(), SplashActivity::class.java)
        intent.flags = Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_NEW_TASK
        startActivity(intent)

        // Finish current activity
        requireActivity().finishAffinity()
    }

    override fun logoutSuccess() {
        getBaseActivity().logoutSuccess()
    }

    override fun sendHiMessageSuccess(
        sendMessageResponseData: SendMessageResponseData,
        userData: UserData?
    ) {
        getBaseActivity().sendHiMessageSuccess(sendMessageResponseData, userData)
    }

    fun getSelectedActivityTypeName(data: List<ActivityTypes>, isShowAll: Boolean = false): String {
//        if (data.isEmpty()) {
//            return ""
//        }
//        if (data[0].name == AppConstants.KEYS.All && data[0].isSelected) {
//            return data[0].name
//        }
//        val selectedList: List<ActivityTypes> = data.filter { s -> s.isSelected }
//        val stringList: MutableList<String> = ArrayList()
//        selectedList.forEach { stringList.add(it.name) }
//        return when {
//            selectedList.size == 1 -> selectedList[0].name
//            selectedList.size > 1 -> selectedList[0].name + " AND +" + (selectedList.size - 1)
//            else -> ""
//        }
        return CommonUtils.getSelectedActivityTypeName(data, isShowAll)
    }

    fun getSelectedActivityTypeIcon(
        data: List<ActivityTypes>
    ): ActivityTypes? {
        if (data.isEmpty()) {
            return null
        }
        if (data[0].name == AppConstants.KEYS.All && data[0].isSelected) {
            return null
        }
        val selectedList: List<ActivityTypes> = data.filter { s -> s.isSelected }
        val stringList: MutableList<String> = ArrayList()
        selectedList.forEach { stringList.add(it.name) }
        return when {
            selectedList.isNotEmpty() -> selectedList[0]
            else -> null
        }
    }

    fun getSelectedActivityList(
        data: List<ActivityTypes>
    ): List<ActivityTypes> {
        if (data.isEmpty()) {
            return arrayListOf()
        }
        return data.filter { s -> s.isSelected }
    }


    //Navigation
    fun navigateToIntro() {
    }

    fun navigateToDashboard() {
        val intent = Intent(requireActivity(), DashboardActivity::class.java)
        startActivity(intent)
        requireActivity().finish() // close Splash or Login so back doesn’t return
    }


    fun navigateToLogin() {
        lifecycleScope.launch {
//            mNavController?.navigate(R.id.toLoginSignupActivity)
            activity?.finish()
        }
    }

    fun switchTabToTab(action: Int) {
//        val bottomNavigationView: BottomNavigationView =
//            (requireActivity() as DashboardActivity).findViewById(R.id.bottomNavView)
//        val view: View = bottomNavigationView.findViewById(action)
//        view.performClick()
    }

    override fun userInfoFetchSuccess(user: UserData?) {
        getBaseActivity().userInfoFetchSuccess(user)
    }

    override fun activityTypesFetchSuccessfully(list: List<ActivityTypes>) {
        getBaseActivity().activityTypesFetchSuccessfully(list)
    }


    fun showZoomImage(url: String?) {
        CommonUtils.showZoomImage(requireActivity(), url)
    }

    fun loadClappingHands(ivClap: AppCompatImageView) {
//        if (isAdded) Glide.with(requireActivity()).asGif().load(R.drawable.clapping_hands)
//            .into(ivClap)
    }

    fun logFirebaseEvent(event: String, message: String) {
    }

    fun clearAllNotification() {
        getBaseActivity().clearAllNotification()
    }
}