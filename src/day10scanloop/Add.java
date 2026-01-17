package day10scanloop;
import java.util.*;
public class Add {
	public static void main(String[] args) {
		int a,r=0 ;
		Scanner scan=new Scanner(System.in);
		System.out.println("Enter a value:");
		a=scan.nextInt();
		int o=a;
		while(a!=0) {
			int d=a%10;
			r=r*10+d;
			a=a/10;
		}
		System.out.println("The Reversed value:"+r);
		if(r<o) {
			System.out.println("Org value is greater");
		}else {
			System.out.println("Reversed value is greater");
		}
		
		
	}

}
