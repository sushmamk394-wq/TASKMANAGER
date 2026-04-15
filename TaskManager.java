package TASKMANAGER;
import java.util.ArrayList;
import java.util.Scanner;

public class TaskManager {
    public static void main(String[] args) {
        // Initialize the ArrayList to store Strings
        ArrayList<String> tasks = new ArrayList<>();
        Scanner scanner = new Scanner(System.in);
        boolean running = true;

        System.out.println("--- Welcome to Task Manager-----");

        while (running) {
            System.out.println("\n1. Add Task | 2. View Tasks | 3. Remove Task | 4. Exit");
            System.out.print("Choose an option: ");
            int choice = scanner.nextInt();
            scanner.nextLine(); // Clear the buffer

            switch (choice) {
                case 1:
                    System.out.print("Enter the task: ");
                    String newTask = scanner.nextLine();
                    tasks.add(newTask); // Adding to the list
                    System.out.println("Task added!");
                    break;

                case 2:
                    System.out.println("\nYour Current Tasks:");
                    if (tasks.isEmpty()) {
                        System.out.println("List is empty.");
                    } else {
                        for (int i = 0; i < tasks.size(); i++) {
                            System.out.println((i + 1) + ". " + tasks.get(i));
                        }
                    }
                    break;

                case 3:
                    System.out.print("Enter task number to remove: ");
                    int taskNum = scanner.nextInt();
                    if (taskNum > 0 && taskNum <= tasks.size()) {
                        tasks.remove(taskNum - 1); // Removing by index
                        System.out.println("Task removed!");
                    } else {
                        System.out.println("Invalid number.");
                    }
                    break;

                case 4:
                    running = false;
                    break;

                default:
                    System.out.println("Try again.");
            }
        }
        scanner.close();
        System.out.println("Goodbye!");
    }
}