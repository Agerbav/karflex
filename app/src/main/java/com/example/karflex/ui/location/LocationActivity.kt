package com.example.karflex.ui.location

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.Toolbar
import com.example.karflex.R
import org.maplibre.android.MapLibre
import org.maplibre.android.annotations.MarkerOptions
import org.maplibre.android.camera.CameraUpdateFactory
import org.maplibre.android.geometry.LatLng
import org.maplibre.android.maps.MapView

class LocationActivity : AppCompatActivity() {

    companion object {
        // style peta dari OpenFreeMap (datanya OpenStreetMap), gratis dan gak perlu API key
        const val STYLE_URL = "https://tiles.openfreemap.org/styles/liberty"
    }

    private lateinit var mapView: MapView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // MapLibre harus di-init dulu sebelum setContentView
        MapLibre.getInstance(this)
        setContentView(R.layout.activity_location)

        val toolbar = findViewById<Toolbar>(R.id.toolbar)
        setSupportActionBar(toolbar)
        supportActionBar?.title = "Store Location"
        supportActionBar?.setDisplayHomeAsUpEnabled(true)

        val karflex = LatLng(-6.201733, 106.781592)

        mapView = findViewById(R.id.mapView)
        mapView.onCreate(savedInstanceState)
        mapView.getMapAsync { map ->
            map.setStyle(STYLE_URL) {
                val marker = map.addMarker(
                    MarkerOptions()
                        .position(karflex)
                        .title("KarFlex")
                )
                // langsung tampilkan nama marker-nya
                map.selectMarker(marker)
            }
            map.moveCamera(CameraUpdateFactory.newLatLngZoom(karflex, 16.0))
        }
    }

    // MapView perlu ikut lifecycle activity
    override fun onStart() {
        super.onStart()
        mapView.onStart()
    }

    override fun onResume() {
        super.onResume()
        mapView.onResume()
    }

    override fun onPause() {
        super.onPause()
        mapView.onPause()
    }

    override fun onStop() {
        super.onStop()
        mapView.onStop()
    }

    override fun onLowMemory() {
        super.onLowMemory()
        mapView.onLowMemory()
    }

    override fun onDestroy() {
        super.onDestroy()
        mapView.onDestroy()
    }

    override fun onSaveInstanceState(outState: Bundle) {
        super.onSaveInstanceState(outState)
        mapView.onSaveInstanceState(outState)
    }

    override fun onSupportNavigateUp(): Boolean {
        finish()
        return true
    }
}
