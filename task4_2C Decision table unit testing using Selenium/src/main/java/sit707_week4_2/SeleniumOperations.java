package sit707_week4_2;

import org.junit.After;
import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class LoginPageTest {

    private WebDriver driver;

    @Before
    public void setUp() {
        System.setProperty("webdriver.chrome.driver", "C:/chromedriver-win64/chromedriver-win64/chromedriver.exe");
        driver = new ChromeDriver();
        driver.get("https://www.bunnings.com.au/login");
    }

    @After
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    private void performLogin(String email, String password) {
        WebElement emailField = driver.findElement(By.id("okta-signin-username"));
        WebElement passwordField = driver.findElement(By.id("okta-signin-password"));
        WebElement submitButton = driver.findElement(By.id("okta-signin-submit"));

        emailField.clear();
        passwordField.clear();

        emailField.sendKeys(email);
        passwordField.sendKeys(password);
        submitButton.click();
    }

    @Test
    public void testLoginValidCredentials() {
        performLogin("validuser@example.com", "validpassword");
        sleep(3);
        Assert.assertTrue("URL did not change on success", 
            !driver.getCurrentUrl().contains("login"));
    }

    @Test
    public void testLoginInvalidPassword() {
        performLogin("validuser@example.com", "wrongpassword");
        sleep(3);
        Assert.assertTrue("Still on login page", 
            driver.getCurrentUrl().contains("login"));
    }

    @Test
    public void testLoginEmptyFields() {
        performLogin("", "");
        sleep(3);
        Assert.assertTrue("Still on login page with empty credentials", 
            driver.getCurrentUrl().contains("login"));
    }

    private void sleep(int seconds) {
        try {
            Thread.sleep(seconds * 1000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
}
