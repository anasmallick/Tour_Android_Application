package com.shshzain.tour_test_1;

import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.location.Location;
import android.widget.Button;
import android.widget.Toast;

import com.google.android.gms.maps.CameraUpdate;
import com.google.android.gms.maps.CameraUpdateFactory;
import com.google.android.gms.maps.GoogleMap;
import com.google.android.gms.maps.OnMapReadyCallback;
import com.google.android.gms.maps.SupportMapFragment;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.MarkerOptions;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.MarkerOptions;
import com.google.android.gms.maps.model.PolylineOptions;

public class Map_Fragment extends Fragment {

    LatLng marker1LatLng = null;
    LatLng marker2LatLng = null;
    Button btn_clear;
    GoogleMap googleMap;
    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {



        View view = inflater.inflate(R.layout.fragment_map_,container,false);



        SupportMapFragment supportMapFragment = (SupportMapFragment) getChildFragmentManager().findFragmentById(R.id.MY_MAP);

        supportMapFragment.getMapAsync(new OnMapReadyCallback() {
            @Override
            public void onMapReady(@NonNull GoogleMap gmap) {
//                googleMap.setOnMapClickListener(new GoogleMap.OnMapClickListener() {
//                    @Override
//                    public void onMapClick(@NonNull LatLng latLng) {
//                        MarkerOptions markerOptions = new MarkerOptions();
//                        markerOptions.position(latLng);
//                        markerOptions.title(latLng.latitude+" KG "+latLng.longitude);
//                        googleMap.clear();
//                        googleMap.animateCamera(CameraUpdateFactory.newLatLngZoom(latLng , 20));
//                        googleMap.addMarker(markerOptions);
//
//                    }
//                });

                googleMap = gmap;


                googleMap.setOnMapClickListener(new GoogleMap.OnMapClickListener() {
                    @Override
                    public void onMapClick(@NonNull LatLng latLng) {
                        if (marker1LatLng == null) {
                            marker1LatLng = latLng;
                            MarkerOptions markerOptions = new MarkerOptions();
                            markerOptions.position(marker1LatLng);
                            markerOptions.title(marker1LatLng.latitude + " KG " + marker1LatLng.longitude);
                            googleMap.addMarker(markerOptions);
                        } else if (marker2LatLng == null) {
                            marker2LatLng = latLng;
                            MarkerOptions markerOptions = new MarkerOptions();
                            markerOptions.position(marker2LatLng);
                            markerOptions.title(marker2LatLng.latitude + " KG " + marker2LatLng.longitude);
                            googleMap.addMarker(markerOptions);

                            // Draw route
                            PolylineOptions polylineOptions = new PolylineOptions();
                            polylineOptions.add(marker1LatLng, marker2LatLng);
                            googleMap.addPolyline(polylineOptions);

                            // Calculate distance
                            float[] results = new float[1];
                            Location.distanceBetween(
                                    marker1LatLng.latitude, marker1LatLng.longitude,
                                    marker2LatLng.latitude, marker2LatLng.longitude,
                                    results);
                            float distance = results[0];
                            Toast.makeText(getContext(), "Distance: " + distance + " meters", Toast.LENGTH_SHORT).show();
                        }
                    }
                });
            }
        });

        Button clearButton = view.findViewById(R.id.clear_btn);

        // Set an OnClickListener for the clear button
        clearButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Clear markers and reset variables
                marker1LatLng = null;
                marker2LatLng = null;
                googleMap.clear();
            }
        });

        return view;
    }
}