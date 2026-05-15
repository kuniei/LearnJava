package be10;

import java.util.Scanner;

public class Be10Main {
	public static void main(String[] args) {
		Scanner input = new Scanner(System.in);

		System.out.println("Enter your math score: ");
		double math = input.nextDouble();
		System.out.println("Enter your physics score: ");
		double physics = input.nextDouble();
		System.out.println("Enter your chemistry score: ");
		double chemistry = input.nextDouble();

		if (math < 5 || physics < 5 || chemistry < 5) {
			System.out.println("You is flunk out!11");
		} else {
			double avg = Math.round((math + physics + chemistry) / 3 * 10) / 10.0;
			System.out.println("Your average score is: " + avg);
			switch ((int) avg) {
			case 9, 10:
				System.out.println("You are an excellent student.");
				break;
			case 8:
				System.out.println("You are a good student.");
				break;
			case 7:
				System.out.println("You are a good student.");
				break;
			case 6:
				System.out.println("You are an average student.");
				break;
			case 5:
				System.out.println("You are a weak student.");
				break;

			default:
				break;
			}
		}
	}
}
