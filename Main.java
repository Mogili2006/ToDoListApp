import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        TaskManager manager = new TaskManager();

        int choice;

        do {
            System.out.println("===== TO-DO LIST MENU =====");
            System.out.println("1. Add Task");
            System.out.println("2. View Tasks");
            System.out.println("3. Update Task");
            System.out.println("4. Delete Task");
            System.out.println("5. Mark Task Completed");
            System.out.println("6. Exit");
            System.out.print("Enter your choice: ");

            choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {

                case 1:
                    System.out.print("Enter Task ID: ");
                    int id = scanner.nextInt();
                    scanner.nextLine();

                    System.out.print("Enter Task Title: ");
                    String title = scanner.nextLine();

                    System.out.print("Enter Task Description: ");
                    String description = scanner.nextLine();

                    Task task = new Task(id, title, description);
                    manager.addTask(task);
                    break;

                case 2:
                    manager.viewTasks();
                    break;

                case 3:
                    System.out.print("Enter Task ID to update: ");
                    int updateId = scanner.nextInt();
                    scanner.nextLine();

                    System.out.print("Enter New Title: ");
                    String newTitle = scanner.nextLine();

                    System.out.print("Enter New Description: ");
                    String newDescription = scanner.nextLine();

                    manager.updateTask(updateId, newTitle, newDescription);
                    break;

                case 4:
                    System.out.print("Enter Task ID to delete: ");
                    int deleteId = scanner.nextInt();
                    manager.deleteTask(deleteId);
                    break;

                case 5:
                    System.out.print("Enter Task ID to mark completed: ");
                    int completeId = scanner.nextInt();
                    manager.markTaskCompleted(completeId);
                    break;

                case 6:
                    System.out.println("Exiting application...");
                    break;
                     default:
                    System.out.println("Invalid choice! Try again.\n");
            }

        } while (choice != 6);

        scanner.close();
    }
}