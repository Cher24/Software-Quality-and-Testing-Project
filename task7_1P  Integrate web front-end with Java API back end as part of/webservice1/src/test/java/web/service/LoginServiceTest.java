package web.service;

//Importing necessary classes for testing and browser automation
import org.junit.Assert;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

//Class for testing login functionality using Selenium WebDriver
public class LoginServiceTest {
	
	// Utility method to pause the execution for a given number of seconds
	private void sleep(long sec) {
		try {
			Thread.sleep(sec*1000); // Convert seconds to milliseconds
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace(); // Print stack trace if sleep is interrupted
		}
	}
	
	// Method to set up the Chrome WebDriver and open the login page
	private WebDriver setupDriver() {
		// Set path to the ChromeDriver executable
		System.setProperty("webdriver.chrome.driver", "C:/chromedriver-win64/chromedriver-win64/chromedriver.exe");
		// Create a new Chrome browser instance
		WebDriver driver = new ChromeDriver();
		// Open the login page
		driver.get("http://127.0.0.1:8082/login.html");
		// Wait for the page to load
		sleep(2);
		return driver;
	}
	
	// Method to perform the login operation by filling in the form and submitting
	private void login(WebDriver driver, String username, String password, String dob) {
		// Enter username
		driver.findElement(By.id("username")).sendKeys(username);
		// Enter password
		driver.findElement(By.id("passwd")).sendKeys(password);
		// Enter date of birth
		driver.findElement(By.id("dob")).sendKeys(dob);
		// Click the submit button
		driver.findElement(By.cssSelector("[type=submit]")).click();
		// Wait for the result page to load
		sleep(2);
	}
	
	// Test case for valid login credentials
	@Test
	public void TestValidLogin() {
		WebDriver driver = setupDriver();
		login(driver, "cher", "cher_pass", "1992-06-24");
		// Check that the page title is "success"
		Assert.assertEquals("success", driver.getTitle());
		// Close the browser
		driver.quit();
	}
	
	// Test case for invalid password
	@Test
	public void testInvalidPassword() {
	    WebDriver driver = setupDriver();
	    login(driver, "cher", "wrong_pass", "24-06-1992");
	    // Check that the page title is "fail"
	    Assert.assertEquals("fail", driver.getTitle());
	    driver.quit();
	}
	
	// Test case for invalid username
	@Test
	public void testInvalidUsername() {
	    WebDriver driver = setupDriver();
	    login(driver, "wrong_user", "cher_pass", "24-06-1992");
	    Assert.assertEquals("fail", driver.getTitle());
	    driver.quit();
	}
	
	// Test case for invalid date of birth
	@Test
	public void testInvalidDOB() {
	    WebDriver driver = setupDriver();
	    login(driver, "cher", "cher_pass", "24-06-2000");
	    Assert.assertEquals("fail", driver.getTitle());
	    driver.quit();
	}
	
	// Test case when all fields are empty
	@Test
	public void testEmptyFields() {
	    WebDriver driver = setupDriver();
	    login(driver, "", "", "");
	    Assert.assertEquals("fail", driver.getTitle());
	    driver.quit();
	}
	

}
