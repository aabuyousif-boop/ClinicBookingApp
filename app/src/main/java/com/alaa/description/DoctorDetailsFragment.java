package com.alaa.description;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import androidx.navigation.Navigation;
import androidx.recyclerview.widget.RecyclerView;
import com.alaa.description.adapters.ReviewAdapter;
import com.alaa.description.viewmodel.PatientViewModel;
import com.google.android.material.button.MaterialButton;

public class DoctorDetailsFragment extends Fragment {

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_doctor_details, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        PatientViewModel viewModel = new ViewModelProvider(requireActivity()).get(PatientViewModel.class);

        ImageButton btnBack = view.findViewById(R.id.btnBackDoctorDetails);
        TextView tvName = view.findViewById(R.id.tvDetailDoctorName);
        TextView tvSpecialty = view.findViewById(R.id.tvDetailDoctorSpecialty);
        TextView tvAddress = view.findViewById(R.id.tvDetailClinicAddress);
        TextView tvRating = view.findViewById(R.id.tvDetailRating);
        TextView tvExperience = view.findViewById(R.id.tvDetailExperience);
        TextView tvFee = view.findViewById(R.id.tvDetailFee);
        TextView tvBio = view.findViewById(R.id.tvDetailBio);
        TextView tvHours = view.findViewById(R.id.tvDetailWorkingHours);
        RecyclerView rvReviews = view.findViewById(R.id.rvDoctorReviews);
        MaterialButton btnBookNow = view.findViewById(R.id.btnBookNow);

        btnBack.setOnClickListener(v -> Navigation.findNavController(view).navigateUp());

        ReviewAdapter reviewAdapter = new ReviewAdapter();
        rvReviews.setAdapter(reviewAdapter);

        viewModel.getSelectedDoctor().observe(getViewLifecycleOwner(), doctor -> {
            if (doctor == null) return;
            tvName.setText(doctor.getName());
            tvSpecialty.setText(doctor.getSpecialty());
            tvAddress.setText("📍 " + doctor.getClinicAddress());
            tvRating.setText("⭐ " + doctor.getRating());
            tvExperience.setText(doctor.getExperienceYears() + " سنوات");
            tvFee.setText(doctor.getConsultationFee() + " ₪");
            tvBio.setText(doctor.getBio());
            tvHours.setText(doctor.getWorkingHours());

            viewModel.getReviewsForDoctor(doctor.getId()).observe(getViewLifecycleOwner(), reviews -> {
                if (reviews != null) {
                    reviewAdapter.setReviews(reviews);
                }
            });
        });

        btnBookNow.setOnClickListener(v ->
                Navigation.findNavController(view).navigate(R.id.bookAppointmentFragment));
    }
}