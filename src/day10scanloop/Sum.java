package day10scanloop;
import java.util.*;

public class Sum {
	public static void main(String[] args) {
		int a,b;
		int c=0;
		Scanner scan=new Scanner(System.in);
		System.out.println("Enter your number:");
		a=scan.nextInt();
		for(b=1;b<=a;b++) {
			c=c+b;
		}System.out.println("Your ans is:"+c);
	}
}
