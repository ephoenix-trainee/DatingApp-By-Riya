package com.dating.ui.vip.fragment

import com.dating.data.model.intro.response.TransactionVerifyResponse
import com.dating.data.model.login.response.SubscriptionPlan
import com.dating.data.model.transaction.Transaction
import com.dating.ui.base.BaseNavigator

interface VipFragmentNavigator :
    BaseNavigator {
    fun subscriptionPlanSuccessfully(subscriptionPlanList: List<SubscriptionPlan>?)
    fun transactionCreateSuccessfully(data: Transaction?)
    fun transactionVerifySuccessfully(data: TransactionVerifyResponse?)


}

