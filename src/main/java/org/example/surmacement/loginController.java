package org.example.surmacement;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

import java.io.IOException;
import java.net.URL;

/**
 * Controller class for the user login screen.
 * This class handles all the user interactions and logic for the login.fxml file.
 * It uses the UserManager to authenticate users and provides navigation to the signup screen.
 */
public class loginController { // Note: The class name has been changed to match your file name.

    // FXML annotations link these variables to the corresponding elements in the FXML file.
    @FXML
    private TextField usernameField;

    @FXML
    private PasswordField passwordField;

    @FXML
    private Label messageLabel;

    // We instantiate the UserManager here to handle the core logic of user authentication.
    // This separates the UI logic from the business logic, which is good OOP practice.
    private UserManager userManager = new UserManager();

    /**
     * This method is called when the "Login" button is clicked.
     * It attempts to authenticate the user using the entered credentials.
     * @param actionEvent The event that triggered this method.
     */
    @FXML
    public void handleLoginButtonAction(ActionEvent actionEvent) {
        // Get the text from the username and password fields.
        String username = usernameField.getText();
        String password = passwordField.getText();

        // Call the loginUser method from the UserManager class to authenticate.
        User user = userManager.loginUser(username, password);

        if (user != null) {
            // Login was successful, display a success message.
            messageLabel.setText("Login successful! Welcome, " + user.getUsername() + " (" + user.getRole() + ")");
            messageLabel.setStyle("-fx-text-fill: green;"); // Set text color to green.

            // --- Start of new logic to navigate to the correct dashboard ---
            String fxmlFile = getFxmlPathForRole(user.getRole().toString());
            String title = getTitleForRole(user.getRole().toString());

            if (fxmlFile == null || title == null) {
                // If the role is unknown, display an error message and log it.
                messageLabel.setText("Login successful, but user role is unrecognized: " + user.getRole());
                messageLabel.setStyle("-fx-text-fill: red;");
                System.err.println("Unknown user role: " + user.getRole());
                return;
            }

            // Print the path to the console for debugging purposes
            System.out.println("Attempting to load FXML file at path: " + fxmlFile);

            try {
                // Get the URL for the FXML file.
                URL fxmlUrl = getClass().getResource(fxmlFile);
                if (fxmlUrl == null) {
                    // If the URL is null, the file was not found.
                    messageLabel.setText("Error: Dashboard FXML file not found for role '" + user.getRole() + "'.");
                    messageLabel.setStyle("-fx-text-fill: red;");
                    System.err.println("Failed to find FXML file at path: " + fxmlFile);
                    return;
                }

                // Load the FXML file for the corresponding dashboard.
                Parent dashboardRoot = FXMLLoader.load(fxmlUrl);
                Scene dashboardScene = new Scene(dashboardRoot);

                // Get the current window (Stage) from the button's event.
                Stage window = (Stage)((Node)actionEvent.getSource()).getScene().getWindow();

                // Set the new scene on the window.
                window.setScene(dashboardScene);
                window.setTitle(title);
                window.show();
            } catch (IOException e) {
                messageLabel.setText("Error loading dashboard. Check console for details.");
                messageLabel.setStyle("-fx-text-fill: red;");
                System.err.println("Failed to load dashboard FXML for role: " + user.getRole());
                e.printStackTrace();
            }
            // --- End of new logic ---

        } else {
            // Login failed, display an error message.
            messageLabel.setText("Login failed: Invalid username or password.");
            messageLabel.setStyle("-fx-text-fill: red;"); // Set text color to red.
        }
    }

    /**
     * This method is called when the "Signup" button is clicked.
     * It switches the scene to the signup page by loading the signup.fxml file.
     * @param actionEvent The event that triggered this method.
     * @throws IOException If the FXML file cannot be loaded.
     */
    @FXML
    public void handleSignupButtonAction(ActionEvent actionEvent) throws IOException {
        // Load the FXML file for the signup screen.
        Parent signupRoot = FXMLLoader.load(getClass().getResource("signup.fxml"));
        Scene signupScene = new Scene(signupRoot);

        // Get the current window (Stage) from the button's event.
        Stage window = (Stage)((Node)actionEvent.getSource()).getScene().getWindow();

        // Set the new scene on the window and show it.
        window.setScene(signupScene);
        window.show();
    }

    /**
     * Helper method to get the FXML file path based on the user's role.
     * This centralizes the file path logic, making it easier to maintain.
     *
     * @param role The user's role as a String.
     * @return The path to the FXML file, or null if the role is unrecognized.
     */
    private String getFxmlPathForRole(String role) {
        String userRole = role.trim().toLowerCase().replace("_", " ");
        switch (userRole) {
            case "operations manager":
                return "Operations Manager/Operation_Manager_Dashboard.fxml";
            case "sustainability officer":
                return "Sustainability Officer/sustainabilityOfficerDashboard.fxml";
            case "shift supervisor":
                return "Shift Supervisor/shiftSupervisorDashboard.fxml";
            case "sales agent":
                return "Sales Agent/salesAgentDashboard.fxml";
            case "hr manager":
                return "HR Manager/hrManagerDashboard.fxml";
            case "inventory manager":
                return "Inventory Manager/inventoryManagerDashboard.fxml";
            default:
                return null;
        }
    }

    /**
     * Helper method to get the dashboard title based on the user's role.
     *
     * @param role The user's role as a String.
     * @return The title for the dashboard, or null if the role is unrecognized.
     */
    private String getTitleForRole(String role) {
        String userRole = role.trim().toLowerCase().replace("_", " ");
        switch (userRole) {
            case "operations manager":
                return "Operations Manager Dashboard";
            case "sustainability officer":
                return "Sustainability Officer Dashboard";
            case "shift supervisor":
                return "Shift Supervisor Dashboard";
            case "sales agent":
                return "Sales Agent Dashboard";
            case "hr manager":
                return "HR Manager Dashboard";
            case "inventory manager":
                return "Inventory Manager Dashboard";
            default:
                return null;
        }
    }
}
