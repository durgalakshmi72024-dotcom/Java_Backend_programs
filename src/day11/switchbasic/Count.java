package day11.switchbasic;

import java.util.Scanner;

public class Count {
	public static void main(String[] args) {
		int n,r,count=0;
		Scanner scan=new Scanner(System.in);
		System.out.println("Enter your value:");
		n=scan.nextInt();
		while(n>0){
			r=n%10;
			if(r<10 || r<=0) {
				count=count+1;
				n=n/10;
			}
			
		}System.out.println("The count digit is:"+count);
	}

}
