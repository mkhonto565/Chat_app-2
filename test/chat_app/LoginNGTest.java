/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/EmptyTestNGTest.java to edit this template
 */
package chat_app;
import static org.testng.Assert.*;
import org.testng.annotations.*;


/**
 *
 * @author RC_Student_lab
 */
public class LoginNGTest {
    private Login login;

    @BeforeMethod
    public void setUp() {
        login = new Login();
    }

    @Test
    public void testValidUsername() {
        assertTrue(login.checkUserName("john_doe"));
    }

    @Test
    public void testInvalidUsername() {
        assertFalse(login.checkUserName("john"));
    }

    @Test
    public void testValidPassword() {
        assertTrue(login.checkPasswordComplexity("Test@123"));
    }

    @Test
    public void testInvalidPassword() {
        assertFalse(login.checkPasswordComplexity("weak"));
    }

    @Test
    public void testValidCell() {
        assertTrue(login.checkCellPhoneNumber("+27841234567"));
    }

    @Test
    public void testInvalidCell() {
        assertFalse(login.checkCellPhoneNumber("0845678912"));
    }

    @Test
    public void testLoginSuccess() {
        login.registerUser("a_bcd", "Test@123", "+27841234567");
        assertTrue(login.loginUser("a_bcd", "Test@123"));
    }

    @Test
    public void testLoginFail() {
        login.registerUser("a_bcd", "Test@123", "+27841234567");
        assertFalse(login.loginUser("wrong", "Test@123"));
    }
}





  

   