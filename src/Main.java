import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Prompt for the intercepted message
        System.out.print("Enter the intercepted integer: ");
        int message = input.nextInt();

        // Extract first digit
        int numDigits = (int) Math.log10(message); // number of digits - 1
        int firstDigit = message / (int) Math.pow(10, numDigits);

        // Extract last digit
        int lastDigit = message % 10;

        // Extract second digit
        int secondDigit = (message / (int) Math.pow(10, numDigits - 1)) % 10;

        // Extract second-last digit
        int secondLastDigit = (message / 10) % 10;

        // Calculate product of first and last digits
        int product = firstDigit * lastDigit;

        // Calculate sum of second and second-last digits
        int sum = secondDigit + secondLastDigit;

        // Concatenate product and sum as final code
        String finalCode = "" + product + sum;

        // Display result
        System.out.println("The decrypted code is: " + finalCode);

        input.close();
    }
}
