package com.javacli.oop_models;

import com.javacli.model_interfaces.IContributor;

/**
 * The `Publisher` class represents a publisher contributing to a software
 * project.
 * It implements the `IContributor` interface and provides methods to access and
 * modify publisher information.
 */
public class Publisher implements IContributor {

    private int id;
    private String name;

    /**
     * Constructs a new Publisher object with the specified identifier and name.
     *
     * @param id   The unique identifier of the publisher.
     * @param name The name of the publisher.
     */
    public Publisher(int id, String name) {
        this.id = id;
        this.name = name;
    }

    /**
     * Get the unique identifier of the publisher.
     *
     * @return The publisher's unique identifier.
     */
    @Override
    public int getId() {
        return id;
    }

    /**
     * Set the unique identifier of the publisher.
     *
     * @param id The new unique identifier for the publisher.
     */
    @Override
    public void setId(int id) {
        this.id = id;
    }

    /**
     * Get the name of the publisher.
     *
     * @return The publisher's name.
     */
    @Override
    public String getName() {
        return name;
    }

    /**
     * Set the name of the publisher.
     *
     * @param name The new name for the publisher.
     */
    @Override
    public void setName(String name) {
        this.name = name;
    }
}
