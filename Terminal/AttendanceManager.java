
import java.util.ArrayList;
import java.time.LocalDate;
import java.time.YearMonth;
import java.time.format.DateTimeParseException;

public class AttendanceManager {

    private ArrayList<Student> students = new ArrayList<>();
    private ArrayList<Attendance> attendanceList = new ArrayList<>();

    // Add Student
    public boolean addStudent(Student student) {
        if (student == null || student.getStudentId() <= 0) {
            System.out.println("Invalid Student ID!");
            return false;
        }

        if (studentExists(student.getStudentId())) {
            System.out.println("Student ID already exists!");
            return false;
        }

        students.add(student);
        System.out.println("Student added successfully!");
        return true;
    }

    // Load Student from file
    public void addStudentFromFile(Student student) {
        if (student != null && !studentExists(student.getStudentId())) {
            students.add(student);
        }
    }

    // Load Attendance from file
    public void addAttendanceFromFile(Attendance attendance) {
        if (attendance != null) {
            attendanceList.add(attendance);
        }
    }

    // Check Student
    public boolean studentExists(int studentId) {
        for (Student student : students) {
            if (student.getStudentId() == studentId) {
                return true;
            }
        }
        return false;
    }

    // Search Student by ID or Name
    public ArrayList<Student> searchStudents(String keyword) {
        ArrayList<Student> results = new ArrayList<>();

        if (keyword == null) return results;

        String search = keyword.trim().toLowerCase();

        for (Student student : students) {
            if (String.valueOf(student.getStudentId()).contains(search)
                    || student.getStudentName().toLowerCase().contains(search)) {
                results.add(student);
            }
        }

        return results;
    }

    // View Students
    public void viewStudents() {
        if (students.isEmpty()) {
            System.out.println("No students found.");
            return;
        }

        System.out.println("\n--- Student List ---");

        for (Student student : students) {
            student.displayInfo();
        }
    }

    // Mark Attendance
    public boolean markAttendance(int studentId, String date, String status) {
        if (!studentExists(studentId)) {
            System.out.println("Student not found!");
            return false;
        }

        if (date == null || date.trim().isEmpty()) {
            System.out.println("Date is required!");
            return false;
        }

        date = date.trim();

        try {
            LocalDate.parse(date);
        } catch (DateTimeParseException e) {
            System.out.println("Invalid date! Use YYYY-MM-DD format.");
            return false;
        }

        if (status == null ||
                !(status.equalsIgnoreCase("Present")
                || status.equalsIgnoreCase("Absent"))) {
            System.out.println("Status must be Present or Absent!");
            return false;
        }

        for (Attendance attendance : attendanceList) {
            if (attendance.getStudentId() == studentId
                    && attendance.getDate().equals(date)) {
                System.out.println("Attendance already marked for this date!");
                return false;
            }
        }

        String finalStatus = status.equalsIgnoreCase("Present")
                ? "Present" : "Absent";

        attendanceList.add(new Attendance(studentId, date, finalStatus));

        System.out.println("Attendance marked successfully!");
        return true;
    }

    // Method Overloading
    public boolean markAttendance(int studentId, String date) {
        return markAttendance(studentId, date, "Present");
    }

    // Get Last Attendance
    public Attendance getLastAttendance() {
        if (attendanceList.isEmpty()) return null;

        return attendanceList.get(attendanceList.size() - 1);
    }

    // View Attendance
    public void viewAttendance() {
        if (attendanceList.isEmpty()) {
            System.out.println("No attendance records found.");
            return;
        }

        System.out.println("\n--- Attendance Records ---");

        for (Attendance attendance : attendanceList) {
            System.out.println(
                "Student ID: " + attendance.getStudentId()
                + ", Date: " + attendance.getDate()
                + ", Status: " + attendance.getStatus()
            );
        }

        System.out.println("\n--- Attendance Summary ---");

        for (Student student : students) {
            int present = 0;
            int absent = 0;

            for (Attendance attendance : attendanceList) {
                if (attendance.getStudentId() == student.getStudentId()) {
                    if (attendance.getStatus().equalsIgnoreCase("Present")) {
                        present++;
                    } else if (attendance.getStatus().equalsIgnoreCase("Absent")) {
                        absent++;
                    }
                }
            }

            int total = present + absent;

            if (total > 0) {
                System.out.println("\nStudent: " + student.getStudentName());
                System.out.println("Student ID: " + student.getStudentId());
                System.out.println("Total Classes: " + total);
                System.out.println("Present: " + present);
                System.out.println("Absent: " + absent);

                System.out.printf("Attendance: %.2f%%\n",
                        present * 100.0 / total);
            }
        }
    }

