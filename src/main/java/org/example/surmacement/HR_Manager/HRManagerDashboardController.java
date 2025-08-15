package org.example.surmacement.HR_Manager;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

/**
 * Controller class for the HR Manager Dashboard.
 * This class handles all interactions and logic for the hrManagerDashboard.fxml file.
 */
public class HRManagerDashboardController {

    @FXML
    public void initialize() {
        // This method is called by the FXMLLoader when the FXML file is loaded.
    }

    // --- Employee Management Actions ---
    @FXML
    public void handleAddEmployee(ActionEvent actionEvent) {
        // TODO: Implement logic to open a form to add a new employee.
        System.out.println("Adding new employee...");
    }

    @FXML
    public void handleUpdateEmployeeDetails(ActionEvent actionEvent) {
        // TODO: Implement logic to open a form to update employee details.
        System.out.println("Updating employee details...");
    }

    @FXML
    public void handleManageEmployeeLeave(ActionEvent actionEvent) {
        // TODO: Implement logic to open a tool to manage employee leave requests.
        System.out.println("Managing employee leave...");
    }

    @FXML
    public void handleTrackEmployeeAttendance(ActionEvent actionEvent) {
        // TODO: Implement logic to open a tool to track employee attendance.
        System.out.println("Tracking employee attendance...");
    }

    // --- HR Operations Actions ---
    @FXML
    public void handleProcessSalaryPayment(ActionEvent actionEvent) {
        // TODO: Implement logic to open a tool to process salary payments.
        System.out.println("Processing salary payment...");
    }

    @FXML
    public void handleConductPerformanceReview(ActionEvent actionEvent) {
        // TODO: Implement logic to open a tool to conduct performance reviews.
        System.out.println("Conducting performance review...");
    }

    @FXML
    public void handleOrganizeTrainingProgram(ActionEvent actionEvent) {
        // TODO: Implement logic to open a tool to organize training programs.
        System.out.println("Organizing training program...");
    }

    // --- Reporting Actions ---
    @FXML
    public void handleGenerateHRReports(ActionEvent actionEvent) {
        // TODO: Implement logic to generate various HR reports.
        System.out.println("Generating HR reports...");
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
