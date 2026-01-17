package day10scanloop;

import java.util.Scanner;

public class Fact {
	public static void main(String[] args) {
		int a;
		Scanner scan =new Scanner(System.in);
		System.out.println("enter your num:");
		a=scan.nextInt();
		int b=1;
		for(int i=1;i<=a;i++) {
			b*=i;
			
		}System.out.println("the factorial value is:"+b);
		
		
	}

}
