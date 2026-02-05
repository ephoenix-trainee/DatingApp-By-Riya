package com.dating.ui.dashboard

import android.os.Bundle
import android.view.MenuItem
import android.view.View
import android.view.WindowManager
import androidx.activity.viewModels
import androidx.core.content.ContextCompat
import androidx.navigation.NavGraph
import androidx.navigation.findNavController
import androidx.navigation.ui.AppBarConfiguration
import androidx.navigation.ui.navigateUp
import androidx.navigation.ui.setupActionBarWithNavController
import androidx.navigation.ui.setupWithNavController
import com.dating.BR
import com.dating.R
import com.dating.databinding.ActivityDashboardBinding
import com.dating.ui.base.BaseActivity
import com.google.android.material.bottomnavigation.BottomNavigationView


class DashboardActivity : BaseActivity<ActivityDashboardBinding, DashboardViewModel>(),
    DashboardNavigator, BottomNavigationView.OnNavigationItemSelectedListener {

    private var mBinding: ActivityDashboardBinding? = null

    private val viewModelInstance: DashboardViewModel by viewModels {
        viewModeFactory
    }

    override fun getBindingVariable(): Int {
        return BR.viewModel
    }

    override fun getLayoutId(): Int = R.layout.activity_dashboard

    override fun getViewModel(): DashboardViewModel {
        return viewModelInstance
    }

    private var currentFragmentId = 0
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setStatusBarColor(R.color.transparent)
//        window.addFlags(WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON)
        window.addFlags(WindowManager.LayoutParams.FLAG_DRAWS_SYSTEM_BAR_BACKGROUNDS)
//        window.statusBarColor = ContextCompat.getColor(this, R.color.lightBg)
        window.navigationBarColor = ContextCompat.getColor(this, R.color.lightBg)

        mBinding = getViewDataBinding()

        viewModelInstance.setNavigator(this)
        toolbar()
        setupNavController()

    }

    override fun onDestroy() {
        super.onDestroy()
    }

    private fun toolbar() {
        mBinding?.toolBar?.let {
            it.visibility = View.VISIBLE // Make sure toolbar is visible
            setSupportActionBar(it)
        }
    }


    private fun setupNavController() {
        val graph: NavGraph = mNavController!!.navInflater.inflate(R.navigation.nav_dashboard_graph)

        if (getViewModel().getAccessToken().isNotEmpty()) {
            graph.setStartDestination(R.id.dashboardFragment)
       }
      //  mNavController!!.setGraph(graph, intent.extras)
        mNavController!!.setGraph(graph, intent.extras ?: Bundle())
        mNavController!!.addOnDestinationChangedListener { controller, destination, arguments ->
            currentFragmentId = destination.id
            run {
                when (destination.id) {
                    R.id.loginFragment,
                    R.id.loginNewFragment,
                    R.id.otpFragment,
                    R.id.profileDetailsFragment,
                    R.id.feedBackFragment,
                    R.id.vipFragment,
                    R.id.beamCenterFragment,
                    R.id.editProfileFragment,
                    R.id.setPasswordFragment,
                    R.id.chatDetailsFragment,
                    R.id.videoCallChatScreenFragment,
                    R.id.blockListFragment,
                    R.id.callingScreenFragment,
                    R.id.videoPlayerFragment,
                    R.id.voiceCallingScreenFragment
                    -> {
                        navigationBottomSheetVisibility(false)
                    }

                    else -> {
                        navigationBottomSheetVisibility(true)
                    }
                }
            }
        }


        val bottomNavView: BottomNavigationView = mBinding!!.bottomNavView

        val navController = findNavController(R.id.nav_host_fragment)
        // Passing each menu ID as a set of Ids because each
        // menu should be considered as top level destinations.
        val appBarConfiguration = AppBarConfiguration(
            setOf(
                R.id.dashboardFragment,
            )
        )

        setupActionBarWithNavController(navController, appBarConfiguration)
        bottomNavView.setupWithNavController(navController)
        bottomNavView.setOnItemSelectedListener(this)

    }

    private fun navigationBottomSheetVisibility(isVisible: Boolean) {
        getViewModel().isBottomMenuVisible.set(isVisible)
    }


    override fun onBack() {
        mNavController?.navigateUp()
    }

    override fun onNavigationItemSelected(item: MenuItem): Boolean {
        getViewModel().isProfileSelected.set(false)
        return when (item.itemId) {
            R.id.dashboardFragment -> {
                mNavController!!.navigate(
                    R.id.dashboardFragment,
                    null,
                )
                true
            }

            R.id.exploreFragment -> {
                mNavController!!.navigate(
                    R.id.exploreFragment,
                    null,
                )
                true
            }

            R.id.chatFragment -> {
                mNavController!!.navigate(
                    R.id.chatFragment,
                    null,
                )
                true
            }

            R.id.profileFragment -> {
                mNavController!!.navigate(
                    R.id.profileFragment,
                    null,
                )
                true
            }


            else -> {
                true
            }
        }
    }

}
