package com.landslidealertai.services

import android.annotation.SuppressLint
import android.content.Context
import android.location.Location
import android.location.LocationManager
import com.google.android.gms.location.FusedLocationProviderClient
import com.google.android.gms.location.LocationServices
import kotlinx.coroutines.suspendCancellableCoroutine
import kotlin.coroutines.resume

class LocationService(private val context: Context) {

    private val fusedLocationClient: FusedLocationProviderClient =
        LocationServices.getFusedLocationProviderClient(context)

    // Fallback default coordinates (Tawang Pass / East Khasi Hills landslide monitoring baseline)
    private val defaultLatitude = 27.5861
    private val defaultLongitude = 91.8590

    @SuppressLint("MissingPermission")
    suspend fun getCurrentLocation(): Pair<Double, Double> {
        return suspendCancellableCoroutine { continuation ->
            try {
                fusedLocationClient.lastLocation
                    .addOnSuccessListener { location: Location? ->
                        if (location != null) {
                            continuation.resume(Pair(location.latitude, location.longitude))
                        } else {
                            val locationManager =
                                context.getSystemService(Context.LOCATION_SERVICE) as? LocationManager
                            val gpsLocation =
                                locationManager?.getLastKnownLocation(LocationManager.GPS_PROVIDER)
                                    ?: locationManager?.getLastKnownLocation(LocationManager.NETWORK_PROVIDER)

                            if (gpsLocation != null) {
                                continuation.resume(Pair(gpsLocation.latitude, gpsLocation.longitude))
                            } else {
                                continuation.resume(Pair(defaultLatitude, defaultLongitude))
                            }
                        }
                    }
                    .addOnFailureListener {
                        continuation.resume(Pair(defaultLatitude, defaultLongitude))
                    }
            } catch (e: Exception) {
                continuation.resume(Pair(defaultLatitude, defaultLongitude))
            }
        }
    }

    fun getPlaceName(latitude: Double, longitude: Double): String {
        return try {
            val geocoder = android.location.Geocoder(context, java.util.Locale.getDefault())
            @Suppress("DEPRECATION")
            val addresses = geocoder.getFromLocation(latitude, longitude, 1)
            if (!addresses.isNullOrEmpty()) {
                val address = addresses[0]
                val locality = address.locality ?: address.subAdminArea ?: address.adminArea ?: ""
                val feature = address.featureName ?: ""
                if (locality.isNotEmpty() && feature.isNotEmpty()) "$feature, $locality"
                else locality.ifEmpty { "Tawang Pass Sector, Arunachal Pradesh" }
            } else {
                "Tawang Pass Sector, Arunachal Pradesh"
            }
        } catch (e: Exception) {
            "Tawang Pass Sector, Arunachal Pradesh"
        }
    }
}

