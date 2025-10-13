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
    private String savedPhone;
    private boolean loginStatus = false;

    // --- Check Username ---
    public boolean checkUserName(String username) {
        return username.contains("_") && username.length() > 5;
    }

    // --- Check Cellphone Number ---
    public boolean checkCellPhoneNumber(String phone) {
        return phone.matches("\\+27\\d{1,10}");
    }

    // --- Check Password Complexity ---
    public boolean checkPasswordComplexity(String password) {
        if (password.length() < 8) return false;

        boolean hasCapital = false, hasNumber = false, hasSpecial = false;

        for (char c : password.toCharArray()) {
            if (Character.isUpperCase(c)) hasCapital = true;
            else if (Character.isDigit(c)) hasNumber = true;
            else if (!Character.isLetterOrDigit(c)) hasSpecial = true;
        }
        return hasCapital && hasNumber && hasSpecial;
    }

    // --- Register User ---
    public String registerUser(String username, String password, String phone) {
        if (!checkUserName(username)) {
            return "❌ Username is not correctly formatted. It must contain '_' and be > 5 characters.";
        }
        if (!checkPasswordComplexity(password)) {
            return "❌ Password is not correctly formatted. Must be 8+ chars, 1 capital, 1 number, 1 special char.";
        }
        if (!checkCellPhoneNumber(phone)) {
            return "❌ Phone number invalid. Must start with +27 and have up to 10 digits.";
        }

        // Save details if all checks pass
        this.savedUsername = username;
        this.savedPassword = password;

        return "✅ User registered successfully!";
    }

    // --- Login User ---
    public boolean loginUser(String username, String password) {
        if (username.equals(savedUsername) && password.equals(savedPassword)) {
            loginStatus = true;
        } else {
            loginStatus = false;
        }
        return loginStatus;
    }

    // --- Return Login Status ---
    public String returnLoginStatus() {
        if (loginStatus) {
            return "✅ Login successful. Welcome " + savedUsername + "!";
        } else {
            return "❌ Login failed. Incorrect username or password.";
        }
    }
}
    

