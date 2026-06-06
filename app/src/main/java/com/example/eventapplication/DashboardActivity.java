package com.example.eventapplication;

import static androidx.core.content.ContextCompat.startActivity;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

public class DashboardActivity extends AppCompatActivity {

    Button bookBTN, viewBTN, participateBTN, locationBTN;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_dashboard);

        bookBTN = findViewById(R.id.bookBTN);
        viewBTN = findViewById(R.id.viewBTN);
        participateBTN = findViewById(R.id.participateBTN);
        locationBTN = findViewById(R.id.locationBTN);

        // Book Event Button
        bookBTN.setOnClickListener(v -> {

            Intent intent = new Intent(
                    DashboardActivity.this,
                    BookEventActivity.class);

            startActivity(intent);

        });

        // View Event Button
        viewBTN.setOnClickListener(v -> {

            Intent intent = new Intent(
                    DashboardActivity.this,
                    ViewEventActivity.class);

            startActivity(intent);

        });

        // Participate Event Button
        participateBTN.setOnClickListener(v -> {

            Intent intent = new Intent(
                    DashboardActivity.this,
                    ParticipateActivity.class);

            startActivity(intent);

        });

        // Location Button
        locationBTN.setOnClickListener(v -> {

            Intent intent = new Intent(
                    DashboardActivity.this,
                        LocationActivity.class);

            startActivity(intent);

        });

    }
}