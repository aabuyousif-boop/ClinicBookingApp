
package com.alaa.description.doctor;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.alaa.description.R;
import com.google.android.material.button.MaterialButton;

import java.util.ArrayList;
import java.util.List;

public class DoctorRequestsAdapter extends RecyclerView.Adapter<DoctorRequestsAdapter.RequestViewHolder> {

    public interface RequestActionListener {
        void onAccept(String appointmentId);
        void onReject(String appointmentId);
    }

    private final List<Appointment> appointments;
    private final RequestActionListener listener;

    public DoctorRequestsAdapter(
            List<Appointment> appointments,
            RequestActionListener listener) {

        this.appointments = new ArrayList<>(appointments);
        this.listener = listener;
    }

    @NonNull
    @Override
    public RequestViewHolder onCreateViewHolder(
            @NonNull ViewGroup parent, int viewType) {

        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_doctor_request, parent, false);

        return new RequestViewHolder(view);
    }

    @Override
    public void onBindViewHolder(
            @NonNull RequestViewHolder holder, int position) {

        Appointment appointment = appointments.get(position);

        holder.tvPatientName.setText(appointment.patientName);
        holder.tvRequestStatus.setText(appointment.status);
        holder.tvAppointmentDate.setText("Date: " + appointment.date);
        holder.tvAppointmentTime.setText("Time: " + appointment.time);

        String reason = appointment.visitReason;

        if (reason == null || reason.trim().isEmpty()) {
            reason = "Not specified";
        }

        holder.tvVisitReason.setText("Reason: " + reason);

        boolean isPending =
                appointment.status != null &&
                        appointment.status.equalsIgnoreCase("pending");

        holder.btnAcceptRequest.setVisibility(
                isPending ? View.VISIBLE : View.GONE);

        holder.btnRejectRequest.setVisibility(
                isPending ? View.VISIBLE : View.GONE);

        holder.btnAcceptRequest.setOnClickListener(v -> {
            if (listener != null) {
                listener.onAccept(appointment.id);
            }
        });

        holder.btnRejectRequest.setOnClickListener(v -> {
            if (listener != null) {
                listener.onReject(appointment.id);
            }
        });
    }

    @Override
    public int getItemCount() {
        return appointments.size();
    }

    public void updateList(List<Appointment> newList) {
        appointments.clear();
        appointments.addAll(newList);
        notifyDataSetChanged();
    }

    static class RequestViewHolder extends RecyclerView.ViewHolder {

        TextView tvPatientName, tvRequestStatus;
        TextView tvAppointmentDate, tvAppointmentTime, tvVisitReason;
        MaterialButton btnAcceptRequest, btnRejectRequest;

        public RequestViewHolder(@NonNull View itemView) {
            super(itemView);

            tvPatientName = itemView.findViewById(R.id.tvPatientName);
            tvRequestStatus = itemView.findViewById(R.id.tvRequestStatus);
            tvAppointmentDate = itemView.findViewById(R.id.tvAppointmentDate);
            tvAppointmentTime = itemView.findViewById(R.id.tvAppointmentTime);
            tvVisitReason = itemView.findViewById(R.id.tvVisitReason);

            btnAcceptRequest = itemView.findViewById(R.id.btnAcceptRequest);
            btnRejectRequest = itemView.findViewById(R.id.btnRejectRequest);
        }
    }
}
