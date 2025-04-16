package sit707_tasks;

import org.junit.Assert;
import org.junit.Test;

public class DateUtilTest {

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
	public void testMaxJanuary31ShouldIncrementToFebruary1() {
		DateUtil date = new DateUtil(31, 1, 2024);
		date.increment();
		Assert.assertEquals(2, date.getMonth());
		Assert.assertEquals(1, date.getDay());
	}

	@Test
	public void testMaxJanuary31ShouldDecrementToJanuary30() {
		DateUtil date = new DateUtil(31, 1, 2024);
		date.decrement();
		Assert.assertEquals(30, date.getDay());
		Assert.assertEquals(1, date.getMonth());
	}

	@Test
	public void testMinJanuary1ShouldIncrementToJanuary2() {
		DateUtil date = new DateUtil(1, 1, 2024);
		date.increment();
		Assert.assertEquals(2, date.getDay());
		Assert.assertEquals(1, date.getMonth());
	}

	@Test
	public void testMinJanuary1ShouldDecrementToDecember31() {
		DateUtil date = new DateUtil(1, 1, 2024);
		date.decrement();
		Assert.assertEquals(31, date.getDay());
		Assert.assertEquals(12, date.getMonth());
		Assert.assertEquals(2023, date.getYear());
	}

	// February
	@Test
	public void testFeb29LeapYearIncrementToMarch1() {
		DateUtil date = new DateUtil(29, 2, 2024);
		date.increment();
		Assert.assertEquals(1, date.getDay());
		Assert.assertEquals(3, date.getMonth());
	}

	@Test
	public void testFeb1DecrementToJan31() {
		DateUtil date = new DateUtil(1, 2, 2024);
		date.decrement();
		Assert.assertEquals(31, date.getDay());
		Assert.assertEquals(1, date.getMonth());
	}

	// March
	@Test
	public void testMarch31IncrementToApril1() {
		DateUtil date = new DateUtil(31, 3, 2024);
		date.increment();
		Assert.assertEquals(1, date.getDay());
		Assert.assertEquals(4, date.getMonth());
	}

	@Test
	public void testMarch1DecrementToFeb29() {
		DateUtil date = new DateUtil(1, 3, 2024);
		date.decrement();
		Assert.assertEquals(29, date.getDay());
		Assert.assertEquals(2, date.getMonth());
	}

	// April
	@Test
	public void testApril30IncrementToMay1() {
		DateUtil date = new DateUtil(30, 4, 2024);
		date.increment();
		Assert.assertEquals(1, date.getDay());
		Assert.assertEquals(5, date.getMonth());
	}

	@Test
	public void testApril1DecrementToMarch31() {
		DateUtil date = new DateUtil(1, 4, 2024);
		date.decrement();
		Assert.assertEquals(31, date.getDay());
		Assert.assertEquals(3, date.getMonth());
	}

	// May
	@Test
	public void testMay31IncrementToJune1() {
		DateUtil date = new DateUtil(31, 5, 2024);
		date.increment();
		Assert.assertEquals(1, date.getDay());
		Assert.assertEquals(6, date.getMonth());
	}

	@Test
	public void testMay1DecrementToApril30() {
		DateUtil date = new DateUtil(1, 5, 2024);
		date.decrement();
		Assert.assertEquals(30, date.getDay());
		Assert.assertEquals(4, date.getMonth());
	}

	// June
	@Test
	public void testJune30IncrementToJuly1() {
		DateUtil date = new DateUtil(30, 6, 2024);
		date.increment();
		Assert.assertEquals(1, date.getDay());
		Assert.assertEquals(7, date.getMonth());
	}

	@Test
	public void testJune1DecrementToMay31() {
		DateUtil date = new DateUtil(1, 6, 2024);
		date.decrement();
		Assert.assertEquals(31, date.getDay());
		Assert.assertEquals(5, date.getMonth());
	}

	// July
	@Test
	public void testJuly31IncrementToAugust1() {
		DateUtil date = new DateUtil(31, 7, 2024);
		date.increment();
		Assert.assertEquals(1, date.getDay());
		Assert.assertEquals(8, date.getMonth());
	}

	@Test
	public void testJuly1DecrementToJune30() {
		DateUtil date = new DateUtil(1, 7, 2024);
		date.decrement();
		Assert.assertEquals(30, date.getDay());
		Assert.assertEquals(6, date.getMonth());
	}

	// August
	@Test
	public void testAugust31IncrementToSeptember1() {
		DateUtil date = new DateUtil(31, 8, 2024);
		date.increment();
		Assert.assertEquals(1, date.getDay());
		Assert.assertEquals(9, date.getMonth());
	}

	@Test
	public void testAugust1DecrementToJuly31() {
		DateUtil date = new DateUtil(1, 8, 2024);
		date.decrement();
		Assert.assertEquals(31, date.getDay());
		Assert.assertEquals(7, date.getMonth());
	}

	// September
	@Test
	public void testSeptember30IncrementToOctober1() {
		DateUtil date = new DateUtil(30, 9, 2024);
		date.increment();
		Assert.assertEquals(1, date.getDay());
		Assert.assertEquals(10, date.getMonth());
	}

	@Test
	public void testSeptember1DecrementToAugust31() {
		DateUtil date = new DateUtil(1, 9, 2024);
		date.decrement();
		Assert.assertEquals(31, date.getDay());
		Assert.assertEquals(8, date.getMonth());
	}

	// October
	@Test
	public void testOctober31IncrementToNovember1() {
		DateUtil date = new DateUtil(31, 10, 2024);
		date.increment();
		Assert.assertEquals(1, date.getDay());
		Assert.assertEquals(11, date.getMonth());
	}

	@Test
	public void testOctober1DecrementToSeptember30() {
		DateUtil date = new DateUtil(1, 10, 2024);
		date.decrement();
		Assert.assertEquals(30, date.getDay());
		Assert.assertEquals(9, date.getMonth());
	}

	// November
	@Test
	public void testNovember30IncrementToDecember1() {
		DateUtil date = new DateUtil(30, 11, 2024);
		date.increment();
		Assert.assertEquals(1, date.getDay());
		Assert.assertEquals(12, date.getMonth());
	}

	@Test
	public void testNovember1DecrementToOctober31() {
		DateUtil date = new DateUtil(1, 11, 2024);
		date.decrement();
		Assert.assertEquals(31, date.getDay());
		Assert.assertEquals(10, date.getMonth());
	}

	// December
	@Test
	public void testDecember31IncrementToNextYearJan1() {
		DateUtil date = new DateUtil(31, 12, 2024);
		date.increment();
		Assert.assertEquals(1, date.getDay());
		Assert.assertEquals(1, date.getMonth());
		Assert.assertEquals(2025, date.getYear());
	}

	@Test
	public void testDecember1DecrementToNovember30() {
		DateUtil date = new DateUtil(1, 12, 2024);
		date.decrement();
		Assert.assertEquals(30, date.getDay());
		Assert.assertEquals(11, date.getMonth());
	}
}
