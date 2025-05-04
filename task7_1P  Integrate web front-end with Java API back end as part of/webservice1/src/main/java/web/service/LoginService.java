package web.service;// Declares the package name

public class LoginService { // Defines a class named LoginService

    // Static method to validate login credentials
    public static boolean login(String username, String password, String dob) {
    	// Check if any of the inputs are null or empty (after trimming)
        if (isEmpty(username) || isEmpty(password) || isEmpty(dob)) {
            return false; // Return false if any input is invalid
        }

        // Trim whitespace from inputs to ensure accurate comparison
        username = username.trim();
        password = password.trim();
        dob = dob.trim();

        // Check if all credentials match hardcoded values
        // Accepts either "24-06-1992" or "1992-06-24" as valid date formats for dob
        return "cher".equals(username) &&
               "cher_pass".equals(password) &&
               ("24-06-1992".equals(dob) || "1992-06-24".equals(dob));
    }

    // Helper method to check if a string is null or empty after trimming
    private static boolean isEmpty(String str) {
        return str == null || str.trim().isEmpty();
    }
}