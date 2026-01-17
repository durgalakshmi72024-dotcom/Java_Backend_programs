package day12.nestedloop;

import java.util.Scanner;

public class Ascending2D {
	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		int a[][] = new int[3][3];
		System.out.println("Enter your value:");
		for (int i = 0; i < 3; i++) {
			for (int j = 0; j < 3; j++) {
				a[i][j] = scan.nextInt();
			}
		}
		for (int i = 0; i < 3; i++) {
			for (int j = 0; j < 3; j++) {
				for (int k = j + 1; k < 3; k++) {
					if (a[i][j] > a[i][k]) {
						int temp = a[i][k];
						a[i][j] = a[i][k];
						a[i][k] = temp;
					}
				}
			}
		}
		for (int i = 0; i < 3; i++) {
			for (int j = 0; j < 3; j++) {
				System.out.print(a[i][j] + " ");
			}System.out.println();
		}
		//System.out.println();
	}
}
