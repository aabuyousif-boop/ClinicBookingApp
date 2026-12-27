package com.alaa.description;

import android.os.Bundle;
import android.view.Gravity;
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
import com.alaa.description.viewmodel.PatientViewModel;
import com.google.android.material.card.MaterialCardView;
import java.util.Arrays;
import java.util.List;

public class AllSpecialtiesFragment extends Fragment {

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_all_specialties, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        PatientViewModel viewModel = new ViewModelProvider(requireActivity()).get(PatientViewModel.class);

        ImageButton btnBack = view.findViewById(R.id.btnBackAllSpecialties);
        RecyclerView rvAll = view.findViewById(R.id.rvAllSpecialties);

        btnBack.setOnClickListener(v -> Navigation.findNavController(view).navigateUp());

        List<String> allSpecialties = Arrays.asList(
                "طب الأسنان", "طب الأطفال", "الجلدية والتجميل",
                "القلب والأوعية", "طب العيون", "العظام والمفاصل",
                "الأنف والأذن والحنجرة", "الباطنية العامة"
        );

        rvAll.setAdapter(new RecyclerView.Adapter<RecyclerView.ViewHolder>() {
            @NonNull
            @Override
            public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
                MaterialCardView card = new MaterialCardView(parent.getContext());
                RecyclerView.LayoutParams lp = new RecyclerView.LayoutParams(
                        ViewGroup.LayoutParams.MATCH_PARENT, 220);
                lp.setMargins(12, 12, 12, 12);
                card.setLayoutParams(lp);
                card.setRadius(24f);
                card.setCardElevation(3f);

                TextView tv = new TextView(parent.getContext());
                tv.setGravity(Gravity.CENTER);
                tv.setTextSize(16f);
                tv.setTextColor(0xFF0F172A);
                tv.setPadding(16, 16, 16, 16);
                card.addView(tv);

                return new RecyclerView.ViewHolder(card) {};
            }

            @Override
            public void onBindViewHolder(@NonNull RecyclerView.ViewHolder holder, int position) {
                String specialty = allSpecialties.get(position);
                MaterialCardView card = (MaterialCardView) holder.itemView;
                TextView tv = (TextView) card.getChildAt(0);
                tv.setText("🩺\n" + specialty);
                card.setOnClickListener(v -> {
                    viewModel.setSelectedSpecialtyFilter(specialty);
                    Navigation.findNavController(view).navigate(R.id.doctorsListFragment);
                });
            }

            @Override
            public int getItemCount() { return allSpecialties.size(); }
        });
    }
}