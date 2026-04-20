package com.habits.controllers;

import com.habits.data.Database;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

import java.io.IOException;

public class AddHabitController {

    @FXML private TextField nameField;
    @FXML private TextField iconField;
    @FXML private Label errorLabel;

    private Database db = Database.getInstance();

    @FXML
    public void handleSubmit() {
        String name = nameField.getText().trim();
        String icon = iconField.getText().trim();

        if (name.isEmpty()) {
            errorLabel.setText("Please enter a name!");
        }

        db.createHabit(name, icon.isEmpty() ? "✅" : icon);
        navigateBack();
    }

    @FXML
    public void handleCancel() {
        navigateBack();
    }

    private void navigateBack() {
        try {
            FXMLLoader loader = new FXMLLoader(
                getClass().getResource("/com/habits/checkin-view.fxml")
            );
            Scene scene = new Scene(loader.load(), 400, 600);
            Stage stage = (Stage) nameField.getScene().getWindow();
            stage.setScene(scene);
        } catch (IOException e) {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Fatal Error");
            alert.setContentText("Unable to navigate back!");
            alert.showAndWait();
        }
    }
}
