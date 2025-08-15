package org.example.surmacement.Operations_Manager;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

/**
 * Controller class for the Operations Manager Dashboard.
 * This class handles all interactions and logic for the operationsManagerDashboard.fxml file.
 * It provides methods for each of the Operations Manager's key goals.
 */
public class OperationsManagerDashboardController {

    @FXML
    public void initialize() {
        // This method is called by the FXMLLoader when the FXML file is loaded.
        // It's a good place to set up initial state, though it is not needed here yet.
    }

    // --- Goal-1: Schedule Cement Production ---
    @FXML
    public void handleScheduleProduction(ActionEvent actionEvent) throws IOException {
        // Workflow: Open a form with fields for Date, Shift, Quantity, and Line Number.
        Parent productionFormRoot = FXMLLoader.load(getClass().getResource("scheduleProduction.fxml"));
        Scene productionFormScene = new Scene(productionFormRoot);
        Stage window = (Stage)((Node)actionEvent.getSource()).getScene().getWindow();
        window.setScene(productionFormScene);
        window.show();
    }

    // --- Goal-2: Allocate Raw Materials ---
    @FXML
    public void handleAllocateRawMaterials(ActionEvent actionEvent) throws IOException {
        // Workflow: Open a form with fields for Material Type, Quantity, Line Number, and Date.
        Parent allocationFormRoot = FXMLLoader.load(getClass().getResource("allocateRawMaterials.fxml"));
        Scene allocationFormScene = new Scene(allocationFormRoot);
        Stage window = (Stage)((Node)actionEvent.getSource()).getScene().getWindow();
        window.setScene(allocationFormScene);
        window.show();
    }

    // --- Goal-3: Monitor Equipment Status ---
    @FXML
    public void handleMonitorEquipment(ActionEvent actionEvent) {
        // TODO: Workflow: Open a panel showing equipment status, ID, and last maintenance date.
        System.out.println("Opening equipment status dashboard...");
    }

    // --- Goal-4: Approve Maintenance Requests ---
    @FXML
    public void handleApproveMaintenanceRequests(ActionEvent actionEvent) {
        // TODO: Workflow: Open a list of maintenance requests to approve or reject.
        System.out.println("Opening maintenance requests section...");
    }

    // --- Goal-5: Analyze Production Output Report ---
    @FXML
    public void handleAnalyzeProductionReport(ActionEvent actionEvent) {
        // TODO: Workflow: Open a filter panel to generate a production report.
        System.out.println("Opening production report analysis...");
    }

    // --- Goal-6: Manage Shift Allocation ---
    @FXML
    public void handleManageShiftAllocation(ActionEvent actionEvent) {
        // TODO: Workflow: Open a calendar-based UI to manage worker shifts.
        System.out.println("Opening shift planner...");
    }

    // --- Goal-7: Review Safety Compliance Logs ---
    @FXML
    public void handleReviewSafetyLogs(ActionEvent actionEvent) {
        // TODO: Workflow: Open a table of safety compliance logs with filter options.
        System.out.println("Opening safety compliance logs...");
    }

    // --- Goal-8: Forecast Cement Demand ---
    @FXML
    public void handleForecastDemand(ActionEvent actionEvent) {
        // TODO: Workflow: Open a forecasting tool with fields for region and time period.
        System.out.println("Opening demand forecast tool...");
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
        // Note the adjusted path to go back to the parent package.
        Parent loginRoot = FXMLLoader.load(getClass().getResource("/org/example/surmacement/login.fxml"));
        Scene loginScene = new Scene(loginRoot);

        // Get the current window (Stage) from the button's event.
        Stage window = (Stage)((Node)actionEvent.getSource()).getScene().getWindow();

        // Set the new scene on the window and show it.
        window.setScene(loginScene);
        window.show();
    }
}
