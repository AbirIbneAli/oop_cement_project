package org.example.surmacement;

import java.io.*;
import java.util.HashMap;
import java.util.Map;

// UserManager class to handle the core logic of user registration and authentication.
// This is where you would handle data persistence and other business rules.
public class UserManager {
    // Using a Map for efficient user lookups by username.
    private Map<String, User> users;
    private static final String DATA_FILE = "users.dat";

    public UserManager() {
        this.users = new HashMap<>();
        loadUsers(); // Load users from file when the manager is initialized.
    }

    // Method to register a new user.
    public boolean registerUser(String username, String password, UserRole role) {
        if (users.containsKey(username)) {
            System.out.println("Error: Username '" + username + "' already exists.");
            return false;
        }
        User newUser = new User(username, password, role);
        users.put(username, newUser);
        System.out.println("User '" + username + "' registered successfully as a " + role + ".");
        saveUsers(); // Save users after a new one is registered.
        return true;
    }

    // Method to authenticate a user.
    public User loginUser(String username, String password) {
        User user = users.get(username);
        if (user != null && user.getPassword().equals(password)) {
            System.out.println("Login successful! Welcome, " + user.getUsername() + ".");
            return user;
        }
        System.out.println("Login failed: Invalid username or password.");
        return null;
    }

    // Method to save user data to a file using serialization.
    private void saveUsers() {
        try (FileOutputStream fileOut = new FileOutputStream(DATA_FILE);
             ObjectOutputStream objectOut = new ObjectOutputStream(fileOut)) {
            objectOut.writeObject(users);
        } catch (IOException e) {
            System.err.println("Error saving user data: " + e.getMessage());
        }
    }

    // Method to load user data from a file.
    @SuppressWarnings("unchecked")
    private void loadUsers() {
        try (FileInputStream fileIn = new FileInputStream(DATA_FILE);
             ObjectInputStream objectIn = new ObjectInputStream(fileIn)) {
            users = (HashMap<String, User>) objectIn.readObject();
            System.out.println("User data loaded successfully.");
        } catch (FileNotFoundException e) {
            System.out.println("User data file not found. Starting with an empty user database.");
        } catch (IOException | ClassNotFoundException e) {
            System.err.println("Error loading user data: " + e.getMessage());
        }
    }
}
