package com.videogamedb.cli.models;

import java.time.LocalDateTime;

import com.fasterxml.jackson.annotation.JsonProperty;

public class AccessTime {
    private String id;

    @JsonProperty("user_id")
    private String userId;

    private LocalDateTime time;
    private String action;

    // Getters and setters
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getUserId() {
        return userId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }

    public LocalDateTime getTime() {
        return time;
    }

    public void setTime(LocalDateTime time) {
        this.time = time;
    }

    public String getAction() {
        return action;
    }

    public void setAction(String action) {
        this.action = action;
    }

    @Override
    public String toString() {
        return "AccessTime [id=" + id + ", userId=" + userId + ", time=" + time +
                ", action=" + action + "]";
    }
}