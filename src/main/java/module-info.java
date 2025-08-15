module org.example.surmacement {
    // Requires statements for the necessary JavaFX modules.
    // These lines are likely already in your file.
    requires javafx.controls;
    requires javafx.fxml;
    requires java.desktop;
    requires java.base;

    // This is the crucial line that solves your error.
    // It "opens" the package containing your FXML and controllers to the javafx.fxml module.
    // This allows FXMLLoader to access your resources and controller classes via reflection.
    opens org.example.surmacement.Operations_Manager to javafx.fxml;
    opens org.example.surmacement.Sustainability_Officer to javafx.fxml;
    opens org.example.surmacement.Shift_Supervisor to javafx.fxml;
    opens org.example.surmacement.Sales_Agent to javafx.fxml;
    opens org.example.surmacement.HR_Manager to javafx.fxml;
    opens org.example.surmacement.Inventory_Manager to javafx.fxml;

    // You should also open your main package to the javafx.fxml module
    // for the initial scenes (like login).
    opens org.example.surmacement to javafx.fxml;

    // The exports statement makes the packages accessible to other modules
    // that might require them.
    exports org.example.surmacement;
}