    // Monthly Attendance Report
    public String getMonthlyReport(String monthText) {
        YearMonth month;

        try {
            month = YearMonth.parse(monthText);
        } catch (Exception e) {
            return "Invalid month. Please use YYYY-MM format.";
        }

        StringBuilder report = new StringBuilder(
                "MONTHLY ATTENDANCE REPORT - " + month + "\n\n");

        boolean found = false;

        for (Student student : students) {
            int present = 0;
            int absent = 0;

            for (Attendance attendance : attendanceList) {
                if (attendance.getStudentId() == student.getStudentId()
                        && attendance.getDate().startsWith(month.toString())) {

                    found = true;

                    if (attendance.getStatus().equalsIgnoreCase("Present")) {
                        present++;
                    } else if (attendance.getStatus().equalsIgnoreCase("Absent")) {
                        absent++;
                    }
                }
            }

            int total = present + absent;

            if (total > 0) {
                double percentage = present * 100.0 / total;

                report.append("Student: ")
                        .append(student.getStudentName())
                        .append(" (ID: ")
                        .append(student.getStudentId())
                        .append(")\nPresent: ")
                        .append(present)
                        .append(" | Absent: ")
                        .append(absent)
                        .append(" | Attendance: ")
                        .append(String.format("%.2f%%", percentage))
                        .append("\n\n");
            }
        }

        if (!found) {
            report.append("No attendance records found for this month.");
        }

        return report.toString();
    }

    // Attendance Analytics
    public String getAttendanceAnalytics() {
        int totalPresent = 0;
        int totalAbsent = 0;

        StringBuilder lowAttendance = new StringBuilder();

        for (Student student : students) {
            int present = 0;
            int absent = 0;

            for (Attendance attendance : attendanceList) {
                if (attendance.getStudentId() == student.getStudentId()) {
                    if (attendance.getStatus().equalsIgnoreCase("Present")) {
                        present++;
                    } else if (attendance.getStatus().equalsIgnoreCase("Absent")) {
                        absent++;
                    }
                }
            }

            totalPresent += present;
            totalAbsent += absent;

            int total = present + absent;

            if (total > 0) {
                double percentage = present * 100.0 / total;

                if (percentage < 75.0) {
                    lowAttendance.append(student.getStudentName())
                            .append(" (ID: ")
                            .append(student.getStudentId())
                            .append(") - ")
                            .append(String.format("%.2f%%", percentage))
                            .append("\n");
                }
            }
        }

        int totalRecords = totalPresent + totalAbsent;

        double average = totalRecords == 0
                ? 0 : totalPresent * 100.0 / totalRecords;

        StringBuilder result = new StringBuilder(
                "ATTENDANCE ANALYTICS\n\n");

        result.append("Total Students: ").append(students.size())
                .append("\nTotal Attendance Records: ").append(totalRecords)
                .append("\nPresent: ").append(totalPresent)
                .append("\nAbsent: ").append(totalAbsent)
                .append("\nOverall Attendance: ")
                .append(String.format("%.2f%%", average))
                .append("\n\nStudents Below 75% Attendance:\n");

        result.append(lowAttendance.length() == 0
                ? "None" : lowAttendance);

        return result.toString();
    }

    // Dashboard Counts
    public int getStudentCount() {
        return students.size();
    }

    public int getAttendanceCount() {
        return attendanceList.size();
    }

    // GUI Methods
    public ArrayList<Student> getStudentsForGUI() {
        return new ArrayList<>(students);
    }

    public ArrayList<Attendance> getAttendanceForGUI() {
        return new ArrayList<>(attendanceList);
    }
}
