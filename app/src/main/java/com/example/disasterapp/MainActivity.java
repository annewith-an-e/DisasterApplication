package com.example.disasterapp;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

import java.util.HashMap;
import java.util.Map;

public class MainActivity extends AppCompatActivity {

    Map<Integer, String> disasterMap;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        disasterMap = new HashMap<>();
        disasterMap.put(R.id.btnEarthquake, "Earthquake");
        disasterMap.put(R.id.btnFire, "Fire");
        disasterMap.put(R.id.btnFlood, "Flood");
        disasterMap.put(R.id.btnTyphoon, "Typhoon");

        Button btnEarthquake = findViewById(R.id.btnEarthquake);
        Button btnFire = findViewById(R.id.btnFire);
        Button btnFlood = findViewById(R.id.btnFlood);
        Button btnTyphoon = findViewById(R.id.btnTyphoon);
        Button btnHotlines = findViewById(R.id.btnHotlines);
        Button btnFindSafeZone = findViewById(R.id.btnFindSafeZone);

        View.OnClickListener disasterClickListener = new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(MainActivity.this, MainActivity.class);
                intent.putExtra("DISASTER_TYPE", disasterMap.get(v.getId()));
                startActivity(intent);
            }
        };

        btnEarthquake.setOnClickListener(disasterClickListener);
        btnFire.setOnClickListener(disasterClickListener);
        btnFlood.setOnClickListener(disasterClickListener);
        btnTyphoon.setOnClickListener(disasterClickListener);

        btnHotlines.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(MainActivity.this, MainActivity.class));
            }
        });

        btnFindSafeZone.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(MainActivity.this, MainActivity.class));
            }
        });
    }
}
