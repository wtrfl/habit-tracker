package com.habits.data;

import com.habits.models.Day;

import java.time.LocalDate;

public class Streak {
    public static boolean validate(Database db) {
        LocalDate today = db.getToday().date;
        Day yesterday = db.getDay(today.minusDays(1));
        return yesterday != null && !yesterday.completedHabits.isEmpty();
    }
}
