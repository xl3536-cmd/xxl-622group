package com.videogamedb.cli.models;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonProperty;

public class Collection {
    private String id;

    @JsonProperty("user_id")
    private String userId;

    private String name;
    private String description;

    @JsonProperty("game_ids")
    private List<String> gameIds;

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

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public List<String> getGameIds() {
        return gameIds;
    }

    public void setGameIds(List<String> gameIds) {
        this.gameIds = gameIds;
    }

    @Override
    public String toString() {
        return "Collection [id=" + id + ", name=" + name + ", userId=" + userId +
                ", games=" + (gameIds != null ? gameIds.size() : 0) + "]";
    }
}