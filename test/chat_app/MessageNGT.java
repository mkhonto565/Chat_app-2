/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package chat_app;
import static org.testng.Assert.*;
import org.testng.annotations.Test;

/**
 *
 * @author RC_Student_Lab
 */
public class MessageNGT {
    @Test
    public void testMessageLengthSuccess() {
        String shortMsg = "Hello, this is a short message.";
        String result = Message.validateMessageLength(shortMsg);
        assertEquals(result, "Message ready to send.");
    }

    @Test
    public void testMessageLengthFailure() {
        StringBuilder longMsg = new StringBuilder();
        for (int i = 0; i < 260; i++) {
            longMsg.append("a");
        }
        String result = Message.validateMessageLength(longMsg.toString());
        assertTrue(result.contains("Message exceeds 250 characters"));
    }

    @Test
    public void testRecipientValid() {
        Message msg = new Message(0, "+27841234567", "Test message");
        assertEquals(msg.checkRecipientCell(), 1);
    }

    @Test
    public void testRecipientInvalid() {
        Message msg = new Message(0, "0841234567", "Test message"); // Missing +
        assertEquals(msg.checkRecipientCell(), 0);
    }

    @Test
    public void testMessageHashFormat() {
        Message msg = new Message(0, "+27841234567", "Hi Mike, thanks");
        String hash = msg.createMessageHash();
        String[] parts = hash.split(":");
        assertEquals(parts.length, 3); // Should have 3 parts: firstTwo, msgNum, firstLastWord
        assertEquals(parts[0].length(), 2); // firstTwo digits of ID
        assertEquals(parts[1], "0"); // message number
        assertEquals(parts[2], "HITHANKS"); // first and last words in uppercase
    }
}
  
    

