import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

public class FileManager {

    // Save student data
    public void saveStudent(Student student) {

        try (FileWriter writer = new FileWriter("students.txt", true)) {

            writer.write(
                student.getStudentId() + ","
                + student.getStudentName() + ","
                + student.getDepartment() + ","
                + student.getMobileNumber() + "\n"
            );

            System.out.println("Student data saved successfully!");

        } catch (IOException e) {
            System.out.println("Error saving student data!");
        }
    }

    // Load student data
    public void loadStudents(AttendanceManager manager) {

        File file = new File("students.txt");

        if (!file.exists()) {
            return;
        }

        try (Scanner reader = new Scanner(file)) {

            while (reader.hasNextLine()) {

                String line = reader.nextLine();
                String[] data = line.split(",", -1);

                if (data.length >= 2) {
                    try {
                        int id = Integer.parseInt(data[0]);
                        String name = data[1];

                        String department = "Not specified";
                        String mobile = "";

                        if (data.length >= 3) {
                            department = data[2];
                        }

                        if (data.length >= 4) {
                            mobile = data[3];
                        }

                        if (!manager.studentExists(id)) {
                            Student student = new Student(
                                id, name, department, mobile
                            );

                            manager.addStudentFromFile(student);
                        }

                    } catch (NumberFormatException e) {
                        System.out.println("Invalid student record skipped.");
                    }
                }
            }

        } catch (IOException e) {
            System.out.println("Could not load student data!");
        }
    }

    // Save attendance
    public void saveAttendance(Attendance attendance) {

        if (attendance == null) {
            return;
        }

        try (FileWriter writer =
                new FileWriter("attendance.txt", true)) {

            writer.write(
                attendance.getStudentId() + ","
                + attendance.getDate() + ","
                + attendance.getStatus() + "\n"
            );

            System.out.println("Attendance saved successfully!");

        } catch (IOException e) {
            System.out.println("Error saving attendance!");
        }
    }

    // Load attendance
    public void loadAttendance(AttendanceManager manager) {

        File file = new File("attendance.txt");

        if (!file.exists()) {
            return;
        }

        try (Scanner reader = new Scanner(file)) {

            while (reader.hasNextLine()) {

                String line = reader.nextLine();
                String[] data = line.split(",", 3);

                if (data.length == 3) {
                    try {
                        int studentId = Integer.parseInt(data[0]);

                        Attendance attendance = new Attendance(
                            studentId, data[1], data[2]
                        );

                        manager.addAttendanceFromFile(attendance);

                    } catch (NumberFormatException e) {
                        System.out.println("Invalid attendance record skipped.");
                    }
                }
            }

        } catch (IOException e) {
            System.out.println("Could not load attendance data!");
        }
    }
}