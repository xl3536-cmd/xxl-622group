package com.javacli.oop_models;

import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.Objects;

/**
 * The `User` class represents a user in a system. It stores information about
 * the user,
 * including their username, password, email, account creation date, first name,
 * last name,
 * followers, account access history, video game collections, and gameplay
 * history.
 */
public class User {
    private String username;
    private String password;
    private String email;
    private Date createdAt;
    private String firstname;
    private String lastname;
    private ArrayList<User> followers;
    private ArrayList<Date> accountAccesses;
    private ArrayList<VGCollection> userVGCollections;
    private HashMap<VideoGame, ArrayList<Date>> gameAndTimes;

    /**
     * Default constructor for a User object.
     */
    public User() {
    }

    /**
     * Constructs a new User object with the specified user information.
     *
     * @param username          The username of the user.
     * @param password          The user's password.
     * @param email             The user's email address.
     * @param createdAt         The date when the user's account was created.
     * @param firstname         The user's first name.
     * @param lastname          The user's last name.
     * @param followers         The list of users following this user.
     * @param accountAccesses   The list of dates when the user accessed their
     *                          account.
     * @param userVGCollections The user's video game collections.
     * @param gameAndTimes      Mapping of video games to playtime history.
     */
    public User(String username, String password, String email, Date createdAt, String firstname,
            String lastname, ArrayList<User> followers, ArrayList<Date> accountAccesses,
            ArrayList<VGCollection> userVGCollections, HashMap<VideoGame, ArrayList<Date>> gameAndTimes) {
        this.username = username;
        this.password = password;
        this.email = email;
        this.createdAt = createdAt;
        this.firstname = firstname;
        this.lastname = lastname;
        this.followers = followers;
        this.accountAccesses = accountAccesses;
        this.userVGCollections = userVGCollections;
        this.gameAndTimes = gameAndTimes;
    }

    /**
     * Constructs a new User object without playtime history.
     *
     * @param username          The username of the user.
     * @param password          The user's password.
     * @param email             The user's email address.
     * @param createdAt         The date when the user's account was created.
     * @param firstname         The user's first name.
     * @param lastname          The user's last name.
     * @param followers         The list of users following this user.
     * @param accountAccesses   The list of dates when the user accessed their
     *                          account.
     * @param userVGCollections The user's video game collections.
     */
    public User(String username, String password, String email, Date createdAt, String firstname, String lastname,
            ArrayList<User> followers, ArrayList<Date> accountAccesses, ArrayList<VGCollection> userVGCollections) {
        this.username = username;
        this.password = password;
        this.email = email;
        this.createdAt = createdAt;
        this.firstname = firstname;
        this.lastname = lastname;
        this.followers = followers;
        this.accountAccesses = accountAccesses;
        this.userVGCollections = userVGCollections;
    }

    /**
     * Get the username of the user.
     *
     * @return The user's username.
     */
    public String getUsername() {
        return this.username;
    }

    /**
     * Set the username of the user.
     *
     * @param username The new username for the user.
     */
    public void setUsername(String username) {
        this.username = username;
    }

    /**
     * Get the password of the user.
     *
     * @return The user's password.
     */
    public String getPassword() {
        return this.password;
    }

    /**
     * Set the password of the user.
     *
     * @param password The new password for the user.
     */
    public void setPassword(String password) {
        this.password = password;
    }

    /**
     * Get the email address of the user.
     *
     * @return The user's email address.
     */
    public String getEmail() {
        return this.email;
    }

    /**
     * Set the email address of the user.
     *
     * @param email The new email address for the user.
     */
    public void setEmail(String email) {
        this.email = email;
    }

    /**
     * Get the date when the user's account was created.
     *
     * @return The account creation date.
     */
    public Date getCreatedAt() {
        return this.createdAt;
    }

    /**
     * Set the date when the user's account was created.
     *
     * @param createdAt The new account creation date.
     */
    public void setCreatedAt(Date createdAt) {
        this.createdAt = createdAt;
    }

