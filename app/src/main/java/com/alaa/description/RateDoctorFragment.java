package com.alaa.description;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.ProgressBar;
import android.widget.RatingBar;
import android.widget.TextView;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import androidx.navigation.Navigation;
import com.alaa.description.models.Appointment;
import com.alaa.description.models.Review;
import com.alaa.description.viewmodel.PatientViewModel;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.textfield.TextInputEditText;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

public class RateDoctorFragment extends Fragment {

    private Appointment currentAppointment;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_rate_doctor, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        PatientViewModel viewModel = new ViewModelProvider(requireActivity()).get(PatientViewModel.class);

        ImageButton btnBack = view.findViewById(R.id.btnBackRateDoctor);
        TextView tvDoctorName = view.findViewById(R.id.tvRateDoctorName);
        TextView tvSpecialty = view.findViewById(R.id.tvRateDoctorSpecialty);
        RatingBar ratingBar = view.findViewById(R.id.ratingBarDoctor);
        TextInputEditText etComment = view.findViewById(R.id.etReviewComment);
        ProgressBar progressBar = view.findViewById(R.id.progressBarRate);
        MaterialButton btnSubmit = view.findViewById(R.id.btnSubmitReview);

        btnBack.setOnClickListener(v -> Navigation.findNavController(view).navigateUp());

        viewModel.getSelectedAppointment().observe(getViewLifecycleOwner(), app -> {
            if (app == null) return;
            currentAppointment = app;
            tvDoctorName.setText(app.getDoctorName());
            tvSpecialty.setText(app.getDoctorSpecialty());
        });

        btnSubmit.setOnClickListener(v -> {
            if (currentAppointment == null) return;
            float rating = ratingBar.getRating();
            String comment = etComment.getText() != null ? etComment.getText().toString().trim() : "";

            if (comment.isEmpty()) {
                Toast.makeText(requireContext(), "الرجاء كتابة تعليق بسيط حول الزيارة", Toast.LENGTH_SHORT).show();
                return;
            }

            progressBar.setVisibility(View.VISIBLE);
            btnSubmit.setEnabled(false);

            String today = new SimpleDateFormat("yyyy-MM-dd", Locale.ENGLISH).format(new Date());
            Review review = new Review();
            review.setDoctorId(currentAppointment.getDoctorId());
            review.setPatientId(currentAppointment.getPatientId());
            review.setPatientName(currentAppointment.getPatientName() != null ? currentAppointment.getPatientName() : "مريض");
            review.setRating(rating);
            review.setComment(comment);
            review.setDate(today);

            viewModel.submitReview(review, currentAppointment.getId());

            Toast.makeText(requireContext(), "شكراً لك! تم إرسال تقييمك بنجاح", Toast.LENGTH_SHORT).show();
            Navigation.findNavController(view).navigateUp();
        });
    }
}