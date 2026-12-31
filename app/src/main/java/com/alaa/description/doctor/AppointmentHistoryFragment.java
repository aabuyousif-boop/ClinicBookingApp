
package com.alaa.description.doctor;

import android.app.DatePickerDialog;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.alaa.description.R;
import com.google.android.material.textfield.TextInputEditText;

import java.util.Calendar;

public class AppointmentHistoryFragment extends Fragment {

    private TextView filterAll;
    private TextView filterCompleted;
    private TextView filterCancelled;
    private TextView historyCount;

    private TextInputEditText dateFilter;
    private RecyclerView historyRecyclerView;

    public AppointmentHistoryFragment() {
        // Required empty public constructor
    }

    @Nullable
    @Override
    public View onCreateView(
            @NonNull LayoutInflater inflater,
            @Nullable ViewGroup container,
            @Nullable Bundle savedInstanceState) {

        View view = inflater.inflate(
                R.layout.fragment_appointment_history,
                container,
                false
        );

        filterAll = view.findViewById(R.id.filterHistoryAll);
        filterCompleted = view.findViewById(R.id.filterHistoryCompleted);
        filterCancelled = view.findViewById(R.id.filterHistoryCancelled);

        historyCount = view.findViewById(R.id.tvHistoryCount);
        dateFilter = view.findViewById(R.id.etHistoryDate);

        historyRecyclerView =
                view.findViewById(R.id.rvAppointmentHistory);

        historyRecyclerView.setLayoutManager(
                new LinearLayoutManager(requireContext())
        );

        // Temporary count until Firestore connection
        historyCount.setText("0");

        // Filter buttons
        filterAll.setOnClickListener(v ->
                selectFilter("All")
        );

        filterCompleted.setOnClickListener(v ->
                selectFilter("Completed")
        );

        filterCancelled.setOnClickListener(v ->
                selectFilter("Cancelled")
        );

        // Date picker
        dateFilter.setOnClickListener(v ->
                showDatePicker()
        );

        return view;
    }

    private void selectFilter(String filter) {

        filterAll.setBackgroundResource(
                filter.equals("All")
                        ? R.drawable.bg_request_filter_selected
                        : R.drawable.bg_request_filter
        );

        filterCompleted.setBackgroundResource(
                filter.equals("Completed")
                        ? R.drawable.bg_request_filter_selected
                        : R.drawable.bg_request_filter
        );

        filterCancelled.setBackgroundResource(
                filter.equals("Cancelled")
                        ? R.drawable.bg_request_filter_selected
                        : R.drawable.bg_request_filter
        );

        filterAll.setTextColor(
                getResources().getColor(
                        filter.equals("All") ? android.R.color.white : R.color.history_filter_text
                )
        );

        filterCompleted.setTextColor(
                getResources().getColor(
                        filter.equals("Completed") ? android.R.color.white : R.color.history_filter_text
                )
        );

        filterCancelled.setTextColor(
                getResources().getColor(
                        filter.equals("Cancelled") ? android.R.color.white : R.color.history_filter_text
                )
        );

        // Actual filtering will be connected with Firestore later.
    }

    private void showDatePicker() {

        Calendar calendar = Calendar.getInstance();

        DatePickerDialog datePickerDialog =
                new DatePickerDialog(
                        requireContext(),
                        (picker, year, month, day) -> {

                            String selectedDate =
                                    day + "/" + (month + 1) + "/" + year;

                            dateFilter.setText(selectedDate);
                        },
                        calendar.get(Calendar.YEAR),
                        calendar.get(Calendar.MONTH),
                        calendar.get(Calendar.DAY_OF_MONTH)
                );

        datePickerDialog.show();
    }
}
