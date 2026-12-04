
import java.security.SecureRandom;
import java.util.HashMap;

public class OTPManager {

    private static class OTPData {
        String otp;
        long expiryTime;
        int attempts;

        OTPData(String otp, long expiryTime) {
            this.otp = otp;
            this.expiryTime = expiryTime;
            this.attempts = 0;
        }
    }

    private HashMap<String, OTPData> otpStorage;
    private SecureRandom random;

    private static final long OTP_VALIDITY =
            2 * 60 * 1000; // 2 minutes

    private static final int MAX_ATTEMPTS = 3;

    public OTPManager() {
        otpStorage = new HashMap<>();
        random = new SecureRandom();
    }

    // Generate 6-digit OTP
    public void generateOTP(String identifier) {

        int number = 100000 + random.nextInt(900000);
        String otp = String.valueOf(number);

        long expiryTime = System.currentTimeMillis()
                + OTP_VALIDITY;

        otpStorage.put(
                identifier.toLowerCase(),
                new OTPData(otp, expiryTime)
        );

        // Console demo only
        System.out.println("\nOTP generated successfully!");
        System.out.println("DEMO OTP: " + otp);
        System.out.println("OTP will expire in 2 minutes.");
    }

    // Verify OTP
    public boolean verifyOTP(String identifier, String enteredOTP) {

        String key = identifier.toLowerCase();

        OTPData data = otpStorage.get(key);

        if (data == null) {
            System.out.println("Please generate OTP first!");
            return false;
        }

        if (System.currentTimeMillis() > data.expiryTime) {
            otpStorage.remove(key);
            System.out.println("OTP expired! Generate a new OTP.");
            return false;
        }

        if (data.attempts >= MAX_ATTEMPTS) {
            otpStorage.remove(key);
            System.out.println("Maximum OTP attempts exceeded!");
            return false;
        }

        data.attempts++;

        if (data.otp.equals(enteredOTP)) {
            otpStorage.remove(key);
            System.out.println("OTP verified successfully!");
            return true;
        }

        System.out.println("Incorrect OTP!");

        if (data.attempts >= MAX_ATTEMPTS) {
            otpStorage.remove(key);
            System.out.println("Maximum attempts reached!");
        } else {
            System.out.println(
                    "Remaining attempts: "
                    + (MAX_ATTEMPTS - data.attempts)
            );
        }

        return false;
    }
}
