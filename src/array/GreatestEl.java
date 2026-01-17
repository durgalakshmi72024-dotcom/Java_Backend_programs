package array;

import java.util.Scanner;

public class GreatestEl {
	public static void main(String[] args) {
		Scanner scan=new Scanner(System.in);
		int i, greatest=0;
		int a[] =new int[5];
		System.out.println("enter elements of array");
		for(i=0;i<5;i++) {
			a[i]=scan.nextInt();
		}
			
		
		for(i=0;i<5;i++){
			if(a[i]>greatest) {
				greatest=a[i];
			} 
		}System.out.println("The greatest value is:"+greatest);
		
	}

}
