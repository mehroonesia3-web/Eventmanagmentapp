package com.example.eventapplication;

import android.os.Bundle;
import android.widget.Button;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class LocationActivity extends AppCompatActivity {

    Button islamabadBTN, lahoreBTN, multanBTN, karachiBTN;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_location);

        islamabadBTN = findViewById(R.id.islamabadBTN);
        lahoreBTN = findViewById(R.id.lahoreBTN);
        multanBTN = findViewById(R.id.multanBTN);
        karachiBTN = findViewById(R.id.karachiBTN);

        // Islamabad Button
        islamabadBTN.setOnClickListener(v -> {

            Toast.makeText(this,
                    "Islamabad Location Confirmed Successfully",
                    Toast.LENGTH_SHORT).show();

        });

        // Lahore Button
        lahoreBTN.setOnClickListener(v -> {

            Toast.makeText(this,
                    "Lahore Location Confirmed Successfully",
                    Toast.LENGTH_SHORT).show();

        });

        // Multan Button
        multanBTN.setOnClickListener(v -> {

            Toast.makeText(this,
                    "Multan Location Confirmed Successfully",
                    Toast.LENGTH_SHORT).show();

        });

        // Karachi Button
        karachiBTN.setOnClickListener(v -> {

            Toast.makeText(this,
                    "Karachi Location Confirmed Successfully",
                    Toast.LENGTH_SHORT).show();

        });

    }
}