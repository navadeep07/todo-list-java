import java.util.ArrayList;
import java.util.Scanner;

class Task {
    String description;
    boolean completed;

    Task(String description) {
        this.description = description;
        this.completed = false;
    }
}

public class TodoList {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Task> tasks = new ArrayList<>();
        int choice;

        do {
            System.out.println("\n1. Add Task\n2. View Tasks\n3. Mark Complete\n4. Remove Task\n0. Exit");
            System.out.print("Enter choice: ");
            choice = sc.nextInt();
            sc.nextLine(); // consume newline

            switch (choice) {
                case 1 -> {
                    System.out.print("Enter task description: ");
                    String desc = sc.nextLine();
                    tasks.add(new Task(desc));
                    System.out.println("Task added!");
                }
                case 2 -> {
                    System.out.println("Tasks:");
                    for (int i = 0; i < tasks.size(); i++) {
                        Task t = tasks.get(i);
                        System.out.println((i + 1) + ". " + t.description + " [" + (t.completed ? "Done" : "Pending") + "]");
                    }
                }
                case 3 -> {
                    System.out.print("Enter task number to mark complete: ");
                    int num = sc.nextInt();
                    if (num > 0 && num <= tasks.size()) {
                        tasks.get(num - 1).completed = true;
                        System.out.println("Task marked complete!");
                    } else System.out.println("Invalid task number!");
                }
                case 4 -> {
                    System.out.print("Enter task number to remove: ");
                    int num = sc.nextInt();
                    if (num > 0 && num <= tasks.size()) {
                        tasks.remove(num - 1);
                        System.out.println("Task removed!");
                    } else System.out.println("Invalid task number!");
                }
            }
        } while (choice != 0);

        sc.close();
    }
}
