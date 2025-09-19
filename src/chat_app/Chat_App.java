/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package chat_app;
import java.util.Scanner;

/**
 *
 * @author RC_Student_lab
 */
public class Chat_App {
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
          Login login = new Login();
        String registrationResult;

        // --- Registration Loop ---
        while (true) {
            System.out.println("=== Account Registration ===");
            System.out.print("Enter username: ");
            String username = scanner.nextLine();
            System.out.print("Enter password: ");
            String password = scanner.nextLine();
            System.out.print("Enter SA phone number (+27xxxxxxxxx): ");
            String phone = scanner.nextLine();

            registrationResult = login.registerUser(username, password, phone);
            System.out.println(registrationResult);

            if (registrationResult.contains("successfully")) {
                break; // Exit loop when registration is successful
            }
            System.out.println("⚠️ Please try again.\n");
        }

        // --- Login ---
        System.out.println("\n=== Login ===");
        System.out.print("Enter username: ");
        String loginUser = scanner.nextLine();
        System.out.print("Enter password: ");
        String loginPass = scanner.nextLine();

        login.loginUser(loginUser, loginPass);
        System.out.println(login.returnLoginStatus());
        // TODO code application logic here
    }
    
}


