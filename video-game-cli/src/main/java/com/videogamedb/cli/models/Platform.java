package com.videogamedb.cli.models;

import com.fasterxml.jackson.annotation.JsonProperty;

public class Platform {
    private String id;

    @JsonProperty("platform_name")
    private String platformName;

    private String manufacturer;
    private String generation;

    @JsonProperty("release_date")
    private String releaseDate;

    // Getters and setters
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getPlatformName() {
        return platformName;
    }

    public void setPlatformName(String platformName) {
        this.platformName = platformName;
    }

    public String getManufacturer() {
        return manufacturer;
    }

    public void setManufacturer(String manufacturer) {
        this.manufacturer = manufacturer;
    }

    public String getGeneration() {
        return generation;
    }

    public void setGeneration(String generation) {
        this.generation = generation;
    }

    public String getReleaseDate() {
        return releaseDate;
    }

    public void setReleaseDate(String releaseDate) {
        this.releaseDate = releaseDate;
    }

    @Override
    public String toString() {
        return "Platform [id=" + id + ", name=" + platformName + ", manufacturer=" +
                manufacturer + ", generation=" + generation + "]";
    }
}