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
    public static void main(String[] args) {
       Scanner sc = new Scanner(System.in);
       Login login = new Login();

        System.out.println("=== REGISTER USER ===");
        System.out.print("Enter username: ");
        String u = sc.nextLine();

        System.out.print("Enter password: ");
        String p = sc.nextLine();

        System.out.print("Enter cellphone (+27): ");
        String c = sc.nextLine();

        System.out.println(login.registerUser(u, p, c));

        System.out.println("\n=== LOGIN ===");
        System.out.print("Username: ");
        String lu = sc.nextLine();
        System.out.print("Password: ");
        String lp = sc.nextLine();

        if (!login.loginUser(lu, lp)) {
            System.out.println("Login failed. Exiting...");
            return;
        }

        System.out.println("Login successful.");

        int choice;
        int msgNum = 0;

        do {
            System.out.println("\n=== MAIN MENU ===");
            System.out.println("1. Send Message");
            System.out.println("2. Check Registered Cell Number");
            System.out.println("3. Logout");
            System.out.print("Choose: ");
            choice = sc.nextInt();
            sc.nextLine(); 

            switch (choice) {
                case 1 -> {
                    System.out.print("Enter message: ");
                    String text = sc.nextLine();
                    System.out.println(Message.validateMessageLength(text));

                    Message msg = new Message(msgNum++, login.getSavedCell(), text);

                    if (msg.checkRecipientCell() == 1) {
                        System.out.println("Message sent with hash: " + msg.createMessageHash());
                    } else {
                        System.out.println("Invalid recipient cellphone.");
                    }
               }

                case 2 -> System.out.println("Your registered cell number: " + login.getSavedCell());

                case 3 -> System.out.println("Logged out.");
            }
        } while (choice != 3);
    }
}
    
