public class PalindromeCheckerApp {

    public static void main(String[] args) {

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

    }
}

