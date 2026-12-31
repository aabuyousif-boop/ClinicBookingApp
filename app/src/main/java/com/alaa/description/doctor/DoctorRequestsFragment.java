
package com.alaa.description.doctor;

import android.app.AlertDialog;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.alaa.description.R;
import com.google.android.material.tabs.TabLayout;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.firestore.DocumentSnapshot;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.ListenerRegistration;

import java.util.ArrayList;
import java.util.List;

public class DoctorRequestsFragment extends Fragment {

    private RecyclerView rvDoctorRequests;
    private TextView tvRequestsCount;
    private TabLayout requestsTabLayout;

    private FirebaseFirestore db;
    private FirebaseAuth auth;

    private DoctorRequestsAdapter adapter;

    private final List<Appointment> allAppointments = new ArrayList<>();
    private final List<Appointment> filteredAppointments = new ArrayList<>();

    private ListenerRegistration appointmentsListener;

    private String currentFilter = "All";

    public DoctorRequestsFragment() {
        // Required empty constructor
    }

    @Nullable
    @Override
    public View onCreateView(
            @NonNull LayoutInflater inflater,
            @Nullable ViewGroup container,
            @Nullable Bundle savedInstanceState) {

        View view = inflater.inflate(
                R.layout.fragment_doctor_requests,
                container,
                false
        );

        db = FirebaseFirestore.getInstance();
        auth = FirebaseAuth.getInstance();

        rvDoctorRequests = view.findViewById(R.id.rvDoctorRequests);
        tvRequestsCount = view.findViewById(R.id.tvRequestsCount);
        requestsTabLayout = view.findViewById(R.id.requestsTabLayout);

        rvDoctorRequests.setLayoutManager(
                new LinearLayoutManager(requireContext())
        );

        setupTabs();
        setupBackButton(view);
        setupAdapter();

        loadAppointments();

        return view;
    }

    private void setupTabs() {

        requestsTabLayout.addTab(
                requestsTabLayout.newTab().setText("All")
        );

        requestsTabLayout.addTab(
                requestsTabLayout.newTab().setText("Pending")
        );

        requestsTabLayout.addTab(
                requestsTabLayout.newTab().setText("Accepted")
        );

        requestsTabLayout.addOnTabSelectedListener(
                new TabLayout.OnTabSelectedListener() {

                    @Override
                    public void onTabSelected(TabLayout.Tab tab) {

                        if (tab.getPosition() == 0) {
                            currentFilter = "All";
                        } else if (tab.getPosition() == 1) {
                            currentFilter = "Pending";
                        } else {
                            currentFilter = "Accepted";
                        }

                        filterAppointments();
                    }

                    @Override
                    public void onTabUnselected(TabLayout.Tab tab) {
                    }

                    @Override
                    public void onTabReselected(TabLayout.Tab tab) {
                    }
                }
        );
    }

    private void setupBackButton(View view) {

        TextView btnBack = view.findViewById(R.id.btnBackRequests);

        btnBack.setOnClickListener(v -> {
            requireActivity()
                    .getSupportFragmentManager()
                    .popBackStack();
        });
    }

    private void setupAdapter() {

        adapter = new DoctorRequestsAdapter(
                filteredAppointments,
                new DoctorRequestsAdapter.RequestActionListener() {
                    @Override
                    public void onAccept(String appointmentId) {
                    }
                    @Override
                    public void onReject(String appointmentId) {

                    }
                }
        );

        rvDoctorRequests.setAdapter(adapter);
    }

