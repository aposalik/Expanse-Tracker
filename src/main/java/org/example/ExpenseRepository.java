package org.example;
import com.google.gson.*;
import com.google.gson.reflect.TypeToken;
import java.io.*;
import java.lang.reflect.Type;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.nio.file.StandardOpenOption;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class ExpenseRepository {
    private static final String FILE_NAME = "tracker.json";
    private final Gson gson = new GsonBuilder()
            .registerTypeAdapter(LocalDate.class, (JsonSerializer<LocalDate>) (src, typeOfSrc, context) -> 
                new JsonPrimitive(src.toString()))
            .registerTypeAdapter(LocalDate.class, (JsonDeserializer<LocalDate>) (json, typeOfT, context) -> 
                LocalDate.parse(json.getAsString()))
            .create();

    public List<Expense> readAll() throws IOException {
        File file = new File(FILE_NAME);
        if(!file.exists()){
            return new ArrayList<>();
        }
        // readAll:   file → bytes → String → List<Expense>
        String content = new String(Files.readAllBytes(Paths.get(FILE_NAME)));
        Type type = new TypeToken<List<Expense>>() {}.getType();

        return gson.fromJson(content, type);
    }

    public void writeAll(List<Expense> expenses) throws IOException {
        // writeAll:  List<Expense> → String → bytes → file
        String json = gson.toJson(expenses);
        Files.write(Paths.get(FILE_NAME), json.getBytes(),
                StandardOpenOption.CREATE,
                StandardOpenOption.TRUNCATE_EXISTING);

    }
}