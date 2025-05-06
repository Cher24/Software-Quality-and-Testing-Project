package web.service;

/**
 * Business logic to handle login functions.
 * 
 * @author Cher.
 */
public class LoginService {

	/**
	 * Static method returns true for successful login, false otherwise.
	 * @param username
	 * @param password
	 * @return
	 */
	public static boolean login(String username, String password, String dob) {
		// Match a fixed user name and password.
		//
		if ("cher".equals(username) && "cher_pass".equals(password)) {
			return true;
		}
		return false;
	}
	
	
}
