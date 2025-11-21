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
    public void testMessageShort() {
        assertEquals(Message.validateMessageLength("Hello"), "Message ready to send.");
    }

    @Test
    public void testMessageTooLong() {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < 260; i++) sb.append("a");
        assertTrue(Message.validateMessageLength(sb.toString()).contains("exceeds"));
    }

    @Test
    public void testRecipientValid() {
        Message msg = new Message(1, "+27841234567", "Hi");
        assertEquals(msg.checkRecipientCell(), 1);
    }

    @Test
    public void testRecipientInvalid() {
        Message msg = new Message(1, "0841234567", "Hi");
        assertEquals(msg.checkRecipientCell(), 0);
    }

    @Test
    public void testMessageHash() {
        Message msg = new Message(0, "+27841234567", "Hello world");
        assertEquals(msg.createMessageHash(), "00:0:HELLOWORLD");
    }
}

  
    

