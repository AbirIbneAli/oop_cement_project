package org.example.surmacement;

import java.io.Serializable;

// User class to represent a user in the system.
// It's a simple Plain Old Java Object (POJO) that encapsulates user data.
// It implements Serializable so we can save user data to a file.
public class User implements Serializable {
    private String username;
    private String password;
    private UserRole role;

    public User(String username, String password, UserRole role) {
        this.username = username;
        this.password = password;
        this.role = role;
    }

    public String getUsername() {
        return username;
    }

    public String getPassword() {
        return password;
    }

    public UserRole getRole() {
        return role;
    }

    @Override
    public String toString() {
        return "User{" +
                "username='" + username + '\'' +
                ", role=" + role +
                '}';
    }
}
