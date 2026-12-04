
import java.util.Scanner;

public class MarkAttendance {

    public static void markAttendance(
            Scanner input,
            AttendanceManager manager,
            FileManager fileManager) {

        System.out.println("\n=== Mark Attendance ===");

        System.out.print("Enter Student ID: ");
        int studentId;

        try {
            studentId = Integer.parseInt(input.nextLine().trim());
        } catch (NumberFormatException e) {
            System.out.println("Invalid Student ID!");
            return;
        }

        System.out.print("Enter Date (YYYY-MM-DD): ");
        String date = input.nextLine().trim();

        System.out.print("Enter Status (Present/Absent): ");
        String status = input.nextLine().trim();

        if (manager.markAttendance(studentId, date, status)) {
            fileManager.saveAttendance(
                manager.getLastAttendance()
            );
        }
    }

    // Run this feature separately
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        AttendanceManager manager = new AttendanceManager();
        FileManager fileManager = new FileManager();

        fileManager.loadStudents(manager);
        fileManager.loadAttendance(manager);

        markAttendance(input, manager, fileManager);

        input.close();
    }
}
