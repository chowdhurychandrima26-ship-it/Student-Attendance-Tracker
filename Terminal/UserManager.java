
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Scanner;

public class UserManager {

    private ArrayList<User> users = new ArrayList<>();

    public UserManager() {
        loadUsers();
    }

    // Register User
    public boolean registerUser(
            String username, String email,
            String phoneNumber, String password) {

        if (username == null || username.trim().isEmpty()
                || email == null || email.trim().isEmpty()
                || phoneNumber == null || phoneNumber.trim().isEmpty()
                || password == null || password.isEmpty()) {

            System.out.println("All fields are required!");
            return false;
        }

        username = username.trim();
        email = email.trim();
        phoneNumber = phoneNumber.trim();

        if (!EmailValidator.isValidEmail(email)) {
            System.out.println("Invalid email format!");
            return false;
        }

        if (!PhoneValidator.isValidPhoneNumber(phoneNumber)) {
            System.out.println("Invalid Bangladesh phone number!");
            return false;
        }

        if (!PasswordValidator.isValidPassword(password)) {
            System.out.println(
                "Password must contain uppercase, lowercase, "
                + "number, symbol and at least 6 characters."
            );
            return false;
        }

        for (User user : users) {

            if (user.getUsername().equalsIgnoreCase(username)) {
                System.out.println("Username already exists!");
                return false;
            }

            if (user.getEmail().equalsIgnoreCase(email)) {
                System.out.println("Email already registered!");
                return false;
            }

            if (!user.getPhoneNumber().isEmpty()
                    && user.getPhoneNumber().equals(phoneNumber)) {

                System.out.println("Phone number already registered!");
                return false;
            }
        }

        User newUser = new User(
            username, email, phoneNumber, password
        );

        users.add(newUser);

        if (saveUsers()) {
            System.out.println("Registration successful!");
            return true;
        }

        users.remove(newUser);
        System.out.println("Error saving user data.");
        return false;
    }

    // Login with Email or Phone
    public boolean loginUser(String identifier, String password) {

        User user = findUser(identifier);

        return user != null
                && password != null
                && user.getPassword().equals(password);
    }

    // Check Account
    public boolean userExistsByIdentifier(String identifier) {
        return findUser(identifier) != null;
    }

    // Reset Password
    public boolean resetPassword(
            String identifier, String newPassword) {

        if (!PasswordValidator.isValidPassword(newPassword)) {
            System.out.println(
                "Password must contain uppercase, lowercase, "
                + "number, symbol and at least 6 characters."
            );
            return false;
        }

        User user = findUser(identifier);

        if (user == null) {
            System.out.println("Account not found!");
            return false;
        }

        String oldPassword = user.getPassword();
        user.setPassword(newPassword);

        if (saveUsers()) {
            System.out.println("Password reset successfully!");
            return true;
        }

        user.setPassword(oldPassword);
        System.out.println("Could not save new password.");
        return false;
    }

    // Find User by Email or Phone
    private User findUser(String identifier) {

        if (identifier == null || identifier.trim().isEmpty()) {
            return null;
        }

        identifier = identifier.trim();

        for (User user : users) {

            boolean emailMatch =
                user.getEmail().equalsIgnoreCase(identifier);

            boolean phoneMatch =
                !user.getPhoneNumber().isEmpty()
                && user.getPhoneNumber().equals(identifier);

            if (emailMatch || phoneMatch) {
                return user;
            }
        }

        return null;
    }

    // Total Registered Users
    public int getUserCount() {
        return users.size();
    }

    // Save Users
    private boolean saveUsers() {

        try (FileWriter writer = new FileWriter("users.txt")) {

            for (User user : users) {

                writer.write(
                    user.getUsername() + ","
                    + user.getEmail() + ","
                    + user.getPhoneNumber() + ","
                    + user.getPassword() + "\n"
                );
            }

            return true;

        } catch (IOException e) {
            System.out.println("Error saving user data!");
            return false;
        }
    }

    // Load Users
    private void loadUsers() {

        File file = new File("users.txt");

        if (!file.exists()) {
            return;
        }

        try (Scanner reader = new Scanner(file)) {

            while (reader.hasNextLine()) {

                String[] data = reader.nextLine().split(",", -1);

                if (data.length == 4) {

                    users.add(new User(
                        data[0], data[1], data[2], data[3]
                    ));

                } else if (data.length == 3) {

                    users.add(new User(
                        data[0], data[1], data[2]
                    ));
                }
            }

        } catch (IOException e) {
            System.out.println("Error loading user data!");
        }
    }
}
