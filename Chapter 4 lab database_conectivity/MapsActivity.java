package com.example.android_lab_class;

import android.Manifest;
import android.content.pm.PackageManager;
import android.location.Address;
import android.location.Geocoder;
import android.location.Location;
import android.location.LocationListener;
import android.os.Bundle;
import android.widget.TextView;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import com.google.android.gms.maps.CameraUpdateFactory;
import com.google.android.gms.maps.GoogleMap;
import com.google.android.gms.maps.OnMapReadyCallback;
import com.google.android.gms.maps.SupportMapFragment;
import com.google.android.gms.maps.UiSettings;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.MarkerOptions;
import com.google.android.gms.maps.model.PointOfInterest;
import java.io.IOException;
import java.util.List;
import java.util.Locale;

public class MapsActivity extends AppCompatActivity implements 
        OnMapReadyCallback, 
        LocationListener, 
        GoogleMap.OnPoiClickListener {

    private static final int PERMISSION_REQ_LOCATION = 1001;
    private GoogleMap googleMapInstance;
    private UiSettings mapUiSettings;
    private TextView tvLocationStatus;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_maps);

        tvLocationStatus = findViewById(R.id.tv_location_status);
        
        SupportMapFragment mapFragment = (SupportMapFragment) getSupportFragmentManager()
                .findFragmentById(R.id.map_view_fragment);
        if (mapFragment != null) {
            mapFragment.getMapAsync(this);
        }
    }

    @Override
    public void onMapReady(@NonNull GoogleMap googleMap) {
        googleMapInstance = googleMap;
        mapUiSettings = googleMapInstance.getUiSettings();
        
        configureMapSettings();
        
        LatLng jimmaCoords = new LatLng(7.6736450324877294, 36.83693743308046);
        googleMapInstance.addMarker(new MarkerOptions().position(jimmaCoords).title("Marker in Jimma"));
        googleMapInstance.moveCamera(CameraUpdateFactory.newLatLngZoom(jimmaCoords, 15f));
        
        requestUserLocationAccess();
    }

    private void configureMapSettings() {
        if (mapUiSettings != null) {
            mapUiSettings.setZoomControlsEnabled(true);
            mapUiSettings.setCompassEnabled(true);
            mapUiSettings.setScrollGesturesEnabled(true);
            mapUiSettings.setZoomGesturesEnabled(true);
            mapUiSettings.setTiltGesturesEnabled(true);
            mapUiSettings.setRotateGesturesEnabled(true);
            mapUiSettings.setIndoorLevelPickerEnabled(true);
        }
        if (googleMapInstance != null) {
            googleMapInstance.setMapType(GoogleMap.MAP_TYPE_SATELLITE);
            googleMapInstance.setTrafficEnabled(true);
            googleMapInstance.setIndoorEnabled(true);
            googleMapInstance.setOnPoiClickListener(this);
        }
    }

    private void requestUserLocationAccess() {
        if (ContextCompat.checkSelfPermission(this, Manifest.permission.ACCESS_FINE_LOCATION) 
                == PackageManager.PERMISSION_GRANTED) {
            if (googleMapInstance != null) {
                googleMapInstance.setMyLocationEnabled(true);
                if (mapUiSettings != null) {
                    mapUiSettings.setMyLocationButtonEnabled(true);
                }
            }
        } else {
            ActivityCompat.requestPermissions(
                this,
                new String[]{Manifest.permission.ACCESS_FINE_LOCATION, Manifest.permission.ACCESS_COARSE_LOCATION},
                PERMISSION_REQ_LOCATION
            );
        }
    }

    @Override
    public void onRequestPermissionsResult(int requestCode, @NonNull String[] permissions, @NonNull int[] grantResults) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);
        if (requestCode == PERMISSION_REQ_LOCATION) {
            if (grantResults.length > 0 && grantResults[0] == PackageManager.PERMISSION_GRANTED) {
                requestUserLocationAccess();
            }
        }
    }

    public void searchLocation(String locationQuery) {
        if (locationQuery == null || locationQuery.trim().isEmpty()) return;
        Geocoder geocoder = new Geocoder(this);
        try {
            List<Address> resultsList = geocoder.getFromLocationName(locationQuery, 1);
            if (resultsList != null && !resultsList.isEmpty()) {
                Address foundAddress = resultsList.get(0);
                LatLng targetLatLng = new LatLng(foundAddress.getLatitude(), foundAddress.getLongitude());
                googleMapInstance.addMarker(new MarkerOptions().position(targetLatLng).title(locationQuery));
                googleMapInstance.animateCamera(CameraUpdateFactory.newLatLngZoom(targetLatLng, 14f));
                Toast.makeText(this, "Found: " + foundAddress.getAddressLine(0), Toast.LENGTH_SHORT).show();
            }
        } catch (IOException e) {
            e.printStackTrace();
            Toast.makeText(this, "Geocoding failed: " + e.getMessage(), Toast.LENGTH_SHORT).show();
        }
    }

    @Override
    public void onPoiClick(@NonNull PointOfInterest poi) {
        Toast.makeText(this, "POI: " + poi.name + "\nID: " + poi.placeId, Toast.LENGTH_SHORT).show();
        if (tvLocationStatus != null) {
            tvLocationStatus.setText(String.format(Locale.getDefault(), "POI: %s (Lat: %s, Lng: %s)", 
                poi.name, poi.latLng.latitude, poi.latLng.longitude));
        }
    }

    @Override
    public void onLocationChanged(@NonNull Location location) {
        if (tvLocationStatus != null) {
            tvLocationStatus.setText(String.format(Locale.getDefault(), "Lat: %f, Lng: %f", 
                location.getLatitude(), location.getLongitude()));
        }
    }
}
