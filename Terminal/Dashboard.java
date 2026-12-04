
public class Dashboard {

    public static void showDashboard(
            AttendanceManager manager,
            UserManager userManager) {

        System.out.println(
            "\n========== STUDENT ATTENDANCE DASHBOARD =========="
        );

        System.out.println(
            "Total Students: " + manager.getStudentCount()
        );

        System.out.println(
            "Total Attendance Records: "
            + manager.getAttendanceCount()
        );

        System.out.println(
            "Total Registered Users: " + userManager.getUserCount()
        );

        System.out.println(
            "==================================================="
        );
    }
}
