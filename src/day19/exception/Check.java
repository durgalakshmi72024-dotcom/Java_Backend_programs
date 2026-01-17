package day19.exception;

import java.util.Scanner;

public class Check {
	public static void main(String[] args) {
		Scanner scan=new Scanner(System.in);
		System.out.println("Enter your num");
		String Pass=scan.next();
		Trigger t=new Trigger();
		try {
			t.passwordlength(Pass);
		}catch(PassLen pl) {
			System.out.println(pl);
		}finally {
			scan.close();
			System.out.println("-------------------------------");
		}
	}

}
