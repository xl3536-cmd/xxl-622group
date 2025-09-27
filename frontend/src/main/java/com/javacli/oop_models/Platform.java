package com.javacli.oop_models;

import java.util.ArrayList;
import java.util.Objects;

/**
 * The `Platform` class represents a platform for users. It contains information
 * about the platform's name
 * and the users associated with it.
 */
public class Platform {
    private ArrayList<String> pName;
    private ArrayList<User> pUsers;

    /**
     * Constructs a new Platform object with the specified platform name and a list
     * of users.
     *
     * @param pName  The name of the platform.
     * @param pUsers A list of users associated with the platform.
     */
    public Platform(String pName, ArrayList<User> pUsers) {
        this.pName = new ArrayList<String>();
        this.pName.add(pName);
        this.pUsers = pUsers;
    }

    /**
     * Default constructor for a Platform object.
     */
    public Platform() {
    }

    /**
     * Get the platform name.
     *
     * @return The platform name as a list of strings.
     */
    public ArrayList<String> getPName() {
        return this.pName;
    }

    /**
     * Set the platform name.
     *
     * @param pName The new name for the platform.
     */
    public void setPName(ArrayList<String> pName) {
        this.pName = pName;
    }

    /**
     * Get the list of users associated with the platform.
     *
     * @return A list of users.
     */
    public ArrayList<User> getPUsers() {
        return this.pUsers;
    }

    /**
     * Set the list of users associated with the platform.
     *
     * @param pUsers The new list of users for the platform.
     */
    public void setPUsers(ArrayList<User> pUsers) {
        this.pUsers = pUsers;
    }

    /**
     * Fluent method to set the list of users associated with the platform.
     *
     * @param pUsers The new list of users for the platform.
     * @return The updated Platform object.
     */
    public Platform pUsers(ArrayList<User> pUsers) {
        setPUsers(pUsers);
        return this;
    }

    /**
     * Compares this Platform object to another object for equality.
     *
     * @param o The object to compare with.
     * @return `true` if the objects are equal, `false` otherwise.
     */
    @Override
    public boolean equals(Object o) {
        if (o == this)
            return true;
        if (!(o instanceof Platform)) {
            return false;
        }
        Platform platform = (Platform) o;
        return Objects.equals(pName, platform.pName) && Objects.equals(pUsers, platform.pUsers);
    }

    /**
     * Computes a hash code for the Platform object.
     *
     * @return A hash code value based on the platform's name and the list of users.
     */
    @Override
    public int hashCode() {
        return Objects.hash(pName, pUsers);
    }

    /**
     * Returns a string representation of the Platform object.
     *
     * @return A string containing the platform's name and the list of users.
     */
    @Override
    public String toString() {
        return "{" +
                " pName='" + getPName() + "'" +
                ", pUsers='" + getPUsers() + "'" +
                "}";
    }

    /**
     * Adds a platform name to the list of platform names.
     *
     * @param platformName The name of the platform to add.
     */
    public void addPlatform(String platformName) {
        this.pName.add(platformName);
    }
}
