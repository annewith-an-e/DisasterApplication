package com.example.disasterapp;

import android.os.Bundle;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import java.util.HashMap;
import java.util.Map;

public class DetailsActivity extends AppCompatActivity {

    Map<String, String> safetyTipsMap;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_details);

        safetyTipsMap = new HashMap<>();
        safetyTipsMap.put("Earthquake", "Drop, Cover, and Hold On during an earthquake...");
        safetyTipsMap.put("Fire", "Stop, Drop, and Roll if clothes catch fire...");
        safetyTipsMap.put("Flood", "Avoid floodwaters and move to higher ground...");
        safetyTipsMap.put("Typhoon", "Secure loose objects and stay indoors...");

        String disasterType = getIntent().getStringExtra("DISASTER_TYPE");
        TextView tvSafetyTips = findViewById(R.id.tvSafetyTips);

        if (disasterType != null && safetyTipsMap.containsKey(disasterType)) {
            tvSafetyTips.setText(safetyTipsMap.get(disasterType));
            setTitle(disasterType + " Safety Tips");
        } else {
            tvSafetyTips.setText("No tips available.");
            setTitle("Safety Tips");
        }
    }
}
