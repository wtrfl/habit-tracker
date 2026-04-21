package com.habits.controllers;

import com.habits.data.Database;
import com.habits.data.FileManager;
import com.habits.models.Day;
import com.habits.models.Habit;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.geometry.Pos;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.Tooltip;
import javafx.scene.layout.*;
import javafx.scene.shape.Rectangle;
import javafx.stage.Stage;

import java.io.IOException;
import java.time.LocalDate;

public class CheckInController {
    
    @FXML private VBox habitContainer;
    @FXML private GridPane gridContainer;
    @FXML private Label streakLabel;
    @FXML private Button newHabitButton;

    private Database db = Database.getInstance();
    
    private boolean updatedStreak = false;

    @FXML
    public void initialize() {
        FileManager.load();

        buildProgressGrid();
        refreshHabitList();

        streakLabel.setText(Integer.toString(db.currentStreak));

        newHabitButton.setOnAction(event -> {
            try {
                FXMLLoader loader = new FXMLLoader(
                        getClass().getResource("/com/habits/addhabit-view.fxml")
                );
                Scene scene = new Scene(loader.load(), 400, 600);
                Stage stage = (Stage) habitContainer.getScene().getWindow();
                stage.setScene(scene);
            } catch (IOException e) {
                Alert alert = new Alert(Alert.AlertType.ERROR);
                alert.setTitle("Fatal Error");
                alert.setContentText("Unable to navigate back!");
                alert.showAndWait();
            }
        });
    }

    private Rectangle createCell(LocalDate cellDate) {
        Rectangle rect = new Rectangle(20, 20);
        rect.setArcWidth(5);
        rect.setArcHeight(5);
        Day day = db.getDay(cellDate);
        String list;
        if (day == null) {
            rect.setFill(Day.emptyColor);
            list = "No completed habits.";
        } else {
            rect.setFill(day.getColor());
            list = day.getList(db);
        }

        Tooltip tooltip = new Tooltip("Date: " + cellDate + "\n" + list);
        Tooltip.install(rect, tooltip);

        return rect;
    }

    private void buildProgressGrid() {
        for (int i = 0; i < 30; i++) {
            Rectangle rect = createCell(LocalDate.now().minusDays(29 - i));
            gridContainer.add(rect, i % 10, i / 10);
        }
    }

    private void updateProgressGrid() {
        gridContainer.getChildren().removeLast();
        Rectangle rect = createCell(LocalDate.now());
        gridContainer.add(rect, 9, 2);
    }

    private void refreshHabitList() {
        habitContainer.getChildren().clear();
        Day today = db.getToday();

        for (Habit habit : db.getHabits().values()) {
            Label iconLabel = new Label(habit.icon);
            iconLabel.setStyle("-fx-font-size: 30px;");

            Label nameLabel = new Label(habit.name);
            iconLabel.setStyle("-fx-font-size: 18px;");

            Region spacer = new Region();
            HBox.setHgrow(spacer, Priority.ALWAYS);

            Button button = getCompleteButton(habit, today);

            HBox hbox = new HBox(10, iconLabel, nameLabel, spacer, button);
            hbox.setAlignment(Pos.CENTER_LEFT);

            habitContainer.getChildren().add(hbox);
        }
    }

    private Button getCompleteButton(Habit habit, Day today) {
        Button button = new Button("Complete");

        if (today.completedHabits.contains(habit.id)) {
            button.setDisable(true);
            button.setText("Completed!");
        } else {
            button.setOnAction(event -> {
                today.completedHabits.add(habit.id);
                FileManager.save(db);
                if (!updatedStreak) {
                    db.increaseOrResetStreak();
                    updatedStreak = true;
                    streakLabel.setText(Integer.toString(db.currentStreak));
                }
                refreshHabitList();
                updateProgressGrid();
            });
        }

        return button;
    }

}
