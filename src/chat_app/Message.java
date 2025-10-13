/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package chat_app;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Random;
import java.util.Scanner;
/**
 *
 * @author RC_Student_Lab
 */
public final class Message {
    private final String messageID;      // Auto-generated once
    private final int messageNumber;     // Sequence number
    private final String recipient;      // Final - recipient should not change once message is created
    private final String content;              // Can be changed before sending
    private final String messageHash;    // Generated once from ID and content
    private String status;               // SEND / STORE / DISCARD (modifiable)

    // Constructor
    public Message(int messageNumber, String recipient, String content) {
        this.messageID = generateMessageID();
        this.messageNumber = messageNumber;
        this.recipient = recipient;
        this.content = content;
        this.messageHash = createMessageHash();
        this.status = "PENDING";
    }

    // Generate random 10-digit ID
    private String generateMessageID() {
        Random rand = new Random();
        long id = 1000000000L + rand.nextInt(900000000); // ensure 10 digits
        return String.valueOf(id);
    }

    // ✅ Check if Message ID is not more than 10 characters
    public boolean checkMessageID() {
        return messageID.length() == 10;
    }

    // ✅ Validate recipient (+27 or other +XXX country code, max 10 digits after code)
    public int checkRecipientCell() {
        if (recipient.startsWith("+") && recipient.length() <= 14) {
            return 1; // Success
        } else {
            return 0; // Failure
        }
    }

    // ✅ Validate message length
    public static String validateMessageLength(String message) {
        if (message.length() > 250) {
            int excess = message.length() - 250;
            return "Message exceeds 250 characters by " + excess + ", please reduce size.";
        }
        return "Message ready to send.";
    }

    // ✅ Create Message Hash (First two digits of ID + ":" + messageNumber + ":" + FIRSTWORDLASTWORD in upper)
    public String createMessageHash() {
        String firstTwo = messageID.substring(0, 2);
        String[] words = content.trim().split(" ");
        String firstWord = words[0];
        String lastWord = words[words.length - 1];
        return (firstTwo + ":" + messageNumber + ":" + firstWord + lastWord).toUpperCase();
    }

    // ✅ Ask user action
    public String SentMessage(Scanner scanner) {
        System.out.println("Choose: SEND / STORE / DISREGARD");
        String choice = scanner.nextLine().trim().toUpperCase();

        switch (choice) {
            case "SEND":
                status = "SENT";
                return "SEND";
            case "STORE":
                status = "STORED";
                return "STORE";
            case "DISREGARD":
                status = "DISCARDED";
                return "DISREGARD";
            default:
                System.out.println("Invalid option.");
                return "UNKNOWN";
        }
    }

    // ✅ Display Message Info
    public String printMessage() {
        return "Message ID: " + messageID +
               "\nMessage Hash: " + messageHash +
               "\nRecipient: " + recipient +
               "\nMessage: " + content +
               "\nStatus: " + status;
    }

    // ✅ Save message to JSON file in root
    public void storeMessageToJson() {
        try (FileWriter file = new FileWriter("messages.json", true)) {
            file.write("{\"messageID\":\"" + messageID + "\", \"messageHash\":\"" + messageHash +
                    "\", \"recipient\":\"" + recipient + "\", \"content\":\"" + content +
                    "\", \"status\":\"" + status + "\"},\n");
        } catch (IOException e) {
            System.out.println("Error writing to JSON file.");
        }
    }

    // ✅ Return total messages sent — You can extend this if needed
    public static int returnTotalMessages(int size) {
        return size;
    }
}




