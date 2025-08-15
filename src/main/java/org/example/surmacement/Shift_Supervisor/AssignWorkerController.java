package org.example.surmacement.Shift_Supervisor;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

import java.io.IOException;

/**
 * Controller class for the "Assign Worker" screen.
 * This class handles all interactions and logic for the assignWorker.fxml file.
 */
public class AssignWorkerController {

    @FXML
    private TextField workerIdField;
    @FXML
    private TextField shiftIdField;

    /**
     * This method is called when the "Assign Worker" button is clicked.
     * In a real application, this would save the assignment to a database.
     * @param actionEvent The event that triggered the method.
     */
    @FXML
    public void handleAssignWorkerButton(ActionEvent actionEvent) {
        String workerId = workerIdField.getText();
        String shiftId = shiftIdField.getText();
        System.out.println("Assigning worker " + workerId + " to shift " + shiftId + "...");
        // Add logic here to save the assignment.
    }

    /**
     * This method handles the "Back to Dashboard" button action.
     * It loads the shiftSupervisorDashboard.fxml file and returns to the main dashboard.
     * @param actionEvent The event that triggered this method.
     * @throws IOException If the FXML file for the dashboard cannot be loaded.
     */
    @FXML
    public void handleBackToDashboard(ActionEvent actionEvent) throws IOException {
        // Load the FXML file for the Shift Supervisor's main dashboard.
        Parent dashboardRoot = FXMLLoader.load(getClass().getResource("/org/example/surmacement/Shift Supervisor/ShiftSupervisorDashboard.fxml"));
        Scene dashboardScene = new Scene(dashboardRoot);

        // Get the current window and set the new scene.
        Stage window = (Stage)((Node)actionEvent.getSource()).getScene().getWindow();
        window.setScene(dashboardScene);
        window.setTitle("Shift Supervisor Dashboard");
        window.show();
    }
}
