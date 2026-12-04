
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.time.LocalDate;

public class AttendanceGUI extends JFrame {

    private AttendanceManager manager;
    private FileManager fileManager;
    private DefaultTableModel tableModel;

    public AttendanceGUI(AttendanceManager manager,
                         FileManager fileManager) {

        this.manager = manager;
        this.fileManager = fileManager;

        UITheme.prepare(this, "Attendance Management", 850, 500);

        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JPanel page = UITheme.page();

        JLabel heading = UITheme.title("Attendance Management");

        JLabel sub = UITheme.subtitle(
                "Mark attendance and view attendance reports.");

        JPanel top = new JPanel(new GridLayout(2, 1, 3, 3));

        top.setBackground(UITheme.BACKGROUND);

        top.add(heading);
        top.add(sub);

        tableModel = new DefaultTableModel(
                new String[]{"Student ID", "Date", "Status"}, 0) {

            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        JTable table = new JTable(tableModel);
        UITheme.styleTable(table);

        refreshTable();

        JButton markButton = UITheme.button("Mark Attendance");
        JButton refreshButton = UITheme.button("Refresh");

        JButton monthlyButton =
                UITheme.button("Monthly Report");

        JButton analyticsButton =
                UITheme.button("Attendance Analytics");

        JButton closeButton = UITheme.button("Close");

        JPanel buttons = new JPanel(
                new FlowLayout(FlowLayout.RIGHT, 7, 0));

        buttons.setBackground(UITheme.BACKGROUND);

        buttons.add(markButton);
        buttons.add(refreshButton);
        buttons.add(monthlyButton);
        buttons.add(analyticsButton);
        buttons.add(closeButton);

        page.add(top, BorderLayout.NORTH);

        page.add(
                new JScrollPane(table),
                BorderLayout.CENTER);

        page.add(buttons, BorderLayout.SOUTH);

        add(page);

        markButton.addActionListener(e -> markAttendance());

        refreshButton.addActionListener(e -> refreshTable());

        monthlyButton.addActionListener(e -> showMonthlyReport());

        analyticsButton.addActionListener(e -> showAnalytics());

        closeButton.addActionListener(e -> dispose());

        setVisible(true);
    }

    // Mark Attendance
    private void markAttendance() {

        JTextField idField = new JTextField();

        JTextField dateField =
                new JTextField(LocalDate.now().toString());

        JComboBox<String> statusBox =
                new JComboBox<>(
                        new String[]{"Present", "Absent"});

        Object[] fields = {
                "Student ID:", idField,
                "Date (YYYY-MM-DD):", dateField,
                "Status:", statusBox
        };

        int result = JOptionPane.showConfirmDialog(
                this, fields, "Mark Attendance",
                JOptionPane.OK_CANCEL_OPTION);

        if (result != JOptionPane.OK_OPTION) return;

        try {
            int id = Integer.parseInt(
                    idField.getText().trim());

            String date = dateField.getText().trim();

            String status =
                    (String) statusBox.getSelectedItem();

            if (manager.markAttendance(id, date, status)) {

                fileManager.saveAttendance(
                        manager.getLastAttendance());

                refreshTable();

                JOptionPane.showMessageDialog(
                        this, "Attendance saved successfully!");

            } else {
                JOptionPane.showMessageDialog(
                        this,
                        "Attendance failed! Check Student ID, date or duplicate record.");
            }

        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(
                    this, "Student ID must be a number!");
        }
    }

    // Refresh Attendance Table
    private void refreshTable() {

        tableModel.setRowCount(0);

        for (Attendance attendance :
                manager.getAttendanceForGUI()) {

            tableModel.addRow(new Object[]{
                    attendance.getStudentId(),
                    attendance.getDate(),
                    attendance.getStatus()
            });
        }
    }

    // Monthly Attendance Report
    private void showMonthlyReport() {

        String month = JOptionPane.showInputDialog(
                this,
                "Enter month (YYYY-MM):",
                LocalDate.now().toString().substring(0, 7));

        if (month == null) return;

        showReport(
                manager.getMonthlyReport(month.trim()),
                "Monthly Attendance Report");
    }

    // Attendance Analytics
    private void showAnalytics() {

        showReport(
                manager.getAttendanceAnalytics(),
                "Attendance Analytics");
    }

    // Display Report
    private void showReport(String report, String title) {

        JTextArea textArea = new JTextArea(report, 18, 42);

        textArea.setEditable(false);

        textArea.setFont(
                new Font("Segoe UI", Font.PLAIN, 14));

        JOptionPane.showMessageDialog(
                this,
                new JScrollPane(textArea),
                title,
                JOptionPane.INFORMATION_MESSAGE);
    }
}
