import javax.swing.*;
import java.awt.*;

public class LoginGUI extends JFrame {

    private AttendanceManager manager;
    private FileManager fileManager;
    private UserManager userManager;
    private OTPManager otpManager;

    public LoginGUI(AttendanceManager manager,
                    FileManager fileManager,
                    UserManager userManager,
                    OTPManager otpManager) {

        this.manager = manager;
        this.fileManager = fileManager;
        this.userManager = userManager;
        this.otpManager = otpManager;

        UITheme.prepare(this,
                "Student Attendance Tracker | Login", 520, 510);

        JPanel page = UITheme.page();
        JPanel card = UITheme.card();

        card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));

        JLabel title = UITheme.title("Welcome Back");
        JLabel sub = UITheme.subtitle("Student Attendance Tracker");

        title.setAlignmentX(Component.CENTER_ALIGNMENT);
        sub.setAlignmentX(Component.CENTER_ALIGNMENT);

        JTextField identifierField = new JTextField();
        JPasswordField passwordField = new JPasswordField();

        styleField(identifierField);
        styleField(passwordField);

        JButton loginButton = UITheme.button("Login");
        JButton registerButton = UITheme.button("Create Account");

        JButton forgotButton = new JButton("Forgot Password?");
        forgotButton.setForeground(new Color(205, 195, 255));
        forgotButton.setBackground(UITheme.CARD);
        forgotButton.setBorderPainted(false);
        forgotButton.setFocusPainted(false);

        card.add(title);
        card.add(Box.createVerticalStrut(5));
        card.add(sub);
        card.add(Box.createVerticalStrut(28));

        card.add(fieldLabel("Email or Phone Number"));
        card.add(identifierField);

        card.add(Box.createVerticalStrut(15));

        card.add(fieldLabel("Password"));
        card.add(passwordField);

        card.add(Box.createVerticalStrut(22));

        card.add(loginButton);
        card.add(Box.createVerticalStrut(10));
        card.add(registerButton);
        card.add(forgotButton);

        page.add(card, BorderLayout.CENTER);
        add(page);

        loginButton.addActionListener(e -> {

            String identifier = identifierField.getText().trim();
            String password =
                    new String(passwordField.getPassword());

            if (userManager.loginUser(identifier, password)) {

                JOptionPane.showMessageDialog(
                        this, "Login Successful!");

                new DashboardGUI(
                        manager, fileManager,
                        userManager, otpManager);

                dispose();

            } else {

                JOptionPane.showMessageDialog(
                        this,
                        "Incorrect email/phone or password!");
            }
        });

        registerButton.addActionListener(e -> registerUser());

        forgotButton.addActionListener(e -> resetPassword());

        setVisible(true);
    }

    private JLabel fieldLabel(String text) {

        JLabel label = new JLabel(text);
        label.setForeground(UITheme.TEXT);
        label.setFont(new Font("Segoe UI", Font.BOLD, 13));
        label.setAlignmentX(Component.LEFT_ALIGNMENT);

        return label;
    }

    private void styleField(JComponent field) {

        field.setMaximumSize(
                new Dimension(Integer.MAX_VALUE, 38));

        field.setFont(new Font("Segoe UI", Font.PLAIN, 15));
    }

    private void registerUser() {

        JTextField username = new JTextField();
        JTextField email = new JTextField();
        JTextField phone = new JTextField();

        JPasswordField password = new JPasswordField();
        JPasswordField confirmPassword = new JPasswordField();

        Object[] fields = {
                "Username:", username,
                "Email:", email,
                "Phone:", phone,
                "Password:", password,
                "Confirm Password:", confirmPassword
        };

        int result = JOptionPane.showConfirmDialog(
                this, fields, "Registration",
                JOptionPane.OK_CANCEL_OPTION);

        if (result != JOptionPane.OK_OPTION) return;

        String pass = new String(password.getPassword());
        String confirm =
                new String(confirmPassword.getPassword());

        if (!pass.equals(confirm)) {

            JOptionPane.showMessageDialog(
                    this, "Passwords do not match!");

            return;
        }

        otpManager.generateOTP(email.getText().trim());

        JOptionPane.showMessageDialog(
                this,
                "Demo OTP is printed in the terminal.");

        String otp = JOptionPane.showInputDialog(
                this, "Enter OTP:");

        if (otp == null) return;

        if (otpManager.verifyOTP(
                email.getText().trim(), otp.trim())) {

            boolean registered = userManager.registerUser(
                    username.getText().trim(),
                    email.getText().trim(),
                    phone.getText().trim(),
                    pass);

            JOptionPane.showMessageDialog(
                    this,
                    registered
                            ? "Registration Successful!"
                            : "Registration failed. Check your information.");

        } else {

            JOptionPane.showMessageDialog(
                    this, "Invalid OTP!");
        }
    }

    private void resetPassword() {

        String identifier = JOptionPane.showInputDialog(
                this, "Enter registered email or phone:");

        if (identifier == null ||
                identifier.trim().isEmpty()) return;

        identifier = identifier.trim();

        if (!userManager.userExistsByIdentifier(identifier)) {

            JOptionPane.showMessageDialog(
                    this, "Account not found!");

            return;
        }

        otpManager.generateOTP(identifier);

        JOptionPane.showMessageDialog(
                this,
                "Demo OTP is printed in the terminal.");

        String otp = JOptionPane.showInputDialog(
                this, "Enter OTP:");

        if (otp == null ||
                !otpManager.verifyOTP(identifier, otp.trim())) {

            JOptionPane.showMessageDialog(
                    this, "OTP verification failed!");

            return;
        }

        JPasswordField newPassword = new JPasswordField();
        JPasswordField confirmPassword = new JPasswordField();

        Object[] fields = {
                "New Password:", newPassword,
                "Confirm Password:", confirmPassword
        };

        int result = JOptionPane.showConfirmDialog(
                this, fields, "Reset Password",
                JOptionPane.OK_CANCEL_OPTION);

        if (result != JOptionPane.OK_OPTION) return;

        String pass1 =
                new String(newPassword.getPassword());

        String pass2 =
                new String(confirmPassword.getPassword());

        if (!pass1.equals(pass2)) {

            JOptionPane.showMessageDialog(
                    this, "Passwords do not match!");

        } else if (userManager.resetPassword(
                identifier, pass1)) {

            JOptionPane.showMessageDialog(
                    this, "Password changed successfully!");

        } else {

            JOptionPane.showMessageDialog(
                    this,
                    "Password reset failed. Password must meet requirements.");
        }
    }
}