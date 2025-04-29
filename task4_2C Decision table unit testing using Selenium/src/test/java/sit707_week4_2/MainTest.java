package sit707_week4_2;

import org.junit.After;
import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

/**
 * JUnit tests for the Bunnings login page using Selenium.
 * This class tests multiple login scenarios using decision table.
 * 
 * @author Cher
 */
public class MainTest {

    private WebDriver driver;

    // Before each test, set up the ChromeDriver and open the Bunnings login page
    @Before
    public void setUp() {
        System.setProperty("webdriver.chrome.driver", "C:/chromedriver-win64/chromedriver-win64/chromedriver.exe"); // Update the path to your chromedriver
        driver = new ChromeDriver();
        driver.get("https://www.bunnings.com.au/login");
    }

    /**
    // After each test, close the driver
    @After
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
     */
    
    // Helper method to perform login with provided credentials
    private void performLogin(String email, String password) {
        WebElement emailField = driver.findElement(By.id("username"));
        WebElement passwordField = driver.findElement(By.id("password"));
        WebElement submitButton = driver.findElement(By.id("login-submit"));

        emailField.clear();
        passwordField.clear();

        emailField.sendKeys(email);
        passwordField.sendKeys(password);
        submitButton.click();
    }

    // Test Case 1: Valid credentials should log in successfully
    @Test
    public void testLoginValidCredentials() {
        performLogin("validuser@example.com", "validpassword");
        sleep(3); // Wait for page load
        Assert.assertTrue("Login failed with valid credentials", 
            !driver.getCurrentUrl().contains("login"));
    }

    // Test Case 2: Invalid password should fail login
    @Test
    public void testLoginInvalidPassword() {
        performLogin("validuser@example.com", "wrongpassword");
        sleep(3);
        Assert.assertTrue("Login succeeded with invalid password", 
            driver.getCurrentUrl().contains("login"));
    }

    // Test Case 3: Empty fields should result in a validation error
    @Test
    public void testLoginEmptyFields() {
        performLogin("", "");
        sleep(3);
        Assert.assertTrue("Login succeeded with empty fields", 
            driver.getCurrentUrl().contains("login"));
    }

    // Test Case 4: Valid email, empty password should fail login
    @Test
    public void testLoginEmptyPassword() {
        performLogin("validuser@example.com", "");
        sleep(3);
        Assert.assertTrue("Login succeeded with empty password", 
            driver.getCurrentUrl().contains("login"));
    }

    // Test Case 5: Empty email, valid password should fail login
    @Test
    public void testLoginEmptyEmail() {
        performLogin("", "validpassword");
        sleep(3);
        Assert.assertTrue("Login succeeded with empty email", 
            driver.getCurrentUrl().contains("login"));
    }

    // Helper method for sleep (waiting for page load or response)
    private void sleep(int seconds) {
        try {
            Thread.sleep(seconds * 1000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
}
