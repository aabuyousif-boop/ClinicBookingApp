package com.alaa.description;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AlertDialog;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import androidx.navigation.Navigation;
import androidx.recyclerview.widget.RecyclerView;
import com.alaa.description.adapters.AppointmentAdapter;
import com.alaa.description.models.Appointment;
import com.alaa.description.viewmodel.PatientViewModel;
import com.google.android.material.tabs.TabLayout;
import java.util.ArrayList;
import java.util.List;

public class MyAppointmentsFragment extends Fragment {

    private PatientViewModel viewModel;
    private AppointmentAdapter adapter;
    private List<Appointment> allAppointments = new ArrayList<>();
    private int currentTab = 0; // 0 = القادمة, 1 = السابقة

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_my_appointments, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        viewModel = new ViewModelProvider(requireActivity()).get(PatientViewModel.class);

        TabLayout tabLayout = view.findViewById(R.id.tabLayoutAppointments);
        ProgressBar progressBar = view.findViewById(R.id.progressBarAppointments);
        TextView tvEmpty = view.findViewById(R.id.tvEmptyAppointments);
        RecyclerView rvAppointments = view.findViewById(R.id.rvAppointments);

        adapter = new AppointmentAdapter(new AppointmentAdapter.OnAppointmentActionListener() {
            @Override
            public void onDetailsClick(Appointment appointment) {
                viewModel.selectAppointment(appointment);
                Navigation.findNavController(view).navigate(R.id.appointmentDetailsFragment);
            }

            @Override
            public void onSecondaryActionClick(Appointment appointment) {
                String status = appointment.getStatus();
                if ("Completed".equals(status)) {
                    viewModel.selectAppointment(appointment);
                    Navigation.findNavController(view).navigate(R.id.rateDoctorFragment);
                } else {
                    new AlertDialog.Builder(requireContext())
                            .setTitle("إلغاء الموعد")
                            .setMessage("هل أنت متأكد من رغبتك في إلغاء هذا الموعد؟")
                            .setPositiveButton("نعم، إلغاء", (dialog, which) -> {
                                viewModel.cancelAppointment(appointment.getId());
                                Toast.makeText(requireContext(), "تم إلغاء الموعد", Toast.LENGTH_SHORT).show();
                            })
                            .setNegativeButton("تراجع", null)
                            .show();
                }
            }
        });
        rvAppointments.setAdapter(adapter);

        tabLayout.addOnTabSelectedListener(new TabLayout.OnTabSelectedListener() {
            @Override
            public void onTabSelected(TabLayout.Tab tab) {
                currentTab = tab.getPosition();
                filterAppointments(tvEmpty);
            }
            @Override public void onTabUnselected(TabLayout.Tab tab) {}
            @Override public void onTabReselected(TabLayout.Tab tab) {}
        });

        progressBar.setVisibility(View.VISIBLE);
        viewModel.getAppointments().observe(getViewLifecycleOwner(), appointments -> {
            progressBar.setVisibility(View.GONE);
            if (appointments != null) {
                allAppointments = appointments;
                filterAppointments(tvEmpty);
            }
        });
    }

    private void filterAppointments(TextView tvEmpty) {
        List<Appointment> filtered = new ArrayList<>();
        for (Appointment app : allAppointments) {
            String status = app.getStatus() != null ? app.getStatus() : "Pending";
            boolean isUpcoming = "Pending".equals(status) || "Confirmed".equals(status);
            if (currentTab == 0 && isUpcoming) {
                filtered.add(app);
            } else if (currentTab == 1 && !isUpcoming) {
                filtered.add(app);
            }
        }
        adapter.setAppointments(filtered);
        tvEmpty.setVisibility(filtered.isEmpty() ? View.VISIBLE : View.GONE);
    }
}