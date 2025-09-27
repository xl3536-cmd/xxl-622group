package com.javacli.oop_models;

import com.javacli.model_interfaces.IContributor;
import java.util.Objects;

/**
 * The `Developer` class represents a developer contributing to a software
 * project.
 * It implements the `IContributor` interface and provides methods to access and
 * modify developer information.
 */
public class Developer implements IContributor {

    private int id;
    private String name;

    /**
     * Constructs a new Developer object with the specified identifier and name.
     *
     * @param id   The unique identifier of the developer.
     * @param name The name of the developer.
     */
    public Developer(int id, String name) {
        this.id = id;
        this.name = name;
    }

    /**
     * Default constructor for a Developer object.
     */
    public Developer() {
    }

    /**
     * Set the unique identifier of the developer.
     *
     * @param id The new unique identifier for the developer.
     * @return The updated Developer object.
     */
    public Developer id(int id) {
        setId(id);
        return this;
    }

    /**
     * Set the name of the developer.
     *
     * @param name The new name for the developer.
     * @return The updated Developer object.
     */
    public Developer name(String name) {
        setName(name);
        return this;
    }

    /**
     * Get the unique identifier of the developer.
     *
     * @return The developer's unique identifier.
     */
    @Override
    public int getId() {
        return id;
    }

    /**
     * Set the unique identifier of the developer.
     *
     * @param id The new unique identifier for the developer.
     */
    @Override
    public void setId(int id) {
        this.id = id;
    }

    /**
     * Get the name of the developer.
     *
     * @return The developer's name.
     */
    @Override
    public String getName() {
        return name;
    }

    /**
     * Set the name of the developer.
     *
     * @param name The new name for the developer.
     */
    @Override
    public void setName(String name) {
        this.name = name;
    }

    /**
     * Compares this Developer object to another object for equality.
     *
     * @param o The object to compare with.
     * @return `true` if the objects are equal, `false` otherwise.
     */
    @Override
    public boolean equals(Object o) {
        if (o == this)
            return true;
        if (!(o instanceof Developer)) {
            return false;
        }
        Developer developer = (Developer) o;
        return id == developer.id && Objects.equals(name, developer.name);
    }

    /**
     * Computes a hash code for the Developer object.
     *
     * @return A hash code value based on the developer's identifier and name.
     */
    @Override
    public int hashCode() {
        return Objects.hash(id, name);
    }

    /**
     * Returns a string representation of the Developer object.
     *
     * @return A string containing the developer's identifier and name.
     */
    @Override
    public String toString() {
        return "{" +
                " id='" + getId() + "'" +
                ", name='" + getName() + "'" +
                "}";
    }
}