    private void loadAppointments() {

        if (auth.getCurrentUser() == null) {
            Toast.makeText(
                    requireContext(),
                    "Please login first",
                    Toast.LENGTH_SHORT
            ).show();
            return;
        }
        String doctorId = auth.getCurrentUser().getUid();
        appointmentsListener = db.collection("appointments")
                .whereEqualTo("doctorId", doctorId)
                .addSnapshotListener((value, error) -> {
                    if (!isAdded()) return;
                    if (error != null) {
                        Toast.makeText(
                                requireContext(), "Error loading appointments: " + error.getMessage(), Toast.LENGTH_LONG
                        ).show();
                        return;
                    }
                    if (value == null) return;
                    allAppointments.clear();
                    for (DocumentSnapshot document : value.getDocuments()) {
                        String id = document.getId();
                        String patientName =
                                document.getString("patientName");
                        String status =
                                document.getString("status");
                        String date =
                                document.getString("appointmentDate");
                        String time =
                                document.getString("appointmentTime");
                        String reason =
                                document.getString("visitReason");
                        if (TextUtils.isEmpty(patientName)) {
                            patientName = "Unknown Patient";
                        }

                        if (TextUtils.isEmpty(status)) {
                            status = "pending";
                        }
                        if (TextUtils.isEmpty(date)) {
                            date = "";
                        }

                        if (TextUtils.isEmpty(time)) {
                            time = "";
                        }

                        if (TextUtils.isEmpty(reason)) {
                            reason = "No reason provided";
                        }

                        Appointment appointment = new Appointment(
                                id,
                                patientName,
                                status,
                                date,
                                time,
                                reason
                        );

                        allAppointments.add(appointment);
                    }

                    updatePendingCount();
                    filterAppointments();
                });
    }

    private void updatePendingCount() {

        int pendingCount = 0;

        for (Appointment appointment : allAppointments) {

            if ("pending".equalsIgnoreCase(appointment.getStatus())) {
                pendingCount++;
            }
        }

        tvRequestsCount.setText(String.valueOf(pendingCount));
    }

    private void filterAppointments() {

        filteredAppointments.clear();

        for (Appointment appointment : allAppointments) {

            String status = appointment.getStatus();

            if ("All".equals(currentFilter)) {

                filteredAppointments.add(appointment);

            } else if (status != null &&
                    status.equalsIgnoreCase(currentFilter)) {

                filteredAppointments.add(appointment);
            }
        }

        adapter.notifyDataSetChanged();
    }

    private void acceptAppointment(Appointment appointment) {

        db.collection("appointments")
                .document(appointment.getId())
                .update("status", "accepted")
                .addOnSuccessListener(unused -> {
                    if (!isAdded()) return;
                    Toast.makeText(requireContext(), "Appointment accepted", Toast.LENGTH_SHORT).show();
                })
                .addOnFailureListener(e -> {
                    if (!isAdded()) return;Toast.makeText(requireContext(), "Failed: " + e.getMessage(), Toast.LENGTH_LONG).show();
                });
    }

    private void showRejectDialog(Appointment appointment) {
        EditText reasonInput = new EditText(requireContext());
        reasonInput.setHint("Enter rejection reason");
        reasonInput.setPadding(40, 30, 40, 30);
        new AlertDialog.Builder(requireContext())
                .setTitle("Reject Appointment")
                .setMessage("Please enter the reason for rejection:")
                .setView(reasonInput)
                .setNegativeButton("Cancel", (dialog, which) -> dialog.dismiss())
                .setPositiveButton("Reject", (dialog, which) -> {
                    String reason = reasonInput.getText()
                            .toString()
                            .trim();
                    if (reason.isEmpty()) {
                        Toast.makeText(
                                requireContext(),
                                "Please enter a reason",
                                Toast.LENGTH_SHORT
                        ).show();
                        return;
                    }
                    rejectAppointment(appointment, reason);
                })
                .show();
    }

    private void rejectAppointment(
            Appointment appointment,
            String reason) {
        db.collection("appointments")
                .document(appointment.getId())
                .update("status", "rejected",
                        "rejectionReason", reason
                )
                .addOnSuccessListener(unused -> {
                    if (!isAdded()) return;
                    Toast.makeText(requireContext(), "Appointment rejected", Toast.LENGTH_SHORT).show();
                })
                .addOnFailureListener(e -> {
                    if (!isAdded()) return;
                    Toast.makeText(
                            requireContext(), "Failed: " + e.getMessage(), Toast.LENGTH_LONG).show();
                });
    }
    @Override
    public void onDestroyView() {
        super.onDestroyView();
        if (appointmentsListener != null) {
            appointmentsListener.remove();
            appointmentsListener = null;
        }
    }
}
