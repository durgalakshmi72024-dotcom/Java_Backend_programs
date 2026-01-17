package day10scanloop;
import java.util.*;
public class Reverse {
	public static void main(String[] args) {
		int a;
		Scanner scan=new Scanner(System.in);
		System.out.println("Enter a:");
		a=scan.nextInt();
		int r=0;
		int o=a;
		while(a != 0) {
			int d;
			d=a%10;
			r=r*10+d;
			a=a/10;
			
		}if(o==r) {
			System.out.println("Equal:"+o);
		}
		else {
			System.out.println("Not equal:"+r);
		}
	}

}
