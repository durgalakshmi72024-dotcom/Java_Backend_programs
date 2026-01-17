package day12.nestedloop;

import java.util.Scanner;

public class ChessPattern {
	public static void main(String[] args) {
		int n;
		Scanner scan=new Scanner(System.in);
		System.out.println("Enter your value:");
		n=scan.nextInt();
		int i=1;
		while(i<=n) {
			int j=1;
			while(j<=n) {
				if ((i+j)%2==0) {
					System.out.print("@ ");
				}else {
					System.out.print("# ");
				}
				j++;
			}
			System.out.println();
			i++;
		}
	}

}
