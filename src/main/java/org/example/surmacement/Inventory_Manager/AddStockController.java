package org.example.surmacement.Inventory_Manager;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

import java.io.IOException;
import java.util.Objects;

/**
 * Controller for the Add Stock screen.
 * This class handles all actions related to the addStock.fxml file.
 */
public class AddStockController {

    @FXML
    private TextField materialNameField;

    @FXML
    private TextField quantityField;

    @FXML
    private Label messageLabel;

    /**
     * This method is called when the "Add Stock" button is clicked.
     * It handles adding a new stock entry.
     * @param actionEvent The event that triggered this method.
     */
    @FXML
    public void handleAddStock(ActionEvent actionEvent) {
        String materialName = materialNameField.getText();
        String quantityText = quantityField.getText();

        // Basic validation to ensure no fields are empty.
        if (materialName.isEmpty() || quantityText.isEmpty()) {
            messageLabel.setText("Please fill out all fields.");
            messageLabel.setStyle("-fx-text-fill: red;");
            return;
        }

        try {
            // Validate that the quantity is a valid number.
            int quantity = Integer.parseInt(quantityText);

            // TODO: Implement logic to add new stock to the database.
            // For now, we'll just print to the console and show a success message.
            System.out.println("Adding " + quantity + " of " + materialName + " to stock...");
            messageLabel.setText("Stock added successfully!");
            messageLabel.setStyle("-fx-text-fill: green;");

            // Clear the fields for the next entry
            materialNameField.clear();
            quantityField.clear();
        } catch (NumberFormatException e) {
            // Handle the case where the quantity is not a valid number.
            messageLabel.setText("Quantity must be a valid number.");
            messageLabel.setStyle("-fx-text-fill: red;");
        }
    }

    /**
     * This method handles the "Back to Dashboard" action.
     * It switches the scene back to the Inventory Manager Dashboard.
     * @param actionEvent The event that triggered this method.
     * @throws IOException If the FXML file cannot be loaded.
     */
    @FXML
    public void handleBackToDashboard(ActionEvent actionEvent) throws IOException {
        Parent dashboardRoot = FXMLLoader.load(Objects.requireNonNull(getClass().getResource("/org/example/surmacement/Inventory Manager/inventoryManagerDashboard.fxml")));
        Scene dashboardScene = new Scene(dashboardRoot);

        Stage window = (Stage)((Node)actionEvent.getSource()).getScene().getWindow();
        window.setScene(dashboardScene);
        window.show();
    }
}
