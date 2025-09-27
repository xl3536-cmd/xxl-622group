package com.javacli.oop_models;

import java.util.Objects;

public class TopGameInfo {
    private String name;
    private String rating;
    private int timePlayed;
    private String releaseDate;

    public TopGameInfo() {
    }

    public TopGameInfo(String name, String rating, int timePlayed, String releaseDate) {
        this.name = name;
        this.rating = rating;
        this.timePlayed = timePlayed;
        this.releaseDate = releaseDate;
    }

    public String getName() {
        return this.name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getRating() {
        return this.rating;
    }

    public void setRating(String rating) {
        this.rating = rating;
    }

    public int getTimePlayed() {
        return this.timePlayed;
    }

    public void setTimePlayed(int timePlayed) {
        this.timePlayed = timePlayed;
    }

    public String getReleaseDate() {
        return this.releaseDate;
    }

    public void setReleaseDate(String releaseDate) {
        this.releaseDate = releaseDate;
    }

    @Override
    public boolean equals(Object o) {
        if (o == this)
            return true;
        if (!(o instanceof TopGameInfo)) {
            return false;
        }
        TopGameInfo topGameInfo = (TopGameInfo) o;
        return Objects.equals(name, topGameInfo.name) && Objects.equals(rating, topGameInfo.rating)
                && timePlayed == topGameInfo.timePlayed && Objects.equals(releaseDate, topGameInfo.releaseDate);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, rating, timePlayed, releaseDate);
    }

    @Override
    public String toString() {
        return "{" +
                " name='" + getName() + "'" +
                ", rating='" + getRating() + "'" +
                ", timePlayed='" + getTimePlayed() + "'" +
                ", releaseDate='" + getReleaseDate() + "'" +
                "}";
    }

}