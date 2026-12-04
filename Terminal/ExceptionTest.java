import java.util.Scanner;

public class ExceptionTest {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        try {

            System.out.print("Enter Student ID: ");
            int id = input.nextInt();

            System.out.println("Student ID: " + id);

        } catch (Exception e) {

            System.out.println("Invalid input! Please enter a number.");

        }

        input.close();
    }
}