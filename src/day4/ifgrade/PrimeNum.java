package day4.ifgrade;

import java.util.Scanner;

public class PrimeNum {
	public static void main(String[] args) {
		int a;
		Scanner scan=new Scanner(System.in);
		System.out.println("Enter your value:");
		a=scan.nextInt();
		if(a % 2 != 0) {
			System.out.println("Yes it's a prime num");
		}
		else {
				System.out.println("No it's not a prime num");
			}
	}

}
