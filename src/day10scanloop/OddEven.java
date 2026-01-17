package day10scanloop;

import java.util.Scanner;

public class OddEven {
	public static void main(String[] args) {
		int n;
		Scanner scan=new Scanner(System.in);
		System.out.println("enter n:");
		n=scan.nextInt();
        if(n%2==0) {
        	System.out.println("even");
        }
        else {
        	System.out.println("odd");
        }
	}

}
