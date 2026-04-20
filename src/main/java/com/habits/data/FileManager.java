package com.habits.data;

import com.google.gson.*;
import com.habits.models.Day;
import com.habits.models.Habit;
import javafx.scene.control.Alert;

import java.io.*;
import java.lang.reflect.Type;
import java.time.LocalDate;
import java.util.HashMap;
import java.util.Map;

public class FileManager {
    private static final String FILE_PATH = "habits.json";

    private static final Gson gson = new GsonBuilder()
            .registerTypeAdapter(LocalDate.class, new LocalDateAdapter())
            .setPrettyPrinting()
            .create();

    public static void save(Database db) {
        try (Writer writer = new FileWriter(FILE_PATH)) {
            gson.toJson(db, writer);
        } catch (IOException e) {
            showError();
        }
    }

    public static void load() {
        File file = new File(FILE_PATH);

        if (!file.exists()) return;

        try (Reader reader = new FileReader(FILE_PATH)) {
            LoadedData data = gson.fromJson(reader, LoadedData.class);

            if (data == null) return;

            Database db = Database.getInstance();
            db.currentStreak = data.currentStreak;
            db.lastStreakDay = data.lastStreakDay;
            db.setHabits(data.habitMap);
            db.setDays(data.dayMap);
        } catch (IOException e) {
            showError();
        }
    }

    static void showError() {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle("Fatal Error");
        alert.setContentText("Unable to save or load!");
        alert.showAndWait();
    }
}

class LocalDateAdapter implements JsonSerializer<LocalDate>, JsonDeserializer<LocalDate> {
    @Override
    public JsonElement serialize(LocalDate date, Type typeOfSource, JsonSerializationContext context) {
        return new JsonPrimitive(date.toString());
    }

    @Override
    public LocalDate deserialize(JsonElement json, Type typeOfSource, JsonDeserializationContext context) {
        return LocalDate.parse(json.getAsString());
    }
}

class LoadedData {
    public int currentStreak;
    public LocalDate lastStreakDay;
    public Map<String, Habit> habitMap = new HashMap<>();
    public Map<LocalDate, Day> dayMap = new HashMap<>();
}