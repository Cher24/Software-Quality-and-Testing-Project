package sit707_week2;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;
import java.io.File;
import java.io.IOException;
import org.apache.commons.io.FileUtils;


/**
 * This class demonstrates Selenium locator APIs to identify HTML elements.
 * 
 * Details in Selenium documentation https://www.selenium.dev/documentation/webdriver/elements/locators/
 * 
 * @author CherSupakovit
 */
public class SeleniumOperations {

	public static void sleep(int sec) {
		try {
			Thread.sleep(sec*1000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
	
	
	public static void officeworks_registration_page(String url) {
		// Step 1: Locate chrome driver folder in the local drive.
		System.setProperty("webdriver.chrome.driver", "C:/chromedriver-win64/chromedriver.exe");
		
		// Step 2: Use above chrome driver to open up a chromium browser.
		System.out.println("Fire up chrome browser.");
		WebDriver driver = new ChromeDriver();
		
		System.out.println("Driver info: " + driver);
		
		sleep(2);
	
		// Load a webpage in chromium browser.
		driver.get(url);
		
		
		
		// Find first input field which is firstname
		WebElement element = driver.findElement(By.id("firstname"));
		System.out.println("Found element: " + element);
		// Send first name
		element.sendKeys("Cher");
		
		// Find last name field
        element = driver.findElement(By.id("lastname"));
        System.out.println("Found element: " + element);
        element.sendKeys("Supakovit");
    
     // Find phone number field
        element = driver.findElement(By.id("phoneNumber"));
        System.out.println("Found element: " + element);
        element.sendKeys("1234567890");

        
        // Find email field
        element = driver.findElement(By.id("email"));
        System.out.println("Found element: " + element);
        element.sendKeys("Chersup@gmail.com");

        // Find password field
        element = driver.findElement(By.id("password"));
        System.out.println("Found element: " + element);
        element.sendKeys("InvalidPass123");

        // Find confirm password field
        element = driver.findElement(By.id("confirmPassword"));
        System.out.println("Found element: " + element);
        element.sendKeys("InvalidPass123");

        // create account button
        WebElement element7 = driver.findElement(By.cssSelector("button[data-testid='account-action-btn']"));
        System.out.println("Found element: " + element7);
        element7.click();
        
        // Take a screenshot
        File screenshot = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
        try {
            FileUtils.copyFile(screenshot, new File("C:\\Users\\Cher Mod\\Downloads\\officeworks_screenshot.png"));
        } catch (IOException e) {
            e.printStackTrace();
        }
		
		// Sleep a while
		sleep(2);
		
		// close chrome driver
		driver.close();
	}
	
	public static void amazon_registration_page(String url) {
        System.setProperty("webdriver.chrome.driver", "C:/chromedriver-win64/chromedriver.exe");
        WebDriver driver = new ChromeDriver();
        driver.get(url);

        WebElement element = driver.findElement(By.id("ap_customer_name"));
        System.out.println("Found element: " + element);
        element.sendKeys("Cher Supakovit");
        
        element = driver.findElement(By.id("ap_email"));
        System.out.println("Found element: " + element);
        element.sendKeys("Chersup@gmail.com");
        
        element = driver.findElement(By.id("ap_password"));
        System.out.println("Found element: " + element);
        element.sendKeys("InvalidPass123");
        
        element = driver.findElement(By.id("ap_password_check"));
        System.out.println("Found element: " + element);
        element.sendKeys("InvalidPass123");
        
        WebElement element7 = driver.findElement(By.id("continue"));
        System.out.println("Found element: " + element7);
        element7.click();

        File screenshot = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
        try {
            FileUtils.copyFile(screenshot, new File("C:\\Users\\Cher Mod\\Downloads\\amazon_screenshot.png"));
        } catch (IOException e) {
            e.printStackTrace();
        }

        sleep(2);
        driver.close();
	}
	
}
