package com.example.android_lab_class;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

public class LauncherActivity extends AppCompatActivity {

    private Button btnOpenContact;
    private Button btnOpenInternet;
    private Button btnOpenMaps;
    private Button btnOpenDemo;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_launcher);

        initViews();
        setupNavigation();
    }

    private void initViews() {
        btnOpenContact = findViewById(R.id.btn_open_contact);
        btnOpenInternet = findViewById(R.id.btn_open_internet);
        btnOpenMaps = findViewById(R.id.btn_open_maps);
        btnOpenDemo = findViewById(R.id.btn_open_demo);
    }

    private void setupNavigation() {
        btnOpenContact.setOnClickListener(v -> 
                startActivity(new Intent(LauncherActivity.this, MainActivity.class)));

        btnOpenInternet.setOnClickListener(v -> 
                startActivity(new Intent(LauncherActivity.this, InternetConnectivity.class)));

        btnOpenMaps.setOnClickListener(v -> 
                startActivity(new Intent(LauncherActivity.this, MapsActivity.class)));

        btnOpenDemo.setOnClickListener(v -> 
                startActivity(new Intent(LauncherActivity.this, DemoActivity.class)));
    }
}
