package com.videogamedb.cli.models;

import java.time.LocalDateTime;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonProperty;

public class User {
    private String id;

    @JsonProperty("username_enc")
    private String usernameEnc;

    @JsonProperty("email_enc")
    private String emailEnc;

    @JsonProperty("email_masked")
    private String emailMasked;

    @JsonProperty("firstName_enc")
    private String firstNameEnc;

    @JsonProperty("lastName_enc")
    private String lastNameEnc;

    @JsonProperty("password_hash")
    private String passwordHash;

    @JsonProperty("password_salt")
    private String passwordSalt;

    @JsonProperty("creationDate")
    private LocalDateTime creationDate;

    private String role;
    private List<String> platforms;

    @JsonProperty("audit_token")
    private String auditToken;

    // Constructors
    public User() {
    }

    public User(String id, String usernameEnc, String emailEnc, String emailMasked,
            String firstNameEnc, String lastNameEnc, String passwordHash,
            String passwordSalt, LocalDateTime creationDate, String role,
            List<String> platforms, String auditToken) {
        this.id = id;
        this.usernameEnc = usernameEnc;
        this.emailEnc = emailEnc;
        this.emailMasked = emailMasked;
        this.firstNameEnc = firstNameEnc;
        this.lastNameEnc = lastNameEnc;
        this.passwordHash = passwordHash;
        this.passwordSalt = passwordSalt;
        this.creationDate = creationDate;
        this.role = role;
        this.platforms = platforms;
        this.auditToken = auditToken;
    }

    // Getters and setters
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getUsernameEnc() {
        return usernameEnc;
    }

    public void setUsernameEnc(String usernameEnc) {
        this.usernameEnc = usernameEnc;
    }

    public String getEmailEnc() {
        return emailEnc;
    }

    public void setEmailEnc(String emailEnc) {
        this.emailEnc = emailEnc;
    }

    public String getEmailMasked() {
        return emailMasked;
    }

    public void setEmailMasked(String emailMasked) {
        this.emailMasked = emailMasked;
    }

    public String getFirstNameEnc() {
        return firstNameEnc;
    }

    public void setFirstNameEnc(String firstNameEnc) {
        this.firstNameEnc = firstNameEnc;
    }

    public String getLastNameEnc() {
        return lastNameEnc;
    }

    public void setLastNameEnc(String lastNameEnc) {
        this.lastNameEnc = lastNameEnc;
    }

    public String getPasswordHash() {
        return passwordHash;
    }

    public void setPasswordHash(String passwordHash) {
        this.passwordHash = passwordHash;
    }

    public String getPasswordSalt() {
        return passwordSalt;
    }

    public void setPasswordSalt(String passwordSalt) {
        this.passwordSalt = passwordSalt;
    }

    public LocalDateTime getCreationDate() {
        return creationDate;
    }

    public void setCreationDate(LocalDateTime creationDate) {
        this.creationDate = creationDate;
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }

    public List<String> getPlatforms() {
        return platforms;
    }

    public void setPlatforms(List<String> platforms) {
        this.platforms = platforms;
    }

    public String getAuditToken() {
        return auditToken;
    }

    public void setAuditToken(String auditToken) {
        this.auditToken = auditToken;
    }

    @Override
    public String toString() {
        return "User [id=" + id + ", username=" + usernameEnc + ", email=" + emailMasked +
                ", role=" + role + ", created=" + creationDate + "]";
    }
}