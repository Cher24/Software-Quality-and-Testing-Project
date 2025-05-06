package sit707_week5_2C;

import java.text.SimpleDateFormat;
import java.util.Date;

/**
 * WeatherController simulates basic weather data such as rain prediction,
 * temperature generation, and time-stamped data persistence.
 */
public class WeatherController {

    // Singleton instance of the WeatherController
    private static WeatherController instance;

    /**
     * TimeProvider interface allows injecting different implementations of current time.
     * This makes it easier to test methods that depend on current system time.
     */
    public static interface TimeProvider {
        public Date now();
    }

    // The current TimeProvider used by the controller (defaults to system time)
    private TimeProvider timeProvider;

    /**
     * Private constructor to enforce singleton pattern.
     * Accepts a TimeProvider to allow dependency injection.
     */
    private WeatherController(TimeProvider timeProvider) {
        this.timeProvider = timeProvider;
    }

    /**
     * Returns the singleton instance of WeatherController.
     * If it doesn't exist yet, it initializes it using system time.
     */
    public static WeatherController getInstance() {
        if (instance == null) {
            // Default TimeProvider: returns the current system time
            instance = new WeatherController(() -> new Date());
        }
        return instance;
    }

    /**
     * Returns a new WeatherController with a custom TimeProvider.
     * This method is typically used for testing purposes.
     */
    public static WeatherController getInstance(TimeProvider timeProvider) {
        instance = new WeatherController(timeProvider);
        return instance;
    }

    /**
     * Releases the singleton instance. Useful for resetting the state between tests.
     */
    public static void release() {
        instance = null;
    }

    /**
     * Simulates whether rain is expected.
     * Uses a random value to return true about 50% of the time.
     */
    public boolean isRainExpected() {
        double random = Math.random();  // generates value between 0.0 and 1.0
        return random < 0.5;            // 50% chance of returning true
    }

    /**
     * Simulates the current temperature reading.
     * Returns a value between 20 and 35 degrees Celsius.
     */
    public double getTemperature() {
        return 20 + Math.random() * 15;  // generates temperature between 20 and 35
    }

    /**
     * Simulates persisting temperature information.
     * Prints the student ID, temperature, and timestamp to the console.
     *
     * @param studentId   the student's ID
     * @param temperature the measured temperature
     * @return the time string when the data was "persisted"
     */
    public String persistTemperature(int studentId, double temperature) {
        try {
            // Simulate a 1-second delay to mimic processing/persistence time
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            e.printStackTrace(); // Print stack trace if sleep is interrupted
        }

        // Use the injected TimeProvider to get the current time
        Date now = timeProvider.now();

        // Format time as H:m:s (e.g., 12:05:30)
        SimpleDateFormat sdf = new SimpleDateFormat("H:m:s");
        String timeString = sdf.format(now);

        // Output the persisted information
        System.out.println("Persisted studentId: " + studentId + ", temperature: " + temperature + ", time: " + timeString);

        return timeString;  // Return formatted time string
    }
}
