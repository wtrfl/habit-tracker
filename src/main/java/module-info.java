module habits.habits {
    requires javafx.controls;
    requires javafx.fxml;
    requires com.google.gson;
    requires javafx.graphics;


    opens com.habits to javafx.fxml;
    exports com.habits;
    exports com.habits.controllers;
    opens com.habits.controllers to javafx.fxml;

    opens com.habits.data to com.google.gson;
    opens com.habits.models to com.google.gson;
}