package com.dating.ui.message.chatdetails.fragment

import android.os.Bundle
import android.view.View
import androidx.activity.OnBackPressedCallback
import androidx.core.net.toUri
import androidx.fragment.app.viewModels
import androidx.recyclerview.widget.LinearLayoutManager
import com.dating.BR
import com.dating.R
import com.dating.data.model.chat.ChatListRequest
import com.dating.data.model.chat.ReadMessageRequest
import com.dating.data.model.chat.SendMessageRequest
import com.dating.data.model.chat.response.ChatListItem
import com.dating.data.model.chat.response.SendMessageResponseData
import com.dating.data.model.intro.response.UserData
import com.dating.databinding.FragmentChatDetailsBinding
import com.dating.ui.base.BaseFragment
import com.dating.ui.common.AskEmailIdDialog
import com.dating.ui.common.AskSubscriptionDialog
import com.dating.ui.message.chatdetails.fragment.adapter.ChatListAdapter
import com.dating.utils.AppConstants
import com.dating.utils.extensions.loadCircleImage
import com.dating.utils.extensions.loadImage
import com.dating.utils.extensions.visible

class ChatDetailsFragment :
    BaseFragment<FragmentChatDetailsBinding, ChatDetailsFragmentViewModel>(),
    ChatDetailsFragmentNavigator, ChatListAdapter.OnItemClickListener, AskSubscriptionDialog.OnDialogActionListener  {

    private val viewModelInstance: ChatDetailsFragmentViewModel by viewModels {
        viewModeFactory
    }
    private var mViewBinding: FragmentChatDetailsBinding? = null

    private var chatListListAdapter = ChatListAdapter(
        ArrayList(),
    )

    override fun getBindingVariable(): kotlin.Int = BR.viewModel

    override fun getLayoutId(): kotlin.Int = R.layout.fragment_chat_details

    override fun getViewModel(): ChatDetailsFragmentViewModel = viewModelInstance

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        if (arguments?.containsKey(AppConstants.EXTRAS.TO_ID) == true) {
            val toId = arguments?.getInt(AppConstants.EXTRAS.TO_ID)
            getViewModel().toId.set(toId)
        }
        if (arguments?.containsKey(AppConstants.EXTRAS.TO_USER_NAME) == true) {
            val toUserName = arguments?.getString(AppConstants.EXTRAS.TO_USER_NAME)
            getViewModel().toUserName.set(toUserName)
        }
        if (arguments?.containsKey(AppConstants.EXTRAS.TO_PROFILE_PIC) == true) {
            val toProfilePic = arguments?.getString(AppConstants.EXTRAS.TO_PROFILE_PIC)
            getViewModel().toProfilePic.set(toProfilePic)
        }
        if (arguments?.containsKey(AppConstants.EXTRAS.IS_SUBSCRIBE) == true) {
            val canSendMessage = arguments?.getInt(AppConstants.EXTRAS.IS_SUBSCRIBE, 0)
            getViewModel().isSubscribe.set(canSendMessage)
        }
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        mViewBinding = getViewDataBinding()
        viewModelInstance.setNavigator(this)
        setStatusBarColor(R.color.white,true)
        handleBackPress()
        toolbar()
        clickListener()
        setupRecyclerView()
        callChatHistoryAPI()
//        lastMessageId?.let { messageId ->
//            log("lastMessageId: $lastMessageId")
//            getViewModel().readMessage(ReadMessageRequest(id = messageId))
//        }
    }

    private fun callChatHistoryAPI() {
        getViewModel().chatList(ChatListRequest(to_id = getViewModel().toId.get()))
    }

    private fun toolbar() {
        mViewBinding!!.toolBarLayout.cvBack.visible()
        mViewBinding!!.toolBarLayout.tvTitle3.text = getViewModel().toUserName.get()
        val profilePic = getViewModel().toProfilePic.get()
        mViewBinding!!.toolBarLayout.ivProfile.loadCircleImage(profilePic?.toUri())
        mViewBinding!!.toolBarLayout.cvBack.setOnClickListener { onBack() }
    }

    private fun clickListener() {
        val isSubscribe = getViewModel().isSubscribe.get()
        log("ChatDetailsFragment","isSubscribe(YES:1,NO:0) = $isSubscribe")
        mViewBinding!!.cvSend.setOnClickListener {
            if (isSubscribe == 1) {
                val message = mViewBinding!!.etMessage.text.toString()
                getViewModel().sendMessage(
                    SendMessageRequest(
                        toId = getViewModel().toId.get(), message = message
                    ),
                    null
                )
            }
            else
            {
                mNavController?.navigate(R.id.vipFragment)
//                showSubscriptionPopup()
            }
        }
    }

    override fun chatListDetailsFetchSuccessfully(chatList: List<ChatListItem>?) {
        chatList?.let {
            chatListListAdapter.data = it
            if (chatList.isNotEmpty()) {
                val lastMessageId = chatList.last().id
                getViewModel().readMessage(ReadMessageRequest(id = lastMessageId))
            }

            //TODO This is not working Need to add code for scroll focus bottom
            if (chatListListAdapter.itemCount > 1)
                mViewBinding?.rvMessages?.smoothScrollToPosition(chatListListAdapter.itemCount - 1)
        }
    }


    private fun showSubscriptionPopup() {
        val dialog = AskSubscriptionDialog(
            requireActivity(),
        )
        dialog.setListener(this)
        dialog.show()
    }

    override fun sendHiMessageSuccess(
        sendMessageResponseData: SendMessageResponseData,
        userData: UserData?
    ) {
        mViewBinding!!.etMessage.setText("").also {
            //TODO Append the data
            callChatHistoryAPI()
        }
    }


    private fun setupRecyclerView() {
        val layoutManager = LinearLayoutManager(requireActivity())
        layoutManager.reverseLayout = true
        layoutManager.stackFromEnd = true
        mViewBinding?.rvMessages?.layoutManager = layoutManager
        chatListListAdapter = ChatListAdapter(
            ArrayList(), getViewModel().getMediaUrl(), getViewModel().getUserId(), this
        )
        mViewBinding?.rvMessages?.adapter = chatListListAdapter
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
//        mNavController!!.popBackStack()
        mNavController!!.navigateUp()
    }

    override fun onBuyNowClicked() {
        mNavController?.navigate(R.id.vipFragment)
    }
}