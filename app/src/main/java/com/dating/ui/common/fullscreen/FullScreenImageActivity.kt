package com.dating.ui.common.fullscreen

import android.os.Bundle
import androidx.activity.viewModels
import androidx.core.content.ContextCompat
import androidx.navigation.NavGraph
import com.dating.BR
import com.dating.R
import com.dating.databinding.BaseActivityBinding
import com.dating.ui.base.BaseActivity

class FullScreenImageActivity : BaseActivity<BaseActivityBinding, FullScreenImageViewModel>(),
    FullScreenImageNavigator {

    private var mViewBinding: BaseActivityBinding? = null

    override fun getBindingVariable(): Int {
        return BR.viewModel
    }

    override fun getLayoutId(): Int = R.layout.base_activity

    private val viewModelInstance: FullScreenImageViewModel by viewModels {
        viewModeFactory
    }

    override fun getViewModel(): FullScreenImageViewModel {
        return viewModelInstance
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        mViewBinding = getViewDataBinding()

        setupNavController()
        viewModelInstance.setNavigator(this)

        window.statusBarColor = ContextCompat.getColor(this, R.color.lightBg)
        window.navigationBarColor = ContextCompat.getColor(this, R.color.lightBg)
    }

    private fun setupNavController() {
        val graph: NavGraph =
            mNavController!!.navInflater.inflate(R.navigation.nav_full_screen_image)
//        graph.startDestination = R.id.htmlPagesFragment
        mNavController!!.setGraph(graph, intent.extras)
    }

    fun clickListener() {
    }

    override fun onBack() {
    }
}
