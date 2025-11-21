/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package chat_app;

/**
 *
 * @author RC_Student_lab
 */
public class Login {
     private String savedUsername;
    private String savedPassword;
    private String savedCell;
    private boolean loggedIn = false;

    public boolean checkUserName(String username) {
        return username.contains("_") && username.length() >= 5;
    }

    public boolean checkPasswordComplexity(String password) {
        boolean hasCapital = password.matches(".*[A-Z].*");
        boolean hasDigit = password.matches(".*[0-9].*");
        boolean hasSpecial = password.matches(".*[@#$%^&+=!].*");
        return hasCapital && hasDigit && hasSpecial && password.length() >= 8;
    }

    public boolean checkCellPhoneNumber(String number) {
        return number.matches("\\+27\\d{9}");
    }

    public String registerUser(String username, String password, String number) {
        if (!checkUserName(username)) return "Username invalid";
        if (!checkPasswordComplexity(password)) return "Password invalid";
        if (!checkCellPhoneNumber(number)) return "Cell number invalid";

        savedUsername = username;
        savedPassword = password;
        savedCell = number;

        return "User registered successfully!";
    }

    public boolean loginUser(String username, String password) {
        if (username.equals(savedUsername) && password.equals(savedPassword)) {
            loggedIn = true;
            return true;
        }
        loggedIn = false;
        return false;
    }

    public String returnLoginStatus() {
        return loggedIn ? "Login successful" : "Login failed";
    }

    public String getSavedCell() {
        return savedCell;
    }
    
}
 
