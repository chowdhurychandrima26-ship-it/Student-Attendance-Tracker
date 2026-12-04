
import java.util.Scanner;

public class StudentRegistration {

    public static void registerStudent(
            Scanner input,
            AttendanceManager manager,
            FileManager fileManager) {

        System.out.println("\n=== Student Registration ===");

        System.out.print("Enter Student ID: ");
        int id;

        try {
            id = Integer.parseInt(input.nextLine().trim());
        } catch (NumberFormatException e) {
            System.out.println("Invalid Student ID!");
            return;
        }

        System.out.print("Enter Student Name: ");
        String name = input.nextLine().trim();

        System.out.print("Enter Department: ");
        String department = input.nextLine().trim();

        System.out.print("Enter Mobile Number: ");
        String mobile = input.nextLine().trim();

        if (name.isEmpty() || department.isEmpty()) {
            System.out.println("Name and department are required!");
            return;
        }

        if (!Student.isValidMobileNumber(mobile)) {
            System.out.println("Invalid Bangladesh mobile number!");
            return;
        }

        Student student = new Student(
            id, name, department, mobile
        );

        if (manager.addStudent(student)) {
            fileManager.saveStudent(student);
            student.displayInfo();
        }
    }

    // Run this feature separately
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        AttendanceManager manager = new AttendanceManager();
        FileManager fileManager = new FileManager();

        fileManager.loadStudents(manager);

        registerStudent(input, manager, fileManager);

        input.close();
    }
}
