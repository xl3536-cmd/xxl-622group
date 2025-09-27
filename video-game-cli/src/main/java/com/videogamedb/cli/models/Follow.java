package com.videogamedb.cli.models;

import java.time.LocalDateTime;

import com.fasterxml.jackson.annotation.JsonProperty;

public class Follow {
    private String id;

    @JsonProperty("follower_id")
    private String followerId;

    @JsonProperty("followed_id")
    private String followedId;

    @JsonProperty("follow_date")
    private LocalDateTime followDate;

    // Getters and setters
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getFollowerId() {
        return followerId;
    }

    public void setFollowerId(String followerId) {
        this.followerId = followerId;
    }

    public String getFollowedId() {
        return followedId;
    }

    public void setFollowedId(String followedId) {
        this.followedId = followedId;
    }

    public LocalDateTime getFollowDate() {
        return followDate;
    }

    public void setFollowDate(LocalDateTime followDate) {
        this.followDate = followDate;
    }

    @Override
    public String toString() {
        return "Follow [id=" + id + ", follower=" + followerId + ", followed=" + followedId +
                ", date=" + followDate + "]";
    }
}