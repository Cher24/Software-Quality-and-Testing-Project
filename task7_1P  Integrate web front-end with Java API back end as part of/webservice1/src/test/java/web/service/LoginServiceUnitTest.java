package web.service; // This is part of the 'web.service' package

//Importing JUnit's Test annotation and assertion methods
import org.junit.Test;
import static org.junit.Assert.*;

//This is a unit test class for testing the LoginService class
public class LoginServiceUnitTest {

	 // Test case: All credentials are correct, login should succeed
	 @Test
	    public void testLoginSuccess() {
	        assertTrue(LoginService.login("cher", "cher_pass", "1992-06-24"));
	    }

	    // Test case: Password is incorrect, login should fail
	    @Test
	    public void testIncorrectPassword() {
	        assertFalse(LoginService.login("cher", "wrong_pass", "1992-06-24"));
	    }

	    // Test case: Username is incorrect, login should fail
	    @Test
	    public void testIncorrectUsername() {
	        assertFalse(LoginService.login("wrong_user", "cher_pass", "1992-06-24"));
	    }

	    // Test case: Date of Birth is incorrect, login should fail
	    @Test
	    public void testIncorrectDOB() {
	        assertFalse(LoginService.login("cher", "cher_pass", "2000-06-24"));
	    }

	    // Test case: All inputs (username, password, DOB) are incorrect, login should fail
	    @Test
	    public void testAllWrong() {
	        assertFalse(LoginService.login("wrong_user", "wrong", "2000-06-24"));
	    }
	    
	    // Test case: All input values are null, login should fail (should be handled safely by the login method)
	    @Test
	    public void testNullValues() {
	        assertFalse(LoginService.login(null, null, null));
	    }

	    // Test case: All input values are empty strings, login should fail
	    @Test
	    public void testEmptyStrings() {
	        assertFalse(LoginService.login("", "", ""));
	    }
}  