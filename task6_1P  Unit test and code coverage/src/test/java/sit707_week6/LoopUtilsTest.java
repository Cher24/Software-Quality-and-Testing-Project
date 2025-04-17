package sit707_week6;

import org.junit.Assert;
import org.junit.Test;

public class LoopUtilsTest {
	
	@Test
	public void testSumUntilN5() {
		Assert.assertEquals(15, LoopUtils.sumUntilN(5));
	}

	@Test
	public void testSumUntilN0() {
		Assert.assertEquals(0, LoopUtils.sumUntilN(0));
	}
	
	@Test
	public void testCountEvenNumbers() {
		int[] nums = {1, 2, 3, 4, 6};
		Assert.assertEquals(3, LoopUtils.countEvenNumbers(nums));
	}

	@Test
	public void testCountEvenNumbersEmpty() {
		int[] nums = {};
		Assert.assertEquals(0, LoopUtils.countEvenNumbers(nums));
	}
}
