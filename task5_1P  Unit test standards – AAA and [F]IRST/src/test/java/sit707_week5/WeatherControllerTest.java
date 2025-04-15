package sit707_week5;

import org.junit.*;

public class WeatherControllerTest {

    private static WeatherController wController;
    private static double[] hourlyTemps;
    private static double minTemp;
    private static double maxTemp;
    private static double avgTemp;

    @BeforeClass
    public static void setUpBeforeClass() throws Exception {
        System.out.println("=== Setting up WeatherController instance ===");
        wController = WeatherController.getInstance();

        int nHours = wController.getTotalHours();
        hourlyTemps = new double[nHours];
        double sum = 0;
        minTemp = Double.MAX_VALUE;
        maxTemp = Double.MIN_VALUE;

        for (int i = 0; i < nHours; i++) {
            double temp = wController.getTemperatureForHour(i + 1);
            hourlyTemps[i] = temp;
            sum += temp;
            if (temp < minTemp) minTemp = temp;
            if (temp > maxTemp) maxTemp = temp;
        }

        avgTemp = sum / nHours;
    }

    @AfterClass
    public static void tearDownAfterClass() throws Exception {
        System.out.println("=== Tearing down WeatherController instance ===");
        if (wController != null) {
            wController.close();
        }
    }

    @Test
    public void testStudentIdentity() {
        String studentId = "224051213";
        Assert.assertNotNull("Student ID is null", studentId);
    }

    @Test
    public void testStudentName() {
        String studentName = "Cher";
        Assert.assertNotNull("Student name is null", studentName);
    }

    @Test
    public void testTemperatureMin() {
        System.out.println("+++ testTemperatureMin +++");

        // Act
        double cachedMin = wController.getTemperatureMinFromCache();

        // Assert
        Assert.assertEquals(minTemp, cachedMin, 0.001);
    }

    @Test
    public void testTemperatureMax() {
        System.out.println("+++ testTemperatureMax +++");

        // Act
        double cachedMax = wController.getTemperatureMaxFromCache();

        // Assert
        Assert.assertEquals(maxTemp, cachedMax, 0.001);
    }

    @Test
    public void testTemperatureAverage() {
        System.out.println("+++ testTemperatureAverage +++");

        // Act
        double cachedAvg = wController.getTemperatureAverageFromCache();

        // Assert
        Assert.assertEquals(avgTemp, cachedAvg, 0.001);
    }

    // The following test is not required for Pass task
    /*
    @Test
    public void testTemperaturePersist() {
        System.out.println("+++ testTemperaturePersist +++");

        WeatherController wController = WeatherController.getInstance();
        String timestamp = wController.persistTemperature(1, 25.6);
        Assert.assertNotNull(timestamp);
        wController.close();
    }
    */
}
