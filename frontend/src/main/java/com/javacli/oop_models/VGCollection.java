package com.javacli.oop_models;

import java.util.ArrayList;
import java.util.Objects;

/**
 * The `VGCollection` class represents a collection of video games. It stores
 * information
 * about the collection, including its identifier, description, name, and the
 * list of video games
 * in the collection.
 */
public class VGCollection {

    private int collectionId;
    private String description;
    private String name;
    private ArrayList<VideoGame> collectionGames;

    /**
     * Default constructor for a VGCollection object.
     */
    public VGCollection() {
    }

    /**
     * Constructs a new VGCollection object with the specified collection
     * information.
     *
     * @param collectionId    The unique identifier of the collection.
     * @param description     The description of the collection.
     * @param name            The name of the collection.
     * @param collectionGames The list of video games in the collection.
     */
    public VGCollection(int collectionId, String description, String name, ArrayList<VideoGame> collectionGames) {
        this.collectionId = collectionId;
        this.description = description;
        this.name = name;
        this.collectionGames = collectionGames;
    }

    /**
     * Get the unique identifier of the collection.
     *
     * @return The collection's unique identifier.
     */
    public int getCollectionId() {
        return this.collectionId;
    }

    /**
     * Set the unique identifier of the collection.
     *
     * @param collectionId The new unique identifier for the collection.
     */
    public void setCollectionId(int collectionId) {
        this.collectionId = collectionId;
    }

    /**
     * Get the description of the collection.
     *
     * @return The description of the collection.
     */
    public String getDescription() {
        return this.description;
    }

    /**
     * Set the description of the collection.
     *
     * @param description The new description for the collection.
     */
    public void setDescription(String description) {
        this.description = description;
    }

    /**
     * Get the name of the collection.
     *
     * @return The name of the collection.
     */
    public String getName() {
        return this.name;
    }

    /**
     * Set the name of the collection.
     *
     * @param name The new name for the collection.
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * Get the list of video games in the collection.
     *
     * @return The list of video games in the collection.
     */
    public ArrayList<VideoGame> getCollectionGames() {
        return this.collectionGames;
    }

    /**
     * Set the list of video games in the collection.
     *
     * @param collectionGames The new list of video games in the collection.
     */
    public void setCollectionGames(ArrayList<VideoGame> collectionGames) {
        this.collectionGames = collectionGames;
    }

    /**
     * Compares this VGCollection object to another object for equality.
     *
     * @param o The object to compare with.
     * @return `true` if the objects are equal, `false` otherwise.
     */
    @Override
    public boolean equals(Object o) {
        if (o == this)
            return true;
        if (!(o instanceof VGCollection)) {
            return false;
        }
        VGCollection vGCollection = (VGCollection) o;
        return collectionId == vGCollection.collectionId && Objects.equals(description, vGCollection.description)
                && Objects.equals(name, vGCollection.name)
                && Objects.equals(collectionGames, vGCollection.collectionGames);
    }

    /**
     * Computes a hash code for the VGCollection object.
     *
     * @return A hash code value based on the collection's properties.
     */
    @Override
    public int hashCode() {
        return Objects.hash(collectionId, description, name, collectionGames);
    }

    /**
     * Returns a string representation of the VGCollection object.
     *
     * @return A string containing the collection's properties.
     */
    @Override
    public String toString() {
        return "{" +
                " collectionId='" + getCollectionId() + "'" +
                ", description='" + getDescription() + "'" +
                ", name='" + getName() + "'" +
                ", collectionGames='" + getCollectionGames() + "'" +
                "}";
    }
}
