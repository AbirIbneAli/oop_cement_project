package org.example.surmacement.Inventory_Manager;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;
import java.util.Objects;

/**
 * Controller for the Inventory Manager Dashboard.
 * This class handles all actions related to the Inventory Manager's dashboard.
 */
public class InventoryManagerDashboardController {

    @FXML
    public void initialize() {
        // This method is called by the FXMLLoader when the FXML file is loaded.
        // We can use this to set up any initial state if needed.
    }

    @FXML
    public void handleCheckRawMaterialStock(ActionEvent actionEvent) {
        // TODO: Implement logic to view raw material stock.
        System.out.println("Checking raw material stock...");
    }

    @FXML
    public void handleAddStock(ActionEvent actionEvent) throws IOException {
        // Load the FXML file for the "Add New Stock" screen.
        // CORRECTED PATH: Now using an absolute path from the classpath root and the correct package name.
        Parent addStockRoot = FXMLLoader.load(Objects.requireNonNull(getClass().getResource("/org/example/surmacement/Inventory Manager/addStock.fxml")));
        Scene addStockScene = new Scene(addStockRoot);

        // Get the current window from the button's event.
        Stage window = (Stage)((Node)actionEvent.getSource()).getScene().getWindow();

        // Set the new scene on the window.
        window.setScene(addStockScene);
        window.setTitle("Add New Stock");
        window.show();
    }

    @FXML
    public void handleIssueMaterials(ActionEvent actionEvent) {
        // TODO: Implement logic to issue raw materials.
        System.out.println("Issuing raw materials to production...");
    }

    @FXML
    public void handleHandleDamagedItem(ActionEvent actionEvent) {
        // TODO: Implement logic to handle damaged item returns.
        System.out.println("Handling damaged item return...");
    }

    @FXML
    public void handleManageSupplierInfo(ActionEvent actionEvent) {
        // TODO: Implement logic to manage supplier information.
        System.out.println("Managing supplier information...");
    }

    @FXML
    public void handleConductStockAudit(ActionEvent actionEvent) {
        // TODO: Implement logic to conduct a stock audit.
        System.out.println("Conducting a stock audit...");
    }

    @FXML
    public void handleGenerateInventoryReport(ActionEvent actionEvent) {
        // TODO: Implement logic to generate an inventory report.
        System.out.println("Generating inventory report...");
    }

    @FXML
    public void handleTrackMaterialConsumption(ActionEvent actionEvent) {
        // TODO: Implement logic to track material consumption.
        System.out.println("Tracking material consumption...");
    }

    /**
     * This method handles the logout action, switching the scene back to the login screen.
     * @param actionEvent The event that triggered this method.
     * @throws IOException If the FXML file for the login screen cannot be loaded.
     */
    @FXML
    public void handleLogoutButtonAction(ActionEvent actionEvent) throws IOException {
        Parent loginRoot = FXMLLoader.load(getClass().getResource("/org/example/surmacement/login.fxml"));
        Scene loginScene = new Scene(loginRoot);

        Stage window = (Stage)((Node)actionEvent.getSource()).getScene().getWindow();
        window.setScene(loginScene);
        window.show();
    }
}
