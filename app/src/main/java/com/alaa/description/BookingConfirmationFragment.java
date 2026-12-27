package com.alaa.description;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import androidx.navigation.Navigation;
import com.alaa.description.viewmodel.PatientViewModel;
import com.google.android.material.button.MaterialButton;

public class BookingConfirmationFragment extends Fragment {

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_booking_confirmation, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        PatientViewModel viewModel = new ViewModelProvider(requireActivity()).get(PatientViewModel.class);

        ImageButton btnBack = view.findViewById(R.id.btnBackConfirmBooking);
        TextView tvDoctorName = view.findViewById(R.id.tvConfirmDoctorName);
        TextView tvSpecialty = view.findViewById(R.id.tvConfirmSpecialty);
        TextView tvDate = view.findViewById(R.id.tvConfirmDate);
        TextView tvTime = view.findViewById(R.id.tvConfirmTime);
        TextView tvLocation = view.findViewById(R.id.tvConfirmLocation);
        TextView tvReason = view.findViewById(R.id.tvConfirmReason);
        TextView tvFee = view.findViewById(R.id.tvConfirmFee);
        ProgressBar progressBar = view.findViewById(R.id.progressBarConfirm);
        MaterialButton btnConfirm = view.findViewById(R.id.btnFinalConfirmBooking);

        btnBack.setOnClickListener(v -> Navigation.findNavController(view).navigateUp());

        tvDate.setText(viewModel.getDraftDate());
        tvTime.setText(viewModel.getDraftTime());
        String reason = viewModel.getDraftReason();
        tvReason.setText((reason != null && !reason.isEmpty()) ? reason : "لا يوجد ملاحظات إضافية");

        viewModel.getSelectedDoctor().observe(getViewLifecycleOwner(), doctor -> {
            if (doctor == null) return;
            tvDoctorName.setText(doctor.getName());
            tvSpecialty.setText(doctor.getSpecialty());
            tvLocation.setText(doctor.getClinicAddress());
            tvFee.setText(doctor.getConsultationFee() + " ₪");
        });

        btnConfirm.setOnClickListener(v -> {
            progressBar.setVisibility(View.VISIBLE);
            btnConfirm.setEnabled(false);

            viewModel.confirmBooking("patient_1", "أحمد محمود");

            Toast.makeText(requireContext(), "تم إرسال طلب الحجز بنجاح!", Toast.LENGTH_LONG).show();
            Navigation.findNavController(view).navigate(R.id.myAppointmentsFragment);
        });
    }
}