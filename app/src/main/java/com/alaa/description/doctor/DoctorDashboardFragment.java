
package com.alaa.description.doctor;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.alaa.description.R;
import com.google.android.material.button.MaterialButton;

public class DoctorDashboardFragment extends Fragment {

    public DoctorDashboardFragment() {
    }

    @Nullable
    @Override
    public View onCreateView(
            @NonNull LayoutInflater inflater,
            @Nullable ViewGroup container,
            @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_doctor_dashboard, container, false
        );
        MaterialButton btnRequests = view.findViewById(R.id.btnRequests);
        MaterialButton btnDoctorProfile = view.findViewById(R.id.btnDoctorProfile);
        MaterialButton btnLogout = view.findViewById(R.id.btnLogout);
        btnRequests.setOnClickListener(v -> {
            Toast.makeText(requireContext(), "Requests screen coming next", Toast.LENGTH_SHORT).show();
        });
        btnDoctorProfile.setOnClickListener(v -> {Toast.makeText(requireContext(), "Profile screen coming next", Toast.LENGTH_SHORT).show();
        });
        btnLogout.setOnClickListener(v -> {
            Toast.makeText(requireContext(),
                    "Logout will be connected next",
                    Toast.LENGTH_SHORT).show();
        });

        return view;
    }
}
