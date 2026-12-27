package com.alaa.description;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.ProgressBar;
import android.widget.Spinner;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import androidx.navigation.Navigation;
import androidx.recyclerview.widget.RecyclerView;
import com.alaa.description.adapters.DoctorAdapter;
import com.alaa.description.models.Doctor;
import com.alaa.description.viewmodel.PatientViewModel;
import com.google.android.material.textfield.TextInputEditText;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class DoctorsListFragment extends Fragment {

    private PatientViewModel viewModel;
    private DoctorAdapter adapter;
    private List<Doctor> allDoctors = new ArrayList<>();
    private String currentQuery = "";
    private String selectedSpecialty = "الكل";
    private int sortOption = 0;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_doctors_list, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        viewModel = new ViewModelProvider(requireActivity()).get(PatientViewModel.class);

        TextInputEditText etSearch = view.findViewById(R.id.etSearchDoctor);
        Spinner spinnerSpecialty = view.findViewById(R.id.spinnerSpecialty);
        Spinner spinnerSortBy = view.findViewById(R.id.spinnerSortBy);
        ProgressBar progressBar = view.findViewById(R.id.progressBarDoctors);
        TextView tvEmpty = view.findViewById(R.id.tvEmptyDoctors);
        RecyclerView rvDoctors = view.findViewById(R.id.rvDoctorsList);

        adapter = new DoctorAdapter(doctor -> {
            viewModel.selectDoctor(doctor);
            Navigation.findNavController(view).navigate(R.id.doctorDetailsFragment);
        });
        rvDoctors.setAdapter(adapter);

        List<String> specialties = Arrays.asList("الكل", "طب الأسنان", "طب الأطفال", "الجلدية والتجميل", "القلب والأوعية", "طب العيون", "العظام والمفاصل");
        spinnerSpecialty.setAdapter(new ArrayAdapter<>(requireContext(), android.R.layout.simple_spinner_dropdown_item, specialties));

        List<String> sortOptions = Arrays.asList("الأعلى تقييماً", "الأقل سعراً", "الأكثر خبرة");
        spinnerSortBy.setAdapter(new ArrayAdapter<>(requireContext(), android.R.layout.simple_spinner_dropdown_item, sortOptions));

        viewModel.getSelectedSpecialtyFilter().observe(getViewLifecycleOwner(), filter -> {
            if (filter != null && specialties.contains(filter)) {
                spinnerSpecialty.setSelection(specialties.indexOf(filter));
            }
        });

        etSearch.addTextChangedListener(new TextWatcher() {
            @Override public void beforeTextChanged(CharSequence s, int start, int count, int after) {}
            @Override public void onTextChanged(CharSequence s, int start, int before, int count) {
                currentQuery = s.toString().trim();
                applyFilters(tvEmpty);
            }
            @Override public void afterTextChanged(Editable s) {}
        });

        spinnerSpecialty.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override public void onItemSelected(AdapterView<?> parent, View v, int pos, long id) {
                selectedSpecialty = specialties.get(pos);
                applyFilters(tvEmpty);
            }
            @Override public void onNothingSelected(AdapterView<?> parent) {}
        });

        spinnerSortBy.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override public void onItemSelected(AdapterView<?> parent, View v, int pos, long id) {
                sortOption = pos;
                applyFilters(tvEmpty);
            }
            @Override public void onNothingSelected(AdapterView<?> parent) {}
        });

        progressBar.setVisibility(View.VISIBLE);
        viewModel.getDoctors().observe(getViewLifecycleOwner(), doctors -> {
            progressBar.setVisibility(View.GONE);
            if (doctors != null) {
                allDoctors = doctors;
                applyFilters(tvEmpty);
            }
        });
    }

    private void applyFilters(TextView tvEmpty) {
        List<Doctor> filtered = new ArrayList<>();
        for (Doctor d : allDoctors) {
            boolean matchesName = d.getName() != null && d.getName().contains(currentQuery);
            boolean matchesSpec = "الكل".equals(selectedSpecialty) || selectedSpecialty.equals(d.getSpecialty());
            if (matchesName && matchesSpec) {
                filtered.add(d);
            }
        }

        if (sortOption == 0) {
            Collections.sort(filtered, (a, b) -> Double.compare(b.getRating(), a.getRating()));
        } else if (sortOption == 1) {
            Collections.sort(filtered, (a, b) -> Double.compare(a.getConsultationFee(), b.getConsultationFee()));
        } else if (sortOption == 2) {
            Collections.sort(filtered, (a, b) -> Integer.compare(b.getExperienceYears(), a.getExperienceYears()));
        }

        adapter.setDoctors(filtered);
        tvEmpty.setVisibility(filtered.isEmpty() ? View.VISIBLE : View.GONE);
    }
}