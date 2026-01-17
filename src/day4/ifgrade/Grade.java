package day4.ifgrade;

public class Grade {
	public static void main(String args[]) {
		int mark = 98;
		if (mark >= 90) {
			System.out.println("Your grade is: S");
		} else if (mark < 90 && mark >= 80) {
			System.out.println("Your grade is: A");
		} else if (mark < 80 && mark >= 70) {
			System.out.println("Your grade is: B");
		} else if (mark < 70 && mark >= 60) {
			System.out.println("Your grade is: C");
		} else if (mark < 60 && mark >= 50) {
			System.out.println("Your grade is: D");
		} else if (mark < 50 && mark >= 40) {
			System.out.println("Your grade is: F");
		} else
			System.out.println("Fail");
		}
	}



