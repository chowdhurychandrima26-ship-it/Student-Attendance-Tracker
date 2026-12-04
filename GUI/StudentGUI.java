
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.ArrayList;

public class StudentGUI extends JFrame {

    private AttendanceManager manager;
    private FileManager fileManager;
    private DefaultTableModel tableModel;
    private JTextField searchField;

    public StudentGUI(AttendanceManager manager,
                      FileManager fileManager) {

        this.manager = manager;
        this.fileManager = fileManager;

        UITheme.prepare(this, "Student Management", 780, 500);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JPanel page = UITheme.page();

        page.add(createHeader(), BorderLayout.NORTH);
        page.add(createStudentTable(), BorderLayout.CENTER);
        page.add(createButtons(), BorderLayout.SOUTH);

        add(page);
        setVisible(true);
    }

    // Create Heading and Search Section
    private JPanel createHeader() {

        JPanel header = new JPanel(new BorderLayout(5, 10));
        header.setBackground(UITheme.BACKGROUND);

        JPanel titles = new JPanel(new GridLayout(2, 1, 3, 3));
        titles.setBackground(UITheme.BACKGROUND);

        titles.add(UITheme.title("Student Management"));
        titles.add(UITheme.subtitle(
                "Add, search and view student information."));

        searchField = new JTextField(18);

        JButton searchButton = UITheme.button("Search");
        JButton showAllButton = UITheme.button("Show All");

        JPanel searchPanel =
                new JPanel(new FlowLayout(FlowLayout.LEFT));

        searchPanel.setBackground(UITheme.BACKGROUND);

        searchPanel.add(new JLabel("Search by ID or Name:"));
        searchPanel.add(searchField);
        searchPanel.add(searchButton);
        searchPanel.add(showAllButton);

        searchButton.addActionListener(e -> searchStudents());

        searchField.addActionListener(e -> searchStudents());

        showAllButton.addActionListener(e -> {
            searchField.setText("");
            refreshTable();
        });

        header.add(titles, BorderLayout.NORTH);
        header.add(searchPanel, BorderLayout.SOUTH);

        return header;
    }

    // Create Student Table
    private JScrollPane createStudentTable() {

        tableModel = new DefaultTableModel(
                new String[]{"ID", "Name", "Department", "Mobile"}, 0) {

            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        JTable table = new JTable(tableModel);
        UITheme.styleTable(table);

        refreshTable();

        return new JScrollPane(table);
    }

    // Create Action Buttons
    private JPanel createButtons() {

        JPanel buttons =
                new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 0));

        buttons.setBackground(UITheme.BACKGROUND);

        JButton addButton = UITheme.button("Add Student");
        JButton refreshButton = UITheme.button("Refresh");
        JButton closeButton = UITheme.button("Close");

        addButton.addActionListener(e -> addStudent());
        refreshButton.addActionListener(e -> refreshTable());
        closeButton.addActionListener(e -> dispose());

        buttons.add(addButton);
        buttons.add(refreshButton);
        buttons.add(closeButton);

        return buttons;
    }

    // Add New Student
    private void addStudent() {

        JTextField idField = new JTextField();
        JTextField nameField = new JTextField();
        JTextField departmentField = new JTextField();
        JTextField mobileField = new JTextField();

        Object[] fields = {
                "Student ID:", idField,
                "Name:", nameField,
                "Department:", departmentField,
                "Mobile Number:", mobileField
        };

        int choice = JOptionPane.showConfirmDialog(
                this, fields, "Add Student",
                JOptionPane.OK_CANCEL_OPTION);

        if (choice != JOptionPane.OK_OPTION) return;

        try {

            int id = Integer.parseInt(idField.getText().trim());

            String name = nameField.getText().trim();
            String department = departmentField.getText().trim();
            String mobile = mobileField.getText().trim();

            if (name.isEmpty() || department.isEmpty()) {

                JOptionPane.showMessageDialog(
                        this, "Name and Department are required!");

                return;
            }

            if (!Student.isValidMobileNumber(mobile)) {

                JOptionPane.showMessageDialog(
                        this,
                        "Enter a valid Bangladesh mobile number!");

                return;
            }

            Student student = new Student(
                    id, name, department, mobile);

            if (manager.addStudent(student)) {

                fileManager.saveStudent(student);
                refreshTable();

                JOptionPane.showMessageDialog(
                        this, "Student added successfully!");

            } else {

                JOptionPane.showMessageDialog(
                        this,
                        "Student ID already exists or is invalid!");
            }

        } catch (NumberFormatException e) {

            JOptionPane.showMessageDialog(
                    this, "Student ID must be a number!");
        }
    }

    // Search Student by ID or Name
    private void searchStudents() {

        String keyword = searchField.getText().trim();

        if (keyword.isEmpty()) {
            refreshTable();
            return;
        }

        tableModel.setRowCount(0);

        ArrayList<Student> results =
                manager.searchStudents(keyword);

        for (Student student : results) {
            addStudentRow(student);
        }

        if (results.isEmpty()) {

            JOptionPane.showMessageDialog(
                    this, "No matching student found.");
        }
    }

    // Refresh Student Table
    private void refreshTable() {

        tableModel.setRowCount(0);

        for (Student student : manager.getStudentsForGUI()) {
            addStudentRow(student);
        }
    }

    // Add Student Information to Table
    private void addStudentRow(Student student) {

        tableModel.addRow(new Object[]{
                student.getStudentId(),
                student.getStudentName(),
                student.getDepartment(),
                student.getMobileNumber()
        });
    }
}
