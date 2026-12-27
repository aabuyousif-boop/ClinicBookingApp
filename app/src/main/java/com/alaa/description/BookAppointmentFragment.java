package com.alaa.description;

import android.os.Bundle;
import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CalendarView;
import android.widget.ImageButton;
import android.widget.TextView;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import androidx.navigation.Navigation;
import androidx.recyclerview.widget.RecyclerView;
import com.alaa.description.models.Doctor;
import com.alaa.description.viewmodel.PatientViewModel;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.card.MaterialCardView;
import com.google.android.material.textfield.TextInputEditText;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Date;
import java.util.List;
import java.util.Locale;

public class BookAppointmentFragment extends Fragment {

    private String selectedDate;
    private String selectedTime = null;
    private int selectedPosition = -1;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_book_appointment, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        PatientViewModel viewModel = new ViewModelProvider(requireActivity()).get(PatientViewModel.class);

        ImageButton btnBack = view.findViewById(R.id.btnBackBookApp);
        TextView tvDoctorName = view.findViewById(R.id.tvBookDoctorName);
        TextView tvDoctorSpecialty = view.findViewById(R.id.tvBookDoctorSpecialty);
        CalendarView calendarView = view.findViewById(R.id.calendarViewBooking);
        RecyclerView rvTimeSlots = view.findViewById(R.id.rvTimeSlots);
        TextInputEditText etReason = view.findViewById(R.id.etVisitReason);
        MaterialButton btnProceed = view.findViewById(R.id.btnProceedToConfirm);

        btnBack.setOnClickListener(v -> Navigation.findNavController(view).navigateUp());

        selectedDate = new SimpleDateFormat("yyyy-MM-dd", Locale.ENGLISH).format(new Date());
        calendarView.setMinDate(System.currentTimeMillis() - 1000);
        calendarView.setOnDateChangeListener((v, year, month, dayOfMonth) ->
                selectedDate = String.format(Locale.ENGLISH, "%04d-%02d-%02d", year, month + 1, dayOfMonth));

        viewModel.getSelectedDoctor().observe(getViewLifecycleOwner(), doctor -> {
            if (doctor == null) return;
            tvDoctorName.setText(doctor.getName());
            tvDoctorSpecialty.setText(doctor.getSpecialty() + "  •  سعر الكشف: " + doctor.getConsultationFee() + " ₪");

            List<String> slots = (doctor.getAvailableSlots() != null && !doctor.getAvailableSlots().isEmpty())
                    ? doctor.getAvailableSlots()
                    : Arrays.asList("09:30 ص", "10:30 ص", "11:30 ص", "01:00 م", "02:30 م");

            rvTimeSlots.setAdapter(new RecyclerView.Adapter<RecyclerView.ViewHolder>() {
                @NonNull
                @Override
                public RecyclerView.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
                    MaterialCardView card = new MaterialCardView(parent.getContext());
                    RecyclerView.LayoutParams lp = new RecyclerView.LayoutParams(
                            ViewGroup.LayoutParams.MATCH_PARENT, 110);
                    lp.setMargins(8, 8, 8, 8);
                    card.setLayoutParams(lp);
                    card.setRadius(16f);

                    TextView tv = new TextView(parent.getContext());
                    tv.setGravity(Gravity.CENTER);
                    tv.setTextSize(13f);
                    card.addView(tv);
                    return new RecyclerView.ViewHolder(card) {};
                }

                @Override
                public void onBindViewHolder(@NonNull RecyclerView.ViewHolder holder, int position) {
                    String slot = slots.get(position);
                    MaterialCardView card = (MaterialCardView) holder.itemView;
                    TextView tv = (TextView) card.getChildAt(0);
                    tv.setText(slot);

                    boolean isSelected = position == selectedPosition;
                    card.setCardBackgroundColor(isSelected ? 0xFF2563EB : 0xFFFFFFFF);
                    tv.setTextColor(isSelected ? 0xFFFFFFFF : 0xFF0F172A);

                    card.setOnClickListener(v -> {
                        selectedPosition = holder.getAdapterPosition();
                        selectedTime = slot;
                        notifyDataSetChanged();
                    });
                }

                @Override
                public int getItemCount() { return slots.size(); }
            });
        });

        btnProceed.setOnClickListener(v -> {
            if (selectedTime == null) {
                Toast.makeText(requireContext(), "الرجاء اختيار وقت الموعد أولاً", Toast.LENGTH_SHORT).show();
                return;
            }
            String reason = etReason.getText() != null ? etReason.getText().toString().trim() : "";
            viewModel.setBookingDraft(selectedDate, selectedTime, reason);
            Navigation.findNavController(view).navigate(R.id.bookingConfirmationFragment);
        });
    }
}