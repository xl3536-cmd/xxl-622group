package com.videogamedb.cli.models;

import com.fasterxml.jackson.annotation.JsonProperty;

public class Contributor {
    private String id;

    @JsonProperty("contributor_name")
    private String contributorName;

    private String type;
    private String description;

    // Getters and setters
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getContributorName() {
        return contributorName;
    }

    public void setContributorName(String contributorName) {
        this.contributorName = contributorName;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    @Override
    public String toString() {
        return "Contributor [id=" + id + ", name=" + contributorName + ", type=" + type + "]";
    }
}