package com.dating.ui.profile.fragment

import androidx.databinding.ObservableField
import com.dating.data.DataManager
import com.dating.data.model.intro.TransactionVerifyRequest
import com.dating.data.model.intro.response.UserData
import com.dating.data.model.product.Products
import com.dating.data.model.transaction.TransactionCreateRequest
import com.dating.ui.base.BaseViewModel
import com.dating.utils.rx.SchedulerProvider
import com.google.gson.Gson
import io.reactivex.disposables.CompositeDisposable
import io.reactivex.disposables.Disposable
import javax.inject.Inject

class ProfileFragmentViewModel @Inject constructor(
    dataManager: DataManager,
    schedulerProvider: SchedulerProvider,
    mCompositeDisposable: CompositeDisposable
) : BaseViewModel<ProfileFragmentNavigator>(
    dataManager,
    schedulerProvider,
    mCompositeDisposable
) {
    var userData = ObservableField<UserData>()
    var totalGems = ObservableField<Int>()
    val gemsList = ObservableField<List<Products>>()


    fun profile() {
        getNavigator()?.showLoading()
        val disposable: Disposable = getDataManager()
            .profile()
            .subscribeOn(schedulerProvider.io())
            .observeOn(schedulerProvider.ui())
            .subscribe({ response ->
                getNavigator()?.hideLoading()
                if (response != null) {
                    getNavigator()?.log(
                        "Profile response>>> ${
                            Gson().toJson(
                                response
                            )
                        }"
                    )
                    if (response.isSuccess()) {
                        getNavigator()?.profileSuccess(
                            response.response
                        )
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

    fun productList() {
        getNavigator()?.showLoading()
        val disposable: Disposable =
            getDataManager()
                .productList()
                .subscribeOn(schedulerProvider.io())
                .observeOn(schedulerProvider.ui()).subscribe({ response ->
                    getNavigator()?.hideLoading()
                    if (response != null) {
                        getNavigator()?.log(
                            "FavouriteList response>>> ${
                                Gson().toJson(
                                    response
                                )
                            }"
                        )
                        if (response.isSuccess()) {
                            getNavigator()?.productListFetchSuccessfully(response.response)
                        } else {
                            getNavigator()?.productListFetchSuccessfully(ArrayList())
                            getNavigator()?.showMessage(response.getMessage())
                        }
                    }
                }, { throwable ->
                    getNavigator()?.hideLoading()
                    getNavigator()?.handleError(throwable)
                })
        mCompositeDisposable.add(disposable)
    }
    fun transactionVerify(transactionVerifyRequest: TransactionVerifyRequest) {
        getNavigator()?.showLoading()
        getNavigator()?.log(
            "transactionVerify request>>> $transactionVerifyRequest"
        )
        val disposable: Disposable = getDataManager()
            .transactionVerify(transactionVerifyRequest)
            .subscribeOn(schedulerProvider.io())
            .observeOn(schedulerProvider.ui())
            .subscribe({ response ->
                getNavigator()?.hideLoading()
                if (response != null) {
                    getNavigator()?.log(
                        "transactionVerify response>>> ${
                            Gson().toJson(
                                response
                            )
                        }"
                    )
                    if (response.startTimeMillis != null &&
                        response.expiryTimeMillis != null &&
                        response.orderId != null &&
                        response.purchaseType != null
                    ) {
                        getNavigator()?.transactionVerifySuccessfully(response)
                    } else {
                        getNavigator()?.showMessage("Invalid transaction data received.")
                    }
                }
            }, { throwable ->
                getNavigator()?.hideLoading()
                getNavigator()?.handleError(throwable)
            })
        mCompositeDisposable.add(disposable)
    }
    fun transactionCreate(transactionCreateRequest: TransactionCreateRequest) {
        getNavigator()?.showLoading()
        getNavigator()?.log(
            "TransactionCreate request>>>>> $transactionCreateRequest"
        )
        val disposable: Disposable =
            getDataManager()
                .transactionCreate(transactionCreateRequest)
                .subscribeOn(schedulerProvider.io())
                .observeOn(schedulerProvider.ui()).subscribe({ response ->
                    getNavigator()?.hideLoading()
                    if (response != null) {
                        getNavigator()?.log(
                            "TransactionCreate response>>> ${
                                Gson().toJson(
                                    response
                                )
                            }"
                        )
                        if (response.isSuccess()) {
                            getNavigator()?.transactionCreateSuccessfully(response.response)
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