package store;

import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.reflect.TypeToken;

import model.Operation;

public class FileStore {

    private static final String FILE_PATH = "data.json";
    private static final Gson gson = new GsonBuilder().setPrettyPrinting().create();

    public static void save(List<Operation> operations) {
        try (FileWriter writer = new FileWriter(FILE_PATH)) {
            gson.toJson(operations, writer);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static List<Operation> load() {
        try {
            File file = new File(FILE_PATH);

            if (!file.exists()) {
                return new ArrayList<>();
            }

            FileReader reader = new FileReader(file);
            Type type = new TypeToken<List<Operation>>() {}.getType();
            List<Operation> operations = gson.fromJson(reader, type);
            reader.close();

            return operations != null ? operations : new ArrayList<>();

        } catch (Exception e) {
            e.printStackTrace();
            return new ArrayList<>();
        }
    }
}
