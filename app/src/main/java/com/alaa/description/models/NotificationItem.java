package com.alaa.description.models;

import java.io.Serializable;

public class NotificationItem implements Serializable {
    private String id;
    private String userId;
    private String title;
    private String body;
    private String timestamp;
    private boolean isRead;

    public NotificationItem() {
    }

    public NotificationItem(String id, String userId, String title, String body,
                            String timestamp, boolean isRead) {
        this.id = id;
        this.userId = userId;
        this.title = title;
        this.body = body;
        this.timestamp = timestamp;
        this.isRead = isRead;
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getUserId() { return userId; }
    public void setUserId(String userId) { this.userId = userId; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getBody() { return body; }
    public void setBody(String body) { this.body = body; }

    public String getTimestamp() { return timestamp; }
    public void setTimestamp(String timestamp) { this.timestamp = timestamp; }

    public boolean isRead() { return isRead; }
    public void setRead(boolean read) { isRead = read; }
}