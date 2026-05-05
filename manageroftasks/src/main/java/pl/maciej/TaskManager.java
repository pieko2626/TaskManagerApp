package pl.maciej;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonPrimitive;
import com.google.gson.JsonSerializer;
import com.google.gson.reflect.TypeToken;
import java.util.List;
import java.util.ArrayList;
import java.io.*;
import java.lang.reflect.Type;
import java.time.LocalDateTime;

public class TaskManager{
    private final String filePath = "tasks.json";
    private List<Task> tasks;
    private Gson gson = new GsonBuilder()
    .registerTypeAdapter(LocalDateTime.class, (JsonSerializer<LocalDateTime>) (src, typeOfSrc, context) -> new JsonPrimitive(src.toString()))
    .registerTypeAdapter(LocalDateTime.class, (JsonDeserializer<LocalDateTime>) (json, typeOfT, context) -> LocalDateTime.parse(json.getAsString()))
    .create();

    private void saveTasks(){
        try (Writer writer = new FileWriter(filePath)){
            gson.toJson(tasks, writer);
            System.out.println("File has been saved in: "+ new File(filePath).getAbsolutePath());
        } catch (IOException e){
            e.printStackTrace();
        }
    }

    private List<Task> loadTasks(){
        try (Reader reader = new FileReader(filePath)){
            Type listType = new TypeToken<ArrayList<Task>>(){}.getType();
            List<Task> loadedTasks = gson.fromJson(reader, listType);
            return (loadedTasks != null) ? loadedTasks : new ArrayList<>();
        } catch (FileNotFoundException e){
            return new ArrayList<>();
        } catch (IOException e){
            e.printStackTrace();
            return new ArrayList<>();
        }
    }

    public TaskManager(){
        this.tasks = loadTasks();
    }

    public void addTask(Task task){
        this.tasks.add(task);
        saveTasks();
    }

    public void deleteTasks(int index){
        if (index >= 0 && index < this.tasks.size()){
            this.tasks.remove(index);
            saveTasks();
        }
    }

    public List<Task> getAllTasks(){
        return this.tasks;
    }
}