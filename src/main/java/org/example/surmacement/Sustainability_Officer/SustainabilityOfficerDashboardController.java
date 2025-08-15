package org.example.surmacement.Sustainability_Officer;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

/**
 * Controller class for the Sustainability Officer Dashboard.
 * This class handles all interactions and logic for the sustainabilityOfficerDashboard.fxml file.
 */
public class SustainabilityOfficerDashboardController {

    @FXML
    public void initialize() {
        // This method is called by the FXMLLoader when the FXML file is loaded.
    }

    /**
     * Handles the action for the "Monitor Emission Levels" button.
     * This method loads the emissionTable.fxml and switches the scene to display the data.
     *
     * @param actionEvent The event that triggered the method.
     * @throws IOException If the FXML file for the emission table cannot be loaded.
     */
    @FXML
    public void handleMonitorEmissions(ActionEvent actionEvent) throws IOException {
        // Load the FXML file for the emission table.
        // The path is relative to the current controller's package.
        Parent emissionTableRoot = FXMLLoader.load(getClass().getResource("emissionTable.fxml"));
        Scene emissionTableScene = new Scene(emissionTableRoot);

        // Get the current window and set the new scene.
        Stage window = (Stage) ((Node) actionEvent.getSource()).getScene().getWindow();
        window.setScene(emissionTableScene);
        window.setTitle("Emission Levels Monitoring");
        window.show();
    }

    /**
     * This method handles the logout action.
     * It switches the scene back to the login screen by loading the login.fxml file.
     * @param actionEvent The event that triggered this method.
     * @throws IOException If the FXML file for the login screen cannot be loaded.
     */
    @FXML
    public void handleLogoutButtonAction(ActionEvent actionEvent) throws IOException {
        // Load the FXML file for the login screen.
        Parent loginRoot = FXMLLoader.load(getClass().getResource("/org/example/surmacement/login.fxml"));
        Scene loginScene = new Scene(loginRoot);

        // Get the current window (Stage) from the button's event.
        Stage window = (Stage)((Node)actionEvent.getSource()).getScene().getWindow();

        // Set the new scene on the window and show it.
        window.setScene(loginScene);
        window.show();
    }
}
