package com.alaa.description;

import android.app.DatePickerDialog;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AlertDialog;
import androidx.fragment.app.Fragment;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.textfield.TextInputEditText;
import java.util.Calendar;
import java.util.Locale;

public class PatientProfileFragment extends Fragment {

    private static final String PREFS_NAME = "PatientProfilePrefs";

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_patient_profile, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        TextView tvEmail = view.findViewById(R.id.tvPatientEmail);
        TextInputEditText etName = view.findViewById(R.id.etPatientName);
        TextInputEditText etPhone = view.findViewById(R.id.etPatientPhone);
        TextInputEditText etDob = view.findViewById(R.id.etPatientDob);
        TextInputEditText etBloodType = view.findViewById(R.id.etBloodType);
        TextInputEditText etAllergies = view.findViewById(R.id.etAllergies);
        MaterialButton btnSave = view.findViewById(R.id.btnSaveProfile);
        MaterialButton btnLogout = view.findViewById(R.id.btnLogout);

        SharedPreferences prefs = requireContext().getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE);
        tvEmail.setText(prefs.getString("email", "ahmed.mahmoud@example.com"));
        etName.setText(prefs.getString("name", "أحمد محمود"));
        etPhone.setText(prefs.getString("phone", "0599123456"));
        etDob.setText(prefs.getString("dob", "1998-05-14"));
        etBloodType.setText(prefs.getString("blood", "O+"));
        etAllergies.setText(prefs.getString("allergies", "لا يوجد"));

        etDob.setOnClickListener(v -> {
            Calendar cal = Calendar.getInstance();
            new DatePickerDialog(requireContext(), (picker, year, month, dayOfMonth) -> {
                String date = String.format(Locale.ENGLISH, "%04d-%02d-%02d", year, month + 1, dayOfMonth);
                etDob.setText(date);
            }, cal.get(Calendar.YEAR), cal.get(Calendar.MONTH), cal.get(Calendar.DAY_OF_MONTH)).show();
        });

        btnSave.setOnClickListener(v -> {
            prefs.edit()
                    .putString("name", etName.getText() != null ? etName.getText().toString().trim() : "")
                    .putString("phone", etPhone.getText() != null ? etPhone.getText().toString().trim() : "")
                    .putString("dob", etDob.getText() != null ? etDob.getText().toString().trim() : "")
                    .putString("blood", etBloodType.getText() != null ? etBloodType.getText().toString().trim() : "")
                    .putString("allergies", etAllergies.getText() != null ? etAllergies.getText().toString().trim() : "")
                    .apply();
            Toast.makeText(requireContext(), "تم حفظ بيانات الملف الشخصي بنجاح", Toast.LENGTH_SHORT).show();
        });

        btnLogout.setOnClickListener(v -> {
            new AlertDialog.Builder(requireContext())
                    .setTitle("تسجيل الخروج")
                    .setMessage("هل تريد تسجيل الخروج من التطبيق؟")
                    .setPositiveButton("نعم", (dialog, which) -> requireActivity().finish())
                    .setNegativeButton("إلغاء", null)
                    .show();
        });
    }
}