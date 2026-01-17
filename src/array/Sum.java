package array;

import java.util.Scanner;

public class Sum {
	public static void main(String[] args) {
		int i,sum=0;
		int x[]=new int[3];
		Scanner scan=new Scanner(System.in);
		System.out.println("enter your value:");
		for(i=0;i<3;i++) {
			x[i]=scan.nextInt();
		}
		for(i=0;i<3;i++) {

				sum=sum+x[i];
				
		} System.out.println(sum);		
	} 

}
