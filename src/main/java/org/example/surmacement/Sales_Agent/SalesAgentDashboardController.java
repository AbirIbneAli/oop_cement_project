package org.example.surmacement.Sales_Agent;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

/**
 * Controller class for the Sales Agent Dashboard.
 * This class handles all actions related to the salesAgentDashboard.fxml file.
 */
public class SalesAgentDashboardController {

    @FXML
    public void initialize() {
        // This method is called by the FXMLLoader when the FXML file is loaded.
        // It's a good place to set up any initial state if needed.
    }

    /**
     * This method handles the "Create New Sales Order" button action.
     * It loads the `createSalesOrder.fxml` file and switches to that screen.
     * The path is now absolute to ensure the file is found.
     * @param actionEvent The event that triggered this method.
     * @throws IOException If the FXML file for the sales order screen cannot be loaded.
     */
    @FXML
    public void handleCreateSalesOrder(ActionEvent actionEvent) throws IOException {
        // Use an absolute path to load the FXML file, starting from the resources root.
        Parent salesOrderRoot = FXMLLoader.load(getClass().getResource("/org/example/surmacement/Sales Agent/createSalesOrder.fxml"));
        Scene salesOrderScene = new Scene(salesOrderRoot);

        // Get the current window from the button's event.
        Stage window = (Stage)((Node)actionEvent.getSource()).getScene().getWindow();

        // Set the new scene on the window.
        window.setScene(salesOrderScene);
        window.setTitle("Create New Sales Order");
        window.show();
    }

    @FXML
    public void handleGenerateSalesInvoice(ActionEvent actionEvent) {
        // TODO: Implement logic to generate a sales invoice.
        System.out.println("Generating sales invoice...");
    }

    @FXML
    public void handleCheckProductAvailability(ActionEvent actionEvent) {
        // TODO: Implement logic to check product availability.
        System.out.println("Checking product availability...");
    }

    @FXML
    public void handleAddCustomerRecord(ActionEvent actionEvent) {
        // TODO: Implement logic to add a new customer record.
        System.out.println("Adding new customer record...");
    }

    @FXML
    public void handleCancelSalesOrder(ActionEvent actionEvent) {
        // TODO: Implement logic to cancel a sales order.
        System.out.println("Cancelling sales order...");
    }

    @FXML
    public void handleTrackOrderDelivery(ActionEvent actionEvent) {
        // TODO: Implement logic to track order delivery.
        System.out.println("Tracking order delivery status...");
    }

    @FXML
    public void handleRaiseCustomerComplaint(ActionEvent actionEvent) {
        // TODO: Implement logic to raise a customer complaint.
        System.out.println("Raising a customer complaint...");
    }

    @FXML
    public void handleSearchCustomer(ActionEvent actionEvent) {
        // TODO: Implement logic to search for a customer.
        System.out.println("Searching for a customer...");
    }

    /**
     * This method handles the logout action, switching the scene back to the login screen.
     * @param actionEvent The event that triggered this method.
     * @throws IOException If the FXML file for the login screen cannot be loaded.
     */
    @FXML
    public void handleLogoutButtonAction(ActionEvent actionEvent) throws IOException {
        // Correct path to the login.fxml file.
        Parent loginRoot = FXMLLoader.load(getClass().getResource("/org/example/surmacement/login.fxml"));
        Scene loginScene = new Scene(loginRoot);

        Stage window = (Stage)((Node)actionEvent.getSource()).getScene().getWindow();
        window.setScene(loginScene);
        window.show();
    }
}
