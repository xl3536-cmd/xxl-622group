/**
 * The IContributor interface represents a contributor in a software project.
 * It defines methods to access and modify contributor information.
 */
package com.javacli.model_interfaces;

public interface IContributor {

    /**
     * Get the unique identifier of the contributor.
     *
     * @return The contributor's unique identifier.
     */
    int getId();

    /**
     * Set the unique identifier of the contributor.
     *
     * @param id The new unique identifier for the contributor.
     */
    void setId(int id);

    /**
     * Get the name of the contributor.
     *
     * @return The contributor's name.
     */
    String getName();

    /**
     * Set the name of the contributor.
     *
     * @param name The new name for the contributor.
     */
    void setName(String name);
}
