
package com.alaa.description.doctor;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.util.Patterns;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.ImageView;
import android.widget.Toast;

import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AppCompatActivity;

import com.alaa.description.R;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.firestore.FirebaseFirestore;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

public class signup extends AppCompatActivity {

    EditText etDoctorName, etDoctorEmail, etDoctorPassword;
    EditText etDoctorPhone, etDoctorSpecialty;
    EditText etClinicName, etClinicAddress;

    Button btnDoctorSignUp, btnChooseDoctorPhoto;
    TextView tvDoctorLogin;
    ImageView ivDoctorPhoto;

    FirebaseAuth auth;
    FirebaseFirestore db;

    Uri doctorPhotoUri;

    ActivityResultLauncher<String> photoPicker;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_signup);

        // Initialize Views
        etDoctorName = findViewById(R.id.etDoctorName);
        etDoctorEmail = findViewById(R.id.etDoctorEmail);
        etDoctorPassword = findViewById(R.id.etDoctorPassword);
        etDoctorPhone = findViewById(R.id.etDoctorPhone);
        etDoctorSpecialty = findViewById(R.id.etDoctorSpecialty);
        etClinicName = findViewById(R.id.etClinicName);
        etClinicAddress = findViewById(R.id.etClinicAddress);

        btnDoctorSignUp = findViewById(R.id.btnDoctorSignUp);
        btnChooseDoctorPhoto = findViewById(R.id.btnChooseDoctorPhoto);

        tvDoctorLogin = findViewById(R.id.tvDoctorLogin);
        ivDoctorPhoto = findViewById(R.id.ivDoctorPhoto);

        // Firebase
        auth = FirebaseAuth.getInstance();
        db = FirebaseFirestore.getInstance();

        // Choose Doctor Photo
        photoPicker = registerForActivityResult(
                new ActivityResultContracts.GetContent(),
                uri -> {
                    if (uri != null) {
                        doctorPhotoUri = uri;
                        ivDoctorPhoto.setImageURI(doctorPhotoUri);
                    }
                }
        );

        btnChooseDoctorPhoto.setOnClickListener(v ->
                photoPicker.launch("image/*")
        );

        // Register Doctor
        btnDoctorSignUp.setOnClickListener(v -> registerDoctor());


        tvDoctorLogin.setOnClickListener(v -> {
            Intent intent = new Intent(signup.this, SignIn.class);
            startActivity(intent);
        });
    }

    private void registerDoctor() {

        String name = etDoctorName.getText().toString().trim();
        String email = etDoctorEmail.getText().toString().trim();
        String password = etDoctorPassword.getText().toString().trim();
        String phone = etDoctorPhone.getText().toString().trim();
        String specialty = etDoctorSpecialty.getText().toString().trim();
        String clinicName = etClinicName.getText().toString().trim();
        String clinicAddress = etClinicAddress.getText().toString().trim();

        // Validate Name
        if (name.isEmpty()) {
            etDoctorName.setError("Doctor name is required");
            etDoctorName.requestFocus();
            return;
        }

        if (name.length() < 3) {
            etDoctorName.setError("Name must contain at least 3 characters");
            etDoctorName.requestFocus();
            return;
        }

        // Validate Email
        if (email.isEmpty()) {
            etDoctorEmail.setError("Email is required");
            etDoctorEmail.requestFocus();
            return;
        }

        if (!Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
            etDoctorEmail.setError("Enter a valid email address");
            etDoctorEmail.requestFocus();
            return;
        }

        // Validate Password
        if (password.isEmpty()) {
            etDoctorPassword.setError("Password is required");
            etDoctorPassword.requestFocus();
            return;
        }

        if (password.length() < 6) {
            etDoctorPassword.setError("Password must be at least 6 characters");
            etDoctorPassword.requestFocus();
            return;
        }

        // Validate Phone
        if (phone.isEmpty()) {
            etDoctorPhone.setError("Phone number is required");
            etDoctorPhone.requestFocus();
            return;
        }

        if (!phone.matches("\\+?[0-9]{8,15}")) {
            etDoctorPhone.setError("Enter a valid phone number");
            etDoctorPhone.requestFocus();
            return;
        }

        // Validate Specialty
        if (specialty.isEmpty()) {
            etDoctorSpecialty.setError("Specialty is required");
            etDoctorSpecialty.requestFocus();
            return;
        }

        // Validate Clinic Name
        if (clinicName.isEmpty()) {
            etClinicName.setError("Clinic name is required");
            etClinicName.requestFocus();
            return;
        }

        // Validate Clinic Address
        if (clinicAddress.isEmpty()) {
            etClinicAddress.setError("Clinic address is required");
            etClinicAddress.requestFocus();
            return;
        }

        // Validate Photo
        if (doctorPhotoUri == null) {
            Toast.makeText(this,
                    "Please choose your profile photo",
                    Toast.LENGTH_SHORT).show();
            return;
        }

        // Disable Button
        btnDoctorSignUp.setEnabled(false);

        // Create Firebase Account
        auth.createUserWithEmailAndPassword(email, password)
                .addOnCompleteListener(task -> {

                    if (!task.isSuccessful()) {

                        btnDoctorSignUp.setEnabled(true);

                        String error = task.getException() != null
                                ? task.getException().getMessage()
                                : "Unknown error";

                        Toast.makeText(this,
                                "Registration failed: " + error,
                                Toast.LENGTH_LONG).show();

                        return;
                    }

                    String uid = auth.getCurrentUser().getUid();

                    // Doctor Data
                    Map<String, Object> doctor = new HashMap<>();

                    doctor.put("uid", uid);
                    doctor.put("name", name);
                    doctor.put("email", email);
                    doctor.put("phone", phone);
                    doctor.put("specialty", specialty);
                    doctor.put("clinicName", clinicName);
                    doctor.put("clinicAddress", clinicAddress);
                    doctor.put("role", "doctor");

                    // Additional fields for doctor profile
                    doctor.put("bio", "");
                    doctor.put("consultationFee", 0);
                    doctor.put("experienceYears", 0);
                    doctor.put("availableSlots",new ArrayList<String>());
                    doctor.put("photoUrl", "");

                    // Save in users collection
                    db.collection("users")
                            .document(uid)
                            .set(doctor)
                            .addOnSuccessListener(unused -> {

                                // Save in doctors collection
                                db.collection("doctors")
                                        .document(uid)
                                        .set(doctor)
                                        .addOnSuccessListener(unused2 -> {

                                            Toast.makeText(this,
                                                    "Doctor registered successfully!",
                                                    Toast.LENGTH_SHORT).show();

                                            Intent intent = new Intent(
                                                    signup.this,
                                                    DoctorMainActivity.class
                                            );

                                            startActivity(intent);
                                            finish();

                                        })
                                        .addOnFailureListener(e -> {

                                            btnDoctorSignUp.setEnabled(true);

                                            Toast.makeText(this,
                                                    "Failed to save doctor profile: "
                                                            + e.getMessage(),
                                                    Toast.LENGTH_LONG).show();
                                        });

                            })
                            .addOnFailureListener(e -> {

                                btnDoctorSignUp.setEnabled(true);

                                Toast.makeText(this,
                                        "Failed to save user: "
                                                + e.getMessage(),
                                        Toast.LENGTH_LONG).show();
                            });
                });
    }
}
