
package com.alaa.description.doctor;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.alaa.description.R;
import com.google.firebase.auth.FirebaseAuth;

public class SignIn extends AppCompatActivity {

    EditText email, password;
    Button btlogin;
    FirebaseAuth firebaseAuth;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_sign_in);

        email = findViewById(R.id.etEmail);
        password = findViewById(R.id.etPassword);
        btlogin = findViewById(R.id.btnLogin);

        firebaseAuth = FirebaseAuth.getInstance();

        btlogin.setOnClickListener(v -> {

            String em = email.getText().toString().trim();
            String pass = password.getText().toString().trim();

            if (em.isEmpty() || pass.isEmpty()) {
                Toast.makeText(this,
                        "Please enter email and password",
                        Toast.LENGTH_SHORT).show();
                return;
            }

            firebaseAuth.signInWithEmailAndPassword(em, pass)
                    .addOnCompleteListener(task -> {

                        if (task.isSuccessful()) {

                            Toast.makeText(this,
                                    "Sign In Successfully",
                                    Toast.LENGTH_SHORT).show();

                            Intent intent = new Intent(
                                    SignIn.this,
                                    DoctorMainActivity.class
                            );

                            startActivity(intent);
                            finish();

                        } else {

                            Toast.makeText(this,
                                    "Sign In Failed: " +
                                            task.getException().getMessage(),
                                    Toast.LENGTH_LONG).show();
                        }
                    });
        });
    }
}
