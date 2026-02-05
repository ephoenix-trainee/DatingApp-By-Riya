package com.dating.ui.maps

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import androidx.databinding.DataBindingUtil
import androidx.lifecycle.lifecycleScope
import com.dating.R
import com.dating.databinding.ActivityMapBinding
import com.dating.utils.AppConstants
import com.dating.utils.CommonUtils
import com.dating.utils.extensions.onClick
import com.dating.utils.extensions.visible
import com.google.android.gms.maps.CameraUpdateFactory
import com.google.android.gms.maps.GoogleMap
import com.google.android.gms.maps.OnMapReadyCallback
import com.google.android.gms.maps.SupportMapFragment
import com.google.android.gms.maps.model.LatLng
import com.google.android.gms.maps.model.LatLngBounds
import com.google.android.gms.maps.model.MarkerOptions
import com.google.android.gms.maps.model.Polyline
import com.google.android.gms.maps.model.PolylineOptions
import com.google.maps.android.PolyUtil
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

class FullScreenMapActivity : AppCompatActivity(), OnMapReadyCallback {

    private lateinit var binding: ActivityMapBinding
    private var routePath : String? = null
    private var mMap: GoogleMap? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = DataBindingUtil.setContentView(this, R.layout.activity_map)
        window.statusBarColor = ContextCompat.getColor(this, R.color.screen_bg)
        window.navigationBarColor = ContextCompat.getColor(this, R.color.screen_bg)
        init()
    }

    private fun init() {
        routePath = intent.getStringExtra(AppConstants.KEYS.routePath)
        binding.ibClose.onClick { finish() }
        binding.ibClose.visible()
        binding.tvTitleCenter.visible()
        if (!routePath.isNullOrEmpty()) {
            val mapFragment = supportFragmentManager.findFragmentById(R.id.map) as SupportMapFragment?
            mapFragment?.getMapAsync(this)
        }
    }

    override fun onMapReady(googleMap: GoogleMap) {
        mMap = googleMap
        lifecycleScope.launch {
            delay(400)
            if (!routePath.isNullOrEmpty()) {
                val routeLatLongList = PolyUtil.decode(routePath)
                if (routeLatLongList.isNotEmpty()) {
                    val firstLatLong = routeLatLongList.first()
                    val lastLatLong = routeLatLongList.last()
                    val boundry = LatLngBounds.Builder()
                    routeLatLongList.forEachIndexed { index, latLong ->
                        if (index > 0) {
                            boundry.include(latLong)
                            val line: Polyline = mMap!!.addPolyline(
                                PolylineOptions()
                                    .add(routeLatLongList[index - 1], latLong)
                                    .width(5f)
                                    .color(ContextCompat.getColor(this@FullScreenMapActivity, R.color.dark_green))
                            )
                        }
                    }.also {
                        addMarker(firstLatLong)
                        addMarker(lastLatLong)
                        try {
                            mMap?.animateCamera(CameraUpdateFactory.newLatLngBounds(boundry.build(), 100),9,null)
                        } catch (e: Exception) {
                            e.printStackTrace()
                        }
                    }
                }

            }
        }

    }

    private fun addMarker(latLng: LatLng) {
        mMap?.addMarker(MarkerOptions().position(latLng).icon(CommonUtils.bitmapDescriptorFromVector(this)))
    }

}
