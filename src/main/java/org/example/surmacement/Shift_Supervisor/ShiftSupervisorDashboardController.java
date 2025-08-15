package org.example.surmacement.Shift_Supervisor;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

/**
 * Controller class for the Shift Supervisor Dashboard.
 * This class handles all interactions and logic for the shiftSupervisorDashboard.fxml file.
 */
public class ShiftSupervisorDashboardController {

    @FXML
    public void initialize() {
        // This method is called by the FXMLLoader when the FXML file is loaded.
    }

    // --- Shift Management Actions ---
    @FXML
    public void handleAssignWorker(ActionEvent actionEvent) throws IOException {
        // Corrected path to use an absolute path from the root of the resources.
        Parent assignWorkerRoot = FXMLLoader.load(getClass().getResource("/org/example/surmacement/Shift Supervisor/assignWorker.fxml"));
        Scene assignWorkerScene = new Scene(assignWorkerRoot);

        // Get the current window (Stage) from the button's event.
        Stage window = (Stage)((Node)actionEvent.getSource()).getScene().getWindow();

        // Set the new scene on the window and show it.
        window.setScene(assignWorkerScene);
        window.setTitle("Assign Worker to Shift");
        window.show();
    }

    @FXML
    public void handleUpdateShiftSchedule(ActionEvent actionEvent) {
        // Displays a message dialog to the user for confirmation.
        // This would open a tool to update the schedule.
        System.out.println("Updating shift schedule...");
    }

    @FXML
    public void handleMarkShiftCompletion(ActionEvent actionEvent) {
        // Displays a message dialog to the user for confirmation.
        // This would interact with a database to update a shift's status.
        System.out.println("Marking shift completion...");
    }

    // --- Reporting & Requests Actions ---
    @FXML
    public void handleGenerateShiftReport(ActionEvent actionEvent) {
        // Displays a message dialog to the user for confirmation.
        // This would generate a report based on shift data.
        System.out.println("Generating daily shift report...");
    }

    @FXML
    public void handleViewAttendance(ActionEvent actionEvent) {
        // Displays a message dialog to the user for confirmation.
        // This would open a view for attendance records.
        System.out.println("Viewing shift attendance...");
    }

    @FXML
    public void handleApproveOvertime(ActionEvent actionEvent) {
        // Displays a message dialog to the user for confirmation.
        // This would interact with a database to approve an overtime request.
        System.out.println("Approving overtime requests...");
    }

    @FXML
    public void handleAddMaintenanceRequest(ActionEvent actionEvent) {
        // Displays a message dialog to the user for confirmation.
        // This would open a form to submit a new request.
        System.out.println("Adding maintenance request...");
    }

    @FXML
    public void handleRequestAdditionalWorkforce(ActionEvent actionEvent) {
        // Displays a message dialog to the user for confirmation.
        // This would send a request to the HR or Operations Manager.
        System.out.println("Requesting additional workforce...");
    }

    @FXML
    public void handleMonitorEmissions(ActionEvent actionEvent) {
        // This task is better suited for the Sustainability Officer.
        System.out.println("Opening CO2 emissions monitor...");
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
