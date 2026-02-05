package com.dating.utils.distance

import android.location.Location

object DistanceCalculator {

    fun calculateTotalDistance(locations: List<Location>): Double {
        var totalDistance = 0.0
        var previousLocation: Location? = null

        for (location in locations) {
            previousLocation?.let {
                totalDistance += (it.distanceTo(location))
            }
            previousLocation = location
        }

        return totalDistance
    }
}