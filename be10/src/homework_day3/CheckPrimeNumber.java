package homework_day3;

public class CheckPrimeNumber {
	public static void main(String[] args) {
		int number = 97;
		System.out.println(isPrimeNumber(number));

	}

	public static boolean isPrimeNumber(int number) {
		int isPrimeNumber = 0;
		for (int i = 2; i <= Math.sqrt(number); i++) {
			if (number % i == 0) {
				return false;
			}
		}
		return true;
	}
}
