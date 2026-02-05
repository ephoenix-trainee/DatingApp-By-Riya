package com.dating.ui.setting.blocklist.fragment

import android.os.Bundle
import android.view.View
import androidx.activity.OnBackPressedCallback
import androidx.appcompat.app.AlertDialog
import androidx.fragment.app.viewModels
import com.dating.BR
import com.dating.R
import com.dating.data.model.intro.UserUnBlockRequest
import com.dating.data.model.intro.response.UserData
import com.dating.data.model.login.ProfileRequest
import com.dating.databinding.FragmentBlocklistBinding
import com.dating.ui.base.BaseFragment
import com.dating.ui.setting.blocklist.fragment.adapter.BlockListAdapter
import com.dating.utils.AppConstants

class BlockListFragment : BaseFragment<FragmentBlocklistBinding, BlockListFragmentViewModel>(),
    BlockListFragmentNavigator, BlockListAdapter.OnItemClickListener {

    private val viewModelInstance: BlockListFragmentViewModel by viewModels {
        viewModeFactory
    }
    private var mViewBinding: FragmentBlocklistBinding? = null

    private lateinit var blockListAdapter: BlockListAdapter

    override fun getBindingVariable(): kotlin.Int = BR.viewModel

    override fun getLayoutId(): kotlin.Int = R.layout.fragment_blocklist

    override fun getViewModel(): BlockListFragmentViewModel = viewModelInstance

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
//        if (arguments?.containsKey(AppConstants.EXTRAS.FROM) == true) {
//            getViewModel().selectedOption.set(arguments?.getInt(AppConstants.EXTRAS.FROM))
//        }
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        mViewBinding = getViewDataBinding()
        viewModelInstance.setNavigator(this)
        setStatusBarColor(R.color.white)
        clickListener()
        init()
        callAPI(false)
        callProfileAPI(false)
        handleBackPress()
    }

    private fun init() {
        blockListAdapter = BlockListAdapter(ArrayList(), this)
        mViewBinding?.rvBlockList?.adapter = blockListAdapter

        mViewBinding!!.swipeRefreshLayout.setOnRefreshListener {
            callAPI(true)
            callProfileAPI(true)
        }
    }

    private fun callProfileAPI(isRefreshing: Boolean) {
        setRefreshEnableDisable(isRefreshing)
        getViewModel().profile((ProfileRequest(getViewModel().getUserId().toString())))

    }
    private fun callAPI(isRefreshing: Boolean) {
        setRefreshEnableDisable(isRefreshing)
        getViewModel().blockedUserList()

    }
    private fun clickListener() {

        mViewBinding!!.cvBackArrow.setOnClickListener {
            onBack()
        }

    }

    private fun setRefreshEnableDisable(isRefreshing: Boolean) {
        mViewBinding!!.swipeRefreshLayout.isRefreshing = isRefreshing
        getViewModel().isRefreshing.set(isRefreshing)
    }

    override fun onBack() {
        mNavController!!.popBackStack()
    }

    override fun blockedUserListFetchSuccessfully(dataList: List<UserData>?) {
        setRefreshEnableDisable(false)
//        getViewModel().isDataEmpty.set(dataList?.isEmpty() == true)
        dataList?.let { getViewModel().isDataEmpty.set(it.isEmpty()) }
        if (dataList != null) {
            blockListAdapter.data = dataList
        }
    }

    private fun displayUnBlockDialog(userId: String) {
        val alertDialog = AlertDialog.Builder(requireContext(), R.style.AlertDialogTheme).create()
        alertDialog.setMessage(resources.getString(R.string.unblock_message))
        alertDialog.setButton(
            AlertDialog.BUTTON_NEGATIVE, resources.getString(R.string.cancel)
        ) { dialog, which -> }
        alertDialog.setButton(
            AlertDialog.BUTTON_POSITIVE, resources.getString(R.string.unblock)
        ) { dialog, which -> callUnBlockAPI(userId = userId)}
        alertDialog.show()
    }

    private fun callUnBlockAPI(userId: String) {
        getViewModel().userUnBlock(UserUnBlockRequest(userId = userId))
    }

    override fun onBlockPress(userData: UserData) {
        displayUnBlockDialog(userData.id.toString())
    }

    override fun userUnBlockSuccess(userId: String) {
        navigateToProfileDetailsScreen(userId)
    }

    private fun navigateToProfileDetailsScreen(userId: String) {
        var totalGems = getViewModel().totalGems.get()?: 0
        log("BlockListFragment","TotalGems : $totalGems")
        val bundle = Bundle().apply {
            putString(AppConstants.EXTRAS.USER_ID, userId)
            putInt(AppConstants.EXTRAS.TOTAL_GEMS, totalGems)
        }
        mNavController!!.navigate(R.id.profileDetailsFragment, bundle)
    }
    private fun handleBackPress() {
        val callback: OnBackPressedCallback = object : OnBackPressedCallback(true) {
            override fun handleOnBackPressed() {
                onBack()
            }
        }
        requireActivity().onBackPressedDispatcher.addCallback(viewLifecycleOwner, callback)
    }

}