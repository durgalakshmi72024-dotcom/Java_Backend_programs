package day12.nestedloop;

import java.util.Scanner;

public class AscendingArr {
	public static void main(String[] args) {
		Scanner scan=new Scanner(System.in);
		int a[]=new int[5];
		System.out.println("Enter your value:");
		for(int i=0;i<5;i++) {
			a[i]=scan.nextInt();
		}
		for(int i=0;i<5;i++) {
			for(int j=i+1;j<5;j++) {
				 if(a[i]>a[j]) {
				int temp=a[i];
				a[i]=a[j];
				a[j]=temp;
			}
		}
	} for(int i=0;i<5;i++) {
		System.out.println(a[i]);
	}
  }
}