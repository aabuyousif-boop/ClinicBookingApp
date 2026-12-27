package com.alaa.description;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AlertDialog;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import androidx.navigation.Navigation;
import com.alaa.description.models.Doctor;
import com.alaa.description.viewmodel.PatientViewModel;
import com.google.android.material.button.MaterialButton;

public class AppointmentDetailsFragment extends Fragment {

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_appointment_details, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        PatientViewModel viewModel = new ViewModelProvider(requireActivity()).get(PatientViewModel.class);

        ImageButton btnBack = view.findViewById(R.id.btnBackAppDetails);
        TextView tvAppId = view.findViewById(R.id.tvDetailAppId);
        TextView tvStatus = view.findViewById(R.id.tvDetailAppStatus);
        TextView tvDoctorName = view.findViewById(R.id.tvDetailAppDoctorName);
        TextView tvSpecialty = view.findViewById(R.id.tvDetailAppSpecialty);
        TextView tvDateTime = view.findViewById(R.id.tvDetailAppDateTime);
        TextView tvClinic = view.findViewById(R.id.tvDetailAppClinic);
        TextView tvReason = view.findViewById(R.id.tvDetailAppReason);
        TextView tvDoctorNotes = view.findViewById(R.id.tvDetailDoctorNotes);
        LinearLayout layoutBottom = view.findViewById(R.id.layoutBottomAppDetails);
        MaterialButton btnCancel = view.findViewById(R.id.btnCancelAppointment);
        MaterialButton btnAction = view.findViewById(R.id.btnRescheduleOrRate);

        btnBack.setOnClickListener(v -> Navigation.findNavController(view).navigateUp());

        viewModel.getSelectedAppointment().observe(getViewLifecycleOwner(), app -> {
            if (app == null) return;

            tvAppId.setText("رقم الحجز: #" + app.getId());
            tvDoctorName.setText(app.getDoctorName());
            tvSpecialty.setText(app.getDoctorSpecialty());
            tvDateTime.setText("📅 " + app.getDate() + "  •  ⏰ " + app.getTime());
            tvClinic.setText("📍 " + (app.getClinicAddress() != null ? app.getClinicAddress() : "العيادة الرئيسية"));
            tvReason.setText((app.getVisitReason() != null && !app.getVisitReason().isEmpty()) ? app.getVisitReason() : "فحص عام");

            String notes = app.getDoctorNotes();
            tvDoctorNotes.setText((notes != null && !notes.isEmpty()) ? notes : "لا توجد ملاحظات مسجلة من الطبيب بعد.");

            String status = app.getStatus() != null ? app.getStatus() : "Pending";
            switch (status) {
                case "Confirmed":
                    tvStatus.setText("مؤكد");
                    tvStatus.setBackgroundColor(ContextCompat.getColor(requireContext(), R.color.status_confirmed_bg));
                    tvStatus.setTextColor(ContextCompat.getColor(requireContext(), R.color.status_confirmed_text));
                    layoutBottom.setVisibility(View.VISIBLE);
                    btnCancel.setVisibility(View.VISIBLE);
                    btnAction.setVisibility(View.VISIBLE);
                    btnAction.setText("إعادة جدولة");
                    break;

                case "Completed":
                    tvStatus.setText("مكتمل");
                    tvStatus.setBackgroundColor(ContextCompat.getColor(requireContext(), R.color.status_completed_bg));
                    tvStatus.setTextColor(ContextCompat.getColor(requireContext(), R.color.status_completed_text));
                    btnCancel.setVisibility(View.GONE);
                    if (!app.isRated()) {
                        layoutBottom.setVisibility(View.VISIBLE);
                        btnAction.setVisibility(View.VISIBLE);
                        btnAction.setText("تقييم الطبيب");
                    } else {
                        layoutBottom.setVisibility(View.GONE);
                    }
                    break;

                case "Cancelled":
                    tvStatus.setText("ملغى");
                    tvStatus.setBackgroundColor(ContextCompat.getColor(requireContext(), R.color.status_cancelled_bg));
                    tvStatus.setTextColor(ContextCompat.getColor(requireContext(), R.color.status_cancelled_text));
                    layoutBottom.setVisibility(View.GONE);
                    break;

                default: // Pending
                    tvStatus.setText("قيد الانتظار");
                    tvStatus.setBackgroundColor(ContextCompat.getColor(requireContext(), R.color.status_pending_bg));
                    tvStatus.setTextColor(ContextCompat.getColor(requireContext(), R.color.status_pending_text));
                    layoutBottom.setVisibility(View.VISIBLE);
                    btnCancel.setVisibility(View.VISIBLE);
                    btnAction.setVisibility(View.VISIBLE);
                    btnAction.setText("إعادة جدولة");
                    break;
            }

            btnCancel.setOnClickListener(v -> {
                new AlertDialog.Builder(requireContext())
                        .setTitle("إلغاء الموعد")
                        .setMessage("هل أنت متأكد من إلغاء هذا الموعد؟")
                        .setPositiveButton("نعم", (dialog, which) -> {
                            viewModel.cancelAppointment(app.getId());
                            Toast.makeText(requireContext(), "تم إلغاء الموعد", Toast.LENGTH_SHORT).show();
                            Navigation.findNavController(view).navigateUp();
                        })
                        .setNegativeButton("لا", null)
                        .show();
            });

            btnAction.setOnClickListener(v -> {
                if ("Completed".equals(status)) {
                    Navigation.findNavController(view).navigate(R.id.rateDoctorFragment);
                } else {
                    Doctor d = new Doctor();
                    d.setId(app.getDoctorId());
                    d.setName(app.getDoctorName());
                    d.setSpecialty(app.getDoctorSpecialty());
                    d.setClinicAddress(app.getClinicAddress());
                    d.setConsultationFee(app.getConsultationFee());
                    viewModel.selectDoctor(d);
                    Navigation.findNavController(view).navigate(R.id.bookAppointmentFragment);
                }
            });
        });
    }
}