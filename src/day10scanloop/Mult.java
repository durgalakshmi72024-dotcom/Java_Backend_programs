package day10scanloop;

import java.util.*;

public class Mult {
	public static void main(String[] args) {
		int z,y;
		Scanner first=new Scanner(System.in);
		System.out.println("Enter your num:");
	    z=first.nextInt();
		for(y=1;y<=10;y++) {
		System.out.println(y+"*"+z+"="+z*y);
	}
	
	}
}
