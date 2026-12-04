public class PasswordValidator {

    public static boolean isValidPassword(String password) {

        if (password == null || password.length() < 6) {
            return false;
        }

        boolean hasUppercase = password.matches(".*[A-Z].*");
        boolean hasLowercase = password.matches(".*[a-z].*");
        boolean hasNumber = password.matches(".*[0-9].*");
        boolean hasSymbol = password.matches(".*[^A-Za-z0-9].*");

        return hasUppercase
                && hasLowercase
                && hasNumber
                && hasSymbol;
    }
}