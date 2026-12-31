
package com.alaa.description.doctor;

import android.content.Intent;
import android.os.Bundle;
import android.widget.LinearLayout;

import androidx.appcompat.app.AppCompatActivity;

import com.alaa.description.MainActivity;
import com.alaa.description.R;
import com.google.android.material.button.MaterialButton;

public class welcome extends AppCompatActivity {

    MaterialButton btnPatient, btnCaregiver;
    LinearLayout btnBack;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_welcome);
        btnPatient = findViewById(R.id.btnPatient);
        btnCaregiver = findViewById(R.id.btnCaregiver);
        btnBack = findViewById(R.id.btnBack);
        btnCaregiver.setOnClickListener(v -> {
            Intent intent = new Intent(welcome.this, signup.class);
            startActivity(intent);
        });

        btnPatient.setOnClickListener(v -> {
            Intent intent = new Intent(welcome.this, MainActivity.class);
            startActivity(intent);
        });

        btnBack.setOnClickListener(v -> finish());
    }
}
