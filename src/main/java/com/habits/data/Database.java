package com.habits.data;

import com.habits.models.Day;
import com.habits.models.Habit;

import java.time.LocalDate;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

public class Database {
    public static Database instance;

    private Map<String, Habit> habitMap;
    private Map<LocalDate, Day> dayMap;

    public int currentStreak;
    public LocalDate lastStreakDay;

    private Database() {
        habitMap = new HashMap<>();
        dayMap = new HashMap<>();
    }

    public static Database getInstance() {
        if (instance == null) {
            instance = new Database();
        }
        return instance;
    }

    public void increaseOrResetStreak() {
        if (lastStreakDay == null) {
            currentStreak = 0;
            lastStreakDay = LocalDate.now();
        }
        if (LocalDate.now().equals(lastStreakDay)) return;

        if (LocalDate.now().equals(lastStreakDay.plusDays(1))) {
            instance.currentStreak++;
        } else {
            instance.currentStreak = 0;
        }

        lastStreakDay = LocalDate.now();
        FileManager.save(instance);
    }

    public String createHabit(String name, String icon) {
        Habit habit = new Habit();
        String id = UUID.randomUUID().toString();
        habit.id = id;
        habit.name = name;
        habit.icon = icon;
        habitMap.put(id, habit);
        FileManager.save(instance);
        return id;
    }

    public Habit getHabit(String id) {
        return habitMap.get(id);
    }

    public Map<String, Habit> getHabits() {
        return habitMap;
    }

    public void setHabits(Map<String, Habit> habitMap) {
        this.habitMap = habitMap;
    }

    public LocalDate createDay() {
        LocalDate today = LocalDate.now();
        Day day = new Day(today);
        dayMap.put(today, day);
        return today;
    }

    public Day getToday() {
        if (dayMap.get(LocalDate.now()) == null) {
            createDay();
        }
        return dayMap.get(LocalDate.now());
    }

    public Day getDay(LocalDate date) {
        return dayMap.get(date);
    }

    public void setDays(Map<LocalDate, Day> dayMap) {
        this.dayMap = dayMap;
    }
}

