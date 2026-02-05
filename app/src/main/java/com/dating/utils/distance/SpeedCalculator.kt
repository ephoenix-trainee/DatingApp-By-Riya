package com.dating.utils.distance

import android.location.Location

object SpeedCalculator {

    fun calculateAverageSpeed(locations: List<Location>, timeElapsedSecond: Long): Double {
        val totalDistance = DistanceCalculator.calculateTotalDistance(locations)
//        val timeElapsedSeconds = TimeUnit.MILLISECONDS.toSeconds(timeElapsedSecond)

        // Calculate average speed (meters per second)
        return if (timeElapsedSecond != 0L) {
            totalDistance / timeElapsedSecond.toDouble()
        } else {
            0.0
        }
    }

    fun calculateSpeedKmPerMin(distanceKm: Double, timeSeconds: Double): Double {
        // Convert time from seconds to minutes
        val timeMin = timeSeconds / 60.0

        // Calculate speed in km/min
        return distanceKm / timeMin
    }
}