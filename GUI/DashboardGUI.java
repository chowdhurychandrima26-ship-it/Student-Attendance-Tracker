
import javax.swing.*;
import java.awt.*;

public class DashboardGUI extends JFrame {

    private AttendanceManager manager;
    private FileManager fileManager;
    private UserManager userManager;
    private OTPManager otpManager;

    public DashboardGUI(AttendanceManager manager,
                        FileManager fileManager,
                        UserManager userManager,
                        OTPManager otpManager) {

        this.manager = manager;
        this.fileManager = fileManager;
        this.userManager = userManager;
        this.otpManager = otpManager;

        UITheme.prepare(this,
                "Student Attendance Tracker | Dashboard",
                850, 550);

        JPanel page = UITheme.page();
        page.add(createSidebar(), BorderLayout.WEST);
        page.add(createContent(), BorderLayout.CENTER);

        add(page);
        setVisible(true);
    }

    // Create Sidebar
    private JPanel createSidebar() {

        JPanel sidebar = new JPanel();
        sidebar.setBackground(UITheme.CARD);
        sidebar.setLayout(new BoxLayout(
                sidebar, BoxLayout.Y_AXIS));

        sidebar.setBorder(
                BorderFactory.createEmptyBorder(
                        25, 18, 25, 18));

        sidebar.setPreferredSize(new Dimension(220, 0));

        sidebar.add(UITheme.title("SAT"));
        sidebar.add(UITheme.subtitle("Attendance System"));
        sidebar.add(Box.createVerticalStrut(35));

        addMenuButton(sidebar, "Student Management",
                () -> new StudentGUI(manager, fileManager));

        addMenuButton(sidebar, "Attendance Records",
                () -> new AttendanceGUI(manager, fileManager));

        addMenuButton(sidebar, "Dashboard Summary",
                this::showSummary);

        addMenuButton(sidebar, "Logout",
                this::logout);

        return sidebar;
    }

    // Create Sidebar Button
    private void addMenuButton(JPanel panel,
                               String text,
                               Runnable action) {

        JButton button = UITheme.button(text);

        button.setAlignmentX(Component.LEFT_ALIGNMENT);
        button.setMaximumSize(new Dimension(190, 44));

        button.addActionListener(e -> action.run());

        panel.add(button);
        panel.add(Box.createVerticalStrut(13));
    }

    // Create Dashboard Content
    private JPanel createContent() {

        JPanel content = new JPanel();

        content.setBackground(UITheme.BACKGROUND);
        content.setLayout(
                new BoxLayout(content, BoxLayout.Y_AXIS));

        content.add(UITheme.title("Main Dashboard"));
        content.add(Box.createVerticalStrut(8));

        content.add(UITheme.subtitle(
                "Manage students and track daily attendance in one place."));

        content.add(Box.createVerticalStrut(30));

        content.add(statCard(
                "Total Students", manager.getStudentCount()));

        content.add(Box.createVerticalStrut(15));

        content.add(statCard(
                "Attendance Records", manager.getAttendanceCount()));

        content.add(Box.createVerticalStrut(15));

        content.add(statCard(
                "Registered Users", userManager.getUserCount()));

        return content;
    }

    // Create Statistics Card
    private JPanel statCard(String name, int value) {

        JPanel card = UITheme.card();

        card.setLayout(new BorderLayout());

        card.add(UITheme.subtitle(name), BorderLayout.NORTH);
        card.add(UITheme.title(String.valueOf(value)),
                BorderLayout.CENTER);

        card.setMaximumSize(
                new Dimension(Integer.MAX_VALUE, 95));

        return card;
    }

    // Show Dashboard Summary
    private void showSummary() {

        String message =
                "Total Students: " + manager.getStudentCount()
                + "\nTotal Attendance Records: "
                + manager.getAttendanceCount()
                + "\nRegistered Users: "
                + userManager.getUserCount();

        JOptionPane.showMessageDialog(
                this, message,
                "Dashboard Summary",
                JOptionPane.INFORMATION_MESSAGE);
    }

    // Logout
    private void logout() {

        new LoginGUI(
                manager, fileManager,
                userManager, otpManager);

        dispose();
    }
}
