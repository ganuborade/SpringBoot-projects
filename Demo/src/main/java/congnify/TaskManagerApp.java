package congnify;
import java.util.ArrayList;
import java.util.Scanner;

// Step 1: Define a Task class with necessary attributes
class Task {
    private int id;
    private String title;
    private String description;
    private boolean isCompleted;

    public Task(int id, String title, String description) {
        this.id = id;
        this.title = title;
        this.description = description;
        this.isCompleted = false;
    }

    // Getters and Setters
    public int getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public boolean isCompleted() {
        return isCompleted;
    }

    public void setCompleted(boolean completed) {
        isCompleted = completed;
    }

    @Override
    public String toString() {
        String status = isCompleted ? "[Completed]" : "[Pending]";
        return "ID: " + id + " | " + status + " " + title + " - " + description;
    }
}

public class TaskManagerApp {
    private static ArrayList<Task> taskList = new ArrayList<>();
    private static int nextId = 1;
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        while (true) {
            System.out.println("\n=== Console Task Manager (CRUD) ===");
            System.out.println("1. Create a New Task");
            System.out.println("2. View All Tasks (Read)");
            System.out.println("3. Update a Task");
            System.out.println("4. Delete a Task");
            System.out.println("5. Exit");
            System.out.print("Choose an option (1-5): ");

            if (!scanner.hasNextInt()) {
                System.out.println("Invalid input! Please enter a number between 1 and 5.");
                scanner.next();
                continue;
            }

            int choice = scanner.nextInt();
            scanner.nextLine(); // Clear newline buffer

            switch (choice) {
                case 1:
                    createTask();
                    break;
                case 2:
                    readTasks();
                    break;
                case 3:
                    updateTask();
                    break;
                case 4:
                    deleteTask();
                    break;
                case 5:
                    System.out.println("Exiting Task Manager. Goodbye!");
                    scanner.close();
                    return;
                default:
                    System.out.println("Invalid choice! Please select 1 to 5.");
            }
        }
    }

    // Step 2: Create a new task
    private static void createTask() {
        System.out.print("Enter task title: ");
        String title = scanner.nextLine().trim();

        if (title.isEmpty()) {
            System.out.println("Task title cannot be empty.");
            return;
        }

        System.out.print("Enter task description: ");
        String description = scanner.nextLine().trim();

        Task newTask = new Task(nextId++, title, description);
        taskList.add(newTask);
        System.out.println("Task created successfully! (Assigned ID: " + newTask.getId() + ")");
    }

    // Step 3: Read and display all tasks
    private static void readTasks() {
        System.out.println("\n--- Task List ---");
        if (taskList.isEmpty()) {
            System.out.println("No tasks found. Add a task first!");
            return;
        }

        for (Task task : taskList) {
            System.out.println(task);
        }
    }

    // Step 4: Update task details
    private static void updateTask() {
        if (taskList.isEmpty()) {
            System.out.println("No tasks available to update.");
            return;
        }

        readTasks();
        System.out.print("\nEnter the ID of the task to update: ");
        if (!scanner.hasNextInt()) {
            System.out.println("Invalid ID! Please enter a numeric ID.");
            scanner.next();
            return;
        }

        int id = scanner.nextInt();
        scanner.nextLine(); // Clear newline buffer

        Task taskToUpdate = findTaskById(id);
        if (taskToUpdate == null) {
            System.out.println("Task with ID " + id + " not found.");
            return;
        }

        System.out.print("Enter new title (leave blank to keep current): ");
        String newTitle = scanner.nextLine().trim();
        if (!newTitle.isEmpty()) {
            taskToUpdate.setTitle(newTitle);
        }

        System.out.print("Enter new description (leave blank to keep current): ");
        String newDescription = scanner.nextLine().trim();
        if (!newDescription.isEmpty()) {
            taskToUpdate.setDescription(newDescription);
        }

        System.out.print("Mark as completed? (yes/no/skip): ");
        String statusInput = scanner.nextLine().trim().toLowerCase();
        if (statusInput.equals("yes")) {
            taskToUpdate.setCompleted(true);
        } else if (statusInput.equals("no")) {
            taskToUpdate.setCompleted(false);
        }

        System.out.println("Task updated successfully!");
    }

    // Step 5: Delete a task
    private static void deleteTask() {
        if (taskList.isEmpty()) {
            System.out.println("No tasks available to delete.");
            return;
        }

        readTasks();
        System.out.print("\nEnter the ID of the task to delete: ");
        if (!scanner.hasNextInt()) {
            System.out.println("Invalid ID! Please enter a numeric ID.");
            scanner.next();
            return;
        }

        int id = scanner.nextInt();
        scanner.nextLine(); // Clear newline buffer

        Task taskToDelete = findTaskById(id);
        if (taskToDelete == null) {
            System.out.println("Task with ID " + id + " not found.");
            return;
        }

        taskList.remove(taskToDelete);
        System.out.println("Task ID " + id + " deleted successfully!");
    }

    // Helper method to locate a task by its unique ID
    private static Task findTaskById(int id) {
        for (Task task : taskList) {
            if (task.getId() == id) {
                return task;
            }
        }
        return null;
    }
}
