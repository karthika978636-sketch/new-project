import java.util.HashSet;
import java.util.Scanner;

public class SimpleAttendance {
    public static void main(String[] args) {
        HashSet<String> attendance = new HashSet<>();
        Scanner sc = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n=== Attendance Tracker ===");
            System.out.println("1. Add Student");
            System.out.println("2. Display Attendance");
            System.out.println("3. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            sc.nextLine(); 

            switch (choice) {
                case 1:
                    System.out.print("Enter student name: ");
                    String name = sc.nextLine();
                    if (attendance.add(name)) {
                        System.out.println(name + " added!");
                    } else {
                        System.out.println(name + " is already present.");
                    }
                    break;

                case 2:
                    System.out.println("Attendance List:");
                    for (String student : attendance) {
                        System.out.println("- " + student);
                    }
                    break;

                case 3:
                    System.out.println("Exiting... Thank you!");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 3);

        sc.close();
    }
}
