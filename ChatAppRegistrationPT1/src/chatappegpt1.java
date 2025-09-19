import java.util.Scanner;

public class chatappegpt1 {
    public static void chatappegpt1(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Login loginSystem = new Login();

        System.out.println("=== User Registration ===");

        // Input username
        System.out.print("Enter username: ");
        String username = scanner.nextLine();

        // Input password
        System.out.print("Enter password: ");
        String password = scanner.nextLine();

        // Input cell phone number
        System.out.print("Enter South African cell phone number with international code (e.g., +2783xxxxxxx): ");
        String phoneNumber = scanner.nextLine();

        // Register user
        String registrationMessage = loginSystem.registerUser(username, password, phoneNumber);
        System.out.println("\n" + registrationMessage);

        System.out.println("\n=== User Login ===");

        // Login process
        System.out.print("Enter username: ");
        String loginUsername = scanner.nextLine();
        System.out.print("Enter password: ");
        String loginPassword = scanner.nextLine();

        boolean loginResult = loginSystem.loginUser(loginUsername, loginPassword);

        // Example: Using placeholder names, you can modify as needed
        String firstName = "John";
        String lastName = "Doe";

        String loginMessage = loginSystem.returnLoginStatus(loginResult, firstName, lastName);
        System.out.println("\n" + loginMessage);

        scanner.close();
    }
}

    
    
