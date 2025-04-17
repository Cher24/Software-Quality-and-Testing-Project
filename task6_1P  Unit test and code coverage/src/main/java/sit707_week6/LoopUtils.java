package sit707_week6;

public class LoopUtils {
	public static int sumUntilN(int n) {
		int sum = 0;
		for (int i = 0; i <= n; i++) {
			sum += i;
		}
		return sum;
	}

	public static int countEvenNumbers(int[] numbers) {
		int count = 0;
		for (int num : numbers) {
			if (num % 2 == 0) {
				count++;
			}
		}
		return count;
	}
}
