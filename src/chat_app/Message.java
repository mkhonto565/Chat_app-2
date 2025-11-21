/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package chat_app;

/**
 *
 * @author RC_Student_Lab
 */
public final class Message {
     private final int messageNumber;
    private final String recipient;
    private final String text;

    public Message(int messageNumber, String recipient, String text) {
        this.messageNumber = messageNumber;
        this.recipient = recipient;
        this.text = text;
    }

    public static String validateMessageLength(String message) {
        if (message.length() > 250) {
            return "Message exceeds 250 characters (" + message.length() + ").";
        }
        return "Message ready to send.";
    }

    public int checkRecipientCell() {
        return recipient.matches("\\+27\\d{9}") ? 1 : 0;
    }

    public String createMessageHash() {
        String firstTwo = String.format("%02d", messageNumber).substring(0, 2);

        String[] words = text.split(" ");
        String firstWord = words[0].toUpperCase();
        String lastWord = words[words.length - 1].toUpperCase();
        String joinWords = firstWord + lastWord;

        return firstTwo + ":" + messageNumber + ":" + joinWords;
    }

    @Override
    public String toString() {
        return "To: " + recipient + " | Message: " + text + " | Hash: " + createMessageHash();
    }
}
   






