package day12.nestedloop;

import java.util.Scanner;

public class Prblm2 {
	public static void main(String[] args) {
		int n;
		Scanner scan = new Scanner(System.in);
		System.out.println("Enter your value");
		n = scan.nextInt();
		int original = n;
		int original2 = n;
		int r = 0;
		int greatest = 0;
		int smallest = 0;
		while (n > 0) {
			r = n % 10;
			if (r >= greatest) {
				greatest = r;
			}
			n = n / 10;
		}
		System.out.println("The greatest value is:"+greatest);
		smallest = greatest;
		while (original > 0) {
			r = original % 10;
			if (r <= smallest) {
				smallest = r;
			}
			original = original / 10;
		}
		System.out.println("The smallest value is :"+smallest);
	}

}
