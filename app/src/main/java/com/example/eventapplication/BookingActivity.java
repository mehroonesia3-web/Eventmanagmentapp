package com.example.eventapplication;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class BookingActivity extends AppCompatActivity {

    EditText nameET, phoneET, eventET;
    Button bookBTN;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_booking);

        nameET = findViewById(R.id.nameET);
        phoneET = findViewById(R.id.phoneET);
        eventET = findViewById(R.id.eventET);

        bookBTN = findViewById(R.id.bookBTN);

        bookBTN.setOnClickListener(v -> {

            String name = nameET.getText().toString();
            String phone = phoneET.getText().toString();
            String event = eventET.getText().toString();

            if(name.isEmpty() || phone.isEmpty() || event.isEmpty()) {

                Toast.makeText(this,
                        "Please fill all fields",
                        Toast.LENGTH_SHORT).show();

            }

            else {

                Toast.makeText(this,
                        "Event Booked Successfully",
                        Toast.LENGTH_SHORT).show();

            }

        });

    }
}