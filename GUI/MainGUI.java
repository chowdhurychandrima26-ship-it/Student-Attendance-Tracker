import javax.swing.SwingUtilities;

public class MainGUI {

    public static void main(String[] args) {

        AttendanceManager manager = new AttendanceManager();
        FileManager fileManager = new FileManager();
        UserManager userManager = new UserManager();
        OTPManager otpManager = new OTPManager();

        fileManager.loadStudents(manager);
        fileManager.loadAttendance(manager);

        SwingUtilities.invokeLater(() -> {
            new LoginGUI(manager, fileManager, userManager, otpManager);
        });
    }
}