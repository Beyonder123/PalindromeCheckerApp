import java.util.Scanner;
public class PalindromeCheckerApp {

    public static void main(String[] args) {
        //UC1
        String appName = "Palindrome Checker App";
        String version = "Version 1.0";

        System.out.println("========================================");
        System.out.println("        WELCOME TO THE APPLICATION      ");
        System.out.println("========================================");
        System.out.println("Application Name : " + appName);
        System.out.println("Application " + version);
        System.out.println("----------------------------------------");
        System.out.println("System initialized successfully.");
        System.out.println("Proceeding to next use case...");
        System.out.println("========================================");

        // UC2
        String input = "madam";
        boolean isPalindrome = true;

        for (int i = 0; i < input.length() / 2; i++) {
            if (input.charAt(i) != input.charAt(input.length() - 1 - i)) {
                isPalindrome = false;
                break;
            }
        }

        if (isPalindrome) {
            System.out.println("The string \"" + input + "\" is a palindrome.");
        } else {
            System.out.println("The string \"" + input + "\" is not a palindrome.");
        }

        //UC3
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter a string: ");
        String original = scanner.nextLine();

        String reversed = "";

        for (int i = original.length() - 1; i >= 0; i--) {
            reversed = reversed + original.charAt(i);
        }

        if (original.equals(reversed)) {
            System.out.println("Result: The string is a Palindrome");
        } else {
            System.out.println("Result: The string is NOT a Palindrome");
        }

        scanner.close();

    }
}

