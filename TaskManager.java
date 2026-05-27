import java.io.*;
import java.util.*;

public class TaskManager {

    private ArrayList<Task> tasks = new ArrayList<>();
    private final String FILE_NAME = "tasks.txt";

    public TaskManager() {
        loadTasksFromFile();
    }

    // CREATE TASK
    public void addTask(Task task) {
        tasks.add(task);
        saveTasksToFile();
        System.out.println("Task added successfully!\n");
    }

    // READ TASKS
    public void viewTasks() {
        if (tasks.isEmpty()) {
            System.out.println("No tasks available.\n");
            return;
        }

        System.out.println("\n===== TASK LIST =====");
        for (Task task : tasks) {
            System.out.println(task);
        }
        System.out.println();
    }

    // UPDATE TASK
    public void updateTask(int id, String newTitle, String newDescription) {
        for (Task task : tasks) {
            if (task.getId() == id) {
                task.setTitle(newTitle);
                task.setDescription(newDescription);

                saveTasksToFile();

                System.out.println("Task updated successfully!\n");
                return;
            }
        }

        System.out.println("Task not found!\n");
    }

    // DELETE TASK
    public void deleteTask(int id) {

        Iterator<Task> iterator = tasks.iterator();

        while (iterator.hasNext()) {
            Task task = iterator.next();

            if (task.getId() == id) {
                iterator.remove();

                saveTasksToFile();

                System.out.println("Task deleted successfully!\n");
                return;
            }
        }

        System.out.println("Task not found!\n");
    }

    // MARK TASK AS COMPLETED
    public void markTaskCompleted(int id) {

        for (Task task : tasks) {

            if (task.getId() == id) {

                task.markCompleted();

                saveTasksToFile();

                System.out.println("Task marked as completed!\n");
                return;
            }
        }

        System.out.println("Task not found!\n");
    }

    // SAVE TASKS TO FILE
    private void saveTasksToFile() {

        try (BufferedWriter writer =
                     new BufferedWriter(new FileWriter(FILE_NAME))) {

            for (Task task : tasks) {

                writer.write(
                        task.getId() + "," +
                        task.getTitle() + "," +
                        task.getDescription() + "," +
                        task.isCompleted()
                );

                writer.newLine();
            }

        } catch (IOException e) {

            System.out.println("Error saving tasks: " + e.getMessage());
        }
    }

    // LOAD TASKS FROM FILE
    private void loadTasksFromFile() {

        File file = new File(FILE_NAME);

        if (!file.exists()) {
            return;
        }

        try (BufferedReader reader =
                     new BufferedReader(new FileReader(FILE_NAME))) {

            String line;

            while ((line = reader.readLine()) != null) {

                String[] data = line.split(",");

                int id = Integer.parseInt(data[0]);
                String title = data[1];
                String description = data[2];
                boolean completed = Boolean.parseBoolean(data[3]);

                Task task = new Task(id, title, description);

                if (completed) {
                    task.markCompleted();
                }

                tasks.add(task);
            }

        } catch (IOException e) {

            System.out.println("Error loading tasks: " + e.getMessage());
        }
    }
}