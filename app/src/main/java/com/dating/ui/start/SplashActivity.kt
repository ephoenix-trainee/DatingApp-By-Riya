package com.dating.ui.start

import android.content.Intent
import android.os.Bundle
import android.view.WindowManager
import androidx.activity.viewModels
import androidx.navigation.NavGraph
import com.dating.BR
import com.dating.R
import com.dating.databinding.BaseActivityBinding
import com.dating.ui.base.BaseActivity
import com.dating.ui.dashboard.DashboardActivity
import com.dating.utils.CommonUtils


class SplashActivity : BaseActivity<BaseActivityBinding, SplashModel>(),
    SplashNavigator {

    private var mViewBinding: BaseActivityBinding? = null

    private val viewModelInstance: SplashModel by viewModels {
        viewModeFactory
    }

    override fun getBindingVariable(): Int = BR.viewModel
    override fun getLayoutId(): Int = R.layout.base_activity
    override fun getViewModel(): SplashModel = viewModelInstance

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        window.addFlags(WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON)

        mViewBinding = getViewDataBinding()
        viewModelInstance.setNavigator(this)

        if (getViewModel().getDeviceId().isEmpty()) {
            getViewModel().setDeviceId(CommonUtils.getAndroidDeviceId())
        }

        setupNavController()
    }

    private fun setupNavController() {
        val graph: NavGraph = mNavController!!.navInflater.inflate(R.navigation.nav_splash_graph)
        val uri = intent.data
        if (uri != null) {
            //Open from universal link
            getViewModel().saveIsOpenFromNotification(true)
            val bundle = Bundle()
            mNavController!!.setGraph(graph, bundle)
        } else {
            mNavController!!.setGraph(graph, intent.extras)
        }
    }



    override fun onBack() {
        // Optional back handling
    }
}

