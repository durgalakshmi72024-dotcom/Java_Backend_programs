package day12.nestedloop;

import java.util.*;

public class Prblm4 {
	public static void main(String[] args) {
		int row,column;
		String choice;
		Scanner scan = new Scanner(System.in);
		int a[][] = new int[3][5];
		for (int i = 0; i < 3; i++) {
			for (int j = 0; j < 5; j++) {
				a[i][j] = 0;
			}
		}
		
		System.out.println("Do you want to book ticket:(Yes/No)");
		choice=scan.next();
		while(choice.equals("Yes")) {
			System.out.println("Enter the row:");
			row=scan.nextInt();
			System.out.println("Enter the column");
			column=scan.nextInt();
			if(a[row][column]==0) {
				a[row][column]=1;
				System.out.println("Congrats your ticket booked succesfully!");
			}else {
				System.out.println("Sorry! the seat is already booked");
			}
			for (int i = 0; i < 3; i++) {
				for (int j = 0; j < 5; j++) {
					System.out.print(" "+a[i][j]);
				}System.out.println();
			}
			System.out.println("Do you want to book ticket:(Yes/No)");
			choice=scan.next();
		}System.out.println("Thank you visit again");
	}

}
