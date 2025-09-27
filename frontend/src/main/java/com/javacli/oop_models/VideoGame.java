package com.javacli.oop_models;

import java.sql.Date;
import java.util.ArrayList;
import java.util.Objects;

import com.javacli.usage_models.VG_Genre_Types;



/**
 * The `VideoGame` class represents a video game, including information about
 * its
 * identifier, title, ESRB rating, developers, publishers, genre, platform,
 * price,
 * and release date.
 */
public class VideoGame {
    private int id;
    private String title;
    private String esrbRating;
    private ArrayList<Developer> developers;
    private ArrayList<Publisher> publishers;
    private ArrayList<VG_Genre_Types> gameGenre;
    private Platform platform;
    private double price;
    private Date releaseDate;

    /**
     * Default constructor for a VideoGame object.
     */
    public VideoGame() {
    }

    /**
     * Constructs a new VideoGame object with the specified video game information.
     *
     * @param id          The unique identifier of the video game.
     * @param title       The title of the video game.
     * @param esrbRating  The ESRB rating of the video game.
     * @param developers  The list of developers who worked on the game.
     * @param publishers  The list of publishers of the game.
     * @param gameGenre   The list of genres associated with the game.
     * @param platform    The platform on which the game is available.
     * @param price       The price of the game.
     * @param releaseDate The release date of the game.
     */
    public VideoGame(int id, String title, String esrbRating, ArrayList<Developer> developers,
            ArrayList<Publisher> publishers, ArrayList<VG_Genre_Types> gameGenre, Platform platform, double price,
            Date releaseDate) {
        this.id = id;
        this.title = title;
        this.esrbRating = esrbRating;
        this.developers = developers;
        this.publishers = publishers;
        this.gameGenre = gameGenre;
        this.platform = platform;
        this.price = price;
        this.releaseDate = releaseDate;
    }

    /**
     * Get the unique identifier of the video game.
     *
     * @return The video game's unique identifier.
     */
    public int getId() {
        return this.id;
    }

    /**
     * Set the unique identifier of the video game.
     *
     * @param id The new unique identifier for the video game.
     */
    public void setId(int id) {
        this.id = id;
    }

    /**
     * Get the title of the video game.
     *
     * @return The video game's title.
     */
    public String getTitle() {
        return this.title;
    }

    /**
     * Set the title of the video game.
     *
     * @param title The new title for the video game.
     */
    public void setTitle(String title) {
        this.title = title;
    }

    /**
     * Get the ESRB rating of the video game.
     *
     * @return The ESRB rating of the video game.
     */
    public String getEsrbRating() {
        return this.esrbRating;
    }

    /**
     * Set the ESRB rating of the video game.
     *
     * @param esrbRating The new ESRB rating for the video game.
     */
    public void setEsrbRating(String esrbRating) {
        this.esrbRating = esrbRating;
    }

    /**
     * Get the list of developers who worked on the video game.
     *
     * @return The list of developers.
     */
    public ArrayList<Developer> getDevelopers() {
        return this.developers;
    }

    /**
     * Set the list of developers who worked on the video game.
     *
     * @param developers The new list of developers.
     */
    public void setDevelopers(ArrayList<Developer> developers) {
        this.developers = developers;
    }

    /**
     * Get the list of publishers of the video game.
     *
     * @return The list of publishers.
     */
    public ArrayList<Publisher> getPublishers() {
        return this.publishers;
    }

    /**
     * Set the list of publishers of the video game.
     *
     * @param publishers The new list of publishers.
     */
    public void setPublishers(ArrayList<Publisher> publishers) {
        this.publishers = publishers;
    }

    /**
     * Get the list of genres associated with the video game.
     *
     * @return The list of genres.
     */
    public ArrayList<VG_Genre_Types> getGameGenre() {
        return this.gameGenre;
    }

    /**
     * Set the list of genres associated with the video game.
     *
     * @param gameGenre The new list of genres.
     */
    public void setGameGenre(ArrayList<VG_Genre_Types> gameGenre) {
        this.gameGenre = gameGenre;
    }

    /**
     * Get the platform on which the video game is available.
     *
     * @return The platform.
     */
    public Platform getPlatform() {
        return this.platform;
    }

    /**
     * Set the platform on which the video game is available.
     *
     * @param platform The new platform.
     */
    public void setPlatform(Platform platform) {
        this.platform = platform;
    }

    /**
     * Get the price of the video game.
     *
     * @return The price of the video game.
     */
    public double getPrice() {
        return this.price;
    }

    /**
     * Get the release date of the video game.
     *
     * @return The release date of the video game.
     */
    public Date getReleaseDate() {
        return this.releaseDate;
    }

    /**
     * Compares this VideoGame object to another object for equality.
     *
     * @param o The object to compare with.
     * @return `true` if the objects are equal, `false` otherwise.
     */
    @Override
    public boolean equals(Object o) {
        if (o == this)
            return true;
        if (!(o instanceof VideoGame)) {
            return false;
        }
        VideoGame videoGame = (VideoGame) o;
        return id == videoGame.id && title == videoGame.title && Objects.equals(esrbRating, videoGame.esrbRating)
                && Objects.equals(developers, videoGame.developers) && Objects.equals(publishers, videoGame.publishers)
                && Objects.equals(gameGenre, videoGame.gameGenre) && Objects.equals(platform, videoGame.platform);
    }

    /**
     * Computes a hash code for the VideoGame object.
     *
     * @return A hash code value based on the video game's properties.
     */
    @Override
    public int hashCode() {
        return Objects.hash(id, title, esrbRating, developers, publishers, gameGenre, platform);
    }

    /**
     * Returns a string representation of the VideoGame object.
     *
     * @return A string containing the video game's properties.
     */
    @Override
    public String toString() {
        return "{" +
                " id='" + getId() + "'" +
                ", title='" + getTitle() + "'" +
                ", esrbRating='" + getEsrbRating() + "'" +
                ", developers='" + getDevelopers() + "'" +
                ", publishers='" + getPublishers() + "'" +
                ", gameGenre='" + getGameGenre() + "'" +
                ", platform='" + getPlatform() + "'" +
                "}";
    }
}