    /**
     * Get the user's first name.
     *
     * @return The user's first name.
     */
    public String getFirstname() {
        return this.firstname;
    }

    /**
     * Set the user's first name.
     *
     * @param firstname The new first name for the user.
     */
    public void setFirstname(String firstname) {
        this.firstname = firstname;
    }

    /**
     * Get the user's last name.
     *
     * @return The user's last name.
     */
    public String getLastname() {
        return this.lastname;
    }

    /**
     * Set the user's last name.
     *
     * @param lastname The new last name for the user.
     */
    public void setLastname(String lastname) {
        this.lastname = lastname;
    }

    /**
     * Get the list of users following this user.
     *
     * @return The list of followers.
     */
    public ArrayList<User> getFollowers() {
        return this.followers;
    }

    /**
     * Set the list of users following this user.
     *
     * @param followers The new list of followers.
     */
    public void setFollowers(ArrayList<User> followers) {
        this.followers = followers;
    }

    /**
     * Get the list of dates when the user accessed their account.
     *
     * @return The list of account access dates.
     */
    public ArrayList<Date> getAccountAccesses() {
        return this.accountAccesses;
    }

    /**
     * Set the list of dates when the user accessed their account.
     *
     * @param accountAccesses The new list of account access dates.
     */
    public void setAccountAccesses(ArrayList<Date> accountAccesses) {
        this.accountAccesses = accountAccesses;
    }

    /**
     * Get the user's video game collections.
     *
     * @return The list of video game collections.
     */
    public ArrayList<VGCollection> getUserVGCollections() {
        return this.userVGCollections;
    }

    /**
     * Set the user's video game collections.
     *
     * @param userVGCollections The new list of video game collections for the user.
     */
    public void setUserVGCollections(ArrayList<VGCollection> userVGCollections) {
        this.userVGCollections = userVGCollections;
    }

    /**
     * Get the mapping of video games to playtime history.
     *
     * @return The map of video games to playtime history.
     */
    public HashMap<VideoGame, ArrayList<Date>> getGameAndTimes() {
        return this.gameAndTimes;
    }

    /**
     * Set the mapping of video games to playtime history.
     *
     * @param gameAndTimes The new map of video games to playtime history.
     */
    public void setGameAndTimes(HashMap<VideoGame, ArrayList<Date>> gameAndTimes) {
        this.gameAndTimes = gameAndTimes;
    }

    /**
     * Compares this User object to another object for equality.
     *
     * @param o The object to compare with.
     * @return `true` if the objects are equal, `false` otherwise.
     */
    @Override
    public boolean equals(Object o) {
        if (o == this)
            return true;
        if (!(o instanceof User)) {
            return false;
        }
        User user = (User) o;
        return Objects.equals(username, user.username)
                && Objects.equals(password, user.password) && Objects.equals(email, user.email)
                && Objects.equals(createdAt, user.createdAt)
                && Objects.equals(firstname, user.firstname) && Objects.equals(lastname, user.lastname)
                && Objects.equals(followers, user.followers) && Objects.equals(accountAccesses, user.accountAccesses)
                && Objects.equals(userVGCollections, user.userVGCollections);
    }

    /**
     * Computes a hash code for the User object.
     *
     * @return A hash code value based on the user's properties.
     */
    @Override
    public int hashCode() {
        return Objects.hash(username, password, email, createdAt, firstname, lastname, followers,
                accountAccesses, userVGCollections);
    }

    /**
     * Returns a string representation of the User object.
     *
     * @return A string containing the user's properties.
     */
    @Override
    public String toString() {
        return "{" +
                "username='" + getUsername() + "'" +
                ", password='" + getPassword() + "'" +
                ", email='" + getEmail() + "'" +
                ", accountCreationDate='" + getCreatedAt() + "'" +
                ", firstname='" + getFirstname() + "'" +
                ", lastname='" + getLastname() + "'" +
                ", followers='" + getFollowers() + "'" +
                ", accountAccesses='" + getAccountAccesses() + "'" +
                ", userVGCollections='" + getUserVGCollections() + "'" +
                "}";
    }
}
