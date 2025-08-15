package org.example.surmacement;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

import java.io.IOException;

/**
 * Controller class for the user signup screen.
 * This class handles all the user interactions and logic for the signup.fxml file.
 * It uses the UserManager to register new users and provides navigation back to the login screen.
 */
public class signupController { // Class name matches your provided code.

    @FXML
    private TextField usernameField;

    @FXML
    private PasswordField passwordField;

    @FXML
    private ComboBox<String> roleComboBox;

    @FXML
    private Label messageLabel;

    // We use the same UserManager instance to handle signup logic.
    private UserManager userManager = new UserManager();

    /**
     * This method is called when the "Create Account" button is clicked.
     * It registers a new user with the provided credentials and role.
     * @param actionEvent The event that triggered this method.
     */
    @FXML
    public void handleSignupButtonAction(ActionEvent actionEvent) {
        String username = usernameField.getText();
        String password = passwordField.getText();
        String roleString = roleComboBox.getValue();

        // Basic validation to ensure no fields are empty.
        if (username.isEmpty() || password.isEmpty() || roleString == null) {
            messageLabel.setText("All fields are required!");
            messageLabel.setStyle("-fx-text-fill: red;");
            return;
        }

        try {
            // Convert the selected string from the ComboBox to the UserRole enum.
            UserRole role = UserRole.valueOf(roleString);

            // Attempt to register the new user.
            if (userManager.registerUser(username, password, role)) {
                messageLabel.setText("Account created successfully!");
                messageLabel.setStyle("-fx-text-fill: green;");
            } else {
                // This case handles a username that already exists.
                messageLabel.setText("Username already exists.");
                messageLabel.setStyle("-fx-text-fill: red;");
            }
        } catch (IllegalArgumentException e) {
            // Handle the case where the role string doesn't match an enum value.
            messageLabel.setText("Invalid role selected.");
            messageLabel.setStyle("-fx-text-fill: red;");
        }
    }

    /**
     * This method is called when the "Back to Login" button is clicked.
     * It switches the scene back to the login page by loading the login.fxml file.
     * @param actionEvent The event that triggered this method.
     * @throws IOException If the FXML file cannot be loaded.
     */
    @FXML
    public void handleBackButtonAction(ActionEvent actionEvent) throws IOException {
        // Load the FXML file for the login screen.
        Parent loginRoot = FXMLLoader.load(getClass().getResource("login.fxml"));
        Scene loginScene = new Scene(loginRoot);

        // Get the current window (Stage) from the button's event.
        Stage window = (Stage)((Node)actionEvent.getSource()).getScene().getWindow();

        // Set the new scene on the window and show it.
        window.setScene(loginScene);
        window.show();
    }
}
