package com.dating.ui.feedback.fragment

import com.dating.data.DataManager
import com.dating.data.model.intro.FeedbackRequest
import com.dating.data.model.intro.UserListRequest
import com.dating.ui.base.BaseViewModel
import com.dating.utils.rx.SchedulerProvider
import com.google.gson.Gson
import io.reactivex.disposables.CompositeDisposable
import io.reactivex.disposables.Disposable
import java.io.File
import javax.inject.Inject

class FeedbackFragmentViewModel @Inject constructor(
    dataManager: DataManager,
    schedulerProvider: SchedulerProvider,
    mCompositeDisposable: CompositeDisposable
) : BaseViewModel<FeedbackFragmentNavigator>(
    dataManager,
    schedulerProvider,
    mCompositeDisposable
) {

    fun feedback(feedbackRequest: FeedbackRequest) {
        getNavigator()?.showLoading()
        getNavigator()?.log(
            "Feedback request>>> $feedbackRequest"
        )
        val disposable: Disposable =
            getDataManager()
                .feedback(feedbackRequest)
                .subscribeOn(schedulerProvider.io())
                .observeOn(schedulerProvider.ui())
                .subscribe({ response ->
                    getNavigator()?.hideLoading()
                    if (response != null) {
                        getNavigator()?.log(
                            "Feedback response>>> ${
                                Gson().toJson(
                                    response
                                )
                            }"
                        )
                        if (response.isSuccess()) {
                            getNavigator()?.showMessage(response.getMessage())
//                            getNavigator()?.feedbackSuccessfullySend(response)
                            getNavigator()?.clearFields()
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

    fun uploadImage(
        file: List<File>,
    ) {
        getNavigator()?.log("uploadImage>> ${Gson().toJson(file)}")
        getNavigator()?.showLoading()
        val disposable: Disposable = getDataManager()
            .uploadImages(file = file)
            .subscribeOn(schedulerProvider.io())
            .observeOn(schedulerProvider.ui())
            .subscribe({ response ->
                getNavigator()?.log("uploadFile response>>> ${Gson().toJson(response)}")
                getNavigator()?.hideLoading()
                if (response.isSuccess()) {
                    getNavigator()?.onImageUploadSuccess(null)
                } else {
                    getNavigator()?.showMessage(response.getMessage())
                }
            }, { throwable ->
                getNavigator()?.hideLoading()
                getNavigator()?.handleError(throwable)
            })
        mCompositeDisposable.add(disposable)
    }
}