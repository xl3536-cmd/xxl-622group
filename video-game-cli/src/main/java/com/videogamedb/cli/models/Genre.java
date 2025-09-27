package com.videogamedb.cli.models;

import com.fasterxml.jackson.annotation.JsonProperty;

public class Genre {
    private String id;

    @JsonProperty("genre_name")
    private String genreName;

    private String description;

    // Getters and setters
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getGenreName() {
        return genreName;
    }

    public void setGenreName(String genreName) {
        this.genreName = genreName;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    @Override
    public String toString() {
        return "Genre [id=" + id + ", name=" + genreName + "]";
    }
}