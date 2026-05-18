package homework_day3;

public class FindNumberInArray {
	static int findNumberMax(int[] nums) {
		int maxNumber = nums[0];
		for (int i = 1; i < nums.length; i++) {
			if (maxNumber < nums[i]) {
				maxNumber = nums[i];
			}
		}
		return maxNumber;
	}

	static int findNumberMin(int[] nums) {
		int minNumber = nums[0];
		for (int i = 1; i < nums.length; i++) {
			if (minNumber > nums[i]) {
				minNumber = nums[i];
			}
		}
		return minNumber;
	}

	static double findNumberAvg(int[] nums) {
		int sumNumber = nums[0];
		for (int i = 1; i < nums.length; i++) {
			sumNumber = sumNumber + nums[i];
		}
		double avgArray = Math.round(((double) sumNumber / nums.length) * 100) / 100.0;
		return avgArray;
	}

	public static void main(String[] args) {
		int[] nums = new int[3];
		nums[0] = 1;
		nums[1] = 2;
		nums[2] = 5;

		System.out.println(findNumberMax(nums) + ", " + findNumberMin(nums) + ", " + findNumberAvg(nums));
	}
}
