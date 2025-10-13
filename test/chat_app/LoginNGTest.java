/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/EmptyTestNGTest.java to edit this template
 */
package chat_app;

import static org.testng.Assert.*;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

/**
 *
 * @author RC_Student_lab
 */
public class LoginNGTest {
    private static Login login;

    public LoginNGTest() {
    }

    @BeforeClass
    public void setUp() {
        login = new Login();
    }

    @AfterClass
    public static void tearDownClass() throws Exception {
        System.out.println("✅ Finished Login tests.");
    }

    @BeforeMethod
    public void setUpMethod() throws Exception {
         login = new Login(); // fresh object before each test
    }

    @AfterMethod
    public void tearDownMethod() throws Exception {
          login = null; // cleanup
    }

    @Test
    public void testValidUsername() {
        boolean result = login.checkUserName("john_doe");
        assertTrue(result, "Username should be valid when it has '_' and more than 5 characters.");
    }

    @Test
    public void testInvalidUsername() {
        boolean result = login.checkUserName("johndoe"); // No underscore
        assertFalse(result, "Username should be invalid without underscore.");
    }

    @Test
    public void testValidPasswordComplexity() {
        boolean result = login.checkPasswordComplexity("Pass@123");
        assertTrue(result, "Password meets all complexity requirements.");
    }

    @Test
    public void testInvalidPasswordComplexity() {
        boolean result = login.checkPasswordComplexity("password"); // No capital, digit or special char
        assertFalse(result, "Password should fail complexity rules.");
    }

    @Test
    public void testValidCellphoneNumber() {
        boolean result = login.checkCellPhoneNumber("+27841234567");
        assertTrue(result, "SA phone number with +27 and 10 digits should be valid.");
    }

    @Test
    public void testInvalidCellphoneNumber() {
        boolean result = login.checkCellPhoneNumber("0841234567"); // No +27 prefix
        assertFalse(result, "Phone number without international code should be invalid.");
    }

    @Test
    public void testSuccessfulRegistration() {
        String result = login.registerUser("john_doe", "Pass@123", "+27841234567");
        assertTrue(result.contains("successfully"), "Registration should be successful with valid credentials.");
    }

    @Test
    public void testLoginSuccess() {
        login.registerUser("john_doe", "Pass@123", "+27841234567");
        boolean result = login.loginUser("john_doe", "Pass@123");
        assertTrue(result, "Login should be successful with correct credentials.");
    }

    @Test
    public void testLoginFailure() {
        boolean result = login.loginUser("wrong_user", "wrong_pass");
        assertFalse(result, "Login should fail with incorrect details.");
    }

    @Test
    public void testReturnLoginStatus() {
        login.registerUser("test_user", "Pass@123", "+27841239999");
        login.loginUser("test_user", "Pass@123");
        String status = login.returnLoginStatus();
        assertEquals(status, "Login successful", "Should return correct login status message.");
    }
}




  

   