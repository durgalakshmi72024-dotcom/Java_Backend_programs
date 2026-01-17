package day10scanloop;

import java.util.Scanner;

public class Pin {
	public static void main(String[] args) {
		int a,pin=1905,chance=4;
		Scanner scan=new Scanner(System.in);
		
		do {
			System.out.println("Enter your pin:");
			a=scan.nextInt();
			if(pin==a) {
				System.out.println("You guessed right");
			}else {
				System.out.println("You have guessed the wrong pin");
				
			}
			chance--;

		}		while(chance!=0);	
	}

}
