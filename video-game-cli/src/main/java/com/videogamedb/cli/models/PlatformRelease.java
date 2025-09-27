package com.videogamedb.cli.models;

import com.fasterxml.jackson.annotation.JsonProperty;

public class PlatformRelease {
    private String id;

    @JsonProperty("game_id")
    private String gameId;

    @JsonProperty("platform_id")
    private String platformId;

    @JsonProperty("release_date")
    private String releaseDate;

    @JsonProperty("release_price")
    private Double releasePrice;

    // Getters and setters
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getGameId() {
        return gameId;
    }

    public void setGameId(String gameId) {
        this.gameId = gameId;
    }

    public String getPlatformId() {
        return platformId;
    }

    public void setPlatformId(String platformId) {
        this.platformId = platformId;
    }

    public String getReleaseDate() {
        return releaseDate;
    }

    public void setReleaseDate(String releaseDate) {
        this.releaseDate = releaseDate;
    }

    public Double getReleasePrice() {
        return releasePrice;
    }

    public void setReleasePrice(Double releasePrice) {
        this.releasePrice = releasePrice;
    }

    @Override
    public String toString() {
        return "PlatformRelease [id=" + id + ", gameId=" + gameId + ", platformId=" + platformId +
                ", price=" + releasePrice + "]";
    }
}