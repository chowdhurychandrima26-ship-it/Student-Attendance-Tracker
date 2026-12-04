
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        UserManager userManager = new UserManager();
        OTPManager otpManager = new OTPManager();
        AttendanceManager manager = new AttendanceManager();
        FileManager fileManager = new FileManager();

        fileManager.loadStudents(manager);
        fileManager.loadAttendance(manager);

        while (true) {

            System.out.println("\n===== Student Attendance Tracker =====");
            System.out.println("1. Register");
            System.out.println("2. Login");
            System.out.println("3. Forgot Password");
            System.out.println("4. Exit");

            int choice = readInt(input, "Enter your choice: ");

            switch (choice) {

                case 1:
                    System.out.print("Enter Username: ");
                    String username = input.nextLine().trim();

                    System.out.print("Enter Email: ");
                    String email = input.nextLine().trim();

                    System.out.print("Enter Phone Number: ");
                    String phone = input.nextLine().trim();

                    System.out.print("Enter Password: ");
                    String password = input.nextLine();

                    System.out.print("Confirm Password: ");
                    String confirmPassword = input.nextLine();

                    if (!password.equals(confirmPassword)) {
                        System.out.println("Passwords do not match!");
                        break;
                    }

                    otpManager.generateOTP(email);

                    System.out.print("Enter OTP: ");
                    String otp = input.nextLine().trim();

                    if (otpManager.verifyOTP(email, otp)) {
                        userManager.registerUser(
                            username, email, phone, password
                        );
                    } else {
                        System.out.println("OTP verification failed!");
                    }
                    break;

                case 2:
                    System.out.print("Enter Email or Phone Number: ");
                    String identifier = input.nextLine().trim();

                    System.out.print("Enter Password: ");
                    String loginPassword = input.nextLine();

                    if (userManager.loginUser(identifier, loginPassword)) {

                        System.out.println("Login successful!");

                        attendanceMenu(
                            input, manager, fileManager, userManager
                        );

                    } else {
                        System.out.println(
                            "Invalid email/phone number or password."
                        );
                    }
                    break;

                case 3:
                    System.out.print(
                        "Enter Registered Email or Phone Number: "
                    );

                    String resetIdentifier = input.nextLine().trim();

                    if (!userManager.userExistsByIdentifier(resetIdentifier)) {
                        System.out.println("Account not found!");
                        break;
                    }

                    otpManager.generateOTP(resetIdentifier);

                    System.out.print("Enter OTP: ");
                    String resetOTP = input.nextLine().trim();

                    if (otpManager.verifyOTP(resetIdentifier, resetOTP)) {

                        System.out.print("Enter New Password: ");
                        String newPassword = input.nextLine();

                        System.out.print("Confirm New Password: ");
                        String confirmPasswordReset = input.nextLine();

                        if (newPassword.equals(confirmPasswordReset)) {
                            userManager.resetPassword(
                                resetIdentifier, newPassword
                            );
                        } else {
                            System.out.println("Passwords do not match!");
                        }

                    } else {
                        System.out.println("OTP verification failed!");
                    }
                    break;

                case 4:
                    System.out.println("Thank you for using Student Attendance Tracker!");
                    input.close();
                    return;

                default:
                    System.out.println("Invalid choice!");
            }
        }
    }

    private static void attendanceMenu(
            Scanner input,
            AttendanceManager manager,
            FileManager fileManager,
            UserManager userManager) {

        while (true) {

            System.out.println("\n--- Attendance Menu ---");
            System.out.println("1. Add Student");
            System.out.println("2. View Students");
            System.out.println("3. Mark Attendance");
            System.out.println("4. View Attendance");
            System.out.println("5. View Dashboard");
            System.out.println("6. Logout");

            int choice = readInt(input, "Enter your choice: ");

            switch (choice) {

                case 1:
                    StudentRegistration.registerStudent(
                        input, manager, fileManager
                    );
                    break;

                case 2:
                    manager.viewStudents();
                    break;

                case 3:
                    MarkAttendance.markAttendance(
                        input, manager, fileManager
                    );
                    break;

                case 4:
                    manager.viewAttendance();
                    break;

                case 5:
                    Dashboard.showDashboard(manager, userManager);
                    break;

                case 6:
                    System.out.println("Logged out successfully!");
                    return;

                default:
                    System.out.println("Invalid choice!");
            }
        }
    }

    private static int readInt(Scanner input, String message) {

        while (true) {

            System.out.print(message);

            try {
                return Integer.parseInt(input.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number!");
            }
        }
    }
}
