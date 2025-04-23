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
	public void testIsEvenTrue() {
		Assert.assertTrue(WeatherAndMathUtils.isEven(2));
	}

	@Test
	public void testIsEvenFalse() {
		Assert.assertFalse(WeatherAndMathUtils.isEven(3));
	}

	@Test
	public void testIsPrimeWithPrime() {
		Assert.assertTrue(WeatherAndMathUtils.isPrime(7));
	}

	@Test
	public void testIsPrimeWithOne() {
		Assert.assertFalse(WeatherAndMathUtils.isPrime(1));
	}

	@Test
	public void testIsPrimeWithNonPrime() {
		Assert.assertFalse(WeatherAndMathUtils.isPrime(8));
	}

	@Test(expected = IllegalArgumentException.class)
	public void testWeatherAdviceWithNegativeValues() {
		WeatherAndMathUtils.weatherAdvice(-1, -1);
	}

	@Test
	public void testWeatherAdviceAllClear() {
		Assert.assertEquals("ALL CLEAR", WeatherAndMathUtils.weatherAdvice(10, 2));
	}

	@Test
	public void testWeatherAdviceCancelWindOnly() {
		Assert.assertEquals("CANCEL", WeatherAndMathUtils.weatherAdvice(75, 2));
	}

	@Test
	public void testWeatherAdviceCancelRainOnly() {
		Assert.assertEquals("CANCEL", WeatherAndMathUtils.weatherAdvice(10, 6.5));
	}

	@Test
	public void testWeatherAdviceCancelBothConcerning() {
		Assert.assertEquals("CANCEL", WeatherAndMathUtils.weatherAdvice(50, 5));
	}

	@Test
	public void testWeatherAdviceWarnWind() {
		Assert.assertEquals("WARN", WeatherAndMathUtils.weatherAdvice(50, 2));
	}

	@Test
	public void testWeatherAdviceWarnRain() {
		Assert.assertEquals("WARN", WeatherAndMathUtils.weatherAdvice(10, 5));
	}

	// === Tests for Part B ===

	@Test
	public void testSumNumbersUpTo_zero() {
		int result = WeatherAndMathUtils.sumNumbersUpTo(0);
		Assert.assertEquals(0, result);
	}

	@Test
	public void testSumNumbersUpTo_five() {
		int result = WeatherAndMathUtils.sumNumbersUpTo(5);
		Assert.assertEquals(15, result); // 1+2+3+4+5
	}

	@Test
	public void testCountEvenNumbersUpTo_zero() {
		int result = WeatherAndMathUtils.countEvenNumbersUpTo(0);
		Assert.assertEquals(0, result);
	}

	@Test
	public void testCountEvenNumbersUpTo_one() {
		int result = WeatherAndMathUtils.countEvenNumbersUpTo(1);
		Assert.assertEquals(0, result);
	}

	@Test
	public void testCountEvenNumbersUpTo_five() {
		int result = WeatherAndMathUtils.countEvenNumbersUpTo(5);
		Assert.assertEquals(2, result); // even: 2 and 4
	}
}
