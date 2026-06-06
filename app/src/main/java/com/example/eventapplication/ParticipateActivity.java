package com.example.eventapplication;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class ParticipateActivity extends AppCompatActivity {

    EditText nameET, emailET;
    Button participateBTN;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_participate);

        nameET = findViewById(R.id.nameET);
        emailET = findViewById(R.id.emailET);
        participateBTN = findViewById(R.id.participateBTN);

        participateBTN.setOnClickListener(v -> {

            String name = nameET.getText().toString();
            String email = emailET.getText().toString();

            if(name.isEmpty() || email.isEmpty()) {

                Toast.makeText(this,
                        "Please fill all fields",
                        Toast.LENGTH_SHORT).show();

            }

            else {

                Toast.makeText(this,
                        "Participation Successful",
                        Toast.LENGTH_SHORT).show();

            }

        });

    }
}