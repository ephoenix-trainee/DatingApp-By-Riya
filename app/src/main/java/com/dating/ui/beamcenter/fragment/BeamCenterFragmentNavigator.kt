package com.dating.ui.beamcenter.fragment

import com.dating.data.model.product.Products
import com.dating.ui.base.BaseNavigator

interface BeamCenterFragmentNavigator :
    BaseNavigator {
    fun navigateToNextScreen()
    fun productListFetchSuccessfully(productList: List<Products>?)


}

