package org.example.surmacement.Sustainability_Officer;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Stage;

import java.io.IOException;
import java.time.LocalDateTime;

/**
 * Controller for the Emission Levels Monitoring table.
 * This class handles the logic for the emissionTable.fxml file.
 */
public class EmissionTableController {

    @FXML
    private TableView<EmissionRecord> emissionTableView;
    @FXML
    private TableColumn<EmissionRecord, LocalDateTime> timestampColumn;
    @FXML
    private TableColumn<EmissionRecord, Double> co2Column;
    @FXML
    private TableColumn<EmissionRecord, Double> so2Column;
    @FXML
    private TableColumn<EmissionRecord, Double> dustColumn;

    /**
     * Initializes the controller after the FXML file is loaded.
     * Sets up the table columns and populates the table with sample data.
     */
    @FXML
    public void initialize() {
        // Set up the columns to link to the EmissionRecord model class
        timestampColumn.setCellValueFactory(new PropertyValueFactory<>("timestamp"));
        co2Column.setCellValueFactory(new PropertyValueFactory<>("co2Level"));
        so2Column.setCellValueFactory(new PropertyValueFactory<>("so2Level"));
        dustColumn.setCellValueFactory(new PropertyValueFactory<>("dustParticles"));

        // Create some sample data
        ObservableList<EmissionRecord> data = FXCollections.observableArrayList(
                new EmissionRecord(LocalDateTime.now().minusMinutes(5), 450.5, 2.1, 15.3),
                new EmissionRecord(LocalDateTime.now().minusMinutes(10), 455.0, 2.5, 14.8),
                new EmissionRecord(LocalDateTime.now().minusMinutes(15), 448.2, 2.0, 16.1),
                new EmissionRecord(LocalDateTime.now().minusMinutes(20), 452.8, 2.3, 15.0)
        );

        // Add the data to the table
        emissionTableView.setItems(data);
    }

    /**
     * Handles the action for the "Back" button, returning to the main dashboard.
     *
     * @param actionEvent The event that triggered the method.
     * @throws IOException If the FXML file for the dashboard cannot be loaded.
     */
    @FXML
    public void handleBackToDashboard(ActionEvent actionEvent) throws IOException {
        // Load the FXML file for the main Sustainability Officer dashboard.
        Parent dashboardRoot = FXMLLoader.load(getClass().getResource("SustainabilityOfficerDashboard.fxml"));
        Scene dashboardScene = new Scene(dashboardRoot);

        // Get the current stage and set the new scene.
        Stage window = (Stage) ((Node) actionEvent.getSource()).getScene().getWindow();
        window.setScene(dashboardScene);
        window.setTitle("Sustainability Officer Dashboard");
        window.show();
    }
}
