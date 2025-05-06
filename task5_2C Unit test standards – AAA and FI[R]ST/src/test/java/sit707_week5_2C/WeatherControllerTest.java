package sit707_week5_2C;

import org.junit.After;
import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;

import java.text.SimpleDateFormat;
import java.util.Date;

/**
 * JUnit test class for testing the functionality of the WeatherController class.
 */
public class WeatherControllerTest {

    // Instance of the class under test
    private WeatherController weatherController;

    /**
     * This method is executed before each test case.
     * It initializes the WeatherController instance.
     */
    @Before
    public void setUp() throws Exception {
        System.out.println("Setting up WeatherController instance.");
        weatherController = WeatherController.getInstance();
    }

    /**
     * This method is executed after each test case.
     * It releases the singleton instance of the WeatherController.
     */
    @After
    public void tearDown() throws Exception {
        System.out.println("Releasing WeatherController instance.");
        WeatherController.release();
    }

    /**
     * Test method to verify that calling isRainExpected() returns a boolean value.
     * This is a basic functionality check.
     */
    @Test
    public void testRainExpected() {
        System.out.println("+++ testRainExpected +++");
        boolean rainExpected = weatherController.isRainExpected();
        System.out.println("Rain expected: " + rainExpected);
    }

    /**
     * Test method to ensure that the temperature is not zero.
     * Zero might indicate a malfunction or default value.
     */
    @Test
    public void testTemperatureNotZero() {
        System.out.println("+++ testTemperatureNotZero +++");
        double temperature = weatherController.getTemperature();
        System.out.println("Temperature: " + temperature);
        Assert.assertTrue("Temperature should not be zero", temperature != 0.0);
    }

    /**
     * Test method to check if the temperature value lies between 20°C and 35°C.
     * This checks whether the generated temperature is within the expected realistic range.
     */
    @Test
    public void testTemperatureRange() {
        System.out.println("+++ testTemperatureRange +++");
        double temperature = weatherController.getTemperature();
        System.out.println("Temperature: " + temperature);
        Assert.assertTrue("Temperature should be within 20 to 35", temperature >= 20 && temperature <= 35);
    }

    /**
     * This test checks the randomness of isRainExpected() by calling it multiple times.
     * Output shows expected rain status for each call.
     */
    @Test
    public void testMultipleRainChecks() {
        System.out.println("+++ testMultipleRainChecks +++");
        for (int i = 0; i < 10; i++) {
            boolean rainExpected = weatherController.isRainExpected();
            System.out.println("Check " + i + ": Rain expected: " + rainExpected);
        }
    }

    /**
     * This test verifies the temperature is within range across multiple calls.
     * It helps ensure randomness is still constrained correctly.
     */
    @Test
    public void testMultipleTemperatureChecks() {
        System.out.println("+++ testMultipleTemperatureChecks +++");
        for (int i = 0; i < 10; i++) {
            double temperature = weatherController.getTemperature();
            System.out.println("Check " + i + ": Temperature: " + temperature);
            Assert.assertTrue("Temperature should be within 20 to 35", temperature >= 20 && temperature <= 35);
        }
    }

    /**
     * Test method for the persistTemperature() function.
     * It verifies if the method returns a timestamp matching the injected time (using a mock TimeProvider).
     */
    @Test
    public void testTemperaturePersist() {
        System.out.println("+++ testTemperaturePersist +++");

        try {
            // Format to parse and compare time strings
            SimpleDateFormat sdf = new SimpleDateFormat("H:m:s");
            
            // Create a fixed date with hardcoded time 11:11:11
            Date fixedDate = sdf.parse("11:11:11");
            
            // Create a mock TimeProvider that always returns the fixedDate
            WeatherController.TimeProvider mockTimeProvider = () -> fixedDate;
            
            // Inject the mock provider into a new instance of WeatherController
            WeatherController testController = WeatherController.getInstance(mockTimeProvider);
            
            // Format the expected string representation of time
            String expectedTime = sdf.format(fixedDate);

            // Call persistTemperature and capture the returned time string
            String persistedTime = testController.persistTemperature(2, 23.5);

            // Check if returned time matches the expected mock time
            Assert.assertEquals("Persisted time doesn't match expected", expectedTime, persistedTime);
        } catch (Exception e) {
            // If an exception occurs during the test, fail the test
            Assert.fail("Exception during test: " + e.getMessage());
        }
    }
}
