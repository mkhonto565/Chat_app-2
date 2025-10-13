/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package chat_app;
import java.util.Scanner;
import javax.swing.JOptionPane;
import java.util.ArrayList;

/**
 *
 * @author RC_Student_lab
 */
public class Chat_App { 
    private static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {

        Login login = new Login();
        System.out.println("========== QuickChat ==========");

        // Registration loop
        while (true) {
            System.out.println("\n=== Account Registration ===");
            System.out.print("Enter username: ");
            String username = scanner.nextLine().trim();
            System.out.print("Enter password: ");
            String password = scanner.nextLine();
            System.out.print("Enter SA phone number (e.g. +27841234567): ");
            String phone = scanner.nextLine().trim();

            String regResult = login.registerUser(username, password, phone);
            System.out.println(regResult);
            if (regResult.contains("successfully")) break;
            System.out.println("Please try registering again.\n");
        }

        // Login attempts
        boolean loggedIn = false;
        for (int attempts = 0; attempts < 3 && !loggedIn; attempts++) {
            System.out.println("\n=== Login ===");
            System.out.print("Enter username: ");
            String u = scanner.nextLine().trim();
            System.out.print("Enter password: ");
            String p = scanner.nextLine();
            loggedIn = login.loginUser(u, p);
            System.out.println(login.returnLoginStatus());
            if (!loggedIn && attempts < 2) System.out.println("Try again.");
        }

        if (!loggedIn) {
            System.out.println("Login failed after 3 attempts. Exiting.");
            return;
        }

        // Welcome message
        System.out.println("\nWelcome to QuickChat.");

        // Ask number of messages
        int messageLimit = 0;
        while (messageLimit <= 0) {
            System.out.print("How many messages do you want to enter? ");
            String line = scanner.nextLine().trim();
            try {
                messageLimit = Integer.parseInt(line);
                if (messageLimit <= 0) System.out.println("Enter a positive number.");
            } catch (NumberFormatException e) {
                System.out.println("Invalid number. Try again.");
            }
        }

        ArrayList<Message> sentMessages = new ArrayList<>();
        ArrayList<Message> storedMessages = new ArrayList<>();
        int messagesEntered = 0;
        int messageCounter = 0;

        // Menu loop
        outer:
        while (true) {
            System.out.println("\n======= MENU =======");
            System.out.println("1) Send Messages");
            System.out.println("2) Show Recently Sent Messages");
            System.out.println("3) Quit");
            System.out.print("Choose an option (1-3): ");
            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1" -> {
                    if (messagesEntered >= messageLimit) {
                        System.out.println("You have reached your allowed number of messages (" + messageLimit + ").");
                        break;
                    }

                    System.out.print("Enter recipient cell number (include + and country code): ");
                    String recipient = scanner.nextLine().trim();
                    Message tmpVal = new Message(0, recipient, "");
                    if (tmpVal.checkRecipientCell() == 0) {
                        System.out.println("Cell phone number is incorrectly formatted or does not contain an international code.");
                        break;
                    } else {
                        System.out.println("Cell phone number successfully captured.");
                    }

                    System.out.print("Enter your message (max 250 characters): ");
                    String content = scanner.nextLine();
                    String lengthValidation = Message.validateMessageLength(content);
                    if (!lengthValidation.equals("Message ready to send.")) {
                        System.out.println(lengthValidation);
                        // Allow user to correct or proceed based on your design
                    }

                    Message msg = new Message(messageCounter, recipient, content);
                    if (!msg.checkMessageID()) {
                        System.out.println("Generated Message ID is invalid.");
                        break;
                    }

                    String action = msg.SentMessage(scanner);
                    switch (action) {
                        case "SEND" -> {
                            sentMessages.add(msg);
                            messagesEntered++;
                            messageCounter++;
                            System.out.println("Message sent.");
                            JOptionPane.showMessageDialog(null, msg.printMessage(), "Message Sent", JOptionPane.INFORMATION_MESSAGE);
                        }
                        case "DISREGARD" -> {
                            messagesEntered++;
                            messageCounter++;
                            System.out.println("Message discarded.");
                        }
                        case "STORE" -> {
                            storedMessages.add(msg);
                            messagesEntered++;
                            messageCounter++;
                            System.out.println("Message stored for later.");
                            msg.storeMessageToJson();
                            System.out.println("Stored to JSON file.");
                        }
                        default -> System.out.println("Unknown action.");
                    }
                }


                case "2" -> System.out.println("Coming Soon.");

                case "3" -> {
                    System.out.println("Quitting QuickChat. Goodbye!");
                    break outer;
                }

                default -> System.out.println("Invalid choice. Please select 1, 2, or 3.");
            }

            if (messagesEntered >= messageLimit) {
                System.out.println("\nYou have entered the maximum number of messages (" + messageLimit + "). You may quit or view options.");
            }
        }

        // After quitting
        System.out.println("\nTotal messages composed: " + messagesEntered);
        System.out.println("Total messages actually sent: " + sentMessages.size());

        if (!sentMessages.isEmpty()) {
            System.out.println("\n=== Sent Messages ===");
            for (Message m : sentMessages) System.out.println(m.printMessage());
        }

        System.out.println("Application ended.");
    }
}
   
