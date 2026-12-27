package com.alaa.description;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import androidx.navigation.Navigation;
import androidx.recyclerview.widget.RecyclerView;
import com.alaa.description.adapters.DoctorAdapter;
import com.alaa.description.models.Appointment;
import com.alaa.description.models.Doctor;
import com.alaa.description.viewmodel.PatientViewModel;
import com.google.android.material.card.MaterialCardView;
import java.util.Arrays;
import java.util.List;

public class PatientHomeFragment extends Fragment {

    private PatientViewModel viewModel;
    private DoctorAdapter topDoctorsAdapter;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_patient_home, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        viewModel = new ViewModelProvider(requireActivity()).get(PatientViewModel.class);

        ImageButton btnNotifications = view.findViewById(R.id.btnNotifications);
        MaterialCardView cardUpcoming = view.findViewById(R.id.cardUpcomingAppointment);
        TextView tvUpcomingDoctor = view.findViewById(R.id.tvUpcomingDoctor);
        TextView tvUpcomingDateTime = view.findViewById(R.id.tvUpcomingDateTime);
        TextView tvSeeAllSpecialties = view.findViewById(R.id.tvSeeAllSpecialties);
        RecyclerView rvSpecialties = view.findViewById(R.id.rvSpecialties);
        RecyclerView rvTopDoctors = view.findViewById(R.id.rvTopDoctors);
        ProgressBar progressBar = view.findViewById(R.id.progressBarHome);

        // 1. قائمة التخصصات الأفقية
        List<String> specialties = Arrays.asList("طب الأسنان", "طب الأطفال", "الجلدية والتجميل", "القلب والأوعية", "العيون", "العظام");
        rvSpecialties.setAdapter(new SpecialtyChipAdapter(specialties, specialty -> {
            viewModel.setSelectedSpecialtyFilter(specialty);
            Navigation.findNavController(view).navigate(R.id.doctorsListFragment);
        }));

        // 2. قائمة الأطباء الأعلى تقييماً
        topDoctorsAdapter = new DoctorAdapter(doctor -> {
            viewModel.selectDoctor(doctor);
            Navigation.findNavController(view).navigate(R.id.doctorDetailsFragment);
        });
        rvTopDoctors.setAdapter(topDoctorsAdapter);

        progressBar.setVisibility(View.VISIBLE);
        viewModel.getDoctors().observe(getViewLifecycleOwner(), doctors -> {
            progressBar.setVisibility(View.GONE);
            if (doctors != null) {
                topDoctorsAdapter.setDoctors(doctors);
            }
        });

        // 3. بطاقة الموعد القادم
        viewModel.getAppointments().observe(getViewLifecycleOwner(), appointments -> {
            Appointment upcoming = null;
            if (appointments != null) {
                for (Appointment a : appointments) {
                    if ("Confirmed".equals(a.getStatus()) || "Pending".equals(a.getStatus())) {
                        upcoming = a;
                        break;
                    }
                }
            }
            if (upcoming != null) {
                cardUpcoming.setVisibility(View.VISIBLE);
                tvUpcomingDoctor.setText(upcoming.getDoctorName() + " - " + upcoming.getDoctorSpecialty());
                tvUpcomingDateTime.setText("📅 " + upcoming.getDate() + " • " + upcoming.getTime());
                Appointment finalUpcoming = upcoming;
                cardUpcoming.setOnClickListener(v -> {
                    viewModel.selectAppointment(finalUpcoming);
                    Navigation.findNavController(view).navigate(R.id.appointmentDetailsFragment);
                });
            } else {
                tvUpcomingDoctor.setText("لا يوجد مواعيد قادمة حالياً");
                tvUpcomingDateTime.setText("احجز موعدك الأول الآن");
            }
        });

        // 4. أزرار التنقل
        btnNotifications.setOnClickListener(v ->
                Navigation.findNavController(view).navigate(R.id.notificationsFragment));

        tvSeeAllSpecialties.setOnClickListener(v ->
                Navigation.findNavController(view).navigate(R.id.allSpecialtiesFragment));
    }

    // محول داخلي خفيف لعرض التخصصات في الشاشة الرئيسية
    private static class SpecialtyChipAdapter extends RecyclerView.Adapter<SpecialtyChipAdapter.VH> {
        private final List<String> items;
        private final OnItemClick listener;

        interface OnItemClick { void onClick(String specialty); }

        SpecialtyChipAdapter(List<String> items, OnItemClick listener) {
            this.items = items;
            this.listener = listener;
        }

        @NonNull
        @Override
        public VH onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
            TextView tv = new TextView(parent.getContext());
            RecyclerView.LayoutParams lp = new RecyclerView.LayoutParams(
                    ViewGroup.LayoutParams.WRAP_CONTENT, ViewGroup.LayoutParams.WRAP_CONTENT);
            lp.setMargins(8, 4, 8, 4);
            tv.setLayoutParams(lp);
            tv.setPadding(36, 20, 36, 20);
            tv.setTextSize(14f);
            tv.setTextColor(0xFF1E293B);
            tv.setBackgroundColor(0xFFFFFFFF);
            return new VH(tv);
        }

        @Override
        public void onBindViewHolder(@NonNull VH holder, int position) {
            String item = items.get(position);
            holder.tv.setText(item);
            holder.tv.setOnClickListener(v -> listener.onClick(item));
        }

        @Override
        public int getItemCount() { return items.size(); }

        static class VH extends RecyclerView.ViewHolder {
            TextView tv;
            VH(TextView itemView) { super(itemView); tv = itemView; }
        }
    }
}