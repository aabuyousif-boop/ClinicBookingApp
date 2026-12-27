package com.alaa.description;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.TextView;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import androidx.navigation.Navigation;
import androidx.recyclerview.widget.RecyclerView;
import com.alaa.description.adapters.NotificationAdapter;
import com.alaa.description.viewmodel.PatientViewModel;

public class NotificationsFragment extends Fragment {

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_notifications, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        PatientViewModel viewModel = new ViewModelProvider(requireActivity()).get(PatientViewModel.class);

        ImageButton btnBack = view.findViewById(R.id.btnBackNotifications);
        TextView tvMarkAllRead = view.findViewById(R.id.tvMarkAllRead);
        TextView tvEmpty = view.findViewById(R.id.tvEmptyNotifications);
        RecyclerView rvNotifications = view.findViewById(R.id.rvNotifications);

        btnBack.setOnClickListener(v -> Navigation.findNavController(view).navigateUp());

        NotificationAdapter adapter = new NotificationAdapter();
        rvNotifications.setAdapter(adapter);

        viewModel.getNotifications().observe(getViewLifecycleOwner(), list -> {
            if (list == null || list.isEmpty()) {
                tvEmpty.setVisibility(View.VISIBLE);
                adapter.setNotifications(null);
            } else {
                tvEmpty.setVisibility(View.GONE);
                adapter.setNotifications(list);
            }
        });

        tvMarkAllRead.setOnClickListener(v -> {
            viewModel.markAllNotificationsRead();
            Toast.makeText(requireContext(), "تم تحديد جميع الإشعارات كمقروءة", Toast.LENGTH_SHORT).show();
        });
    }
}