package com.dating.ui.profile.fragment

import com.dating.data.model.intro.response.TransactionVerifyResponse
import com.dating.data.model.intro.response.UserData
import com.dating.data.model.product.Products
import com.dating.data.model.transaction.Transaction
import com.dating.ui.base.BaseNavigator

interface ProfileFragmentNavigator : BaseNavigator {
    fun profileSuccess(userData: UserData)
    fun productListFetchSuccessfully(dataList: List<Products>?)
    fun transactionVerifySuccessfully(response: TransactionVerifyResponse)
    fun transactionCreateSuccessfully(response: Transaction?)


}

