package day5.ifelsenested;

public class IfElse {
	public static void main(String args[]) {
		int age = 59;
		int salary = 24000;
		int experience = 13;

		if (age >= 50) {
			if (salary >= 15000) {
				if (experience >= 20) {
					System.out.println("Congrats ure eligible for free NTP");
				} else {
					System.out.println("Sorry ure experience not eligible for free NTP");
				}
			} else {
				System.out.println("Sorry ure salary not eligible for free NTP");
			}
		} else {
			System.out.println("Sorry ure age not eligible for free NTP");
		}
	}

}
