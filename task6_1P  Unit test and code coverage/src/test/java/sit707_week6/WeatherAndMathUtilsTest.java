package sit707_week6;

import org.junit.Assert;
import org.junit.Test;

public class WeatherAndMathUtilsTest {
	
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
	public void testFalseNumberIsEven() {
		Assert.fail("Not yet implemented");
	}
	
    @Test
    public void testCancelWeatherAdvice() {
    	Assert.assertEquals("CANCEL", WeatherAndMathUtils.weatherAdvice(70.1, 0.0));
    }
    
    @Test
    public void testWeatherAdviceDangerousRain() {
    	Assert.assertEquals("CANCEL", WeatherAndMathUtils.weatherAdvice(30.0, 6.1));
    }

    @Test
    public void testWeatherAdviceDangerousCombo() {
    	Assert.assertEquals("CANCEL", WeatherAndMathUtils.weatherAdvice(46.0, 4.1));
    }

    @Test
    public void testWeatherAdviceWarningWindOnly() {
    	Assert.assertEquals("WARN", WeatherAndMathUtils.weatherAdvice(46.0, 2.0));
    }

    @Test
    public void testWeatherAdviceWarningRainOnly() {
    	Assert.assertEquals("WARN", WeatherAndMathUtils.weatherAdvice(20.0, 5.0));
    }

    @Test
    public void testWeatherAdviceAllClear() {
    	Assert.assertEquals("ALL CLEAR", WeatherAndMathUtils.weatherAdvice(20.0, 2.0));
    }

    @Test
    public void testNumberIsEvenTrue() {
    	Assert.assertTrue(WeatherAndMathUtils.isEven(4));
    }

    @Test
    public void testNumberIsEvenFalse() {
    	Assert.assertFalse(WeatherAndMathUtils.isEven(5));
    }

    @Test
    public void testNumberIsPrimeTrue() {
    	Assert.assertTrue(WeatherAndMathUtils.isPrime(3));
    }

    @Test
    public void testNumberIsPrimeFalse() {
    	Assert.assertFalse(WeatherAndMathUtils.isPrime(4));
    }

    
    
}
