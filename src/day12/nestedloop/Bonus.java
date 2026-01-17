package day12.nestedloop;

import java.util.*;

public class Bonus {
	public static void main(String[] args) {

		Scanner scan = new Scanner(System.in);
		int num;
		double rating = 0;
		int streak = 0;
		System.out.println("enter num");
		num = scan.nextInt();
		if (num > 300) {
			System.out.println("rating");
			rating = scan.nextInt();
			if (rating > 4.5) {
				System.out.println("streak");
				streak = scan.nextInt();
				if (streak > 15) {
					System.out.println("you got rs 10000 bonus");
				} else {
					System.out.println("you not get bonus");
				}

			} else {
				System.out.println("your not eligible");
			}

		} else {
			System.out.println("your not eligible");
		}

	}
}