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
			System.out.println("Ban la hoc sinh kem!");
		} else {
			double avg = Math.round((math + physics + chemistry) / 3 * 100) / 100.0;
			System.out.println("Diem cua ban la: " + avg);
			switch ((int) avg) {
			case 9, 10:
				System.out.println("xuat sac");
				break;
			case 8:
				System.out.println("gioi");
				break;
			case 7:
				System.out.println("kha");
				break;
			case 6:
				System.out.println("trung binh");
				break;
			case 5:
				System.out.println("yeu");
				break;

			default:
				break;
			}
		}
	}
}
