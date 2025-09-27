package com.javacli;

import java.util.*;

import com.jcraft.jsch.JSch;
import com.jcraft.jsch.JSchException;
import com.jcraft.jsch.Session;

import java.io.*;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Connection;

/**
 * The `ConnectionManager` class is responsible for creating, holding, and
 * closing the connection to the database.
 */
public class ConnectionManager {

    private static Session ssh;
    private static Connection database;

    /**
     * Initializes a connection to the database using SSH tunneling.
     *
     * @return true on success, false on failure
     */
    public static boolean initConnection() {
        File file = new File("login.txt");

        String username;
        String pass;

        try {
            Scanner sc = new Scanner(file);
            username = sc.nextLine();
            pass = sc.nextLine();

            sc.close();
        } catch (FileNotFoundException e) {
            e.printStackTrace();
            return false;
        }

        // Create a direct SSH connection in order to access the database.
        try {
            JSch jsch = new JSch();

            ssh = jsch.getSession(username, "starbug.cs.rit.edu", 22);
            ssh.setPassword(pass);
            Properties configuration = new Properties();
            configuration.put("StrictHostKeyChecking", "no");
            ssh.setConfig(configuration);
            ssh.setConfig("PreferredAuthentications", "publickey,keyboard-interactive,password");
            ssh.connect();

            // Connect to the database through SSH tunneling.
            int assignedPort;
            assignedPort = ssh.setPortForwardingL(5432, "127.0.0.1", 5432);

            String url = "jdbc:postgresql://127.0.0.1:" + assignedPort + "/p320_30";
            Properties properties = new Properties();
            properties.put("user", username);
            properties.put("password", pass);
            Class.forName("org.postgresql.Driver");
            database = DriverManager.getConnection(url, properties);
            return true;
        } catch (JSchException e) {
            e.printStackTrace();
        } catch (ClassNotFoundException e) {
            e.printStackTrace();
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    /**
     * Retrieves the connection object for the database.
     *
     * @return the database connection
     */
    public static Connection getConnection() {
        return database;
    }

    /**
     * Safely closes the database and SSH connections.
     */
    public static void close() {
        try {
            System.out.println("Attempting to close connection...");

            database.close();
            ssh.disconnect();
            System.out.println("""
                    ######################################
                        Close connection success...
                    ######################################
                    """);
        } catch (SQLException e) {
            System.out.println(String.format("""
                    ######################################
                        Close connection failed...
                        Error: \n %s
                    ######################################
                    """, e.getMessage()));
        }
    }
}
