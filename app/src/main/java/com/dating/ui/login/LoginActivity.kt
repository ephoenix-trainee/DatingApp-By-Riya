package com.dating.ui.login

import android.os.Bundle
import android.view.WindowManager
import androidx.activity.viewModels
import androidx.navigation.NavGraph
import com.dating.BR
import com.dating.R
import com.dating.databinding.BaseActivityBinding
import com.dating.ui.base.BaseActivity
import com.dating.utils.CommonUtils


class LoginActivity : BaseActivity<BaseActivityBinding, LoginViewModel>(),
    LoginNavigator {

    private var mViewBinding: BaseActivityBinding? = null

    private val viewModelInstance: LoginViewModel by viewModels {
        viewModeFactory
    }

    override fun getBindingVariable(): Int {
        return BR.viewModel
    }

    override fun getLayoutId(): Int = R.layout.base_activity

    override fun getViewModel(): LoginViewModel {
        return viewModelInstance
    }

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
        val graph: NavGraph = mNavController!!.navInflater.inflate(R.navigation.nav_login_graph)//nav_login_graph
        val uri = intent.data
//        if (getViewModel().getAccessToken().isEmpty()) {
//            graph.startDestination = R.id.loginFragment
//        } else {
//            graph.startDestination = R.id.SSloginFragment  //profileStep1Fragment
//        }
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

    }
}
