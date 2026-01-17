package array;

import java.util.Scanner;

public class Negative {
	public static void main(String[] args) {
		int i;
		int a[]=new int[3];
		Scanner scan=new Scanner(System.in);
		System.out.println("Enter your value");
		for(i=0;i<3;i++) {
			a[i]=scan.nextInt();
		}
		for(i=0;i<3;i++) {
		  if(a[i]<0)
		  {
			a[i]=0;
			
		  }System.out.println(a[i]);
	}

}
}