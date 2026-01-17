package day12.nestedloop;

import java.util.Scanner;

public class Prblm3 {
	public static void main(String[] args) {
	
		Scanner scan=new Scanner(System.in);
		int a[][]=new int[3][3];
		System.out.println("ENTER ARRAY ELEMENTS");
		for(int i=0;i<3;i++) {
			for(int j=0;j<3;j++) {
				a[i][j]=scan.nextInt();
			}
		} 
		int sum=0;
		for(int i=0;i<3;i++) {
			for(int j=0;j<3;j++) {
				System.out.print("   "+a[i][j]);
				if(i==j) {
					sum=sum+a[i][j];
				}
				
			}
			System.out.println();
		}System.out.println(sum);
	}

}
