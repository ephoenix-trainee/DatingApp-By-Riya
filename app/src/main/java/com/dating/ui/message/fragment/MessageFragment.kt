package com.dating.ui.message.fragment

import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.util.Log
import android.view.View
import androidx.activity.OnBackPressedCallback
import androidx.fragment.app.viewModels
import com.dating.BR
import com.dating.R
import com.dating.data.model.chat.ChatListRequest
import com.dating.data.model.chat.call.CallHistoryItem
import com.dating.data.model.chat.response.ChatListItem
import com.dating.data.model.intro.CallInfo
import com.dating.data.model.intro.CheckCallAvailableRequest
import com.dating.data.model.intro.response.CheckCallAvailabiltyResponseData
import com.dating.data.model.login.ProfileRequest
import com.dating.databinding.FragmentMessageBinding
import com.dating.ui.base.BaseFragment
import com.dating.ui.message.fragment.adapter.CallHistoryListAdapter
import com.dating.ui.message.fragment.adapter.MessageListAdapter
import com.dating.utils.AppConstants

class MessageFragment : BaseFragment<FragmentMessageBinding, MessageFragmentViewModel>(),
    MessageFragmentNavigator, MessageListAdapter.OnItemClickListener,
    CallHistoryListAdapter.OnItemClickListener {

    private val viewModelInstance: MessageFragmentViewModel by viewModels {
        viewModeFactory
    }
    private var mViewBinding: FragmentMessageBinding? = null

    private lateinit var messageListAdapter: MessageListAdapter
    private lateinit var callHistoryListAdapter: CallHistoryListAdapter

    private var videoUrl: String? = null

    override fun getBindingVariable(): Int = BR.viewModel

    override fun getLayoutId(): Int = R.layout.fragment_message

    override fun getViewModel(): MessageFragmentViewModel = viewModelInstance


    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        mViewBinding = getViewDataBinding()
        viewModelInstance.setNavigator(this)
        setStatusBarColor(R.color.white,true)
        toolbar()
        init()
        clickListener()
//        setupRecyclerView()
        setupRecyclerView2()
        log("MessageFragment","UserId:${getViewModel().getUserId()}")
        callAPI(false)
        callProfileAPI(false)
        handleBackPress()
    }

    private fun init() {
        messageListAdapter = MessageListAdapter(ArrayList(), this)
        mViewBinding?.rvMessages?.adapter = messageListAdapter

        callHistoryListAdapter = CallHistoryListAdapter(ArrayList(), mListener = this)
        mViewBinding?.rvCallHistory?.adapter = callHistoryListAdapter

        mViewBinding!!.etSearchName.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(charSequence: CharSequence, i: Int, i1: Int, i2: Int) {}
            override fun onTextChanged(charSequence: CharSequence, i: Int, i1: Int, i2: Int) {}
            override fun afterTextChanged(editable: Editable) {
                filter(editable.toString())
            }
        })
    }

    private fun callProfileAPI(isRefreshing: Boolean) {
        setRefreshEnableDisable(isRefreshing)
        getViewModel().profile((ProfileRequest(getViewModel().getUserId().toString())))

    }

    private fun callAPI(isRefreshing: Boolean) {
        if (getAccessToken() == ""){
            showLoginPopUp()
            return
        }else {
            setRefreshEnableDisable(isRefreshing)
            if (getViewModel().selectedOption.get() == AppConstants.FROM.MESSAGE) {
                getViewModel().chatList(ChatListRequest())
            } else {
                getViewModel().callHistory()
            }
        }
    }

    private fun setRefreshEnableDisable(isRefreshing: Boolean) {
        mViewBinding!!.swipeRefreshLayout.isRefreshing = isRefreshing
        getViewModel().isRefreshing.set(isRefreshing)
    }

    private fun toolbar() {
//        mViewBinding!!.toolBarLayout.cvBack.visible()
////        mViewBinding!!.toolBarLayout.tvTitle.text = getString(R.string.dependent_info)
//        mViewBinding!!.toolBarLayout.cvBack.setOnClickListener { onBack() }
    }

    private fun clickListener() {
        mViewBinding!!.swipeRefreshLayout.setOnRefreshListener {
            callAPI(true)
            callProfileAPI(true)
        }

        mViewBinding!!.tvMessage.setOnClickListener {
            getViewModel().selectedOption.set(AppConstants.FROM.MESSAGE).apply {
                callAPI(false)
            }
        }
        mViewBinding!!.tvCallHistory.setOnClickListener {
            getViewModel().selectedOption.set(AppConstants.FROM.CALL_HISTORY).apply {
                callAPI(false)
            }
        }
    }

    private fun setupRecyclerView2() {
//        val photoList = ArrayList<ActivityPhotos>()
        val callHistoryList = listOf(
            CallInfo(
                name = "Mansi",
                profile = R.drawable.ic_profile,
                msg = "[Video]2024/06/06 22:37",
                msgindicator = "1",
                lastseen = "2 min",
                activitystatus = R.drawable.ic_online,
                callicon = null
            ),
        )


    }

    override fun onBack() {
        mNavController!!.popBackStack()
    }

    private fun filter(searchString: String) {
        messageListAdapter.filter.filter(searchString)
    }

    override fun chatListFetchSuccessfully(dataList: List<ChatListItem>?) {
        setRefreshEnableDisable(false)
        getViewModel().isDataEmpty.set(dataList?.isEmpty() == true)
        dataList?.let {
            messageListAdapter.data = it
        }
    }

    override fun callHistoryListFetchSuccessfully(dataList: List<CallHistoryItem>?) {
        setRefreshEnableDisable(false)
        getViewModel().isDataEmpty.set(dataList?.isEmpty() == true)
        dataList?.let {
            callHistoryListAdapter.data = it
        }
    }


    override fun onChatItemPress(data: ChatListItem) {
        val isSubscribe = getViewModel().isSubscribe.get() ?:0
        Log.d("MessageFragment", "onChatItemPress: isSubscribe: $isSubscribe ")
        val bundle = Bundle().apply {
            data?.messageUser().let {
                it?.id?.let { it1 -> putInt(AppConstants.EXTRAS.TO_ID, it1) }
                putString(AppConstants.EXTRAS.TO_USER_NAME, it?.name)
                putString(AppConstants.EXTRAS.TO_PROFILE_PIC, it?.profilePicUrl)
                putInt(AppConstants.EXTRAS.IS_SUBSCRIBE, isSubscribe)
            }
        }
        mNavController?.navigate(R.id.toChatDetailsFragment, bundle)
    }

    override fun onVideoCallIconClick(data: CallHistoryItem) {
        val totalGems = getViewModel().totalGems.get() ?:0
        Log.d("MessageFragment", "onVideoCallIconClick: TotalGems: $totalGems ")

        val userId = data.getVideo?.userId.toString()
        videoUrl = data.getVideo?.userData?.videoItem.toString()
        Log.d("MessageFragment", "onVideoCallIconClick: VideoUrl : $videoUrl ")
        Log.d("MessageFragment", "onVideoCallIconClick: UserId :$userId ")
        if (totalGems!! <= 0) {
            showMessage("Not enough Coins to Make a Video Call.")
            return
        }else {
            getViewModel().checkCallAvailable(CheckCallAvailableRequest(videoOwnerId = userId))
        }
    }

    override fun onIsCallAvailableSuccessfully(
        userId: String?,
        checkCallAvailabiltyResponseData: CheckCallAvailabiltyResponseData
    ) {
        log("onIsCallAvailableSuccessfully called with callAvailable: ${checkCallAvailabiltyResponseData.callAvailable}")
        if (checkCallAvailabiltyResponseData.callAvailable == true) {
            val bundle = Bundle().apply {
                putString(AppConstants.EXTRAS.USER_ID, userId)
                putString(AppConstants.EXTRAS.VIDEO_URL, videoUrl.toString())
            }
//        mNavController?.navigate(R.id.videoCallChatScreenFragment, bundle)
            mNavController?.navigate(R.id.callingScreenFragment, bundle)
        } else{
            showMessage("User is Busy")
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
}