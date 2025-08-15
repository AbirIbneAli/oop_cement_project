package org.example.surmacement.Sales_Agent;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.ComboBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

import java.io.IOException;
import java.time.LocalDate;

/**
 * Controller class for the "Create New Sales Order" feature.
 * This class handles the form for creating a new customer sales order.
 */
public class CreateSalesOrderController {

    @FXML
    private TextField customerNameField;
    @FXML
    private DatePicker orderDatePicker;
    @FXML
    private ComboBox<String> productTypeComboBox;
    @FXML
    private TextField quantityField;
    @FXML
    private TextArea shippingAddressArea;
    @FXML
    private Label messageLabel;

    @FXML
    public void handleCreateOrderButtonAction(ActionEvent actionEvent) {
        // Get the values from the form fields.
        String customerName = customerNameField.getText();
        LocalDate orderDate = orderDatePicker.getValue();
        String productType = productTypeComboBox.getValue();
        String quantityText = quantityField.getText();
        String shippingAddress = shippingAddressArea.getText();

        // Validate that all fields are filled out.
        if (customerName.isEmpty() || orderDate == null || productType == null || quantityText.isEmpty() || shippingAddress.isEmpty()) {
            messageLabel.setText("Please fill out all fields.");
            messageLabel.setStyle("-fx-text-fill: red;");
            return;
        }

        // Validate that the quantity is a valid number.
        int quantity;
        try {
            quantity = Integer.parseInt(quantityText);
            if (quantity <= 0) {
                messageLabel.setText("Quantity must be a positive number.");
                messageLabel.setStyle("-fx-text-fill: red;");
                return;
            }
        } catch (NumberFormatException e) {
            messageLabel.setText("Quantity must be a valid number.");
            messageLabel.setStyle("-fx-text-fill: red;");
            return;
        }

        // TODO: Here you would implement the logic to save the sales order to a database.
        // For now, we'll just print the order details and show a success message.
        System.out.println("New Sales Order:");
        System.out.println("Customer: " + customerName);
        System.out.println("Date: " + orderDate);
        System.out.println("Product: " + productType);
        System.out.println("Quantity: " + quantity);
        System.out.println("Address: " + shippingAddress);

        messageLabel.setText("Sales order created successfully!");
        messageLabel.setStyle("-fx-text-fill: green;");

        // Clear the fields after a successful submission.
        customerNameField.clear();
        orderDatePicker.setValue(null);
        productTypeComboBox.getSelectionModel().clearSelection();
        quantityField.clear();
        shippingAddressArea.clear();
    }

    /**
     * This method handles the "Back to Dashboard" action, returning the user to the
     * Sales Agent Dashboard.
     * @param actionEvent The event that triggered this method.
     * @throws IOException If the FXML file cannot be loaded.
     */
    @FXML
    public void handleBackButtonAction(ActionEvent actionEvent) throws IOException {
        Parent dashboardRoot = FXMLLoader.load(getClass().getResource("/org/example/surmacement/Sales Agent/salesAgentDashboard.fxml"));
        Scene dashboardScene = new Scene(dashboardRoot);
        Stage window = (Stage)((Node)actionEvent.getSource()).getScene().getWindow();
        window.setScene(dashboardScene);
        window.show();
    }
}
