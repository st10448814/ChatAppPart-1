
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.Test;


public class LogInTest {
   
    private Login loginSystem;

    
    @org.junit.jupiter.api.BeforeEach
    public void setUp() {
        loginSystem = new Login();
    }

    // Username tests
    @Test
    public void testValidUsername() {
        assertTrue(loginSystem.checkUserName("kyl_1"));
    }

    @Test
    public void testInvalidUsername() {
        assertFalse(loginSystem.checkUserName("kyle!!!!!!!"));
    }

    // Password tests
    @Test
    public void testValidPassword() {
        assertTrue(loginSystem.checkPasswordComplexity("Ch&&sec@ke99!"));
    }

    @Test
    public void testInvalidPassword() {
        assertFalse(loginSystem.checkPasswordComplexity("password"));
    }

    // Phone number tests
    @Test
    public void testValidPhoneNumber() {
        assertTrue(loginSystem.checkCellPhoneNumber("+27838968976"));
    }

    @Test
    public void testInvalidPhoneNumber() {
        assertFalse(loginSystem.checkCellPhoneNumber("08966553"));
    }

    // Registration and login tests
    @Test
    public void testRegistrationAndLoginSuccess() {
        loginSystem.registerUser("kyl_1", "Ch&&sec@ke99!", "+27838968976");
        assertTrue(loginSystem.loginUser("kyl_1", "Ch&&sec@ke99!"));
    }

    @Test
    public void testLoginFail() {
        loginSystem.registerUser("kyl_1", "Ch&&sec@ke99!", "+27838968976");
        assertFalse(loginSystem.loginUser("wrong_user", "wrong_pass"));
    }
}



