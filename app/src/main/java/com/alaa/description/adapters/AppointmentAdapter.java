package com.alaa.description.adapters;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.alaa.description.R;
import com.alaa.description.models.Appointment;
import com.google.android.material.button.MaterialButton;
import java.util.ArrayList;
import java.util.List;

public class AppointmentAdapter extends RecyclerView.Adapter<AppointmentAdapter.AppointmentViewHolder> {

    private List<Appointment> appointments = new ArrayList<>();
    private final OnAppointmentActionListener listener;

    public interface OnAppointmentActionListener {
        void onDetailsClick(Appointment appointment);
        void onSecondaryActionClick(Appointment appointment);
    }

    public AppointmentAdapter(OnAppointmentActionListener listener) {
        this.listener = listener;
    }

    public void setAppointments(List<Appointment> appointments) {
        this.appointments = appointments != null ? appointments : new ArrayList<>();
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public AppointmentViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_appointment, parent, false);
        return new AppointmentViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull AppointmentViewHolder holder, int position) {
        Appointment app = appointments.get(position);
        Context ctx = holder.itemView.getContext();

        holder.tvDoctorName.setText(app.getDoctorName());
        holder.tvSpecialty.setText(app.getDoctorSpecialty());
        holder.tvDateTime.setText("📅 " + app.getDate() + "  •  ⏰ " + app.getTime());

        String status = app.getStatus() != null ? app.getStatus() : "Pending";
        switch (status) {
            case "Confirmed":
                holder.tvStatus.setText("مؤكد");
                holder.tvStatus.setBackgroundColor(ContextCompat.getColor(ctx, R.color.status_confirmed_bg));
                holder.tvStatus.setTextColor(ContextCompat.getColor(ctx, R.color.status_confirmed_text));
                holder.layoutActions.setVisibility(View.VISIBLE);
                holder.btnSecondary.setVisibility(View.VISIBLE);
                holder.btnSecondary.setText("إلغاء الموعد");
                holder.btnPrimary.setText("التفاصيل");
                break;

            case "Completed":
                holder.tvStatus.setText("مكتمل");
                holder.tvStatus.setBackgroundColor(ContextCompat.getColor(ctx, R.color.status_completed_bg));
                holder.tvStatus.setTextColor(ContextCompat.getColor(ctx, R.color.status_completed_text));
                holder.layoutActions.setVisibility(View.VISIBLE);
                holder.btnSecondary.setVisibility(app.isRated() ? View.GONE : View.VISIBLE);
                holder.btnSecondary.setText("تقييم الطبيب");
                holder.btnPrimary.setText("التفاصيل");
                break;

            case "Cancelled":
                holder.tvStatus.setText("ملغى");
                holder.tvStatus.setBackgroundColor(ContextCompat.getColor(ctx, R.color.status_cancelled_bg));
                holder.tvStatus.setTextColor(ContextCompat.getColor(ctx, R.color.status_cancelled_text));
                holder.layoutActions.setVisibility(View.VISIBLE);
                holder.btnSecondary.setVisibility(View.GONE);
                holder.btnPrimary.setText("التفاصيل");
                break;

            default: // Pending
                holder.tvStatus.setText("قيد الانتظار");
                holder.tvStatus.setBackgroundColor(ContextCompat.getColor(ctx, R.color.status_pending_bg));
                holder.tvStatus.setTextColor(ContextCompat.getColor(ctx, R.color.status_pending_text));
                holder.layoutActions.setVisibility(View.VISIBLE);
                holder.btnSecondary.setVisibility(View.VISIBLE);
                holder.btnSecondary.setText("إلغاء الطلب");
                holder.btnPrimary.setText("التفاصيل");
                break;
        }

        holder.btnPrimary.setOnClickListener(v -> {
            if (listener != null) listener.onDetailsClick(app);
        });
        holder.itemView.setOnClickListener(v -> {
            if (listener != null) listener.onDetailsClick(app);
        });
        holder.btnSecondary.setOnClickListener(v -> {
            if (listener != null) listener.onSecondaryActionClick(app);
        });
    }

    @Override
    public int getItemCount() {
        return appointments.size();
    }

    static class AppointmentViewHolder extends RecyclerView.ViewHolder {
        TextView tvDoctorName, tvSpecialty, tvStatus, tvDateTime;
        LinearLayout layoutActions;
        MaterialButton btnSecondary, btnPrimary;

        public AppointmentViewHolder(@NonNull View itemView) {
            super(itemView);
            tvDoctorName = itemView.findViewById(R.id.tvAppDoctorName);
            tvSpecialty = itemView.findViewById(R.id.tvAppSpecialty);
            tvStatus = itemView.findViewById(R.id.tvAppStatus);
            tvDateTime = itemView.findViewById(R.id.tvAppDateTime);
            layoutActions = itemView.findViewById(R.id.layoutAppActions);
            btnSecondary = itemView.findViewById(R.id.btnAppActionSecondary);
            btnPrimary = itemView.findViewById(R.id.btnAppActionPrimary);
        }
    }
}