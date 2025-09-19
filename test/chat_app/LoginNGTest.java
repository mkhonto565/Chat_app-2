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
     private Login login;
    
    public LoginNGTest() {
    }

    @BeforeClass
    public static void setUpClass() throws Exception {
        System.out.println("🔧 Starting Login tests...");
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
   public void testCheckUserNameValid() {
        assertTrue(login.checkUserName("john_doe"), "Valid username should pass");
    }

   @Test
    public void testCheckUserNameInvalid() {
        assertFalse(login.checkUserName("john"), "Invalid username should fail");
    }

    @Test
    public void testCheckCellPhoneNumberValid() {
        assertTrue(login.checkCellPhoneNumber("+27841234567"), "Valid phone number should pass");
    }

    @Test
    public void testCheckCellPhoneNumberInvalid() {
        assertFalse(login.checkCellPhoneNumber("0841234567"), "Missing +27 should fail");
    }

    @Test
    public void testCheckPasswordComplexityValid() {
        assertTrue(login.checkPasswordComplexity("Pass@123"), "Valid password should pass");
    }

    @Test
    public void testCheckPasswordComplexityInvalid() {
        assertFalse(login.checkPasswordComplexity("password"), "Weak password should fail");
    }

    @Test
    public void testRegisterUserValid() {
        String result = login.registerUser("john_doe", "Pass@123", "+27841234567");
        assertTrue(result.contains("successfully"), "Registration should succeed with valid inputs");
    }

    @Test
    public void testRegisterUserInvalid() {
        String result = login.registerUser("john", "pass123", "0841234567");
        assertTrue(result.contains("❌"), "Registration should fail with invalid inputs");
    }

    @Test
    public void testLoginUserSuccess() {
        login.registerUser("john_doe", "Pass@123", "+27841234567");
        assertTrue(login.loginUser("john_doe", "Pass@123"), "Login should succeed with correct credentials");
    }

    @Test
     void testLoginUserFail() {
        login.registerUser("john_doe", "Pass@123", "+27841234567");
        assertFalse(login.loginUser("john_doe", "wrongpass"), "Login should fail with incorrect password");
    }
}



  

   