package homework_day3;

public class Palindrome {
	public static void main(String[] args) {
		int[] arr = { 1, 2, 3, 5, 2, 1 };
		System.out.println(isPalindrome(arr));
	}

	public static boolean isPalindrome(int[] arr) {
		int lastIndex = arr.length - 1;
		for (int i = 0; i < arr.length / 2; i++) {
			if (arr[i] != arr[lastIndex]) {
				return false;
			}
			lastIndex--;
		}
		return true;
	}
}
