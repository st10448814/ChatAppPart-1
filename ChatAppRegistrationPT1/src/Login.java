
import java.util.regex.Pattern;


public class Login extends Object{
    // Variables to store registered user info
    private String registeredUsername;
    private String registeredPassword;
    private String registeredPhoneNumber;

    public Login(String registeredUsername, String registeredPassword, String registeredPhoneNumber) {
        this.registeredUsername = registeredUsername;
        this.registeredPassword = registeredPassword;
        this.registeredPhoneNumber = registeredPhoneNumber;
    }

    Login() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
    
    

    // Method to check if username contains '_' and is ≤ 5 characters
    public boolean checkUserName(String username) {
        if(username !=null){
        } else {
            return  false;
        }
        return username.contains("_") && username.length() <= 5;
    }

    // Method to check password complexity
    public boolean checkPasswordComplexity(String password) {
        // Password must have at least one capital, one number, one special char, and >=8 chars
        String passwordPattern = "^(?=.*[A-Z])(?=.*\\d)(?=.*[!@#$%^&*()_+\\-=\\[\\]{};':\"\\\\|,.<>/?]).{8,}$";
        return Pattern.matches(passwordPattern, password);
    }

    // Method to check South African cell phone number format with international code
    public boolean checkCellPhoneNumber(String phoneNumber) {
        // AI-assisted regex: ensures +27 followed by 9 digits
        // Reference: OpenAI ChatGPT (2025). Regex for South African phone numbers with international code. 
        String phonePattern = "^\\+27\\d{9}$";
        return Pattern.matches(phonePattern, phoneNumber);
    }

    // Method to register a user
    public String registerUser(String username, String password, String phoneNumber) {
        if (!checkUserName(username)) {
            return "Username is not correctly formatted, please ensure that your username contains an underscore and is no more than five characters in length.";
        }
        if (!checkPasswordComplexity(password)) {
            return "Password is not correctly formatted; please ensure that the password contains at least eight characters, a capital letter, a number, and a special character.";
        }
        if (!checkCellPhoneNumber(phoneNumber)) {
            return "Cell number is incorrectly formatted or does not contain international code.";
        }

        // If all checks pass, store user info
        //persi
        registeredUsername = username;
        registeredPassword = password;
        registeredPhoneNumber = phoneNumber;
        return "Username successfully captured.\nPassword successfully captured.\nCell phone number successfully added.";
    }

    // Method to login user
    public boolean loginUser(String username, String password) {
        if (registeredUsername != null && registeredPassword != null) {
            return registeredUsername.equals(username) && registeredPassword.equals(password);
        }
        return false;
    }

    // Method to return login status message
    public String returnLoginStatus(boolean loginResult, String firstName, String lastName) {
        if (loginResult) {
            return "Welcome " + firstName + " ," + lastName + " it is great to see you again.";
        } else {
            return "Username or password incorrect, please try again.";
        }
    }

}

