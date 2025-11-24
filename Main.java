package task_manager;

import java.util.*;

public class Main {
	
	public static void main(String[] args) {
        TaskManager manager = new TaskManager();
        Scanner scanner = new Scanner(System.in);

        boolean running = true;

        while (running) {
            printMenu();
            System.out.print("Choose an option: ");
            
            int choice;
            try {
                choice = Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a number.\n");
                continue;
            }

            switch (choice) {
                case 1:
                    addTaskFlow(manager, scanner);
                    break;
                case 2:
                    deleteTaskFlow(manager, scanner);
                    break;
                case 3:
                    completeTaskFlow(manager, scanner);
                    break;
                case 4:
                    listAllTasksFlow(manager);
                    break;
                case 5:
                    listCompletedTasksFlow(manager);
                    break;
                case 6:
                    searchTasksFlow(manager, scanner);
                    break;
                case 7:
                    running = false;
                    System.out.println("Exiting Task Manager. Goodbye!");
                    break;
                default:
                    System.out.println("Invalid choice. Please try again.\n");
            }
        }

        scanner.close();
    }

    private static void printMenu() {
        System.out.println("=== Task Manager ===");
        System.out.println("1) Add task");
        System.out.println("2) Delete task");
        System.out.println("3) Mark task as completed");
        System.out.println("4) View all tasks");
        System.out.println("5) View completed tasks");
        System.out.println("6) Search tasks");
        System.out.println("7) Exit");
    }

    private static void addTaskFlow(TaskManager manager, Scanner scanner) {
        System.out.print("Enter task title: ");
        String title = scanner.nextLine().trim();
        System.out.print("Enter task description: ");
        String description = scanner.nextLine().trim();

        if (title.isEmpty()) {
            System.out.println("Title cannot be empty.\n");
            return;
        }

        Task task = manager.addTask(title, description);
        System.out.println("Task added: " + task + "\n");
    }

    private static void deleteTaskFlow(TaskManager manager, Scanner scanner) {
        System.out.print("Enter task ID to delete: ");
        String input = scanner.nextLine();
        try {
            int id = Integer.parseInt(input);
            boolean deleted = manager.deleteTask(id);
            if (deleted) {
                System.out.println("Task " + id + " deleted.\n");
            } else {
                System.out.println("Task with ID " + id + " not found.\n");
            }
        } catch (NumberFormatException e) {
            System.out.println("Invalid ID.\n");
        }
    }

    private static void completeTaskFlow(TaskManager manager, Scanner scanner) {
        System.out.print("Enter task ID to mark as completed: ");
        String input = scanner.nextLine();
        try {
            int id = Integer.parseInt(input);
            boolean updated = manager.markTaskCompleted(id);
            if (updated) {
                System.out.println("Task " + id + " marked as completed.\n");
            } else {
                System.out.println("Task with ID " + id + " not found.\n");
            }
        } catch (NumberFormatException e) {
            System.out.println("Invalid ID.\n");
        }
    }

    private static void listAllTasksFlow(TaskManager manager) {
        List<Task> tasks = manager.getAllTasks();
        if (tasks.isEmpty()) {
            System.out.println("No tasks found.\n");
            return;
        }
        System.out.println("All tasks:");
        for (Task t : tasks) {
            System.out.println(t);
        }
        System.out.println();
    }

    private static void listCompletedTasksFlow(TaskManager manager) {
        List<Task> tasks = manager.getCompletedTasks();
        if (tasks.isEmpty()) {
            System.out.println("No completed tasks.\n");
            return;
        }
        System.out.println("Completed tasks:");
        for (Task t : tasks) {
            System.out.println(t);
        }
        System.out.println();
    }

    private static void searchTasksFlow(TaskManager manager, Scanner scanner) {
        System.out.print("Enter keyword to search: ");
        String keyword = scanner.nextLine().trim();
        List<Task> results = manager.searchTasks(keyword);
        if (results.isEmpty()) {
            System.out.println("No tasks matched your search.\n");
            return;
        }
        System.out.println("Search results:");
        for (Task t : results) {
            System.out.println(t);
        }
        System.out.println();
    }

}
