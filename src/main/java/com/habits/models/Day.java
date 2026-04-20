package com.habits.models;

import com.habits.data.Database;
import javafx.scene.paint.Color;
import javafx.scene.paint.Paint;

import java.time.LocalDate;
import java.util.HashSet;
import java.util.Set;

public class Day {
    public static Paint emptyColor = Color.web("#EBEDF0");

    public LocalDate date;
    public Set<String> completedHabits;

    public Day(LocalDate date) {
        this.date = date;
        this.completedHabits = new HashSet<>();
    }

    public String getList(Database db) {
        if (completedHabits.isEmpty()) return "No completed habits.";

        StringBuilder result = new StringBuilder();
        for (String id : completedHabits) {
            Habit habit = db.getHabit(id);
            result.append(habit.name);
            result.append(", ");
        }
        int len = result.length();
        result.delete(len-2, len-1);
        return String.valueOf(result);
    }

    public Paint getColor() {
        switch(completedHabits.size()) {
            case 0:
                return Day.emptyColor;
            case 1:
                return Color.web("#9BE9A8");
            case 2:
                return Color.web("#40C463");
            case 3:
                return Color.web("#30A14E");
            case 4:
                return Color.web("#216E39");
            default:
                return Day.emptyColor;
        }
    }
}

