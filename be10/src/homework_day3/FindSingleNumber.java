package homework_day3;

public class FindSingleNumber {
	public static void main(String[] args) {
		int[] nums = { 1, 2, 3, 3, 4, 1, 2 };
		int[]arr = new int[nums.length + 1];
		for (int i = 0; i < nums.length; i++) {
			arr[nums[i]]++;
		}
		
		for (int i = 1; i < arr.length; i++) {
			if(arr[i] == 1) {
				System.out.println(i);
			}
		}
	}

	public static int singleNumber(int[] nums) {
		int singleNumber = 1;
		int[]arr = new int[nums.length + 1];
		
		for (int i = 0; i < nums.length; i++) {
			arr[nums[i]]++;
		}
		
		for (int i = 1; i < arr.length; i++) {
			if(arr[i] == 1) {
				singleNumber = i;
				break;
			}
		}
		return singleNumber;
	}
}
