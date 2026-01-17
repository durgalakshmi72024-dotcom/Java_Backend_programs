package day11.switchbasic;

import java.util.Scanner;

public class Operation {
	public static void main(String[] args) {
		int a,b;
		Scanner scan=new Scanner(System.in);
		System.out.println("Enter your first number:");
		a=scan.nextInt();
		System.out.println("Enter your second number:");
		b=scan.nextInt();
		int choice;
		System.out.println("\n Choose your operation:");
		System.out.println("1.Addition");
		System.out.println("2.Subraction");
		System.out.println("3.Multiplication");
		System.out.println("4.Division");
		choice=scan.nextInt();
		switch(choice) {
		case 1:
			System.out.println("Result:"+(a+b));
			break;
		case 2:
			System.out.println("Result:"+(a-b));
			break;
		case 3:
			System.out.println("Result:"+(a*b));
			break;
		case 4:
			System.out.println("Result:"+(a/b));
			break;
		default:
			System.out.println("Invalid choice");
			break;	
		}
	}

}
