/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package org.example.atelier.model;

import java.sql.Timestamp;

public class User {
     private int id;
    private String login;
    private String password;
    private String role;
    private String lastName;
    private String firstName;
    private String middleName;
    private boolean blocked;
    private boolean mustChangePassword;
    private Timestamp lastActiveDate;
    private int failedAttempts;

    
    public User() {}

    public User(int id, String login, String password, String role,
                String lastName, String firstName, String middleName,
                boolean blocked, boolean mustChangePassword,
                Timestamp lastActiveDate, int failedAttempts) {
        this.id = id;
        this.login = login;
        this.password = password;
        this.role = role;
        this.lastName = lastName;
        this.firstName = firstName;
        this.middleName = middleName;
        this.blocked = blocked;
        this.mustChangePassword = mustChangePassword;
        this.lastActiveDate = lastActiveDate;
        this.failedAttempts = failedAttempts;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getLogin() {
        return login;
    }

    public void setLogin(String login) {
        this.login = login;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getMiddleName() {
        return middleName;
    }

    public void setMiddleName(String middleName) {
        this.middleName = middleName;
    }

    public boolean isBlocked() {
        return blocked;
    }

    public void setBlocked(boolean blocked) {
        this.blocked = blocked;
    }

    public boolean isMustChangePassword() {
        return mustChangePassword;
    }

    public void setMustChangePassword(boolean mustChangePassword) {
        this.mustChangePassword = mustChangePassword;
    }

    public Timestamp getLastActiveDate() {
        return lastActiveDate;
    }

    public void setLastActiveDate(Timestamp lastActiveDate) {
        this.lastActiveDate = lastActiveDate;
    }

    public int getFailedAttempts() {
        return failedAttempts;
    }

    public void setFailedAttempts(int failedAttempts) {
        this.failedAttempts = failedAttempts;
    }   
}
