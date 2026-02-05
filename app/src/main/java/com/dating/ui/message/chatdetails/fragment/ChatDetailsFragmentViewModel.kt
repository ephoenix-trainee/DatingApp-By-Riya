package com.dating.ui.message.chatdetails.fragment

import androidx.databinding.ObservableField
import com.dating.data.DataManager
import com.dating.data.model.chat.ChatListRequest
import com.dating.data.model.chat.ReadMessageRequest
import com.dating.data.model.chat.SendMessageRequest
import com.dating.data.model.intro.response.UserData
import com.dating.ui.base.BaseViewModel
import com.dating.utils.rx.SchedulerProvider
import com.google.gson.Gson
import io.reactivex.disposables.CompositeDisposable
import io.reactivex.disposables.Disposable
import javax.inject.Inject

class ChatDetailsFragmentViewModel @Inject constructor(
    dataManager: DataManager,
    schedulerProvider: SchedulerProvider,
    mCompositeDisposable: CompositeDisposable
) : BaseViewModel<ChatDetailsFragmentNavigator>(
    dataManager,
    schedulerProvider,
    mCompositeDisposable
) {

    val toId = ObservableField<Int>(0)
    val isSubscribe = ObservableField<Int>(0)
    val toUserName = ObservableField<String>()
    val toProfilePic = ObservableField<String>()
    fun chatList(chatListRequest: ChatListRequest) {
        getNavigator()?.showLoading()
        getNavigator()?.log(
            "chatList request>>> $chatListRequest"
        )
        val disposable: Disposable = getDataManager()
            .chatList(chatListRequest)
            .subscribeOn(schedulerProvider.io())
            .observeOn(schedulerProvider.ui())
            .subscribe({ response ->
                getNavigator()?.hideLoading()
                if (response != null) {
                    getNavigator()?.log(
                        "chatList response>>> ${
                            Gson().toJson(
                                response
                            )
                        }"
                    )
                    if (response.isSuccess()) {
                        getNavigator()?.chatListDetailsFetchSuccessfully(response.response)
                    } else {
                        getNavigator()?.showMessage(response.getMessage())
                    }
                }
            }, { throwable ->
                getNavigator()?.hideLoading()
                getNavigator()?.handleError(throwable)
            })
        mCompositeDisposable.add(disposable)
    }

    fun readMessage(readMessageRequest: ReadMessageRequest) {
        getNavigator()?.showLoading()
        getNavigator()?.log(
            "ReadMessageRequest request>>> $readMessageRequest"
        )
        val disposable: Disposable =
            getDataManager().readMessage(readMessageRequest).subscribeOn(schedulerProvider.io())
                .observeOn(schedulerProvider.ui()).subscribe({ response ->
                    getNavigator()?.hideLoading()
                    if (response != null) {
                        getNavigator()?.log(
                            "ReadMessage response>>> ${
                                Gson().toJson(
                                    response
                                )
                            }"
                        )
                        if (response.isSuccess()) {
//                            getNavigator()?.readMessageSuccess(
//                                response.response
//                            )
                        } else {
                            getNavigator()?.showMessage(response.getMessage())
                        }
                    }
                }, { throwable ->
                    getNavigator()?.hideLoading()
                    getNavigator()?.handleError(throwable)
                })
        mCompositeDisposable.add(disposable)
    }
}