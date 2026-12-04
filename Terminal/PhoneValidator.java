
public class PhoneValidator {

    public static boolean isValidPhoneNumber(String phoneNumber) {

        if (phoneNumber == null) {
            return false;
        }

        String pattern = "^01[3-9][0-9]{8}$";

        return phoneNumber.matches(pattern);
    }
}
