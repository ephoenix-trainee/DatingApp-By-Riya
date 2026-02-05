package com.dating.ui.dashboard.fragment

import android.util.Log
import androidx.fragment.app.Fragment
import androidx.fragment.app.FragmentManager
import androidx.lifecycle.Lifecycle
import androidx.viewpager2.adapter.FragmentStateAdapter
import com.dating.data.model.intro.response.UserData
import com.dating.ui.dashboard.fragment.slider.DashboardSliderFragment

class DashboardPagerFragmentAdapter(
    fragmentManager: FragmentManager,
    lifecycle: Lifecycle,
//    val mListener: DashboardFragment.OnSuccessListener? = null,
) : FragmentStateAdapter(fragmentManager, lifecycle) {
    private var userInfoList: List<UserData>? = null
    private var totalGems: Int = 0
    private var isSubscribe: Int = 0
    private var checkCallAvailable : Boolean = false
    override fun getItemId(position: Int): Long {
        return position.toLong()
    }

    override fun createFragment(position: Int): Fragment {
        Log.d("DashboardPagerFragmentAdapter", "createFragment - totalGems: $totalGems")
        return DashboardSliderFragment.getInstance(
            userData = userInfoList!![position],
            position = position,
            totalGems = totalGems,
            totalSize = userInfoList!!.size,
            isSubscribe = isSubscribe
        )
    }

    override fun getItemCount(): Int {
        return if (userInfoList != null) userInfoList!!.size else 2
    }

    fun setIntroModels(data: List<UserData>, totalGems: Int, isSubscribe: Int) {
        this.totalGems = totalGems
        this.isSubscribe = isSubscribe
        userInfoList = data
        notifyDataSetChanged()
        Log.d("DashboardPagerFragmentAdapter", "setIntroModels:${this.totalGems}")
    }

    fun updateCallAvailability(isAvailable: Boolean) {
            checkCallAvailable = isAvailable

        notifyDataSetChanged()
    }

}

