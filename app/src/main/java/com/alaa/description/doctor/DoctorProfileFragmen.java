
package com.alaa.description.doctor;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.Toast;

import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.alaa.description.R;
import com.google.android.material.button.MaterialButton;

public class DoctorProfileFragmen extends Fragment {

    ImageView ivProfileDoctor;

    EditText etName, etEmail, etPhone, etSpecialty;
    EditText etClinicName, etClinicAddress, etFee, etBio;

    MaterialButton btnChangePhoto, btnSaveProfile;
    ActivityResultLauncher<String> photoPicker;
    public DoctorProfileFragmen() {
        // Required empty constructor
    }

    @Override
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        photoPicker = registerForActivityResult(
                new ActivityResultContracts.GetContent(),
                uri -> {
                    if (uri != null && ivProfileDoctor != null) {
                        ivProfileDoctor.setImageURI(uri);
                    }
                }
        );
    }

    @Nullable
    @Override
    public View onCreateView(
            @NonNull LayoutInflater inflater,
            @Nullable ViewGroup container,
            @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(
                R.layout.fragment_doctor_profile,
                container,
                false
        );
        ivProfileDoctor = view.findViewById(R.id.ivProfileDoctor);
        etName = view.findViewById(R.id.etProfileName);
        etEmail = view.findViewById(R.id.etProfileEmail);
        etPhone = view.findViewById(R.id.etProfilePhone);
        etSpecialty = view.findViewById(R.id.etProfileSpecialty);
        etClinicName = view.findViewById(R.id.etProfileClinicName);
        etClinicAddress = view.findViewById(R.id.etProfileClinicAddress);
        etFee = view.findViewById(R.id.etProfileFee);
        etBio = view.findViewById(R.id.etProfileBio);
        btnChangePhoto = view.findViewById(R.id.btnChangeProfilePhoto);
        btnSaveProfile = view.findViewById(R.id.btnSaveDoctorProfile);
        btnChangePhoto.setOnClickListener(v ->
                photoPicker.launch("image/*")
        );
        btnSaveProfile.setOnClickListener(v -> saveProfile());
        return view;
    }
    private void saveProfile() {
        String name = etName.getText().toString().trim();
        String phone = etPhone.getText().toString().trim();
        String specialty = etSpecialty.getText().toString().trim();
        String clinic = etClinicName.getText().toString().trim();
        String address = etClinicAddress.getText().toString().trim();
        if (name.isEmpty() || phone.isEmpty()
                || specialty.isEmpty() || clinic.isEmpty()
                || address.isEmpty()) {
            Toast.makeText(requireContext(),
                    "Please fill in all required fields",
                    Toast.LENGTH_SHORT).show();
            return;
        }

        Toast.makeText(requireContext(),
                "Profile information is valid",
                Toast.LENGTH_SHORT).show();
    }
}
