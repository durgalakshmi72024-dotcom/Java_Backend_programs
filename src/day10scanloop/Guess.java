package day10scanloop;

import java.util.Scanner;

public class Guess {
	public static void main(String[] args) {
		int a=19;
		int d;
		Scanner scan=new Scanner(System.in);
		System.out.println("Enter your num");
		d=scan.nextInt();
		do {
			if(a>d) {
				System.out.println("You have enterd the less num");
			}
			else if(a<d) {
				System.out.println("You have enterd the greater num");
			}else {
				System.out.println("Your guess is right");
				a++;
			 }
		 }
			while(a==d);
	}

}