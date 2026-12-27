package com.alaa.description.adapters;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.alaa.description.R;
import com.alaa.description.models.NotificationItem;
import java.util.ArrayList;
import java.util.List;

public class NotificationAdapter extends RecyclerView.Adapter<NotificationAdapter.NotificationViewHolder> {

    private List<NotificationItem> notifications = new ArrayList<>();

    public void setNotifications(List<NotificationItem> notifications) {
        this.notifications = notifications != null ? notifications : new ArrayList<>();
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public NotificationViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_notification, parent, false);
        return new NotificationViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull NotificationViewHolder holder, int position) {
        NotificationItem item = notifications.get(position);
        holder.tvNotifTitle.setText(item.getTitle());
        holder.tvNotifBody.setText(item.getBody());
        holder.tvNotifTime.setText(item.getTimestamp());
        holder.viewUnreadDot.setVisibility(item.isRead() ? View.GONE : View.VISIBLE);
    }

    @Override
    public int getItemCount() {
        return notifications.size();
    }

    static class NotificationViewHolder extends RecyclerView.ViewHolder {
        View viewUnreadDot;
        TextView tvNotifTitle, tvNotifBody, tvNotifTime;

        public NotificationViewHolder(@NonNull View itemView) {
            super(itemView);
            viewUnreadDot = itemView.findViewById(R.id.viewUnreadDot);
            tvNotifTitle = itemView.findViewById(R.id.tvNotifTitle);
            tvNotifBody = itemView.findViewById(R.id.tvNotifBody);
            tvNotifTime = itemView.findViewById(R.id.tvNotifTime);
        }
    }
}