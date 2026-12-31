
package com.alaa.description.doctor;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.alaa.description.R;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.textfield.TextInputEditText;

public class AppointmentDetailsFragment extends Fragment {

    private TextView tvStatus;
    private TextView tvDate;
    private TextView tvTime;
    private TextView tvPatientName;
    private TextView tvPatientPhone;
    private TextView tvReason;
    private TextView tvAttachmentName;

    private TextInputEditText etDoctorNotes;

    private MaterialButton btnMarkCompleted;

    public AppointmentDetailsFragment() {
        // Required empty public constructor
    }
    @Nullable
    @Override
    public View onCreateView(
            @NonNull LayoutInflater inflater,
            @Nullable ViewGroup container,
            @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(
                R.layout.fragment_appointment_details2,
                container,
                false
        );

        tvStatus = view.findViewById(R.id.tvDetailStatuss);
        tvDate = view.findViewById(R.id.tvDetailDate);
        tvTime = view.findViewById(R.id.tvDetailTime);
        tvPatientName = view.findViewById(R.id.tvDetailPatientName);
        tvPatientPhone = view.findViewById(R.id.tvDetailPatientPhone);
        tvReason = view.findViewById(R.id.tvDetailReason);
        tvAttachmentName = view.findViewById(R.id.tvAttachmentName);
        etDoctorNotes = view.findViewById(R.id.etDoctorNotes);

        btnMarkCompleted =
                view.findViewById(R.id.btnMarkCompleted);

        // Temporary sample data until Firestore connection
        tvStatus.setText("Status: Accepted");
        tvDate.setText("Date: 29/12/2026");
        tvTime.setText("Time: 10:30 AM - 11:00 AM");

        tvPatientName.setText("Patient: Patient Name");
        tvPatientPhone.setText("Phone: 0590000000");
        tvReason.setText("Reason: General consultation");

        tvAttachmentName.setText("No attachment");

        // Back button
        TextView btnBack = view.findViewById(R.id.btnBackDetails);

        btnBack.setOnClickListener(v ->
                requireActivity()
                        .getSupportFragmentManager()
                        .popBackStack()
        );

        // Attachment button
        TextView btnViewAttachment =
                view.findViewById(R.id.btnViewAttachment);

        btnViewAttachment.setOnClickListener(v ->
                Toast.makeText(
                        requireContext(),
                        "Attachment will be connected later",
                        Toast.LENGTH_SHORT
                ).show()
        );

        // Mark appointment as completed
        btnMarkCompleted.setOnClickListener(v -> {

            String notes = etDoctorNotes.getText() == null
                    ? ""
                    : etDoctorNotes.getText().toString().trim();

            tvStatus.setText("Status: Completed");

            Toast.makeText(
                    requireContext(),
                    "Appointment marked as completed",
                    Toast.LENGTH_SHORT
            ).show();
        });

        return view;
    }
}
